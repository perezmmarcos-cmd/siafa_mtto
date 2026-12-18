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
import finanmadrid.forms.originacion.RegresoOperacionForm;
import finanmadrid.persistencia.pojo.SqlFormatoPago;

/**
 * 
 * 
 *  @author AMARROQUIN
 *  @since 20190325
 * 
 */
public class RegresoOperacionAction extends MenuSiafaAction {
	
	private PagoOperacionesService pagoOperacionesManejador;
	

	protected void guardar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException,ValidationException {
		RegresoOperacionForm forma = (RegresoOperacionForm) form;
		pagoOperacionesManejador.ejecutarRegresoOperacion(forma.getIdProsOper(), forma.getIdRechazo(),forma.getComentarios());
	}
	
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		RegresoOperacionForm forma = (RegresoOperacionForm) form;
		
		SqlFormatoPago formatoPago = (SqlFormatoPago) pagoOperacionesManejador.consultaOperacionPendiente(forma.getIdOper());

		forma.setCliente(formatoPago.getNombreCliente());
		forma.setContrato(formatoPago.getContrato());
		forma.setOficina(formatoPago.getOficina());
	}

	public void setPagoOperacionesManejador(PagoOperacionesService pagoOperacionesManejador) {
		this.pagoOperacionesManejador = pagoOperacionesManejador;
	}
	

}
