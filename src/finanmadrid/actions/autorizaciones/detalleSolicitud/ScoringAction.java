package finanmadrid.actions.autorizaciones.detalleSolicitud;

import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.autorizaciones.consultas.ConsultaSolicitudesPorCriterioAction;
import finanmadrid.beans.autorizaciones.SolicitudAsignadaBean;
import finanmadrid.comun.dominio.buroCredito.scoring.DatosScoringVO;
import finanmadrid.comun.dominio.buroCredito.scoring.DatosSolicitanteVO;
import finanmadrid.comun.dominio.catalogos.StringUtils;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.AutorizacionesConstantes;
import finanmadrid.constantes.AutorizacionesConstantes.AutorizacionOperaciones;
import finanmadrid.constantes.AutorizacionesConstantes.TipoScoring;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.autorizaciones.CreditoService;
import finanmadrid.dominio.autorizaciones.detalleSolicitud.observaciones.ObservacionesService;
import finanmadrid.dominio.autorizaciones.detalleSolicitud.scoring.NvoScoringService;
import finanmadrid.dominio.autorizaciones.detalleSolicitud.scoring.ScoringService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.autorizaciones.AutorizacionBaseForm;
import finanmadrid.forms.autorizaciones.detalleSolicitud.ScoringForm;
import finanmadrid.persistencia.filters.autorizaciones.scoring.CorreoAutorizacionesSqlFilter;
import finanmadrid.persistencia.filters.credito.ConsultaValorBuroMontoPagarSqlFilter;
import finanmadrid.persistencia.pojo.BurosAutenticados;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.Empleos;
import finanmadrid.persistencia.pojo.FmatFtControlScoring;
import finanmadrid.persistencia.pojo.FmatFtScoringTripartito;
import finanmadrid.persistencia.pojo.FmatfCatDictamenTripartito;
import finanmadrid.persistencia.pojo.FmatfTParametrosScoring;
import finanmadrid.persistencia.pojo.NvoScoringOperacion;
import finanmadrid.persistencia.pojo.ObservacionOperaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.RelUsuarioPerfiles;
import finanmadrid.persistencia.pojo.ScoringOperacion;
import finanmadrid.persistencia.pojo.ScoringPerfil;
import finanmadrid.persistencia.pojo.SqlCalidadDatos;
import finanmadrid.persistencia.pojo.ValorDatoBuro;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwConsultaAvales;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.reportes.SqlConsultaValorMontoPagar;
import finanmadrid.persistencia.pojo.tarifas.CondicionesTarifa;
import finanmadrid.persistencia.pojo.tarifas.RelTarifaVariante;
import hildebrando.framework.util.mail.SMTPTempPLD;

@SuppressWarnings("unchecked")
public class ScoringAction extends DetalleSolicitudAction {
	private static final Log log = LogFactory.getLog(ScoringAction.class);
	
	private ScoringService scoringManejador;
	private NvoScoringService nvoScoringManejador;
	private ObservacionesService observacionesManejador;
	private CreditoService creditoManejador;
	@Override
	public void ejecutarOperacion(AutorizacionBaseForm autorizacionBaseForm, HttpSession session, HttpServletRequest request
			, HttpServletResponse response) throws ValidationException, FinanMadridException {		
		ScoringForm scoringForm =  (ScoringForm) autorizacionBaseForm;
		
		Long contadorCalcular = SiafaConstantes.CERO_LONG;
		Long contadorSimularEnganche = SiafaConstantes.CERO_LONG;
		scoringForm.setAction("scoring");
		scoringForm.setForward("scoring");
		String existeCotizacion = ""; 
		loadDetalle(scoringForm, session, request, response);
		
		CatParametros catParametrosCalculadora = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SWITCH_CALCULADORA_SUBPRIME);
		scoringForm.setMostrarCalculadoraSubprime(catParametrosCalculadora.getValor());
		
		CatParametros catParametrosBuro = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SWITCH_BURO_FORMALIZADOR);
		scoringForm.setBuroFormalizador(catParametrosBuro.getValor());
		
		consultarScoring(scoringForm);//scoringForm.getImporteInsolutoOperacionesVigentes()
		consultarScoringNvo(scoringForm);
		//verifica el estatus de la operacion para definir si permite calcular de nuevo o no 
		boolean calcularNvoScoring=validaEstatusPCalculo(scoringForm.getSolicitud().getCliente().getIdProsOper());
				
		DatosScoringVO datosScoring =null;
		boolean mancomunar = (scoringForm.getMancomunar() == null ? false : true);
		
		switch (AutorizacionOperaciones.getIdByDescription(scoringForm.getOp())) {
		case RECALCULAR:
			SolicitudAsignadaBean solicitudAsignadaBean = new  SolicitudAsignadaBean();
			solicitudAsignadaBean.getSolicitudBean().setFechaEntrada("07/04/2017");
			solicitudAsignadaBean.getSolicitudBean().setFechaFinal("19/06/2017");
//			List<SqlSolicitudAsignada> lista = nvoScoringManejador.consultarSolicitudes(solicitudAsignadaBean, 0, 1000);
			
//			int tamanio = lista.size();
//			System.out.println("registros a procesar:" + tamanio);
			//int contador= 0;
//			for(SqlSolicitudAsignada  dato: lista){
				RegistroTiempos tiempo2 = new RegistroTiempos("AUTORIZACIONES_SCORING","RECALCULAR");	
//				SqlSolicitudAsignada item = dato;
				try{
				
//					scoringForm.getSolicitud().getCliente().setIdProsOper(item.getIdProsOper());
					consultarScoringNvo(scoringForm);
					if(scoringForm.getScoringOperacionNvo().getCapacidadPago() != null && scoringForm.getScoringOperacionNvo().getCapacidadPago()!=0.0 )
						mancomunar =true;
//					existeCotizacion = nvoScoringManejador.validarDatosRequeridosScoring(item.getIdProsOper());
					existeCotizacion = nvoScoringManejador.validarDatosRequeridosScoring(scoringForm.getSolicitud().getCliente().getIdProsOper());
	//				borra y llena de nuevo VALOR_DATO_BURO, se quita comentario por que al calcular no se sabe si realizaron la consulta a buro de credito
					if(existeCotizacion.length()==0)
					{
//						if(scoringForm.getSolicitud().getCliente().getIdProsOper().intValue() == 114887 )
							System.out.println("--PROCESA REGISTRO:" + scoringForm.getSolicitud().getCliente().getIdProsOper());
						
//							nvoScoringManejador.extraeDatosBurosAut(scoringForm.getSolicitud().getCliente().getIdProsOper());
//							datosScoring = nvoScoringManejador.construirDatosSolicitante(item.getIdProsOper());
							datosScoring = nvoScoringManejador.construirDatosSolicitante(scoringForm.getSolicitud().getCliente().getIdProsOper());
//							nvoScoringManejador.ejecutarNvoScoringRepro(item.getIdProsOper(),datosScoring,mancomunar);
							nvoScoringManejador.ejecutarNvoScoringRepro(scoringForm.getSolicitud().getCliente().getIdProsOper(),datosScoring,mancomunar);
							//contador++;
	//						consultarScoringNvo(scoringForm);
					}
				}catch ( Exception e){
					e.printStackTrace();
				}
				tiempo2.imprimir();
				
			consultarScoringNvo(scoringForm);
			
			
			break;
		case CALCULAR:
			VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "prospectoOperaciones.idProsOper = ?  ", scoringForm.getSolicitud().getCliente().getIdProsOper());
			
			RegistroTiempos tiempo = new RegistroTiempos("AUTORIZACIONES_SCORING","GUARDAR");
			existeCotizacion = nvoScoringManejador.validarDatosRequeridosScoring(scoringForm.getSolicitud().getCliente().getIdProsOper());	
//			borra y llena de nuevo VALOR_DATO_BURO, se quita comentario por que al calcular no se sabe si realizaron la consulta a buro de credito
			if(existeCotizacion.length()==0)
			{
				nvoScoringManejador.extraeDatosBurosAut(scoringForm.getSolicitud().getCliente().getIdProsOper(),null);
				datosScoring = nvoScoringManejador.construirDatosSolicitante(scoringForm.getSolicitud().getCliente().getIdProsOper());
				nvoScoringManejador.ejecutarNvoScoringAutor(scoringForm.getSolicitud().getCliente().getIdProsOper(),datosScoring,mancomunar);
				
				if("ACTIVO".equals(catParametrosBuro.getValor())) {
					nvoScoringManejador.extraeDatosBurosAutFormaliza(scoringForm.getSolicitud().getCliente().getIdProsOper(),null);
				}
						
			}
			consultarScoringNvo(scoringForm);

			String datoValida = "";
			if(TipoPersona.FISICA.getId().equals(vwClientesProspecto.getTp())){
			
				ObservacionOperaciones observacion = null;
				
				Prospecto prospectoBuro = (Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class, "statusActivo = 'S' and id.catAccesorios.tipoAccesorio = 11 and id.catRoles.idRol = 1 and id.prospectoOperaciones.idProsOper =  ?   ", scoringForm.getSolicitud().getCliente().getIdProsOper());
				if(prospectoBuro!=null){
					if(prospectoBuro.getId().getIdAccesorio()!=null){
						BurosAutenticados burosAutenticados = (BurosAutenticados) siafaManejador.findUniqueByProperties(BurosAutenticados.class, "idAutenticacion = ? ", prospectoBuro.getId().getIdAccesorio());
						if(burosAutenticados.getNumControlBc()!=null){ 
							List<ValorDatoBuro> valorDatoBuroList = (List<ValorDatoBuro>) siafaManejador.findByProperties(ValorDatoBuro.class, "prospectoOperaciones.idProsOper = ? and catRoles.idRol = 1  ", scoringForm.getSolicitud().getCliente().getIdProsOper());
							if(valorDatoBuroList.isEmpty()){
							
								ProspectoOperaciones prospectoOperacion = (ProspectoOperaciones) siafaManejador.findById(scoringForm.getSolicitud().getCliente().getIdProsOper(), ProspectoOperaciones.class);
								Prospecto prospecto = new Prospecto(prospectoOperacion, vwClientesProspecto.getIdPersona(), TipoPersona.FISICA.getId(), null, TipoAccesorio.OBSERVACIONES.getIdLong(), Rol.TITULAR.getIdLong(),
										SiafaConstantes.ACTIVO);
								ObservacionOperaciones observacionOperaciones = observacion(
										"CLIENTE SIN HISTORIAL CREDITICIO,  SE DEBE PRESENTAR  REPORTE DE VISITA OCULAR", scoringForm.getUser(), "", "", "", "", "", "");
								
								scoringForm.setAvisoVisitaOcular("CLIENTE SIN HISTORIAL CREDITICIO,  SE DEBE PRESENTAR  REPORTE DE VISITA OCULAR");
								observacionOperaciones.setObservacion("CLIENTE SIN HISTORIAL CREDITICIO,  SE DEBE PRESENTAR  REPORTE DE VISITA OCULAR");
									
								List<Prospecto> prospectoObservaciones = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class, "statusActivo = 'S' and id.catAccesorios.tipoAccesorio = 16 and id.catRoles.idRol = 1 and id.prospectoOperaciones.idProsOper =  ?   ", scoringForm.getSolicitud().getCliente().getIdProsOper());
								if(!prospectoObservaciones.isEmpty()){
									for (Prospecto element : prospectoObservaciones) {
										observacion = (ObservacionOperaciones) siafaManejador.findById(element.getId().getIdAccesorio(), ObservacionOperaciones.class);
										if("CLIENTE SIN HISTORIAL CREDITICIO,  SE DEBE PRESENTAR  REPORTE DE VISITA OCULAR".equals(observacion.getObservacion())){
											datoValida = "DEBE_GUARDAR";
										}										
									}
								}
								
								
								if("DEBE_GUARDAR".equals(datoValida)){
									CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.DISTANCIA_DIAS_VISITA_OCULAR);

										if(Parser.obtenerDiferenciaDias(new Date(), observacion.getFechaObservacion()) >= new Long(catParametros.getValor())){
											observacionesManejador.guardarObservaciones(observacionOperaciones, prospecto);	
										}										
									
								}else{
									observacionesManejador.guardarObservaciones(observacionOperaciones, prospecto);	
								}
							
							}
						}
					}
				}
			}
			
			if(scoringForm.getSolicitud()!= null){
				if(scoringForm.getSolicitud().getCliente()!= null){
					if(scoringForm.getSolicitud().getCliente().getIdProsOper()!= null){
						//creditoManejador.guardarCreditoBitacora(scoringForm.getSolicitud().getCliente().getIdProsOper(), ModuloCredito.AUTORIZACIONES.getClave(),AccionesCredito.SCORING.getClave());
					}
				}
			}
			
			CatParametros catParametrosA = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.CANDADO_SCORING_TRIPARTITO);
			if("ACTIVO".equals(catParametrosA.getValor())){
				Long cvePerfil = null;
				List<RelUsuarioPerfiles> consultalist = (List<RelUsuarioPerfiles>) siafaManejador.findByProperties
				(RelUsuarioPerfiles.class, "id.catUsuarios.idUsuario = ? ",scoringForm.getUser().getIdUsuario());
				if(!consultalist.isEmpty()){
					for (RelUsuarioPerfiles element : consultalist) {
						cvePerfil = element.getId().getCatPerfiles().getCvePerfil();
					}
				}
				if(SiafaConstantes.PERFIL_ADMINISTRADOR.equals(cvePerfil) || SiafaConstantes.PERFIL_ANALISTA.equals(cvePerfil) || SiafaConstantes.PERFIL_GERENTE_CREDITO.equals(cvePerfil) || SiafaConstantes.PERFIL_DIRECTOR_CREDITO.equals(cvePerfil) || SiafaConstantes.SUPERVISOR_CREDITO.equals(cvePerfil)){
					if(scoringForm.getSolicitud()!= null){
						if(scoringForm.getSolicitud().getCliente()!= null){
							if(scoringForm.getSolicitud().getCliente().getIdProsOper()!= null){
								generarScoringTripartito(scoringForm.getSolicitud().getCliente().getIdProsOper(),scoringForm);	
							}
						}
					}
				}
			}else{
				scoringForm.setEncenderTripartitoVista("INACTIVO");
			}
			 
			 contadorCalcular++;
			 tiempo.imprimir();
			 break;
	
		case SIMULACION_SCORING:
			
			existeCotizacion = nvoScoringManejador.validarDatosRequeridosScoring(scoringForm.getSolicitud().getCliente().getIdProsOper());	
