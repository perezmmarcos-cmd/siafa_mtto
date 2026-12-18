package finanmadrid.persistencia.pojo;


/**
 * VwConsultaComisiones entity.
 * 
 * @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class VwComisionCedidaInicial implements java.io.Serializable {

	// Fields

	private Long idOper;
	private Long idProsOper;
	
	private Double monto;

	// Constructors

	/** default constructor */
	public VwComisionCedidaInicial() {
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public Double getMonto() {
		return monto;
	}

	public void setMonto(Double monto) {
		this.monto = monto;
	}	

}