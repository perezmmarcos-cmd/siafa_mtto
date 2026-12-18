/**
 * 
 */
package finanmadrid.actions.catalogos.tarifas;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ActionMessage;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.dominio.catalogos.tarifas.CanalesService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.catalogos.tarifas.TarifaCanalesForm;

/**
 * 
 * 
 *  @author AMARROQUIN
 *  @version 20170828 - version inicial
 * 
 */
public class TarifaCanalesAction extends TarifaAction {
	
	private static Log log = LogFactory.getLog(TarifaCanalesAction.class);
	
	private CanalesService canalesManejador;

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#guardar(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	protected void guardar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException {
		TarifaCanalesForm forma = (TarifaCanalesForm) form;		
		log.info(forma.getUser().getUsuario()+": Guardando tarifas en canal...");
			
		tarifasManejador.guardarCanales(forma.getIdEntidad(), forma.getCanalesAsignadas());
		
		forma.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("exito.guardardo","El canal"));
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.BaseForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		log.debug("Cargando datos iniciales pantalla tarifa canales...");
		TarifaCanalesForm forma = (TarifaCanalesForm) form;
		if (forma.getIdEntidad() != null) {
			super.cargarDatosTarifa(forma.getIdEntidad(), forma);
			forma.setCanalesDisponiblesList(canalesManejador.consultarCanalesTarifa(forma.getIdEntidad(), false));
			forma.setCanalesAsignadasList(canalesManejador.consultarCanalesTarifa(forma.getIdEntidad(), true));
			
		} else {
			forma.setCanalesDisponiblesList( new ArrayList<ClaveDescripcion>());
			forma.setCanalesAsignadasList( new ArrayList<ClaveDescripcion>());
		}
		
	}

	public void setCanalesManejador(CanalesService canalesManejador) {
		this.canalesManejador = canalesManejador;
	}

}
