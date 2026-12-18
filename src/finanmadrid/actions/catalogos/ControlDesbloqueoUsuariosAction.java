package finanmadrid.actions.catalogos;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.beans.catalogos.ControlDesbloqueoUsuariosBean;
import finanmadrid.dominio.catalogos.ControlDesbloqueoUsuariosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.catalogos.ControlDesbloqueoUsuariosForm;
import finanmadrid.persistencia.pojo.SqlControlDesbloqueoUsuarios;

public class ControlDesbloqueoUsuariosAction extends SiafaBaseAction{
	private static Log log = LogFactory.getLog(ControlDesbloqueoUsuariosAction.class);
	private ControlDesbloqueoUsuariosService controlDesbloqueoUsuariosManejador;
	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {
		
		ControlDesbloqueoUsuariosForm form = (ControlDesbloqueoUsuariosForm) baseForm;
		log.info("Usuario:"+form.getUser().getUsuario()+" - Ingreso a Pantalla de Desbloqueo ...");		
		
		if (form.getOp() != null){
			if ("DesbloquearIndivi".equals(form.getOp())){
				log.info("Usuario:"+form.getUser().getUsuario()+" - Desbloqueo Individual de Usuario: "+form.getUsuario()+" ...");
				controlDesbloqueoUsuariosManejador.guardarDesbloqueoUsuariosIndi(form.getIdBitacoraLogeo());
				form.setMensajePersonalizado("Desbloqueo exitoso: usuario: "+form.getUsuario()+" ...");
			}
			if ("DesbloquearMasiva".equals(form.getOp())){
				log.info("Usuario:"+form.getUser().getUsuario()+" - Desbloqueo Masivo  ...");
				controlDesbloqueoUsuariosManejador.guardarDesbloqueoUsuariosMasivo();
				form.setMensajePersonalizado("Desbloqueo Masivo, exitoso ...");
			}
			
		}
		setearDatosBean(controlDesbloqueoUsuariosManejador.consultarUsuariosBloqueados(null, null, null), form);
		request.setAttribute("bloqueadosList", form.getUsuariosBloqueadosList());
		
	}

	/**
	 * 
	 * @param list
	 * @param form
	 * @throws FinanMadridException
	 */
	private void setearDatosBean(List<SqlControlDesbloqueoUsuarios> list, ControlDesbloqueoUsuariosForm form)throws FinanMadridException{
		try {
			for (SqlControlDesbloqueoUsuarios element : list) {
				ControlDesbloqueoUsuariosBean bean = new ControlDesbloqueoUsuariosBean();
				bean.setControlConteoBean(element.getControlConteo());
				bean.setIdBitacoraLogeoBean(element.getIdBitacoraLogeo());
				bean.setIdAccesoLogeo(element.getIdAccesoLogeo());
				bean.setIdUsuarioBean(element.getIdUsuario());
				bean.setUsuarioBean(element.getUsuario());
				bean.setNombreCompletoBean(element.getNombreCompleto());
				bean.setDescripcionBloqueo(element.getDescripcionBloqueo());				
				
				form.getUsuariosBloqueadosList().add(bean);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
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
