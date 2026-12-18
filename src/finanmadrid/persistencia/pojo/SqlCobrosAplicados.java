package finanmadrid.persistencia.pojo;

import java.util.Date;

@SuppressWarnings("serial")
public class SqlCobrosAplicados implements java.io.Serializable {

	private SqlCobrosAplicadosId id;
	private String nombre;
	private String paterno;
	private String materno;
	private Date fechaAplicacion;
	private Double amortizacion;
	private Double interes;
	private Double iva;
	private Double importeNominal;
	private Double moratorios;
	private Double ivaMoratorios;
	private Double totalMoratorio;
	private Double impCobro;
	private Long idBanco;
	private String banco;
	private Long idTipoCobro;
	private String cobro;
	private Date fechaExigibilidad;
	private Date fechaCobro;
	private String numeroContrato;
	private Long porLiquidacion;
	private Long ivaPorLiquidacion;
	private Double gastosCobranza;
	private Double ivaGastosCobranza;
	private Long idTipoAplicacionCobro;
	private String descTipoAplicacion;
	private Double interesComision;
	private Double ivaComision;
	private String estatus;
	private String formaPago;
	private String tipoAplicacion;
	private Double saldoFavor;
	private String estatusRecibo;
	
	public Double getSaldoFavor() {
		return saldoFavor;
	}
	public void setSaldoFavor(Double saldoFavor) {
		this.saldoFavor = saldoFavor;
	}
	public Date getFechaAplicacion() {
		return fechaAplicacion;
	}
	public void setFechaAplicacion(Date fechaAplicacion) {
		this.fechaAplicacion = fechaAplicacion;
	}
	public Double getAmortizacion() {
		return amortizacion;
	}
	public void setAmortizacion(Double amortizacion) {
		this.amortizacion = amortizacion;
	}
	public Double getInteres() {
		return interes;
	}
	public void setInteres(Double interes) {
		this.interes = interes;
	}
	public Double getIva() {
		return iva;
	}
	public void setIva(Double iva) {
		this.iva = iva;
	}
	
	public Double getImpCobro() {
		return impCobro;
	}
	public void setImpCobro(Double impCobro) {
		this.impCobro = impCobro;
	}
	public Long getIdBanco() {
		return idBanco;
	}
	public void setIdBanco(Long idBanco) {
		this.idBanco = idBanco;
	}
	public String getBanco() {
		return banco;
	}
	public void setBanco(String banco) {
		this.banco = banco;
	}
	public Long getIdTipoCobro() {
		return idTipoCobro;
	}
	public void setIdTipoCobro(Long idTipoCobro) {
		this.idTipoCobro = idTipoCobro;
	}
	public String getCobro() {
		return cobro;
	}
	public void setCobro(String cobro) {
		this.cobro = cobro;
	}
	public Date getFechaExigibilidad() {
		return fechaExigibilidad;
	}
	public void setFechaExigibilidad(Date fechaExigibilidad) {
		this.fechaExigibilidad = fechaExigibilidad;
	}
	public String getNumeroContrato() {
		return numeroContrato;
	}
	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}
	public Long getPorLiquidacion() {
		return porLiquidacion;
	}
	public void setPorLiquidacion(Long porLiquidacion) {
		this.porLiquidacion = porLiquidacion;
	}
	public Long getIvaPorLiquidacion() {
		return ivaPorLiquidacion;
	}
	public void setIvaPorLiquidacion(Long ivaPorLiquidacion) {
		this.ivaPorLiquidacion = ivaPorLiquidacion;
	}
	
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getPaterno() {
		return paterno;
	}
	public void setPaterno(String paterno) {
		this.paterno = paterno;
	}
	public String getMaterno() {
		return materno;
	}
	public void setMaterno(String materno) {
		this.materno = materno;
	}
	public SqlCobrosAplicados() {
		super();
	}	

	public Double getImporteNominal() {
		return importeNominal;
	}
	public void setImporteNominal(Double importeNominal) {
		this.importeNominal = importeNominal;
	}
	public Double getMoratorios() {
		return moratorios;
	}
	public void setMoratorios(Double moratorios) {
		this.moratorios = moratorios;
	}
	public Double getIvaMoratorios() {
		return ivaMoratorios;
	}
	public void setIvaMoratorios(Double ivaMoratorios) {
		this.ivaMoratorios = ivaMoratorios;
	}
	public Double getTotalMoratorio() {
		return totalMoratorio;
	}
	public void setTotalMoratorio(Double totalMoratorio) {
		this.totalMoratorio = totalMoratorio;
	}
	public Double getGastosCobranza() {
		return gastosCobranza;
	}
	public void setGastosCobranza(Double gastosCobranza) {
		this.gastosCobranza = gastosCobranza;
	}
	public Double getIvaGastosCobranza() {
		return ivaGastosCobranza;
	}
	public void setIvaGastosCobranza(Double ivaGastosCobranza) {
		this.ivaGastosCobranza = ivaGastosCobranza;
	}
	public Date getFechaCobro() {
		return fechaCobro;
	}
	public void setFechaCobro(Date fechaCobro) {
		this.fechaCobro = fechaCobro;
	}
	public Long getIdTipoAplicacionCobro() {
		return idTipoAplicacionCobro;
	}
	public void setIdTipoAplicacionCobro(Long idTipoAplicacionCobro) {
		this.idTipoAplicacionCobro = idTipoAplicacionCobro;
	}
	public String getDescTipoAplicacion() {
		return descTipoAplicacion;
	}
	public void setDescTipoAplicacion(String descTipoAplicacion) {
		this.descTipoAplicacion = descTipoAplicacion;
	}
	public Double getInteresComision() {
		return interesComision;
	}
	public void setInteresComision(Double interesComision) {
		this.interesComision = interesComision;
	}
	public Double getIvaComision() {
		return ivaComision;
	}
	public void setIvaComision(Double ivaComision) {
		this.ivaComision = ivaComision;
	}
	public SqlCobrosAplicadosId getId() {
		return id;
	}
	public void setId(SqlCobrosAplicadosId id) {
		this.id = id;
	}
	public String getEstatus() {
		return estatus;
	}
	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}
	public String getFormaPago() {
		return formaPago;
	}
	public void setFormaPago(String formaPago) {
		this.formaPago = formaPago;
	}
	public String getTipoAplicacion() {
		return tipoAplicacion;
	}
	public void setTipoAplicacion(String tipoAplicacion) {
		this.tipoAplicacion = tipoAplicacion;
	}
	public String getEstatusRecibo() {
		return estatusRecibo;
	}
	public void setEstatusRecibo(String estatusRecibo) {
		this.estatusRecibo = estatusRecibo;
	}
	
}