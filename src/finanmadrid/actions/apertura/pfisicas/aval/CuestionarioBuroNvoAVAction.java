package finanmadrid.actions.apertura.pfisicas.aval;

import hildebrando.framework.logging.Logger;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.fmm.logger.RegistroTiempos;
import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.beans.apertura.pdf.SolicitudBuroFaxBean;
import finanmadrid.beans.consulta.DocumentumBean;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.buroCredito.BuroCreditoService;
import finanmadrid.comun.dominio.buroCredito.ConsultaBuro;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementosConsulta.beans.AutenticacionBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes.AperturaOperaciones;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.BuroConstantes;
import finanmadrid.constantes.BuroConstantes.EstatusAutenticacion;
import finanmadrid.constantes.SiafaConstantes.ParametrosBD;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.apertura.DatosGeneralesManejador;
import finanmadrid.dominio.apertura.MenuAperturaManejador;
import finanmadrid.dominio.apertura.fisicas.BuroManejador;
import finanmadrid.dominio.domicilios.DomiciliosService;
import finanmadrid.dominio.expedientes.ExpedientesService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.apertura.pfisicas.CuestionarioBuroForm;
import finanmadrid.persistencia.pojo.BurosAutenticados;
import finanmadrid.persistencia.pojo.CatAccesorios;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatPersonas;
import finanmadrid.persistencia.pojo.CatRoles;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatFtExpedienteCibanco;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoId;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.SqlConsultaDomicilios;

public class CuestionarioBuroNvoAVAction extends SiafaBaseAction {

	private BuroManejador buroManejador = new BuroManejador();
	private DatosGeneralesManejador datosGeneralesManejador = new DatosGeneralesManejador();
	
	private ExpedientesService expedientesManejador ;
	private DomiciliosService domicilioManejador;
	private BuroCreditoService buroCreditoManejador;
	
	/**
	 * Obtiene del contexto los parametros necesarios para el funcinamiento de
	 * las diferentes operaciones
	 * 
	 * @param menuAccionistasForm
	 * @param session
	 */
	private void obtenerParametrosDelContexto(CuestionarioBuroForm cuestionarioBuroForm, HttpSession session) {
		cuestionarioBuroForm.setIdProsOper((String) session.getAttribute("idProsOper"));
		cuestionarioBuroForm.setIdPersona((String) session.getAttribute("idPersonaAval"));
		cuestionarioBuroForm.setTipoPersona("1");

		cuestionarioBuroForm.setProspectoOperacion(datosGeneralesManejador.getProspectoOperacionesById(Parser.mkLong(cuestionarioBuroForm.getIdProsOper())));
		if (Str.tieneValor(cuestionarioBuroForm.getIdPersona())) {
			cuestionarioBuroForm.setPersonaFisica(datosGeneralesManejador.getPersonaFisicaById(Parser.mkLong(cuestionarioBuroForm.getIdPersona())));
		}

		cuestionarioBuroForm.setIdRol(Rol.AVAL.getId());

	}

