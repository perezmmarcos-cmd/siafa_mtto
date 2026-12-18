package finanmadrid.actions.apertura.cotizador;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import finanmadrid.actions.SiafaAction;
import finanmadrid.dominio.apertura.cotizador.CotizacionesService;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.forms.apertura.cotizador.CorreoCotizadorForm;

public class CorreoCotizadorAction extends SiafaAction {
	
	private CotizacionesService cotizacionesManejador;
	
	
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {		
		CorreoCotizadorForm forma = (CorreoCotizadorForm) form;
		forma.setForward("EXITO");
		try {
			forma.setMail(cotizacionesManejador.obtenerCorreoFactura(Long.valueOf(forma.getIdProsOper())));
		} catch (Exception e) {
			e.printStackTrace();
			forma.setErrores(SiafaHandlerException.handler(e));
		}
		return mapping.findForward(forma.getForward());
	}

	
	public ActionForward guardar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {		
		CorreoCotizadorForm forma = (CorreoCotizadorForm) form;
		forma.setForward("EXITO");
		try {
			cotizacionesManejador.guardarCorreoFactura(Long.valueOf(forma.getIdProsOper()), forma.getMail());
		} catch (Exception e) {
			e.printStackTrace();
			forma.setErrores(SiafaHandlerException.handler(e));
		}
		return mapping.findForward(forma.getForward());
	}


	public void setCotizacionesManejador(CotizacionesService cotizacionesManejador) {
		this.cotizacionesManejador = cotizacionesManejador;
	}
	
}
