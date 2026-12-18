package finanmadrid.actions.index;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMessage;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.comun.dominio.Str;
import finanmadrid.constantes.LoginConstantes.TipoSesionesAbiertas;
import finanmadrid.constantes.SiafaConstantes.NumeracionTipoPantalla;
import finanmadrid.dominio.catalogos.ControlSesionesService;
import finanmadrid.dominio.login.UsuarioService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.index.CambioContraseniaForm;
import finanmadrid.persistencia.pojo.FmatfTBitacoraLogeo;

/**
 * @version 2.0 Reingenieria y modificacion a logs
 * @author AMARROQUIN
 *
 */
public class CambioContraseniaAction extends SiafaBaseAction {
	private final Log log = LogFactory.getLog(CambioContraseniaAction.class);
	
	private UsuarioService usuarioManejador;
	private ControlSesionesService controlSesionesManejador;

	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws ValidationException, FinanMadridException, Exception {
		CambioContraseniaForm forma = (CambioContraseniaForm) baseForm;
		FmatfTBitacoraLogeo bitacoraLogeo = new FmatfTBitacoraLogeo();
		forma.setTxtUsuario(forma.getUser().getUsuario()); 
		if (Str.tieneValor(forma.getOp())) {
			if ("Modificar".equals(forma.getOp())) {
				log.info("USUARIO: " + forma.getTxtUsuario() + " - Cambiando contraseña...");
				controlSesionesManejador.guardarLimpiandoSesiones(forma.getUser().getIdUsuario());
				usuarioManejador.guardarModificacionPassword(forma.getTxtUsuario(), forma.getTxtPassword(), forma.getTxtPasswordNew(), forma.getTxtPasswordNewConf());
				//aca va el limpiador de pop up
				bitacoraLogeo = usuarioManejador.primeraVezLogeo(forma.getUser().getIdUsuario()); 
				if(bitacoraLogeo.getFmatfTCatPrimeraVezLogeo().getIdPrimeraVezLogeo() == 0){
					usuarioManejador.actualizaPrimeraVezLogeo(forma.getTxtUsuario());
				}
				
				baseForm.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("exito.guardardo","La contraseña "));
				forma.setMsj("");

				
			}
			else if("Flujo".equals(forma.getOp())) {
				baseForm.setForward("ACTPASS");
			}
		}

		if(forma.isValidaPopup()){
			controlSesionesManejador.guardarPantallaPassword(forma.getUser().getIdUsuario(),NumeracionTipoPantalla.PANTALLA_POPUP.getId());
		}

		
		
	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
	}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
	}

	public void guardarSesiones(Long idUsuario)throws FinanMadridException{
		try {
			controlSesionesManejador.guardarSesionesValidas(idUsuario, TipoSesionesAbiertas.UNA_SESION.getId());
		} catch (Exception e) {

		}
	}
	
	public void setControlSesionesManejador(
			ControlSesionesService controlSesionesManejador) {
		this.controlSesionesManejador = controlSesionesManejador;
	}
	
	
	public void setUsuarioManejador(UsuarioService usuarioManejador) {
		this.usuarioManejador = usuarioManejador;
	}

	
}