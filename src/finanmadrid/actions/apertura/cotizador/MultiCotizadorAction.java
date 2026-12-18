package finanmadrid.actions.apertura.cotizador;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.dominio.apertura.cotizador.MultiCotizadorService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.apertura.cotizador.CotizadorForm;

public class MultiCotizadorAction extends SiafaBaseAction{
	private MultiCotizadorService multiCotizadorManejador;
	
	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {
		
		CotizadorForm form=(CotizadorForm)baseForm;
		
		if(form.getOp()!=null){
			if("seteoSeguros".equals(form.getOp())){
				System.out.println("final...");
			}
		}
		
	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {

		CotizadorForm form=(CotizadorForm)baseForm;
		if(form.getOp()!=null){
			if("seteoSeguros".equals(form.getOp())){
				form.setForward("EXITO");
			}
		}
		

		
	}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
	}
	
	public void setMultiCotizadorManejador(
			MultiCotizadorService multiCotizadorManejador) {
		this.multiCotizadorManejador = multiCotizadorManejador;
	}
}
