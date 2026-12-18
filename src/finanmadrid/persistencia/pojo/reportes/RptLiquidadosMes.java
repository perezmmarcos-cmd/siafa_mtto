package finanmadrid.persistencia.pojo.reportes;

import java.util.Date;

import finanmadrid.persistencia.pojo.VwClientesProspecto;

public class RptLiquidadosMes {
	private Long idOper;
	private String numeroContrato;
	
	private String descripcion;
	private Double saldoAmortizacion;
	private Date  fechaAplicacion;
	private Date  fechaLiquidacion;
	private VwClientesProspecto  vwClientesProspecto;

	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	
	public VwClientesProspecto getVwClientesProspecto() {
		return vwClientesProspecto;
	}
	public void setVwClientesProspecto(VwClientesProspecto vwClientesProspecto) {
		this.vwClientesProspecto = vwClientesProspecto;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public Double getSaldoAmortizacion() {
		return saldoAmortizacion;
	}
	public void setSaldoAmortizacion(Double saldoAmortizacion) {
		this.saldoAmortizacion = saldoAmortizacion;
	}
	public Date getFechaAplicacion() {
		return fechaAplicacion;
	}
	public void setFechaAplicacion(Date fechaAplicacion) {
		this.fechaAplicacion = fechaAplicacion;
	}
	public Date getFechaLiquidacion() {
		return fechaLiquidacion;
	}
	public void setFechaLiquidacion(Date fechaLiquidacion) {
		this.fechaLiquidacion = fechaLiquidacion;
	}
	public String getNumeroContrato() {
		return numeroContrato;
	}
	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}

}
