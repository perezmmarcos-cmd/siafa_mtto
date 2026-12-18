package finanmadrid.persistencia.pojo;

import java.util.Date;

/**
 * FmatfTEstadoCuenta entity. @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class FmatfTEstadoCuenta implements java.io.Serializable {

	// Fields

	private FmatfTEstadoCuentaId id;
	private CatTipoAplicacionCobro catTipoAplicacionCobro;
	private FmatfTMovtosEstadoCuenta fmatfTMovtosEstadoCuenta;
	private CatUsuarios catUsuarios;
	private CatTiposPenalizacion catTiposPenalizacion;
	private DetCobros detCobros;
	private Long reverso;
	private Date fechaValor;
	private Long numeroRecibo;
	private Double importeTotal;
	private Double amortizacion;
	private Double interes;
	private Double iva;
	private Double moratorio;
	private Double ivaMora;
	private Double saldoCapNoVencido;
	private Double saldoCapVencido;

	// Constructors

	/** default constructor */
	public FmatfTEstadoCuenta() {
	}

	public FmatfTEstadoCuenta(Long idOper, Long idEstadoCuenta) {
		super();
		this.id = new FmatfTEstadoCuentaId(idOper, idEstadoCuenta);
	}

	/** full constructor */
	public FmatfTEstadoCuenta(FmatfTEstadoCuentaId id,
			CatTipoAplicacionCobro catTipoAplicacionCobro,
			FmatfTMovtosEstadoCuenta fmatfTMovtosEstadoCuenta,
			CatUsuarios catUsuarios, Operaciones operaciones,
			CatTiposPenalizacion catTiposPenalizacion, DetCobros detCobros,
			Long reverso, Date fechaValor, Long numeroRecibo,
			Double importeTotal, Double amortizacion, Double interes,
			Double iva, Double moratorio, Double ivaMora,
			Double saldoCapNoVencido, Double saldoCapVencido) {
		this.id = id;
		this.catTipoAplicacionCobro = catTipoAplicacionCobro;
		this.fmatfTMovtosEstadoCuenta = fmatfTMovtosEstadoCuenta;
		this.catUsuarios = catUsuarios;
		this.catTiposPenalizacion = catTiposPenalizacion;
		this.detCobros = detCobros;
		this.reverso = reverso;
		this.fechaValor = fechaValor;
		this.numeroRecibo = numeroRecibo;
		this.importeTotal = importeTotal;
		this.amortizacion = amortizacion;
		this.interes = interes;
		this.iva = iva;
		this.moratorio = moratorio;
		this.ivaMora = ivaMora;
		this.saldoCapNoVencido = saldoCapNoVencido;
		this.saldoCapVencido = saldoCapVencido;
	}

	// Property accessors

	public FmatfTEstadoCuentaId getId() {
		return this.id;
	}

	public void setId(FmatfTEstadoCuentaId id) {
		this.id = id;
	}

	public CatTipoAplicacionCobro getCatTipoAplicacionCobro() {
		return this.catTipoAplicacionCobro;
	}

	public void setCatTipoAplicacionCobro(
			CatTipoAplicacionCobro catTipoAplicacionCobro) {
		this.catTipoAplicacionCobro = catTipoAplicacionCobro;
	}
	public CatUsuarios getCatUsuarios() {
		return this.catUsuarios;
	}

	public void setCatUsuarios(CatUsuarios catUsuarios) {
		this.catUsuarios = catUsuarios;
	}

	public CatTiposPenalizacion getCatTiposPenalizacion() {
		return this.catTiposPenalizacion;
	}

	public void setCatTiposPenalizacion(
			CatTiposPenalizacion catTiposPenalizacion) {
		this.catTiposPenalizacion = catTiposPenalizacion;
	}

	public DetCobros getDetCobros() {
		return this.detCobros;
	}

	public void setDetCobros(DetCobros detCobros) {
		this.detCobros = detCobros;
	}

	public Long getReverso() {
		return this.reverso;
	}

	public void setReverso(Long reverso) {
		this.reverso = reverso;
	}

	public Date getFechaValor() {
		return this.fechaValor;
	}

	public void setFechaValor(Date fechaValor) {
		this.fechaValor = fechaValor;
	}

	public Long getNumeroRecibo() {
		return this.numeroRecibo;
	}

	public void setNumeroRecibo(Long numeroRecibo) {
		this.numeroRecibo = numeroRecibo;
	}

	public Double getImporteTotal() {
		return this.importeTotal;
	}

	public void setImporteTotal(Double importeTotal) {
		this.importeTotal = importeTotal;
	}

	public Double getAmortizacion() {
		return this.amortizacion;
	}

	public void setAmortizacion(Double amortizacion) {
		this.amortizacion = amortizacion;
	}

	public Double getInteres() {
		return this.interes;
	}

	public void setInteres(Double interes) {
		this.interes = interes;
	}

	public Double getIva() {
		return this.iva;
	}

	public void setIva(Double iva) {
		this.iva = iva;
	}

	public Double getMoratorio() {
		return this.moratorio;
	}

	public void setMoratorio(Double moratorio) {
		this.moratorio = moratorio;
	}

	public Double getIvaMora() {
		return this.ivaMora;
	}

	public void setIvaMora(Double ivaMora) {
		this.ivaMora = ivaMora;
	}

	public Double getSaldoCapNoVencido() {
		return this.saldoCapNoVencido;
	}

	public void setSaldoCapNoVencido(Double saldoCapNoVencido) {
		this.saldoCapNoVencido = saldoCapNoVencido;
	}

	public Double getSaldoCapVencido() {
		return this.saldoCapVencido;
	}

	public void setSaldoCapVencido(Double saldoCapVencido) {
		this.saldoCapVencido = saldoCapVencido;
	}

	public FmatfTMovtosEstadoCuenta getFmatfTMovtosEstadoCuenta() {
		return fmatfTMovtosEstadoCuenta;
	}

	public void setFmatfTMovtosEstadoCuenta(
			FmatfTMovtosEstadoCuenta fmatfTMovtosEstadoCuenta) {
		this.fmatfTMovtosEstadoCuenta = fmatfTMovtosEstadoCuenta;
	}

}