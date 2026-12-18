package finanmadrid.actions.autorizaciones;

import hildebrando.framework.util.FechaUtil;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.comun.seguridad.MenusService;
import finanmadrid.constantes.AutorizacionesConstantes.PantallasAutorizaciones;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.constantes.SiafaConstantes.ParametrosBD;
import finanmadrid.dominio.SiafaService;
import finanmadrid.dominio.login.UsuarioService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.exceptions.UserException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.autorizaciones.AutorizacionBaseForm;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.solicitud.SolicitudesAsignadasSqlFilter;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.servicios.CatalogosService;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * @author amarroqu
 */
public abstract class AutorizacionBaseAction extends Action  {

	protected SiafaService siafaManejador;
	protected FilterService filterService;
	protected CatalogosService catalogosService;
	protected UsuarioService usuarioManejador;
	protected MenusService menusManejador;

	public ActionForward execute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {

		HttpSession session = request.getSession(true);
		AutorizacionBaseForm autorizacionBaseForm = (AutorizacionBaseForm) form;
		try {
			autorizacionBaseForm.setPaginaInicio(false);
			
			getUsuario(autorizacionBaseForm, session);
			autorizacionBaseForm.setDiasVigenciaPwdBuro(validarPasswordBuro());
			setTotalSolicitudes(autorizacionBaseForm);

			ejecutarOperacion(autorizacionBaseForm, session, request, response);
			
			
			request.setAttribute("menuAutorizaciones", menusManejador.obtenerElementosMenu(PantallasAutorizaciones.MENU_AUTORIZACIONES.getClave(),autorizacionBaseForm.getUser().getIdUsuario()));
			
		} catch (Exception e) {			
			SiafaHandlerException.handler(e,autorizacionBaseForm);
		} finally {
			try {
				postOperacion(autorizacionBaseForm, session, request, response);	
			} catch (Exception e2) {
				SiafaHandlerException.handler(e2,autorizacionBaseForm);
			}
			
		}
		
		if (!autorizacionBaseForm.getMensajes().isEmpty()) {
			saveMessages(request, autorizacionBaseForm.getMensajes());
		}
		if (!autorizacionBaseForm.getErrores().isEmpty()) {
			saveErrors(request, autorizacionBaseForm.getErrores());
		}

		if (Str.tieneValor(autorizacionBaseForm.getForward())){
			return mapping.findForward(autorizacionBaseForm.getForward());
		} else {
			return null;
		}
	}

	/**
	 * Obtiene al usuario de una variable en sesion de struts llamada "ctUsr"
	 * 
	 * @param aperturaBaseForm
	 * @param session
	 * @throws UserException
	 * @throws FinanMadridException
	 */
	protected void getUsuario(AutorizacionBaseForm aperturaBaseForm, HttpSession session) throws UserException, FinanMadridException {
		if (aperturaBaseForm.getUser() == null) {
			aperturaBaseForm.setUser((CatUsuarios) session.getAttribute("ctUsr"));
		}
		if (aperturaBaseForm.getUser() != null) {
			if (aperturaBaseForm.getPerfilesUser() == null) {
				aperturaBaseForm.setPerfilesUser(usuarioManejador.consultarPerfiles(aperturaBaseForm.getUser().getIdUsuario()));
			}
		} else {
			throw new UserException("error.user.noses", "Caduco la sesión del usuario");
		}
	}
	
	
	protected int validarPasswordBuro() throws UserException, FinanMadridException {
		CatParametros parametro = (CatParametros) siafaManejador.findById(ParametrosBD.BURO_PASSWORD_FECHA.getId(),CatParametros.class);
		Date fechaPassword=Parser.mkDate(parametro.getValor(), "yyyy-MM-dd");
		int totalDias = FechaUtil.calcularDias(fechaPassword);
		return totalDias;
	}
	
	protected void setTotalSolicitudes(AutorizacionBaseForm autorizacionBaseForm) throws FinanMadridException {
		try {
			// Llenamos la tabla de Solicitudes
			SolicitudesAsignadasSqlFilter sqlfilter = new SolicitudesAsignadasSqlFilter(usuarioManejador.getDatosPerNivelByUsuario(autorizacionBaseForm.getUser()), true, EstatusOperacion.RECONCIDERAR.getClave());
			sqlfilter.setUniqueOperation(UniqueOperation.count());
			autorizacionBaseForm.setSolicitudesConsiderar(((BigDecimal) filterService.getUniqueResultBySqlFilter(sqlfilter)).intValue());
			
			sqlfilter = new SolicitudesAsignadasSqlFilter(usuarioManejador.getDatosPerNivelByUsuario(autorizacionBaseForm.getUser()), true, EstatusOperacion.INGRESADA.getClave());
			sqlfilter.setUniqueOperation(UniqueOperation.count());
			autorizacionBaseForm.setSolicitudesIngresadas(((BigDecimal) filterService.getUniqueResultBySqlFilter(sqlfilter)).intValue());
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al obtener el toral de solicitudes");
		}
		
	}


	/**
	 * Configura un conjunto de operaciones a seleccionar mediante el atributo op del objecto aperturaform 
	 * 
	 * @param aperturaform
	 * @param session
	 * @param request
	 * @param response
	 * @throws ValidationException
	 * @throws FinanMadridException
	 * @throws Exception
	 */
	 protected abstract void ejecutarOperacion(AutorizacionBaseForm autorizacionBaseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws ValidationException, FinanMadridException;
	
	/**
	 * Instrucciones que cirran la ejecución de la operación 
	 * 
	 * @param aperturaform
	 * @param session
	 * @param request
	 * @param response
	 * @throws FinanMadridException
	 * @throws Exception
	 */
	 protected abstract void postOperacion(AutorizacionBaseForm autorizacionBaseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException;

	
	 

	public void setSiafaManejador(SiafaService siafaManejador) {
		this.siafaManejador = siafaManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setCatalogosService(CatalogosService catalogosService) {
		this.catalogosService = catalogosService;
	}

	public void setUsuarioManejador(UsuarioService usuarioManejador) {
		this.usuarioManejador = usuarioManejador;
	}

	public void setMenusManejador(MenusService menusManejador) {
		this.menusManejador = menusManejador;
	}

}
