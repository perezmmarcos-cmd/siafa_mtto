package finanmadrid.actions.catalogos;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.beans.catalogos.ControlDesbloqueoSesionesBean;
import finanmadrid.dominio.catalogos.ControlDesbloqueoUsuariosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.catalogos.SesionesUsuariosForm;
import finanmadrid.persistencia.pojo.SqlControlDesbloqueoSesiones;

public class SesionesUsuariosAction extends SiafaBaseAction{
	private static Log log = LogFactory.getLog(SesionesUsuariosAction.class);
	private ControlDesbloqueoUsuariosService controlDesbloqueoUsuariosManejador;
	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {
		
		SesionesUsuariosForm form = (SesionesUsuariosForm) baseForm;
		log.info("Usuario:"+form.getUser().getUsuario()+" - Ingreso a Pantalla de Sesiones de Usuario ...");		
		
		if (form.getOp() != null){
			if(form.getOp().equals("desbloquearSesionInd")){
				log.info("Usuario:"+form.getUser().getUsuario()+" - Desbloqueo de sesión...");
				controlDesbloqueoUsuariosManejador.guardarDesbloqueoSesionesIndi(form.getIdBitacoraLogeo());
				form.setMensajePersonalizado("Realizo Desbloqueo de sesión...");
			}
			if ("DesbloquearMasiva".equals(form.getOp())){
				log.info("Usuario:"+form.getUser().getUsuario()+" - Desbloqueo Masivo  ...");
				controlDesbloqueoUsuariosManejador.guardarDesbloqueoSesionesMasivo();
				form.setMensajePersonalizado("Desbloqueo Masivo, exitoso ...");
			}
			
		}
		
		setearDatosBeanSesion(controlDesbloqueoUsuariosManejador.consultarSesionesBloqueados(null,null,null), form);
		request.setAttribute("sesionOcupadaList", form.getSesionOcupadaList());
		
	}

	private void setearDatosBeanSesion(List<SqlControlDesbloqueoSesiones> list, SesionesUsuariosForm form)throws FinanMadridException{
		try {
			for (SqlControlDesbloqueoSesiones element : list) {
				ControlDesbloqueoSesionesBean bean = new ControlDesbloqueoSesionesBean();
				bean.setIdBitacoraLogeoBean(element.getIdBitacoraLogeo());
				bean.setIdUsuarioBean(element.getIdUsuario());
				bean.setUsuarioBean(element.getUsuario());
				bean.setNombreCompletoBean(element.getNombreCompleto());
				bean.setDescripcionBean(element.getDescripcion());				
				bean.setIdTipoSesion(element.getIdTipoSesion());
				bean.setControlSesiones(element.getControlSesiones());
				if(element.getFechaUltimaSesion() != null){
					bean.setFechaUltimaSesion(element.getFechaUltimaSesion());
				}
				form.getSesionOcupadaList().add(bean);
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
