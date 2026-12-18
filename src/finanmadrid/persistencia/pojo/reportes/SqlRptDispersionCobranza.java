package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * @author amarroqu
 * 
 */
@SuppressWarnings("serial")
public class SqlRptDispersionCobranza implements Serializable {

	private String propietario;
	private Long numeroContrato;
	private Double capitalExigible;
	private Double cobroCapitalExigible;
	private Double reduccionCapitalOrdinaria;
	private Double cobroCapitalAnticipado;
	private Double reduccionCapitalAntcipada;
	private Double interesExigible;
	private Double cobroInteresExigible;
	private Double cobroInteresAnticipado;
	private Double interesLiquidacionAnticipada;
	private Double ivaExigible;
	private Double cobroIvaExigible;
	private Double cobroIvaAnticipado;
	private Double ivaLiquidacionAnticipada;
	private Double interesesMoratorios;
	private Double cobPenalizacion;
	private Double ivaPorPagar;


	public SqlRptDispersionCobranza() {
		super();
	}


	public SqlRptDispersionCobranza(String propietario, Long numeroContrato, Double capitalExigible, Double cobroCapitalExigible, Double reduccionCapitalOrdinaria, Double cobroCapitalAnticipado,
			Double reduccionCapitalAntcipada, Double interesExigible, Double cobroInteresExigible, Double cobroInteresAnticipado, Double interesLiquidacionAnticipada, Double ivaExigible,
			Double cobroIvaExigible, Double cobroIvaAnticipado, Double ivaLiquidacionAntcipada, Double interesesMoratorios, Double cobPenalizacion, Double ivaPorPagar) {
		super();
		this.propietario = propietario;
		this.numeroContrato = numeroContrato;
		this.capitalExigible = capitalExigible;
		this.cobroCapitalExigible = cobroCapitalExigible;
		this.reduccionCapitalOrdinaria = reduccionCapitalOrdinaria;
		this.cobroCapitalAnticipado = cobroCapitalAnticipado;
		this.reduccionCapitalAntcipada = reduccionCapitalAntcipada;
		this.interesExigible = interesExigible;
		this.cobroInteresExigible = cobroInteresExigible;
		this.cobroInteresAnticipado = cobroInteresAnticipado;
		this.interesLiquidacionAnticipada = interesLiquidacionAnticipada;
		this.ivaExigible = ivaExigible;
		this.cobroIvaExigible = cobroIvaExigible;
		this.cobroIvaAnticipado = cobroIvaAnticipado;
		this.ivaLiquidacionAnticipada = ivaLiquidacionAntcipada;
		this.interesesMoratorios = interesesMoratorios;
		this.cobPenalizacion = cobPenalizacion;
		this.ivaPorPagar = ivaPorPagar;
	}


	public String getPropietario() {
		return propietario;
	}


	public void setPropietario(String propietario) {
		this.propietario = propietario;
	}


	public Long getNumeroContrato() {
		return numeroContrato;
	}


	public void setNumeroContrato(Long numeroContrato) {
		this.numeroContrato = numeroContrato;
	}


	public Double getCapitalExigible() {
		return capitalExigible;
	}


	public void setCapitalExigible(Double capitalExigible) {
		this.capitalExigible = capitalExigible;
	}


	public Double getCobroCapitalExigible() {
		return cobroCapitalExigible;
	}


	public void setCobroCapitalExigible(Double cobroCapitalExigible) {
		this.cobroCapitalExigible = cobroCapitalExigible;
	}


	public Double getReduccionCapitalOrdinaria() {
		return reduccionCapitalOrdinaria;
	}


	public void setReduccionCapitalOrdinaria(Double reduccionCapitalOrdinaria) {
		this.reduccionCapitalOrdinaria = reduccionCapitalOrdinaria;
	}


	public Double getCobroCapitalAnticipado() {
		return cobroCapitalAnticipado;
	}


	public void setCobroCapitalAnticipado(Double cobroCapitalAnticipado) {
		this.cobroCapitalAnticipado = cobroCapitalAnticipado;
	}


	public Double getReduccionCapitalAntcipada() {
		return reduccionCapitalAntcipada;
	}


	public void setReduccionCapitalAntcipada(Double reduccionCapitalAntcipada) {
		this.reduccionCapitalAntcipada = reduccionCapitalAntcipada;
	}


	public Double getInteresExigible() {
		return interesExigible;
	}


	public void setInteresExigible(Double interesExigible) {
		this.interesExigible = interesExigible;
	}


	public Double getCobroInteresExigible() {
		return cobroInteresExigible;
	}


	public void setCobroInteresExigible(Double cobroInteresExigible) {
		this.cobroInteresExigible = cobroInteresExigible;
	}


	public Double getCobroInteresAnticipado() {
		return cobroInteresAnticipado;
	}


	public void setCobroInteresAnticipado(Double cobroInteresAnticipado) {
		this.cobroInteresAnticipado = cobroInteresAnticipado;
	}


	public Double getInteresLiquidacionAnticipada() {
		return interesLiquidacionAnticipada;
	}


	public void setInteresLiquidacionAnticipada(Double interesLiquidacionAnticipada) {
		this.interesLiquidacionAnticipada = interesLiquidacionAnticipada;
	}


	public Double getIvaExigible() {
		return ivaExigible;
	}


	public void setIvaExigible(Double ivaExigible) {
		this.ivaExigible = ivaExigible;
	}


	public Double getCobroIvaExigible() {
		return cobroIvaExigible;
	}


	public void setCobroIvaExigible(Double cobroIvaExigible) {
		this.cobroIvaExigible = cobroIvaExigible;
	}


	public Double getCobroIvaAnticipado() {
		return cobroIvaAnticipado;
	}


	public void setCobroIvaAnticipado(Double cobroIvaAnticipado) {
		this.cobroIvaAnticipado = cobroIvaAnticipado;
	}


	public Double getIvaLiquidacionAnticipada() {
		return ivaLiquidacionAnticipada;
	}


	public void setIvaLiquidacionAnticipada(Double ivaLiquidacionAnticipada) {
		this.ivaLiquidacionAnticipada = ivaLiquidacionAnticipada;
	}


	public Double getInteresesMoratorios() {
		return interesesMoratorios;
	}


	public void setInteresesMoratorios(Double interesesMoratorios) {
		this.interesesMoratorios = interesesMoratorios;
	}


	public Double getCobPenalizacion() {
		return cobPenalizacion;
	}


	public void setCobPenalizacion(Double cobPenalizacion) {
		this.cobPenalizacion = cobPenalizacion;
	}


	public Double getIvaPorPagar() {
		return ivaPorPagar;
	}


	public void setIvaPorPagar(Double ivaPorPagar) {
		this.ivaPorPagar = ivaPorPagar;
	}

}
