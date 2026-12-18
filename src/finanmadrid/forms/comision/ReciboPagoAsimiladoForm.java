package finanmadrid.forms.comision;

import finanmadrid.forms.BaseForm;

@SuppressWarnings("serial")
public class ReciboPagoAsimiladoForm extends BaseForm {

	private Long idOper;
	private Long idComisionista;
	private Long idPagoComision;
	
	private String fechaInicio;
	private String fechaFin;
	private String cboHoraIni;
	private String cboMinIni;
	private String cboHoraFin;
	private String cboMinFin;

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
	public String getCboHoraIni() {
		return cboHoraIni;
	}
	public void setCboHoraIni(String cboHoraIni) {
		this.cboHoraIni = cboHoraIni;
	}
	public String getCboMinIni() {
		return cboMinIni;
	}
	public void setCboMinIni(String cboMinIni) {
		this.cboMinIni = cboMinIni;
	}
	public String getCboHoraFin() {
		return cboHoraFin;
	}
	public void setCboHoraFin(String cboHoraFin) {
		this.cboHoraFin = cboHoraFin;
	}
	public String getCboMinFin() {
		return cboMinFin;
	}
	public void setCboMinFin(String cboMinFin) {
		this.cboMinFin = cboMinFin;
	}
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public Long getIdComisionista() {
		return idComisionista;
	}
	public void setIdComisionista(Long idComisionista) {
		this.idComisionista = idComisionista;
	}
	public Long getIdPagoComision() {
		return idPagoComision;
	}
	public void setIdPagoComision(Long idPagoComision) {
		this.idPagoComision = idPagoComision;
	}
	
}
