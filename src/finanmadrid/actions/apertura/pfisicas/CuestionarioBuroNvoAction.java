package finanmadrid.actions.apertura.pfisicas;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.fmm.logger.RegistroTiempos;
import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.beans.apertura.CtasScoringBean;
import finanmadrid.beans.apertura.pdf.SolicitudBuroFaxBean;
import finanmadrid.beans.autorizaciones.SolicitudBean;
import finanmadrid.beans.consulta.DocumentumBean;
import finanmadrid.comun.dominio.buroCredito.BuroCreditoService;
import finanmadrid.comun.dominio.buroCredito.ConsultaBuro;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementosConsulta.beans.AutenticacionBean;
import finanmadrid.comun.dominio.buroCredito.scoring.DatosScoringVO;
import finanmadrid.comun.dominio.buroCredito.scoring.DatosSolicitanteVO;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.AperturaConstantes.AperturaOperaciones;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AutorizacionesConstantes;
import finanmadrid.constantes.BuroConstantes;
import finanmadrid.constantes.BuroConstantes.EstatusAutenticacion;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.constantes.SiafaConstantes.ParametrosBD;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.apertura.MenuAperturaManejador;
import finanmadrid.dominio.apertura.fisicas.BuroManejador;
import finanmadrid.dominio.autorizaciones.detalleSolicitud.scoring.NvoScoringService;
import finanmadrid.dominio.autorizaciones.detalleSolicitud.scoring.ScoringService;
import finanmadrid.dominio.domicilios.DomiciliosService;
import finanmadrid.dominio.expedientes.ExpedientesService;
import finanmadrid.dominio.operaciones.estadisticas.OperacionesEstadisticasService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.apertura.pfisicas.CuestionarioBuroForm;
import finanmadrid.persistencia.filters.solicitud.solicitantes.SolicitantesSqlFilter;
import finanmadrid.persistencia.pojo.BurosAutenticados;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatFtExpedienteCibanco;
import finanmadrid.persistencia.pojo.FmatFtScoringTripartito;
import finanmadrid.persistencia.pojo.NvoScoringOperacion;
import finanmadrid.persistencia.pojo.RefBuro;
import finanmadrid.persistencia.pojo.SqlAperturaConsulta;
import finanmadrid.persistencia.pojo.SqlConsultaDomicilios;
import finanmadrid.persistencia.pojo.SqlSolicitantes;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.servicios.FilterService;
import hildebrando.framework.logging.Logger;

/**
 * @author MPEREZ
 *
 */
public class CuestionarioBuroNvoAction extends SiafaBaseAction{
	
