/**
 * 
 */
package finanmadrid.actions.catalogos.tarifas;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.catalogos.tarifas.TarifaCondicionesForm;
import finanmadrid.persistencia.pojo.tarifas.VwTarifas;

/**
 * 
 * 
 *  @author AMARROQUIN
 *  @version 20170927 - version inicial
 * 
 */
public class TarifaCondicionesAction extends TarifaAction {
	private static Log log = LogFactory.getLog(TarifaCondicionesAction.class);
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.catalogos.tarifas.TarifaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.BaseForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		log.debug("Cargando datos iniciales pantalla tarifa condiciones...");
		TarifaCondicionesForm forma = (TarifaCondicionesForm) form;
		
		if (forma.getIdEntidad() != null) {
			VwTarifas tarifa = (VwTarifas) siafaManejador.findById(forma.getIdEntidad(), VwTarifas.class);
			super.cargarDatosTarifa(tarifa, forma);
		
			forma.setCondicionesList(consultasTarifasManejador.consultarCondiciones(forma.getIdEntidad()));
		}
	}
	
}
