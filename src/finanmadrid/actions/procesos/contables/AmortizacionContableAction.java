package finanmadrid.actions.procesos.contables;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.ActionErrors;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.dominio.procesos.contables.AmortizacionContableService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.procesos.contables.AmortizacionContableForm;

public class AmortizacionContableAction  extends SiafaBaseAction 
{
	private AmortizacionContableService amortizacionContableManejador;
	
	@Override
	protected void ejecutarOperacion(BaseForm form, HttpSession session, HttpServletRequest request, HttpServletResponse response)
		throws ValidationException, FinanMadridException, Exception 
	{
		ActionErrors errores = new ActionErrors();
		AmortizacionContableForm forma = (AmortizacionContableForm) form;	
		
		if (request.getParameter("id_oper")!= null)
			forma.setId_oper((String)request.getParameter("id_oper"));
		forma.setListAmortizacion(amortizacionContableManejador.getAmortizacionContable(Long.parseLong(forma.getId_oper())));

		request.setAttribute("frmAmortizacion", forma);
		if (!errores.isEmpty()) 
		{
			saveErrors(request, errores);
			form.setForward("FALLA");
		}
	}

	public AmortizacionContableService getAmortizacionContableManejador() {
		return amortizacionContableManejador;
	}

	public void setAmortizacionContableManejador(
			AmortizacionContableService amortizacionContableManejador) {
		this.amortizacionContableManejador = amortizacionContableManejador;
	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {}
}

