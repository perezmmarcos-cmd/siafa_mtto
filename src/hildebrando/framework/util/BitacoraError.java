package hildebrando.framework.util;

public class BitacoraError {
	
	private String tipo;
	
	private String linea;
	
	private String descripcion;

	public BitacoraError(String linea, String tipo, String descripcion) {
		super();
		this.tipo = tipo;
		this.linea = linea;
		this.descripcion = descripcion;
	}
	
	public BitacoraError() {
		super();
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public String getLinea() {
		return linea;
	}

	public void setLinea(String linea) {
		this.linea = linea;
	}
	
	public void setAll(String linea, String tipo, String descripcion) {
		this.linea = linea;
		this.tipo = tipo;
		this.descripcion = descripcion;
	}
	

}
