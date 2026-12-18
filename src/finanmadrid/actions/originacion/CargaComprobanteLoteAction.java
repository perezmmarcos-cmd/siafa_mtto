/**
 * 
 */
package finanmadrid.actions.originacion;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.dominio.originacion.PagoOperacionesService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.originacion.CargaComprobanteLoteForm;

/**
 * 
 * 
 *  @author AMARROQUIN
 *  @since 20190325
 * 
 */
public class CargaComprobanteLoteAction extends MenuSiafaAction {
	
	private PagoOperacionesService pagoOperacionesManejador;
	

	protected void guardar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException,ValidationException {
		CargaComprobanteLoteForm forma = (CargaComprobanteLoteForm) form;
		
//		pagoOperacionesManejador.guardarPagos(forma.getDirectorio());
		
	}
	
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
	}

	public void setPagoOperacionesManejador(PagoOperacionesService pagoOperacionesManejador) {
		this.pagoOperacionesManejador = pagoOperacionesManejador;
	}
	

}
