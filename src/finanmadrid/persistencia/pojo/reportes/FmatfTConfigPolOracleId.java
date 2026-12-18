package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

public class FmatfTConfigPolOracleId implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 6601030310522651118L;
	private String 	cartera;
	private Long 	IdColumna;
	private String 	cuenta;
	private String 	etapa;
	public String getCartera() {
		return cartera;
	}
	public void setCartera(String cartera) {
		this.cartera = cartera;
	}
	public Long getIdColumna() {
		return IdColumna;
	}
	public void setIdColumna(Long idColumna) {
		IdColumna = idColumna;
	}
	public String getCuenta() {
		return cuenta;
	}
	public void setCuenta(String cuenta) {
		this.cuenta = cuenta;
	}
	public String getEtapa() {
		return etapa;
	}
	public void setEtapa(String etapa) {
		this.etapa = etapa;
	}
	
	
	
	
	
}
