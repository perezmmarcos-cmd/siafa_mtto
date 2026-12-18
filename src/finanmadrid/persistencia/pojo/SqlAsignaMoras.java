package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

public class SqlAsignaMoras implements Serializable{
	private static final long serialVersionUID = 1L;
	
	private SqlAsignaMorasId id;
	private Double pena;
	private Double penaIva;
	private Double cargoMora;
	private Double cargoMoraIva;
	private Date   fechaVigencia;
	
	public SqlAsignaMorasId getId() {
		return id;
	}
	public void setId(SqlAsignaMorasId id) {
		this.id = id;
	}
	public Double getPena() {
		return pena;
	}
	public void setPena(Double pena) {
		this.pena = pena;
	}
	public Double getPenaIva() {
		return penaIva;
	}
	public void setPenaIva(Double penaIva) {
		this.penaIva = penaIva;
	}
	public Double getCargoMora() {
		return cargoMora;
	}
	public void setCargoMora(Double cargoMora) {
		this.cargoMora = cargoMora;
	}
	public Double getCargoMoraIva() {
		return cargoMoraIva;
	}
	public void setCargoMoraIva(Double cargoMoraIva) {
		this.cargoMoraIva = cargoMoraIva;
	}
	public Date getFechaVigencia() {
		return fechaVigencia;
	}
	public void setFechaVigencia(Date fechaVigencia) {
		this.fechaVigencia = fechaVigencia;
	}
	
}
