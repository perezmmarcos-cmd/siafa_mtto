package finanmadrid.actions.consulta;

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
import org.fmm.logger.RegistroTiempos;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.consultas.AmortizacionManejador;
import finanmadrid.forms.consulta.AmortizacionForm;

public class AmortizacionAction extends Action
{
	public ActionForward execute(ActionMapping mapping,ActionForm form,HttpServletRequest request, HttpServletResponse response)
		throws IOException, ServletException
	{
		String forward = "NOSES";
		ActionErrors errores = new ActionErrors();
		HttpSession session = request.getSession(true);
		if(session.getAttribute("ctUsr") == null)
		{
			return mapping.findForward(forward);
		}
		AmortizacionForm iform = (AmortizacionForm)form;
		AmortizacionManejador handler = new AmortizacionManejador();
		Logger.log(Logger.INFO, AmortizacionAction.class.getName() + " sol: " + request.getParameter("idProsOper"));
		RegistroTiempos tiempo = new RegistroTiempos("COBRANZA_TABLA_AMORTIZA","CONSULTAR");
		tiempo.start();
		handler.mkBean(iform, Parser.mkLong((String)request.getParameter("idProsOper")));
		tiempo.detener();
		tiempo.imprimir();
		if(iform.getOper() != null){
			if(iform.getOper().getFechaFirma() != null){
				iform.setFechaFirmaTxt(Parser.shDate(iform.getOper().getFechaFirma()));
			}
		}
		if(iform.getOper() == null)
			forward = "FALLA";
		else
			forward = "EXITO";
		if (!errores.isEmpty())
		{
			saveErrors(request, errores);
		}
		request.setAttribute("bnAmtz", iform);
		return mapping.findForward(forward);
	}
}