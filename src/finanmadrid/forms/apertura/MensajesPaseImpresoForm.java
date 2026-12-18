package finanmadrid.forms.apertura;

import finanmadrid.forms.BaseForm;

public class MensajesPaseImpresoForm extends BaseForm {
	private static final long serialVersionUID = -1906748339153835616L;
	
	private String tipoComprobanteDomicilio;
	private String tipoIdentificacion;
	private String beneficiarioVida;
	private String aseguradora;
	private String pldApertura;
	private String formulariosAccionistas;
	private String propietarioReal;
	private Long idProsOper;
	private String faltantesSubprime;
	private Boolean activarMensajeSubprime;
	private String condicionesTraspaso;
	private String datosVehiculoTraspaso;
	
	public String getDatosVehiculoTraspaso() {
		return datosVehiculoTraspaso;
	}
	public void setDatosVehiculoTraspaso(String datosVehiculoTraspaso) {
		this.datosVehiculoTraspaso = datosVehiculoTraspaso;
	}
	public String getTipoComprobanteDomicilio() {
		return tipoComprobanteDomicilio;
	}
	public void setTipoComprobanteDomicilio(String tipoComprobanteDomicilio) {
		this.tipoComprobanteDomicilio = tipoComprobanteDomicilio;
	}
	public String getTipoIdentificacion() {
		return tipoIdentificacion;
	}
	public void setTipoIdentificacion(String tipoIdentificacion) {
		this.tipoIdentificacion = tipoIdentificacion;
	}
	public String getBeneficiarioVida() {
		return beneficiarioVida;
	}
	public void setBeneficiarioVida(String beneficiarioVida) {
		this.beneficiarioVida = beneficiarioVida;
	}
	public String getAseguradora() {
		return aseguradora;
	}
	public void setAseguradora(String aseguradora) {
		this.aseguradora = aseguradora;
	}
	public String getPldApertura() {
		return pldApertura;
	}
	public void setPldApertura(String pldApertura) {
		this.pldApertura = pldApertura;
	}
	public String getFormulariosAccionistas() {
		return formulariosAccionistas;
	}
	public void setFormulariosAccionistas(String formulariosAccionistas) {
		this.formulariosAccionistas = formulariosAccionistas;
	}
	public String getPropietarioReal() {
		return propietarioReal;
	}
	public void setPropietarioReal(String propietarioReal) {
		this.propietarioReal = propietarioReal;
	}
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public String getFaltantesSubprime() {
		return faltantesSubprime;
	}
	public void setFaltantesSubprime(String faltantesSubprime) {
		this.faltantesSubprime = faltantesSubprime;
	}
	public Boolean getActivarMensajeSubprime() {
		return activarMensajeSubprime;
	}
	public void setActivarMensajeSubprime(Boolean activarMensajeSubprime) {
		this.activarMensajeSubprime = activarMensajeSubprime;
	}
	public String getCondicionesTraspaso() {
		return condicionesTraspaso;
	}
	public void setCondicionesTraspaso(String condicionesTraspaso) {
		this.condicionesTraspaso = condicionesTraspaso;
	}
		
}
