package finanmadrid.actions.autorizaciones;


import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import finanmadrid.constantes.AutorizacionesConstantes.PantallasAutorizaciones;
import finanmadrid.dominio.tarifas.FacultadesService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.autorizaciones.AutorizacionBaseForm;
import finanmadrid.forms.autorizaciones.AutorizacionesHomeForm;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class AutorizacionesHomeAction extends AutorizacionBaseAction {

	private FacultadesService facultadesManejador;
	private static final String facultad = "ALERTA_BURO";
	
	@Override
	public void ejecutarOperacion(AutorizacionBaseForm autorizacionBaseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ValidationException {
		AutorizacionesHomeForm autorizacionesForm = (AutorizacionesHomeForm) autorizacionBaseForm;
		autorizacionesForm.setAction("autorizacionesHome");
		autorizacionesForm.setForward("autorizacionesHome");
		autorizacionesForm.setPaginaInicio(true);
		if(facultadesManejador.validaFacultades(autorizacionesForm.getUser(), facultad)){
			autorizacionesForm.setFacultadHabilitada(true);
		}else{
			autorizacionesForm.setFacultadHabilitada(false);
		}

		
	}

	@Override
	public void postOperacion(AutorizacionBaseForm autorizacionBaseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException {
		session.setAttribute("idScr", PantallasAutorizaciones.MENU_AUTORIZACIONES.getClave().toString());
	}

	public void setFacultadesManejador(FacultadesService facultadesManejador) {
		this.facultadesManejador = facultadesManejador;
	}
	
}
