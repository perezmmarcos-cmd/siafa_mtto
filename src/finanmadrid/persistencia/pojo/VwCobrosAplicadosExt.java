package finanmadrid.persistencia.pojo;

import java.util.Date;

/**
 * VwCobrosAplicadosExt entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class VwCobrosAplicadosExt implements java.io.Serializable {

	// Fields

	private VwCobrosAplicadosExtId id;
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
	
	public VwCobrosAplicadosExtId getId() {
		return id;
	}
	public void setId(VwCobrosAplicadosExtId id) {
		this.id = id;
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
	public VwCobrosAplicadosExt() {
		super();
		// TODO Auto-generated constructor stub
	}	
	
	public VwCobrosAplicadosExt(VwCobrosAplicadosExtId id, String nombre,
			String paterno, String materno, Date fechaAplicacion,
			Double amortizacion, Double interes, Double iva,
			Double importeNominal, Double moratorios, Double ivaMoratorios,
			Double totalMoratorio, Double impCobro, Long idBanco, String banco,
			Long idTipoCobro, String cobro, Date fechaExigibilidad,
			Date fechaCobro, String numeroContrato, Long porLiquidacion,
			Long ivaPorLiquidacion, Double gastosCobranza,
			Double ivaGastosCobranza, Long idTipoAplicacionCobro,
			String descTipoAplicacion) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.paterno = paterno;
		this.materno = materno;
		this.fechaAplicacion = fechaAplicacion;
		this.amortizacion = amortizacion;
		this.interes = interes;
		this.iva = iva;
		this.importeNominal = importeNominal;
		this.moratorios = moratorios;
		this.ivaMoratorios = ivaMoratorios;
		this.totalMoratorio = totalMoratorio;
		this.impCobro = impCobro;
		this.idBanco = idBanco;
		this.banco = banco;
		this.idTipoCobro = idTipoCobro;
		this.cobro = cobro;
		this.fechaExigibilidad = fechaExigibilidad;
		this.fechaCobro = fechaCobro;
		this.numeroContrato = numeroContrato;
		this.porLiquidacion = porLiquidacion;
		this.ivaPorLiquidacion = ivaPorLiquidacion;
		this.gastosCobranza = gastosCobranza;
		this.ivaGastosCobranza = ivaGastosCobranza;
		this.idTipoAplicacionCobro = idTipoAplicacionCobro;
		this.descTipoAplicacion = descTipoAplicacion;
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
	
}