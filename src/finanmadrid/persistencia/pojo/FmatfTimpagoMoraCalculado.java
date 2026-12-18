package finanmadrid.persistencia.pojo;

import java.util.Date;


public class FmatfTimpagoMoraCalculado implements java.io.Serializable {
	private static final long serialVersionUID = 1L;
	private Long idImpagoMoraCalculado;
	private Operaciones operaciones;
	private CatUsuarios catUsuarios;
	private Double montoCalculado;
	private Double importe;
	private Double iva;
	private Long numeroRecibo;
	private Date fecha;
	private Double pendiente;
	private Long diasCalculo;
	private Date fechaInicioCalculo;
	private Date fechaFinCalculo;

	
	public FmatfTimpagoMoraCalculado() {
		super();
	}


	public FmatfTimpagoMoraCalculado(Long idImpagoMoraCalculado,
			Operaciones operaciones, CatUsuarios catUsuarios,
			Double montoCalculado, Double importe, Double iva,
			Long numeroRecibo, Date fecha, Double pendiente, Long diasCalculo,
			Date fechaInicioCalculo, Date fechaFinCalculo) {
		super();
		this.idImpagoMoraCalculado = idImpagoMoraCalculado;
		this.operaciones = operaciones;
		this.catUsuarios = catUsuarios;
		this.montoCalculado = montoCalculado;
		this.importe = importe;
		this.iva = iva;
		this.numeroRecibo = numeroRecibo;
		this.fecha = fecha;
		this.pendiente = pendiente;
		this.diasCalculo = diasCalculo;
		this.fechaInicioCalculo = fechaInicioCalculo;
		this.fechaFinCalculo = fechaFinCalculo;
	}





	public Long getDiasCalculo() {
		return diasCalculo;
	}

	public void setDiasCalculo(Long diasCalculo) {
		this.diasCalculo = diasCalculo;
	}

	public Date getFechaInicioCalculo() {
		return fechaInicioCalculo;
	}

	public void setFechaInicioCalculo(Date fechaInicioCalculo) {
		this.fechaInicioCalculo = fechaInicioCalculo;
	}

	public Date getFechaFinCalculo() {
		return fechaFinCalculo;
	}

	public void setFechaFinCalculo(Date fechaFinCalculo) {
		this.fechaFinCalculo = fechaFinCalculo;
	}

	public Double getPendiente() {
		return pendiente;
	}

	public void setPendiente(Double pendiente) {
		this.pendiente = pendiente;
	}

	public Double getImporte() {
		return importe;
	}

	public void setImporte(Double importe) {
		this.importe = importe;
	}

	public Double getIva() {
		return iva;
	}

	public void setIva(Double iva) {
		this.iva = iva;
	}

	public Long getIdImpagoMoraCalculado() {
		return idImpagoMoraCalculado;
	}

	public void setIdImpagoMoraCalculado(Long idImpagoMoraCalculado) {
		this.idImpagoMoraCalculado = idImpagoMoraCalculado;
	}

	public Operaciones getOperaciones() {
		return operaciones;
	}

	public void setOperaciones(Operaciones operaciones) {
		this.operaciones = operaciones;
	}

	public CatUsuarios getCatUsuarios() {
		return catUsuarios;
	}

	public void setCatUsuarios(CatUsuarios catUsuarios) {
		this.catUsuarios = catUsuarios;
	}

	public Double getMontoCalculado() {
		return montoCalculado;
	}

	public void setMontoCalculado(Double montoCalculado) {
		this.montoCalculado = montoCalculado;
	}

	public Long getNumeroRecibo() {
		return numeroRecibo;
	}

	public void setNumeroRecibo(Long numeroRecibo) {
		this.numeroRecibo = numeroRecibo;
	}

	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}
	
	
	
	
}