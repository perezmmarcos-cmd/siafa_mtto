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
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.dominio.catalogos.tarifas.CanalesService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.catalogos.tarifas.CanalTarifasForm;
import finanmadrid.persistencia.pojo.tarifas.CatCanales;

/**
 * 
 * 
 *  @author AMARROQUIN
 *  @version 20170828 - version inicial
 * 
 */
public class CanalTarifasAction extends MenuSiafaAction {
	private static Log log = LogFactory.getLog(CanalTarifasAction.class);
	
	private CanalesService canalesManejador;

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#guardar(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	protected void guardar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException {
		CanalTarifasForm forma = (CanalTarifasForm) form;		
		log.info(forma.getUser().getUsuario()+": Guardando tarifas en canal...");
			
		canalesManejador.guardarTarifas(forma.getCboCanal(), forma.getTarifasAsignadas());
		consultar(mapping, forma, request, response);
		
		forma.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("exito.guardardo","El canal"));
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#consultar(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	protected void consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException {
		CanalTarifasForm forma = (CanalTarifasForm) form;		
		log.info(forma.getUser().getUsuario()+": Consultando tarifas en canal...");
		
		if (forma.getCboCanal() != null) {
			forma.setTarifasDisponiblesList(canalesManejador.consultarTarifas(forma.getCboCanal(), false));
			forma.setTaifasAsignadasList(canalesManejador.consultarTarifas(forma.getCboCanal(), true));
		} else {
			forma.setTarifasDisponiblesList( new ArrayList<ClaveDescripcion>());
			forma.setTaifasAsignadasList( new ArrayList<ClaveDescripcion>());
		}		
	}
	
	/*
	 * (non-JR+avadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.BaseForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		log.debug("Cargando datos iniciales pantalla Canal Tarifas...");
		CanalTarifasForm forma = (CanalTarifasForm) form;
		
		forma.setCanalesList(catalogosService.getCatalogoComoClaveDescripcion(CatCanales.class, "cveCanal", "descripcion", Order.asc("descripcion")));
		
	}

	public void setCanalesManejador(CanalesService canalesManejador) {
		this.canalesManejador = canalesManejador;
	}
	
}
