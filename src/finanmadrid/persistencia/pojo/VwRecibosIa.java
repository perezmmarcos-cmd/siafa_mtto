package finanmadrid.persistencia.pojo;

/**
 * VwRecibosIa entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class VwRecibosIa implements java.io.Serializable {

	private static final long serialVersionUID = 1L;

	// Constantes
	public static final String INSOLUTO_NETO_ATRIBUTO = "insolutoNeto";
	public static final String INSOLUTO_NETO_CAMPO = "insoluto_neto";
	
	// Fields

	private VwRecibosIaId id;
	//private ProspectoOperaciones prospectoOperaciones;
	private Double insolutoNeto;

	// Constructors

	/** default constructor */
	public VwRecibosIa() {
	}

	/** full constructor */
	public VwRecibosIa(VwRecibosIaId id) {
		this.id = id;
	}
	
	public VwRecibosIa(VwRecibosIaId id, Double insolutoNeto) {
		this.id = id;
		this.insolutoNeto = insolutoNeto;
	}

	// Property accessors

	public VwRecibosIaId getId() {
		return this.id;
	}

	public void setId(VwRecibosIaId id) {
		this.id = id;
	}

	public Double getInsolutoNeto() {
		return insolutoNeto;
	}

	public void setInsolutoNeto(Double insolutoNeto) {
		this.insolutoNeto = insolutoNeto;
	}
}