package finanmadrid.actions.calidad;

import java.util.Collections;
import java.util.List;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.upload.FormFile;
import org.fmm.logger.RegistroTiempos;
import org.fmm.logger.impl.Log;
import org.fmm.logger.impl.LogFactory;
import org.fmm.logger.impl.ProcesosLog;
import org.fmm.procesos.ProcesosActivos;
import org.fmm.procesos.ProcesosException;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.beans.consulta.DocumentumBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.NumeracionTipoValidarExpedientes;
import finanmadrid.constantes.SiafaConstantes.ProcesoNegocio;
import finanmadrid.dominio.expedientes.Expediente;
import finanmadrid.dominio.expedientes.ExpedientesService;
import finanmadrid.dominio.expedientes.ValidacionExpedienteService;
import finanmadrid.dominio.procesos.ProcesosActivosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.calidad.CalidadExpediennteForm;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatFtExpedienteCibanco;
import finanmadrid.persistencia.pojo.FmatfTCatExpedientes;
import finanmadrid.persistencia.pojo.FmatfTCatValidaExpediente;
import finanmadrid.persistencia.pojo.FmatfTSaldosDevoluciones;
import finanmadrid.persistencia.pojo.FmatfTestatusSaldos;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.RelUsuarioPerfiles;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.servicios.FilterService;
import hildebrando.framework.util.mail.SMTPTempPLD;

public class CalidadExpediennteAction extends MenuSiafaAction {
	private Log log = LogFactory.getInstance(CalidadExpediennteAction.class);

	private ExpedientesService expedientesManejador;
	private ValidacionExpedienteService validacionExpedienteManejador;
	private ProcesosActivosService procesosActivosManejador;
	private FilterService filterService;	
	
	
	@SuppressWarnings("unchecked")
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException  {
		CalidadExpediennteForm forma = (CalidadExpediennteForm) form;
		log.info(forma.getUsr() +": CalidadDatosAction..");

		Long idProsOper = forma.getIdProsOper();
		VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) getSiafaManejador().findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ?", idProsOper);


		if (forma.getSubOp() != null && !"consulta".equals(forma.getSubOp()) && !"eliminar".equals(forma.getSubOp()) && !"actualizaControl".equals(forma.getSubOp())  &&
				!"validarExpediente".equals(forma.getSubOp()) && !"cambioEstatus".equals(forma.getSubOp()) ) {
			
			forma.setMensajeGuardadoArchivo(cargarDocumento(forma.getFileArchivo(), idProsOper, vwClientesProspecto.getRfc(), Parser.mkLong(forma.getCboTipoDocumento()), forma.getUser()));

		} else if ("consulta".equals(forma.getSubOp())) {
			try {
				descargar(forma.getIdDoc(), forma.getNombreArchivo(), forma.getUser(), response,forma.getIdProsOper());
				forma.setForward(null);
					
			} catch (Exception e) {
				e.printStackTrace();
			}
			
		}
		
		
		   if(forma.getIdProsOper() != null) {
			
			
			    List<DocumentumBean> lstDocum = null;
				CatParametros catParametrosExpedientes = (CatParametros)  siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.SWITCH_EXPEDIENTES_CIBANCO);
				if("ACTIVO".equals(catParametrosExpedientes.getValor())){
				
					List<FmatFtExpedienteCibanco> fmatFtExpedienteCibancoLista = (List<FmatFtExpedienteCibanco>) siafaManejador.findByProperties(FmatFtExpedienteCibanco.class, "prospectoOperaciones.idProsOper = ? ",idProsOper);
					if(!fmatFtExpedienteCibancoLista.isEmpty()) {
						 lstDocum = expedientesManejador.consultarExpedientesCiBanco(forma.getIdProsOper().toString(), vwClientesProspecto.getRfc(), forma.getUser());
					
					}else {
						 lstDocum = expedientesManejador.consultarExpedientes(forma.getIdProsOper().toString(), vwClientesProspecto.getRfc(), forma.getUser());
						
					}
				}else {
					 lstDocum = expedientesManejador.consultarExpedientes(forma.getIdProsOper().toString(), vwClientesProspecto.getRfc(), forma.getUser());
					
				}
			   
			   
			    //List<DocumentumBean> lstDocum = expedientesManejador.consultarExpedientes(forma.getIdProsOper().toString(), vwClientesProspecto.getRfc(), forma.getUser());
			 
			 
			 
