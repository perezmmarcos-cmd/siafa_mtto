package finanmadrid.actions.catalogos.soporte;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.dominio.soporte.ParametrosSistemaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.catalogos.soporte.ParametrosForm;

/**
 * 
 * 
 *  @author AMARROQUIN
 *  @version 20150522 - version inicial
 * 
 */
public class ParametrosAction extends MenuSiafaAction {
	
	protected ParametrosSistemaService parametrosSistemaManejador;
	
	
	@Override
	protected void consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ValidationException {
		ParametrosForm forma = (ParametrosForm) form;
		
		forma.setParametrosList(parametrosSistemaManejador.consultarParametros(forma.getIdParametro(), forma.getValor(), forma.getDescripcion()));
	}
	
	@Override
	protected void eliminar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ValidationException {
		ParametrosForm forma = (ParametrosForm) form;
		parametrosSistemaManejador.eliminarParametro(forma.getIdParametro());

	}
	
	
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
	}
	

	
	public void setParametrosSistemaManejador(ParametrosSistemaService parametrosSistemaManejador) {
		this.parametrosSistemaManejador = parametrosSistemaManejador;
	}

}
