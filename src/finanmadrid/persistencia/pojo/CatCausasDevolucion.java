package finanmadrid.persistencia.pojo;

/**
 * CatCausasDevolucion entity. @author MyEclipse Persistence Tools
 */

public class CatCausasDevolucion implements java.io.Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -8799702533725737764L;
	// Fields

	private Short idCausaDev;
	private String descripcion;
	private String cveCausaDev;

	// Constructors

	/** default constructor */
	public CatCausasDevolucion() {
	}

	/** full constructor */
	public CatCausasDevolucion(Short idCausaDev, String descripcion,
			String cveCausaDev) {
		this.idCausaDev = idCausaDev;
		this.descripcion = descripcion;
		this.cveCausaDev = cveCausaDev;
	}

	// Property accessors

	public Short getIdCausaDev() {
		return this.idCausaDev;
	}

	public void setIdCausaDev(Short idCausaDev) {
		this.idCausaDev = idCausaDev;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getCveCausaDev() {
		return this.cveCausaDev;
	}

	public void setCveCausaDev(String cveCausaDev) {
		this.cveCausaDev = cveCausaDev;
	}

}