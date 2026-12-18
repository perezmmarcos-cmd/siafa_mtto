package finanmadrid.persistencia.pojo;


/**
 * CDictamenburo entity. @author MyEclipse Persistence Tools
 */

public class CDictamenburo implements java.io.Serializable {
	private static final long serialVersionUID = 1L;

	// Fields
	private Long dictabla07;
	private Double dictameninfer;
	private Double dictamenmaximo;
	private String calificacion;
	private String descripcion;
	private CatDictamen catDictamen;

	// Constructors

	/** default constructor */
	public CDictamenburo() {
	}

	/** minimal constructor */
	public CDictamenburo(Long dictabla07) {
		this.dictabla07 = dictabla07;
	}

	/** full constructor */
	public CDictamenburo(Long dictabla07, Double dictameninfer, Double dictamenmaximo, String calificacion, String descripcion) {
		this.dictabla07 = dictabla07;
		this.dictameninfer = dictameninfer;
		this.dictamenmaximo = dictamenmaximo;
		this.calificacion = calificacion;
		this.descripcion = descripcion;
	}

	public CDictamenburo(Long dictabla07, Double dictameninfer, Double dictamenmaximo, String calificacion, String descripcion, CatDictamen catDictamen) {
		super();
		this.dictabla07 = dictabla07;
		this.dictameninfer = dictameninfer;
		this.dictamenmaximo = dictamenmaximo;
		this.calificacion = calificacion;
		this.descripcion = descripcion;
		this.catDictamen = catDictamen;
	}

	// Property accessors

	public Long getDictabla07() {
		return this.dictabla07;
	}

	public void setDictabla07(Long dictabla07) {
		this.dictabla07 = dictabla07;
	}

	public Double getDictameninfer() {
		return this.dictameninfer;
	}

	public void setDictameninfer(Double dictameninfer) {
		this.dictameninfer = dictameninfer;
	}

	public Double getDictamenmaximo() {
		return this.dictamenmaximo;
	}

	public void setDictamenmaximo(Double dictamenmaximo) {
		this.dictamenmaximo = dictamenmaximo;
	}

	public String getCalificacion() {
		return this.calificacion;
	}

	public void setCalificacion(String calificacion) {
		this.calificacion = calificacion;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public CatDictamen getCatDictamen() {
		return catDictamen;
	}

	public void setCatDictamen(CatDictamen catDictamen) {
		this.catDictamen = catDictamen;
	}

	
}