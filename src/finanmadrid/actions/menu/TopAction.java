package finanmadrid.actions.menu;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.comun.seguridad.MenusService;
import finanmadrid.constantes.SiafaConstantes.Pantallas;
import finanmadrid.dominio.catalogos.ControlSesionesService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.menu.MenuForm;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class TopAction extends SiafaBaseAction {

	private MenusService menusManejador;
	private ControlSesionesService controlSesionesManejador;
	@Override
	protected void ejecutarOperacion(BaseForm form, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws ValidationException, FinanMadridException, Exception {
		MenuForm bean = (MenuForm) form;
		bean.setListaOpciones(menusManejador.obtenerElementosMenu(Pantallas.PAN_MENU.getClave(), bean.getUser().getIdUsuario()));
		
		if(bean.isLimpiaSesiones()){
			liberarSesiones(bean.getIdUsr());
		}
		
	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
	}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
	}

	public void liberarSesiones(Long idUsuario)throws FinanMadridException{
		try {
			controlSesionesManejador.liberarSesiones(idUsuario);
		} catch (Exception e) {

		}
	}

	
	public void setControlSesionesManejador(
			ControlSesionesService controlSesionesManejador) {
		this.controlSesionesManejador = controlSesionesManejador;
	}
	
	public void setMenusManejador(MenusService menusManejador) {
		this.menusManejador = menusManejador;
	}

}
