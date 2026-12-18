package finanmadrid.persistencia.pojo;

/**
 * VwRecibosPendientes entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class VwConsultaComisionCarencia implements java.io.Serializable {
	
	private VwConsultaComisionCarenciaId id;
	private Long idOper; 
	private Long cveTarifa;

	private Long idCotizacion;
	private Double comision;
	private Double ivaComision;
	private Short recibo;
	
	
	public VwConsultaComisionCarencia() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Long getCveTarifa() {
		return cveTarifa;
	}

	public void setCveTarifa(Long cveTarifa) {
		this.cveTarifa = cveTarifa;
	}

	public Long getIdCotizacion() {
		return idCotizacion;
	}

	public void setIdCotizacion(Long idCotizacion) {
		this.idCotizacion = idCotizacion;
	}

	public Double getComision() {
		return comision;
	}

	public void setComision(Double comision) {
		this.comision = comision;
	}

	public Double getIvaComision() {
		return ivaComision;
	}

	public void setIvaComision(Double ivaComision) {
		this.ivaComision = ivaComision;
	}

	public Short getRecibo() {
		return recibo;
	}

	public void setRecibo(Short recibo) {
		this.recibo = recibo;
	}

	public VwConsultaComisionCarenciaId getId() {
		return id;
	}

	public void setId(VwConsultaComisionCarenciaId id) {
		this.id = id;
	}
	
}