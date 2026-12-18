package finanmadrid.actions.consulta;

import java.util.List;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.ActionErrors;
import org.fmm.logger.RegistroTiempos;
import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.beans.consulta.DocumentumBean;
import finanmadrid.beans.consulta.DocumentumFormateadoBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.catalogos.SeguimientoOperaService;
import finanmadrid.dominio.consultas.ConsultaDocumManejador;
import finanmadrid.dominio.expedientes.Expediente;
import finanmadrid.dominio.expedientes.ExpedientesService;
import finanmadrid.dominio.pld.PldService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.consulta.ConsultaDocumForm;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatFtExpedienteCibanco;
import finanmadrid.persistencia.pojo.FmatfTCatExpedientes;
import finanmadrid.persistencia.servicios.FilterService;

public class ConsultaExpedAction extends SiafaBaseAction {
	
	private ConsultaDocumManejador manejador = new ConsultaDocumManejador();
	private double tamanioArchivoDown;
	private FilterService filterService;
	private PldService    pldManejador;
	private ExpedientesService expedientesManejador;
	private SeguimientoOperaService seguimientoOperaManejador;

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
		
		
	}
	
	@SuppressWarnings("unchecked")
	@Override
	protected void ejecutarOperacion(BaseForm form, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws ValidationException, FinanMadridException, Exception {
		
		session = request.getSession(true);

		try {
			ActionErrors errores = new ActionErrors();
			ConsultaDocumForm forma = (ConsultaDocumForm) form;
			forma.setUser((CatUsuarios) session.getAttribute("ctUsr"));
//			forma.setDocum(new DocumBean());
			if (request.getParameter("idProsOper") != null) {
				forma.setIdProsOper((String) request.getParameter("idProsOper"));
			}
			
//			manejador.setContext(Parser.mkLong(forma.getIdProsOper()), forma.getDocum());
			if (!errores.isEmpty()) {
				saveErrors(request, errores);
				form.setForward("FALLA");
			}

			
			if("cambioEstatus".equals(forma.getOp())){
				
			}

			if ("consulta".equals(forma.getOp())) {
				
				RegistroTiempos tiempo = new RegistroTiempos("DESCARGA_DOCUMENTO_","WS");

					String idDoc = request.getParameter("idDoc");
					String nombreArchivo = request.getParameter("nombreArchivo");
					
					Expediente expediente = null;
					CatParametros catParametros = (CatParametros)  siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.SWITCH_EXPEDIENTES_CIBANCO);
					if("ACTIVO".equals(catParametros.getValor())){
						List<FmatFtExpedienteCibanco> fmatFtExpedienteCibancoLista = (List<FmatFtExpedienteCibanco>) siafaManejador.findByProperties(FmatFtExpedienteCibanco.class, "prospectoOperaciones.idProsOper = ? ",Parser.mkLong(forma.getIdProsOper()));
						if(!fmatFtExpedienteCibancoLista.isEmpty()) {
							expediente = expedientesManejador.descargarExpedienteCiBanco(idDoc, forma.getUser(),forma.getNombreArchivo());
						}else {
							expediente = expedientesManejador.descargarExpediente(idDoc, forma.getUser());
						}
						
					}else {
						expediente = expedientesManejador.descargarExpediente(idDoc, forma.getUser());
						
					}	
					
					//guarda documento consultado 
					seguimientoOperaManejador.guardarDocumentoLeido(forma.getUser().getIdUsuario(),idDoc,new Long(forma.getIdProsOper()), nombreArchivo);	
					subirResponsePDF(nombreArchivo, expediente.getContenido(), response, expediente.getExtension());

					
				tiempo.setSizeFile(tamanioArchivoDown);
				tiempo.imprimirConTiempos();
				form.setForward(null);
				form=null;
			}
			if("consultaExp".equals(forma.getOp())){
				List<DocumentumBean> lstDocum = null;
				// obtiene los documentos
//				if(forma.getDocum().getClient()!=null){
//					
//					lstDocum = getListDocumentos(forma);
//					if(forma.getIdProsOper() != null){
//						Operaciones ope = (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ?", Parser.mkLong(forma.getIdProsOper()));
//						String contrato = "S/N";
//						if(ope!=null){
//							forma.setNumeroContrato(ope.getNumeroContrato());
//						}else{
//							forma.setNumeroContrato(contrato);
//						}
//					}
//
//					request.setAttribute("NOMBRE", Decora.getFullName(forma.getDocum().getClient()));
//					request.setAttribute("CONTRATO", forma.getIdProsOper());
//				
//					forma.setList(lstDocum);
//					if(!forma.getList().isEmpty()){
//						obtenerListaFormateadaDocumentos(forma.getList(),forma);
//					}
//					
//					if (lstDocum == null || lstDocum.size() <= 0) {
//						request.setAttribute("MSG", "No Existen Registros para Mostrar");
//						request.setAttribute("WS_DOCVIEW", "");
//						form.setForward("FALLA");
//					} else {
//						request.setAttribute("MSG", "");
//						form.setForward("EXITO");
//					}
//				}else{
//					request.setAttribute("MSG", "");
//					form.setForward(null);
//					form=null;
//				}
			}
			
			
			forma.setMuestraBotonRegresar(true);
			
			
		} catch (Exception e) {
			e.printStackTrace();
			ActionErrors errors = SiafaHandlerException.handler(e);
			saveErrors(request, errors);
		}
	}
	

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
	}
	
	
	@SuppressWarnings("unchecked")
	private void obtenerListaFormateadaDocumentos(List<DocumentumBean> lista,ConsultaDocumForm forma){
		try {
			String where = "idCatExpedientes is not null";
			String proyeccion = "model.idCatExpedientes, model.descripcion, model.distincion, model.categoria ";
			List<FmatfTCatExpedientes> listaExpedientes = (List<FmatfTCatExpedientes>) siafaManejador.consultarConProyeccionYwhere(proyeccion, where, FmatfTCatExpedientes.class);

			for (FmatfTCatExpedientes expediente : listaExpedientes) {
				
				for (DocumentumBean element : lista) {
					DocumentumFormateadoBean documentumFormateadoBean = new DocumentumFormateadoBean();	
					if(expediente.getCategoria().equals(element.getCategoria())){
						documentumFormateadoBean.setNombreCategoria(expediente.getDescripcion());
						
					}
					if(element.getId() != null){
						 if(!"".equals(element.getId())){
							 documentumFormateadoBean.setId(element.getId());
						 }
					}
					if(element.getNombre() != null){
						 if(!"".equals(element.getNombre())){
							 documentumFormateadoBean.setNombredocumento(element.getNombre());
						 }
					}
					
					if(element.getContrato() != null){
						 if(!"".equals(element.getContrato())){
							 documentumFormateadoBean.setContrato(element.getContrato());
						 }
					}
					
					if(expediente.getCategoria().equals(element.getCategoria())){
						forma.getListFormateado().add(documentumFormateadoBean);
						documentumFormateadoBean.
						setLeido(seguimientoOperaManejador.validarDocumentoLeido(forma.getUser().getIdUsuario(),element.getId(),new Long(forma.getIdProsOper()) ));
					}
									
										
				}
				
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	/**
	 * obtiene la categoria que se pasara al WS de diebold
	 * @param forma
	 * @return
	 * @throws FinanMadridException
	 */
	private List<DocumentumBean> getListDocumentos(BaseForm form) throws Exception {
		ConsultaDocumForm forma = (ConsultaDocumForm) form;
		
//		CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ?  ", AperturaConstantes.DOCUMENTUM_SOLICITUD_ACTIVO);
		String documentumActivoParam = ParametrosSistema.obtenerValor(IndiceParametros.DOCUMENTUM_SOLICITUD_ACTIVO);

		String contrato = forma.getIdProsOper().trim(); 
//		if("S".equals(catParametros.getValor())){
		if (SiafaConstantes.ACTIVO.equals(documentumActivoParam)) {
			contrato =  forma.getIdProsOper().toString();	
		}
		List<DocumentumBean> lstDocum = null;
//		List<DocumentumBean> lstDocum = expedientesManejador.consultarExpedientes(contrato, forma.getDocum().getClient().getRfc(),forma.getUser());
//		Collections.sort(lstDocum);
		
//		forma.getDocum().getClient().setRfc(forma.getDocum().getClient().getRfc());
//		if(forma.getDocum().getDocumOpera()!=null){
//			forma.getDocum().setDocumOpera(forma.getDocum().getDocumOpera());
//		}
		
		return lstDocum;
	}
	
	
	/**
	 * download documento vía Response
	 * @param nameArchivo
	 * @param bytes
	 * @param response
	 * @param extension
	 */
	public void subirResponsePDF(String nameArchivo, byte[] bytes, HttpServletResponse response, String extension) {
		try {
			ServletOutputStream stream = response.getOutputStream();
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
			stream.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	


	public void setExpedientesManejador(ExpedientesService expedientesManejador) {
		this.expedientesManejador = expedientesManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	public void setPldManejador(PldService pldManejador) {
		this.pldManejador = pldManejador;
	}

	public void setSeguimientoOperaManejador(
			SeguimientoOperaService seguimientoOperaManejador) {
		this.seguimientoOperaManejador = seguimientoOperaManejador;
	}
	
}