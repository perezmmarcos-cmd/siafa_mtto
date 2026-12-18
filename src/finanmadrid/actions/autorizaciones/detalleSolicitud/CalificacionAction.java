package finanmadrid.actions.autorizaciones.detalleSolicitud;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.logger.RegistroTiempos;
import org.hibernate.criterion.Order;

import finanmadrid.actions.autorizaciones.consultas.ConsultaSolicitudesPorCriterioAction;
import finanmadrid.beans.consulta.DocumentumBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.AutorizacionesConstantes;
import finanmadrid.constantes.AutorizacionesConstantes.AutorizacionOperaciones;
import finanmadrid.constantes.AutorizacionesConstantes.TipoAprobacionAutorizaciones;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.autorizaciones.CreditoService;
import finanmadrid.dominio.autorizaciones.detalleSolicitud.CalificarService;
import finanmadrid.dominio.autorizaciones.detalleSolicitud.observaciones.ObservacionesService;
import finanmadrid.dominio.expedientes.ExpedientesService;
import finanmadrid.dominio.seguros.SegurosService;
import finanmadrid.dominio.solicitud.DatosUnidadService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.autorizaciones.AutorizacionBaseForm;
import finanmadrid.forms.autorizaciones.detalleSolicitud.CalificacionForm;
import finanmadrid.persistencia.ext.pojo.SaldosImpagadosExt.CamposSaldosImpagados;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.pojo.BurosAutenticados;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatStatusOperacion;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.FmatFtEstatusAnalisis;
import finanmadrid.persistencia.pojo.FmatFtExpedienteCibanco;
import finanmadrid.persistencia.pojo.FmatFtScoringTripartito;
import finanmadrid.persistencia.pojo.FmatfTCalidadBitacora;
import finanmadrid.persistencia.pojo.FmatftCatTipoAprobacion;
import finanmadrid.persistencia.pojo.InfEconomicaMoral;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.ValorDatoBuro;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwMontoFinanciado;
import hildebrando.framework.util.CalcularRFC;
import hildebrando.framework.util.OperacionesUtil;

/**
 * 
 * @author amarroqu
 */
public class CalificacionAction extends DetalleSolicitudAction {
	private static final Log log = LogFactory.getLog(CalificacionAction.class);
	
	public static final String FORWARD_CALIFICACION = "calificacion";
	
	private DatosUnidadService datosUnidadManejador;
	private CalificarService calificarManejador;
	private CreditoService creditoManejador;
	private ObservacionesService observacionesManejador;
	private ExpedientesService expedientesManejador;
	private SegurosService segurosManejador;
	
	@SuppressWarnings("unchecked")
	@Override
	public void ejecutarOperacion(AutorizacionBaseForm autorizacionBaseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) 
			throws FinanMadridException,ValidationException {
		RegistroTiempos tiempo = new RegistroTiempos("AUTORIZACIONES_CALIFICAR","CONSULTAR");
		tiempo.start();
		loadDetalle(autorizacionBaseForm, session, request, response);
		CalificacionForm calificacionForm = (CalificacionForm) autorizacionBaseForm;	
		long idProsOper = calificacionForm.getSolicitud().getIdProsOper(); 
		calificacionForm.setAction("calificacion");;
		VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "prospectoOperaciones.idProsOper = ?  ", idProsOper);
		
		calificacionForm.setActivarAprobacionCalidadCalifica(false);
		CatParametros catParametrosAprobacionCalidad = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SWITCH_APROBACION_CALIDAD_DATOS);
		if("ACTIVO".equals(catParametrosAprobacionCalidad.getValor())) {
			if(TipoPersona.FISICA.getId().equals(vwClientesProspecto.getTp())) {
				calificacionForm.setActivarAprobacionCalidadCalifica(true);
			}
		}
		
