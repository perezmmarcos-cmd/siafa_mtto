package finanmadrid.persistencia.pojo;


public class MapeoCuentasSci implements java.io.Serializable {

	private static final long serialVersionUID = 8111619254677197514L;
	
	private Long idMapeoCuentasSci;
	private String descripcionConcepto;
	private CatMinimo catMinimo;
	private CatCuentasContables catCuentasContables;
	private FmatfTCatTiposCartera fmatfTCatTiposCartera;
	private FmatfTCatEstatusCartera fmatfTCatEstatusCartera;

	public MapeoCuentasSci() {

	}

	public MapeoCuentasSci(Long idMapeoCuentasSci, String descripcionConcepto, CatCuentasContables catCuentasContables, FmatfTCatTiposCartera fmatfTCatTiposCartera, FmatfTCatEstatusCartera fmatfTCatEstatusCartera) {
		super();
		this.idMapeoCuentasSci = idMapeoCuentasSci;
		this.descripcionConcepto = descripcionConcepto;
		this.catCuentasContables = catCuentasContables;
		this.fmatfTCatTiposCartera = fmatfTCatTiposCartera;
		this.fmatfTCatEstatusCartera = fmatfTCatEstatusCartera;
	}
	
	public MapeoCuentasSci(Long idMapeoCuentasSci, String descripcionConcepto, CatMinimo catMinimo, CatCuentasContables catCuentasContables, FmatfTCatTiposCartera fmatfTCatTiposCartera,
			FmatfTCatEstatusCartera fmatfTCatEstatusCartera) {
		super();
		this.idMapeoCuentasSci = idMapeoCuentasSci;
		this.descripcionConcepto = descripcionConcepto;
		this.catMinimo = catMinimo;
		this.catCuentasContables = catCuentasContables;
		this.fmatfTCatTiposCartera = fmatfTCatTiposCartera;
		this.fmatfTCatEstatusCartera = fmatfTCatEstatusCartera;
	}

	public Long getIdMapeoCuentasSci() {
		return idMapeoCuentasSci;
	}

	public void setIdMapeoCuentasSci(Long idMapeoCuentasSci) {
		this.idMapeoCuentasSci = idMapeoCuentasSci;
	}

	public String getDescripcionConcepto() {
		return descripcionConcepto;
	}

	public void setDescripcionConcepto(String descripcionConcepto) {
		this.descripcionConcepto = descripcionConcepto;
	}
	
	public CatMinimo getCatMinimo() {
		return catMinimo;
	}

	public void setCatMinimo(CatMinimo catMinimo) {
		this.catMinimo = catMinimo;
	}

	public CatCuentasContables getCatCuentasContables() {
		return catCuentasContables;
	}

	public void setCatCuentasContables(CatCuentasContables catCuentasContables) {
		this.catCuentasContables = catCuentasContables;
	}

	public FmatfTCatTiposCartera getFmatfTCatTiposCartera() {
		return fmatfTCatTiposCartera;
	}

	public void setFmatfTCatTiposCartera(FmatfTCatTiposCartera fmatfTCatTiposCartera) {
		this.fmatfTCatTiposCartera = fmatfTCatTiposCartera;
	}

	public FmatfTCatEstatusCartera getFmatfTCatEstatusCartera() {
		return fmatfTCatEstatusCartera;
	}

	public void setFmatfTCatEstatusCartera(FmatfTCatEstatusCartera fmatfTCatEstatusCartera) {
		this.fmatfTCatEstatusCartera = fmatfTCatEstatusCartera;
	}

}
