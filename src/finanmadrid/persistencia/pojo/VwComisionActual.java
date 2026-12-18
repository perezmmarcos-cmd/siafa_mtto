package finanmadrid.persistencia.pojo;


/**
 * VwConsultaComisiones entity.
 * 
 * @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class VwComisionActual implements java.io.Serializable {

	// Fields

	private Long idOper;
	private Operaciones operaciones;
	private Double comisionActual;

	// Constructors

	/** default constructor */
	public VwComisionActual() {
	}	

	public Double getComisionActual() {
		return comisionActual;
	}

	public void setComisionActual(Double comisionActual) {
		this.comisionActual = comisionActual;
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

	public VwComisionActual(Long idOper, Operaciones operaciones,
			Double comisionActual) {
		super();
		this.idOper = idOper;
		this.operaciones = operaciones;
		this.comisionActual = comisionActual;
	}
}