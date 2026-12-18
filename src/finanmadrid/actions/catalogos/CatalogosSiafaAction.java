package finanmadrid.actions.catalogos;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import finanmadrid.actions.SiafaAction;
import finanmadrid.actions.SiafaMessageFactory;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.forms.BaseForm;

/**
 * Controlador generico diseñado para construir pantallas con menu compartido para el Modulo Catalogos
 * 
 * @author amarroqu
 *
 * @deprecated use {@link #MenuSiafaAction} instead. 
 */
@Deprecated
public class CatalogosSiafaAction extends SiafaAction {
	private static Log log = LogFactory.getLog(CatalogosSiafaAction.class);
	
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		BaseForm forma = (BaseForm) form;
		 forma.setForward(SiafaConstantes.EXITO);
		 try {
			getUsuario(forma, request.getSession());
			log.info( SiafaMessageFactory.getMessageResource(request,"Accion.init",forma.getUser().getUsuario()));
			request.getSession().setAttribute("idScr", null);
		 } catch (Exception e) {
			SiafaHandlerException.handler(e,forma.getErrores());
		} finally {
			actualizarMenu(forma,request);
		}
		return mapping.findForward(forma.getForward());
	}
	
	
	protected void actualizarMenu(BaseForm forma, HttpServletRequest request) {
		try {
			getUsuario(forma, request.getSession());
//			forma.setMenu(getMenusManejador().obtenerElementosMenu(PantallasReportes.MENU_CATALOGOS.getClave(), forma.getIdUsr()));	
		} catch (Exception e) {
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}
		
	}

}
