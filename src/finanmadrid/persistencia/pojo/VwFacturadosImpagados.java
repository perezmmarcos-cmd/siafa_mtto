package finanmadrid.persistencia.pojo;

import java.util.Date;

/**
 * VwFacturadosImpagados entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class VwFacturadosImpagados implements java.io.Serializable {

	// Fields
	
	private VwFacturadosImpagadosId id;
	private Date fechaVencimiento;
	private Double insoluto;
	private Long mensualidad;
	private String statusRecibo;
		
	public VwFacturadosImpagados(VwFacturadosImpagadosId id,
			Date fechaVencimiento, Double insoluto, Long mensualidad,
			String statusRecibo) {
		super();
		this.id = id;
		this.fechaVencimiento = fechaVencimiento;
		this.insoluto = insoluto;
		this.mensualidad = mensualidad;
		this.statusRecibo = statusRecibo;
	}

	public VwFacturadosImpagados() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Date getFechaVencimiento() {
		return fechaVencimiento;
	}
	
	public VwFacturadosImpagadosId getId() {
		return id;
	}

	public void setId(VwFacturadosImpagadosId id) {
		this.id = id;
	}

	public Double getInsoluto() {
		return insoluto;
	}

	public void setInsoluto(Double insoluto) {
		this.insoluto = insoluto;
	}

	public Long getMensualidad() {
		return mensualidad;
	}

	public void setMensualidad(Long mensualidad) {
		this.mensualidad = mensualidad;
	}

	public String getStatusRecibo() {
		return statusRecibo;
	}

	public void setStatusRecibo(String statusRecibo) {
		this.statusRecibo = statusRecibo;
	}

	public void setFechaVencimiento(Date fechaVencimiento) {
		this.fechaVencimiento = fechaVencimiento;
	}
	
	

}