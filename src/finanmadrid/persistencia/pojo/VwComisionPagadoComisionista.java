package finanmadrid.persistencia.pojo;


/**
 * VwConsultaComisiones entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class VwComisionPagadoComisionista implements java.io.Serializable {

	// Fields

	private Long idOper;
	private Operaciones operaciones;
	private Double importePagado;

	// Constructors

	/** default constructor */
	public VwComisionPagadoComisionista() {
	}	

	public VwComisionPagadoComisionista(Long idOper, Operaciones operaciones,
			Double importePagado) {
		super();
		this.idOper = idOper;
		this.operaciones = operaciones;
		this.importePagado = importePagado;
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Operaciones getOperaciones() {
		return operaciones;
	}

	public void setOperaciones(Operaciones operaciones) {
		this.operaciones = operaciones;
	}


	public Double getImportePagado() {
		return importePagado;
	}

	public void setImportePagado(Double importePagado) {
		this.importePagado = importePagado;
	}	
}