//			borra y llena de nuevo VALOR_DATO_BURO, se quita comentario por que al calcular no se sabe si realizaron la consulta a buro de credito
			if(existeCotizacion.length()==0)
			{
				nvoScoringManejador.extraeDatosBurosAut(scoringForm.getSolicitud().getCliente().getIdProsOper(),null);
				datosScoring = nvoScoringManejador.construirDatosSolicitante(scoringForm.getSolicitud().getCliente().getIdProsOper());
				nvoScoringManejador.ejecutarNvoScoringAutor(scoringForm.getSolicitud().getCliente().getIdProsOper(),datosScoring,mancomunar);
			}
			consultarScoringNvo(scoringForm);
			
			CatParametros catParametrosB = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.CANDADO_SCORING_TRIPARTITO);
			if("ACTIVO".equals(catParametrosB.getValor())){
				Long cvePerfil = null;
				List<RelUsuarioPerfiles> consultalist = (List<RelUsuarioPerfiles>) siafaManejador.findByProperties
				(RelUsuarioPerfiles.class, "id.catUsuarios.idUsuario = ? ",scoringForm.getUser().getIdUsuario());
				if(!consultalist.isEmpty()){
					for (RelUsuarioPerfiles element : consultalist) {
						cvePerfil = element.getId().getCatPerfiles().getCvePerfil();
					}
				}
				if(SiafaConstantes.PERFIL_ADMINISTRADOR.equals(cvePerfil) || SiafaConstantes.PERFIL_ANALISTA.equals(cvePerfil) || SiafaConstantes.PERFIL_GERENTE_CREDITO.equals(cvePerfil) || SiafaConstantes.PERFIL_DIRECTOR_CREDITO.equals(cvePerfil)  || SiafaConstantes.SUPERVISOR_CREDITO.equals(cvePerfil)){
					if(scoringForm.getSolicitud()!= null){
				
						if(scoringForm.getSolicitud()!= null){
							if(scoringForm.getSolicitud().getCliente()!= null){
								if(scoringForm.getSolicitud().getCliente().getIdProsOper()!= null){
									generarScoringTripartito(scoringForm.getSolicitud().getCliente().getIdProsOper(),scoringForm);
									contadorSimularEnganche++;
								}
							}
						}
				
					}
				}
			}else{
				scoringForm.setEncenderTripartitoVista("INACTIVO");
			}
			
		break;
		
		case NOTIFICAR:
			
			VwClientesProspecto vwClientesProspecto2 = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "prospectoOperaciones.idProsOper = ?  ", scoringForm.getSolicitud().getCliente().getIdProsOper());
			ProspectoOperaciones prospectoOperacion = (ProspectoOperaciones) siafaManejador.findById(scoringForm.getSolicitud().getCliente().getIdProsOper(), ProspectoOperaciones.class);
			Prospecto prospecto = new Prospecto(prospectoOperacion, vwClientesProspecto2.getIdPersona(), TipoPersona.FISICA.getId(), null
					, TipoAccesorio.OBSERVACIONES.getIdLong()
					, Rol.TITULAR.getIdLong(),
					SiafaConstantes.ACTIVO);
									ObservacionOperaciones observacionOperaciones = observacion(
					"LA OPERACION FUE APROBADA CON CAMBIO EN CONDICIONES FINANCIERAS", scoringForm.getUser(), "", "", "", "", "", "");

			observacionesManejador.guardarObservaciones(observacionOperaciones, prospecto);
			
			CorreoAutorizacionesSqlFilter filter = new CorreoAutorizacionesSqlFilter(scoringForm.getSolicitud().getCliente().getIdProsOper());
			List<SqlCalidadDatos> datosConsultaLista = (List<SqlCalidadDatos>) filterService.findBySqlFilter(filter/*, paginador.getCurrentIndex(), paginador.getPageSize()*/);
			String asesor="";
			String email="";
			for (SqlCalidadDatos element : datosConsultaLista) {
				asesor = element.getAsesor();
				System.out.print("correo_prueba: "+email);
				email = element.geteMail();
				System.out.println("PRUEBA: "+email);
			}

			
			SMTPTempPLD smtp = new SMTPTempPLD();
			String direccion= email;
			String [] ccp = {"dhernandez@finanmadrid.com.mx"/*,"eazuara@finanmadrid.com.mx"*/}; 
		
			try {
				String encabezado = "Observaciones a su solicitud: "+scoringForm.getSolicitud().getCliente().getIdProsOper()+" ";
				String leyenda = "Estimado Asesor: "+asesor+"  Su solicitud  de credito numero "+scoringForm.getSolicitud().getCliente().getIdProsOper()+", ha sido sancionada como APROBADA con modificacion en las condiciones de plazo o enganche  ";
				//Favor de revisar las nuevas condiciones. Cualquier duda favor de ponerse en comunicacion con el Analista 
				smtp.sendNotificacionAnalisis
				(		  encabezado
						, direccion
						, ccp
						, null
						, null
						, false
						, null
						, null
						, leyenda
						, ""
						,null
						,new Long(0L));
			} catch (Exception e) {
				e.printStackTrace();
			}
			
			scoringForm.setOp("");
			break;
			 
		case REDIRECCIONAR:
			scoringForm.setOp("");
			scoringForm.setForward(ConsultaSolicitudesPorCriterioAction.FORWARD_CONSULTA_POR_CRITERIO);
			break;
		case RECUPERACTAS:
			scoringForm.setForward("scoringCtas");
			consultarScoringNvo(scoringForm);
			if("consTitular".equals(scoringForm.getSubOp())){
				scoringForm.setIdScoringIndividual(scoringForm.getTitular().getIdScoringIndividual());
			}else{
				scoringForm.setIdScoringIndividual(scoringForm.getMejorAval().getIdScoringIndividual());
			}
			
			scoringForm.setCuentasEdicion(nvoScoringManejador.buscarCuentasSolicitante(scoringForm.getIdScoringIndividual()));
			break;
		default:
			if(scoringForm.getScoringOperacionNvo().getCapacidadPago() != null && scoringForm.getScoringOperacionNvo().getCapacidadPago()!=0.0 )
				scoringForm.setMancomunar("N");
			log.info("Usuario: " +scoringForm.getUser().getUsuario() + " - Consultando Scoring de la solicitud "+scoringForm.getSolicitud().getCliente().getIdProsOper()+"...");
			RegistroTiempos tiemp = new RegistroTiempos("AUTORIZACIONES_SCORING","CONSULTAR");
			tiemp.imprimir();
			break;
		}
		
		//valida si no tiene scoring viejo
		if(scoringForm.getScoringOperacion().getIdScoring()==null){
			//si no tiene scoring nuevo
			if(scoringForm.getScoringOperacionNvo().getIdScoring()==null){
				//puede ejecutar scoring nuevo, no hay datos
				scoringForm.setCveScoringNvo(0);//muestra datos vacios 
			}else{//si tiene scoring nuevo
				//si puede hacer calculo nuevo  scoring 
				if(calcularNvoScoring){
					scoringForm.setCveScoringNvo(1);//muestra datos scoring nuevo
				}else{//ya no puede ejecutar scoring nuevo 
					scoringForm.setCveScoringNvo(1);//muestra datos scoring nuevo
				}
			}
		}else{//ya tiene scoring viejo
			//si no tiene scoring nuevo
			if(scoringForm.getScoringOperacionNvo().getIdScoring()==null){
				//si puede hacer calculo nuevo  scoring 
				if(calcularNvoScoring){
					scoringForm.setCveScoringNvo(0);//muestra datos vacios 
				}else{//ya no puede ejecutar scoring nuevo
					scoringForm.setCveScoringNvo(2);//muestra datos scoring viejo
					log.debug("VERIFICAR CASO ");
				}
			}else{//si tiene scoring nuevo
				//si puede hacer calculo nuevo  scoring
				if(calcularNvoScoring){
					scoringForm.setCveScoringNvo(1);//muestra datos scoring nuevo
				}else{
					scoringForm.setCveScoringNvo(1);//muestra datos scoring nuevo
				}
			}
		}
		if(existeCotizacion.length()>0)
			throw new FinanMadridException("error.general", "CALCULO SCORING, " + existeCotizacion);
		
		if(AutorizacionOperaciones.getIdByDescription(scoringForm.getOp()) == AutorizacionOperaciones.CALCULAR){
			if(scoringForm.getImporteInsolutoOperacionesVigentes().doubleValue() > 350000 && 
					scoringForm.getScoringOperacionNvo().getDictamen().getIdDictamen().intValue() ==1 ){
				scoringForm.setRevisaNivelFacultado(true);
			}
		}

		if(AutorizacionOperaciones.getIdByDescription(scoringForm.getOp()) == AutorizacionOperaciones.CALCULAR){
			if(scoringForm.getMontoFinanciado() > 350000&& 
					scoringForm.getScoringOperacionNvo().getDictamen().getIdDictamen().intValue() ==1){
				scoringForm.setRevisaNivelFacultado(true);
			}
		}
		
		
		
		List<RelUsuarioPerfiles> consultalistComercial = (List<RelUsuarioPerfiles>) siafaManejador.findByProperties(RelUsuarioPerfiles.class, "id.catUsuarios.idUsuario = ? ",
				scoringForm.getUser().getIdUsuario());
		if(!consultalistComercial.isEmpty()){
			Long perfilComercial = null;
			for (RelUsuarioPerfiles element : consultalistComercial) {
				perfilComercial = element.getId().getCatPerfiles().getCvePerfil();
			}
			if(new Long(0).equals(perfilComercial) || new Long(113).equals(perfilComercial)|| new Long(114).equals(perfilComercial)  ){
				scoringForm.setVisibleResultadoComercial("VISIBLE_A_COMERCIAL");
				FmatFtScoringTripartito fmatFtScoringTripartito = (FmatFtScoringTripartito) siafaManejador.findUniqueByProperties(FmatFtScoringTripartito.class, 
						"prospectoOperaciones.idProsOper = ?  ", scoringForm.getSolicitud().getCliente().getIdProsOper());
				if(fmatFtScoringTripartito != null){
					if(fmatFtScoringTripartito.getFmatftCatDictamenTripartito() != null){
						scoringForm.setSemaforoPerfilTitular(fmatFtScoringTripartito.getFmatftCatDictamenTripartito().getDescripcion());
					}
				}
			}
		}

	
		
		CatParametros catParametrosC = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.CANDADO_SCORING_TRIPARTITO);
		if("ACTIVO".equals(catParametrosC.getValor())){
			Long cvePerfil = null;
			List<RelUsuarioPerfiles> consultalist = (List<RelUsuarioPerfiles>) siafaManejador.findByProperties
			(RelUsuarioPerfiles.class, "id.catUsuarios.idUsuario = ? ",scoringForm.getUser().getIdUsuario());
			if(!consultalist.isEmpty()){
				for (RelUsuarioPerfiles element : consultalist) {
					cvePerfil = element.getId().getCatPerfiles().getCvePerfil();
				}
			}
			if(SiafaConstantes.PERFIL_ADMINISTRADOR.equals(cvePerfil) || SiafaConstantes.PERFIL_ANALISTA.equals(cvePerfil) || SiafaConstantes.PERFIL_GERENTE_CREDITO.equals(cvePerfil) || SiafaConstantes.PERFIL_DIRECTOR_CREDITO.equals(cvePerfil)  || SiafaConstantes.PERFIL_FORMALIZADOR.equals(cvePerfil)  || SiafaConstantes.SUPERVISOR_CREDITO.equals(cvePerfil)){
				if(scoringForm.getSolicitud()!= null){
			
						if(contadorSimularEnganche.equals(SiafaConstantes.CERO_LONG)){
							inicializarTripartito(scoringForm.getSolicitud().getCliente().getIdProsOper(), scoringForm);
						}
				}
			}
		}else{
			scoringForm.setEncenderTripartitoVista("INACTIVO");
		}
		
		
		scoringForm.setEncenderSubPrime("INACTIVO");
		scoringForm.setEncenderTripartitoNormal("INACTIVO");

		VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
			(VwProsVehiculoCotizacion) siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", scoringForm.getSolicitud().getCliente().getIdProsOper());
		Cotizaciones cotizaciones = 
			(Cotizaciones) siafaManejador.findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
		CondicionesTarifa condicionesTarifa = 
			(CondicionesTarifa) siafaManejador.findUniqueByProperties(CondicionesTarifa.class, "idCondicion = ? ", cotizaciones.getCondicionesTarifa().getIdCondicion());
		List<RelTarifaVariante> relTarifaVarianteList = (List<RelTarifaVariante>) siafaManejador.findByProperties(RelTarifaVariante.class
				, "id.cveTarifa = ? and id.catVariantes.idVariante = 4  ",condicionesTarifa.getCatTarifas().getCveTarifa());
		if(!relTarifaVarianteList.isEmpty()){
			scoringForm.setEncenderSubPrime("ACTIVO");
			CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.SALDOS_VENCIDOS_SCORING_SUBPRIME);
			if("ACTIVO".equals(catParametros.getValor())){
				obtenerTablaSaldosVencidos(scoringForm.getSolicitud().getCliente().getIdProsOper(), "1", scoringForm,contadorCalcular);
				
				if("ACTIVO".equals(catParametrosCalculadora.getValor())) {
					
					NvoScoringOperacion scoringOp = nvoScoringManejador.buscarDatosDictamenOp(scoringForm.getSolicitud().getCliente().getIdProsOper());
					if(scoringOp != null) {
						
						List<FmatFtScoringTripartito> fmatFtScoringTripartitoLista = (List<FmatFtScoringTripartito>) siafaManejador.findByProperties(FmatFtScoringTripartito.class, 
								" prospectoOperaciones.idProsOper = ? ",scoringForm.getSolicitud().getCliente().getIdProsOper());
						
						if(!fmatFtScoringTripartitoLista.isEmpty()) {
							String datos[] =  scoringManejador.obtenerCalculadoraSubprime(scoringForm.getSolicitud().getCliente().getIdProsOper(), "1");
							String datosEngancheMinimo[] =  scoringManejador.obtenerEngancheMinimoSubprime(scoringForm.getSolicitud().getCliente().getIdProsOper(), "1");
								
									if(!"".equals(datosEngancheMinimo[2])) {
										scoringForm.setCalificaViabilidadSubprime("");
										scoringForm.setCalificaPlanSubprime("");
										scoringForm.setCalificaReglasSubprime(datosEngancheMinimo[2]);
										scoringForm.setEngancheMinimoSubprime("");
										scoringForm.setMontoMaximoFinanciar("");
									}else {
										scoringForm.setCalificaViabilidadSubprime((datos[0]==""?"":"Viabilidad: "+datos[0]));
										scoringForm.setCalificaPlanSubprime((datos[1]==""?"":"Plan: "+datos[1]));
										scoringForm.setCalificaReglasSubprime(datosEngancheMinimo[3]);
										if("".equals(datos[1])) {
											scoringForm.setEngancheMinimoSubprime("");
											scoringForm.setMontoMaximoFinanciar("");
										}else {
											scoringForm.setEngancheMinimoSubprime(datosEngancheMinimo[0]);
											scoringForm.setMontoMaximoFinanciar(datosEngancheMinimo[1]);
										}
									}
						}
					}
				}
			}
		}else{
			scoringForm.setEncenderTripartitoNormal("ACTIVO");
			
			if("ACTIVO".equals(catParametrosCalculadora.getValor())) {
				
				NvoScoringOperacion scoringOp = nvoScoringManejador.buscarDatosDictamenOp(scoringForm.getSolicitud().getCliente().getIdProsOper());
				if(scoringOp != null) {
					
					List<FmatFtScoringTripartito> fmatFtScoringTripartitoLista = (List<FmatFtScoringTripartito>) siafaManejador.findByProperties(FmatFtScoringTripartito.class, 
							" prospectoOperaciones.idProsOper = ? ",scoringForm.getSolicitud().getCliente().getIdProsOper());

					if(!fmatFtScoringTripartitoLista.isEmpty()) {
						String datos[] =  scoringManejador.obtenerCalculadoraSubprime(scoringForm.getSolicitud().getCliente().getIdProsOper(), "1");
						String datosEngancheMinimo[] =  scoringManejador.obtenerEngancheMinimoSubprime(scoringForm.getSolicitud().getCliente().getIdProsOper(), "1");
						if(!"".equals(datosEngancheMinimo[2])) {
							scoringForm.setCalificaViabilidadSubprime("");
							scoringForm.setCalificaPlanSubprime("");
							scoringForm.setCalificaReglasSubprime(datosEngancheMinimo[2]);
							scoringForm.setEngancheMinimoSubprime("");
							scoringForm.setMontoMaximoFinanciar("");
						}else {
							scoringForm.setCalificaViabilidadSubprime((datos[0]==""?"":"Viabilidad: "+datos[0]));
							scoringForm.setCalificaPlanSubprime((datos[1]==""?"":"Plan: "+datos[1]));
							scoringForm.setCalificaReglasSubprime(datosEngancheMinimo[3]);
							if("".equals(datos[1])) {
								scoringForm.setEngancheMinimoSubprime("");
								scoringForm.setMontoMaximoFinanciar("");
							}else {
								scoringForm.setEngancheMinimoSubprime(datosEngancheMinimo[0]);
								scoringForm.setMontoMaximoFinanciar(datosEngancheMinimo[1]);
							}
						}						
					}
				}
			}
			
		}
		
	}

	
	private ObservacionOperaciones observacion(String observacion, final CatUsuarios usuario,String referenciasPersonales, String referenciasLaborales, String referenciasAval, String referenciasEstudio,String resultadoBuroMoral,String resultadoTelefonicoMoral) throws FinanMadridException{
		log.debug("Construyendo una observación según la naturaleza de la calificación...");
		try {
			ObservacionOperaciones observacionOperaciones = new ObservacionOperaciones();
			observacionOperaciones.setUsuario(usuario.getUsuario());
			
			StringBuffer stringBuffer = new StringBuffer();

			if (StringUtils.isNotEmpty(observacion)){
				stringBuffer.append(" / COMENTARIOS: " + observacion);
			}
			observacionOperaciones.setObservacion(stringBuffer.toString());
			observacionOperaciones.setReferenciasPersonales(referenciasPersonales);
			observacionOperaciones.setReferenciasLaborales(referenciasLaborales);
			observacionOperaciones.setReferenciasAval(referenciasAval);
			observacionOperaciones.setResultadoEstudioSocio(referenciasEstudio);
			observacionOperaciones.setResultadoBuroMoral(resultadoBuroMoral);
			observacionOperaciones.setResultadoTelefonicoMoral(resultadoTelefonicoMoral);
			
			return observacionOperaciones;	
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Error al construir la observación de la calificación.");
		}
	}
	
	
	/**
	 * Consulta el scoring de la solicitud y sus solicituantes 
	 * 
	 * @param scoringForm
	 * @throws FinanMadridException
	 */	
	private void consultarScoring(final ScoringForm scoringForm) throws FinanMadridException {
		try {
			if (TipoPersona.FISICA.getId().equals(scoringForm.getCliente().getTipoPersona())) {
				ScoringOperacion scoringOperacion = scoringManejador.consultarScoring(scoringForm.getSolicitud().getCliente().getIdProsOper());		
				scoringForm.setScoringOperacion(scoringOperacion);
				scoringForm.setPerfilesList((List<ScoringPerfil>) siafaManejador.findByProperty("scoringOperacion.prospectoOperaciones.idProsOper", scoringForm.getSolicitud().getCliente().getIdProsOper(), ScoringPerfil.class));
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e);
		}
	}
	/**
	 * Consulta el scoring de la solicitud y sus solicituantes 
	 * 
	 * @param scoringForm
	 * @throws FinanMadridException
	 */	
	private void consultarScoringNvo(final ScoringForm scoringForm) throws FinanMadridException {
		try {
			if (TipoPersona.FISICA.getId().equals(scoringForm.getCliente().getTipoPersona())) {
				NvoScoringOperacion scoringOperacionNvo=  nvoScoringManejador.buscarDatosDictamenOp(scoringForm.getSolicitud().getCliente().getIdProsOper());
				
				if(scoringOperacionNvo==null){
					scoringForm.setScoringOperacionNvo(new NvoScoringOperacion ());
					scoringForm.setTitular(new DatosSolicitanteVO());
					scoringForm.setMejorAval(new DatosSolicitanteVO());
					return;
				}
				
				DatosSolicitanteVO titular = nvoScoringManejador.buscarDatosDictamenInd(scoringOperacionNvo, Rol.TITULAR.getIdLong());
				DatosSolicitanteVO mejorAval = nvoScoringManejador.buscarDatosDictamenInd(scoringOperacionNvo, Rol.AVAL.getIdLong());
				
				FmatfTParametrosScoring parametros = nvoScoringManejador.obtenerParametrosScoring();
				
				if(parametros.getCapacidadPago()>= titular.getCapacidadPago()){
					Double MensSugTit =  (titular.getIngresosNetos() - titular.getCompromisosMensuales()) /parametros.getCapacidadPago();
					MensSugTit  = Math.ceil(MensSugTit *100)/100;
					titular.setMensSugerida(MensSugTit);	
				}else
					titular.setMensSugerida(null);	
				
				if(mejorAval !=null){
					if(parametros.getCapacidadPago()>= mejorAval.getCapacidadPago()){
						Double MensSugAval =  (mejorAval.getIngresosNetos() - mejorAval.getCompromisosMensuales()) /parametros.getCapacidadPago();
						MensSugAval = Math.ceil(MensSugAval *100)/100;
						mejorAval.setMensSugerida(MensSugAval);
					}else
						mejorAval.setMensSugerida(null);
				}
					
				scoringForm.setScoringOperacionNvo(scoringOperacionNvo);
				scoringForm.setTitular(titular);
				scoringForm.setMejorAval(mejorAval);
				
				//setea atributo de color 
				scoringForm.setAttrColorOp(scoringOperacionNvo.getDictamen().getAttrColor());
				scoringForm.setAttrColorCP(nvoScoringManejador.generaAtributoColorCP(scoringForm.getScoringOperacionNvo().getCapacidadPago()));
				scoringForm.setMontoFinanciado(nvoScoringManejador.consultarMontoFinanciado(scoringForm.getSolicitud().getCliente().getIdProsOper()));
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e);
		}
	}
	
	/**
	 * obtener tabla de saldos vencidos para scoring subprime
	 * @param idProsOper
	 * @param idRol
	 * @param forma
	 * @throws FinanMadridException
	 */
	private void obtenerTablaSaldosVencidos(Long idProsOper,String idRol, ScoringForm forma,Long contadorCalcular) throws FinanMadridException {
		try {
			Double sumaMontoPagar = 0.0;
			Double sumaMontoPagarPorcentaje = 0.0;
			ConsultaValorBuroMontoPagarSqlFilter  filter = null;
			ProspectoOperaciones prospectoOperacion = (ProspectoOperaciones) siafaManejador.findById(idProsOper, ProspectoOperaciones.class);
			
			FmatFtControlScoring fmatFtControlScoring = (FmatFtControlScoring) siafaManejador.findUniqueByProperties(FmatFtControlScoring.class, "prospectoOperaciones.idProsOper = ? and fmatFtCatTipoScoring.idTipoScoring = ?  ", idProsOper,TipoScoring.SCORING_SUBPRIME_2024_06_18.getClave());
			if(fmatFtControlScoring != null) {
					
				filter =new ConsultaValorBuroMontoPagarSqlFilter(TipoScoring.SCORING_SUBPRIME_2024_06_18,idProsOper,idRol);
				List <SqlConsultaValorMontoPagar> lista = (List <SqlConsultaValorMontoPagar>) filterService.findBySqlFilter(filter);
				if(!lista.isEmpty()){
					forma.setListaSaldosVencidos(lista);
					for (SqlConsultaValorMontoPagar element : lista) {
						if(element != null){
							if(element.getId() != null){
								if(element.getId().getMontoPagar() != null){
									sumaMontoPagar = sumaMontoPagar + element.getId().getMontoPagar();
								}
							}
						}
					}
				}
				
				
			}else {
				
				if( EstatusOperacion.VERIFICADA.getClave().equals(prospectoOperacion.getCatStatusOperacion().getCveStatus()) ||  EstatusOperacion.RECONCIDERAR.getClave().equals(prospectoOperacion.getCatStatusOperacion().getCveStatus()) ||
						EstatusOperacion.RECHAZADO.getClave().equals(prospectoOperacion.getCatStatusOperacion().getCveStatus())||  EstatusOperacion.PARCIAL.getClave().equals(prospectoOperacion.getCatStatusOperacion().getCveStatus())   ||
								EstatusOperacion.PRE_APROBADA.getClave().equals(prospectoOperacion.getCatStatusOperacion().getCveStatus()) ||  EstatusOperacion.CANCELADO.getClave().equals(prospectoOperacion.getCatStatusOperacion().getCveStatus()) ||
										EstatusOperacion.INGRESADA.getClave().equals(prospectoOperacion.getCatStatusOperacion().getCveStatus())  
										|| EstatusOperacion.CONDICIONADA.getClave().equals(prospectoOperacion.getCatStatusOperacion().getCveStatus()) ) {
					
					nvoScoringManejador.guardarControlScoringSubprime(idProsOper,TipoScoring.SCORING_SUBPRIME_2024_06_18);
					
					filter =new ConsultaValorBuroMontoPagarSqlFilter(TipoScoring.SCORING_SUBPRIME_2024_06_18,idProsOper,idRol);
					List <SqlConsultaValorMontoPagar> lista = (List <SqlConsultaValorMontoPagar>) filterService.findBySqlFilter(filter);
					if(!lista.isEmpty()){
						forma.setListaSaldosVencidos(lista);
						for (SqlConsultaValorMontoPagar element : lista) {
							if(element != null){
								if(element.getId() != null){
									if(element.getId().getMontoPagar() != null){
										sumaMontoPagar = sumaMontoPagar + element.getId().getMontoPagar();
									}
								}
							}
						}
					}
			
				}if(EstatusOperacion.APROBADO.getClave().equals(prospectoOperacion.getCatStatusOperacion().getCveStatus())){
					
					if(contadorCalcular > SiafaConstantes.CERO_LONG) {

						nvoScoringManejador.guardarControlScoringSubprime(idProsOper,TipoScoring.SCORING_SUBPRIME_2024_06_18);
						
						filter =new ConsultaValorBuroMontoPagarSqlFilter(TipoScoring.SCORING_SUBPRIME_2024_06_18,idProsOper,idRol);
						List <SqlConsultaValorMontoPagar> lista = (List <SqlConsultaValorMontoPagar>) filterService.findBySqlFilter(filter);
						if(!lista.isEmpty()){
							forma.setListaSaldosVencidos(lista);
							for (SqlConsultaValorMontoPagar element : lista) {
								if(element != null){
									if(element.getId() != null){
										if(element.getId().getMontoPagar() != null){
											sumaMontoPagar = sumaMontoPagar + element.getId().getMontoPagar();
										}
									}
								}
							}
						}
						
					}else {
						
						filter =new ConsultaValorBuroMontoPagarSqlFilter(TipoScoring.SCORING_SUBPRIME_2022_11_01,idProsOper,idRol);
						List <SqlConsultaValorMontoPagar> lista = (List <SqlConsultaValorMontoPagar>) filterService.findBySqlFilter(filter);
						if(!lista.isEmpty()){
							forma.setListaSaldosVencidos(lista);
							for (SqlConsultaValorMontoPagar element : lista) {
								if(element != null){
									if(element.getId() != null){
										if(element.getId().getMontoPagar() != null){
											sumaMontoPagar = sumaMontoPagar + element.getId().getMontoPagar();
										}
									}
								}
							}
						}
						
					}
					
				}else if( EstatusOperacion.ANULADO.getClave().equals(prospectoOperacion.getCatStatusOperacion().getCveStatus()) ||  EstatusOperacion.FALLIDO.getClave().equals(prospectoOperacion.getCatStatusOperacion().getCveStatus()) ||
						EstatusOperacion.FRAUDE_DEL_CLIENTE.getClave().equals(prospectoOperacion.getCatStatusOperacion().getCveStatus())||  EstatusOperacion.FRAUDE_NO_ATRIBUIBLE.getClave().equals(prospectoOperacion.getCatStatusOperacion().getCveStatus())   ||
						EstatusOperacion.IMPRESO.getClave().equals(prospectoOperacion.getCatStatusOperacion().getCveStatus()) ||  EstatusOperacion.JURIDICO.getClave().equals(prospectoOperacion.getCatStatusOperacion().getCveStatus()) ||
								EstatusOperacion.LIQUIDADO.getClave().equals(prospectoOperacion.getCatStatusOperacion().getCveStatus()) || EstatusOperacion.LIQUIDADO_POR_REFINANCIAMIENTO.getClave().equals(prospectoOperacion.getCatStatusOperacion().getCveStatus())  ||
								EstatusOperacion.LIQUIDADO_POR_SINIESTRO.getClave().equals(prospectoOperacion.getCatStatusOperacion().getCveStatus()) || EstatusOperacion.PAGO_PARCIAL_SINIESTRO.getClave().equals(prospectoOperacion.getCatStatusOperacion().getCveStatus())  ||
								EstatusOperacion.SINIESTRO.getClave().equals(prospectoOperacion.getCatStatusOperacion().getCveStatus()) || EstatusOperacion.TERMINADO.getClave().equals(prospectoOperacion.getCatStatusOperacion().getCveStatus())  ||
								EstatusOperacion.VEHICULO_RETIRADO.getClave().equals(prospectoOperacion.getCatStatusOperacion().getCveStatus()) || EstatusOperacion.VENCIDO.getClave().equals(prospectoOperacion.getCatStatusOperacion().getCveStatus()) || 
								EstatusOperacion.VIGENTE.getClave().equals(prospectoOperacion.getCatStatusOperacion().getCveStatus()) || EstatusOperacion.REESTRUCTURADO.getClave().equals(prospectoOperacion.getCatStatusOperacion().getCveStatus())) {
					
					filter =new ConsultaValorBuroMontoPagarSqlFilter(TipoScoring.SCORING_SUBPRIME_2022_11_01,idProsOper,idRol);
					List <SqlConsultaValorMontoPagar> lista = (List <SqlConsultaValorMontoPagar>) filterService.findBySqlFilter(filter);
					if(!lista.isEmpty()){
						forma.setListaSaldosVencidos(lista);
						for (SqlConsultaValorMontoPagar element : lista) {
							if(element != null){
								if(element.getId() != null){
									if(element.getId().getMontoPagar() != null){
										sumaMontoPagar = sumaMontoPagar + element.getId().getMontoPagar();
									}
								}
							}
						}
					}
				}
			}

			
			if(sumaMontoPagar != null){
				sumaMontoPagarPorcentaje = sumaMontoPagar * 6;
				sumaMontoPagarPorcentaje = sumaMontoPagarPorcentaje / 100;
				sumaMontoPagarPorcentaje = Parser.round2(sumaMontoPagarPorcentaje);
			}
			
			forma.setTotalMontoPagarPorcentaje(sumaMontoPagarPorcentaje);
			forma.setTotalMontoPagar(sumaMontoPagar);
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e);
		}
	}
	
	
	private String generarScoringTripartito(Long idProsOper,ScoringForm forma) throws FinanMadridException,ValidationException {
		try {
			Long   puntosScore = SiafaConstantes.CERO_LONG;
			String dictamenCiScoreTitular = "";
			String dictamenVariablesCreditoTitular = "";
			String dictamenVariablesRiesgoTitular = "";
			String dictamenVariablesRiesgoTitularFormaliza = "";
			String semaforoPerfilTitular = "";
			
			if(forma.getEngancheVariable() == null){
				forma.setEngancheVariable("");
			}
			
			forma.setEncenderTripartitoVista("ACTIVO");
			
			CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.FECHA_CI_SCORE_NACIMIENTO_VERSION_20240109);

			Date fechaEntradaRecibida = null;
			Date fechaTripartitoFinal = null;
			
			FmatFtScoringTripartito fmatFtScoringTripartitoDato = (FmatFtScoringTripartito) siafaManejador.findUniqueByProperties(FmatFtScoringTripartito.class, "prospectoOperaciones.idProsOper = ?  ", idProsOper);

			if(fmatFtScoringTripartitoDato == null) {
				fechaTripartitoFinal = Parser.trunc(new Date());
			}else {
				fechaTripartitoFinal = Parser.trunc(fmatFtScoringTripartitoDato.getFecha());
			}
			
			forma.setFechaTripartito("Fecha Tripartito: "+Parser.lnDate(fechaTripartitoFinal));
			
			ProspectoOperaciones prospectoOperacion = (ProspectoOperaciones) siafaManejador.findById(idProsOper, ProspectoOperaciones.class);
			fechaEntradaRecibida = Parser.trunc(prospectoOperacion.getFechaEntrada());
			
			if(fechaEntradaRecibida.after(Parser.mkDate(catParametros.getValor()))) {
				//nuevo CI SCORE
				forma.setDeterminaTipoCiScore("20240109");
				
				CatParametros catParametrosSofipo = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", 
						AutorizacionesConstantes.SWITCH_PROPIETARIO_SOFIPO);
				forma.setDeterminaSofipo(false);
				if("ACTIVO".equals(catParametrosSofipo.getValor())) {
					forma.setDeterminaSofipo(true);
				}
				
				
				
			}else {

				//viejo CI SCORE
				forma.setDeterminaTipoCiScore("20230101");
				
				if((    EstatusOperacion.APROBADO.getClave().equals(prospectoOperacion.getCatStatusOperacion().getCveStatus()) ||
						EstatusOperacion.CONDICIONADA.getClave().equals(prospectoOperacion.getCatStatusOperacion().getCveStatus()) ||
						EstatusOperacion.INGRESADA.getClave().equals(prospectoOperacion.getCatStatusOperacion().getCveStatus()) ||
						EstatusOperacion.PRE_APROBADA.getClave().equals(prospectoOperacion.getCatStatusOperacion().getCveStatus()) ||
						EstatusOperacion.PARCIAL.getClave().equals(prospectoOperacion.getCatStatusOperacion().getCveStatus()) ||
						EstatusOperacion.RECHAZADO.getClave().equals(prospectoOperacion.getCatStatusOperacion().getCveStatus()) ||
						EstatusOperacion.RECONCIDERAR.getClave().equals(prospectoOperacion.getCatStatusOperacion().getCveStatus()) ||
						EstatusOperacion.VERIFICADA.getClave().equals(prospectoOperacion.getCatStatusOperacion().getCveStatus())
						)){
							//nuevo CI SCORE
							forma.setDeterminaTipoCiScore("20240109");
							

							CatParametros catParametrosSofipo = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", 
									AutorizacionesConstantes.SWITCH_PROPIETARIO_SOFIPO);
							forma.setDeterminaSofipo(false);
							if("ACTIVO".equals(catParametrosSofipo.getValor())) {
								forma.setDeterminaSofipo(true);
							}
							
						}else {
							
							if(fechaTripartitoFinal.after(Parser.mkDate(catParametros.getValor()))) {
								//nuevo CI SCORE
								forma.setDeterminaTipoCiScore("20240109");
								
								CatParametros catParametrosSofipo = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", 
										AutorizacionesConstantes.SWITCH_PROPIETARIO_SOFIPO);
								forma.setDeterminaSofipo(false);
								if("ACTIVO".equals(catParametrosSofipo.getValor())) {
									forma.setDeterminaSofipo(true);
								}
								
							}else {
								//viejo CI SCORE
								forma.setDeterminaTipoCiScore("20230101");
							}
							
					   }
			}
			
			
