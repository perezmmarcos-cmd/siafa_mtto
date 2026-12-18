package finanmadrid.persistencia.pojo;


/**
 * CatDictamen entity. 
 * 
 * @author MyEclipse Persistence Tools
 */
public class FmatfTCatNvoDictamen  implements java.io.Serializable {
	private static final long serialVersionUID = 1L;
	
	// Fields
	private Long idDictamen;
	private String descripcion;
	private String attrColor;

	// Constructors
	/** default constructor */
	public FmatfTCatNvoDictamen() {
	}

	/** minimal constructor */
	public FmatfTCatNvoDictamen(Long idDictamen) {
		this.idDictamen = idDictamen;
	}

	/** full constructor */
	public FmatfTCatNvoDictamen(Long idDictamen, String descripcion) {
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

	public String getAttrColor() {
		return attrColor;
	}

	public void setAttrColor(String attrColor) {
		this.attrColor = attrColor;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((attrColor == null) ? 0 : attrColor.hashCode());
		result = prime * result
				+ ((descripcion == null) ? 0 : descripcion.hashCode());
		result = prime * result
				+ ((idDictamen == null) ? 0 : idDictamen.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		FmatfTCatNvoDictamen other = (FmatfTCatNvoDictamen) obj;
		if (attrColor == null) {
			if (other.attrColor != null)
				return false;
		} else if (!attrColor.equals(other.attrColor))
			return false;
		if (descripcion == null) {
			if (other.descripcion != null)
				return false;
		} else if (!descripcion.equals(other.descripcion))
			return false;
		if (idDictamen == null) {
			if (other.idDictamen != null)
				return false;
		} else if (!idDictamen.equals(other.idDictamen))
			return false;
		return true;
	}

	

}
