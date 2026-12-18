package finanmadrid.persistencia.pojo;

import java.util.Date;

/**
 * FmatfTRptCobranza entity. @author MyEclipse Persistence Tools
 */

public class FmatfTRptCobranza implements java.io.Serializable {

	private static final long serialVersionUID = -2685028992544920431L;
	
	private Long idReporte;
	private CatUsuarios catUsuarios;
	private CatPeriodosContables catPeriodosContables;
	private Operaciones operaciones;
	private FmatfTCatPropietario fmatfTCatPropietario;
	private Byte idEstatusCartera;
	private Short version;
	private Double sdoPrincipalInicial;
	private Double cobroCapitalTot;
	private Double cobroPrincipal;
	private Double cobroComision;
	private Double sdoPrincipalCierre;
	private Double sdoInteresInicial;
	private Double interesDevengado;
	private Double interesCobrado;
	private Double sdoInteresCierre;
	private Double sdoCarteraTotCierre;
	private Double ajusteInteres;
	private Date fechaCreacion;
	private Double capAnticiMesAnt;
	private Double capitalAnticipado;
	private Double intAnticiMesAnt;
	private Double interesAnticipado;
	private Double capAntiMesAntPrinc;
	private Double capAntiMesAntComApe;
	
	private Double incrementosCapital;
	private Double capitalQuebranto;
	private Double interesQuebranto;
	
	private Double nuevasDisposciones;
	private Double capitalVendido;
	private Double interesVendido;
	
	// Constructors

	/** default constructor */
	public FmatfTRptCobranza() {
	}

	/** minimal constructor */
	public FmatfTRptCobranza(Long idReporte, CatUsuarios catUsuarios, CatPeriodosContables catPeriodosContables, Operaciones operaciones, FmatfTCatPropietario fmatfTCatPropietario, Date fechaCreacion) {
		this.idReporte = idReporte;
		this.catUsuarios = catUsuarios;
		this.catPeriodosContables = catPeriodosContables;
		this.operaciones = operaciones;
		this.fmatfTCatPropietario = fmatfTCatPropietario;
		this.fechaCreacion = fechaCreacion;
	}

	
	public FmatfTRptCobranza(Long idReporte, CatUsuarios catUsuarios, CatPeriodosContables catPeriodosContables, Operaciones operaciones, FmatfTCatPropietario fmatfTCatPropietario,
			Byte idEstatusCartera, Short version, Double sdoPrincipalInicial, Double cobroCapitalTot, Double cobroPrincipal, Double cobroComision, Double sdoPrincipalCierre, Double sdoInteresInicial,
			Double interesDevengado, Double interesCobrado, Double sdoInteresCierre, Double sdoCarteraTotCierre, Double ajusteInteres, Date fechaCreacion) {
		this.idReporte = idReporte;
		this.catUsuarios = catUsuarios;
		this.catPeriodosContables = catPeriodosContables;
		this.operaciones = operaciones;
		this.fmatfTCatPropietario = fmatfTCatPropietario;
		this.idEstatusCartera = idEstatusCartera;
		this.version = version;
		this.sdoPrincipalInicial = sdoPrincipalInicial;
		this.cobroCapitalTot = cobroCapitalTot;
		this.cobroPrincipal = cobroPrincipal;
		this.cobroComision = cobroComision;
		this.sdoPrincipalCierre = sdoPrincipalCierre;
		this.sdoInteresInicial = sdoInteresInicial;
		this.interesDevengado = interesDevengado;
		this.interesCobrado = interesCobrado;
		this.sdoInteresCierre = sdoInteresCierre;
		this.sdoCarteraTotCierre = sdoCarteraTotCierre;
		this.ajusteInteres = ajusteInteres;
		this.fechaCreacion = fechaCreacion;
	}

