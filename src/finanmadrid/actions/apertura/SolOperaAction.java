package finanmadrid.actions.apertura;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMessages;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.beans.apertura.solicitud.SolicitudOperacionBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.apertura.solicitud.SolicitudManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;

public class SolOperaAction extends SiafaBaseAction
{
	private SolicitudManejador manejador = new SolicitudManejador();
	
	/**
	 * Obtiene del contexto los parametros necesarios para el funcinamiento de las diferentes operaciones
	 * 
	 * @param session
	 * @param datosGeneralesForm
	 */
	private void obtenerParametrosDelContexto(SolicitudOperacionBean bean, HttpSession session) 
	{
		if(bean.getIdProsOper() == null)
		{
			bean.setIdProsOper(Parser.mkLong((String) session.getAttribute("idProsOper")));			
		}
		bean.setTipoPersona(TipoPersona.getTipoPersonaById(Parser.mkLong((String) session.getAttribute("TipoPersona"))));
	}

	@Override
	protected void ejecutarOperacion(BaseForm form, HttpSession session, HttpServletRequest request, HttpServletResponse response) 
		throws ValidationException, FinanMadridException, Exception 
	{
	    manejador.getCatalogaError().setErrores(new ActionErrors());
	    manejador.getCatMensaje().setMensajes(new ActionMessages());
		SolicitudOperacionBean vo = new SolicitudOperacionBean();
		vo.setIdProsOper(Parser.mkLong((String) request.getParameter("idProsOper")));
		obtenerParametrosDelContexto(vo, session);
		manejador.mkSolOpera(vo);
		
		if(vo.getSolFisBean() != null) {
			form.setForward("EXFIS");
		}
		if(vo.getSolMorBean() != null) {
			form.setForward("EXMOR");
		}
		session.setAttribute("solOpera", vo);
		if (manejador.getCatalogaError().isError()) 
		{
			form.setForward("FALLA");
			saveErrors(request, ((ActionErrors)manejador.getCatalogaError().getErrores()));
		}
		if (!((ActionMessages)manejador.getCatMensaje().getMensajes()).isEmpty()) 
		{
			saveMessages(request, ((ActionMessages)manejador.getCatMensaje().getMensajes()));
		}		
	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {}
}
