package finanmadrid.actions.autorizaciones.detalleSolicitud;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.logger.RegistroTiempos;
import org.hibernate.criterion.Order;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.constantes.AutorizacionesConstantes;
import finanmadrid.constantes.AutorizacionesConstantes.TipoCargaListasNegras;
import finanmadrid.constantes.AutorizacionesConstantes.TipoCausasCancelacion;
import finanmadrid.constantes.AutorizacionesConstantes.TipoCausasRechazos;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.dominio.autorizaciones.ConsultasAutorizacionesManejador;
import finanmadrid.dominio.autorizaciones.CreditoService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.autorizaciones.detalleSolicitud.ListasNegrasBusquedaForm;
import finanmadrid.persistencia.filters.credito.ConsultaListasNegrasSqlFilter;
import finanmadrid.persistencia.filters.credito.ConsultaListasNegrasSqlFilter.ModeProcessOpcionListasNegras;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.FmatFtCancelacion;
import finanmadrid.persistencia.pojo.FmatFtListasNegras;
import finanmadrid.persistencia.pojo.FmatfCatPresuntamenteAlterado;
import finanmadrid.persistencia.pojo.FmatfTrechazos;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.SqlConsultaListasNegras;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.servicios.FilterService;

public class ListasNegrasBusquedaAction extends SiafaBaseAction {
	private static final Log log = LogFactory.getLog(ListasNegrasBusquedaAction.class);
	protected FilterService filterService;
	private CreditoService creditoManejador;
	private ConsultasAutorizacionesManejador consultasAutorizacionesManejador;