//		  List<Prospecto> prospecto = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio in (11) and statusActivo = 'S' ", idProsOper);
//		  if(!prospecto.isEmpty()){
//			  for (Prospecto element : prospecto) {
//				  if(element.getId()!= null){
//					  if(element.getId().getIdAccesorio() != null){
//						BurosAutenticados buros = (BurosAutenticados) siafaManejador.findUniqueByProperties(BurosAutenticados.class, "idAutenticacion = ? ", element.getId().getIdAccesorio());
//						if(buros==null){
//							throw new ValidationException("error.validacion","la operacion no tiene buro "+idProsOper);
//
//						}else {
//							if(buros.getNumControlBc()== null){
//								throw new ValidationException("error.validacion","la operacion no tiene numero de control bnc "+idProsOper);
//
//							}
//						}					  
//				  }
//				  }
//				  
//					
//			  }
//		  }
			
			NvoScoringOperacion nvoScoringOperacion = (NvoScoringOperacion) siafaManejador.findUniqueByProperties(NvoScoringOperacion.class, " prospectoOperaciones.idProsOper = ? ",
					idProsOper);

			if(nvoScoringOperacion== null){
				throw new ValidationException("error.validacion","no se ha ejecutado Scoring anterior con su buro "+idProsOper);

			}
			
			System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++solicitud: "+idProsOper);
			System.out.println("Arranca Scoring titular 1: ");
			
			if("".equals(forma.getEngancheVariable())){
					FmatFtScoringTripartito fmatFtScoringTripartitoInicial = (FmatFtScoringTripartito) siafaManejador.findUniqueByProperties(FmatFtScoringTripartito.class, "prospectoOperaciones.idProsOper = ?  ", idProsOper);
					if(fmatFtScoringTripartitoInicial!= null){
						fmatFtScoringTripartitoInicial.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
						if("20240109".equals(forma.getDeterminaTipoCiScore())) {
							fmatFtScoringTripartitoInicial.setFecha(new Date());
						}
						siafaManejador.guardar(fmatFtScoringTripartitoInicial);
						
					}else{
						FmatFtScoringTripartito matFtScoringTripartitoNuevo = new FmatFtScoringTripartito();
						matFtScoringTripartitoNuevo.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
						matFtScoringTripartitoNuevo.setFecha(new Date());
						siafaManejador.guardar(matFtScoringTripartitoNuevo);
					}
			}
			
			
			
			VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, 
					" idProsOper = ? ",idProsOper);
			puntosScore = nvoScoringManejador.obtenerEvaluacionFinalScoreTitular(idProsOper,forma.getEngancheVariable(),forma);

			if("20230101".equals(forma.getDeterminaTipoCiScore())) {
				
				if(puntosScore <= 630L){
					dictamenCiScoreTitular = "Rechazado";
				}else if(puntosScore >= 631L && puntosScore <= 675L){
					dictamenCiScoreTitular = "Aprobado_con_Excepcion";
				}else if(puntosScore >= 676L){
					dictamenCiScoreTitular = "Aprobado";
				}				
			}else if("20240109".equals(forma.getDeterminaTipoCiScore())) {
				
				
				CatParametros catParametrosSofipo = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", 
						AutorizacionesConstantes.SWITCH_PROPIETARIO_SOFIPO);
				forma.setDeterminaSofipo(false);
				if("ACTIVO".equals(catParametrosSofipo.getValor())) {
					
					if(puntosScore <= 650L){
						dictamenCiScoreTitular = "Rechazado";
					}else if(puntosScore >= 651L && puntosScore <= 725L){
						dictamenCiScoreTitular = "Aprobado_con_Excepcion";
					}else if(puntosScore >= 726L){
						dictamenCiScoreTitular = "Aprobado";
					}
					
				}else {
					if(puntosScore <= 625L){
						dictamenCiScoreTitular = "Rechazado";
					}else if(puntosScore >= 626L && puntosScore <= 645L){
						dictamenCiScoreTitular = "Aprobado_con_Excepcion";
					}else if(puntosScore >= 646L){
						dictamenCiScoreTitular = "Aprobado";
					}
				}
					
			
			}else{
				
				CatParametros catParametrosSofipo = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", 
						AutorizacionesConstantes.SWITCH_PROPIETARIO_SOFIPO);
				forma.setDeterminaSofipo(false);
				if("ACTIVO".equals(catParametrosSofipo.getValor())) {
					
					if(puntosScore <= 650L){
						dictamenCiScoreTitular = "Rechazado";
					}else if(puntosScore >= 651L && puntosScore <= 725L){
						dictamenCiScoreTitular = "Aprobado_con_Excepcion";
					}else if(puntosScore >= 726L){
						dictamenCiScoreTitular = "Aprobado";
					}
					
				}else {
					if(puntosScore <= 625L){
						dictamenCiScoreTitular = "Rechazado";
					}else if(puntosScore >= 626L && puntosScore <= 645L){
						dictamenCiScoreTitular = "Aprobado_con_Excepcion";
					}else if(puntosScore >= 646L){
						dictamenCiScoreTitular = "Aprobado";
					}
				}
			}
			
			
		
			forma.setPuntosScore(puntosScore.toString()); 
			System.out.println("puntosScore: "+puntosScore.toString()+"dictamenCiScoreTitular: "+dictamenCiScoreTitular+" puntos: "+puntosScore.toString());
			
			System.out.println("Arranca Scoring titular 2: ");
			dictamenVariablesCreditoTitular = nvoScoringManejador.obtenerVariablesCreditoTitular(idProsOper,"1",vwClientesProspecto.getIdPersona(),forma);
			
			System.out.println("Arranca Scoring titular 3: ");
			dictamenVariablesRiesgoTitular = nvoScoringManejador.obtenerEvaluacionFinalVariablesRiesgoTitular(idProsOper,"1",vwClientesProspecto.getIdPersona(),forma);

			CatParametros catParametrosBuro = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SWITCH_BURO_FORMALIZADOR);
			if("ACTIVO".equals(catParametrosBuro.getValor())) {
				System.out.println("Arranca Scoring titular formaliza 3: ");
				dictamenVariablesRiesgoTitularFormaliza = nvoScoringManejador.obtenerEvaluacionFinalVariablesRiesgoTitularFormaliza(idProsOper,"1",vwClientesProspecto.getIdPersona(),forma);
			}

			
			System.out.println("Arranca Scoring titular Definitivo: ");
			if(dictamenVariablesCreditoTitular.equals("Credito_Viable") && dictamenVariablesRiesgoTitular.equals("Perfil_Bueno") && dictamenCiScoreTitular.equals("Aprobado") ){
				semaforoPerfilTitular = "CUMPLE_VARIABLES_DE_DECISION";
			}else if(dictamenVariablesCreditoTitular.equals("Credito_Viable") && dictamenVariablesRiesgoTitular.equals("Perfil_Medio") && dictamenCiScoreTitular.equals("Aprobado") ){
				semaforoPerfilTitular = "CUMPLE_VARIABLES_DE_DECISION";
			}else if(dictamenVariablesCreditoTitular.equals("Credito_Viable") && dictamenVariablesRiesgoTitular.equals("Perfil_Riesgoso") && dictamenCiScoreTitular.equals("Aprobado") ){
				semaforoPerfilTitular = "SE_REQUIERE_UNA_VALIDACION_DE_ANALISIS";
			}else if(dictamenVariablesCreditoTitular.equals("Credito_Viable") && dictamenVariablesRiesgoTitular.equals("Perfil_Bueno") && dictamenCiScoreTitular.equals("Aprobado_con_Excepcion") ){
				semaforoPerfilTitular = "SE_REQUIERE_UNA_VALIDACION_DE_ANALISIS";
			}else if(dictamenVariablesCreditoTitular.equals("Credito_Viable") && dictamenVariablesRiesgoTitular.equals("Perfil_Medio") && dictamenCiScoreTitular.equals("Aprobado_con_Excepcion") ){
				semaforoPerfilTitular = "SE_REQUIERE_UNA_VALIDACION_DE_ANALISIS";
			}else if(dictamenVariablesCreditoTitular.equals("Credito_Viable") && dictamenVariablesRiesgoTitular.equals("Perfil_Riesgoso") && dictamenCiScoreTitular.equals("Aprobado_con_Excepcion") ){
				semaforoPerfilTitular = "SE_REQUIERE_UNA_VALIDACION_DE_ANALISIS";
			}else if(dictamenVariablesCreditoTitular.equals("Credito_Viable") && dictamenVariablesRiesgoTitular.equals("Perfil_Bueno") && dictamenCiScoreTitular.equals("Rechazado") ){
				semaforoPerfilTitular = "NO_CUMPLE_VARIABLES_DE_DECISION";
			}else if(dictamenVariablesCreditoTitular.equals("Credito_Viable") && dictamenVariablesRiesgoTitular.equals("Perfil_Medio") && dictamenCiScoreTitular.equals("Rechazado") ){
				semaforoPerfilTitular = "NO_CUMPLE_VARIABLES_DE_DECISION";
			}else if(dictamenVariablesCreditoTitular.equals("Credito_Viable") && dictamenVariablesRiesgoTitular.equals("Perfil_Riesgoso") && dictamenCiScoreTitular.equals("Rechazado") ){
				semaforoPerfilTitular = "NO_CUMPLE_VARIABLES_DE_DECISION";
			}else if(dictamenVariablesCreditoTitular.equals("Sujeto_a_Revision") && dictamenVariablesRiesgoTitular.equals("Perfil_Bueno") && dictamenCiScoreTitular.equals("Aprobado") ){
				semaforoPerfilTitular = "CUMPLE_VARIABLES_DE_DECISION";
			}else if(dictamenVariablesCreditoTitular.equals("Sujeto_a_Revision") && dictamenVariablesRiesgoTitular.equals("Perfil_Medio") && dictamenCiScoreTitular.equals("Aprobado") ){
				semaforoPerfilTitular = "CUMPLE_VARIABLES_DE_DECISION";
			}else if(dictamenVariablesCreditoTitular.equals("Sujeto_a_Revision") && dictamenVariablesRiesgoTitular.equals("Perfil_Riesgoso") && dictamenCiScoreTitular.equals("Aprobado") ){
				semaforoPerfilTitular = "SE_REQUIERE_UNA_VALIDACION_DE_ANALISIS";
			}else if(dictamenVariablesCreditoTitular.equals("Sujeto_a_Revision") && dictamenVariablesRiesgoTitular.equals("Perfil_Bueno") && dictamenCiScoreTitular.equals("Aprobado_con_Excepcion") ){
				semaforoPerfilTitular = "SE_REQUIERE_UNA_VALIDACION_DE_ANALISIS";
			}else if(dictamenVariablesCreditoTitular.equals("Sujeto_a_Revision") && dictamenVariablesRiesgoTitular.equals("Perfil_Medio") && dictamenCiScoreTitular.equals("Aprobado_con_Excepcion") ){
				semaforoPerfilTitular = "SE_REQUIERE_UNA_VALIDACION_DE_ANALISIS";
			}else if(dictamenVariablesCreditoTitular.equals("Sujeto_a_Revision") && dictamenVariablesRiesgoTitular.equals("Perfil_Riesgoso") && dictamenCiScoreTitular.equals("Aprobado_con_Excepcion") ){
				semaforoPerfilTitular = "NO_CUMPLE_VARIABLES_DE_DECISION";
			}else if(dictamenVariablesCreditoTitular.equals("Sujeto_a_Revision") && dictamenVariablesRiesgoTitular.equals("Perfil_Bueno") && dictamenCiScoreTitular.equals("Rechazado") ){
				semaforoPerfilTitular = "NO_CUMPLE_VARIABLES_DE_DECISION";
			}else if(dictamenVariablesCreditoTitular.equals("Sujeto_a_Revision") && dictamenVariablesRiesgoTitular.equals("Perfil_Medio") && dictamenCiScoreTitular.equals("Rechazado") ){
				semaforoPerfilTitular = "NO_CUMPLE_VARIABLES_DE_DECISION";
			}else if(dictamenVariablesCreditoTitular.equals("Sujeto_a_Revision") && dictamenVariablesRiesgoTitular.equals("Perfil_Riesgoso") && dictamenCiScoreTitular.equals("Rechazado") ){
				semaforoPerfilTitular = "NO_CUMPLE_VARIABLES_DE_DECISION";
			}else if(dictamenVariablesCreditoTitular.equals("Rechazo") && dictamenVariablesRiesgoTitular.equals("Perfil_Bueno") && dictamenCiScoreTitular.equals("Aprobado") ){
				semaforoPerfilTitular = "NO_CUMPLE_VARIABLES_DE_DECISION";
			}else if(dictamenVariablesCreditoTitular.equals("Rechazo") && dictamenVariablesRiesgoTitular.equals("Perfil_Medio") && dictamenCiScoreTitular.equals("Aprobado") ){
				semaforoPerfilTitular = "NO_CUMPLE_VARIABLES_DE_DECISION";
			}else if(dictamenVariablesCreditoTitular.equals("Rechazo") && dictamenVariablesRiesgoTitular.equals("Perfil_Riesgoso") && dictamenCiScoreTitular.equals("Aprobado") ){
				semaforoPerfilTitular = "NO_CUMPLE_VARIABLES_DE_DECISION";
			}else if(dictamenVariablesCreditoTitular.equals("Rechazo") && dictamenVariablesRiesgoTitular.equals("Perfil_Bueno") && dictamenCiScoreTitular.equals("Aprobado_con_Excepcion") ){
				semaforoPerfilTitular = "NO_CUMPLE_VARIABLES_DE_DECISION";
			}else if(dictamenVariablesCreditoTitular.equals("Rechazo") && dictamenVariablesRiesgoTitular.equals("Perfil_Medio") && dictamenCiScoreTitular.equals("Aprobado_con_Excepcion") ){
				semaforoPerfilTitular = "NO_CUMPLE_VARIABLES_DE_DECISION";
			}else if(dictamenVariablesCreditoTitular.equals("Rechazo") && dictamenVariablesRiesgoTitular.equals("Perfil_Riesgoso") && dictamenCiScoreTitular.equals("Aprobado_con_Excepcion") ){
				semaforoPerfilTitular = "NO_CUMPLE_VARIABLES_DE_DECISION";
			}else if(dictamenVariablesCreditoTitular.equals("Rechazo") && dictamenVariablesRiesgoTitular.equals("Perfil_Bueno") && dictamenCiScoreTitular.equals("Rechazado") ){
				semaforoPerfilTitular = "NO_CUMPLE_VARIABLES_DE_DECISION";
			}else if(dictamenVariablesCreditoTitular.equals("Rechazo") && dictamenVariablesRiesgoTitular.equals("Perfil_Medio") && dictamenCiScoreTitular.equals("Rechazado") ){
				semaforoPerfilTitular = "NO_CUMPLE_VARIABLES_DE_DECISION";
			}else if(dictamenVariablesCreditoTitular.equals("Rechazo") && dictamenVariablesRiesgoTitular.equals("Perfil_Riesgoso") && dictamenCiScoreTitular.equals("Rechazado") ){
				semaforoPerfilTitular = "NO_CUMPLE_VARIABLES_DE_DECISION";
			}
			
			forma.setDictamenCiScoreTitular(dictamenCiScoreTitular);
			forma.setDictamenVariablesCreditoTitular(dictamenVariablesCreditoTitular);
			forma.setDictamenVariablesRiesgoTitular(dictamenVariablesRiesgoTitular);
			forma.setDictamenVariablesRiesgoTitularFormaliza(dictamenVariablesRiesgoTitularFormaliza);
			forma.setSemaforoPerfilTitular("SEMAFORO: "+semaforoPerfilTitular);
			System.out.println("Resultado Final titular: "+semaforoPerfilTitular);
			
			//List<String> semaforoPerfilAval = new ArrayList<String>();
			String semaforoPerfilAval = "";
			//List<String> dictamenVariablesCreditoAval = new ArrayList<String>();
			String dictamenVariablesCreditoAvales = "";
			
			//List<String> dictamenVariablesRiesgoAval = new ArrayList<String>();
			String dictamenVariablesRiesgoAvales = "";
			
			List<VwConsultaAvales> vwAvalesProspectoLista = (List<VwConsultaAvales>) siafaManejador.findByProperties(VwConsultaAvales.class, 
					" id.idProsOper = ? and id.statusActivo = 'S' order by id.idPersona asc ",idProsOper);
			
			System.out.println("Arranca Scoring Aval ");
			if(nvoScoringOperacion.getMejorAvalista()!=null){
				if(nvoScoringOperacion.getMejorAvalista().getIdPersona()!=null){
					if(!vwAvalesProspectoLista.isEmpty()){
						for (VwConsultaAvales element : vwAvalesProspectoLista) {
							if(nvoScoringOperacion.getMejorAvalista().getIdPersona().equals(element.getId().getIdPersona())){
								System.out.println("Arranca Scoring aval 1: ");
								dictamenVariablesCreditoAvales = nvoScoringManejador.obtenerVariablesCreditoTitular(idProsOper,"2",element.getId().getIdPersona(),forma);
								//dictamenVariablesCreditoAval.add(dictamenVariablesCreditoAvales);
								
								//System.out.println("Arranca Scoring aval 2: ");
								//dictamenVariablesRiesgoAvales =  nvoScoringManejador.obtenerEvaluacionFinalVariablesRiesgoTitular(idProsOper,"2",element.getIdPersona(),forma);
								//dictamenVariablesRiesgoAval.add(dictamenVariablesRiesgoAvales);
							}
						}
					}
				}
			}
			
			