				Collections.sort(lstDocum);
				if(forma.getIdProsOper() != null){
					Operaciones ope = (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ?", idProsOper);
					String contrato = "S/N";
					if(ope!=null) {
						forma.setNumeroContrato(ope.getNumeroContrato());
					} else {
						forma.setNumeroContrato(contrato);
					}
				}
				
				request.setAttribute("NOMBRE", vwClientesProspecto.getNombre()+" "+(vwClientesProspecto.getPaterno()==null?"":vwClientesProspecto.getPaterno())+" "+(vwClientesProspecto.getMaterno()==null?"":vwClientesProspecto.getMaterno()));
				request.setAttribute("CONTRATO", forma.getIdProsOper());
				request.setAttribute("idProsOper", forma.getIdProsOper());
			
				if(lstDocum != null && !lstDocum.isEmpty()) {
					
					Long perfilUsuario = 0L;
					List<RelUsuarioPerfiles> relUsuarioPerfiles = (List<RelUsuarioPerfiles>) siafaManejador.findByProperties(RelUsuarioPerfiles.class,"id.catUsuarios.idUsuario = ? ",forma.getUser().getIdUsuario());
					if(!relUsuarioPerfiles.isEmpty()) {
						for (RelUsuarioPerfiles element : relUsuarioPerfiles) {
							if(element != null) {
								if(element.getId()!= null) {
									if(element.getId().getCatPerfiles() != null) {
										if(element.getId().getCatPerfiles().getCvePerfil() != null) {
											perfilUsuario = element.getId().getCatPerfiles().getCvePerfil();
										}
									}
								}
							}
						}
					}
					
					forma.setListFormateado(expedientesManejador.obtenerListaFormateadaDocumentos(lstDocum,perfilUsuario));
				}
				
				if (lstDocum == null || lstDocum.size() <= 0) {
					request.setAttribute("MSG", "No Existen Registros para Mostrar");
					request.setAttribute("WS_DOCVIEW", "");
				} else {
					request.setAttribute("MSG", "");
				}
			
		} else {
				request.setAttribute("MSG", "");
		}
		
	}
	
	
	@SuppressWarnings("unchecked")
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		CalidadExpediennteForm forma = (CalidadExpediennteForm) form;
		Long idProsOper = forma.getIdProsOper();
		VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) getSiafaManejador().findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ?", idProsOper);

		cargarCombo(forma);
		if (request.getParameter("idProsOper") != null) {
			forma.setIdProsOper(new Long((String) request.getParameter("idProsOper")));
		}
	
		
		   if(forma.getIdProsOper() != null) {
				
			    List<DocumentumBean> lstDocum = null;
				CatParametros catParametrosExpedientes = (CatParametros)  siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.SWITCH_EXPEDIENTES_CIBANCO);
				if("ACTIVO".equals(catParametrosExpedientes.getValor())){
				
					List<FmatFtExpedienteCibanco> fmatFtExpedienteCibancoLista = (List<FmatFtExpedienteCibanco>) siafaManejador.findByProperties(FmatFtExpedienteCibanco.class, "prospectoOperaciones.idProsOper = ? ",idProsOper);
					if(!fmatFtExpedienteCibancoLista.isEmpty()) {
						 lstDocum = expedientesManejador.consultarExpedientesCiBanco(forma.getIdProsOper().toString(), vwClientesProspecto.getRfc(), forma.getUser());
					
					}else {
						 lstDocum = expedientesManejador.consultarExpedientes(forma.getIdProsOper().toString(), vwClientesProspecto.getRfc(), forma.getUser());
						
					}
				}else {
					 lstDocum = expedientesManejador.consultarExpedientes(forma.getIdProsOper().toString(), vwClientesProspecto.getRfc(), forma.getUser());
					
				}

					
				 
				 
				 Collections.sort(lstDocum);
					if(forma.getIdProsOper() != null){
						Operaciones ope = (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ?", idProsOper);
						String contrato = "S/N";
						if(ope!=null) {
							forma.setNumeroContrato(ope.getNumeroContrato());
						} else {
							forma.setNumeroContrato(contrato);
						}
					}
					
					request.setAttribute("NOMBRE", vwClientesProspecto.getNombre()+" "+(vwClientesProspecto.getPaterno()==null?"":vwClientesProspecto.getPaterno())+" "+(vwClientesProspecto.getMaterno()==null?"":vwClientesProspecto.getMaterno()));
					request.setAttribute("CONTRATO", forma.getIdProsOper());
					request.setAttribute("idProsOper", forma.getIdProsOper());
				
					if(lstDocum != null && !lstDocum.isEmpty()) {
						
						Long perfilUsuario = 0L;
						List<RelUsuarioPerfiles> relUsuarioPerfiles = (List<RelUsuarioPerfiles>) siafaManejador.findByProperties(RelUsuarioPerfiles.class,"id.catUsuarios.idUsuario = ? ",forma.getUser().getIdUsuario());
						if(!relUsuarioPerfiles.isEmpty()) {
							for (RelUsuarioPerfiles element : relUsuarioPerfiles) {
								if(element != null) {
									if(element.getId()!= null) {
										if(element.getId().getCatPerfiles() != null) {
											if(element.getId().getCatPerfiles().getCvePerfil() != null) {
												perfilUsuario = element.getId().getCatPerfiles().getCvePerfil();
											}
										}
									}
								}
							}
						}
						
						forma.setListFormateado(expedientesManejador.obtenerListaFormateadaDocumentos(lstDocum,perfilUsuario));
					}
					
					if (lstDocum == null || lstDocum.size() <= 0) {
						request.setAttribute("MSG", "No Existen Registros para Mostrar");
						request.setAttribute("WS_DOCVIEW", "");
					} else {
						request.setAttribute("MSG", "");
					}
				
			} else {
					request.setAttribute("MSG", "");
			}
		
	}

	
	/**
	 * Metodo observado por SerializadorProcesosAOP
	 * 
	 * @param idDoc
	 * @param nombreArchivo
	 * @param usuario
	 * @param response
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	@SuppressWarnings("unchecked")
	private void descargar(String idDoc,String nombreArchivo, CatUsuarios usuario, HttpServletResponse response, Long idProsOper) throws FinanMadridException, ValidationException, ProcesosException {
		ProcesosActivos procesoActivo = null;
		try {
			try {	
				procesoActivo = procesosActivosManejador.guardarInicioProceso(ProcesoNegocio.DESCARGA_ARCHIVO.getId(), idDoc,  usuario.getIdUsuario());
			
				RegistroTiempos tiempo = new RegistroTiempos("DESCARGA_DOCUMENTO_","WS");
	
				Expediente expediente = null;
				
				CatParametros catParametros = (CatParametros)  siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.SWITCH_EXPEDIENTES_CIBANCO);
				if("ACTIVO".equals(catParametros.getValor())){
					List<FmatFtExpedienteCibanco> fmatFtExpedienteCibancoLista = (List<FmatFtExpedienteCibanco>) siafaManejador.findByProperties(FmatFtExpedienteCibanco.class, "prospectoOperaciones.idProsOper = ? ",idProsOper);
					if(!fmatFtExpedienteCibancoLista.isEmpty()) {
						expediente = expedientesManejador.descargarExpedienteCiBanco(idDoc, usuario,nombreArchivo);
					}else {
						expediente = expedientesManejador.descargarExpediente(idDoc, usuario);
					}
					
				}else {
					expediente = expedientesManejador.descargarExpediente(idDoc, usuario);
					
				}	

				
				
				Double tamanioArchivoDown = subirResponseArchivo(nombreArchivo, expediente.getContenido(), response, expediente.getExtension());
				
				tiempo.setSizeFile(tamanioArchivoDown);
				tiempo.imprimirConTiempos();
			
			} finally {
				if (procesoActivo != null) { 
					procesosActivosManejador.guardarFinalizarProceso(procesoActivo.getId());
				}
			}
		} catch (ValidationException e) {
			throw e;
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al descargar documento");

		}
	}
	
	
	
	protected double subirResponseArchivo(String nameArchivo, byte[] bytes, HttpServletResponse response, String extension) throws FinanMadridException {
		ServletOutputStream stream = null;
		try {
			double tamanioArchivoDown = 0.0;
			stream = response.getOutputStream();
			if(extension.equals(".pdf")){
				response.setContentType("application/pdf");
				response.setContentLength(bytes.length);
				if(bytes!=null){
					tamanioArchivoDown = Integer.valueOf(bytes.length+"");
				}

			}
			if(extension.equals(".docx")){
				response.setContentType("application/docx");
				response.setContentLength(bytes.length);
				if(bytes!=null){
					tamanioArchivoDown = Integer.valueOf(bytes.length+"");
				}

			}
			if(extension.equals(".doc") && extension.equals(".docx")){
				response.setContentType("application/doc");
				response.setContentLength(bytes.length);
				if(bytes!=null){
					tamanioArchivoDown = Integer.valueOf(bytes.length+"");
				}

			}
			if(extension.equals(".tif")){
				response.setContentType("image/tif");
				response.setContentLength(bytes.length);
				if(bytes!=null){
					tamanioArchivoDown = Integer.valueOf(bytes.length+"");
				}

			}
			if(extension.equals(".xlsx") || extension.equals(".xls")){
				response.setContentType("application/vnd.ms-excel");
				response.setContentLength(bytes.length);
				if(bytes!=null){
					tamanioArchivoDown = Integer.valueOf(bytes.length+"");
				}

			}
			if(extension.equals(".jpg")){
				response.setContentType("image/jpg");
				response.setContentLength(bytes.length);
				if(bytes!=null){
					tamanioArchivoDown = Integer.valueOf(bytes.length+"");
				}

			}
			
			response.setHeader("Content-disposition", "attachment; filename=\"" + nameArchivo);
			response.addHeader("Content-description", "Event Attendees");
			stream.write(bytes);
			stream.flush();
			
			return tamanioArchivoDown;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al ejecutar operacioón con expediente");
		} finally {
			if (stream != null) {
				try {
					stream.close();	
				} catch (Exception e2) {
					throw new FinanMadridException(e2, "error.general", "Al liberar memoria de archivo cargado");
				}
				
			}
		}
		
	}
	
	/**
	 * P
	 * @param archivo
	 * @param cliente
	 * @param idCatExpedientes
	 * @param usuario
	 * @return
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	@SuppressWarnings("unchecked")
	private String cargarDocumento(FormFile archivo, Long idProsOper, String rfc, Long idCatExpedientes, CatUsuarios usuario) throws FinanMadridException, ValidationException {
		try {
			RegistroTiempos tiempo = new RegistroTiempos("SUBIR_DOCUMENTO_","WS");
			String mensaje = "";
			
			if(archivo != null) {
				boolean evaluaSeguros = false;
				Long cvePerfil = null;
				CatParametros perfil = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class,"descripcion = ? ",SiafaConstantes.PERFILES_SEGUROS_SUBIDA_DOCUMENTUM);
				final String[] perfilesF = perfil.getValor().split(",");
				List<RelUsuarioPerfiles> relUsuarioPerfiles = (List<RelUsuarioPerfiles>) siafaManejador.findByProperties(RelUsuarioPerfiles.class,"id.catUsuarios.idUsuario = ? ",usuario.getIdUsuario());
				for (RelUsuarioPerfiles element : relUsuarioPerfiles) {
					cvePerfil = element.getId().getCatPerfiles().getCvePerfil();
					for (int i = 0; i < perfilesF.length; i++) {
						// si es verdadero puede ver boton de controlar
						if(perfilesF[i].equals(element.getId().getCatPerfiles().getCvePerfil().toString())) {
							evaluaSeguros =  true;
						}
					}
				}
				
				
				boolean evaluaCatego = false;
				CatParametros perfilCatego = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class,"descripcion = ? ",SiafaConstantes.PERFILES_SUBIR_EXP_POST_VIGENTE);
				final String[] perfilesFcatego = perfilCatego.getValor().split(",");
					for (int i = 0; i < perfilesFcatego.length; i++) {
						if(perfilesFcatego[i].equals(idCatExpedientes.toString())) {
							evaluaCatego =  true;
						}
					}
				
				if(evaluaSeguros && !evaluaCatego) {
					
				
//				if(evaluaSeguros && !Long.valueOf(2L).equals(idCatExpedientes) && !Long.valueOf(17L).equals(idCatExpedientes)
//						&& !Long.valueOf(108L).equals(idCatExpedientes) && !Long.valueOf(122L).equals(idCatExpedientes)) {
					mensaje = "No se puede guardar el archivo con el tipo de documento seleccionado.";
					
				}else {
						
					if(archivo.getFileName() != null && !Parser.validarNombreArchivo(archivo.getFileName())){
						mensaje = "El archivo tiene nombre con caracteres invalidos";
					}else{
						
						if(SiafaConstantes.GERENTE_CONTABILIDAD.equals(cvePerfil)){
							if("ARCHIVO_SALDOS.pdf".equals(archivo.getFileName()) ||  "ARCHIVO_SALDOS_COMPLEMENTO.pdf".equals(archivo.getFileName() )){
								Operaciones operaciones = 
									(Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
									List<FmatfTSaldosDevoluciones> consultaBitacoralist = (List<FmatfTSaldosDevoluciones>) 
									siafaManejador.findByProperties(FmatfTSaldosDevoluciones.class,"operaciones.idOper = ?",operaciones.getIdOper());	
									try {
										SMTPTempPLD smtp = new SMTPTempPLD();
										String direccion= "itinajeros@finanmadrid.com.mx";
										String [] ccp = {"salejandro@finanmadrid.com.mx","maguirre@finanmadrid.com.mx"};
										
										for (FmatfTSaldosDevoluciones element : consultaBitacoralist) {
											smtp.sendSaldosAfavorCobra(
													"Creditos con saldo a favor Por Validar"
													, direccion
													, ccp
													, null
													, null
													, false
													, null
													, null
													, "Nombre: "+element.getNombre()+" "+element.getPaterno()+" "+element.getMaterno()+" Contrato: "+element.getOperaciones().getNumeroContrato()+" Saldo a Favor: "+Parser.toMoneda(element.getSaldoAfavor())
													, ""
													, null
													, new Long(0L));
										}
										
										for (FmatfTSaldosDevoluciones element : consultaBitacoralist) {
											if(SiafaConstantes.NOTIFICADO.equals(element.getFmatfTestatusSaldos().getIdEstatusSaldos())){
												element.setFmatfTestatusSaldos(new FmatfTestatusSaldos(SiafaConstantes.POR_VALIDAR));
												siafaManejador.guardar(element);
											}
										}
											
									} catch (Exception e) {
										e.printStackTrace();
									}
							}
								
						}
						
						log.info(idProsOper+"_"+usuario.getUsuario()+"_SUBIR_DOCUMENTO",ProcesosLog.IMPRIMIR_XML);
						
					
						
						CatParametros catParametros = (CatParametros)  siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.SWITCH_EXPEDIENTES_CIBANCO);
						if("ACTIVO".equals(catParametros.getValor())){
							List<FmatFtExpedienteCibanco> fmatFtExpedienteCibancoLista = (List<FmatFtExpedienteCibanco>) siafaManejador.findByProperties(FmatFtExpedienteCibanco.class
									, "prospectoOperaciones.idProsOper = ? ",idProsOper);
							
							if(!fmatFtExpedienteCibancoLista.isEmpty()) {
								expedientesManejador.guardarExpedienteCibanco(idProsOper+"", rfc, archivo.getFileName(), archivo.getInputStream(),idCatExpedientes,usuario,archivo.getFileSize());
							}else {
								expedientesManejador.guardarExpediente(idProsOper+"", rfc, archivo.getFileName(), archivo.getInputStream(),idCatExpedientes,usuario,archivo.getFileSize());
							}
						}else{
							expedientesManejador.guardarExpediente(idProsOper+"", rfc, archivo.getFileName(), archivo.getInputStream(),idCatExpedientes,usuario,archivo.getFileSize());
						}
						
					
					
					}
					
					
					
				}
				
				tiempo.setSizeFile(archivo.getFileSize());
			}
			
			tiempo.imprimirConTiempos();
			
			return mensaje;
		} catch (ValidationException e) {
			throw e;
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al cargar documento");
		}
	}
	
	
	/** 
	 * carga el combo de documentos
	 * @param forma
	 * @throws FinanMadridException
	 */
	@SuppressWarnings("unchecked")
	private void cargarCombo(CalidadExpediennteForm forma)throws FinanMadridException {
		try {
			
			String where = "idCatExpedientes is not null";
			String proyeccion = "model.idCatExpedientes, model.descripcion";
			List<FmatfTCatExpedientes> lista = (List<FmatfTCatExpedientes>) siafaManejador.consultarConProyeccionYwhere(proyeccion, where, FmatfTCatExpedientes.class);
			forma.getListTipoDocumento().add(new FmatfTCatExpedientes(0L, "  --- Seleccionar ---  "));
			forma.getListTipoDocumento().addAll((List<FmatfTCatExpedientes>)lista);
			
			if(forma.getIdProsOper() != null) {

				Operaciones operaciones = (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", forma.getIdProsOper());
				if(operaciones!=null) {
					if(operaciones.getFmatfTCatValidaExpediente()!= null) {
						FmatfTCatValidaExpediente fmatfTCatValidaExpediente = (FmatfTCatValidaExpediente) siafaManejador.findUniqueByProperties(FmatfTCatValidaExpediente.class, "idValidaExpediente = ? ", operaciones.getFmatfTCatValidaExpediente().getIdValidaExpediente());
						forma.setMensajeExpedienteValido(fmatfTCatValidaExpediente.getDescripcion());
					} else {
						forma.setMensajeExpedienteValido(""+NumeracionTipoValidarExpedientes.EXPEDIENTE_NO_VALIDADO);
					}
				} else {
					forma.setMensajeExpedienteValido(""+NumeracionTipoValidarExpedientes.EXPEDIENTE_NO_VALIDADO);
				}
			}
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al cargar combo");
		}
	}
	
	
	public void setExpedientesManejador(ExpedientesService expedientesManejador) {
		this.expedientesManejador = expedientesManejador;
	}


	public void setValidacionExpedienteManejador(ValidacionExpedienteService validacionExpedienteManejador) {
		this.validacionExpedienteManejador = validacionExpedienteManejador;
	}

	public void setProcesosActivosManejador(ProcesosActivosService procesosActivosManejador) {
		this.procesosActivosManejador = procesosActivosManejador;
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	
	
}