	@SuppressWarnings("unchecked")
	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {
		
		ListasNegrasBusquedaForm forma =  (ListasNegrasBusquedaForm) baseForm;
		log.info("Usuario:"+forma.getUser().getUsuario()+" - Ingreso a Pantalla de ListasNegrasBusquedaAction...");		
		
		if("consultarListasNegras".equals(forma.getOp())){
			
		  RegistroTiempos tiempo = new RegistroTiempos("LISTAS_NEGRAS","CONSULTAR");
		  tiempo.start();

		  VwClientesProspecto vwClientesProspecto =(VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ",  forma.getIdProsOper());
		  
		  ConsultaListasNegrasSqlFilter  filterNombre =new ConsultaListasNegrasSqlFilter(ModeProcessOpcionListasNegras.NOMBRE
				  ,(vwClientesProspecto.getNombre()==null?"":vwClientesProspecto.getNombre())
				  ,(vwClientesProspecto.getPaterno()==null?"":vwClientesProspecto.getPaterno())
				  ,(vwClientesProspecto.getMaterno()==null?"":vwClientesProspecto.getMaterno()));
		  List <SqlConsultaListasNegras> listaNombre = (List <SqlConsultaListasNegras>) filterService.findBySqlFilter(filterNombre);
		  
		  String rfcSinHomoclave =  "";
		  if(vwClientesProspecto != null) {
			  if(vwClientesProspecto.getRfc() != null) {
				  if(vwClientesProspecto.getRfc().length() > 10 ) {
					  rfcSinHomoclave = vwClientesProspecto.getRfc().substring(0, 10);
				  }
			  }
		  }
		  
		  ConsultaListasNegrasSqlFilter  filterRfc =new ConsultaListasNegrasSqlFilter(ModeProcessOpcionListasNegras.RFC, rfcSinHomoclave);
		  List <SqlConsultaListasNegras> listaRfc = (List <SqlConsultaListasNegras>) filterService.findBySqlFilter(filterRfc);
		  
		    if(!listaRfc.isEmpty()) {
				  listaNombre.addAll(listaRfc);
			}
		  
		  forma.setListasNegrasCoincidencias(listaNombre);
		  
		  if(!forma.getListasNegrasCoincidencias().isEmpty()) {
			  forma.setMensaje("Coincidencias localizadas");
		  }else {
			  forma.setMensaje("Sin coincidencias");
		  }
		 		  
		  tiempo.imprimir();
			  
		}else if("guardarIncidencias".equals(forma.getOp())) {
			
			  RegistroTiempos tiempo = new RegistroTiempos("INCIDENCIAS_PREVENTIVAS","GUARDAR");
			  tiempo.start();
	
			  Boolean rechazosActivo = false;
			  List<FmatfTrechazos> fmatfTrechazosList = (List<FmatfTrechazos>) siafaManejador.findByProperties(FmatfTrechazos.class, "prospectoOperaciones.idProsOper = ?  ",forma.getIdProsOper());
			  if(!fmatfTrechazosList.isEmpty()) {
				  for (FmatfTrechazos element : fmatfTrechazosList) {
					  if(element.getCatCausasRechazo5() != null) {
						  if(element.getCatCausasRechazo5().getIdCausaRechazo() != null) {
							  if(TipoCausasRechazos.DOCUMENTACION_INCONGRUENTE.getClave().equals(element.getCatCausasRechazo5().getIdCausaRechazo())) {
								  rechazosActivo = true;
							  }
						  }
					  }
				}
			  }
			  
			  Boolean canceladoActivo = false;
			  List<FmatFtCancelacion> fmatFtCancelacionList = (List<FmatFtCancelacion>) siafaManejador.findByProperties(FmatFtCancelacion.class, "prospectoOperaciones.idProsOper = ?  ",forma.getIdProsOper());
			  if(!fmatFtCancelacionList.isEmpty()) {
				  for (FmatFtCancelacion element : fmatFtCancelacionList) {
					  if(element.getIdDatosIncorrectos() != null) {
						  if(element.getIdDatosIncorrectos().getIdCausaCancelacion() != null) {
							  if(TipoCausasCancelacion.DATOS_INCORRECTOS.getClave().equals(element.getIdDatosIncorrectos().getIdCausaCancelacion())) {
								  canceladoActivo = true;
							  }
						  }
					  }
				}
			  }
			  
			  
				Boolean estatusActualValido = false;
				ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", forma.getIdProsOper());

				if(prospectoOperaciones != null) {
					if(prospectoOperaciones.getCatStatusOperacion() != null) {
						if(prospectoOperaciones.getCatStatusOperacion().getCveStatus() != null) {
							if(EstatusOperacion.CANCELADO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())  || EstatusOperacion.RECHAZADO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) ) {
								estatusActualValido = true;
							}
						}
					}
				}
			  
			  
				CatParametros catParametrosValidaRule = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.VALIDAR_RULE_LISTAS_NEGRAS_ESTATUS_ACTUAL);
				if("ACTIVO".equals(catParametrosValidaRule.getValor())) {
					
					if(estatusActualValido) {

						  if(rechazosActivo == true || canceladoActivo == true) {
							  consultasAutorizacionesManejador.guardarListasNegrasAutorizaciones(forma.getComboRol(), forma.getIdProsOper(), TipoCargaListasNegras.CREDITO, forma.getUser().getIdUsuario(), forma.getComboPresuntamente()
										  , forma.getInstitucionBancaria(), forma.getIdentificacion(), forma.getComprobanteIngresos(), forma.getComprobanteDomicilio(), forma.getEstudioVisita(), forma.getComentariosRelevantes());
								  
								  forma.setMensaje("se guardo exitosamente en listas negras");
						  }else {
							  forma.setMensaje("NO es cancelado con datos incorrectos o rechazado con documentacion incongruente");
						  }
						
						
					}else {
						forma.setMensaje("no se opera porque es estatus diferente a cancelado o rechazado");
					}
					
					
				}else {
					
					  if(rechazosActivo == true || canceladoActivo == true) {
						  consultasAutorizacionesManejador.guardarListasNegrasAutorizaciones(forma.getComboRol(), forma.getIdProsOper(), TipoCargaListasNegras.CREDITO, forma.getUser().getIdUsuario(), forma.getComboPresuntamente()
									  , forma.getInstitucionBancaria(), forma.getIdentificacion(), forma.getComprobanteIngresos(), forma.getComprobanteDomicilio(), forma.getEstudioVisita(), forma.getComentariosRelevantes());
							  
							  forma.setMensaje("se guardo exitosamente en listas negras");
					  }else {
						  forma.setMensaje("NO es cancelado con datos incorrectos o rechazado con documentacion incongruente");
					  }
					
				}
			  
			  
			  tiempo.imprimir();
		}else if("eliminar".equals(forma.getOp())) {
			
			consultasAutorizacionesManejador.eliminarListasNegrasIndividual(forma.getIdListasNegras());
			forma.setMensaje("se elimino exitosamente de listas negras");
			
		}
		
	}
	


	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		ListasNegrasBusquedaForm forma =  (ListasNegrasBusquedaForm) baseForm;
		
		@SuppressWarnings("unchecked")
		List<FmatFtListasNegras> list = (List<FmatFtListasNegras>) siafaManejador.findByProperties(FmatFtListasNegras.class, "prospectoOperaciones.idProsOper = ? ",forma.getIdProsOper());
		forma.setListasNegrasEdicion(list);
		
		if(!list.isEmpty()) {
			forma.setMensajeDetermina("");
		}else {
			forma.setMensajeDetermina(consultarRechazoCancelacion(forma.getIdProsOper()));
		}
		
		if(!list.isEmpty()) {
			forma.setMensajeListasNegras("La solicitud se encuentra en Listas Negras");
		}else {
			forma.setMensajeListasNegras("");
		}
		
	}


	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		ListasNegrasBusquedaForm forma =  (ListasNegrasBusquedaForm) baseForm;

		@SuppressWarnings("unchecked")
		List<FmatFtListasNegras> list = (List<FmatFtListasNegras>) siafaManejador.findByProperties(FmatFtListasNegras.class, "prospectoOperaciones.idProsOper = ? ",forma.getIdProsOper());
		forma.setListasNegrasEdicion(list);
		
		forma.setListaPresuntamente(catalogosService.getCatalogoComoClaveDescripcion(FmatfCatPresuntamenteAlterado.class, "idPresuntamente", "descripcion", Order.asc("descripcion")));

		if(!list.isEmpty()) {
			forma.setMensajeDetermina("");
		}else {
			forma.setMensajeDetermina(consultarRechazoCancelacion(forma.getIdProsOper()));
		}
		
		if(!list.isEmpty()) {
			forma.setMensajeListasNegras("La solicitud se encuentra en Listas Negeras");
		}else {
			forma.setMensajeListasNegras("");
		}
		
	}

	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	private String consultarRechazoCancelacion(Long idProsOper)  throws FinanMadridException{
		try {
			
			String rechazoCancelacion = "";
			Boolean estatusActualValido = false;
			ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", idProsOper);

			if(prospectoOperaciones != null) {
				if(prospectoOperaciones.getCatStatusOperacion() != null) {
					if(prospectoOperaciones.getCatStatusOperacion().getCveStatus() != null) {
						if(EstatusOperacion.CANCELADO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())  || EstatusOperacion.RECHAZADO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) ) {
							estatusActualValido = true;
						}
					}
				}
			}
			
			
			CatParametros catParametrosValidaRule = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.VALIDAR_RULE_LISTAS_NEGRAS_ESTATUS_ACTUAL);
			if("ACTIVO".equals(catParametrosValidaRule.getValor())) {
				
				if(estatusActualValido) {
					
					  @SuppressWarnings("unchecked")
					  List<FmatfTrechazos> fmatfTrechazosList = (List<FmatfTrechazos>) siafaManejador.findByProperties(FmatfTrechazos.class, "prospectoOperaciones.idProsOper = ?  ",idProsOper);
					  if(!fmatfTrechazosList.isEmpty()) {
						  for (FmatfTrechazos element : fmatfTrechazosList) {
							  if(element.getCatCausasRechazo5() != null) {
								  if(element.getCatCausasRechazo5().getIdCausaRechazo() != null) {
									  if(TipoCausasRechazos.DOCUMENTACION_INCONGRUENTE.getClave().equals(element.getCatCausasRechazo5().getIdCausaRechazo())) {
										  rechazoCancelacion = "Debes guardar esta solicitud en listas negras, proviene de: RECHAZO DOCUMENTACION INCONGRUENTE";
									  }
								  }
							  }
						}
					  }
					  
					  @SuppressWarnings("unchecked")
					  List<FmatFtCancelacion> fmatFtCancelacionList = (List<FmatFtCancelacion>) siafaManejador.findByProperties(FmatFtCancelacion.class, "prospectoOperaciones.idProsOper = ?  ",idProsOper);
					  if(!fmatFtCancelacionList.isEmpty()) {
						  for (FmatFtCancelacion element : fmatFtCancelacionList) {
							  if(element.getIdDatosIncorrectos() != null) {
								  if(element.getIdDatosIncorrectos().getIdCausaCancelacion() != null) {
									  if(TipoCausasCancelacion.DATOS_INCORRECTOS.getClave().equals(element.getIdDatosIncorrectos().getIdCausaCancelacion())) {
										  rechazoCancelacion = "Debes guardar esta solicitud en listas negras, proviene de: CANCELACION DATOS INCORRECTOS";
									  }
								  }
							  }
						}
					  }
					
				}else {
					rechazoCancelacion = "";
				}
				
				
			}else {
				
				  @SuppressWarnings("unchecked")
				  List<FmatfTrechazos> fmatfTrechazosList = (List<FmatfTrechazos>) siafaManejador.findByProperties(FmatfTrechazos.class, "prospectoOperaciones.idProsOper = ?  ",idProsOper);
				  if(!fmatfTrechazosList.isEmpty()) {
					  for (FmatfTrechazos element : fmatfTrechazosList) {
						  if(element.getCatCausasRechazo5() != null) {
							  if(element.getCatCausasRechazo5().getIdCausaRechazo() != null) {
								  if(TipoCausasRechazos.DOCUMENTACION_INCONGRUENTE.getClave().equals(element.getCatCausasRechazo5().getIdCausaRechazo())) {
									  rechazoCancelacion = "Debes guardar esta solicitud en listas negras, proviene de: RECHAZO DOCUMENTACION INCONGRUENTE";
								  }
							  }
						  }
					}
				  }
				  
				  @SuppressWarnings("unchecked")
				  List<FmatFtCancelacion> fmatFtCancelacionList = (List<FmatFtCancelacion>) siafaManejador.findByProperties(FmatFtCancelacion.class, "prospectoOperaciones.idProsOper = ?  ",idProsOper);
				  if(!fmatFtCancelacionList.isEmpty()) {
					  for (FmatFtCancelacion element : fmatFtCancelacionList) {
						  if(element.getIdDatosIncorrectos() != null) {
							  if(element.getIdDatosIncorrectos().getIdCausaCancelacion() != null) {
								  if(TipoCausasCancelacion.DATOS_INCORRECTOS.getClave().equals(element.getIdDatosIncorrectos().getIdCausaCancelacion())) {
									  rechazoCancelacion = "Debes guardar esta solicitud en listas negras, proviene de: CANCELACION DATOS INCORRECTOS";
								  }
							  }
						  }
					}
				  }
			}
		
			return rechazoCancelacion;
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Error consultarRechazoCancelacion");
		}
	}
	
	public void setConsultasAutorizacionesManejador(ConsultasAutorizacionesManejador consultasAutorizacionesManejador) {
		this.consultasAutorizacionesManejador = consultasAutorizacionesManejador;
	}

	public void setCreditoManejador(CreditoService creditoManejador) {
		this.creditoManejador = creditoManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

}
