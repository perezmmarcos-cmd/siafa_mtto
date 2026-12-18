package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlMoratorioCuentasOrden implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = -547654139701218776L;


	SqlMoratorioCuentasOrdenId id;
	
	
	Double interes;
	Double iva;
	Long idTipoCartera;
	Long idEstusCartera;
	
	
	public Double getInteres() {
		return interes;
	}
	public void setInteres(Double interes) {
		this.interes = interes;
	}
	public Double getIva() {
		return iva;
	}
	public void setIva(Double iva) {
		this.iva = iva;
	}
	public Long getIdTipoCartera() {
		return idTipoCartera;
	}
	public void setIdTipoCartera(Long idTipoCartera) {
		this.idTipoCartera = idTipoCartera;
	}
	public SqlMoratorioCuentasOrdenId getId() {
		return id;
	}
	public void setId(SqlMoratorioCuentasOrdenId id) {
		this.id = id;
	}
	public Long getIdEstusCartera() {
		return idEstusCartera;
	}
	public void setIdEstusCartera(Long idEstusCartera) {
		this.idEstusCartera = idEstusCartera;
	}
	
}
