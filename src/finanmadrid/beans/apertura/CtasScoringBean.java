package finanmadrid.beans.apertura;


/**
 * ScoringPerfil entity. @author MyEclipse Persistence Tools
 * @author mpm
 */
public class CtasScoringBean implements java.io.Serializable {

	private static final long serialVersionUID = 1L;
	
	// Fields
	private Double saldoVencido;
	private String mop;
	private String tipoCuenta;
	
	public CtasScoringBean() {
		super();
		// TODO Auto-generated constructor stub
	}
	public CtasScoringBean(Double saldoVencido, String mop, String tipoCuenta) {
		super();
		this.saldoVencido = saldoVencido;
		this.mop = mop;
		this.tipoCuenta = tipoCuenta;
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
	
}
