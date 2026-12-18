package finanmadrid.beans.regulatorios;

import java.io.Serializable;
import java.util.Date;

public class EstadosFinancierosBean implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -2287976688698887603L;
	
	private Long	idPersona;
	private Long 	tipoPersona;
	private Long	idPeriodo;
	private Long	auditados;
	private Long 	idUsuario;
	private Date 	fechaCreacion;
	
	private Date 	fechaEdoFinan;
	private Double 	ventasAnuales;
	private Double 	utilidadOperativa;
	private Double 	gastosFinancieros;
	private Double 	utiilidadNeta;
	private Double 	activoTotal;
	private Double 	activoCirculante;
	private Double 	pasivoTotal;
	private Double 	pasivoCirculante;
	private Double 	capitalContable;
	
	private Long 	scian;
	private Double 	ctasDocsPorCobrar;
	private Double 	efectivo;
	private Double 	gastosPorIntereses;
	private Double 	inversionesCorto;
	private Double 	propiedadPlantaEquipo;
	private Double 	proveedores;
	private Double 	prestamoCorto;
	private Double 	costoVentas;
	private Double 	utilidadBruta;	
	
	
	public EstadosFinancierosBean() {
		super();
		// TODO Auto-generated constructor stub
	}

	public EstadosFinancierosBean(Long idPersona, Long tipoPersona,
			Long idPeriodo, Date fechaEdoFinan, Long auditados,
			Double ventasAnuales, Double utilidadOperativa,
			Double gastosFinancieros, Double utiilidadNeta, Double activoTotal,
			Double activoCirculante, Double pasivoTotal,
			Double pasivoCirculante, Double capitalContable,
			Date fechaCreacion, Long idUsuario,
			Long scian, Double ctasDocsPorCobrar,
			Double efectivo, Double gastosPorIntereses,
			Double inversionesCorto, Double propiedadPlantaEquipo,
			Double proveedores, Double prestamoCorto,
			Double costoVentas, Double utilidadBruta
			) {
		super();
		this.idPersona = idPersona;
		this.tipoPersona = tipoPersona;
		this.idPeriodo = idPeriodo;
		this.fechaEdoFinan = fechaEdoFinan;
		this.auditados = auditados;
		this.ventasAnuales = ventasAnuales;
		this.utilidadOperativa = utilidadOperativa;
		this.gastosFinancieros = gastosFinancieros;
		this.utiilidadNeta = utiilidadNeta;
		this.activoTotal = activoTotal;
		this.activoCirculante = activoCirculante;
		this.pasivoTotal = pasivoTotal;
		this.pasivoCirculante = pasivoCirculante;
		this.capitalContable = capitalContable;
		this.fechaCreacion = fechaCreacion;
		this.idUsuario = idUsuario;
		this.scian = scian;
		this.ctasDocsPorCobrar = ctasDocsPorCobrar;
		this.efectivo = efectivo;
		this.gastosPorIntereses = gastosPorIntereses;
		this.inversionesCorto = inversionesCorto;
		this.propiedadPlantaEquipo = propiedadPlantaEquipo;
		this.proveedores = proveedores;
		this.prestamoCorto = prestamoCorto;
		this.costoVentas = costoVentas;
		this.utilidadBruta = utilidadBruta;
	}

	public Long getIdPersona() {
		return idPersona;
	}

	public void setIdPersona(Long idPersona) {
		this.idPersona = idPersona;
	}

	public Long getTipoPersona() {
		return tipoPersona;
	}

	public void setTipoPersona(Long tipoPersona) {
		this.tipoPersona = tipoPersona;
	}

	public Long getIdPeriodo() {
		return idPeriodo;
	}

	public void setIdPeriodo(Long idPeriodo) {
		this.idPeriodo = idPeriodo;
	}

	public Date getFechaEdoFinan() {
		return fechaEdoFinan;
	}

	public void setFechaEdoFinan(Date fechaEdoFinan) {
		this.fechaEdoFinan = fechaEdoFinan;
	}

	public Long getAuditados() {
		return auditados;
	}

	public void setAuditados(Long auditados) {
		this.auditados = auditados;
	}

	public Double getVentasAnuales() {
		return ventasAnuales;
	}

	public void setVentasAnuales(Double ventasAnuales) {
		this.ventasAnuales = ventasAnuales;
	}

	public Double getUtilidadOperativa() {
		return utilidadOperativa;
	}

	public void setUtilidadOperativa(Double utilidadOperativa) {
		this.utilidadOperativa = utilidadOperativa;
	}

	public Double getGastosFinancieros() {
		return gastosFinancieros;
	}

	public void setGastosFinancieros(Double gastosFinancieros) {
		this.gastosFinancieros = gastosFinancieros;
	}

	public Double getUtiilidadNeta() {
		return utiilidadNeta;
	}

	public void setUtiilidadNeta(Double utiilidadNeta) {
		this.utiilidadNeta = utiilidadNeta;
	}

	public Double getActivoTotal() {
		return activoTotal;
	}

	public void setActivoTotal(Double activoTotal) {
		this.activoTotal = activoTotal;
	}

	public Double getActivoCirculante() {
		return activoCirculante;
	}

	public void setActivoCirculante(Double activoCirculante) {
		this.activoCirculante = activoCirculante;
	}

	public Double getPasivoTotal() {
		return pasivoTotal;
	}

	public void setPasivoTotal(Double pasivoTotal) {
		this.pasivoTotal = pasivoTotal;
	}

	public Double getPasivoCirculante() {
		return pasivoCirculante;
	}

	public void setPasivoCirculante(Double pasivoCirculante) {
		this.pasivoCirculante = pasivoCirculante;
	}

	public Double getCapitalContable() {
		return capitalContable;
	}

	public void setCapitalContable(Double capitalContable) {
		this.capitalContable = capitalContable;
	}

	public Date getFechaCreacion() {
		return fechaCreacion;
	}

	public void setFechaCreacion(Date fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	public Long getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(Long idUsuario) {
		this.idUsuario = idUsuario;
	}

	public Long getScian() {
		return scian;
	}

	public void setScian(Long scian) {
		this.scian = scian;
	}

	public Double getCtasDocsPorCobrar() {
		return ctasDocsPorCobrar;
	}

	public void setCtasDocsPorCobrar(Double ctasDocsPorCobrar) {
		this.ctasDocsPorCobrar = ctasDocsPorCobrar;
	}

	public Double getEfectivo() {
		return efectivo;
	}

	public void setEfectivo(Double efectivo) {
		this.efectivo = efectivo;
	}

	public Double getGastosPorIntereses() {
		return gastosPorIntereses;
	}

	public void setGastosPorIntereses(Double gastosPorIntereses) {
		this.gastosPorIntereses = gastosPorIntereses;
	}

	public Double getInversionesCorto() {
		return inversionesCorto;
	}

	public void setInversionesCorto(Double inversionesCorto) {
		this.inversionesCorto = inversionesCorto;
	}

	public Double getPropiedadPlantaEquipo() {
		return propiedadPlantaEquipo;
	}

	public void setPropiedadPlantaEquipo(Double propiedadPlantaEquipo) {
		this.propiedadPlantaEquipo = propiedadPlantaEquipo;
	}

	public Double getProveedores() {
		return proveedores;
	}

	public void setProveedores(Double proveedores) {
		this.proveedores = proveedores;
	}

	public Double getPrestamoCorto() {
		return prestamoCorto;
	}

	public void setPrestamoCorto(Double prestamoCorto) {
		this.prestamoCorto = prestamoCorto;
	}

	public Double getCostoVentas() {
		return costoVentas;
	}

	public void setCostoVentas(Double costoVentas) {
		this.costoVentas = costoVentas;
	}

	public Double getUtilidadBruta() {
		return utilidadBruta;
	}

	public void setUtilidadBruta(Double utilidadBruta) {
		this.utilidadBruta = utilidadBruta;
	}

}

