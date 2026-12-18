package finanmadrid.actions;

import java.io.IOException;
import java.util.Set;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ActionMessages;
import org.fmm.archivos.ArchivoException;
import org.fmm.archivos.excel.GeneradorExcel;

import finanmadrid.beans.menu.PantallaBean;
import finanmadrid.comun.seguridad.MenusService;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.SiafaService;
import finanmadrid.dominio.login.UsuarioService;
import finanmadrid.dominio.procesos.ProcesosActivosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.exceptions.UserException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.CatPerfiles;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.servicios.CatalogosService;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * Controlador generico diseñado para construir pantallas con menu compartido
 * 
 * @author AMARROQUIN
 *
 */
public abstract class MenuSiafaAction extends Action {
	protected Log log = LogFactory.getLog(MenuSiafaAction.class);	
	
	protected FilterService filterService;
	protected CatalogosService catalogosService;
	protected MenusService menusManejador;
	protected SiafaService siafaManejador;
	protected GeneradorExcel generadorExcel;
	protected ProcesosActivosService procesosActivosManejador;
	protected UsuarioService usuarioManejador;	
	
	public ActionForward execute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		BaseForm forma = (BaseForm) form;
		try {
			
			obtenerUsuario(forma, request.getSession());
			
			if("init".equals(forma.getOp())) {
				init(mapping, forma, request, response);
			} else if("consultar".equals(forma.getOp())) {
				consultar(mapping, forma, request, response);
			} else if("guardar".equals(forma.getOp())) {
				guardar(mapping, forma, request, response);
			} else if("eliminar".equals(forma.getOp())) {
				eliminar(mapping, forma, request, response);
			}  else if("generarArchivo".equals(forma.getOp())) {
				generarArchivo(mapping, forma, request, response);
				if (!"text/html".equals(response.getContentType())){
					forma.setForward(null);
				}
			} else if("cargarArchivo".equals(forma.getOp())) {
				cargarArchivo(mapping, forma, request, response);
			} else if("limpiar".equals(forma.getOp())) {
				limpiar(mapping, forma, request, response);
			} else if("cancelar".equals(forma.getOp())) {
				cancelar(mapping, forma, request, response);
			} 
			
		} catch (Exception e) {			
			SiafaHandlerException.handler(e,forma.getErrores());
//			saveErrors(request,forma.getErrores());
		} finally {
			try {
				actualizarMenu(forma, request);
				obtenerDatosInicilizacionPantalla(forma, request);
			} catch (Exception e) {
				SiafaHandlerException.handler(e,forma.getErrores());
//				saveErrors(request,forma.getErrores());
			}
		}
			
		if (!forma.getMensajes().isEmpty()) {
			saveMessages(request, forma.getMensajes());
		}
		
		if (!forma.getErrores().isEmpty()) {
			saveErrors(request, forma.getErrores());
		}
		
		if (forma.getForward() != null) {
			return mapping.findForward(forma.getForward());
		} else {
			return null;
		}
	}
	
	
	protected void init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException,ValidationException {}
	
	protected void consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {}
	
	protected void guardar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException,ValidationException {}
	
	protected void eliminar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException,ValidationException {}
	
	protected void cancelar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException,ValidationException {}
	
	protected void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {}
	
	protected void cargarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {}
	
	protected void limpiar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException {}
	
	protected abstract void obtenerDatosInicilizacionPantalla(BaseForm form,HttpServletRequest request) throws FinanMadridException, ValidationException;


	/**
	 * Obtiene al usuario de una variable en sesion de struts llamada "ctUsr"
	 * 
	 * @param baseForm
	 * @param session
	 * @throws UserException
	 */
	protected CatUsuarios obtenerUsuario(HttpSession session) throws UserException {
		try {
			CatUsuarios usuarios = (CatUsuarios) session.getAttribute("ctUsr");
			if (usuarios == null) {
				throw new UserException("error.user.noses", "Caduco la sesión del usuario");
			}
			return usuarios;
		} catch (Exception e) {
			throw new UserException("error.user.noses", "Caduco la sesión del usuario");
		}
	}
	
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
	
	/**
	 * 
	 * @param baseForm
	 * @param request
	 * @throws UserException 
	 * @throws FinanMadridException 
	 */
	protected void actualizarMenu(BaseForm baseForm, HttpServletRequest request) throws UserException, FinanMadridException {
		baseForm.setUser(obtenerUsuario(request.getSession()));
		if (baseForm.getCvePantalla() != null) {
			
			PantallaBean pantallaBean = (PantallaBean) request.getSession().getAttribute("Pantalla_"+ baseForm.getCvePantalla());
			if (pantallaBean == null) {
				
				pantallaBean =  new PantallaBean();				
				if (baseForm.getCvePantalla() != null) {
					
					pantallaBean.setTitulo(menusManejador.obtenerTituloPantalla(baseForm.getCvePantalla()));
					if (baseForm.getIdUsr() != null) {
						
						pantallaBean.setMenu(menusManejador.obtenerElementosMenu(baseForm.getCvePantalla(), baseForm.getIdUsr()));
						if (baseForm.getCveSubPantalla() != null) {
							pantallaBean.setSubmenu(menusManejador.obtenerElementosSubMenu(baseForm.getCveSubPantalla(), baseForm.getIdUsr()));
						}
					}
				}
			} else {
			
				if (pantallaBean.getSubmenu().isEmpty()) {
					
					if (baseForm.getCveSubPantalla() != null) {
						if (baseForm.getIdUsr() != null) {
							pantallaBean.setSubmenu(menusManejador.obtenerElementosSubMenu(baseForm.getCveSubPantalla(), baseForm.getIdUsr()));
						}
					}
				}
			}
			
			baseForm.setPantallaBean(pantallaBean);
			request.getSession().setAttribute("Pantalla_" + baseForm.getCvePantalla(), pantallaBean);
		}
	}
	
	/**
	 * 
	 * @param request
	 * @param mensajes
	 */
	protected void registrarMensajes(final HttpServletRequest request, final ActionMessages mensajes) {
		log.debug("Registrando mensajes...");
		if (mensajes != null && !mensajes.isEmpty()) {
			saveMessages(request, mensajes);
		}
	}
	
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setCatalogosService(CatalogosService catalogosService) {
		this.catalogosService = catalogosService;
	}


	public void setMenusManejador(MenusService menusManejador) {
		this.menusManejador = menusManejador;
	}

	public void setSiafaManejador(SiafaService siafaManejador) {
		this.siafaManejador = siafaManejador;
	}

	public FilterService getFilterService() {
		return filterService;
	}

	public CatalogosService getCatalogosService() {
		return catalogosService;
	}

	public MenusService getMenusManejador() {
		return menusManejador;
	}

	public SiafaService getSiafaManejador() {
		return siafaManejador;
	}

	public void setGeneradorExcel(GeneradorExcel generadorExcel) {
		this.generadorExcel = generadorExcel;
	}

	public void setProcesosActivosManejador(ProcesosActivosService procesosActivosManejador) {
		this.procesosActivosManejador = procesosActivosManejador;
	}

	public void setUsuarioManejador(UsuarioService usuarioManejador) {
		this.usuarioManejador = usuarioManejador;
	}

	
}
