package finanmadrid.actions.reportes;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import finanmadrid.actions.SiafaAction;
import finanmadrid.actions.SiafaMessageFactory;
import finanmadrid.comun.seguridad.MenusService;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.forms.reportes.ReportesSiafaForm;

/**
 * Controlador generico diseñado para construir pantallas con menu compartido para el Modulo Reportes
 * 
 * @author amarroqu
 *
 *@deprecated use {@link #MenuSiafaAction()} instead. 
 */
@Deprecated
public class ReportesSiafaAction extends SiafaAction {
	private static Log log = LogFactory.getLog(ReportesSiafaAction.class);
	
	private MenusService menusManejador;
	
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		ReportesSiafaForm repotesSiafaForm = (ReportesSiafaForm) form;
		 repotesSiafaForm.setForward(SiafaConstantes.EXITO);
		
		 try {
			getUsuario(repotesSiafaForm, request.getSession());
			log.info( SiafaMessageFactory.getMessageResource(request,"Accion.init",repotesSiafaForm.getUser().getUsuario()));
			request.getSession().setAttribute("idScr", null);
		 } catch (Exception e) {
			SiafaHandlerException.handler(e,repotesSiafaForm.getErrores());
		} finally {
			actualizarMenu(repotesSiafaForm,request.getSession());
		}
		return mapping.findForward(repotesSiafaForm.getForward());
	}
	
	
	protected void actualizarMenu(ReportesSiafaForm repotesSiafaForm, HttpSession session) {
		try {
			getUsuario(repotesSiafaForm, session);
//			repotesSiafaForm.setMenuReportes(menusManejador.obtenerElementosMenu(PantallasReportes.MENU_REPORTES.getClave(), repotesSiafaForm.getIdUsr()));	
		} catch (Exception e) {
			SiafaHandlerException.handler(e,repotesSiafaForm.getErrores());
		}
		
	}
	
	public void setMenusManejador(MenusService menusManejador) {
		this.menusManejador = menusManejador;
	}


}
