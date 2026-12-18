package finanmadrid.persistencia.pojo.wfSeguimiento;

import java.util.Date;

import finanmadrid.persistencia.pojo.ProspectoOperaciones;

/**
 * FmatfTBitacoraSeguimOper entity. @author MyEclipse Persistence Tools
 */

public class FmatfTBitacoraSeguimOper implements java.io.Serializable {

	// Fields

	/**
	 * 
	 */
	private static final long serialVersionUID = 8252012268727800703L;
	private Long idBitacoraSeguimiento;
	private FmatfTCatObs categoriaObs;
	private FmatfTCatStatusSeguimiento fmatfTCatStatusSeguimiento;
	private String numeroContrato;
	private ProspectoOperaciones prospectoOperaciones;
	private String cliente;
	private String oficina;
	private Date fechaEstatus;
	private String area;
	private String observacion;

	// Constructors

	public FmatfTBitacoraSeguimOper(String numeroContrato,Long idBitacoraSeguimiento) {
		this.numeroContrato = numeroContrato;
		this.idBitacoraSeguimiento = idBitacoraSeguimiento;
	}
	
	public FmatfTBitacoraSeguimOper(Long idBitacoraSeguimiento) {
		this.idBitacoraSeguimiento = idBitacoraSeguimiento;
	}
	
	/** default constructor */
	public FmatfTBitacoraSeguimOper() {
	}

	/** minimal constructor */
	public FmatfTBitacoraSeguimOper(Long idBitacoraSeguimiento,
			FmatfTCatObs categoriaObs,
			FmatfTCatStatusSeguimiento fmatfTCatStatusSeguimiento,
			String numeroContrato, ProspectoOperaciones prospectoOperaciones) {
		this.idBitacoraSeguimiento = idBitacoraSeguimiento;
		this.categoriaObs =categoriaObs;
		this.fmatfTCatStatusSeguimiento = fmatfTCatStatusSeguimiento;
		this.numeroContrato = numeroContrato;
		this.prospectoOperaciones = prospectoOperaciones;
	}

	/** full constructor */
	public FmatfTBitacoraSeguimOper(Long idBitacoraSeguimiento,
			FmatfTCatObs categoriaObs,
			FmatfTCatStatusSeguimiento fmatfTCatStatusSeguimiento,
			String numeroContrato, ProspectoOperaciones prospectoOperaciones, String cliente,
			String oficina, Date fechaEstatus, String area, String observacion) {
		this.idBitacoraSeguimiento = idBitacoraSeguimiento;
		this.categoriaObs = categoriaObs;
		this.fmatfTCatStatusSeguimiento = fmatfTCatStatusSeguimiento;
		this.numeroContrato = numeroContrato;
		this.prospectoOperaciones = prospectoOperaciones;
		this.cliente = cliente;
		this.oficina = oficina;
		this.fechaEstatus = fechaEstatus;
		this.area = area;
		this.observacion = observacion;
	}

	// Property accessors

	public Long getIdBitacoraSeguimiento() {
		return this.idBitacoraSeguimiento;
	}

	public void setIdBitacoraSeguimiento(Long idBitacoraSeguimiento) {
		this.idBitacoraSeguimiento = idBitacoraSeguimiento;
	}

	public FmatfTCatStatusSeguimiento getFmatfTCatStatusSeguimiento() {
		return this.fmatfTCatStatusSeguimiento;
	}

	public FmatfTCatObs getCategoriaObs() {
		return categoriaObs;
	}

	public void setCategoriaObs(FmatfTCatObs categoriaObs) {
		this.categoriaObs = categoriaObs;
	}

	public void setFmatfTCatStatusSeguimiento(
			FmatfTCatStatusSeguimiento fmatfTCatStatusSeguimiento) {
		this.fmatfTCatStatusSeguimiento = fmatfTCatStatusSeguimiento;
	}

	public String getNumeroContrato() {
		return this.numeroContrato;
	}

	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}

	public String getCliente() {
		return this.cliente;
	}

	public void setCliente(String cliente) {
		this.cliente = cliente;
	}

	public String getOficina() {
		return this.oficina;
	}

	public void setOficina(String oficina) {
		this.oficina = oficina;
	}

	public Date getFechaEstatus() {
		return this.fechaEstatus;
	}

	public void setFechaEstatus(Date fechaEstatus) {
		this.fechaEstatus = fechaEstatus;
	}

	public String getArea() {
		return this.area;
	}

	public void setArea(String area) {
		this.area = area;
	}

	public String getObservacion() {
		return this.observacion;
	}

	public void setObservacion(String observacion) {
		this.observacion = observacion;
	}

	public ProspectoOperaciones getProspectoOperaciones() {
		return prospectoOperaciones;
	}

	public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
	}

}