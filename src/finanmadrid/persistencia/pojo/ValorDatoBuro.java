package finanmadrid.persistencia.pojo;

/**
 * ValorDatoBuro entity. @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class ValorDatoBuro implements java.io.Serializable {

	// Fields

	private Integer idDatoBuro;
	private CatRoles catRoles;
	private ProspectoOperaciones prospectoOperaciones;
	private Fisicas fisicas;
	private Integer cveProducto;
	private Short idCredito;
	private String cveDatoBuro;
	private String valor;

	// Constructors

	/** default constructor */
	public ValorDatoBuro() {
	}

	/** minimal constructor */
	public ValorDatoBuro(Integer idDatoBuro, CatRoles catRoles, ProspectoOperaciones prospectoOperaciones, Fisicas fisicas, Integer cveProducto, Short idCredito, String cveDatoBuro) {
		this.idDatoBuro = idDatoBuro;
		this.catRoles = catRoles;
		this.prospectoOperaciones = prospectoOperaciones;
		this.fisicas = fisicas;
		this.cveProducto = cveProducto;
		this.idCredito = idCredito;
		this.cveDatoBuro = cveDatoBuro;
	}

	/** full constructor */
	public ValorDatoBuro(Integer idDatoBuro, CatRoles catRoles, ProspectoOperaciones prospectoOperaciones, Fisicas fisicas, Integer cveProducto, Short idCredito, String cveDatoBuro, String valor) {
		this.idDatoBuro = idDatoBuro;
		this.catRoles = catRoles;
		this.prospectoOperaciones = prospectoOperaciones;
		this.fisicas = fisicas;
		this.cveProducto = cveProducto;
		this.idCredito = idCredito;
		this.cveDatoBuro = cveDatoBuro;
		this.valor = valor;
	}

	// Property accessors

	public Integer getIdDatoBuro() {
		return this.idDatoBuro;
	}

	public void setIdDatoBuro(Integer idDatoBuro) {
		this.idDatoBuro = idDatoBuro;
	}

	public CatRoles getCatRoles() {
		return this.catRoles;
	}

	public void setCatRoles(CatRoles catRoles) {
		this.catRoles = catRoles;
	}

	public ProspectoOperaciones getProspectoOperaciones() {
		return this.prospectoOperaciones;
	}

	public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
	}

	public Fisicas getFisicas() {
		return this.fisicas;
	}

	public void setFisicas(Fisicas fisicas) {
		this.fisicas = fisicas;
	}

	public Integer getCveProducto() {
		return this.cveProducto;
	}

	public void setCveProducto(Integer cveProducto) {
		this.cveProducto = cveProducto;
	}

	public Short getIdCredito() {
		return this.idCredito;
	}

	public void setIdCredito(Short idCredito) {
		this.idCredito = idCredito;
	}

	public String getCveDatoBuro() {
		return this.cveDatoBuro;
	}

	public void setCveDatoBuro(String cveDatoBuro) {
		this.cveDatoBuro = cveDatoBuro;
	}

	public String getValor() {
		return this.valor;
	}

	public void setValor(String valor) {
		this.valor = valor;
	}

}