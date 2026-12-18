package finanmadrid.persistencia.pojo;

import java.util.Date;


/**
 * ScoringPerfil entity. @author MyEclipse Persistence Tools
 * @author mpm
 */
public class FmatfTCtasScoringIndiv implements java.io.Serializable {

	private static final long serialVersionUID = 1L;
	
	// Fields
	private FmatfTCtasScoringIndivId id;
	private Double montoOriginal;
	private Double montoMinimo;
	private Double saldoVencido;
	private Double saldoActual;
	private String mop;
	private String tipoCuenta;
	private Date	fechaCierre;
	
	public FmatfTCtasScoringIndiv() {
		super();
		// TODO Auto-generated constructor stub
	}

	public FmatfTCtasScoringIndiv(FmatfTCtasScoringIndivId id,
			Double montoOriginal, Double montoMinimo, Double saldoVencido,
			Double saldoActual, String mop, String tipoCuenta, Date fechaCierre) {
		super();
		this.id = id;
		this.montoOriginal = montoOriginal;
		this.montoMinimo = montoMinimo;
		this.saldoVencido = saldoVencido;
		this.saldoActual = saldoActual;
		this.mop = mop;
		this.tipoCuenta = tipoCuenta;
		this.fechaCierre = fechaCierre;
	}

	public FmatfTCtasScoringIndivId getId() {
		return id;
	}
	public void setId(FmatfTCtasScoringIndivId id) {
		this.id = id;
	}
	public Double getMontoOriginal() {
		return montoOriginal;
	}
	public void setMontoOriginal(Double montoOriginal) {
		this.montoOriginal = montoOriginal;
	}
	public Double getMontoMinimo() {
		return montoMinimo;
	}
	public void setMontoMinimo(Double montoMinimo) {
		this.montoMinimo = montoMinimo;
	}
	public Double getSaldoVencido() {
		return saldoVencido;
	}
	public void setSaldoVencido(Double saldoVencido) {
		this.saldoVencido = saldoVencido;
	}
	public String getMop() {
		return mop;
	}
	public void setMop(String mop) {
		this.mop = mop;
	}
	public String getTipoCuenta() {
		return tipoCuenta;
	}
	public void setTipoCuenta(String tipoCuenta) {
		this.tipoCuenta = tipoCuenta;
	}

	public Double getSaldoActual() {
		return saldoActual;
	}

	public void setSaldoActual(Double saldoActual) {
		this.saldoActual = saldoActual;
	}

	public Date getFechaCierre() {
		return fechaCierre;
	}

	public void setFechaCierre(Date fechaCierre) {
		this.fechaCierre = fechaCierre;
	}


	
}
