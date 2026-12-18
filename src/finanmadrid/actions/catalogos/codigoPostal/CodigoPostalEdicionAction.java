/**
 * 
 */
package finanmadrid.actions.catalogos.codigoPostal;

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
import finanmadrid.dominio.domicilios.ColoniasService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.catalogos.codigoPostal.CodigoPostalForm;
import finanmadrid.persistencia.pojo.CatCiudades;
import finanmadrid.persistencia.pojo.CatEstados;
import finanmadrid.persistencia.pojo.Cp;

/**
 * 
 * 
 *  @author AMARROQUIN
 *  @version 20170828 - version inicial
 * 
 */
public class CodigoPostalEdicionAction extends MenuSiafaAction {
	private static Log log = LogFactory.getLog(CodigoPostalEdicionAction.class);
	
	private ColoniasService coloniasManejador; 
	
	/**
	 * Carga archivo de rechazado por hacienda
	 * 
	 */
	@Override
	protected void guardar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException {
		CodigoPostalForm forma = (CodigoPostalForm) form;		
		log.info(forma.getUser().getUsuario()+": Guardando codigo postal...");
			
		coloniasManejador.guardarColonia(forma.getIdCp(), forma.getIdEstado(), forma.getIdCiudad(), forma.getCodigoPostal(), forma.getAsentamiento(), forma.getTipoAsentamiento(), forma.getMunicipio(), forma.getIdAsentaCpcons());
		coloniasManejador.guardarCiudad(forma.getIdCiudad(),forma.getMunicipioCnvb());
		
		forma.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("exito.guardardo","La colonia"));
	}
	
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		CodigoPostalForm forma = (CodigoPostalForm) form;
		forma.setEstadosList(catalogosService.getCatalogoComoClaveDescripcion(CatEstados.class, "cveEstado", "descripcion", Order.asc("descripcion")));
		
		if (forma.getIdCp() != null) {
			Cp cp = (Cp) siafaManejador.findById(forma.getIdCp(), Cp.class);
			forma.setIdAsentaCpcons(cp.getIdAsentaCpcons());
			forma.setCodigoPostal(cp.getCp());
			forma.setIdEstado(cp.getCatEstados().getCveEstado());
			forma.setIdCiudad(cp.getCatCiudades().getCveCiudad());
			forma.setMunicipio(cp.getMunicipio());
			forma.setAsentamiento(cp.getAsenta());
			forma.setTipoAsentamiento(cp.getTipoAsenta());
			forma.setCiudadesList(catalogosService.getCatalogoComoClaveDescripcion(CatCiudades.class, "cveCiudad", "descripcion", Order.asc("descripcion"),true, "catEstados.cveEstado", cp.getCatEstados().getCveEstado()));
		
			CatCiudades catCiudades = (CatCiudades) siafaManejador.findUniqueByProperties(CatCiudades.class, "cveCiudad = ? ", cp.getCatCiudades().getCveCiudad());
			forma.setMunicipioCnvb(catCiudades.getMunicipioCnbv());
		}
	}

	public void setColoniasManejador(ColoniasService coloniasManejador) {
		this.coloniasManejador = coloniasManejador;
	}	

}
