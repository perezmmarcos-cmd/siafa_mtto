package finanmadrid.forms.comision;

import finanmadrid.forms.BaseForm;

@SuppressWarnings("serial")
public class ConsultaComisionistaForm extends BaseForm{
	
	private String contrato;
	private String fechaInicio;
	private String fechaFin;
	private String horaInicio;
	private String horaFin;
	private String nombreComisionista;
	private String paternoComisionista;
	private String maternoComisionista;
	private String nombrePrescriptor;
	private String paternoPrescriptor;
	private String maternoPrescriptor;
	private String oficina;
	
	public String getContrato() {
		return contrato;
	}
	public void setContrato(String contrato) {
		this.contrato = contrato;
	}
	public String getFechaInicio() {
		return fechaInicio;
	}
	public void setFechaInicio(String fechaInicio) {
		this.fechaInicio = fechaInicio;
	}
	public String getFechaFin() {
		return fechaFin;
	}
	public void setFechaFin(String fechaFin) {
		this.fechaFin = fechaFin;
	}
	public String getHoraInicio() {
		return horaInicio;
	}
	public void setHoraInicio(String horaInicio) {
		this.horaInicio = horaInicio;
	}
	public String getHoraFin() {
		return horaFin;
	}
	public void setHoraFin(String horaFin) {
		this.horaFin = horaFin;
	}
	public String getNombreComisionista() {
		return nombreComisionista;
	}
	public void setNombreComisionista(String nombreComisionista) {
		this.nombreComisionista = nombreComisionista;
	}
	public String getPaternoComisionista() {
		return paternoComisionista;
	}
	public void setPaternoComisionista(String paternoComisionista) {
		this.paternoComisionista = paternoComisionista;
	}
	public String getMaternoComisionista() {
		return maternoComisionista;
	}
	public void setMaternoComisionista(String maternoComisionista) {
		this.maternoComisionista = maternoComisionista;
	}
	public String getNombrePrescriptor() {
		return nombrePrescriptor;
	}
	public void setNombrePrescriptor(String nombrePrescriptor) {
		this.nombrePrescriptor = nombrePrescriptor;
	}
	public String getPaternoPrescriptor() {
		return paternoPrescriptor;
	}
	public void setPaternoPrescriptor(String paternoPrescriptor) {
		this.paternoPrescriptor = paternoPrescriptor;
	}
	public String getMaternoPrescriptor() {
		return maternoPrescriptor;
	}
	public void setMaternoPrescriptor(String maternoPrescriptor) {
		this.maternoPrescriptor = maternoPrescriptor;
	}
	public String getOficina() {
		return oficina;
	}
	public void setOficina(String oficina) {
		this.oficina = oficina;
	}
	
}