//			if(dictamenVariablesCreditoAvales.equals("Credito_Viable") && dictamenVariablesRiesgoAvales.equals("Perfil_Bueno")){
//				semaforoPerfilAval = "VIABLE";
//			}else if(dictamenVariablesCreditoAvales.equals("Credito_Viable") && dictamenVariablesRiesgoAvales.equals("Perfil_Medio")){
//				semaforoPerfilAval = "VIABLE";
//			}else if(dictamenVariablesCreditoAvales.equals("Credito_Viable") && dictamenVariablesRiesgoAvales.equals("Perfil_Riesgoso")){
//				semaforoPerfilAval = "VIABLE_SUJETO_A_REVISION_DE_ANALISIS_POR_PRESENTAR_CARACTERISTICAS_DE_RIESGOS";
//			}else if(dictamenVariablesCreditoAvales.equals("Sujeto_a_Revision") && dictamenVariablesRiesgoAvales.equals("Perfil_Bueno")){
//				semaforoPerfilAval = "VIABLE";
//			}else if(dictamenVariablesCreditoAvales.equals("Sujeto_a_Revision") && dictamenVariablesRiesgoAvales.equals("Perfil_Medio")){
//				semaforoPerfilAval = "VIABLE";
//			}else if(dictamenVariablesCreditoAvales.equals("Sujeto_a_Revision") && dictamenVariablesRiesgoAvales.equals("Perfil_Riesgoso")){
//				semaforoPerfilAval = "VIABLE_SUJETO_A_REVISION_DE_ANALISIS_POR_PRESENTAR_CARACTERISTICAS_DE_RIESGOS";
//			}else if(dictamenVariablesCreditoAvales.equals("Rechazo") && dictamenVariablesRiesgoAvales.equals("Perfil_Bueno")){
//				semaforoPerfilAval = "RECHAZO";
//			}else if(dictamenVariablesCreditoAvales.equals("Rechazo") && dictamenVariablesRiesgoAvales.equals("Perfil_Medio")){
//				semaforoPerfilAval = "RECHAZO";
//			}else if(dictamenVariablesCreditoAvales.equals("Rechazo") && dictamenVariablesRiesgoAvales.equals("Perfil_Riesgoso")){
//				semaforoPerfilAval = "RECHAZO";
//			}
			
			forma.setDictamenVariablesCreditoAvales(dictamenVariablesCreditoAvales);
			forma.setDictamenVariablesRiesgoAvales(dictamenVariablesRiesgoAvales);
			forma.setSemaforoPerfilAval("SEMAFORO: "+semaforoPerfilAval);
			
			Long idSemaforoPerfilTitular = null;
			if("CUMPLE_VARIABLES_DE_DECISION".equals(semaforoPerfilTitular)){
				idSemaforoPerfilTitular = SiafaConstantes.UNO_LONG;
			}else if("SE_REQUIERE_UNA_VALIDACION_DE_ANALISIS".equals(semaforoPerfilTitular)){
				idSemaforoPerfilTitular = SiafaConstantes.DOS_LONG;
			}else if("NO_CUMPLE_VARIABLES_DE_DECISION".equals(semaforoPerfilTitular)){
				idSemaforoPerfilTitular = SiafaConstantes.TRES_LONG;
			}
