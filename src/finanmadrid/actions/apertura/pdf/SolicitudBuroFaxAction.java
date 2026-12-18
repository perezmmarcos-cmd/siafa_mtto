package finanmadrid.actions.apertura.pdf;

import hildebrando.framework.logging.Logger;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.Action;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import finanmadrid.beans.apertura.pdf.SolicitudBuroFaxBean;
import finanmadrid.dominio.apertura.fisicas.BuroManejador;

public class SolicitudBuroFaxAction extends Action
{
	public ActionForward execute(ActionMapping mapping,ActionForm form,HttpServletRequest request, 
			HttpServletResponse response) throws IOException, ServletException
	{
		String forward = "EXITO";
		ActionErrors errores = new ActionErrors();
		BuroManejador manejador = new BuroManejador();
		manejador.getCatalogaError().setErrores(errores);
		HttpSession session = request.getSession(true);
		String user = (String) session.getAttribute("user");
		Logger.log(Logger.INFO, "USUARIO: " + user + " FECHA: " + new java.util.Date() + " autorizaciones cuestionarioBuro.jsp");
		
		SolicitudBuroFaxBean bean = new SolicitudBuroFaxBean();
		bean.setIdPersona((String) session.getAttribute("idPersona"));
		bean.setIdProsOper((String) session.getAttribute("idProsOper"));
		bean.setRol("1");
		manejador.solFaxBuro(bean);
		session.setAttribute("solBuroFax",bean);
		if (!errores.isEmpty()) 
		{
			saveErrors(request, errores);
			forward = "FALLA";
		}
		return mapping.findForward(forward);
	}
}
