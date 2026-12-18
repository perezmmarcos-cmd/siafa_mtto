package finanmadrid.persistencia.pojo.wfSeguimiento;

/**
 * FmatfTCatObs entity. @author MyEclipse Persistence Tools
 */

public class FmatfTCatObs implements java.io.Serializable {

	// Fields

	/**
	 * 
	 */
	private static final long serialVersionUID = -7527616931374769868L;
	private Short idCategoriaObs;
	private String descripcion;
//	private Set fmatfTBitacoraSeguimOpers = new HashSet(0);

	// Constructors

	/** default constructor */
	public FmatfTCatObs() {
	}

	/** minimal constructor */
	public FmatfTCatObs(Short idCategoriaObs) {
		this.idCategoriaObs = idCategoriaObs;
	}

	/** full constructor */
	public FmatfTCatObs(Short idCategoriaObs, String descripcion) {
		this.idCategoriaObs = idCategoriaObs;
		this.descripcion = descripcion;
//		this.fmatfTBitacoraSeguimOpers = fmatfTBitacoraSeguimOpers;
	}

	// Property accessors

	public Short getIdCategoriaObs() {
		return this.idCategoriaObs;
	}

	public void setIdCategoriaObs(Short idCategoriaObs) {
		this.idCategoriaObs = idCategoriaObs;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
//
//	public Set getFmatfTBitacoraSeguimOpers() {
//		return this.fmatfTBitacoraSeguimOpers;
//	}
//
//	public void setFmatfTBitacoraSeguimOpers(Set fmatfTBitacoraSeguimOpers) {
//		this.fmatfTBitacoraSeguimOpers = fmatfTBitacoraSeguimOpers;
//	}

}