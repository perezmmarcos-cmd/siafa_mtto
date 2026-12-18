package finanmadrid.actions.apertura.pfisicas;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.Action;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

public class AutenticaBuroAction extends Action
{
	public ActionForward execute(ActionMapping mapping,ActionForm form,HttpServletRequest request, 
			HttpServletResponse response) throws IOException, ServletException
	{
		String forward = "EXITO";
		ActionErrors errores = new ActionErrors();
		//CuestionarioBuroForm forma = (CuestionarioBuroForm) form;

		//BuroManejador manejador = new BuroManejador();		
		
		//ServletContext autorizaCont = servlet.getServletContext().getContext(DataHard.CONTEXT_RISK);
		//String solicitud = request.getParameter("solicitud");
		//RespuestaAutenticacionVO rvo = (RespuestaAutenticacionVO) autorizaCont.getAttribute("solicitud" + solicitud);
		//autorizaCont.removeAttribute("solicitud" + solicitud);
		//manejador.guardaRespAutenticaBuro(forma, rvo);

		if (!errores.isEmpty()) {
			forward = "FALLA";
		}
		return mapping.findForward(forward);
	}

}
