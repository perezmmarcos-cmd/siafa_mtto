package finanmadrid.actions.apertura.pmorales.aval;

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

import finanmadrid.beans.apertura.solicitud.AvalBean;
import finanmadrid.beans.apertura.solicitud.SolicitudOperacionBean;
import finanmadrid.comun.dominio.Manejador;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.apertura.solicitud.SolicitudManejador;

public class SolBuroAMoraAction extends Action 
{
	public ActionForward execute(ActionMapping mapping,ActionForm form,HttpServletRequest request, HttpServletResponse response)
		throws IOException, ServletException
	{
		String forward = "NOSES";
		ActionErrors errores = new ActionErrors();
	    Manejador manager = new Manejador();
		manager.getCatalogaError().setErrores(errores);
		HttpSession session = request.getSession(true);
		String req_uid = (String) session.getAttribute("user");
		if(req_uid.equals(null))
		{
			return mapping.findForward(forward);
		}
		SolicitudOperacionBean bean = new SolicitudOperacionBean();
		bean.setIdProsOper(Parser.mkLong((String)session.getAttribute("idProsOper")));
		Logger.log(Logger.INFO , SolBuroAMoraAction.class.getName() + " usr: " + req_uid + " id: " + bean.getIdProsOper());
		SolicitudManejador manejador = new SolicitudManejador();
		manejador.mkSolOpera(bean);
		String idPersona = (String) session.getAttribute("idPersonaAval");
		if(bean.getSolMorBean() != null && idPersona != null)
		{
			for(int i=0; i<bean.getAvales().size(); i++)
			{
				AvalBean aval = (AvalBean) bean.getAvales().get(i);
				if(aval.getTp() == 2 && aval.getMora().getMoral().getMoral().getIdPersona().equals(new Long(idPersona)))
				{
					session.setAttribute("solOpera", aval.getMora());
					forward = "EXITO";
				}
			}
		}
		if (!errores.isEmpty())
		{
			forward = "FALLA";
		}
		return mapping.findForward(forward);
	}

}
