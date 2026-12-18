package finanmadrid.beans.amortizador;

import java.math.BigDecimal;

import org.apache.struts.validator.ValidatorForm;

public class DiferimientoBean extends ValidatorForm{
	private static final long serialVersionUID = 1L;

	private BigDecimal importe; 	
	private Double comisionInteres;
	private Double comisionIva;
	
	public DiferimientoBean() {

	}
	public BigDecimal getImporte() {
		return importe;
	}
	public void setImporte(BigDecimal importe) {
		this.importe = importe;
	}
	public Double getComisionInteres() {
		return comisionInteres;
	}
	public void setComisionInteres(Double comisionInteres) {
		this.comisionInteres = comisionInteres;
	}
	public Double getComisionIva() {
		return comisionIva;
	}
	public void setComisionIva(Double comisionIva) {
		this.comisionIva = comisionIva;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	
	
	
}
