package finanmadrid.actions.catalogos.codigoPostal;

/***
 * @author jeanvega
 **/
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.domicilios.ColoniasService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.catalogos.codigoPostal.CodigoPostalForm;
import finanmadrid.persistencia.pojo.CatEstados;

/**
 * 
 * @author AMARROQUIN
 * @version 20170828 - version inicial
 *
 */
public class CodigoPostalAction extends MenuSiafaAction {

	private ColoniasService coloniasManejador; 

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#consultar(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	protected void consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {
		CodigoPostalForm forma = (CodigoPostalForm) form;

		forma.getPagColonias().updateCurrentPage(request);
		forma.getPagColonias().setMaxRows(coloniasManejador.contarColonias(forma.getIdEstado(), forma.getIdCiudad(), forma.getCodigoPostal(), forma.getAsentamiento(), forma.getTipoAsentamiento(), forma.getMunicipio()));
		forma.setColoniasList(coloniasManejador.consultarColonias(forma.getIdEstado(), forma.getIdCiudad(), forma.getCodigoPostal(), forma.getAsentamiento(), forma.getTipoAsentamiento(), forma.getMunicipio(), forma.getPagColonias().getCurrentIndex(), forma.getPagColonias().getPageSize()));
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#generarArchivo(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	protected void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		CodigoPostalForm forma = (CodigoPostalForm) form;
		
		forma.setColoniasList(coloniasManejador.consultarColonias(forma.getIdEstado(), forma.getIdCiudad(), forma.getCodigoPostal(), forma.getAsentamiento(), forma.getTipoAsentamiento(), forma.getMunicipio()));		
		generadorExcel.generarArchivo(Archivos.CODIGO_POSTAL,response, forma.getColoniasList());
		forma.setForward(null);
		
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#eliminar(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	protected void eliminar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException,ValidationException {
		CodigoPostalForm forma = (CodigoPostalForm) form;
		try {
			coloniasManejador.eliminarColonia(forma.getIdCp());	
		} catch (ValidationException e) {
			throw e;
		} finally {
			forma.setColoniasList(coloniasManejador.consultarColonias(forma.getIdEstado(), forma.getIdCiudad(), forma.getCodigoPostal(), forma.getAsentamiento(), forma.getTipoAsentamiento(), forma.getMunicipio()));
		}
		
		
	}
	
	
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		CodigoPostalForm forma = (CodigoPostalForm) form; 
		forma.setEstadosList(catalogosService.getCatalogoComoClaveDescripcion(CatEstados.class, "cveEstado", "descripcion", Order.asc("descripcion")));
	}

	public void setColoniasManejador(ColoniasService coloniasManejador) {
		this.coloniasManejador = coloniasManejador;
	}


}