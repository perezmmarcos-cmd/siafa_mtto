package finanmadrid.comun.dominio.buroCredito.autenticacion.elementosRespuesta;

import java.io.Serializable;

public class ResumenCuentasVO implements Serializable {

	private static final long serialVersionUID = 2900026041646135029L;

	private String mop;
	private Integer numeroDeCuentasAbiertas = 0;
	private Integer limiteDeCuentasAbiertas = 0;
	private Integer maximoDeCuentasAbiertas = 0;
	private Integer saldoActualDeCuentasAbiertas = 0;
	private Integer montoDeCuentasAbiertas = 0;
	private Integer pagoARealizarDeCuentasAbiertas = 0;
	private Integer numeroDeCuentasCerradas = 0;
	private Integer limiteDeCuentasCerradas = 0;
	private Integer maximoDeCuentasCerradas = 0;
	private Integer saldoActualDeCuentasCerradas = 0;
	private Integer montoDeCuentasCerradas = 0;
	
	public ResumenCuentasVO() {
		super();
	}
	
	public ResumenCuentasVO(String mop) {
		super();
		this.mop = mop;
	}

	public ResumenCuentasVO(String mop, Integer numeroDeCuentasAbiertas, Integer limiteDeCuentasAbiertas, Integer maximoDeCuentasAbiertas, Integer saldoActualDeCuentasAbiertas,
			Integer montoDeCuentasAbiertas, Integer pagoARealizarDeCuentasAbiertas, Integer numeroDeCuentasCerradas, Integer limiteDeCuentasCerradas, Integer maximoDeCuentasCerradas,
			Integer saldoActualDeCuentasCerradas, Integer montoDeCuentasCerradas) {
		super();
		this.mop = mop;
		this.numeroDeCuentasAbiertas = numeroDeCuentasAbiertas;
		this.limiteDeCuentasAbiertas = limiteDeCuentasAbiertas;
		this.maximoDeCuentasAbiertas = maximoDeCuentasAbiertas;
		this.saldoActualDeCuentasAbiertas = saldoActualDeCuentasAbiertas;
		this.montoDeCuentasAbiertas = montoDeCuentasAbiertas;
		this.pagoARealizarDeCuentasAbiertas = pagoARealizarDeCuentasAbiertas;
		this.numeroDeCuentasCerradas = numeroDeCuentasCerradas;
		this.limiteDeCuentasCerradas = limiteDeCuentasCerradas;
		this.maximoDeCuentasCerradas = maximoDeCuentasCerradas;
		this.saldoActualDeCuentasCerradas = saldoActualDeCuentasCerradas;
		this.montoDeCuentasCerradas = montoDeCuentasCerradas;
	}
	
	
	public void addNumeroDeCuentasAbiertas(Integer incremento) {
		if (incremento ==  null){
			incremento = 0;
		}
		numeroDeCuentasAbiertas += incremento ;
	}
	public void addLimiteDeCuentasAbiertas(Integer incremento) {
		if (incremento ==  null){
			incremento = 0;
		}
		limiteDeCuentasAbiertas += incremento;
	}
	public void addMaximoDeCuentasAbiertas(Integer incremento) {
		if (incremento ==  null){
			incremento = 0;
		}
		maximoDeCuentasAbiertas += incremento;
	}
	public void addSaldoActualDeCuentasAbiertas(Integer incremento) {
		if (incremento ==  null){
			incremento = 0;
		}
		saldoActualDeCuentasAbiertas += incremento;
	}
	public void addMontoDeCuentasAbiertas(Integer incremento) {
		if (incremento ==  null){
			incremento = 0;
		}
		montoDeCuentasAbiertas += incremento;
	}
	public void addPagoARealizarDeCuentasAbiertas(Integer incremento) {
		if (incremento ==  null){
			incremento = 0;
		}
		pagoARealizarDeCuentasAbiertas += incremento;
	}
	
