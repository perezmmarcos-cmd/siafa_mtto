package finanmadrid.actions.menu;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.comun.seguridad.MenusService;
import finanmadrid.constantes.SiafaConstantes.Pantallas;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.menu.MainForm;

public class MainAction extends SiafaBaseAction {
	
	private MenusService menusManejador;
		
	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws ValidationException, FinanMadridException, Exception {
		MainForm forma = (MainForm) baseForm;
		if (forma.getOp() != null) {
			if (forma.getOp().equals("Catalogo")){
				forma.setForward("CATALOGO");
			}
			else if (forma.getOp().equals("Tarifas")){
				forma.setForward("TARIFAS");
			}
			else if (forma.getOp().equals("Personas")){
				forma.setForward("PERSONAS");
			}
			else if (forma.getOp().equals("Cotizador")){
				forma.setForward("COTIZADOR");
			}
			else if (forma.getOp().equals("Autorizaciones")){
				forma.setForward("AUTORIZACIONES");
			}
			else if (forma.getOp().equals("Apertura")){
				forma.setForward("APERTURA");
			}
			else if (forma.getOp().equals("Activacion")){
				forma.setForward("ACTIVACION");
			}
			else if (forma.getOp().equals("Consultas")){
				forma.setForward("CONSULTAS");
			}
			else if (forma.getOp().equals("Procesos")){
				forma.setForward("PROCESOS");
			}
			else if (forma.getOp().equals("Comision")){
				forma.setForward("COMISION");
			}
		} else {
			menusManejador.obtenerElementosMenu(Pantallas.PAN_MENU.getClave(), forma.getIdUsr());
		}

	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
	}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
	}

	public void setMenusManejador(MenusService menusManejador) {
		this.menusManejador = menusManejador;
	}

}
