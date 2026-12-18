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
import finanmadrid.forms.catalogos.soporte.ParametroEdicionForm;
import finanmadrid.persistencia.pojo.CatParametros;

/**
 * 
 * 
 *  @author AMARROQUIN
 *  @version 20150531 - version inicial
 * 
 */
public class ParametroEdicionAction extends MenuSiafaAction {
	
	protected ParametrosSistemaService parametrosSistemaManejador;
	
	@Override
	protected void guardar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ValidationException {
		ParametroEdicionForm forma = (ParametroEdicionForm) form;
		parametrosSistemaManejador.guardarParametro(forma.getIdParametro(), forma.getValor(), forma.getDescripcion());
		parametrosSistemaManejador.actualizarSingleton();
		forma.setGuardarExito(true);
	}
	
	
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		ParametroEdicionForm forma = (ParametroEdicionForm) form;
		
		if (forma.getIdParametro() != null) {
			CatParametros catParametros = (CatParametros) siafaManejador.findById(forma.getIdParametro(), CatParametros.class);
			
			forma.setDescripcion(catParametros.getDescripcion());
			forma.setValor(catParametros.getValor());
		}
	}
	

	
	public void setParametrosSistemaManejador(ParametrosSistemaService parametrosSistemaManejador) {
		this.parametrosSistemaManejador = parametrosSistemaManejador;
	}

}
