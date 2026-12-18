package finanmadrid.persistencia.pojo;

import java.io.Serializable;

import finanmadrid.beans.cobranza.RptCobrable;
import finanmadrid.beans.cobranza.RptCobrableSaldable;
import finanmadrid.beans.cobranza.RptPenaCobrable;

public class VwStatCobranzaCarte implements Serializable, RptCobrableSaldable, RptPenaCobrable, RptCobrable
{
	private static final long serialVersionUID = 1L;
	private Short idCartera;
	private Cartera cartera; 
	private Double saldo; //IMPORTE_DEUDA
	private Double cobroAmortizacion;
	private Double cobroInteres; 
	private Double cobroIva;
	private Double pena;
	private Double penaIva;
	private Double cobroPena;
	private Double cobroIvaPena;
	private Double saldoPena;

	public VwStatCobranzaCarte(Short idCartera, Cartera cartera, Double saldo,
			Double cobroAmortizacion, Double cobroInteres, Double cobroIva,
			Double pena, Double penaIva, Double cobroPena, Double cobroIvaPena,
			Double saldoPena) {
		super();
		this.idCartera = idCartera;
		this.cartera = cartera;
		this.saldo = saldo;
		this.cobroAmortizacion = cobroAmortizacion;
		this.cobroInteres = cobroInteres;
		this.cobroIva = cobroIva;
		this.pena = pena;
		this.penaIva = penaIva;
		this.cobroPena = cobroPena;
		this.cobroIvaPena = cobroIvaPena;
		this.saldoPena = saldoPena;
	}

	public VwStatCobranzaCarte() {
		super();
	}

	public Double getSaldo() {
		return saldo;
	}

	public void setSaldo(Double saldo) {
		this.saldo = saldo;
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

	public Double getPena() {
		return pena;
	}


	public void setPena(Double pena) {
		this.pena = pena;
	}


	public Double getPenaIva() {
		return penaIva;
	}


	public void setPenaIva(Double penaIva) {
		this.penaIva = penaIva;
	}


	public Double getCobroPena() {
		return cobroPena;
	}


	public void setCobroPena(Double cobroPena) {
		this.cobroPena = cobroPena;
	}


	public Double getCobroIvaPena() {
		return cobroIvaPena;
	}


	public void setCobroIvaPena(Double cobroIvaPena) {
		this.cobroIvaPena = cobroIvaPena;
	}


	public Double getSaldoPena() {
		return saldoPena;
	}


	public void setSaldoPena(Double saldoPena) {
		this.saldoPena = saldoPena;
	}

	public Cartera getCartera() {
		return cartera;
	}

	public void setCartera(Cartera cartera) {
		this.cartera = cartera;
	}

	public Short getIdCartera() {
		return idCartera;
	}

	public void setIdCartera(Short idCartera) {
		this.idCartera = idCartera;
	}
}
