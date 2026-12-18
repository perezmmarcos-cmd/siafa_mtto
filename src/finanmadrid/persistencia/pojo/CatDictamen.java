package finanmadrid.persistencia.pojo;


/**
 * CatDictamen entity. 
 * 
 * @author MyEclipse Persistence Tools
 * @author amarroqu
 */
public class CatDictamen  implements java.io.Serializable {
	private static final long serialVersionUID = 1L;
	
	// Fields
	private Long idDictamen;
	private String descripcion;

	// Constructors
	/** default constructor */
	public CatDictamen() {
	}

	/** minimal constructor */
	public CatDictamen(Long idDictamen) {
		this.idDictamen = idDictamen;
	}

	/** full constructor */
	public CatDictamen(Long idDictamen, String descripcion) {
		super();
		this.idDictamen = idDictamen;
		this.descripcion = descripcion;
	}

	// Property accessors
	public String getDescripcion() {
		return this.descripcion;
	}

	public Long getIdDictamen() {
		return idDictamen;
	}

	public void setIdDictamen(Long idDictamen) {
		this.idDictamen = idDictamen;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

}
