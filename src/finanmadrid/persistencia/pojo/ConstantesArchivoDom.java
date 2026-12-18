package finanmadrid.persistencia.pojo;

/**
 * ConstantesArchivoDom entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class ConstantesArchivoDom implements java.io.Serializable {

	// Fields

	private Long idConstanteArchivoDom;
	private CatBancos catBancos;
	private String descripcion;
	private String abreviatura;
	private String constante;
	private Long longitud;

	// Constructors

	/** default constructor */
	public ConstantesArchivoDom() {
	}

	/** minimal constructor */
	public ConstantesArchivoDom(Long idConstanteArchivoDom) {
		this.idConstanteArchivoDom = idConstanteArchivoDom;
	}

	/** full constructor */
	public ConstantesArchivoDom(Long idConstanteArchivoDom,
			CatBancos catBancos, String descripcion, String abreviatura,
			String constante, Long longitud) {
		this.idConstanteArchivoDom = idConstanteArchivoDom;
		this.catBancos = catBancos;
		this.descripcion = descripcion;
		this.abreviatura = abreviatura;
		this.constante = constante;
		this.longitud = longitud;
	}

	// Property accessors

	public Long getIdConstanteArchivoDom() {
		return this.idConstanteArchivoDom;
	}

	public void setIdConstanteArchivoDom(Long idConstanteArchivoDom) {
		this.idConstanteArchivoDom = idConstanteArchivoDom;
	}

	public CatBancos getCatBancos() {
		return this.catBancos;
	}

	public void setCatBancos(CatBancos catBancos) {
		this.catBancos = catBancos;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getAbreviatura() {
		return this.abreviatura;
	}

	public void setAbreviatura(String abreviatura) {
		this.abreviatura = abreviatura;
	}

	public String getConstante() {
		return this.constante;
	}

	public void setConstante(String constante) {
		this.constante = constante;
	}

	public Long getLongitud() {
		return this.longitud;
	}

	public void setLongitud(Long longitud) {
		this.longitud = longitud;
	}

}