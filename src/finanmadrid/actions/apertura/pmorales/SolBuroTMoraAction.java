package finanmadrid.actions.apertura.pmorales;

import hildebrando.framework.logging.Logger;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.ActionErrors;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.beans.apertura.solicitud.SolicitudOperacionBean;
import finanmadrid.comun.dominio.Manejador;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.apertura.solicitud.SolicitudManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;

public class SolBuroTMoraAction  extends SiafaBaseAction
{
	@Override
	protected void ejecutarOperacion(BaseForm form, HttpSession session, HttpServletRequest request, HttpServletResponse response) 
		throws ValidationException, FinanMadridException, Exception 
	{
		ActionErrors errores = new ActionErrors();
	    Manejador manager = new Manejador();
		manager.getCatalogaError().setErrores(errores);
		SolicitudOperacionBean bean = new SolicitudOperacionBean();
		bean.setIdProsOper(Parser.mkLong((String)session.getAttribute("idProsOper")));
		Logger.log(Logger.INFO , SolBuroTMoraAction.class.getName() + " usr: " + form.getUsr() + " sol: " + bean.getIdProsOper());
		SolicitudManejador manejador = new SolicitudManejador();
		manejador.mkSolOpera(bean);
		
		if(bean.getSolMorBean() != null && bean.getSolMorBean().getTitular() != null)
		{
			session.setAttribute("solOpera", bean.getSolMorBean().getTitular());
			form.setForward("EXITO");
		}		
		if (!errores.isEmpty())
		{
			form.setForward("FALLA");
		}
		
	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception { }
}
