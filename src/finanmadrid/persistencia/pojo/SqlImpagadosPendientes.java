package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlImpagadosPendientes implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
	private Long idOper;
	private Double impagadoAmortiza;
	private Double impagadoInteres;
	private Double impagadoIva;
	private Double pendienteAmortiza;
	private Double pendienteInteres;
	private Double pendienteIva;
	
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public Double getImpagadoAmortiza() {
		return impagadoAmortiza;
	}
	public void setImpagadoAmortiza(Double impagadoAmortiza) {
		this.impagadoAmortiza = impagadoAmortiza;
	}
	public Double getImpagadoInteres() {
		return impagadoInteres;
	}
	public void setImpagadoInteres(Double impagadoInteres) {
		this.impagadoInteres = impagadoInteres;
	}
	public Double getImpagadoIva() {
		return impagadoIva;
	}
	public void setImpagadoIva(Double impagadoIva) {
		this.impagadoIva = impagadoIva;
	}
	public Double getPendienteAmortiza() {
		return pendienteAmortiza;
	}
	public void setPendienteAmortiza(Double pendienteAmortiza) {
		this.pendienteAmortiza = pendienteAmortiza;
	}
	public Double getPendienteInteres() {
		return pendienteInteres;
	}
	public void setPendienteInteres(Double pendienteInteres) {
		this.pendienteInteres = pendienteInteres;
	}
	public Double getPendienteIva() {
		return pendienteIva;
	}
	public void setPendienteIva(Double pendienteIva) {
		this.pendienteIva = pendienteIva;
	}
	

}
