package finanmadrid.beans.apertura.panelSolar;

import java.util.Date;

public class DatosAccionistasMoralesPanelBean implements java.io.Serializable{
	private static final long serialVersionUID = 8179315753459718669L;
	
//	private Long   cveRelacionComercial;
//	private String razonSocialRefComercial;
	
	private String paternoAccionista;
	private String maternoAccionista;
	private Date   fechaNacimientoAccionista;
	private String rfcAccionista;
	private String nombreAccionista;
	
	private String cargoPublico;
	private Long   participacionPorcentaje;
	private Double participacionMonto;
	
//	public Long getCveRelacionComercial() {
//		return cveRelacionComercial;
//	}
//	public void setCveRelacionComercial(Long cveRelacionComercial) {
//		this.cveRelacionComercial = cveRelacionComercial;
//	}
//	public String getRazonSocialRefComercial() {
//		return razonSocialRefComercial;
//	}
//	public void setRazonSocialRefComercial(String razonSocialRefComercial) {
//		this.razonSocialRefComercial = razonSocialRefComercial;
//	}
	public String getPaternoAccionista() {
		return paternoAccionista;
	}
	public void setPaternoAccionista(String paternoAccionista) {
		this.paternoAccionista = paternoAccionista;
	}
	public String getMaternoAccionista() {
		return maternoAccionista;
	}
	public void setMaternoAccionista(String maternoAccionista) {
		this.maternoAccionista = maternoAccionista;
	}
	public Date getFechaNacimientoAccionista() {
		return fechaNacimientoAccionista;
	}
	public void setFechaNacimientoAccionista(Date fechaNacimientoAccionista) {
		this.fechaNacimientoAccionista = fechaNacimientoAccionista;
	}
	public String getRfcAccionista() {
		return rfcAccionista;
	}
	public void setRfcAccionista(String rfcAccionista) {
		this.rfcAccionista = rfcAccionista;
	}
	public String getNombreAccionista() {
		return nombreAccionista;
	}
	public void setNombreAccionista(String nombreAccionista) {
		this.nombreAccionista = nombreAccionista;
	}
	public String getCargoPublico() {
		return cargoPublico;
	}
	public void setCargoPublico(String cargoPublico) {
		this.cargoPublico = cargoPublico;
	}
	public Long getParticipacionPorcentaje() {
		return participacionPorcentaje;
	}
	public void setParticipacionPorcentaje(Long participacionPorcentaje) {
		this.participacionPorcentaje = participacionPorcentaje;
	}
	public Double getParticipacionMonto() {
		return participacionMonto;
	}
	public void setParticipacionMonto(Double participacionMonto) {
		this.participacionMonto = participacionMonto;
	}
	
	
}
