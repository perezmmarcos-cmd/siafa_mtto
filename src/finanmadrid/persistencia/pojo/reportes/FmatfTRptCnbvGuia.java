package finanmadrid.persistencia.pojo.reportes;

/**
 * FmatfTRptCnbvGuia entity. @author MyEclipse Persistence Tools
 */

public class FmatfTRptCnbvGuia implements java.io.Serializable {

	private static final long serialVersionUID = -9091243167423337868L;
	
	// Fields
	
	private Long idCnbvGuia;
	private FmatfTCatCnbvMonedas fmatfTCatCnbvMonedas;
	private FmatfTCatCnbvTipoSaldo fmatfTCatCnbvTipoSaldo;
	private FmatfTCatCnbvReportes fmatfTCatCnbvReportes;
	private FmatfTCatCnbvConceptos fmatfTCatCnbvConceptos;
	private FmatfTCatCnbvTipoCartera fmatfTCatCnbvTipoCartera;
	private String campo;

	// Constructors

	/** default constructor */
	public FmatfTRptCnbvGuia() {
	}

	/** minimal constructor */
	public FmatfTRptCnbvGuia(Long idCnbvGuia) {
		this.idCnbvGuia = idCnbvGuia;
	}

	/** full constructor */
	public FmatfTRptCnbvGuia(Long idCnbvGuia, FmatfTCatCnbvMonedas fmatfTCatCnbvMonedas, FmatfTCatCnbvTipoSaldo fmatfTCatCnbvTipoSaldo, FmatfTCatCnbvReportes fmatfTCatCnbvReportes,
			FmatfTCatCnbvConceptos fmatfTCatCnbvConceptos, FmatfTCatCnbvTipoCartera fmatfTCatCnbvTipoCartera, String campo) {
		this.idCnbvGuia = idCnbvGuia;
		this.fmatfTCatCnbvMonedas = fmatfTCatCnbvMonedas;
		this.fmatfTCatCnbvTipoSaldo = fmatfTCatCnbvTipoSaldo;
		this.fmatfTCatCnbvReportes = fmatfTCatCnbvReportes;
		this.fmatfTCatCnbvConceptos = fmatfTCatCnbvConceptos;
		this.fmatfTCatCnbvTipoCartera = fmatfTCatCnbvTipoCartera;
		this.campo = campo;
	}

	// Property accessors

	public Long getIdCnbvGuia() {
		return this.idCnbvGuia;
	}

	public void setIdCnbvGuia(Long idCnbvGuia) {
		this.idCnbvGuia = idCnbvGuia;
	}

	public FmatfTCatCnbvMonedas getFmatfTCatCnbvMonedas() {
		return this.fmatfTCatCnbvMonedas;
	}

	public void setFmatfTCatCnbvMonedas(FmatfTCatCnbvMonedas fmatfTCatCnbvMonedas) {
		this.fmatfTCatCnbvMonedas = fmatfTCatCnbvMonedas;
	}

	public FmatfTCatCnbvTipoSaldo getFmatfTCatCnbvTipoSaldo() {
		return this.fmatfTCatCnbvTipoSaldo;
	}

	public void setFmatfTCatCnbvTipoSaldo(FmatfTCatCnbvTipoSaldo fmatfTCatCnbvTipoSaldo) {
		this.fmatfTCatCnbvTipoSaldo = fmatfTCatCnbvTipoSaldo;
	}

	public FmatfTCatCnbvReportes getFmatfTCatCnbvReportes() {
		return this.fmatfTCatCnbvReportes;
	}

	public void setFmatfTCatCnbvReportes(FmatfTCatCnbvReportes fmatfTCatCnbvReportes) {
		this.fmatfTCatCnbvReportes = fmatfTCatCnbvReportes;
	}

	public FmatfTCatCnbvConceptos getFmatfTCatCnbvConceptos() {
		return this.fmatfTCatCnbvConceptos;
	}

	public void setFmatfTCatCnbvConceptos(FmatfTCatCnbvConceptos fmatfTCatCnbvConceptos) {
		this.fmatfTCatCnbvConceptos = fmatfTCatCnbvConceptos;
	}

	public FmatfTCatCnbvTipoCartera getFmatfTCatCnbvTipoCartera() {
		return this.fmatfTCatCnbvTipoCartera;
	}

	public void setFmatfTCatCnbvTipoCartera(FmatfTCatCnbvTipoCartera fmatfTCatCnbvTipoCartera) {
		this.fmatfTCatCnbvTipoCartera = fmatfTCatCnbvTipoCartera;
	}

	public String getCampo() {
		return this.campo;
	}

	public void setCampo(String campo) {
		this.campo = campo;
	}

}