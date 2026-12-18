package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class SqlRptJato implements Serializable{
	private String marca = null;
	private Long   cantidad = null;

	public SqlRptJato(String marca, Long cantidad) {
		super();
		this.marca = marca;
		this.cantidad = cantidad;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public Long getCantidad() {
		return cantidad;
	}

	public void setCantidad(Long cantidad) {
		this.cantidad = cantidad;
	}

	public SqlRptJato() {
		super();
	}
	
	
}