	/** full constructor */
	public FmatfTRptCobranza(Long idReporte, CatUsuarios catUsuarios, CatPeriodosContables catPeriodosContables, Operaciones operaciones, FmatfTCatPropietario fmatfTCatPropietario,
			Byte idEstatusCartera, Short version, Double sdoPrincipalInicial, Double cobroCapitalTot, Double cobroPrincipal, Double cobroComision, Double sdoPrincipalCierre, Double sdoInteresInicial,
			Double interesDevengado, Double interesCobrado, Double sdoInteresCierre, Double sdoCarteraTotCierre, Double ajusteInteres, Date fechaCreacion, Double capAnticiMesAnt,
			Double capitalAnticipado, Double intAnticiMesAnt, Double interesAnticipado, Double capAntiMesAntPrinc, Double capAntiMesAntComApe, Double incrementosCapital, Double capitalQuebranto,
			Double interesQuebranto, Double nuevasDisposciones, Double capitalVendido, Double interesVendido) {
		super();
		this.idReporte = idReporte;
		this.catUsuarios = catUsuarios;
		this.catPeriodosContables = catPeriodosContables;
		this.operaciones = operaciones;
		this.fmatfTCatPropietario = fmatfTCatPropietario;
		this.idEstatusCartera = idEstatusCartera;
		this.version = version;
		this.sdoPrincipalInicial = sdoPrincipalInicial;
		this.cobroCapitalTot = cobroCapitalTot;
		this.cobroPrincipal = cobroPrincipal;
		this.cobroComision = cobroComision;
		this.sdoPrincipalCierre = sdoPrincipalCierre;
		this.sdoInteresInicial = sdoInteresInicial;
		this.interesDevengado = interesDevengado;
		this.interesCobrado = interesCobrado;
		this.sdoInteresCierre = sdoInteresCierre;
		this.sdoCarteraTotCierre = sdoCarteraTotCierre;
		this.ajusteInteres = ajusteInteres;
		this.fechaCreacion = fechaCreacion;
		this.capAnticiMesAnt = capAnticiMesAnt;
		this.capitalAnticipado = capitalAnticipado;
		this.intAnticiMesAnt = intAnticiMesAnt;
		this.interesAnticipado = interesAnticipado;
		this.capAntiMesAntPrinc = capAntiMesAntPrinc;
		this.capAntiMesAntComApe = capAntiMesAntComApe;
		this.incrementosCapital = incrementosCapital;
		this.capitalQuebranto = capitalQuebranto;
		this.interesQuebranto = interesQuebranto;
		this.nuevasDisposciones = nuevasDisposciones;
		this.capitalVendido = capitalVendido;
		this.interesVendido = interesVendido;
	}

	public Long getIdReporte() {
		return this.idReporte;
	}
	
	public void setIdReporte(Long idReporte) {
		this.idReporte = idReporte;
	}

	public CatUsuarios getCatUsuarios() {
		return this.catUsuarios;
	}

	public void setCatUsuarios(CatUsuarios catUsuarios) {
		this.catUsuarios = catUsuarios;
	}

	public CatPeriodosContables getCatPeriodosContables() {
		return this.catPeriodosContables;
	}

	public void setCatPeriodosContables(CatPeriodosContables catPeriodosContables) {
		this.catPeriodosContables = catPeriodosContables;
	}

	public Operaciones getOperaciones() {
		return this.operaciones;
	}

	public void setOperaciones(Operaciones operaciones) {
		this.operaciones = operaciones;
	}

	public FmatfTCatPropietario getFmatfTCatPropietario() {
		return this.fmatfTCatPropietario;
	}

	public void setFmatfTCatPropietario(FmatfTCatPropietario fmatfTCatPropietario) {
		this.fmatfTCatPropietario = fmatfTCatPropietario;
	}

	public Byte getIdEstatusCartera() {
		return this.idEstatusCartera;
	}

	public void setIdEstatusCartera(Byte idEstatusCartera) {
		this.idEstatusCartera = idEstatusCartera;
	}

	public Short getVersion() {
		return this.version;
	}

	public void setVersion(Short version) {
		this.version = version;
	}

	public Double getSdoPrincipalInicial() {
		return this.sdoPrincipalInicial;
	}

	public void setSdoPrincipalInicial(Double sdoPrincipalInicial) {
		this.sdoPrincipalInicial = sdoPrincipalInicial;
	}

	public Double getCobroCapitalTot() {
		return this.cobroCapitalTot;
	}

	public void setCobroCapitalTot(Double cobroCapitalTot) {
		this.cobroCapitalTot = cobroCapitalTot;
	}

	public Double getCobroPrincipal() {
		return this.cobroPrincipal;
	}

	public void setCobroPrincipal(Double cobroPrincipal) {
		this.cobroPrincipal = cobroPrincipal;
	}

	public Double getCobroComision() {
		return this.cobroComision;
	}

