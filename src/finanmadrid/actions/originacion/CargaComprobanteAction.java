/**
 * 
 */
package finanmadrid.actions.originacion;

import java.io.IOException;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.dominio.originacion.PagoOperacionesService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.originacion.CargaComprobanteForm;
import finanmadrid.persistencia.pojo.SqlFormatoPago;

/**
 * 
 * 
 *  @author AMARROQUIN
 *  @since 20190325
 * 
 */
public class CargaComprobanteAction extends MenuSiafaAction {
	
	private PagoOperacionesService pagoOperacionesManejador;

	protected void guardar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException {
		CargaComprobanteForm forma = (CargaComprobanteForm) form;
		try {
			
			if(forma.getFile() == null) {
					throw new ValidationException("error.validacion","Archivo vacío");
			}
			
			pagoOperacionesManejador.guardarPago(forma.getIdProsOper(), forma.getFile().getFileName(), forma.getFile().getInputStream(), forma.getFile().getFileSize(), forma.getUser());
		
		} catch (ValidationException e) {
			throw e;
//		} catch (FinanMadridException e) {
//			throw e;
		} catch (IOException e) {
			throw new FinanMadridException(e,"error.general","Al guardar pago.");
		}
		
	}
	
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		CargaComprobanteForm forma = (CargaComprobanteForm) form;
		
		SqlFormatoPago formatoPago = (SqlFormatoPago) pagoOperacionesManejador.consultaOperacionPendiente(forma.getIdOper());

		forma.setCliente(formatoPago.getNombreCliente());
		forma.setContrato(formatoPago.getContrato());
		forma.setOficina(formatoPago.getOficina());
		
	}

	public void setPagoOperacionesManejador(PagoOperacionesService pagoOperacionesManejador) {
		this.pagoOperacionesManejador = pagoOperacionesManejador;
	}

	
}
