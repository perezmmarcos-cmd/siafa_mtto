/**
 * 
 */
package finanmadrid.actions.catalogos;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.dominio.catalogos.RechazadosSHCPService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.catalogos.RechazadosSHCPForm;

/**
 * 
 * 
 *  @author AMARROQUIN
 *  @version 20/07/2015 - version inicial
 * 
 */
public class RechazadosSHCPAction extends MenuSiafaAction {
	private static Log log = LogFactory.getLog(RechazadosSHCPAction.class);
	
	private RechazadosSHCPService rechazadosSHCPManejador;
	
	
	/**
	 * Elimina todos los rechazados 
	 * 
	 */
	@Override
	protected void eliminar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException,ValidationException {
		RechazadosSHCPForm forma = (RechazadosSHCPForm) form;
		if ("eliminarTodos".equals(forma.getSubOp())) {
			log.info(forma.getUser().getUsuario()+": Eliminando personas rechazadas por SHCP...");			
			rechazadosSHCPManejador.eliminarRechazados();
		} else if ("eliminar".equals(forma.getSubOp())) {
			log.info(forma.getUser().getUsuario()+": Eliminando persona rechazada por SHCP...");
			if (forma.getIdRechazado() == null){
				throw new ValidationException("error.validacion", "Se debe seleccionar una persona rechazada");
			}
			rechazadosSHCPManejador.eliminarRechazado(forma.getIdRechazado());
			forma.setRechazadosList(rechazadosSHCPManejador.consultaLoteRechazados(forma.getRfcBuscar(), forma.getNombreBuscar()));	
		}
	}
		
	/**
	 * Consulta rechazados registrados 
	 * 
	 */
	@Override
	protected void consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {
		RechazadosSHCPForm forma = (RechazadosSHCPForm) form;
		log.info(forma.getUser().getUsuario()+": Consultando personas rechazadas por SHCP...");
		forma.setRechazadosList(rechazadosSHCPManejador.consultaLoteRechazados(forma.getRfcBuscar(), forma.getNombreBuscar()));
	}

	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
	}

	public void setRechazadosSHCPManejador(RechazadosSHCPService rechazadosSHCPManejador) {
		this.rechazadosSHCPManejador = rechazadosSHCPManejador;
	}

	

}
