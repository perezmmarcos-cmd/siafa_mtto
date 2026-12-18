/**
 * 
 */
package finanmadrid.actions.catalogos.tarifas;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.catalogos.tarifas.TarifaPlazosForm;
import finanmadrid.persistencia.pojo.PlazosMaximos;
import finanmadrid.persistencia.pojo.tarifas.VwTarifas;

/**
 * 
 * 
 *  @author AMARROQUIN
 *  @version 20170828 - version inicial
 * 
 */
public class TarifaPlazosAction extends TarifaAction {
	private static Log log = LogFactory.getLog(TarifaPlazosAction.class);
	
	
	@SuppressWarnings("unchecked")
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		log.debug("Cargando datos iniciales pantalla tarifa plazos maximos...");
		
		TarifaPlazosForm forma = (TarifaPlazosForm) form;
		if (forma.getIdEntidad() != null) {
			VwTarifas tarifa = (VwTarifas) siafaManejador.findById(forma.getIdEntidad(), VwTarifas.class);
			super.cargarDatosTarifa(tarifa, forma);
			
			forma.setIdTipoAutoTarifa(tarifa.getIdTipoAutoTarifa());
			
			List<PlazosMaximos> plazosList = (List<PlazosMaximos>) siafaManejador.findByProperty("cveTarifa", forma.getIdEntidad(), PlazosMaximos.class);
			forma.setPlazosList(plazosList);
		}
	}
	
}
