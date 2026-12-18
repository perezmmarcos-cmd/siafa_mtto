package finanmadrid.beans.comision;

import finanmadrid.bo.VO.ValueObject;

public class ConsultaComisionistasBean implements ValueObject {
	private static final long serialVersionUID = 1L;
	private String contrato;
	private String fechaI;
	private String fechaF;
	private String nombreComi;
	private String paternoComi;
	private String maternoComi;
	private String nombrePres;
	private String paternoPres;
	private String maternoPres;
	
	public String getContrato() {
		return contrato;
	}
	public void setContrato(String contrato) {
		this.contrato = contrato;
	}
	public String getFechaI() {
		return fechaI;
	}
	public void setFechaI(String fechaI) {
		this.fechaI = fechaI;
	}
	public String getFechaF() {
		return fechaF;
	}
	public void setFechaF(String fechaF) {
		this.fechaF = fechaF;
	}
	public String getNombreComi() {
		return nombreComi;
	}
	public void setNombreComi(String nombreComi) {
		this.nombreComi = nombreComi;
	}
	public String getPaternoComi() {
		return paternoComi;
	}
	public void setPaternoComi(String paternoComi) {
		this.paternoComi = paternoComi;
	}
	public String getMaternoComi() {
		return maternoComi;
	}
	public void setMaternoComi(String maternoComi) {
		this.maternoComi = maternoComi;
	}
	public String getNombrePres() {
		return nombrePres;
	}
	public void setNombrePres(String nombrePres) {
		this.nombrePres = nombrePres;
	}
	public String getPaternoPres() {
		return paternoPres;
	}
	public void setPaternoPres(String paternoPres) {
		this.paternoPres = paternoPres;
	}
	public String getMaternoPres() {
		return maternoPres;
	}
	public void setMaternoPres(String maternoPres) {
		this.maternoPres = maternoPres;
	}
	
}
