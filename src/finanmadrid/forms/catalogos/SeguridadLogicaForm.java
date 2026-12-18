package finanmadrid.forms.catalogos;

import finanmadrid.forms.BaseForm;

@SuppressWarnings("serial")
public class SeguridadLogicaForm extends BaseForm {
	private Long    idBitacoraLogeo;
	private String  usuario;
	private Long    idUsuario;
	private Long 	maxDiasInactividad;
	private String  mensajePersonalizado ="";
	private Long    maxDiasCambioPass;
	private Long 	maxPasswordsAValidar;
	private Long    minutosSesion;
	private Long    intentosBloqueo;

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

	public Long getMaxDiasCambioPass() {
		return maxDiasCambioPass;
	}

	public void setMaxDiasCambioPass(Long maxDiasCambioPass) {
		this.maxDiasCambioPass = maxDiasCambioPass;
	}

	public Long getIntentosBloqueo() {
		return intentosBloqueo;
	}

	public void setIntentosBloqueo(Long intentosBloqueo) {
		this.intentosBloqueo = intentosBloqueo;
	}
	
	
	
}
