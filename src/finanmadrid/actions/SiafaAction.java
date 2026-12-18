package finanmadrid.actions;

import java.util.Set;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.LogFactory;
import org.apache.struts.Globals;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMessage;
import org.apache.struts.action.ActionMessages;
import org.apache.struts.actions.DispatchAction;
import org.fmm.archivos.excel.GeneradorExcel;
import org.fmm.logger.RegistroPorNivel;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.beans.menu.PantallaBean;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.seguridad.MenusService;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.AdminUsrService;
import finanmadrid.dominio.SiafaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.exceptions.UserException;
import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.CatPerfiles;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.servicios.CatalogosService;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * @author jesusechn
 * 
 */
public abstract class SiafaAction extends DispatchAction {
	{log = LogFactory.getLog(SiafaAction.class);}
	
	private FilterService filterService;
	protected CatalogosService catalogosService;
	private AdminUsrService adminUsrManejador;
	private MenusService menusManejador;
	protected SiafaService siafaManejador;
	protected RegistroPorNivel registroTiempo;
	protected GeneradorExcel generadorExcel;
	
	/**
	 * 
	 * @param request
	 * @param errores
	 */
	protected void registrarErrores(final HttpServletRequest request, final ActionErrors errores) {
		log.debug("Registrando errores...");
		if (errores != null && !errores.isEmpty()) {
			errores.properties();
			saveErrors(request, errores);
		}
	}


	/**
	 * Method <b>registraError</b> Registra una lista de mensajes de error para
	 * su despliegue en la pagina
	 * 
	 * @param request
	 * @param mensajes
	 *            Lista de mensajes
	 */
	protected void registraError(HttpServletRequest request, ActionErrors errors, String... mensajes) {
		if (mensajes != null) {
			for (String msg : mensajes) {
				errors.add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage(msg));
			}
		}
		request.setAttribute(Globals.ERROR_KEY, errors);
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

	protected String obtenerNombreUsuario(HttpSession session) throws UserException {
		try {
			String usuario = (String) session.getAttribute("user");
			if (Str.esVacio(usuario)) {
				throw new UserException("error.user.noses", "Caduco la sesión del usuario");
			}
			return usuario;
		} catch (Exception e) {
			throw new UserException("error.user.noses", "Caduco la sesión del usuario");
		}
	}
	/**
	 * Obtiene al usuario de una variable en sesion de struts llamada "ctUsr"
	 * 
	 * @param baseForm
	 * @param session
	 * @throws UserException
	 * @throws FinanMadridException
	 */
	@SuppressWarnings("unchecked")
	public void getUsuario(BaseForm baseForm, HttpSession session) throws UserException, FinanMadridException {
		log.debug("Obteniendo usuario de la sesión y consultando sus perfiles...");
		if (baseForm.getUser() == null) {
			baseForm.setUser((CatUsuarios) session.getAttribute("ctUsr"));
			baseForm.setPerfilesUser((Set<CatPerfiles>) session.getAttribute("perfiles"));
		}
		if (baseForm.getUser() != null) {
			if (baseForm.getPerfilesUser() == null) {
				baseForm.setPerfilesUser(adminUsrManejador.getPerfilesFromUser(baseForm.getUser()));
			}
		} else {
			baseForm.setForward(SiafaConstantes.NOSES);
			throw new UserException("error.user.noses", "Caduco la sesión del usuario");
		}
	}

	/**
	 * Obtiene al usuario de una variable en sesion de struts llamada "ctUsr"
	 * 
	 * @param baseForm
	 * @param session
	 * @throws UserException
	 */
	protected CatUsuarios getUsuario(Long id) throws UserException {
		try {
			return (CatUsuarios) siafaManejador.findById(id, CatUsuarios.class);
		} catch (Exception e) {
			throw new UserException("error.user.noses", "Caduco la sesión del usuario");
		}
	}


	/**
	 * 
	 * @param nameArchivo
	 * @param response
	 * @param pdfasbytes
	 */
	public void subirResponsePDF(String nameArchivo, byte[] pdfasbytes, HttpServletResponse response) {
		try {
			ServletOutputStream stream = response.getOutputStream();
			response.setContentType("application/pdf");
			response.setContentLength(pdfasbytes.length);
			response.setHeader("Content-disposition", "inline;filename=\"" + nameArchivo + ".pdf\"");
			response.addHeader("Content-description", "Event Attendees");
			stream.write(pdfasbytes);
			stream.flush();
			stream.close();
		} catch (Exception e) {
			e.printStackTrace();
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
	
	protected void actualizarMenu(BaseForm baseForm, HttpServletRequest request) {
		try {
			baseForm.setUser(obtenerUsuario(request.getSession()));
			if (baseForm.getCvePantalla() != null) {
				PantallaBean pantallaBean = (PantallaBean) request.getSession().getAttribute("Pantalla_"+ baseForm.getCvePantalla());
				if (pantallaBean == null) {
					pantallaBean =  new PantallaBean();
					pantallaBean.setTitulo(menusManejador.obtenerTituloPantalla(baseForm.getCvePantalla()));
					pantallaBean.setMenu(menusManejador.obtenerElementosMenu(baseForm.getCvePantalla(), baseForm.getIdUsr()));						
					request.getSession().setAttribute("Pantalla_" + baseForm.getCvePantalla(), pantallaBean);
				}
				baseForm.setPantallaBean(pantallaBean);
			}
		} catch (Exception e) {
			e.printStackTrace();
			SiafaHandlerException.handler(e,baseForm.getErrores());
			saveErrors(request,baseForm.getErrores());
		}
	}

	public SiafaService getSiafaManejador() {
		return siafaManejador;
	}

	public void setSiafaManejador(SiafaService siafaManejador) {
		this.siafaManejador = siafaManejador;
	}

	public FilterService getFilterService() {
		return filterService;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public AdminUsrService getAdminUsrManejador() {
		return adminUsrManejador;
	}

	public void setAdminUsrManejador(AdminUsrService adminUsrManejador) {
		this.adminUsrManejador = adminUsrManejador;
	}
	
	public CatalogosService getCatalogosService() {
		return catalogosService;
	}

	public void setCatalogosService(CatalogosService catalogosService) {
		this.catalogosService = catalogosService;
	}

	public MenusService getMenusManejador() {
		return menusManejador;
	}

	public void setMenusManejador(MenusService menusManejador) {
		this.menusManejador = menusManejador;
	}

	public void setGeneradorExcel(GeneradorExcel generadorExcel) {
		this.generadorExcel = generadorExcel;
	}

}
