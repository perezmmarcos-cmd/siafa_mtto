package finanmadrid.actions;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.LogFactory;

import finanmadrid.forms.BaseForm;

/**
 * 
 * @author 
 *
 */
/**
 * Controlador de pantalla "Home"
 * 
 * Descripcion: Utilizado como pantalla de inicio de cada modulo
 * Responsable: Sistemas 
 * 
 * @author amarroqu
 *
 */
public class HomeAction extends MenuSiafaAction {

	
	{log = LogFactory.getLog(HomeAction.class);}
	
	
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) {}

}
