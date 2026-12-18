package finanmadrid.forms.catalogos;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.beans.catalogos.ControlDesbloqueoSesionesBean;
import finanmadrid.beans.catalogos.ControlDesbloqueoUsuariosBean;
import finanmadrid.forms.BaseForm;

@SuppressWarnings("serial")
public class ControlDesbloqueoUsuariosForm extends BaseForm {
	private Long   idBitacoraLogeo;
	private String usuario;
	private Long   idUsuario;
	private Long   intentosBloqueo;
	private Long 	maxDiasInactividad;
	private List<ControlDesbloqueoUsuariosBean> usuariosBloqueadosList;
	private String  mensajePersonalizado ="";
	private Long    maxDiasCambioPass;
	private Long 	maxPasswordsAValidar;
	private List<ControlDesbloqueoSesionesBean>  sesionOcupadaList;
	private Long   minutosSesion;

	public Long getMinutosSesion() {
		return minutosSesion;
	}

	public void setMinutosSesion(Long minutosSesion) {
		this.minutosSesion = minutosSesion;
	}

	public Long getMaxPasswordsAValidar() {
		return maxPasswordsAValidar;
	}

	public void setMaxPasswordsAValidar(Long maxPasswordsAValidar) {
		this.maxPasswordsAValidar = maxPasswordsAValidar;
	}

	public Long getMaxDiasInactividad() {
		return maxDiasInactividad;
	}

	public void setMaxDiasInactividad(Long maxDiasInactividad) {
		this.maxDiasInactividad = maxDiasInactividad;
	}
	public String getMensajePersonalizado() {
		return mensajePersonalizado;
	}

	public void setMensajePersonalizado(String mensajePersonalizado) {
		this.mensajePersonalizado = mensajePersonalizado;
	}

	public Long getIntentosBloqueo() {
		return intentosBloqueo;
	}

	public void setIntentosBloqueo(Long intentosBloqueo) {
		this.intentosBloqueo = intentosBloqueo;
	}

	public Long getIdBitacoraLogeo() {
		return idBitacoraLogeo;
	}

	public void setIdBitacoraLogeo(Long idBitacoraLogeo) {
		this.idBitacoraLogeo = idBitacoraLogeo;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public Long getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(Long idUsuario) {
		this.idUsuario = idUsuario;
	}

	public List<ControlDesbloqueoUsuariosBean> getUsuariosBloqueadosList() {
		if(usuariosBloqueadosList==null){
			usuariosBloqueadosList = new ArrayList<ControlDesbloqueoUsuariosBean>();
		}
		return usuariosBloqueadosList;
	}

	public void setUsuariosBloqueadosList(
			List<ControlDesbloqueoUsuariosBean> usuariosBloqueadosList) {
		this.usuariosBloqueadosList = usuariosBloqueadosList;
	}

	public Long getMaxDiasCambioPass() {
		return maxDiasCambioPass;
	}

	public void setMaxDiasCambioPass(Long maxDiasCambioPass) {
		this.maxDiasCambioPass = maxDiasCambioPass;
	}

	public List<ControlDesbloqueoSesionesBean> getSesionOcupadaList() {
		if(sesionOcupadaList==null){
			sesionOcupadaList = new ArrayList<ControlDesbloqueoSesionesBean>();
		}
		return sesionOcupadaList;
	}

	public void setSesionOcupadaList(
			List<ControlDesbloqueoSesionesBean> sesionOcupadaList) {
		this.sesionOcupadaList = sesionOcupadaList;
	}


	
}
