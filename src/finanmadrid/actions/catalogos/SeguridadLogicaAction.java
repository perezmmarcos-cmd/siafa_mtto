package finanmadrid.actions.catalogos;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.dominio.catalogos.ControlDesbloqueoUsuariosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.catalogos.SeguridadLogicaForm;

public class SeguridadLogicaAction extends SiafaBaseAction{
	private static Log log = LogFactory.getLog(SeguridadLogicaAction.class);
	private ControlDesbloqueoUsuariosService controlDesbloqueoUsuariosManejador;
	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {
		
		SeguridadLogicaForm form = (SeguridadLogicaForm) baseForm;
		log.info("Usuario:"+form.getUser().getUsuario()+" - Parametros Seguridad Logica ...");		
		
		if (form.getOp() != null){
			if ("actualizarBloqueo".equals(form.getOp())){
				log.info("Usuario:"+form.getUser().getUsuario()+" - Realizo Actualización de intentos para Bloquear ...");
				controlDesbloqueoUsuariosManejador.guardarMaximaCantidadBloqueos(form.getIntentosBloqueo());
				form.setMensajePersonalizado("Actualización de intentos para Bloquear, exitosa ...");
			}
			if(form.getOp().equals("actualizarDias")){
				log.info("Usuario:"+form.getUser().getUsuario()+" - Realizo Actualización de dias de inactividad...");
				controlDesbloqueoUsuariosManejador.guardarMaximoDiasInactividad(form.getMaxDiasInactividad());
				form.setMensajePersonalizado("Actualización de dias de inactividad, exitosa ...");
			}
			if(form.getOp().equals("actualizarDiasConteo")){
				log.info("Usuario:"+form.getUser().getUsuario()+" - Realizo Actualización de dias de conteo password...");
				controlDesbloqueoUsuariosManejador.guardarMaximoDiasConteoPass(form.getMaxDiasCambioPass());
				form.setMensajePersonalizado("Actualización de dias conteo password, exitosa ...");
			}
			if(form.getOp().equals("actualizarHistorico")){
				log.info("Usuario:"+form.getUser().getUsuario()+" - Realizo Actualización de historico de passwords...");
				controlDesbloqueoUsuariosManejador.guardarHistoricoPass(form.getMaxPasswordsAValidar());
				form.setMensajePersonalizado("Actualización de no. de contraseñas a validar, exitosa ...");
			}
			if(form.getOp().equals("actualizarMinutos")){
				log.info("Usuario:"+form.getUser().getUsuario()+" - Desbloqueo de sesión...");
				controlDesbloqueoUsuariosManejador.guardarMinutosSesiones(form.getMinutosSesion());
				form.setMensajePersonalizado("Realizo actualización para minutos en sesión ...");
			}
			
		}
		form.setIntentosBloqueo(Long.valueOf(controlDesbloqueoUsuariosManejador.consultarConteoBloqueos()));
		form.setMaxDiasInactividad(Long.valueOf(controlDesbloqueoUsuariosManejador.consultarDiasInactividad()));
		form.setMaxDiasCambioPass(Long.valueOf(controlDesbloqueoUsuariosManejador.consultarDiasConteoPass()));
		form.setMaxPasswordsAValidar(Long.valueOf(controlDesbloqueoUsuariosManejador.consultarMaxHistPass()));
		form.setMinutosSesion(Long.valueOf(controlDesbloqueoUsuariosManejador.consultarMinutosSesiones()));
	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		
	}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		
	}


	public void setControlDesbloqueoUsuariosManejador(
			ControlDesbloqueoUsuariosService controlDesbloqueoUsuariosManejador) {
		this.controlDesbloqueoUsuariosManejador = controlDesbloqueoUsuariosManejador;
	}

	
}
