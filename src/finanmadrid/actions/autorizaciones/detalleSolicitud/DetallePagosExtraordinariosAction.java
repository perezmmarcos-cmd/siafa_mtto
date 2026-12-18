package finanmadrid.actions.autorizaciones.detalleSolicitud;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.actions.autorizaciones.AutorizacionBaseAction;
import finanmadrid.dominio.solicitud.DatosUnidadService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.autorizaciones.AutorizacionBaseForm;
import finanmadrid.forms.autorizaciones.detalleSolicitud.DetallePagosExtForm;
import finanmadrid.persistencia.pojo.VariantesExtra;

/**
 * 
 * @author cchora
 */
public class DetallePagosExtraordinariosAction extends AutorizacionBaseAction {
	private static final Log log = LogFactory.getLog(DetallePagosExtraordinariosAction.class);
	private DatosUnidadService datosUnidadManejador;


	@Override
	public void ejecutarOperacion(AutorizacionBaseForm autorizacionBaseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ValidationException {
		DetallePagosExtForm detallePagosExtForm = (DetallePagosExtForm) autorizacionBaseForm;
		autorizacionBaseForm.setAction("detallePagosIrregulares");
		autorizacionBaseForm.setForward("detallePagosIrregulares");
		log.info("Mostrando detalle de pagos extraordinarios de la solicitud "+detallePagosExtForm.getIdSolicitud()+".");
		List<VariantesExtra> pagosIrregulares = datosUnidadManejador.consultaPagosIrregulates(detallePagosExtForm.getIdSolicitud());
		detallePagosExtForm.setPagosIrregulares(pagosIrregulares);
	}

	@Override
	public void postOperacion(AutorizacionBaseForm autorizacionBaseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException {
	}

	public void setDatosUnidadManejador(DatosUnidadService datosUnidadManejador) {
		this.datosUnidadManejador = datosUnidadManejador;
	}
}
