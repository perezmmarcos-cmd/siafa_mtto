package finanmadrid.dominio.credito;

import javax.validation.constraints.NotNull;



/**
 * 
 * @author AMARROQUIN
 *
 */
public class RptCobranzaBeanNvo implements java.io.Serializable {

	private static final long serialVersionUID = -1947007556203338978L;
	
	@NotNull
	private String contrato;	
	
	private Double sdoPrincipalInicial;
	private Double nuevasDisposciones;
	private Double cobroCapitalTot;
	private Double cobroPrincipal;
	private Double cobroComision;
	private Double capitalQuebranto;
	private Double sdoPrincipalCierre;
	private Double sdoInteresInicial;
	private Double interesDevengado;
	private Double interesCobrado;
	private Double interesQuebranto;
	private Double sdoInteresCierre;
	private Double sdoCarteraTotCierre;
	
	
//	private Double ajusteInteres;
//	private Double capAnticiMesAnt;
//	private Double capitalAnticipado;
//	private Double intAnticiMesAnt;
//	private Double interesAnticipado;
//	private Double capAntiMesAntPrinc;
//	private Double capAntiMesAntComApe;	
//	private Double incrementosCapital;
	
	
	
	
	private Double capitalVendido;
	private Double interesVendido;
	
	public RptCobranzaBeanNvo() {
		super();
	}

	public RptCobranzaBeanNvo(String contrato, Double sdoPrincipalInicial, Double cobroCapitalTot, Double cobroPrincipal, Double cobroComision, Double sdoPrincipalCierre, Double sdoInteresInicial,
			Double interesDevengado, Double interesCobrado, Double sdoInteresCierre, Double sdoCarteraTotCierre, Double ajusteInteres, Double capAnticiMesAnt, Double capitalAnticipado,
			Double intAnticiMesAnt, Double interesAnticipado, Double capAntiMesAntPrinc, Double capAntiMesAntComApe, Double incrementosCapital, Double capitalQuebranto, Double interesQuebranto,
			Double nuevasDisposciones, Double capitalVendido, Double interesVendido) {
		super();
		this.contrato = contrato;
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
//		this.ajusteInteres = ajusteInteres;
//		this.capAnticiMesAnt = capAnticiMesAnt;
//		this.capitalAnticipado = capitalAnticipado;
//		this.intAnticiMesAnt = intAnticiMesAnt;
//		this.interesAnticipado = interesAnticipado;
//		this.capAntiMesAntPrinc = capAntiMesAntPrinc;
//		this.capAntiMesAntComApe = capAntiMesAntComApe;
//		this.incrementosCapital = incrementosCapital;
		this.capitalQuebranto = capitalQuebranto;
		this.interesQuebranto = interesQuebranto;
		this.nuevasDisposciones = nuevasDisposciones;
		this.capitalVendido = capitalVendido;
		this.interesVendido = interesVendido;
	}



	public String getContrato() {
		return contrato;
	}

	public void setContrato(String contrato) {
		this.contrato = contrato;
	}

	public Double getSdoPrincipalInicial() {
		return sdoPrincipalInicial;
	}

	public void setSdoPrincipalInicial(Double sdoPrincipalInicial) {
		this.sdoPrincipalInicial = sdoPrincipalInicial;
	}

	public Double getCobroCapitalTot() {
		return cobroCapitalTot;
	}

	public void setCobroCapitalTot(Double cobroCapitalTot) {
		this.cobroCapitalTot = cobroCapitalTot;
	}

	public Double getCobroPrincipal() {
		return cobroPrincipal;
	}

	public void setCobroPrincipal(Double cobroPrincipal) {
		this.cobroPrincipal = cobroPrincipal;
	}

	public Double getCobroComision() {
		return cobroComision;
	}

	public void setCobroComision(Double cobroComision) {
		this.cobroComision = cobroComision;
	}

	public Double getSdoPrincipalCierre() {
		return sdoPrincipalCierre;
	}

	public void setSdoPrincipalCierre(Double sdoPrincipalCierre) {
		this.sdoPrincipalCierre = sdoPrincipalCierre;
	}

	public Double getSdoInteresInicial() {
		return sdoInteresInicial;
	}

	public void setSdoInteresInicial(Double sdoInteresInicial) {
		this.sdoInteresInicial = sdoInteresInicial;
	}

	public Double getInteresDevengado() {
		return interesDevengado;
	}

	public void setInteresDevengado(Double interesDevengado) {
		this.interesDevengado = interesDevengado;
	}

	public Double getInteresCobrado() {
		return interesCobrado;
	}

	public void setInteresCobrado(Double interesCobrado) {
		this.interesCobrado = interesCobrado;
	}

	public Double getSdoInteresCierre() {
		return sdoInteresCierre;
	}

	public void setSdoInteresCierre(Double sdoInteresCierre) {
		this.sdoInteresCierre = sdoInteresCierre;
	}

	public Double getSdoCarteraTotCierre() {
		return sdoCarteraTotCierre;
	}

	public void setSdoCarteraTotCierre(Double sdoCarteraTotCierre) {
		this.sdoCarteraTotCierre = sdoCarteraTotCierre;
	}
//
//	public Double getAjusteInteres() {
//		return ajusteInteres;
//	}
//
//	public void setAjusteInteres(Double ajusteInteres) {
//		this.ajusteInteres = ajusteInteres;
//	}
//
//	public Double getCapAnticiMesAnt() {
//		return capAnticiMesAnt;
//	}
//
//	public void setCapAnticiMesAnt(Double capAnticiMesAnt) {
//		this.capAnticiMesAnt = capAnticiMesAnt;
//	}
//
//	public Double getCapitalAnticipado() {
//		return capitalAnticipado;
//	}
//
//	public void setCapitalAnticipado(Double capitalAnticipado) {
//		this.capitalAnticipado = capitalAnticipado;
//	}
//
//	public Double getIntAnticiMesAnt() {
//		return intAnticiMesAnt;
//	}
//
//	public void setIntAnticiMesAnt(Double intAnticiMesAnt) {
//		this.intAnticiMesAnt = intAnticiMesAnt;
//	}
//
//	public Double getInteresAnticipado() {
//		return interesAnticipado;
//	}
//
//	public void setInteresAnticipado(Double interesAnticipado) {
//		this.interesAnticipado = interesAnticipado;
//	}
//
//	public Double getCapAntiMesAntPrinc() {
//		return capAntiMesAntPrinc;
//	}
//
//	public void setCapAntiMesAntPrinc(Double capAntiMesAntPrinc) {
//		this.capAntiMesAntPrinc = capAntiMesAntPrinc;
//	}
//
//	public Double getCapAntiMesAntComApe() {
//		return capAntiMesAntComApe;
//	}
//
//	public void setCapAntiMesAntComApe(Double capAntiMesAntComApe) {
//		this.capAntiMesAntComApe = capAntiMesAntComApe;
//	}
//
//	public Double getIncrementosCapital() {
//		return incrementosCapital;
//	}
//
//	public void setIncrementosCapital(Double incrementosCapital) {
//		this.incrementosCapital = incrementosCapital;
//	}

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