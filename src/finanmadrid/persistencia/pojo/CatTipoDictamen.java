package finanmadrid.persistencia.pojo;


/**
 * CatTipoDictamen entity. 
 * 
 * @author amarroqu
 */
public class CatTipoDictamen  implements java.io.Serializable {
	
	private static final long serialVersionUID = 9195542038520002575L;
	
	// Fields
	private Long cveTipoDictamen;
	private String descripcion;

	// Constructors
	/** default constructor */
	public CatTipoDictamen() {
	}

	/** minimal constructor */
	public CatTipoDictamen(Long cveTipoDictamen) {
		this.cveTipoDictamen = cveTipoDictamen;
	}

	/** full constructor */
	public CatTipoDictamen(Long cveTipoDictamen, String descripcion) {
		super();
		this.cveTipoDictamen = cveTipoDictamen;
		this.descripcion = descripcion;
	}

	// Property accessors
	
	
	public String getDescripcion() {
		return this.descripcion;
	}

	public Long getCveTipoDictamen() {
		return cveTipoDictamen;
	}

	public void setCveTipoDictamen(Long cveTipoDictamen) {
		this.cveTipoDictamen = cveTipoDictamen;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

}
