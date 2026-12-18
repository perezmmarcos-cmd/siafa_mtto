package finanmadrid.persistencia.pojo;

@SuppressWarnings("serial")
public class FmatFtValorDatoBuroFormaliza implements java.io.Serializable {

	private Integer idDatoBuroFormaliza;
	private CatRoles catRoles;
	private ProspectoOperaciones prospectoOperaciones;
	private Fisicas fisicas;
	private Integer cveProducto;
	private Short idCredito;
	private String cveDatoBuro;
	private String valor;
	
	public FmatFtValorDatoBuroFormaliza() {
		super();
	}

	public FmatFtValorDatoBuroFormaliza(Integer idDatoBuroFormaliza, CatRoles catRoles,
			ProspectoOperaciones prospectoOperaciones, Fisicas fisicas, Integer cveProducto, Short idCredito,
			String cveDatoBuro, String valor) {
		super();
		this.idDatoBuroFormaliza = idDatoBuroFormaliza;
		this.catRoles = catRoles;
		this.prospectoOperaciones = prospectoOperaciones;
		this.fisicas = fisicas;
		this.cveProducto = cveProducto;
		this.idCredito = idCredito;
		this.cveDatoBuro = cveDatoBuro;
		this.valor = valor;
	}

	public Integer getIdDatoBuroFormaliza() {
		return idDatoBuroFormaliza;
	}

	public void setIdDatoBuroFormaliza(Integer idDatoBuroFormaliza) {
		this.idDatoBuroFormaliza = idDatoBuroFormaliza;
	}

	public CatRoles getCatRoles() {
		return catRoles;
	}

	public void setCatRoles(CatRoles catRoles) {
		this.catRoles = catRoles;
	}

	public ProspectoOperaciones getProspectoOperaciones() {
		return prospectoOperaciones;
	}

	public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
	}

	public Fisicas getFisicas() {
		return fisicas;
	}

	public void setFisicas(Fisicas fisicas) {
		this.fisicas = fisicas;
	}

	public Integer getCveProducto() {
		return cveProducto;
	}

	public void setCveProducto(Integer cveProducto) {
		this.cveProducto = cveProducto;
	}

	public Short getIdCredito() {
		return idCredito;
	}

	public void setIdCredito(Short idCredito) {
		this.idCredito = idCredito;
	}

	public String getCveDatoBuro() {
		return cveDatoBuro;
	}

	public void setCveDatoBuro(String cveDatoBuro) {
		this.cveDatoBuro = cveDatoBuro;
	}

	public String getValor() {
		return valor;
	}

	public void setValor(String valor) {
		this.valor = valor;
	}
	
}