//		CatParametros catParametros = (CatParametros)  siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.PERFILES_CERRAR_APROBACION);
//		final String[] perfilesEliminan = catParametros.getValor().split(",");
//	
//		List<RelUsuarioPerfiles> relUsuarioPerfiles = (List<RelUsuarioPerfiles>) siafaManejador.findByProperties(RelUsuarioPerfiles.class,"id.catUsuarios.idUsuario = ? ",autorizacionBaseForm.getUser().getIdUsuario());
//		for (RelUsuarioPerfiles element : relUsuarioPerfiles) {
//			for (int i = 0; i < perfilesEliminan.length; i++) {
//				if(perfilesEliminan[i].equals(element.getId().getCatPerfiles().getCvePerfil().toString())){
//					calificacionForm.setCerrarAprobacion("ACTIVO");
//				}
//			}
//		}
		
		
		if(TipoPersona.FISICA.getId().equals(vwClientesProspecto.getTp())){
			Prospecto prospectoBuro = (Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class, "statusActivo = 'S' and id.catAccesorios.tipoAccesorio = 11 and id.catRoles.idRol = 1 and id.prospectoOperaciones.idProsOper =  ?   ", idProsOper);
			if(prospectoBuro!=null){
				if(prospectoBuro.getId().getIdAccesorio()!=null){
					BurosAutenticados burosAutenticados = (BurosAutenticados) siafaManejador.findUniqueByProperties(BurosAutenticados.class, "idAutenticacion = ? ", prospectoBuro.getId().getIdAccesorio());
					if(burosAutenticados!=null)
						if(burosAutenticados.getNumControlBc()!=null){
							List<ValorDatoBuro> valorDatoBuroList = (List<ValorDatoBuro>) siafaManejador.findByProperties(ValorDatoBuro.class, "prospectoOperaciones.idProsOper = ?  ", idProsOper);
							if(valorDatoBuroList.isEmpty()){
								calificacionForm.setAvisoVisitaOcular("CLIENTE SIN HISTORIAL CREDITICIO,  SE DEBE PRESENTAR  REPORTE DE VISITA OCULAR");
							}
					}
				}
			}
		}

		ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findById(idProsOper, ProspectoOperaciones.class);
