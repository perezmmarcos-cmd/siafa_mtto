package finanmadrid.actions.index;

import java.io.IOException;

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

public class LogOutAction extends Action {
	private final Log log = LogFactory.getLog(IndexAction.class);
	
	public ActionForward execute(ActionMapping mapping,ActionForm form,HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		HttpSession session = request.getSession(true);

		log.info("Sesion Cerrada "+ session.getAttribute("user") != null ? "Usuario " + session.getAttribute("user") : "");
		while (request.getSession().getAttributeNames().hasMoreElements()) {
			request.getSession().removeAttribute((String) request.getSession().getAttributeNames().nextElement());
		}
		session.invalidate();
		return mapping.findForward("LOGOUT");
	}
	
}
