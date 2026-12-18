package finanmadrid.persistencia.pojo;


/**
 * FmatfTCalculoCatDetalle entity. @author MyEclipse Persistence Tools
 */

public class FmatfTCalculoCatDetalle implements java.io.Serializable {

	private static final long serialVersionUID = 7219214894665156707L;

	// Fields
	
	private Long idCatDet;
	private FmatfTCalculoCat fmatfTCalculoCat;
	private Operaciones operaciones;
	private Double cat;

	// Constructors

	/** default constructor */
	public FmatfTCalculoCatDetalle() {
	}

	/** full constructor */
	public FmatfTCalculoCatDetalle(FmatfTCalculoCat fmatfTCalculoCat, Operaciones operaciones, Double cat) {
		this.fmatfTCalculoCat = fmatfTCalculoCat;
		this.operaciones = operaciones;
		this.cat = cat;
	}

	// Property accessors

	public Long getIdCatDet() {
		return this.idCatDet;
	}

	public void setIdCatDet(Long idCatDet) {
		this.idCatDet = idCatDet;
	}

	public FmatfTCalculoCat getFmatfTCalculoCat() {
		return this.fmatfTCalculoCat;
	}

	public void setFmatfTCalculoCat(FmatfTCalculoCat fmatfTCalculoCat) {
		this.fmatfTCalculoCat = fmatfTCalculoCat;
	}

	public Operaciones getOperaciones() {
		return operaciones;
	}

	public void setOperaciones(Operaciones operaciones) {
		this.operaciones = operaciones;
	}

	public Double getCat() {
		return this.cat;
	}

	public void setCat(Double cat) {
		this.cat = cat;
	}

}