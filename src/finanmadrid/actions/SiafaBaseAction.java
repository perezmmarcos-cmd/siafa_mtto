	package finanmadrid.actions;
	
	import java.io.BufferedOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.Deflater;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ActionMessages;
import org.fmm.archivos.excel.GeneradorExcel;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.comun.seguridad.MenusService;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.SiafaService;
import finanmadrid.dominio.expedientes.Expediente;
import finanmadrid.dominio.login.UsuarioService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.exceptions.UserException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.CatPerfiles;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.servicios.CatalogosService;
	/**
	 * 
	 * @author amarroqu
	 */
	public abstract class SiafaBaseAction extends Action {
		
		protected SiafaService siafaManejador;
		protected UsuarioService usuarioManejador;
		private MenusService menusManejador;
		protected CatalogosService catalogosService;
		protected GeneradorExcel generadorExcel;
		
		public ActionForward execute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
			HttpSession session = request.getSession(true);
			BaseForm baseForm = (BaseForm) form;
			try {
				obtenerUsuario(baseForm, session);
				
				preOperacion(baseForm, session, request, response);
				ejecutarOperacion(baseForm, session, request, response);
			} catch (Exception e) {
				SiafaHandlerException.handler(e, baseForm);
			} finally {
				try {
					postOperacion(baseForm, session, request, response);
				} catch (Exception e) {
					SiafaHandlerException.handler(e, baseForm);
				}
			}
	
			if (!baseForm.getMensajes().isEmpty()) {
				saveMessages(request, baseForm.getMensajes());
			}
			
			if (!baseForm.getErrores().isEmpty()) {
				saveErrors(request, baseForm.getErrores());
			}
			
			if (baseForm.getForward() != null){
				return mapping.findForward(baseForm.getForward());
			} else {
				return null;
			}
				
		}
	
		/**
		 * Obtiene al usuario de una variable en sesion de struts llamada "ctUsr"
		 * 
		 * @param baseForm
		 * @param session
		 * @throws UserException
		 */
		@SuppressWarnings("unchecked")
		private void obtenerUsuario(BaseForm baseForm, HttpSession session) throws UserException, FinanMadridException  {
			if (baseForm.getUser() == null) {
				baseForm.setUser((CatUsuarios) session.getAttribute("ctUsr"));
				baseForm.setPerfilesUser((Set<CatPerfiles>) session.getAttribute("perfiles"));
			}
			if (baseForm.getUser() != null) {
				if (baseForm.getPerfilesUser() == null) {
					baseForm.setPerfilesUser(usuarioManejador.consultarPerfiles(baseForm.getUser().getIdUsuario()));				
				}
			} else {
				baseForm.setForward(SiafaConstantes.NOSES);
				throw new UserException("error.user.noses", "Caduco la sesión del usuario");
			}
		}
		
		protected void actualizarMenu(BaseForm baseForm, HttpSession session, Long cvePantalla) {
			RegistroTiempos tiempo = new RegistroTiempos("MENU","CARGAR");
			try {
				baseForm.setMenu(menusManejador.obtenerElementosMenu(cvePantalla, baseForm.getIdUsr()));
				tiempo.imprimir();
			} catch (Exception e) {
				SiafaHandlerException.handler(e,baseForm.getErrores());
			}
			
		}
	
		/**
		 * Instrucciones requeridas para preparar el ambiénte de la operación a
		 * ejecutar
		 * 
		 * @param baseForm
		 * @param session
		 * @param request
		 * @param response
		 * @throws FinanMadridException
		 * @throws Exception
		 */
		protected abstract void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception;
	
		/**
		 * Configura un conjunto de operaciones a seleccionar mediante el atributo
		 * op del objecto aperturaform
		 * 
		 * @param baseForm
		 * @param session
		 * @param request
		 * @param response
		 * @throws ValidationException
		 * @throws FinanMadridException
		 * @throws Exception
		 */
		protected abstract void ejecutarOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws ValidationException, FinanMadridException, Exception;
	
		/**
		 * Instrucciones que cirran la ejecución de la operación
		 * 
		 * @param baseForm
		 * @param session
		 * @param request
		 * @param response
		 * @throws FinanMadridException
		 * @throws Exception
		 */
		protected abstract void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception;
	
	
		protected void registrarMensajes(final HttpServletRequest request, final ActionMessages mensajes) {
			if (mensajes != null && !mensajes.isEmpty()) {
				saveMessages(request, mensajes);
			}
		}
	
		protected void subirResponsePDF(String nameArchivo, byte[] pdfasbytes, HttpServletResponse response) {
			try {
				ServletOutputStream stream = response.getOutputStream();
				response.setContentType("application/pdf");
				response.setContentLength(pdfasbytes.length);
				response.setHeader("Content-disposition", "attachment;filename=\"" + nameArchivo + ".pdf\"");
				response.addHeader("Content-description", "Event Attendees");
				stream.write(pdfasbytes);
				stream.flush();
				stream.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	
		/**
		 * download documento vía Response
		 * @param nameArchivo
		 * @param bytes
		 * @param response
		 * @param extension
		 */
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
		
		protected void subirResponseZip(List<Expediente> expedientes, HttpServletResponse response,String nombreArchivo) throws IOException {
		    response.setContentType("application/zip");
		    response.setHeader("Content-Disposition", "attachment; filename=\""+nombreArchivo+".zip\"");
	
		    ZipOutputStream zipOut = null;
		    try {
		        zipOut = new ZipOutputStream(new BufferedOutputStream(response.getOutputStream(), 64 * 1024));
		        zipOut.setLevel(Deflater.DEFAULT_COMPRESSION);
	
		        final String root = "expedientes/"; // carpeta raíz del zip
		        // Crear explícitamente la raíz (opcional, pero ayuda a algunos descompresores)
		        zipOut.putNextEntry(new ZipEntry(root));
		        zipOut.closeEntry();
	
		        // Para no repetir creación de directorios
		        Set<String> createdDirs = new HashSet<String>();
		        // Contador por carpeta para desambiguar nombres (1_, 2_, ...)
		        Map<String, Integer> countersPorDir = new HashMap<String, Integer>();
	
		        for (Expediente exp : expedientes) {
		            if (exp == null || exp.getContenido() == null || exp.getContenido().length == 0) {
		                continue;
		            }
	
		            // --------- Carpeta por idDoc ----------
		            String id = exp.getIdDoc();
		            if (id == null || id.trim().isEmpty()) id = "sin_id";
		            // Sanitiza para que no meta rutas ni caracteres raros
		            id = id.trim().replace("\\", "_").replace("/", "_");
		            String dirPath = root + id + "/";
	
		            // Crea la carpeta una sola vez
		            if (createdDirs.add(dirPath)) {
		                zipOut.putNextEntry(new ZipEntry(dirPath));
		                zipOut.closeEntry();
		            }
	
		            // --------- Nombre del archivo ----------
		            String fileName = (exp.getNombreArchivo() != null && !exp.getNombreArchivo().trim().isEmpty())
		                    ? exp.getNombreArchivo().trim()
		                    : "archivo";
	
		            String ext = (exp.getExtension() != null) ? exp.getExtension().trim() : "";
		            if (!ext.isEmpty() && !fileName.endsWith(ext)) {
		                fileName += ext; // en tu modelo las extensiones ya traen el punto (".pdf")
		            }
	
		            // Evita rutas y cosas raras en el nombre
		            fileName = fileName.replace("\\", "_").replace("/", "_");
	
		            // Número incremental por carpeta para evitar duplicados
		            Integer c = countersPorDir.get(dirPath);
		            c = (c == null) ? 1 : (c + 1);
		            countersPorDir.put(dirPath, c);
	
		            String entryName = dirPath + c + "_" + fileName;
	
		            // --------- Escribir la entrada ----------
		            ZipEntry zipEntry = new ZipEntry(entryName);
		            zipOut.putNextEntry(zipEntry);
		            zipOut.write(exp.getContenido());
		            zipOut.closeEntry();
		        }
	
		        zipOut.finish();
		        zipOut.flush();
	
		    } finally {
		        if (zipOut != null) try { zipOut.close(); } catch (IOException ignore) {}
		    }
		}
		
		public void setSiafaManejador(SiafaService siafaManejador) {
			this.siafaManejador = siafaManejador;
		}
	
		public void setUsuarioManejador(UsuarioService usuarioManejador) {
			this.usuarioManejador = usuarioManejador;
		}
	
		public void setMenusManejador(MenusService menusManejador) {
			this.menusManejador = menusManejador;
		}
	
		public void setGeneradorExcel(GeneradorExcel generadorExcel) {
			this.generadorExcel = generadorExcel;
		}
	
		public void setCatalogosService(CatalogosService catalogosService) {
			this.catalogosService = catalogosService;
		}
	
	}