	private BuroManejador buroManejador = new BuroManejador();
	private NvoScoringService nvoScoringManejador;
	private ExpedientesService expedientesManejador ;
	private DomiciliosService domicilioManejador;
	private BuroCreditoService buroCreditoManejador;
	private OperacionesEstadisticasService operacionesEstadisticasManejador;
	protected FilterService filterService;
	private ScoringService scoringManejador;
	
	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) 
		throws ValidationException, FinanMadridException, Exception {
		String forward = "EXITO";
		String existeCotizacion = ""; 
		
		CuestionarioBuroForm cuestionarioBuroForm = (CuestionarioBuroForm) baseForm;
		
		// Datos de la persona fisica
		cuestionarioBuroForm.setPersonaFisica(buroManejador.getPersonaFisicaById(Long.valueOf(cuestionarioBuroForm.getIdPersona())));
		Long idProsOper = new Long(cuestionarioBuroForm.getIdProsOper());
		
		cuestionarioBuroForm.setAutenticado(false);
		cuestionarioBuroForm.setForward(forward);
		//generarArchivo
		switch (AperturaOperaciones.getIdByDescription((cuestionarioBuroForm.getOp() == null) ? "" : cuestionarioBuroForm.getOp())) {
		case CONSULTABC_NA://consulta y guarda buro
		case AUTENTICAR:
			 
			consultarBuroCredito(cuestionarioBuroForm,idProsOper );
			
			break;
		case PRESCORING:
			//validaciones previas al calculo de scoring
			existeCotizacion = nvoScoringManejador.validarDatosRequeridosScoring(idProsOper);
			
			if(existeCotizacion.length()==0){
				nvoScoringManejador.extraeDatosBurosAut(idProsOper,null);
				DatosScoringVO datosScoring = nvoScoringManejador.construirDatosSolicitante(idProsOper);
				nvoScoringManejador.ejecutarNvoScoringApertura(idProsOper,datosScoring);
			}else
				throw new FinanMadridException("error.general", "CALCULO SCORING, " + existeCotizacion);
			break;
		case DOCUMENTO:
			Logger.log(Logger.INFO, "USUARIO: " + cuestionarioBuroForm.getUser().getUsuario() + " FECHA: " + new java.util.Date() + " CuestionarioBuroAction - Titular.");

			SolicitudBuroFaxBean bean = new SolicitudBuroFaxBean();
			bean.setIdPersona((String) session.getAttribute("idPersona"));
			bean.setIdProsOper((String) session.getAttribute("idProsOper"));
			bean.setRol("1");
			BuroManejador manejador = new BuroManejador();
			manejador.solFaxBuro(bean);
			session.setAttribute("solBuroFax", bean);
			forward = "DOCUMENTO";
			cuestionarioBuroForm.setForward(forward);
		default:
			cuestionarioBuroForm.resetValues();;
		}

		CatParametros catParametrosA = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.CANDADO_SCORING_TRIPARTITO);
		if("ACTIVO".equals(catParametrosA.getValor())){
			inicializarTripartito(idProsOper, cuestionarioBuroForm);
			
		}else if("INACTIVO".equals(catParametrosA.getValor())){
			cuestionarioBuroForm.setEncenderTripartitoVista("INACTIVO");
			
		}
		
		
		
		
		
	}

	@SuppressWarnings("unchecked")
	private void consultarBuroCredito(CuestionarioBuroForm cuestionarioBuroForm, Long idProsOper) throws Exception{
		
		String respuestaConsultaBC =""; 
		List<DocumentumBean> lstDocum  = null;
		String rfc = (cuestionarioBuroForm.getPersonaFisica().getRfc()!=null ? cuestionarioBuroForm.getPersonaFisica().getRfc():"");
		
		boolean validaDocs = false;
		System.out.println("valida documentos");
		
		
		
		CatParametros catParametrosExpedientes = (CatParametros)  siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.SWITCH_EXPEDIENTES_CIBANCO);
		if("ACTIVO".equals(catParametrosExpedientes.getValor())){
		
			List<FmatFtExpedienteCibanco> fmatFtExpedienteCibancoLista = (List<FmatFtExpedienteCibanco>) siafaManejador.findByProperties(FmatFtExpedienteCibanco.class, "prospectoOperaciones.idProsOper = ? ",idProsOper);
			if(!fmatFtExpedienteCibancoLista.isEmpty()) {
				lstDocum = expedientesManejador.consultarExpedientesCiBanco(idProsOper.toString(), rfc,cuestionarioBuroForm.getUser());
			}else{
				lstDocum = expedientesManejador.consultarExpedientes(idProsOper.toString(), rfc,cuestionarioBuroForm.getUser());
			}
		
		}else {
			lstDocum = expedientesManejador.consultarExpedientes(idProsOper.toString(), rfc,cuestionarioBuroForm.getUser());
			
		}
		
		
		validaDocs = validacionExpedientes(lstDocum);
		if(validaDocs){
			BurosAutenticados burosAutenticados= null;
			Long idRol = 		new Long(cuestionarioBuroForm.getIdRol());
			Long idPersona = 	new Long(cuestionarioBuroForm.getIdPersona());
			Long idTipoPersona=	new Long(cuestionarioBuroForm.getTipoPersona());
			AutenticacionBean autenticacionBean = null;
			
			if(buroCreditoManejador.buscarAutenticacion(idProsOper,idRol,idPersona )!=null){
				respuestaConsultaBC="Ya se realizo previamente una consulta a Buro de Credito";
			}
			buroManejador.insertaRefBuro(cuestionarioBuroForm);
			RegistroTiempos tiempo = new RegistroTiempos("AUTENTICAR_BURO_ENLINEA","SOCKET");
			tiempo.start();
	
			try {
			
				switch (AperturaOperaciones.getIdByDescription((cuestionarioBuroForm.getOp() == null) ? "" : cuestionarioBuroForm.getOp())) {
				case CONSULTABC_NA://consulta y guarda buro
					autenticacionBean = getDatosAutenticacionNvo(cuestionarioBuroForm,false);
					respuestaConsultaBC = buroCreditoManejador.consultaBuroOriginal(idProsOper,idRol,idPersona,cuestionarioBuroForm.getUser(),idTipoPersona,autenticacionBean);
					break;
				case AUTENTICAR:
					autenticacionBean = getDatosAutenticacionNvo(cuestionarioBuroForm,true);
					respuestaConsultaBC = buroCreditoManejador.consultaBuroPorAutenticacion(idProsOper,idRol,idPersona,cuestionarioBuroForm.getUser(),idTipoPersona,autenticacionBean);
					break;
				default:
					break;
				}
				burosAutenticados =buroCreditoManejador.buscarAutenticacion(idProsOper,idRol,idPersona );
				cuestionarioBuroForm.setBuroAutenticado(burosAutenticados);
					
			} catch (Exception e) {
				respuestaConsultaBC = e.getMessage();
			}
						
			if (burosAutenticados != null && burosAutenticados.getCatEstatusAutenticacion() != null && 
					!EstatusAutenticacion.AUTENTICADO.getId().equals(burosAutenticados.getCatEstatusAutenticacion().getIdEstatusAutenticacion())) 
				respuestaConsultaBC ="No se logró la autenticación, Buro de Crédito regresa la cadena: "+burosAutenticados.getCadRecibida();
			
			if(!"".equals(respuestaConsultaBC))
				throw new FinanMadridException("error.general", "CONSULTA BC, " + respuestaConsultaBC);
				
			
			cuestionarioBuroForm.setAutenticado(true);
	
			tiempo.detener();
			tiempo.imprimir();
		}else{
			throw new FinanMadridException("error.general", "Consultando BC, " + "No se encuentran digitalizados la autorizacion de Buro o Identificacion");
		}
	}
	void consultarRefBuro(CuestionarioBuroForm cuestionarioBuroForm){
		cuestionarioBuroForm.resetValues();
		
		try {
			RefBuro referenciaBuro;
			referenciaBuro = buroCreditoManejador.buscarReferenciasBuro(Long.valueOf( cuestionarioBuroForm.getIdProsOper()),
																				Long.valueOf(cuestionarioBuroForm.getTipoPersona()),
																				Long.valueOf(cuestionarioBuroForm.getIdRol()));
			if (referenciaBuro.getCatTipoBuro().getIdDocBuro().intValue() == 1) {
				cuestionarioBuroForm.setRadTarjCredito("S");
				cuestionarioBuroForm.setTxtTarjCredito(referenciaBuro.getReferencia());
			}

			// credito hipotecario
			if (referenciaBuro.getCatTipoBuro().getIdDocBuro().intValue() == 5) {
				cuestionarioBuroForm.setRadCreditoHipo("S");
			}

			// credito automotriz
			if (referenciaBuro.getCatTipoBuro().getIdDocBuro().intValue() == 6) {
				cuestionarioBuroForm.setRadCreditoAuto("S");
			}
		} catch (NumberFormatException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	@SuppressWarnings("unchecked")
	private Double buscaInsoluto(Long iprodOper) throws Exception{
		VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findById(iprodOper, VwClientesProspecto.class);
		
		SolicitantesSqlFilter solicitantesSqlFilter = new SolicitantesSqlFilter(vwClientesProspecto.getProspectoOperaciones().getIdProsOper());
		List<SqlSolicitantes> solicitantesList = (List<SqlSolicitantes>) filterService.findBySqlFilter(solicitantesSqlFilter);
		
		//Estatus de operaciones activas
		List<Long> estatusOperacionList = new ArrayList<Long>();
		estatusOperacionList.add(EstatusOperacion.FALLIDO.getClave());
		estatusOperacionList.add(EstatusOperacion.FRAUDE_DEL_CLIENTE.getClave());
		estatusOperacionList.add(EstatusOperacion.FRAUDE_NO_ATRIBUIBLE.getClave());
		estatusOperacionList.add(EstatusOperacion.JURIDICO.getClave());
		estatusOperacionList.add(EstatusOperacion.SINIESTRO.getClave());
		estatusOperacionList.add(EstatusOperacion.VEHICULO_RETIRADO.getClave());
		estatusOperacionList.add(EstatusOperacion.VENCIDO.getClave());
		estatusOperacionList.add(EstatusOperacion.VIGENTE.getClave());
		
		//Saldo Insoluto Activas
		return (Double)operacionesEstadisticasManejador.consultarSaldoInsoluto(solicitantesList, estatusOperacionList.toArray(new Long[0]));
		
	}
	private void actualizaRadioButton(CuestionarioBuroForm cuestionarioBuroForm){
		
		if(cuestionarioBuroForm.getBuroAutenticado() ==null ){
			cuestionarioBuroForm.setRadCreditoAuto("NS");
			cuestionarioBuroForm.setRadCreditoHipo("NS");
			cuestionarioBuroForm.setRadTarjCredito("NS");
		}else if(	cuestionarioBuroForm.getBuroAutenticado().getCatFormaAutenticacion().getIdFormaAutenticacion().longValue() == 4 ||
					cuestionarioBuroForm.getBuroAutenticado().getCatEstatusAutenticacion().getIdEstatusAutenticacion().longValue() == 2
				){
			cuestionarioBuroForm.setRadCreditoAuto("NS");
			cuestionarioBuroForm.setRadCreditoHipo("NS");
			cuestionarioBuroForm.setRadTarjCredito("NS");
		}
			
	}
	private boolean validacionExpedientes(List<DocumentumBean> validaExpedienteBean)throws FinanMadridException{
		boolean respuesta = false;
		try {
			boolean  IDENTIFICACION_RFC=false;
			boolean  BURO=false;
			
			for (DocumentumBean elemento : validaExpedienteBean) {
				if("REGI_I".equals(elemento.getCategoria())){
					IDENTIFICACION_RFC=true;
				}else if("REGI_BU".equals(elemento.getCategoria())){
					BURO=true;
				}
			}
			if( IDENTIFICACION_RFC == true && BURO == true ){
				return true;
			}else{
				return false;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return respuesta;
	}

	private void formateaInfo( DatosSolicitanteVO datosSolicitanteVO){
		if(datosSolicitanteVO==null)
			return;
		//setea saldo vencido
		if(datosSolicitanteVO.getListCtasVenc()!=null){
			Double saldo=0.0;
			for(CtasScoringBean cuenta: datosSolicitanteVO.getListCtasVenc()){
				saldo = saldo  + cuenta.getSaldoVencido();
			}
			datosSolicitanteVO.setTotalSaldoVencido(saldo);
		}

		//setea capacidad de pago
		String Capacidad = new DecimalFormat("#.##").format((datosSolicitanteVO.getCapacidadPago()==null?0.0:datosSolicitanteVO.getCapacidadPago()));
		datosSolicitanteVO.setCapacidadPago( new Double (Capacidad));
		
		//setea atributo de color 
		switch(datosSolicitanteVO.getDictamen().getIdDictamen().intValue()){
		case 1:
			datosSolicitanteVO.setAttrColor("color:green");
			break;
		case 2:
			datosSolicitanteVO.setAttrColor("color:yellow");
			break;
		case 3:
			datosSolicitanteVO.setAttrColor("color:red");
			break;
		}
			
	}

	/**
	 * Obtiene del contexto los parametros necesarios para el funcinamiento de
	 * las diferentes operaciones
	 * 
	 * @param menuAccionistasForm
	 * @param session
	 */
	private void obtenerParametrosDelContexto(CuestionarioBuroForm cuestionarioBuroForm, HttpSession session) {

		cuestionarioBuroForm.setIdProsOper((String) session.getAttribute("idProsOper"));
		cuestionarioBuroForm.setIdPersona((String) session.getAttribute("idPersona"));
		cuestionarioBuroForm.setTipoPersona((String) session.getAttribute("TipoPersona"));
		cuestionarioBuroForm.setUser((CatUsuarios) session.getAttribute("ctUsr"));
		cuestionarioBuroForm.setIdRol(Rol.TITULAR.getId());

	}
	/**
	 * Construye menu y submenu
	 * 
	 * @param datosGeneralesForm
	 * @param session
	 * @param request
	 */
	private void construirMenus(CuestionarioBuroForm cuestionarioBuroForm, HttpSession session, HttpServletRequest request) {
		MenuAperturaManejador menuManejador = new MenuAperturaManejador();
		session.setAttribute("menuPrincipal", menuManejador.menuPrincipal(Parser.mkLong(cuestionarioBuroForm.getIdProsOper()), Parser.mkLong(cuestionarioBuroForm.getIdPersona()), "cuestionarioBuro", request.getContextPath(),
				(String) session.getAttribute("TipoPersona")));
		session.setAttribute("subMenu", menuManejador.subMenuFisica(Parser.mkLong(cuestionarioBuroForm.getIdProsOper()), Parser.mkLong(cuestionarioBuroForm.getIdPersona()), request.getContextPath(), "cuestionarioBuro"));
	}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		CuestionarioBuroForm cuestionarioBuroForm = (CuestionarioBuroForm) baseForm;
		cuestionarioBuroForm.setAction("/CuestionarioBuro.do");
		obtenerParametrosDelContexto(cuestionarioBuroForm, session);
		
	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		CuestionarioBuroForm cuestionarioBuroForm = (CuestionarioBuroForm) baseForm;
		Long idProsOper = new Long(cuestionarioBuroForm.getIdProsOper());
		
		NvoScoringOperacion scoringOp = nvoScoringManejador.buscarDatosDictamenOp(idProsOper);
		if(scoringOp!=null){
			cuestionarioBuroForm.setMejorAval(nvoScoringManejador.buscarDatosDictamenInd( scoringOp, 2l));
			cuestionarioBuroForm.setTitular(nvoScoringManejador.buscarDatosDictamenInd( scoringOp, 1l));
			formateaInfo(cuestionarioBuroForm.getTitular());
			
			if(cuestionarioBuroForm.getMejorAval() != null ){
				formateaInfo(cuestionarioBuroForm.getMejorAval());
			}
		}
		
		// Obtener referencias buro de credito
		buroManejador.buscarReferenciasBuro(cuestionarioBuroForm);

		// Obtener autenticación de persona
		if(cuestionarioBuroForm.getBuroAutenticado() == null || cuestionarioBuroForm.getBuroAutenticado().getIdAutenticacion()==null)
			cuestionarioBuroForm.setBuroAutenticado(buroManejador.buscarAutenticacion(cuestionarioBuroForm));
		
//		actualizaRadioButton(cuestionarioBuroForm);
		
		
		cuestionarioBuroForm.setBuroSolicitudesAnteriores(buroCreditoManejador.getBuroSolicitudesAnteriores(new Long(cuestionarioBuroForm.getIdPersona()),new Long(cuestionarioBuroForm.getIdProsOper())));

		//valida
		SolicitudBean solicitudBean = new SolicitudBean ();
		solicitudBean.setIdProsOper(idProsOper);
		List<SqlAperturaConsulta> solicitudesList = nvoScoringManejador.consultarSolicitudes (solicitudBean);
		Long statusSolicitud=0L;
		 
		 if(solicitudesList.size()> 0)
			 statusSolicitud = solicitudesList.get(0).getCveEstatus();
		 
		if(statusSolicitud.longValue() != SiafaConstantes.statusOperacionAprobada.longValue()&& cuestionarioBuroForm.getTitular()!=null){
			if(scoringOp !=null  && scoringOp.getDictamen().getIdDictamen().longValue() == 1){
				if(buscaInsoluto(idProsOper) > 350000)
					cuestionarioBuroForm.setRevisaNivelFacultado(true);
				
				if(nvoScoringManejador.consultarMontoFinanciado(idProsOper) > 350000)
					cuestionarioBuroForm.setRevisaNivelFacultado(true);	
			}
		}

		construirMenus(cuestionarioBuroForm, session, request);
	}


	public void setBuroManejador(BuroManejador buroManejador) {
		this.buroManejador = buroManejador;
	}

	public void setNvoScoringManejador(NvoScoringService nvoScoringManejador) {
		this.nvoScoringManejador = nvoScoringManejador;
	}
	public void setExpedientesManejador(ExpedientesService expedientesManejador) {
		this.expedientesManejador = expedientesManejador;
	}
	
	public String consultaBuroAutenticacion(CuestionarioBuroForm cuestionarioBuroForm,BuroManejador buroManejador) throws Exception{
		String respuesta="";
		try {
			AutenticacionBean autenticacionBean = this.getDatosAutenticacionNvo(cuestionarioBuroForm,true);

			// INSERTAR REFERENCIAS DE BURO
			if(buroManejador.buscarAutenticacion(cuestionarioBuroForm)!=null){
				respuesta="Ya se realizo previamente una consulta a Buro de Credito";
				return respuesta;
			}
			
			// ENVIAR Y GUARDAR CONSULTA A BURO
			ConsultaBuro consultaBuro = new ConsultaBuro();

			// Consulta por autenticacion

			RegistroTiempos tiempo = new RegistroTiempos("AUTENTICAR_BURO_ENLINEA","SOCKET");
			tiempo.start();
			
			
			String condicionalTime_out = ParametrosSistema.obtenerValor(IndiceParametros.CONDICIONAL_TIME_OUT_BURO_CREDITO);
			
			String time_out = ParametrosSistema.obtenerValor(IndiceParametros.TIME_OUT_BURO_CREDITO);
			
			consultaBuro.enviarConsultaAutenticacion(autenticacionBean,condicionalTime_out,time_out);;
			//SE ASUME QUE realizo correctamente la consulta a buro 
			
			tiempo.detener();
			tiempo.imprimir();
			BurosAutenticados burosAutenticados = buroManejador.guardarConsultaBuro(cuestionarioBuroForm,
					consultaBuro,BuroConstantes.FormaAutenticacion.EN_LINEA.getId());
			
			cuestionarioBuroForm.setBuroAutenticado(burosAutenticados);
			if (burosAutenticados != null && burosAutenticados.getCatEstatusAutenticacion() != null && !EstatusAutenticacion.AUTENTICADO.getId().equals(burosAutenticados.getCatEstatusAutenticacion().getIdEstatusAutenticacion())) {
				throw new FinanMadridException("error.validacion","No se logró la autenticación, Buro de Crédito regresa la cadena: "+burosAutenticados.getCadRecibida());
			}
				
		}catch(FinanMadridException fme){
			respuesta= fme.getMessage();
		} catch (Exception e) {
			Logger.log(Logger.ERROR, "Enviando consulta (en Línea) a socket de BC, " + e.getMessage());
			respuesta= "Enviando consulta (en Línea) a socket de BC, " +e.getMessage();
		} finally {
			buroManejador.buscarReferenciasBuro(cuestionarioBuroForm);
			// Obtener autenticación de persona
			cuestionarioBuroForm.setForward("EXITO");
		}	
		return respuesta;
	}
	public AutenticacionBean getDatosAutenticacionNvo(CuestionarioBuroForm cuestionarioBuroForm, boolean autentica) throws Exception {

		AutenticacionBean autenticacionBean = new AutenticacionBean();

		if(autentica){
			autenticacionBean.setCreditoAutomotriz((cuestionarioBuroForm.getRadCreditoAuto().equals("S")) ? "V" : "F");
			autenticacionBean.setCreditoHipotecario((cuestionarioBuroForm.getRadCreditoHipo().equals("S")) ? "V" : "F");

			autenticacionBean.setTarjetaCredito((cuestionarioBuroForm.getRadTarjCredito().equals("S")) ? "V" : "F");
			if (autenticacionBean.getTarjetaCredito().equals("V")) 
			{
				autenticacionBean.setUltimosDigitos(cuestionarioBuroForm.getTxtTarjCredito());
			}
		}
		
		CatParametros password = (CatParametros)siafaManejador.findById(ParametrosBD.BURO_PASSWORD.getId(),CatParametros.class);
		
		
		autenticacionBean.setUsuarioServicioBuro(ParametrosSistema.obtenerValor(IndiceParametros.USUARIO_SERVICIO));
		autenticacionBean.setPasswordServicioBuro(password.getValor());
		autenticacionBean.setHostServicioBuro(ParametrosSistema.obtenerValor(IndiceParametros.HOST_SERVICIO_BNC));
		autenticacionBean.setPuertoServicioBuro(ParametrosSistema.obtenerValorInt(IndiceParametros.PUERTO_SERVICIO_BNC));
		
		String names[] = cuestionarioBuroForm.getPersonaFisica().getNombre().split(" ");
		autenticacionBean.setPrimerNombre(names[0]);
		autenticacionBean.setApellidoPaterno(cuestionarioBuroForm.getPersonaFisica().getPaterno());
		autenticacionBean.setApellidoMaterno(cuestionarioBuroForm.getPersonaFisica().getMaterno());
		autenticacionBean.setRfc(cuestionarioBuroForm.getPersonaFisica().getRfc());
			
		SqlConsultaDomicilios domicilio = domicilioManejador.consultarDomiciliosColonia(Long.valueOf( cuestionarioBuroForm.getIdProsOper()),
				Long.valueOf(cuestionarioBuroForm.getIdRol()), 
				"S", 
				Long.valueOf(cuestionarioBuroForm.getIdPersona()), 
				TipoPersona.getTipoPersonaById(Long.valueOf(cuestionarioBuroForm.getTipoPersona())));

		autenticacionBean.setCodigoPostal(domicilio.getCp().getCp());
		autenticacionBean.setDireccion(Parser.strQuitaAcentos(domicilio.getDomicilio().getCalle()) + " " + domicilio.getDomicilio().getNumeroExt());
		autenticacionBean.setMunicipio(Parser.strQuitaAcentos(domicilio.getCp().getMunicipio()));
		autenticacionBean.setEstado(domicilio.getCp().getCatEstados().getAbreviatura());


		return autenticacionBean;
	}
	
	
	
	@SuppressWarnings("unchecked")
	private void inicializarTripartito(Long idProsOper,CuestionarioBuroForm forma) throws FinanMadridException {
		try {
			FmatFtScoringTripartito fmatFtScoringTripartito = (FmatFtScoringTripartito) siafaManejador.findUniqueByProperties(FmatFtScoringTripartito.class, "prospectoOperaciones.idProsOper = ?  ", idProsOper);
			if(fmatFtScoringTripartito!= null){
				
				forma.setEncenderTripartitoVista("ACTIVO");
//				forma.setDictamenCiScoreTitular(fmatFtScoringTripartito.getDictamenCiScoreTitular());
//				forma.setDictamenVariablesCreditoTitular(fmatFtScoringTripartito.getScoringVariablesCreditoTitular());
//				forma.setDictamenVariablesRiesgoTitular(fmatFtScoringTripartito.getScoringVariablesRiesgoTitular());
//				forma.setSemaforoPerfilTitular(fmatFtScoringTripartito.getFmatftCatDictamenTripartito().getDescripcion());
//				forma.setDictamenVariablesCreditoAvales(fmatFtScoringTripartito.getScoringVariablesCreditoAval());
//				forma.setDictamenVariablesRiesgoAvales(fmatFtScoringTripartito.getScoringVariablesRiesgoAval());
//				forma.setSemaforoPerfilAval(fmatFtScoringTripartito.getFmatftCatDictamenTripartitoAval().getDescripcion());
//				forma.setPuntosScore(fmatFtScoringTripartito.getPuntosScore().toString());
				
				Long dictamenTitular = fmatFtScoringTripartito.getFmatftCatDictamenTripartito()==null?0L:fmatFtScoringTripartito.getFmatftCatDictamenTripartito().getIdDictamenTripartito();
				//Long dictamenAval = fmatFtScoringTripartito.getFmatftCatDictamenTripartitoAval()==null?0L:fmatFtScoringTripartito.getFmatftCatDictamenTripartitoAval().getIdDictamenTripartito();
				String dictamenTitularCadena = "";
				String dictamenAvalCadena = "";
				
				if(SiafaConstantes.UNO_LONG.equals(dictamenTitular) || SiafaConstantes.DOS_LONG.equals(dictamenTitular) || SiafaConstantes.CUATRO_LONG.equals(dictamenTitular)){
					dictamenTitularCadena = "SUJETA A REVISION DE DOCUMENTACION";
				}else if(SiafaConstantes.TRES_LONG.equals(dictamenTitular)){
					dictamenTitularCadena = "OPERACION NO VIABLE";
				}else if(SiafaConstantes.CERO_LONG.equals(dictamenTitular)){
					dictamenTitularCadena = "";
				}
				
//				if(SiafaConstantes.UNO_LONG.equals(dictamenAval) || SiafaConstantes.DOS_LONG.equals(dictamenAval) || SiafaConstantes.CUATRO_LONG.equals(dictamenAval)){
//					dictamenAvalCadena = "SUJETA A REVISION DE DOCUMENTACION";
//				}else if(SiafaConstantes.TRES_LONG.equals(dictamenAval)){
//					dictamenAvalCadena = "OPERACION NO VIABLE";
//				}else if(SiafaConstantes.CERO_LONG.equals(dictamenAval)){
//					dictamenAvalCadena = "";
//				}
				dictamenTitularCadena  = "DICTAMEN TITULAR: "+dictamenTitularCadena;
				dictamenAvalCadena = (fmatFtScoringTripartito.getScoringVariablesCreditoAval()==null?"":"DICTAMEN AVAL: "+fmatFtScoringTripartito.getScoringVariablesCreditoAval());
				
				forma.setSemaforoPerfilTitular(dictamenTitularCadena);
				forma.setSemaforoPerfilAval(dictamenAvalCadena);
				
				CatParametros catParametrosCalculadora = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SWITCH_CALCULADORA_SUBPRIME);
				forma.setMostrarCalculadoraSubprime(catParametrosCalculadora.getValor());
				
				CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SWITCH_CALCULADORA_SUBPRIME);
				if("ACTIVO".equals(catParametros.getValor())) {
					
						String datos[] =  scoringManejador.obtenerCalculadoraSubprime(idProsOper, "1");
						String datosEngancheMinimo[] =  scoringManejador.obtenerEngancheMinimoSubprime(idProsOper, "1");
						if(!"".equals(datosEngancheMinimo[2])) {
							forma.setCalificaViabilidadSubprime("");
							forma.setCalificaPlanSubprime("");
							forma.setCalificaReglasSubprime(datosEngancheMinimo[2]);
							forma.setEngancheMinimoSubprime("");
							forma.setMontoMaximoFinanciar("");
						}else {
							forma.setCalificaViabilidadSubprime((datos[0]==""?"":"Viabilidad: "+datos[0]));
							forma.setCalificaPlanSubprime((datos[1]==""?"":"Plan: "+datos[1]));
							forma.setCalificaReglasSubprime(datosEngancheMinimo[3]);
							if("".equals(datos[1])) {
								forma.setEngancheMinimoSubprime("");
								forma.setMontoMaximoFinanciar("");
							}else {
								forma.setEngancheMinimoSubprime(datosEngancheMinimo[0]);
								forma.setMontoMaximoFinanciar(datosEngancheMinimo[1]);
							}
						}
						
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e);
		}
	}
	
	public void setDomicilioManejador(DomiciliosService domicilioManejador) {
		this.domicilioManejador = domicilioManejador;
	}
	public void setBuroCreditoManejador(BuroCreditoService buroCreditoManejador) {
		this.buroCreditoManejador = buroCreditoManejador;
	}

	public void setOperacionesEstadisticasManejador(
			OperacionesEstadisticasService operacionesEstadisticasManejador) {
		this.operacionesEstadisticasManejador = operacionesEstadisticasManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
	public void setScoringManejador(ScoringService scoringManejador) {
		this.scoringManejador = scoringManejador;
	}
	
}