//		if(prospectoOperaciones!= null) {
//			if(prospectoOperaciones.getCatStatusOperacion() != null) {
//				if(prospectoOperaciones.getCatStatusOperacion().getCveStatus() != null) {
//					calificacionForm.setEstatusHastaAhora(prospectoOperaciones.getCatStatusOperacion().getCveStatus());
//				}
//			}
//		}
		
		calificacionForm.setProspectoOperaciones(prospectoOperaciones);
		consultarEstadisticasPrescriptor(prospectoOperaciones.getDatosPerNiveles(), calificacionForm);		
		calificacionForm.setDatosUnidad(datosUnidadManejador.consultarDatosDeUnidad(prospectoOperaciones));
		calificacionForm.getEstatusList().add(new CatStatusOperacion(0l,SiafaConstantes.ELEMENTO_SELECCIONAR));
		calificacionForm.getEstatusList().addAll(calificarManejador.obtenerEstatusValidoPorEstatus(prospectoOperaciones.getCatStatusOperacion()));
		
		if("ACTIVO".equals(catParametrosAprobacionCalidad.getValor())) {
			if(!"ACTIVO".equals(calificacionForm.getModoAprobacion())) {
				if(!calificacionForm.getEstatusList().isEmpty()) {
					if(TipoPersona.FISICA.getId().equals(vwClientesProspecto.getTp())) {
						for (CatStatusOperacion element : calificacionForm.getEstatusList()) {
							if(EstatusOperacion.APROBADO.getClave().equals(element.getCveStatus())) {
								element.setDescripcion("PARA_APROBACION_CD");
							}
						}
					}
				}			
			}
		}
		
		if (CalcularRFC.isRfcFisico(prospectoOperaciones.getRfc())){
			calificacionForm.setTipoPersona(TipoPersona.FISICA);
			calificacionForm.setExcepcionList(  calificarManejador.obtenerCatalogoMotivos(1));
		} else {
			calificacionForm.setTipoPersona(TipoPersona.MORAL);
			calificacionForm.setExcepcionList(  calificarManejador.obtenerCatalogoMotivos(2));
		}
		calificacionForm.setPerfilExcepcionList(calificarManejador.obtenerCatalogoPerfiles());
		

		tiempo.detener();
		tiempo.imprimir();

		calificacionForm.setAction(FORWARD_CALIFICACION);
		calificacionForm.setForward(FORWARD_CALIFICACION);
		int hayExcepcion = 0;
		if(!"".equals(calificacionForm.getHayExcepcion()) &&calificacionForm.getHayExcepcion()!=null){
			hayExcepcion = new Integer(calificacionForm.getHayExcepcion()).intValue();
		}
		
		if(!TipoPersona.FISICA.getId().equals(vwClientesProspecto.getTp())){
			InfEconomicaMoral info = new  InfEconomicaMoral();
			info= calificarManejador.consultarInfomacionEconomicaMoral(prospectoOperaciones,
					calificacionForm.getCliente().getIdPersona(), 1L);
			
			if(info!=null) {
				calificacionForm.setValorCapacidadPago(info.getValorCapacidadPago());	
				calificacionForm.setAttrColorCP(
						calificarManejador.generaAtributoColorCP(
								calificacionForm.getValorCapacidadPago()));
				
			}
		}
		
		calificacionForm.setTipoAprobacionList(catalogosService.getCatalogoComoClaveDescripcion(FmatftCatTipoAprobacion.class, "idTipoAprobacion", "descripcion", Order.asc("descripcion")));
		
		FmatFtScoringTripartito fmatFtScoringTripartito = (FmatFtScoringTripartito) siafaManejador.findUniqueByProperties(FmatFtScoringTripartito.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
		if(fmatFtScoringTripartito != null) {
			if(fmatFtScoringTripartito.getFmatftCatTipoAprobacion() != null) {
				if(fmatFtScoringTripartito.getFmatftCatTipoAprobacion() != null) {
					if(fmatFtScoringTripartito.getFmatftCatTipoAprobacion().getIdTipoAprobacion() != null) {
						calificacionForm.setComboTipoAprobacion(fmatFtScoringTripartito.getFmatftCatTipoAprobacion().getIdTipoAprobacion());
					}
				}
			}
		}
		
		//guarda excepcion
		
		switch (AutorizacionOperaciones.getIdByDescription(calificacionForm.getSubOp())) {
			case GUARDAR:
				RegistroTiempos tiemp = new RegistroTiempos("AUTORIZACIONES_CALIFICAR","GUARDAR");
				tiemp.start();
				
				if(validacionTiempoCalificacionVsTripartito(fmatFtScoringTripartito, calificacionForm.getCatStatusOperacion().getCveStatus(), vwClientesProspecto.getTp())) {
					throw new ValidationException("error.validacion","antes de aprobar, calcular y validar el resultado del scoring");
				}
				
				if(guardarTipoAprobacion(idProsOper, calificacionForm.getComboTipoAprobacion(), calificacionForm.getCatStatusOperacion().getCveStatus(), vwClientesProspecto.getTp())) {
					throw new ValidationException("error.validacion","debe seleccionar el tipo de aprobacion");
				}
				
				
				if("ACTIVO".equals(catParametrosAprobacionCalidad.getValor())) {
					if(TipoPersona.MORAL.getId().equals(vwClientesProspecto.getTp())) {
						if(calificacionForm.getCatStatusOperacion() != null){
							if(calificacionForm.getCatStatusOperacion().getCveStatus() != null){
								if(SiafaConstantes.statusOperacionAprobada.equals(calificacionForm.getCatStatusOperacion().getCveStatus())){
								
									FmatfTCalidadBitacora fmatfTCalidadBitacora = (FmatfTCalidadBitacora) siafaManejador.findUniqueByProperties(FmatfTCalidadBitacora.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
									if(fmatfTCalidadBitacora!=null){
										if(!new Long(7L).equals(fmatfTCalidadBitacora.getFmatfTCatStatusCalidad().getIdCatStatusCalidad())){
											throw new ValidationException("error.validacion","Calidad de Datos no ha liberado la solicitud");
										}
									}else{
										throw new ValidationException("error.validacion","Calidad de Datos no ha liberado la solicitud");
									}
								
								}
							}				
						}	
					}
				}else {
					
					if(calificacionForm.getCatStatusOperacion() != null){
						if(calificacionForm.getCatStatusOperacion().getCveStatus() != null){
							if(SiafaConstantes.statusOperacionAprobada.equals(calificacionForm.getCatStatusOperacion().getCveStatus())){
								FmatfTCalidadBitacora fmatfTCalidadBitacora = (FmatfTCalidadBitacora) siafaManejador.findUniqueByProperties(FmatfTCalidadBitacora.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
								if(fmatfTCalidadBitacora!=null){
									if(!new Long(7L).equals(fmatfTCalidadBitacora.getFmatfTCatStatusCalidad().getIdCatStatusCalidad())){
										throw new ValidationException("error.validacion","Calidad de Datos no ha liberado la solicitud");
									}
								}else{
									throw new ValidationException("error.validacion","Calidad de Datos no ha liberado la solicitud");
								}
							}
						}
					}
				}
				
				CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.SWITCH_EDAD_SEGURO_VIDA);
				if("ACTIVO".equals(catParametros.getValor())) {
					if(calificacionForm!= null) {
						if(calificacionForm.getCatStatusOperacion() != null) {
							if(calificacionForm.getCatStatusOperacion().getCveStatus() != null) {
								if(EstatusOperacion.APROBADO.getClave().equals(calificacionForm.getCatStatusOperacion().getCveStatus())) {
									if(segurosManejador.validarEdadParaSeguroVida(idProsOper)) {
										throw new ValidationException("error.validacion","El cliente ha rebasado el limite de edad respecto al seguro de vida; debe volver a cotizar ...");
									}
								}
							}
						}
					}
				}
				
				CatParametros catParametrosCalidad = (CatParametros)  siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.APROBACION_DOCUMENTO_CALIDAD);
				if("ACTIVO".equals(catParametrosCalidad.getValor())){
					
					if(calificacionForm!= null) {
						if(calificacionForm.getCatStatusOperacion() != null) {
							if(calificacionForm.getCatStatusOperacion().getCveStatus() != null) {
								if(EstatusOperacion.APROBADO.getClave().equals(calificacionForm.getCatStatusOperacion().getCveStatus())) {
									
									List<DocumentumBean> lstDocum = null;
									CatParametros catParametrosExpedientes = (CatParametros)  siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.SWITCH_EXPEDIENTES_CIBANCO);
									String solicitud = String.valueOf(idProsOper);
									if("ACTIVO".equals(catParametrosExpedientes.getValor())){
										List<FmatFtExpedienteCibanco> fmatFtExpedienteCibancoLista = (List<FmatFtExpedienteCibanco>) siafaManejador.findByProperties(FmatFtExpedienteCibanco.class, "prospectoOperaciones.idProsOper = ? ",idProsOper);
										if(!fmatFtExpedienteCibancoLista.isEmpty()) {
											lstDocum = expedientesManejador.consultarExpedientesCiBanco(solicitud, vwClientesProspecto.getRfc(), autorizacionBaseForm.getUser());
										}else{
											lstDocum = expedientesManejador.consultarExpedientes(solicitud, vwClientesProspecto.getRfc(), autorizacionBaseForm.getUser());
										}
									}else {
										lstDocum = expedientesManejador.consultarExpedientes(solicitud, vwClientesProspecto.getRfc(), autorizacionBaseForm.getUser());
									}
									
									Collections.sort(lstDocum);
									if (validacionExpedientesCalidad(lstDocum)) {
										throw new ValidationException("error.validacion", "falta Digitalizar calidad de datos: ", "");
									}
								}
							}	
						}
					}
				}
				
				FmatFtEstatusAnalisis fmatFtEstatusAnalisis =(FmatFtEstatusAnalisis)siafaManejador.findUniqueByProperties(FmatFtEstatusAnalisis.class, "prospectoOperaciones.idProsOper = ?", idProsOper);

				if(calificacionForm!= null) {
					if(calificacionForm.getCatStatusOperacion() != null) {
						if(calificacionForm.getCatStatusOperacion().getCveStatus() != null) {
							if(EstatusOperacion.APROBADO.getClave().equals(calificacionForm.getCatStatusOperacion().getCveStatus())) {
								if(fmatFtEstatusAnalisis != null) {
									if("FIRMA_FACULTADA".equals(fmatFtEstatusAnalisis.getFirmasFacultadas())) {
										throw new ValidationException("error.validacion", "Esta activa la firma facultada", "");
									}
								}
							}
						}
					}	
				}
					
				//System.out.println("Guarda excepciones para solicitud:" +idProsOper) ;
				guardarCalificacion(calificacionForm.getProspectoOperaciones(), calificacionForm.getCliente().getIdPersona()
						,calificacionForm.getTipoPersona(),calificacionForm.getCatStatusOperacion(),calificacionForm.getCausaEstatusCanceladosRechazos()
						, calificacionForm.getObservacion(), calificacionForm.getDatosUnidad().getTotalFinanciado()
						,calificacionForm.getCatUsuario(),calificacionForm.getRefenciasPersonales(),calificacionForm.getReferenciasLaborales()
						,calificacionForm.getReferenciaasLabAval(),calificacionForm.getReferenciasEstudio(),calificacionForm.getResultadoBuroMoral()
						,calificacionForm.getResultadoTelefonicoMoral(),(calificacionForm.getModoAprobacion()==null?"":calificacionForm.getModoAprobacion()));
				
				if(calificacionForm.getCatStatusOperacion() != null) {
					if(calificacionForm.getCatStatusOperacion().getCveStatus() != null) {
						if(EstatusOperacion.APROBADO.getClave().equals(calificacionForm.getCatStatusOperacion().getCveStatus())) {
							
							if("ACTIVO".equals(catParametrosAprobacionCalidad.getValor())) {
								if(!"ACTIVO".equals(calificacionForm.getModoAprobacion())) {
									System.out.println("En modo aprobacion calidad no se envia correo xq no se aprueba");
								}else {
									calificarManejador.enviarCorreoContrato(calificacionForm.getIdProsOper(),calificacionForm.getUser().getUsuario());
								}
							}else {
								calificarManejador.enviarCorreoContrato(calificacionForm.getIdProsOper(),calificacionForm.getUser().getUsuario());
							}
							
						}
					}
				}
				if(calificacionForm.getCatStatusOperacion().getCveStatus()!=4l ){
					calificarManejador.eliminarExcepcionesExistentes(prospectoOperaciones.getIdProsOper()); 
				}
				loadDetalle(calificacionForm, session, request, response);
				
				//creditoManejador.guardarCreditoBitacora(prospectoOperaciones.getIdProsOper(), ModuloCredito.AUTORIZACIONES.getClave(),AccionesCredito.CALIFICACION.getClave());

				
				calificacionForm.setMensajeExito("El estatus ha sido modificado correctamente!");				
				tiemp.detener();
				tiemp.imprimir();
				calificacionForm.setSubOp(null);
				break;
//			case CERRAR_APROBACION:
//				RegistroTiempos tiem = new RegistroTiempos("AUTORIZACIONES_CERRAR","GUARDAR");
//				tiem.start();
//				
//				if(prospectoOperaciones != null){
//					if(prospectoOperaciones.getCatStatusOperacion().getCveStatus() != null){
//						if(SiafaConstantes.statusOperacionAprobada.equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())){
//						
//						FmatfTCalidadBitacora fmatfTCalidadBitacora = (FmatfTCalidadBitacora) siafaManejador.findUniqueByProperties(FmatfTCalidadBitacora.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
//						if(fmatfTCalidadBitacora!=null){
//							if(!new Long(7L).equals(fmatfTCalidadBitacora.getFmatfTCatStatusCalidad().getIdCatStatusCalidad())){
//								throw new ValidationException("error.validacion","Calidad de Datos no ha liberado la solicitud");
//							}
//						}else{
//							throw new ValidationException("error.validacion","Calidad de Datos no ha liberado la solicitud");
//						}
//						
//						}
//					}				
//				}			
//				
//				ObservacionOperaciones observacionOperaciones = construirObservacionComplementoAprobacion(prospectoOperaciones.getCatStatusOperacion().getCveStatus(), calificacionForm.getCausaEstatusCanceladosRechazos(),
//						calificacionForm.getObservacion(), calificacionForm.getCatUsuario(), calificacionForm.getRefenciasPersonales(), calificacionForm.getReferenciasLaborales(), calificacionForm.getReferenciaasLabAval(), calificacionForm.getReferenciasEstudio(), calificacionForm.getResultadoBuroMoral(), calificacionForm.getResultadoTelefonicoMoral(),idProsOper);
//				Prospecto prospecto = new Prospecto(prospectoOperaciones, calificacionForm.getCliente().getIdPersona(),  calificacionForm.getTipoPersona().getId() , null, TipoAccesorio.OBSERVACIONES.getIdLong(), Rol.TITULAR.getIdLong(),
//						SiafaConstantes.ACTIVO);
//				observacionesManejador.guardarObservaciones(observacionOperaciones, prospecto);
//				
//				if(prospectoOperaciones.getCatStatusOperacion() != null) {
//					if(prospectoOperaciones.getCatStatusOperacion().getCveStatus() != null) {
//						if(EstatusOperacion.APROBADO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())) {
//							calificarManejador.enviarCorreoContrato(prospectoOperaciones.getIdProsOper(),calificacionForm.getUser().getUsuario());
//						}
//					}
//				}
//				
//				
//				if(prospectoOperaciones.getCatStatusOperacion().getCveStatus()!=4l ){
//					calificarManejador.eliminarExcepcionesExistentes(prospectoOperaciones.getIdProsOper()); 
//				}
//				loadDetalle(calificacionForm, session, request, response);
//								
//				calificacionForm.setMensajeExito("se ha cerrado la aprobacion!");				
//				tiem.detener();
//				tiem.imprimir();
//				calificacionForm.setSubOp(null);
//				break;	
				
			case REDIRECCIONAR:
					calificacionForm.setOp("");
					calificacionForm.setForward(ConsultaSolicitudesPorCriterioAction.FORWARD_CONSULTA_POR_CRITERIO);
				break;
			default:
				calificacionForm.setMensajeExito("");
		}
	}

	private void guardarCalificacion(ProspectoOperaciones prospectoOperacion, Long idPersona ,TipoPersona tipoPersona, CatStatusOperacion nuevoCatStatusOperacion, int[] causaEstatus, String observacion, double totalFinanciado, CatUsuarios usuario,String referenciasPersonales, String referenciasLaborales, String referenciasAval, String referenciasEstudio,String resultadoBuroMoral,String resultadoTelefonicoMoral,String modoAprobacion) throws FinanMadridException, ValidationException{
		log.info("Usuario: " +usuario.getUsuario() + " - Calificando solicitud "+prospectoOperacion.getIdProsOper()+"...");
		calificarManejador.validarUsuarioCalificador(prospectoOperacion.getIdProsOper(), tipoPersona, nuevoCatStatusOperacion.getCveStatus(), usuario);
		calificarManejador.guardarCalificacion(prospectoOperacion.getIdProsOper(), idPersona, tipoPersona, nuevoCatStatusOperacion.getCveStatus(), causaEstatus, observacion, usuario,(referenciasPersonales==null)?"":referenciasPersonales, (referenciasLaborales==null)?"":referenciasLaborales, (referenciasAval==null)?"":referenciasAval, (referenciasEstudio==null)?"":referenciasEstudio, (resultadoBuroMoral==null)?"":resultadoBuroMoral, (resultadoTelefonicoMoral==null)?"":resultadoTelefonicoMoral,modoAprobacion);
		
	}
	/*
	private void guardarExcepcion(Integer perfilSeleccionado,
							String motivosSeleccionados,
							ProspectoOperaciones prospectoOperacion,
							TipoPersona tipoPersona, 
							CatUsuarios usuario, int hayExcepcion  ) throws FinanMadridException, ValidationException{
		
		log.info("Usuario: " +usuario.getUsuario() + " - Guardando solicitud "+prospectoOperacion.getIdProsOper()+"...");
		String []arrMotivos;
		if(hayExcepcion==1){
			if(motivosSeleccionados.length() >0 ){
				if(perfilSeleccionado == null || perfilSeleccionado.intValue() ==0)
					throw new ValidationException("error.validacion","No se seleccionaron perfil de quien autoriza");
				
				int numMaxMotivos = calificarManejador.validarMaxMotivos(new Integer (perfilSeleccionado.intValue()));
//				System.out.println("perfil:"+perfilSeleccionado);
				arrMotivos = motivosSeleccionados.split(",");
				
				if(arrMotivos.length > numMaxMotivos )
					throw new ValidationException("error.validacion","No se permiten mas de "+ numMaxMotivos + " motivos por perfil seleccionado");
//				System.out.println("numMax:" + numMaxMotivos);
				
				calificarManejador.eliminarExcepcionesExistentes(prospectoOperacion.getIdProsOper()); 
				
				for (int i=0; i< arrMotivos.length ;i++){
					if(!arrMotivos[i].isEmpty()){
//						System.out.println("Guarda motivos id:"+ arrMotivos[i]);
//						System.out.println("Guarda motivos perfil id:"+perfilSeleccionado);
//						System.out.println("Guarda motivos perfil usuario:"+usuario.getIdUsuario().toString());
//						System.out.println("Guarda motivos perfil prosoperid:"+prospectoOperacion.getIdProsOper().toString());
							calificarManejador.guardarExcepcion(prospectoOperacion.getIdProsOper(),usuario.getIdUsuario(),
									perfilSeleccionado.longValue(),new Long(arrMotivos[i]));
					}
				}
			}else
				throw new ValidationException("error.validacion","No se seleccionaron motivos de excepcion ");
		}else{
			calificarManejador.eliminarExcepcionesExistentes(prospectoOperacion.getIdProsOper());
		}
		
			
	}
	*/
	private void consultarEstadisticasPrescriptor(final DatosPerNiveles prescriptor, final CalificacionForm calificacionForm) throws FinanMadridException {
		// Cantidad total de todas las solicitiudes menos las que tengan estatus parcial 
		calificacionForm.setTotalIngresadas((Integer)calificarManejador.contarSolicitudes(prescriptor, false,EstatusOperacion.PARCIAL.getClave()));
		//Total financiado de todas las solicitiudes menos las que tengan estatus parcial
		calificacionForm.setImporteIngresadas((Double)calificarManejador.consultarMontoFinanciado( UniqueOperation.sum(VwMontoFinanciado.MONTO), prescriptor,false,EstatusOperacion.PARCIAL.getClave()));
		
		// Cantidad total de solicitiudes con estatus "RECHAZADOS"
		calificacionForm.setTotalRechazadas((Integer)calificarManejador.contarSolicitudes(prescriptor, true,EstatusOperacion.RECHAZADO.getClave()));
//		Total financiado de solicitiudes con estatus "RECHAZADOS"
		calificacionForm.setImporteRechazadas((Double)calificarManejador.consultarMontoFinanciado(UniqueOperation.sum(VwMontoFinanciado.MONTO), prescriptor,true,EstatusOperacion.RECHAZADO.getClave()));
		
		List<Long> estatusOperacionList = new ArrayList<Long>();
		estatusOperacionList.add(EstatusOperacion.FALLIDO.getClave());
		estatusOperacionList.add(EstatusOperacion.FRAUDE_DEL_CLIENTE.getClave());
		estatusOperacionList.add(EstatusOperacion.FRAUDE_NO_ATRIBUIBLE.getClave());
		estatusOperacionList.add(EstatusOperacion.JURIDICO.getClave());
		estatusOperacionList.add(EstatusOperacion.SINIESTRO.getClave());
		estatusOperacionList.add(EstatusOperacion.VEHICULO_RETIRADO.getClave());
		estatusOperacionList.add(EstatusOperacion.VENCIDO.getClave());
		estatusOperacionList.add(EstatusOperacion.VIGENTE.getClave());
		
		// Cantidad total de operaciones ACTIVAS
		calificacionForm.setTotalActivas(calificarManejador.contarOperaciones(prescriptor,true, estatusOperacionList.toArray(new Long[0])));		
		// Saldo Insoluto de las operaciones ACTIVAS
		calificacionForm.setImporteActivas((Double)calificarManejador.consultarSaldoInsoluto(prescriptor,true, estatusOperacionList.toArray(new Long[0])));
		
		// Cantidad total de operaciones en JURIDICO
		calificacionForm.setTotalJuridico(calificarManejador.contarOperaciones(prescriptor,true, EstatusOperacion.JURIDICO.getClave(),EstatusOperacion.FALLIDO.getClave()));		
		// Saldo Insoluto de las operaciones en JURIDICO
		calificacionForm.setImporteJuridico((Double)calificarManejador.consultarSaldoInsoluto(prescriptor,true, EstatusOperacion.JURIDICO.getClave(),EstatusOperacion.FALLIDO.getClave()));
		
		// Cantidad de recibos IMPAGADOS a la fecha
		calificacionForm.setTotalImpagadas(calificarManejador.consultarImpagados(UniqueOperation.count(), prescriptor,true, estatusOperacionList.toArray(new Long[0])).intValue());		
		// Saldo de los recibos IMPAGADOS a la fecha
		calificacionForm.setImporteImpagadas(((Number)
				calificarManejador.consultarImpagados(
						UniqueOperation.sum(CamposSaldosImpagados.SALDOS_IMPAGADOS.getAtributo()), 
						prescriptor, 
						true, 
						estatusOperacionList.toArray(new Long[0]))).doubleValue());
		
		double indiceJuridico = 0.0;
		double indiceImpagadas = 0.0;
		if (calificacionForm.getImporteActivas() != null && calificacionForm.getImporteActivas() > 0) {
				indiceJuridico = OperacionesUtil.calcularPorcentaje(calificacionForm.getImporteJuridico(), calificacionForm.getImporteActivas());
				indiceImpagadas = OperacionesUtil.calcularPorcentaje(calificacionForm.getImporteImpagadas(), calificacionForm.getImporteActivas()); 
		}
		calificacionForm.setIndiceJuricico(indiceJuridico);
		calificacionForm.setIndiceImpagadas(indiceImpagadas);
	}
	
	/**
	 * 
	 * @param validaExpedienteBean
	 * @param forma
	 * @return
	 * @throws FinanMadridException
	 */
	private boolean validacionExpedientesCalidad(List<DocumentumBean> validaExpedienteBean) throws FinanMadridException {
		try {
			boolean REGI_CALIDAD = false;
			if (!validaExpedienteBean.isEmpty()) {
				for (DocumentumBean elemento : validaExpedienteBean) {
					if ("REGI_CALIDAD".equals(elemento.getCategoria())) {
						REGI_CALIDAD = true;
					}
				}
			}

			if (REGI_CALIDAD == true) {
				return false;
			} else if (REGI_CALIDAD == false) {
				return true;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
	
	/**
	 * 
	 * @param fmatFtScoringTripartito
	 * @param cveStatus
	 * @param tipoPersona
	 * @return
	 * @throws FinanMadridException
	 */
	private Boolean validacionTiempoCalificacionVsTripartito(FmatFtScoringTripartito fmatFtScoringTripartito, Long cveStatus, Long tipoPersona) throws FinanMadridException {
		try {
			
			Boolean result = false;
			if(TipoPersona.FISICA.getId().equals(tipoPersona)) {
				
				Boolean continuar = false;
				CatParametros estatausLista = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class,"descripcion = ? ",AutorizacionesConstantes.PERFILES_APROBACION_VS_MODELODECISION);
				final String[] estataus = estatausLista.getValor().split(",");
				
				for (int i = 0; i < estataus.length; i++) {
					if(estataus[i].equals(cveStatus.toString())) {
						continuar = true; break;
					}
				}
				
				if(continuar) {
					if(fmatFtScoringTripartito != null) {
						if(fmatFtScoringTripartito.getFecha() != null) {
							
							Date fechaActual = new Date();
							Date fechaTriparti = fmatFtScoringTripartito.getFecha();
							
							long diffMillis = Math.abs(fechaActual.getTime() - fechaTriparti.getTime());
							long minutos = diffMillis / (60 * 1000);
							
							CatParametros catParametrosMinutosAprobacion = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.MINUTOS_APROBACION_VS_MODELODECISION);

							if (minutos >= Parser.mkLong(catParametrosMinutosAprobacion.getValor())) {
								result = true;
							}
						}else {
							result = true;
						}
					}else {
						result = true;
					}
				}
			}
			
			return result;

		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
	
	/**
	 * 
	 * @param idProsOper
	 * @param tipoAprobacion
	 * @param cveStatus
	 * @param tipoPersona
	 * @throws FinanMadridException
	 */
	private Boolean guardarTipoAprobacion(Long idProsOper, Long tipoAprobacion, Long cveStatus, Long tipoPersona) throws FinanMadridException {
		Boolean valida = false;
		try {
			if(TipoPersona.FISICA.getId().equals(tipoPersona)) {
				if(SiafaConstantes.statusOperacionAprobada.equals(cveStatus)) {
					if(!TipoAprobacionAutorizaciones.APROBADO_CONDICIONADO.getClave().equals(tipoAprobacion) &
							!TipoAprobacionAutorizaciones.APROBADO_NORMAL.getClave().equals(tipoAprobacion)) {
						valida = true;
					}
					if(tipoAprobacion != null) {
						calificarManejador.guardarTipoAprobacion(idProsOper,tipoAprobacion);
					}
				}else {
					calificarManejador.eliminarTipoAprobacion(idProsOper);
				}					
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return valida;
	}

	public void setDatosUnidadManejador(DatosUnidadService datosUnidadManejador) {
		this.datosUnidadManejador = datosUnidadManejador;
	}

	public void setCalificarManejador(CalificarService calificarManejador) {
		this.calificarManejador = calificarManejador;
	}

	public void setCreditoManejador(CreditoService creditoManejador) {
		this.creditoManejador = creditoManejador;
	}

	public void setObservacionesManejador(
			ObservacionesService observacionesManejador) {
		this.observacionesManejador = observacionesManejador;
	}

	public void setExpedientesManejador(ExpedientesService expedientesManejador) {
		this.expedientesManejador = expedientesManejador;
	}	
	public void setSegurosManejador(SegurosService segurosManejador) {
		this.segurosManejador = segurosManejador;
	}
}