	public void addNumeroDeCuentasCerradas(Integer incremento) {
		if (incremento ==  null){
			incremento = 0;
		}
		numeroDeCuentasCerradas += incremento ;
	}
	public void addLimiteDeCuentasCerradas(Integer incremento) {
		if (incremento ==  null){
			incremento = 0;
		}
		limiteDeCuentasCerradas += incremento;
	}
	public void addMaximoDeCuentasCerradas(Integer incremento) {
		if (incremento ==  null){
			incremento = 0;
		}
		maximoDeCuentasCerradas += incremento;
	}
	public void addSaldoActualDeCuentasCerradas(Integer incremento) {
		if (incremento ==  null){
			incremento = 0;
		}
		saldoActualDeCuentasCerradas += incremento;
	}
	public void addMontoDeCuentasCerradas(Integer incremento) {
		if (incremento ==  null){
			incremento = 0;
		}
		montoDeCuentasCerradas += incremento;
	}	
	
	
	
	public String getMop() {
		return mop;
	}
	public void setMop(String mop) {
		this.mop = mop;
	}
	public Integer getNumeroDeCuentasAbiertas() {
		return numeroDeCuentasAbiertas;
	}
	public void setNumeroDeCuentasAbiertas(Integer numeroDeCuentasAbiertas) {
		this.numeroDeCuentasAbiertas = numeroDeCuentasAbiertas;
	}
	public Integer getLimiteDeCuentasAbiertas() {
		return limiteDeCuentasAbiertas;
	}
	public void setLimiteDeCuentasAbiertas(Integer limiteDeCuentasAbiertas) {
		this.limiteDeCuentasAbiertas = limiteDeCuentasAbiertas;
	}
	public Integer getMaximoDeCuentasAbiertas() {
		return maximoDeCuentasAbiertas;
	}
	public void setMaximoDeCuentasAbiertas(Integer maximoDeCuentasAbiertas) {
		this.maximoDeCuentasAbiertas = maximoDeCuentasAbiertas;
	}
	public Integer getSaldoActualDeCuentasAbiertas() {
		return saldoActualDeCuentasAbiertas;
	}
	public void setSaldoActualDeCuentasAbiertas(Integer saldoActualDeCuentasAbiertas) {
		this.saldoActualDeCuentasAbiertas = saldoActualDeCuentasAbiertas;
	}
	public Integer getMontoDeCuentasAbiertas() {
		return montoDeCuentasAbiertas;
	}
	public void setMontoDeCuentasAbiertas(Integer montoDeCuentasAbiertas) {
		this.montoDeCuentasAbiertas = montoDeCuentasAbiertas;
	}
	public Integer getPagoARealizarDeCuentasAbiertas() {
		return pagoARealizarDeCuentasAbiertas;
	}
	public void setPagoARealizarDeCuentasAbiertas(Integer pagoARealizarDeCuentasAbiertas) {
		this.pagoARealizarDeCuentasAbiertas = pagoARealizarDeCuentasAbiertas;
	}
	public Integer getNumeroDeCuentasCerradas() {
		return numeroDeCuentasCerradas;
	}
	public void setNumeroDeCuentasCerradas(Integer numeroDeCuentasCerradas) {
		this.numeroDeCuentasCerradas = numeroDeCuentasCerradas;
	}
	public Integer getLimiteDeCuentasCerradas() {
		return limiteDeCuentasCerradas;
	}
	public void setLimiteDeCuentasCerradas(Integer limiteDeCuentasCerradas) {
		this.limiteDeCuentasCerradas = limiteDeCuentasCerradas;
	}
	public Integer getMaximoDeCuentasCerradas() {
		return maximoDeCuentasCerradas;
	}
	public void setMaximoDeCuentasCerradas(Integer maximoDeCuentasCerradas) {
		this.maximoDeCuentasCerradas = maximoDeCuentasCerradas;
	}
	public Integer getSaldoActualDeCuentasCerradas() {
		return saldoActualDeCuentasCerradas;
	}
	public void setSaldoActualDeCuentasCerradas(Integer saldoActualDeCuentasCerradas) {
		this.saldoActualDeCuentasCerradas = saldoActualDeCuentasCerradas;
	}
	public Integer getMontoDeCuentasCerradas() {
		return montoDeCuentasCerradas;
	}
	public void setMontoDeCuentasCerradas(Integer montoDeCuentasCerradas) {
		this.montoDeCuentasCerradas = montoDeCuentasCerradas;
	}

}
