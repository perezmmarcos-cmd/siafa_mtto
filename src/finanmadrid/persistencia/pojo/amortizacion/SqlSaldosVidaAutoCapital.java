package finanmadrid.persistencia.pojo.amortizacion;

import java.io.Serializable;

public class SqlSaldosVidaAutoCapital implements Serializable {
	
	private Long idOper;
	private Double saldoCapitalAuto;
	private Double saldoCapitalVida;
	
	private Double saldoPrincipal;
	private Double saldoComisionApertura;
	private Double saldoComisionAperturaIva;
	
	
	public SqlSaldosVidaAutoCapital() {
		super();
	}


	public SqlSaldosVidaAutoCapital(Long idOper, Double saldoCapitalAuto, Double saldoCapitalVida,
			Double saldoPrincipal, Double saldoComisionApertura, Double saldoComisionAperturaIva) {
		super();
		this.idOper = idOper;
		this.saldoCapitalAuto = saldoCapitalAuto;
		this.saldoCapitalVida = saldoCapitalVida;
		this.saldoPrincipal = saldoPrincipal;
		this.saldoComisionApertura = saldoComisionApertura;
		this.saldoComisionAperturaIva = saldoComisionAperturaIva;
	}


	public Long getIdOper() {
		return idOper;
	}


	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}


	public Double getSaldoCapitalAuto() {
		return saldoCapitalAuto;
	}


	public void setSaldoCapitalAuto(Double saldoCapitalAuto) {
		this.saldoCapitalAuto = saldoCapitalAuto;
	}


	public Double getSaldoCapitalVida() {
		return saldoCapitalVida;
	}


	public void setSaldoCapitalVida(Double saldoCapitalVida) {
		this.saldoCapitalVida = saldoCapitalVida;
	}


	public Double getSaldoPrincipal() {
		return saldoPrincipal;
	}


	public void setSaldoPrincipal(Double saldoPrincipal) {
		this.saldoPrincipal = saldoPrincipal;
	}


	public Double getSaldoComisionApertura() {
		return saldoComisionApertura;
	}


	public void setSaldoComisionApertura(Double saldoComisionApertura) {
		this.saldoComisionApertura = saldoComisionApertura;
	}


	public Double getSaldoComisionAperturaIva() {
		return saldoComisionAperturaIva;
	}


	public void setSaldoComisionAperturaIva(Double saldoComisionAperturaIva) {
		this.saldoComisionAperturaIva = saldoComisionAperturaIva;
	}

		
}
