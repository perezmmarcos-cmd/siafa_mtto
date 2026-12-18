package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlConteoFacturas implements Serializable {

	private static final long serialVersionUID = 3337262436930964164L;
	
	// Campos
	private Long	facturas;
	private Long 	idPropietario;
	private Long 	idPeriodo;
	
	public Long getFacturas() {
		return facturas;
	}
	public void setFacturas(Long facturas) {
		this.facturas = facturas;
	}
	public Long getIdPropietario() {
		return idPropietario;
	}
	public void setIdPropietario(Long idPropietario) {
		this.idPropietario = idPropietario;
	}
	public Long getIdPeriodo() {
		return idPeriodo;
	}
	public void setIdPeriodo(Long idPeriodo) {
		this.idPeriodo = idPeriodo;
	}
	
}
