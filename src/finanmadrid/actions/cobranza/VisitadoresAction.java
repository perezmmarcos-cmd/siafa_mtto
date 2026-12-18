package finanmadrid.actions.cobranza;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import finanmadrid.actions.SiafaAction;
import finanmadrid.dominio.cobranza.VisitadoresService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.cobranza.VisitadoresForm;


public class VisitadoresAction extends SiafaAction{
	VisitadoresService visitadoresManejador;
	
	public ActionForward inicio(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response) {
		VisitadoresForm visitadoresForm = (VisitadoresForm) form;
		try {
			cargaListas(visitadoresForm);
		} catch (FinanMadridException ee) {
			ee.printStackTrace();
		}
		return mapping.findForward("EXITO");
	}

	public ActionForward guarda(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response) {
		VisitadoresForm visitadoresForm = (VisitadoresForm) form;
		try {
			//cargaListas(visitadoresForm);
			visitadoresManejador.guardarAsignacionVisitadores(visitadoresForm);
			cargaListas(visitadoresForm);
		} catch (FinanMadridException ee) {
			ee.printStackTrace();
		}
		return mapping.findForward("EXITO");
	}
	private void cargaListas(VisitadoresForm visitadoresForm)
			throws FinanMadridException {
		visitadoresManejador.reloadCombos(visitadoresForm);
	}
	
	public VisitadoresService getVisitadoresManejador() {
		return visitadoresManejador;
	}

	public void setVisitadoresManejador(VisitadoresService visitadoresManejador) {
		this.visitadoresManejador = visitadoresManejador;
	}
}