//			else if("RECHAZO".equals(semaforoPerfilTitular)){
//				idSemaforoPerfilTitular = SiafaConstantes.TRES_LONG;
//			}
			
			Long idSemaforoPerfilAval = null;
			if("VIABLE".equals(semaforoPerfilAval)){
				idSemaforoPerfilAval =  SiafaConstantes.UNO_LONG;
			}else if("VIABLE_SUJETO_A_REVISION_DE_ANALISIS_POR_PRESENTAR_CARACTERISTICAS_DE_RIESGOS".equals(semaforoPerfilAval)){
				idSemaforoPerfilAval =  SiafaConstantes.DOS_LONG;
			}else if("RECHAZO".equals(semaforoPerfilAval)){
				idSemaforoPerfilAval =  SiafaConstantes.TRES_LONG;
			}
			
			if("".equals(forma.getEngancheVariable())){
				FmatFtScoringTripartito fmatFtScoringTripartito = (FmatFtScoringTripartito) siafaManejador.findUniqueByProperties(FmatFtScoringTripartito.class, "prospectoOperaciones.idProsOper = ?  ", idProsOper);
				if(fmatFtScoringTripartito!= null){
					fmatFtScoringTripartito.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
					
					if("20240109".equals(forma.getDeterminaTipoCiScore())) {
						fmatFtScoringTripartito.setFecha(new Date());
					}
					
					fmatFtScoringTripartito.setDictamenCiScoreTitular(dictamenCiScoreTitular);
					fmatFtScoringTripartito.setPuntosScore(puntosScore);
					
					
					fmatFtScoringTripartito.setScoringVariablesCreditoTitular(dictamenVariablesCreditoTitular);
					fmatFtScoringTripartito.setScoringVariablesRiesgoTitular(dictamenVariablesRiesgoTitular);
					fmatFtScoringTripartito.setScoringVariablesRiesgoTitularFormaliza(dictamenVariablesRiesgoTitularFormaliza);
					
					if(idSemaforoPerfilTitular != null){
						fmatFtScoringTripartito.setFmatftCatDictamenTripartito(new FmatfCatDictamenTripartito(idSemaforoPerfilTitular));
					}
					fmatFtScoringTripartito.setScoringVariablesCreditoAval(dictamenVariablesCreditoAvales);
					fmatFtScoringTripartito.setScoringVariablesRiesgoAval(dictamenVariablesRiesgoAvales);
					if(idSemaforoPerfilAval != null){
						fmatFtScoringTripartito.setFmatftCatDictamenTripartitoAval(new FmatfCatDictamenTripartito(idSemaforoPerfilAval));
					}
					siafaManejador.guardar(fmatFtScoringTripartito);
					
				}else{
					
					FmatFtScoringTripartito matFtScoringTripartitoNuevo = new FmatFtScoringTripartito();
					matFtScoringTripartitoNuevo.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
					matFtScoringTripartitoNuevo.setFecha(new Date());
					
					matFtScoringTripartitoNuevo.setDictamenCiScoreTitular(dictamenCiScoreTitular);
					matFtScoringTripartitoNuevo.setPuntosScore(puntosScore);
					
					matFtScoringTripartitoNuevo.setScoringVariablesCreditoTitular(dictamenVariablesCreditoTitular);
					matFtScoringTripartitoNuevo.setScoringVariablesRiesgoTitular(dictamenVariablesRiesgoTitular);
					matFtScoringTripartitoNuevo.setScoringVariablesRiesgoTitularFormaliza(dictamenVariablesRiesgoTitularFormaliza);
					
					if(idSemaforoPerfilTitular != null){
						matFtScoringTripartitoNuevo.setFmatftCatDictamenTripartito(new FmatfCatDictamenTripartito(idSemaforoPerfilTitular));
					}
					matFtScoringTripartitoNuevo.setScoringVariablesCreditoAval(dictamenVariablesCreditoAvales);
					matFtScoringTripartitoNuevo.setScoringVariablesRiesgoAval(dictamenVariablesRiesgoAvales);
					
					if(idSemaforoPerfilAval != null){
						matFtScoringTripartitoNuevo.setFmatftCatDictamenTripartitoAval(new FmatfCatDictamenTripartito(idSemaforoPerfilAval));
					}
					siafaManejador.guardar(matFtScoringTripartitoNuevo);
				}
			}
			forma.setEngancheVariable("");
			
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e);
		}
		return null;
	}
	
	
	private void inicializarTripartito(Long idProsOper,ScoringForm forma) throws FinanMadridException {
		try {
			forma.setEncenderTripartitoVista("ACTIVO");
			
			CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.FECHA_CI_SCORE_NACIMIENTO_VERSION_20240109);
			
			Date fechaEntradaRecibida = null;
			Date fechaTripartitoFinal = null;
			
			FmatFtScoringTripartito fmatFtScoringTripartitoDato = (FmatFtScoringTripartito) siafaManejador.findUniqueByProperties(FmatFtScoringTripartito.class, "prospectoOperaciones.idProsOper = ?  ", idProsOper);
			
			if(fmatFtScoringTripartitoDato == null) {
				fechaTripartitoFinal = Parser.trunc(new Date());
			}else {
				fechaTripartitoFinal = Parser.trunc(fmatFtScoringTripartitoDato.getFecha());
			}
			
			forma.setFechaTripartito("Fecha Tripartito: "+Parser.lnDate(fechaTripartitoFinal));
			
			ProspectoOperaciones prospectoOperacion = (ProspectoOperaciones) siafaManejador.findById(idProsOper, ProspectoOperaciones.class);
			fechaEntradaRecibida = Parser.trunc(prospectoOperacion.getFechaEntrada());
			
			if(fechaEntradaRecibida.after(Parser.mkDate(catParametros.getValor()))) {
				//nuevo CI SCORE
				forma.setDeterminaTipoCiScore("20240109");
				

				CatParametros catParametrosSofipo = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", 
						AutorizacionesConstantes.SWITCH_PROPIETARIO_SOFIPO);
				forma.setDeterminaSofipo(false);
				if("ACTIVO".equals(catParametrosSofipo.getValor())) {
					forma.setDeterminaSofipo(true);
				}
			}else {

				//viejo CI SCORE
				forma.setDeterminaTipoCiScore("20230101");
				
				if(fmatFtScoringTripartitoDato != null) {
					if(fmatFtScoringTripartitoDato.getIdTripartito() != null) {
						
							if(fmatFtScoringTripartitoDato.getClienteRepetitivoPuntos() != null) {
								
								if((    EstatusOperacion.APROBADO.getClave().equals(prospectoOperacion.getCatStatusOperacion().getCveStatus()) ||
										EstatusOperacion.CONDICIONADA.getClave().equals(prospectoOperacion.getCatStatusOperacion().getCveStatus()) ||
										EstatusOperacion.INGRESADA.getClave().equals(prospectoOperacion.getCatStatusOperacion().getCveStatus()) ||
										EstatusOperacion.PRE_APROBADA.getClave().equals(prospectoOperacion.getCatStatusOperacion().getCveStatus()) ||
										EstatusOperacion.PARCIAL.getClave().equals(prospectoOperacion.getCatStatusOperacion().getCveStatus()) ||
										EstatusOperacion.RECHAZADO.getClave().equals(prospectoOperacion.getCatStatusOperacion().getCveStatus()) ||
										EstatusOperacion.RECONCIDERAR.getClave().equals(prospectoOperacion.getCatStatusOperacion().getCveStatus()) ||
										EstatusOperacion.VERIFICADA.getClave().equals(prospectoOperacion.getCatStatusOperacion().getCveStatus())
										)){
											//nuevo CI SCORE
											forma.setDeterminaTipoCiScore("20240109");

											CatParametros catParametrosSofipo = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", 
													AutorizacionesConstantes.SWITCH_PROPIETARIO_SOFIPO);
											forma.setDeterminaSofipo(false);
											if("ACTIVO".equals(catParametrosSofipo.getValor())) {
												forma.setDeterminaSofipo(true);
											}
										}else {
											
											if(fechaTripartitoFinal.after(Parser.mkDate(catParametros.getValor()))) {
												//nuevo CI SCORE
												forma.setDeterminaTipoCiScore("20240109");
												

												CatParametros catParametrosSofipo = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", 
														AutorizacionesConstantes.SWITCH_PROPIETARIO_SOFIPO);
												forma.setDeterminaSofipo(false);
												if("ACTIVO".equals(catParametrosSofipo.getValor())) {
													forma.setDeterminaSofipo(true);
												}
											}else {
												//viejo CI SCORE
												forma.setDeterminaTipoCiScore("20230101");
											}
											
										}								
								
							}else {
								//viejo CI SCORE
								forma.setDeterminaTipoCiScore("20230101");
							}
					}
				}
			}
			
			FmatFtScoringTripartito fmatFtScoringTripartito = (FmatFtScoringTripartito) siafaManejador.findUniqueByProperties(FmatFtScoringTripartito.class, "prospectoOperaciones.idProsOper = ?  ", idProsOper);
			if(fmatFtScoringTripartito!= null){
				
				
				Domicilios domicilios = null;
				List<Prospecto> prospectoLista = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class, "id.catRoles.idRol = "+"1"+" and id.catAccesorios.tipoAccesorio = 1 " +
						"  and statusActivo = 'S' and id.prospectoOperaciones.idProsOper =  ?",idProsOper);
				if(!prospectoLista.isEmpty()){
					for (Prospecto element : prospectoLista) {
						domicilios = (Domicilios) siafaManejador.findUniqueByProperties(Domicilios.class, " idDomicilio = ? ",element.getId().getIdAccesorio());
					}
				}

				Empleos empleos = null;
				List<Prospecto> prospectoListaB = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class, "id.catRoles.idRol = "+"1"+" and id.catAccesorios.tipoAccesorio = 3" +
						"  and statusActivo = 'S' and id.prospectoOperaciones.idProsOper =  ?",idProsOper);
				if(!prospectoListaB.isEmpty()){
					for (Prospecto element : prospectoListaB) {
						empleos = (Empleos) siafaManejador.findUniqueByProperties(Empleos.class, " idEmpleo = ? ",element.getId().getIdAccesorio());
					}
				}
				
				Domicilios domiciliosAval = null;
				Empleos empleosAval = null;
				
				List<Prospecto> prospectoListaAvalBaseValida = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class, "id.catRoles.idRol = "+"2"+" and id.catAccesorios.tipoAccesorio in (4,9)" +
						"  and statusActivo = 'S' and id.prospectoOperaciones.idProsOper =  ?",idProsOper);
				if(!prospectoListaAvalBaseValida.isEmpty()){
					
						List<Prospecto> prospectoListaAval = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class, "id.catRoles.idRol = "+"2"+" and id.catAccesorios.tipoAccesorio = 1 " +
								"  and statusActivo = 'S' and id.prospectoOperaciones.idProsOper =  ?",idProsOper);
						if(!prospectoListaAval.isEmpty()){
							for (Prospecto element : prospectoListaAval) {
								domiciliosAval = (Domicilios) siafaManejador.findUniqueByProperties(Domicilios.class, " idDomicilio = ? ",element.getId().getIdAccesorio());
							}
						}
						
						List<Prospecto> prospectoListaBAval = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class, "id.catRoles.idRol = "+"2"+" and id.catAccesorios.tipoAccesorio = 3" +
								"  and statusActivo = 'S' and id.prospectoOperaciones.idProsOper =  ?",idProsOper);
						if(!prospectoListaBAval.isEmpty()){
							for (Prospecto element : prospectoListaBAval) {
								empleosAval = (Empleos) siafaManejador.findUniqueByProperties(Empleos.class, " idEmpleo = ? ",element.getId().getIdAccesorio());
							}
						}
				}

				

				
				
				forma.setDictamenCiScoreTitular(fmatFtScoringTripartito.getDictamenCiScoreTitular());
				forma.setDictamenCiScoreTitular(fmatFtScoringTripartito.getDictamenCiScoreTitular());
				forma.setDictamenVariablesCreditoTitular((fmatFtScoringTripartito.getScoringVariablesCreditoTitular()==null?"":fmatFtScoringTripartito.getScoringVariablesCreditoTitular()));
				forma.setDictamenVariablesRiesgoTitular((fmatFtScoringTripartito.getScoringVariablesRiesgoTitular()==null?"":fmatFtScoringTripartito.getScoringVariablesRiesgoTitular()));
				forma.setDictamenVariablesRiesgoTitularFormaliza((fmatFtScoringTripartito.getScoringVariablesRiesgoTitularFormaliza()==null?"":fmatFtScoringTripartito.getScoringVariablesRiesgoTitularFormaliza()));
				forma.setSemaforoPerfilTitular((fmatFtScoringTripartito.getFmatftCatDictamenTripartito()==null?"":fmatFtScoringTripartito.getFmatftCatDictamenTripartito().getDescripcion()));
				forma.setDictamenVariablesCreditoAvales((fmatFtScoringTripartito.getScoringVariablesCreditoAval()==null?"":fmatFtScoringTripartito.getScoringVariablesCreditoAval()));
				forma.setDictamenVariablesRiesgoAvales((fmatFtScoringTripartito.getScoringVariablesRiesgoAval()==null?"":fmatFtScoringTripartito.getScoringVariablesRiesgoAval()));
				forma.setSemaforoPerfilAval((fmatFtScoringTripartito.getFmatftCatDictamenTripartitoAval()==null?"":fmatFtScoringTripartito.getFmatftCatDictamenTripartitoAval().getDescripcion()));
				forma.setPuntosScore((fmatFtScoringTripartito.getPuntosScore()==null?"":fmatFtScoringTripartito.getPuntosScore().toString()));
				
				forma.setTipo_empleo((fmatFtScoringTripartito.getTipo_empleo()==null?"":fmatFtScoringTripartito.getTipo_empleo()));
				forma.setTipo_empleo_puntos((fmatFtScoringTripartito.getTipo_empleo_puntos()==null?0L:fmatFtScoringTripartito.getTipo_empleo_puntos()));
				forma.setArraigo_laboral(empleos.getAniosLaborados()+" Años "+(empleos.getMesesLaborados()==null?0L:empleos.getMesesLaborados())+" Meses");
				forma.setArraigo_laboral_puntos((fmatFtScoringTripartito.getArraigo_laboral_puntos()==null?0L:fmatFtScoringTripartito.getArraigo_laboral_puntos()));
				forma.setEnganche((fmatFtScoringTripartito.getEnganche()==null?0.0:fmatFtScoringTripartito.getEnganche()));
				forma.setEnganche_puntos((fmatFtScoringTripartito.getEnganche_puntos()==null?0L:fmatFtScoringTripartito.getEnganche_puntos()));
				forma.setCapacidad_pago((fmatFtScoringTripartito.getCapacidad_pago()==null?0L:fmatFtScoringTripartito.getCapacidad_pago()));
				forma.setCapacidad_pago_puntos((fmatFtScoringTripartito.getCapacidad_pago_puntos()==null?0L:fmatFtScoringTripartito.getCapacidad_pago_puntos()));
				forma.setBc_score((fmatFtScoringTripartito.getBc_score()==null?0L:fmatFtScoringTripartito.getBc_score()));
				forma.setBc_score_puntos((fmatFtScoringTripartito.getBc_score_puntos()==null?0L:fmatFtScoringTripartito.getBc_score_puntos()));
				forma.setEstado_domicilio((fmatFtScoringTripartito.getEstado_domicilio()==null?"":fmatFtScoringTripartito.getEstado_domicilio()));
				forma.setEstado_domicilio_puntos((fmatFtScoringTripartito.getEstado_domicilio_puntos()==null?0L:fmatFtScoringTripartito.getEstado_domicilio_puntos()));
				
				
				forma.setEdad((fmatFtScoringTripartito.getEdad()==null?"":fmatFtScoringTripartito.getEdad().toString()));
				forma.setEdadPuntos((fmatFtScoringTripartito.getEdadPuntos()==null?0L:fmatFtScoringTripartito.getEdadPuntos()));
				forma.setMontoFinanciar((fmatFtScoringTripartito.getImporteFinanciado()==null?"": Parser.toMoneda(fmatFtScoringTripartito.getImporteFinanciado())));
				forma.setMontoFinanciarPuntos((fmatFtScoringTripartito.getImporteFinanciadoPuntos()==null?0L:fmatFtScoringTripartito.getImporteFinanciadoPuntos()));
				forma.setClienteRepetitivo((fmatFtScoringTripartito.getClienteRepetitivo()==null?"":fmatFtScoringTripartito.getClienteRepetitivo()));
				forma.setClienteRepetitivoPuntos((fmatFtScoringTripartito.getClienteRepetitivoPuntos()==null?0L:fmatFtScoringTripartito.getClienteRepetitivoPuntos()));
				
				
				
				forma.setCredito_arraigo_empleo(empleos.getAniosLaborados()+" Años "+(empleos.getMesesLaborados()==null?0L:empleos.getMesesLaborados())+" Meses");
				forma.setCredito_arraigo_empleo_puntos((fmatFtScoringTripartito.getCredito_arraigo_empleo_puntos()==null?"":fmatFtScoringTripartito.getCredito_arraigo_empleo_puntos()));
				
				forma.setCredito_arraigo_vivienda(domicilios.getAniosResidencia()+" Años "+(domicilios.getMesesResidencia()==null?0L:domicilios.getMesesResidencia())+" Meses");
				forma.setCredito_arraigo_vivienda_puntos((fmatFtScoringTripartito.getCredito_arraigo_vivienda_puntos()==null?"":fmatFtScoringTripartito.getCredito_arraigo_vivienda_puntos()));
				
				forma.setCredito_capacidad_pago((fmatFtScoringTripartito.getCredito_capacidad_pago()==null?0L:fmatFtScoringTripartito.getCredito_capacidad_pago()));
				forma.setCredito_capacidad_pago_puntos((fmatFtScoringTripartito.getCredito_capacidad_pago_puntos()==null?"":fmatFtScoringTripartito.getCredito_capacidad_pago_puntos()));
				forma.setCredito_comportamiento_bc((fmatFtScoringTripartito.getCredito_comportamiento_bc()==null?"":fmatFtScoringTripartito.getCredito_comportamiento_bc()));
				forma.setCredito_comportamiento_bc_puntos((fmatFtScoringTripartito.getCredito_comportamiento_bc_puntos()==null?"":fmatFtScoringTripartito.getCredito_comportamiento_bc_puntos()));
				forma.setCredito_edad((fmatFtScoringTripartito.getCredito_edad()==null?"":fmatFtScoringTripartito.getCredito_edad()+" Años"));
				forma.setCredito_edad_puntos((fmatFtScoringTripartito.getCredito_edad_puntos()==null?"":fmatFtScoringTripartito.getCredito_edad_puntos()));
				
				forma.setRiesgo_consulta_3_ultimos_meses((fmatFtScoringTripartito.getRiesgo_consulta_3_ultimos_meses()==null?0L:fmatFtScoringTripartito.getRiesgo_consulta_3_ultimos_meses()));
				forma.setRiesgo_consulta_3_ultimos_meses_puntos((fmatFtScoringTripartito.getRiesgo_consulta_3_ultimos_meses_puntos()==null?"":fmatFtScoringTripartito.getRiesgo_consulta_3_ultimos_meses_puntos()));
				forma.setRiesgo_consumidor_final_60_dias((fmatFtScoringTripartito.getRiesgo_consumidor_final_60_dias()==null?0L:fmatFtScoringTripartito.getRiesgo_consumidor_final_60_dias()));
				forma.setRiesgo_consumidor_final_60_diasc_puntos((fmatFtScoringTripartito.getRiesgo_consumidor_final_60_diasc_puntos()==null?"":fmatFtScoringTripartito.getRiesgo_consumidor_final_60_diasc_puntos()));
				forma.setRiesgo_lineas_revolventes((fmatFtScoringTripartito.getRiesgo_lineas_revolventes()==null?0L:fmatFtScoringTripartito.getRiesgo_lineas_revolventes()));
				forma.setRiesgo_lineas_revolventes_puntos((fmatFtScoringTripartito.getRiesgo_lineas_revolventes_puntos()==null?"":fmatFtScoringTripartito.getRiesgo_lineas_revolventes_puntos()));
				forma.setRiesgo_cuentas_nuevas_3_meses((fmatFtScoringTripartito.getRiesgo_cuentas_nuevas_3_meses()==null?0L:fmatFtScoringTripartito.getRiesgo_cuentas_nuevas_3_meses()));
				forma.setRiesgo_cuentas_nuevas_3_meses_puntos((fmatFtScoringTripartito.getRiesgo_cuentas_nuevas_3_meses_puntos()==null?"":fmatFtScoringTripartito.getRiesgo_cuentas_nuevas_3_meses_puntos()));

				forma.setRiesgoConsulta3UltimosMesesFormaliza((fmatFtScoringTripartito.getRiesgoConsulta3UltimosMesesFormaliza()==null?0L:fmatFtScoringTripartito.getRiesgoConsulta3UltimosMesesFormaliza()));
				forma.setRiesgoConsulta3UltimosMesesFormalizaPuntos((fmatFtScoringTripartito.getRiesgoConsulta3UltimosMesesFormalizaPuntos()==null?"":fmatFtScoringTripartito.getRiesgoConsulta3UltimosMesesFormalizaPuntos()));
				forma.setRiesgoConsumidorFinal60DiasFormaliza((fmatFtScoringTripartito.getRiesgoConsumidorFinal60DiasFormaliza()==null?0L:fmatFtScoringTripartito.getRiesgoConsumidorFinal60DiasFormaliza()));
				forma.setRiesgoConsumidorFinal60DiasFormalizaPuntos((fmatFtScoringTripartito.getRiesgoConsumidorFinal60DiasFormalizaPuntos()==null?"":fmatFtScoringTripartito.getRiesgoConsumidorFinal60DiasFormalizaPuntos()));
				forma.setRiesgoLineasRevolventesFormaliza((fmatFtScoringTripartito.getRiesgoLineasRevolventesFormaliza()==null?0L:fmatFtScoringTripartito.getRiesgoLineasRevolventesFormaliza()));
				forma.setRiesgoLineasRevolventesFormalizaPuntos((fmatFtScoringTripartito.getRiesgoLineasRevolventesFormalizaPuntos()==null?"":fmatFtScoringTripartito.getRiesgoLineasRevolventesFormalizaPuntos()));
				forma.setRiesgoCuentasNuevas3MesesFormaliza((fmatFtScoringTripartito.getRiesgoCuentasNuevas3MesesFormaliza()==null?0L:fmatFtScoringTripartito.getRiesgoCuentasNuevas3MesesFormaliza()));
				forma.setRiesgoCuentasNuevas3MesesFormalizaPuntos((fmatFtScoringTripartito.getRiesgoCuentasNuevas3MesesFormalizaPuntos()==null?"":fmatFtScoringTripartito.getRiesgoCuentasNuevas3MesesFormalizaPuntos()));
				
				forma.setAval((fmatFtScoringTripartito.getAval()== null?"NO":fmatFtScoringTripartito.getAval()));
				forma.setAvalPuntos((fmatFtScoringTripartito.getAvalPuntos()==null?0L:fmatFtScoringTripartito.getAvalPuntos()));
				
				if(empleosAval!= null){
					forma.setAval_credito_arraigo_empleo((empleosAval.getAniosLaborados()+" Años "+(empleosAval.getMesesLaborados()==null?0L:empleosAval.getMesesLaborados())+" Meses"));
					forma.setAval_credito_arraigo_empleo_puntos((fmatFtScoringTripartito.getAval_credito_arraigo_empleo_puntos()==null?"":fmatFtScoringTripartito.getAval_credito_arraigo_empleo_puntos()));
					
				}
				
				if(domiciliosAval != null){
					forma.setAval_credito_arraigo_vivienda((domiciliosAval.getAniosResidencia()+" Años "+(domiciliosAval.getMesesResidencia()==null?0L:domiciliosAval.getMesesResidencia())+" Meses"));
					forma.setAval_credito_arraigo_vivienda_puntos((fmatFtScoringTripartito.getAval_credito_arraigo_vivienda_puntos()==null?"":fmatFtScoringTripartito.getAval_credito_arraigo_vivienda_puntos()));
				}
				
				if(fmatFtScoringTripartito.getAval_credito_capacidad_pago()!=null){
					forma.setAval_credito_capacidad_pago((fmatFtScoringTripartito.getAval_credito_capacidad_pago()==null?0L:fmatFtScoringTripartito.getAval_credito_capacidad_pago()));
				}else{
					forma.setAval_credito_capacidad_pago(fmatFtScoringTripartito.getAval_credito_capacidad_pago());
				}
				
				forma.setAval_credito_capacidad_pago_puntos((fmatFtScoringTripartito.getAval_credito_capacidad_pago_puntos()==null?"":fmatFtScoringTripartito.getAval_credito_capacidad_pago_puntos()));
				forma.setAval_credito_comportamiento_bc((fmatFtScoringTripartito.getAval_credito_comportamiento_bc()==null?"":fmatFtScoringTripartito.getAval_credito_comportamiento_bc()));
				forma.setAval_credito_comportamiento_bc_puntos((fmatFtScoringTripartito.getAval_credito_comportamiento_bc_puntos()==null?"":fmatFtScoringTripartito.getAval_credito_comportamiento_bc_puntos()));
				forma.setAval_credito_edad((fmatFtScoringTripartito.getAval_credito_edad()==null?"":fmatFtScoringTripartito.getAval_credito_edad()+" Años"));
				forma.setAval_credito_edad_puntos((fmatFtScoringTripartito.getAval_credito_edad_puntos()==null?"":fmatFtScoringTripartito.getAval_credito_edad_puntos()));
				
				forma.setAval_riesgo_consulta_3_ultimos_meses((fmatFtScoringTripartito.getAval_riesgo_consulta_3_ultimos_meses()==null?0L:fmatFtScoringTripartito.getAval_riesgo_consulta_3_ultimos_meses()));
				forma.setAval_riesgo_consulta_3_ultimos_meses_puntos((fmatFtScoringTripartito.getAval_riesgo_consulta_3_ultimos_meses_puntos()==null?"":fmatFtScoringTripartito.getAval_riesgo_consulta_3_ultimos_meses_puntos()));
				forma.setAval_riesgo_consumidor_final_60_dias((fmatFtScoringTripartito.getAval_riesgo_consumidor_final_60_dias()==null?0L:fmatFtScoringTripartito.getAval_riesgo_consumidor_final_60_dias()));
				forma.setAval_riesgo_consumidor_final_60_diasc_puntos((fmatFtScoringTripartito.getAval_riesgo_consumidor_final_60_diasc_puntos()==null?"":fmatFtScoringTripartito.getAval_riesgo_consumidor_final_60_diasc_puntos()));
				forma.setAval_riesgo_lineas_revolventes((fmatFtScoringTripartito.getAval_riesgo_lineas_revolventes()==null?0L:fmatFtScoringTripartito.getAval_riesgo_lineas_revolventes()));
				forma.setAval_riesgo_lineas_revolventes_puntos((fmatFtScoringTripartito.getAval_riesgo_lineas_revolventes_puntos()==null?"":fmatFtScoringTripartito.getAval_riesgo_lineas_revolventes_puntos()));
				forma.setAval_riesgo_cuentas_nuevas_3_meses((fmatFtScoringTripartito.getAval_riesgo_cuentas_nuevas_3_meses()==null?0L:fmatFtScoringTripartito.getAval_riesgo_cuentas_nuevas_3_meses()));
				forma.setAval_riesgo_cuentas_nuevas_3_meses_puntos((fmatFtScoringTripartito.getAval_riesgo_cuentas_nuevas_3_meses_puntos()==null?"":fmatFtScoringTripartito.getAval_riesgo_cuentas_nuevas_3_meses_puntos()));

				
				
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e);
		}
	}
	
		
	private boolean validaEstatusPCalculo(Long idProsoper) throws FinanMadridException {
		try {
				return nvoScoringManejador.validarStatusesOp(idProsoper);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e);
		}
	}
	public void setScoringManejador(ScoringService scoringManejador) {
		this.scoringManejador = scoringManejador;
	}


	public void setNvoScoringManejador(NvoScoringService nvoScoringManejador) {
		this.nvoScoringManejador = nvoScoringManejador;
	}


	public void setObservacionesManejador(
			ObservacionesService observacionesManejador) {
		this.observacionesManejador = observacionesManejador;
	}

	public void setCreditoManejador(CreditoService creditoManejador) {
		this.creditoManejador = creditoManejador;
	}

}
