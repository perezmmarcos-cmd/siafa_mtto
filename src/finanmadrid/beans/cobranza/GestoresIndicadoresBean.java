package finanmadrid.beans.cobranza;

import java.io.Serializable;

public class GestoresIndicadoresBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -126305240291417490L;

	private String usuario;
	private String nombre;
	private Long totalLlamadas;
	private Long totalLlamadasTel;
	private Long bkt;
	private Long promisesTaken;
	private Double promisesTakenMonto;
	private Long promisesReceived;
	private Double montoReceived;
	private String pctPromCumpCuentas;
	private String pctPromCumpMonto;
	private Long cuentasBroken;
	private Long llamadaEntrada;
	private Long trabajo;
	private Long celular;
	private Long casa;
	private Long referencia;
	private Long otro;
	private Long aclaracion;
	private Long cuelgan;
	private Long ilocalizable;
	private Long mensajeBuzon;
	private Long mensajeFamiliar;
	private Long mensajeTercero;
	private Long negativaDePago;
	private Long noContesta;
	private Long promesaDePago;
	private Long seguimientoMensaje;
	private Long seguimientoPromesa;
	private Long yaPago;
	
	public String getUsuario() {
		return usuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public Long getTotalLlamadas() {
		return totalLlamadas;
	}
	public void setTotalLlamadas(Long totalLlamadas) {
		this.totalLlamadas = totalLlamadas;
	}
	public Long getTotalLlamadasTel() {
		return totalLlamadasTel;
	}
	public void setTotalLlamadasTel(Long totalLlamadasTel) {
		this.totalLlamadasTel = totalLlamadasTel;
	}
	public Long getBkt() {
		return bkt;
	}
	public void setBkt(Long bkt) {
		this.bkt = bkt;
	}
	public Long getPromisesTaken() {
		return promisesTaken;
	}
	public void setPromisesTaken(Long promisesTaken) {
		this.promisesTaken = promisesTaken;
	}
	public Double getPromisesTakenMonto() {
		return promisesTakenMonto;
	}
	public void setPromisesTakenMonto(Double promisesTakenMonto) {
		this.promisesTakenMonto = promisesTakenMonto;
	}
	public Long getPromisesReceived() {
		return promisesReceived;
	}
	public void setPromisesReceived(Long promisesReceived) {
		this.promisesReceived = promisesReceived;
	}
	public Double getMontoReceived() {
		return montoReceived;
	}
	public void setMontoReceived(Double montoReceived) {
		this.montoReceived = montoReceived;
	}
	public String getPctPromCumpCuentas() {
		return pctPromCumpCuentas;
	}
	public void setPctPromCumpCuentas(String pctPromCumpCuentas) {
		this.pctPromCumpCuentas = pctPromCumpCuentas;
	}
	public String getPctPromCumpMonto() {
		return pctPromCumpMonto;
	}
	public void setPctPromCumpMonto(String pctPromCumpMonto) {
		this.pctPromCumpMonto = pctPromCumpMonto;
	}
	public Long getCuentasBroken() {
		return cuentasBroken;
	}
	public void setCuentasBroken(Long cuentasBroken) {
		this.cuentasBroken = cuentasBroken;
	}
	public Long getLlamadaEntrada() {
		return llamadaEntrada;
	}
	public void setLlamadaEntrada(Long llamadaEntrada) {
		this.llamadaEntrada = llamadaEntrada;
	}
	public Long getTrabajo() {
		return trabajo;
	}
	public void setTrabajo(Long trabajo) {
		this.trabajo = trabajo;
	}
	public Long getCelular() {
		return celular;
	}
	public void setCelular(Long celular) {
		this.celular = celular;
	}
	public Long getCasa() {
		return casa;
	}
	public void setCasa(Long casa) {
		this.casa = casa;
	}
	public Long getReferencia() {
		return referencia;
	}
	public void setReferencia(Long referencia) {
		this.referencia = referencia;
	}
	public Long getOtro() {
		return otro;
	}
	public void setOtro(Long otro) {
		this.otro = otro;
	}
	public Long getAclaracion() {
		return aclaracion;
	}
	public void setAclaracion(Long aclaracion) {
		this.aclaracion = aclaracion;
	}
	public Long getCuelgan() {
		return cuelgan;
	}
	public void setCuelgan(Long cuelgan) {
		this.cuelgan = cuelgan;
	}
	public Long getIlocalizable() {
		return ilocalizable;
	}
	public void setIlocalizable(Long ilocalizable) {
		this.ilocalizable = ilocalizable;
	}
	public Long getMensajeBuzon() {
		return mensajeBuzon;
	}
	public void setMensajeBuzon(Long mensajeBuzon) {
		this.mensajeBuzon = mensajeBuzon;
	}
	public Long getMensajeFamiliar() {
		return mensajeFamiliar;
	}
	public void setMensajeFamiliar(Long mensajeFamiliar) {
		this.mensajeFamiliar = mensajeFamiliar;
	}
	public Long getMensajeTercero() {
		return mensajeTercero;
	}
	public void setMensajeTercero(Long mensajeTercero) {
		this.mensajeTercero = mensajeTercero;
	}
	public Long getNegativaDePago() {
		return negativaDePago;
	}
	public void setNegativaDePago(Long negativaDePago) {
		this.negativaDePago = negativaDePago;
	}
	public Long getNoContesta() {
		return noContesta;
	}
	public void setNoContesta(Long noContesta) {
		this.noContesta = noContesta;
	}
	public Long getPromesaDePago() {
		return promesaDePago;
	}
	public void setPromesaDePago(Long promesaDePago) {
		this.promesaDePago = promesaDePago;
	}
	public Long getSeguimientoMensaje() {
		return seguimientoMensaje;
	}
	public void setSeguimientoMensaje(Long seguimientoMensaje) {
		this.seguimientoMensaje = seguimientoMensaje;
	}
	public Long getSeguimientoPromesa() {
		return seguimientoPromesa;
	}
	public void setSeguimientoPromesa(Long seguimientoPromesa) {
		this.seguimientoPromesa = seguimientoPromesa;
	}
	public Long getYaPago() {
		return yaPago;
	}
	public void setYaPago(Long yaPago) {
		this.yaPago = yaPago;
	}
	
}
