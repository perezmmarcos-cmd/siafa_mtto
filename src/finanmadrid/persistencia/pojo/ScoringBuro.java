package finanmadrid.persistencia.pojo;

/**
 * ScoringBuro entity. @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class ScoringBuro implements java.io.Serializable {

	// Fields

	private ScoringBuroId id;
	private ProspectoOperaciones prospectoOperaciones;
	private String rfc;
	private String pesoDictamen;
	private String dictamenBuro;

	// Constructors

	/** default constructor */
	public ScoringBuro() {
	}

	/** minimal constructor */
	public ScoringBuro(ScoringBuroId id, ProspectoOperaciones prospectoOperaciones) {
		this.id = id;
		this.prospectoOperaciones = prospectoOperaciones;
	}

	/** full constructor */
	public ScoringBuro(ScoringBuroId id, ProspectoOperaciones prospectoOperaciones, String rfc, String pesoDictamen, String dictamenBuro) {
		this.id = id;
		this.prospectoOperaciones = prospectoOperaciones;
		this.rfc = rfc;
		this.pesoDictamen = pesoDictamen;
		this.dictamenBuro = dictamenBuro;
	}

	// Property accessors

	public ScoringBuroId getId() {
		return this.id;
	}

	public void setId(ScoringBuroId id) {
		this.id = id;
	}

	public ProspectoOperaciones getProspectoOperaciones() {
		return this.prospectoOperaciones;
	}

	public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
	}

	public String getRfc() {
		return this.rfc;
	}

	public void setRfc(String rfc) {
		this.rfc = rfc;
	}

	public String getPesoDictamen() {
		return this.pesoDictamen;
	}

	public void setPesoDictamen(String pesoDictamen) {
		this.pesoDictamen = pesoDictamen;
	}

	public String getDictamenBuro() {
		return this.dictamenBuro;
	}

	public void setDictamenBuro(String dictamenBuro) {
		this.dictamenBuro = dictamenBuro;
	}

}