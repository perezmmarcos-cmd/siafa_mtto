package finanmadrid.persistencia.pojo.reportes;

import hildebrando.framework.util.FechaUtil;

import java.io.Serializable;

/**
 * 
 * 
 * @version 1.0		Clase pojo encargada de relacionar columnas con propiedades java
 */

@SuppressWarnings("serial") 
public class SqlRptMoratoriosCtasOrden implements Serializable {

	private SqlRptMoratoriosCtasOrdenId id;
	
	private String periodoExtraccion;
	private Double moratorioTotal;
	private Double moratorioAsignado;
	private Double ivaAsignado;
	private String propietario;
	private Double moratorioCobrado;
	private Double ivaCobrado;
	private String estatusContrato;
	private Double moratorioContabilizado;
	private Double ivaContabilizado;
	private Double moratorioCobPeriodo;
	private Double ivaCobPeriodo;
	private String estatusCartera;
	private Double moratorioCtaOrden;
	private Double ivaCtaOrden;
	private String contrato;
	private String fechaVencimiento;
	private String fechaAplicacion;
	public SqlRptMoratoriosCtasOrdenId getId() {
		return id;
	}
	public void setId(SqlRptMoratoriosCtasOrdenId id) {
		this.id = id;
	}
	public String getPeriodoExtraccion() {
		return periodoExtraccion;
	}
	public void setPeriodoExtraccion(String periodoExtraccion) {
		this.periodoExtraccion = periodoExtraccion;
	}
	public Double getMoratorioTotal() {
		return moratorioTotal;
	}
	public void setMoratorioTotal(Double moratorioTotal) {
		this.moratorioTotal = moratorioTotal;
	}
	public Double getMoratorioAsignado() {
		return moratorioAsignado;
	}
	public void setMoratorioAsignado(Double moratorioAsignado) {
		this.moratorioAsignado = moratorioAsignado;
	}
	public Double getIvaAsignado() {
		return ivaAsignado;
	}
	public void setIvaAsignado(Double ivaAsignado) {
		this.ivaAsignado = ivaAsignado;
	}
	public String getPropietario() {
		return propietario;
	}
	public void setPropietario(String propietario) {
		this.propietario = propietario;
	}
	public Double getMoratorioCobrado() {
		return moratorioCobrado;
	}
	public void setMoratorioCobrado(Double moratorioCobrado) {
		this.moratorioCobrado = moratorioCobrado;
	}
	public Double getIvaCobrado() {
		return ivaCobrado;
	}
	public void setIvaCobrado(Double ivaCobrado) {
		this.ivaCobrado = ivaCobrado;
	}
	public String getEstatusContrato() {
		return estatusContrato;
	}
	public void setEstatusContrato(String estatusContrato) {
		this.estatusContrato = estatusContrato;
	}
	public Double getMoratorioContabilizado() {
		return moratorioContabilizado;
	}
	public void setMoratorioContabilizado(Double moratorioContabilizado) {
		this.moratorioContabilizado = moratorioContabilizado;
	}
	public Double getIvaContabilizado() {
		return ivaContabilizado;
	}
	public void setIvaContabilizado(Double ivaContabilizado) {
		this.ivaContabilizado = ivaContabilizado;
	}
	public Double getMoratorioCobPeriodo() {
		return moratorioCobPeriodo;
	}
	public void setMoratorioCobPeriodo(Double moratorioCobPeriodo) {
		this.moratorioCobPeriodo = moratorioCobPeriodo;
	}
	public Double getIvaCobPeriodo() {
		return ivaCobPeriodo;
	}
	public void setIvaCobPeriodo(Double ivaCobPeriodo) {
		this.ivaCobPeriodo = ivaCobPeriodo;
	}
	public String getEstatusCartera() {
		return estatusCartera;
	}
	public void setEstatusCartera(String estatusCartera) {
		this.estatusCartera = estatusCartera;
	}
	public Double getMoratorioCtaOrden() {
		return moratorioCtaOrden;
	}
	public void setMoratorioCtaOrden(Double moratorioCtaOrden) {
		this.moratorioCtaOrden = moratorioCtaOrden;
	}
	public Double getIvaCtaOrden() {
		return ivaCtaOrden;
	}
	public void setIvaCtaOrden(Double ivaCtaOrden) {
		this.ivaCtaOrden = ivaCtaOrden;
	}
	public String getContrato() {
		return contrato;
	}
	public void setContrato(String contrato) {
		this.contrato = contrato;
	}
	public String getFechaVencimiento() {
		return fechaVencimiento;
	}
	public void setFechaVencimiento(String fechaVencimiento) {
		this.fechaVencimiento = fechaVencimiento;
	}
	public String getFechaAplicacion() {
		return fechaAplicacion;
	}
	public void setFechaAplicacion(String fechaAplicacion) {
		this.fechaAplicacion = fechaAplicacion;
	}
	@Override
	public String toString() {
//		PERIODO_EXTRACCION	ID_OPER	NUMERO_RECIBO	MORATORIO_TOTAL	MORATORIO_ASIGNADO	IVA_ASIGNADO	PROPIETARO	MORATORIO_COBRADO	IVA_COBRADO	
//		ESTATUS_CONTRATO	MORATORIO_CONTABILIZADO	IVA_CONTABILIZADO	MORATORIO_COB_PERIODO	IVA_COB_PERIODO	ESTATUS_CARTERA	MORATORIO_CTA_ORDEN	IVA_CTA_ORDEN	CONTRATO	FECHA_VENCIMIENTO	FECHA_APLICACION

		return  (periodoExtraccion != null ? FechaUtil.formatearFechaPeriodo(periodoExtraccion) + "," : ",")
				+ (id.getIdOper() != null ? id.getIdOper() + "," : ",")
				+ (id.getNumeroRecibo() != null ? id.getNumeroRecibo() + ", " : ",")
				+ (moratorioTotal != null ? moratorioTotal + "," : ",")
				+ (moratorioAsignado != null ?  moratorioAsignado + "," : ",")
				+ (ivaAsignado != null ? ivaAsignado + ",": ",")
				+ (propietario != null ? propietario + ","	: ",")
				+ (moratorioCobrado != null ?  moratorioCobrado + "," : ",")
				+ (ivaCobrado != null ? ivaCobrado + "," : ",")
				+ (estatusContrato != null ? estatusContrato + "," : ",")
				+ (moratorioContabilizado != null ? moratorioContabilizado + "," : ",")
				+ (ivaContabilizado != null ? ivaContabilizado + "," : ",")
				+ (moratorioCobPeriodo != null ?  moratorioCobPeriodo + "," : ",")
				+ (ivaCobPeriodo != null ?  ivaCobPeriodo + "," : ",")
				+ (estatusCartera != null ? estatusCartera + "," : ",")
				+ (moratorioCtaOrden != null ? moratorioCtaOrden + ", " : ",")
				+ (ivaCtaOrden != null ?  ivaCtaOrden + ",": ",")
				+ (contrato != null ?  contrato + "," : ",")
				+ (fechaVencimiento != null ? fechaVencimiento + "," : ",")
				+ (fechaAplicacion != null ? fechaAplicacion : "");
	}
	
}

