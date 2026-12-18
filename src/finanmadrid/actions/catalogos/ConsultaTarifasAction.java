package finanmadrid.actions.catalogos;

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
import org.jdom.Element;

public class ConsultaTarifasAction extends Action 
{
	
	public ActionForward execute(ActionMapping mapping,ActionForm form,HttpServletRequest request, HttpServletResponse response) 
	throws IOException, ServletException
	{	
		String forward = "EXITO";
		ActionErrors errores = new ActionErrors();
		//CatTarifasForm forma = (CatTarifasForm) form;

//		CatTarifasManejador manejador = new CatTarifasManejador();
//		manejador.getCatalogaError().setErrores(errores);
		HttpSession session = request.getSession(true);
		String req_uid = (String) session.getAttribute("user");
//		forma.setTxtUsuario(req_uid);
		Logger.log(Logger.INFO, "USUARIO: " + req_uid + " FECHA: " + new java.util.Date() + " ConsultaTarifasAction");

		String vOP=request.getParameter("op");

		Element command = new Element("xml_data");		
		if (vOP=="numCondiciones")
		   {
			command.addContent(new Element("numCondiciones").addContent("5"));
		   }
		
		if (!errores.isEmpty())
		{
			saveErrors(request, errores);
			forward = "FALLA";

		}
		request.setAttribute("xmlData",command);
		return mapping.findForward(forward);
	}
}
