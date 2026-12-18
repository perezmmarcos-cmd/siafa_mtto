package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

import finanmadrid.comun.dominio.parser.Parser;

public class VwConsultaCobranza implements Serializable {
	private static final long serialVersionUID = 1L;
	// pojo
	private VwConsultaCobranzaId id;
	private SaldosImpagados saldosImpagados;
	private VwProspectosDomicilio vwProspectosDomicilio;
	private EmpresasCartera empresasCartera;
	private Cobradores cobradores;
	private Date ultimoCobro;
	private Double cobroAmortizacion;
	private Double cobroInteres;
	private Double cobroIva;
	private Double cobroMoratorio;

	// screen
	private String cartera;
	private String empresa;
	private String cobrador;

	public Integer getRecibosImpagados() {
		if (saldosImpagados == null || saldosImpagados.getRecibosImpagados() == null)
			return 0;
		return saldosImpagados.getRecibosImpagados().intValueExact();
	}

	public VwConsultaCobranza() {
		super();
	}

	public VwConsultaCobranza(VwConsultaCobranzaId id, SaldosImpagados saldosImpagados, VwProspectosDomicilio vwProspectosDomicilio, EmpresasCartera empresasCartera, Double cobroAmortizacion, Double cobroInteres, Double cobroIva, Double cobroMoratorio, Date ultimoCobro, Cobradores cobradores) {
		super();
		this.id = id;
		this.saldosImpagados = saldosImpagados;
		this.vwProspectosDomicilio = vwProspectosDomicilio;
		this.empresasCartera = empresasCartera;
		this.cobroAmortizacion = cobroAmortizacion;
		this.cobroInteres = cobroInteres;
		this.cobroIva = cobroIva;
		this.cobroMoratorio = cobroMoratorio;
		this.ultimoCobro = ultimoCobro;
		this.cobradores = cobradores;
	}

	public VwConsultaCobranzaId getId() {
		return id;
	}

	public void setId(VwConsultaCobranzaId id) {
		this.id = id;
	}

	public SaldosImpagados getSaldosImpagados() {
		return saldosImpagados;
	}

	public void setSaldosImpagados(SaldosImpagados saldosImpagados) {
		this.saldosImpagados = saldosImpagados;
	}

	public VwProspectosDomicilio getVwProspectosDomicilio() {
		return vwProspectosDomicilio;
	}

	public void setVwProspectosDomicilio(VwProspectosDomicilio vwProspectosDomicilio) {
		this.vwProspectosDomicilio = vwProspectosDomicilio;
	}

	public EmpresasCartera getEmpresasCartera() {
		return empresasCartera;
	}

	public void setEmpresasCartera(EmpresasCartera empresasCartera) {
		this.empresasCartera = empresasCartera;
	}

	public Double getCobroAmortizacion() {
		return cobroAmortizacion;
	}

	public void setCobroAmortizacion(Double cobroAmortizacion) {
		this.cobroAmortizacion = cobroAmortizacion;
	}

	public Double getCobroInteres() {
		return cobroInteres;
	}

	public void setCobroInteres(Double cobroInteres) {
		this.cobroInteres = cobroInteres;
	}

	public Double getCobroIva() {
		return cobroIva;
	}

	public void setCobroIva(Double cobroIva) {
		this.cobroIva = cobroIva;
	}

	public Double getCobroMoratorio() {
		return cobroMoratorio;
	}

	public void setCobroMoratorio(Double cobroMoratorio) {
		this.cobroMoratorio = cobroMoratorio;
	}

	public Date getUltimoCobro() {
		return ultimoCobro;
	}

	public void setUltimoCobro(Date ultimoCobro) {
		this.ultimoCobro = ultimoCobro;
	}

	public Cobradores getCobradores() {
		return cobradores;
	}

	public void setCobradores(Cobradores cobradores) {
		this.cobradores = cobradores;
	}

	public Double getCobro() {
		Double cobro = 0D;
		if (cobroAmortizacion != null)
			cobro += cobroAmortizacion;
		if (cobroInteres != null)
			cobro += cobroInteres;
		if (cobroIva != null)
			cobro += cobroIva;
		return Parser.round(cobro);
	}

	public String getCartera() {
		return cartera;
	}

	public void setCartera(String cartera) {
		this.cartera = cartera;
	}

	public String getEmpresa() {
		return empresa;
	}

	public void setEmpresa(String empresa) {
		this.empresa = empresa;
	}

	public String getCobrador() {
		return cobrador;
	}

	public void setCobrador(String cobrador) {
		this.cobrador = cobrador;
	}
}
