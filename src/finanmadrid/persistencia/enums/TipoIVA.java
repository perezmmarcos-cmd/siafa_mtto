package finanmadrid.persistencia.enums;

/**
 * 
 * @author AMARROQUIN
 *
 */
public enum TipoIVA {

	GENERAL("IVA"), FRONTERA("IVA FRONTERA"), EXCENTO("IVA EXCENTO");
	
	private final String descripcion;

	private TipoIVA(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getDescripcion() {
		return descripcion;
	}
	
}