	public void setCobroComision(Double cobroComision) {
		this.cobroComision = cobroComision;
	}

	public Double getSdoPrincipalCierre() {
		return this.sdoPrincipalCierre;
	}

	public void setSdoPrincipalCierre(Double sdoPrincipalCierre) {
		this.sdoPrincipalCierre = sdoPrincipalCierre;
	}

	public Double getSdoInteresInicial() {
		return this.sdoInteresInicial;
	}

	public void setSdoInteresInicial(Double sdoInteresInicial) {
		this.sdoInteresInicial = sdoInteresInicial;
	}

	public Double getInteresDevengado() {
		return this.interesDevengado;
	}

	public void setInteresDevengado(Double interesDevengado) {
		this.interesDevengado = interesDevengado;
	}

	public Double getInteresCobrado() {
		return this.interesCobrado;
	}

	public void setInteresCobrado(Double interesCobrado) {
		this.interesCobrado = interesCobrado;
	}

	public Double getSdoInteresCierre() {
		return this.sdoInteresCierre;
	}

	public void setSdoInteresCierre(Double sdoInteresCierre) {
		this.sdoInteresCierre = sdoInteresCierre;
	}

	public Double getSdoCarteraTotCierre() {
		return this.sdoCarteraTotCierre;
	}

	public void setSdoCarteraTotCierre(Double sdoCarteraTotCierre) {
		this.sdoCarteraTotCierre = sdoCarteraTotCierre;
	}

	public Double getAjusteInteres() {
		return this.ajusteInteres;
	}

	public void setAjusteInteres(Double ajusteInteres) {
		this.ajusteInteres = ajusteInteres;
	}

	public Date getFechaCreacion() {
		return this.fechaCreacion;
	}

	public void setFechaCreacion(Date fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	public Double getCapAnticiMesAnt() {
		return capAnticiMesAnt;
	}

	public void setCapAnticiMesAnt(Double capAnticiMesAnt) {
		this.capAnticiMesAnt = capAnticiMesAnt;
	}

	public Double getCapitalAnticipado() {
		return capitalAnticipado;
	}

	public void setCapitalAnticipado(Double capitalAnticipado) {
		this.capitalAnticipado = capitalAnticipado;
	}

	public Double getIntAnticiMesAnt() {
		return intAnticiMesAnt;
	}

	public void setIntAnticiMesAnt(Double intAnticiMesAnt) {
		this.intAnticiMesAnt = intAnticiMesAnt;
	}

	public Double getInteresAnticipado() {
		return interesAnticipado;
	}

	public void setInteresAnticipado(Double interesAnticipado) {
		this.interesAnticipado = interesAnticipado;
	}

	public Double getCapAntiMesAntPrinc() {
		return capAntiMesAntPrinc;
	}

	public void setCapAntiMesAntPrinc(Double capAntiMesAntPrinc) {
		this.capAntiMesAntPrinc = capAntiMesAntPrinc;
	}

	public Double getCapAntiMesAntComApe() {
		return capAntiMesAntComApe;
	}

	public void setCapAntiMesAntComApe(Double capAntiMesAntComApe) {
		this.capAntiMesAntComApe = capAntiMesAntComApe;
	}

	public Double getIncrementosCapital() {
		return incrementosCapital;
	}

	public void setIncrementosCapital(Double incrementosCapital) {
		this.incrementosCapital = incrementosCapital;
	}

	public Double getCapitalQuebranto() {
		return capitalQuebranto;
	}

	public void setCapitalQuebranto(Double capitalQuebranto) {
		this.capitalQuebranto = capitalQuebranto;
	}

	public Double getInteresQuebranto() {
		return interesQuebranto;
	}

	public void setInteresQuebranto(Double interesQuebranto) {
		this.interesQuebranto = interesQuebranto;
	}

	public Double getNuevasDisposciones() {
		return nuevasDisposciones;
	}

	public void setNuevasDisposciones(Double nuevasDisposciones) {
		this.nuevasDisposciones = nuevasDisposciones;
	}

	public Double getCapitalVendido() {
		return capitalVendido;
	}

	public void setCapitalVendido(Double capitalVendido) {
		this.capitalVendido = capitalVendido;
	}

	public Double getInteresVendido() {
		return interesVendido;
	}

	public void setInteresVendido(Double interesVendido) {
		this.interesVendido = interesVendido;
	}

}