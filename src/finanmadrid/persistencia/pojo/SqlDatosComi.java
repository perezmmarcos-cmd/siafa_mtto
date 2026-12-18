package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlDatosComi implements Serializable {
	private static final long serialVersionUID = 1L;
	private Long idOper;
	private Long idProsOper;
	private Double comision;
	private Double iva;
	private Long recibo;
	
	public Long getRecibo() {
		return recibo;
	}
	public void setRecibo(Long recibo) {
		this.recibo = recibo;
	}
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public Double getComision() {
		return comision;
	}
	public void setComision(Double comision) {
		this.comision = comision;
	}
	public Double getIva() {
		return iva;
	}
	public void setIva(Double iva) {
		this.iva = iva;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
}