	private void asignarVariablesAContexto(CuestionarioBuroForm cuestionarioBuroForm, HttpSession session, HttpServletRequest request) {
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
		session.setAttribute("menuPrincipal", menuManejador.menuPrincipal(Parser.mkLong(cuestionarioBuroForm.getIdProsOper()), Parser.mkLong(cuestionarioBuroForm.getIdPersona()), "cuestionarioBuroAv", request.getContextPath(), (String) session.getAttribute("TipoPersona")));
		session.setAttribute("subMenu", menuManejador.subMenuFisicaAval(Parser.mkLong(cuestionarioBuroForm.getIdProsOper()), Parser.mkLong(cuestionarioBuroForm.getIdPersona()), request.getContextPath(), "cuestionarioBuroAv"));
	}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		CuestionarioBuroForm cuestionarioBuroForm = (CuestionarioBuroForm) baseForm;
		cuestionarioBuroForm.setAction("/CuestionarioBuroAv.do");
		obtenerParametrosDelContexto(cuestionarioBuroForm, session);
		
	}

	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {
		String forward = "EXITO";
		boolean validaDocs = false;
		CuestionarioBuroForm cuestionarioBuroForm = (CuestionarioBuroForm) baseForm;

		// Datos de la persona fisica
		cuestionarioBuroForm.setPersonaFisica(buroManejador.getPersonaFisicaById(Long.valueOf(cuestionarioBuroForm.getIdPersona())));
		Long idProsOper = new Long(cuestionarioBuroForm.getIdProsOper());
		
		cuestionarioBuroForm.setForward(forward);
		
		switch (AperturaOperaciones.getIdByDescription((cuestionarioBuroForm.getOp() == null) ? "" : cuestionarioBuroForm.getOp())) {
				case CONSULTABC_NA://consulta y guarda buro
				case AUTENTICAR:
					consultarBuroCredito(cuestionarioBuroForm,idProsOper );
					break;
//			}
		case DOCUMENTO:
			Logger.log(Logger.INFO, "USUARIO: " + cuestionarioBuroForm.getUser().getUsuario() + " FECHA: " + new java.util.Date() + " CuestionarioBuroAction - Titular.");

			SolicitudBuroFaxBean bean = new SolicitudBuroFaxBean();
			bean.setIdPersona((String) session.getAttribute("idPersonaAval"));
			bean.setIdProsOper((String) session.getAttribute("idProsOper"));
			bean.setRol("2");
			BuroManejador manejador = new BuroManejador();
			manejador.solFaxBuro(bean);
			session.setAttribute("solBuroFax", bean);
			forward = "DOCUMENTO";
			cuestionarioBuroForm.setForward(forward);
		default:
			cuestionarioBuroForm.resetValues();
		}

		// Obtener referencias buro de credito
		buroManejador.buscarReferenciasBuro(cuestionarioBuroForm);
		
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

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		
		CuestionarioBuroForm cuestionarioBuroForm = (CuestionarioBuroForm) baseForm;

		
		// Obtener referencias buro de credito
		buroManejador.buscarReferenciasBuro(cuestionarioBuroForm);
		// Obtener autenticación de persona
		if(cuestionarioBuroForm.getBuroAutenticado() == null || cuestionarioBuroForm.getBuroAutenticado().getIdAutenticacion()==null)
			cuestionarioBuroForm.setBuroAutenticado(buroManejador.buscarAutenticacion(cuestionarioBuroForm));
		
		cuestionarioBuroForm.setBuroSolicitudesAnteriores(buroCreditoManejador.getBuroSolicitudesAnteriores(new Long(cuestionarioBuroForm.getIdPersona()),new Long(cuestionarioBuroForm.getIdProsOper())));
		
		asignarVariablesAContexto(cuestionarioBuroForm, session, request);
		construirMenus(cuestionarioBuroForm, session, request);
		
	}
	public void consultaBuroOriginal(CuestionarioBuroForm cuestionarioBuroForm,BuroManejador buroManejador) throws Exception{
		try {
			AutenticacionBean autenticacionBean = new AutenticacionBean();

			CatParametros usuario = (CatParametros) siafaManejador.findById(ParametrosBD.BURO_USUARIO.getId(), CatParametros.class);
			CatParametros password = (CatParametros) siafaManejador.findById(ParametrosBD.BURO_PASSWORD.getId(), CatParametros.class);
			CatParametros host = (CatParametros) siafaManejador.findById(ParametrosBD.BURO_HOST.getId(), CatParametros.class);
			CatParametros puerto = (CatParametros) siafaManejador.findById(ParametrosBD.BURO_PUERTO.getId(), CatParametros.class);
			
			autenticacionBean.setUsuarioServicioBuro(usuario.getValor());
			autenticacionBean.setPasswordServicioBuro(password.getValor());
			autenticacionBean.setHostServicioBuro(host.getValor());
			autenticacionBean.setPuertoServicioBuro(Integer.parseInt(puerto.getValor()));
			Fisicas personaFisica = (Fisicas) siafaManejador.findById(Long.valueOf(cuestionarioBuroForm.getIdPersona()), Fisicas.class);
			autenticacionBean.setPrimerNombre(personaFisica.getNombre());
			autenticacionBean.setApellidoPaterno(personaFisica.getPaterno());
			autenticacionBean.setApellidoMaterno(personaFisica.getMaterno());
			autenticacionBean.setRfc(personaFisica.getRfc());

			SqlConsultaDomicilios domicilio = domicilioManejador.consultarDomiciliosColonia(Long.valueOf( cuestionarioBuroForm.getIdProsOper()),
					Long.valueOf(cuestionarioBuroForm.getIdRol()), 
					"S", 
					Long.valueOf(cuestionarioBuroForm.getIdPersona()), 
					TipoPersona.getTipoPersonaById(Long.valueOf(cuestionarioBuroForm.getTipoPersona())));

			autenticacionBean.setCodigoPostal(domicilio.getCp().getCp());
			autenticacionBean.setDireccion(Parser.strQuitaAcentos(domicilio.getDomicilio().getCalle()) + " " + domicilio.getDomicilio().getNumeroExt());
			autenticacionBean.setMunicipio(Parser.strQuitaAcentos(domicilio.getCp().getMunicipio()));
			autenticacionBean.setEstado(domicilio.getCp().getCatEstados().getAbreviatura());

			/** ***************************************** */
			// ENVIAR Y GUARDAR CONSULTA A BURO			

//			if (!isAutenticado(getSolicitanteAutenticacion(solicitantesList, buroDeCreditoForm.getSolicitud().getCliente().getIdProsOper()), buroDeCreditoForm.getSolicitante().getIdPersona())) {

				// Consulta por autenticacion				
				CatParametros condicionalTimeOut = (CatParametros) siafaManejador.findById(ParametrosBD.CONDICIONAL_TIME_OUT_BURO_CREDITO.getId(), CatParametros.class);
				String condicionalTime_out = condicionalTimeOut.getValor();
				
				CatParametros timeOut = (CatParametros) siafaManejador.findById(ParametrosBD.TIME_OUT_BURO_CREDITO.getId(), CatParametros.class);
				String time_out = timeOut.getValor();
				
				ConsultaBuro consultaBuro = new ConsultaBuro();
				consultaBuro.enviarConsultaOriginal(autenticacionBean, condicionalTime_out, time_out);

				//SE ASUME QUE realizo correctamente la consulta a buro 
//				tiempo.detener();
//				tiempo.imprimir();
				BurosAutenticados burosAutenticados = buroManejador.guardarConsultaBuro(cuestionarioBuroForm,consultaBuro,
						BuroConstantes.FormaAutenticacion.POR_ORIGINAL.getId());
				
				Prospecto prospectoAnt = new Prospecto();
				prospectoAnt.setId(new ProspectoId());
				prospectoAnt.getId().setCatAccesorios(new CatAccesorios());
				prospectoAnt.getId().getCatAccesorios().setTipoAccesorio(TipoAccesorio.BUROS_AUTENTICADOS.getIdLong());
				prospectoAnt.getId().setCatPersonas(new CatPersonas());
				prospectoAnt.getId().getCatPersonas().setTipoPersona(Long.valueOf(cuestionarioBuroForm.getTipoPersona()));
				prospectoAnt.getId().setCatRoles(new CatRoles());
				prospectoAnt.getId().getCatRoles().setIdRol(Long.valueOf(cuestionarioBuroForm.getIdRol()));
				prospectoAnt.getId().setProspectoOperaciones(new ProspectoOperaciones());
				prospectoAnt.getId().getProspectoOperaciones().setIdProsOper(Long.valueOf( cuestionarioBuroForm.getIdProsOper()));
				prospectoAnt.getId().setIdPersona(Long.valueOf(cuestionarioBuroForm.getIdPersona()));
				
				if(burosAutenticados.getIdAutenticacion()!=null)
					buroCreditoManejador.deshabilitaBuroActual(prospectoAnt, burosAutenticados.getIdAutenticacion());
				
				if (burosAutenticados != null && burosAutenticados.getCatEstatusAutenticacion() != null && !EstatusAutenticacion.AUTENTICADO.getId().equals(burosAutenticados.getCatEstatusAutenticacion().getIdEstatusAutenticacion())) {
					throw new FinanMadridException("error.validacion","No se logró la autenticación, Buro de Crédito regresa la cadena: "+burosAutenticados.getCadRecibida());
				}
		}catch(FinanMadridException fme){
			throw fme;
		} catch (Exception e) {
			Logger.log(Logger.ERROR, "Enviando consulta (en Línea) a socket de BC, " + e.getMessage());
			throw new FinanMadridException("error.general", "Consultando BC, " + e.getMessage());
		} finally {
			buroManejador.buscarReferenciasBuro(cuestionarioBuroForm);
			// Obtener autenticación de persona
			cuestionarioBuroForm.setBuroAutenticado(buroManejador.buscarAutenticacion(cuestionarioBuroForm));
			cuestionarioBuroForm.setForward("EXITO");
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
	
	public void setExpedientesManejador(ExpedientesService expedientesManejador) {
		this.expedientesManejador = expedientesManejador;
	}

	public void setDomicilioManejador(DomiciliosService domicilioManejador) {
		this.domicilioManejador = domicilioManejador;
	}

	public void setBuroCreditoManejador(BuroCreditoService buroCreditoManejador) {
		this.buroCreditoManejador = buroCreditoManejador;
	}
	
}
