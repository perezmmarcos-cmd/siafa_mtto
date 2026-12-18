package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * 
 * @author MCHAVEZ
 *
 */
public class SqlReporte04670472 implements Serializable {

	
	/**
	 * 
	 */
	private static final long serialVersionUID = -3627568625181634336L;

	private Integer	numeroSecuencia;
	
	private Long reporte;
	
	private String idCreditoAsignado;
	
	private Long tipoBajaCredito;
	private Double saldoDelPrincipal;
	private Double saldoInsoluto;
	private Double montoTotalPagado;
	private Double montoReconocidoCastigos;
	private Double montoReconocidoCondonacion;
	private Double montoReconocidoQuita;
	private Double montoReconocidoBonificaciones;
	private Double montoReconocidoDescuentos;
	private Double montoValorBienRecibido;
	private Double reservasDerivadasCanceladas;
	private Double reservasAdicionalesCanceladas;

	public SqlReporte04670472() {
		super();
	}

	public SqlReporte04670472(Integer numeroSecuencia, Long reporte, String idCreditoAsignado, Long tipoBajaCredito, Double saldoDelPrincipal,
			Double saldoInsoluto, Double montoTotalPagado, Double montoReconocidoCastigos, Double montoReconocidoCondonacion,
			Double montoReconocidoQuita, Double montoReconocidoBonificaciones, Double montoReconocidoDescuentos, 
			Double montoValorBienRecibido, Double reservasDerivadasCanceladas, Double reservasAdicionalesCanceladas) {
		super();
		this.numeroSecuencia = numeroSecuencia;
		this.reporte = reporte;
		this.idCreditoAsignado = idCreditoAsignado;
		this.tipoBajaCredito = tipoBajaCredito;
		this.saldoDelPrincipal = saldoDelPrincipal;
		this.saldoInsoluto = saldoInsoluto;
		this.montoTotalPagado = montoTotalPagado;
		this.montoReconocidoCastigos = montoReconocidoCastigos;
		this.montoReconocidoCondonacion = montoReconocidoCondonacion;
		this.montoReconocidoQuita = montoReconocidoQuita;
		this.montoReconocidoBonificaciones = montoReconocidoBonificaciones;
		this.montoReconocidoDescuentos = montoReconocidoDescuentos;
		this.montoValorBienRecibido = montoValorBienRecibido;
		this.reservasDerivadasCanceladas = reservasDerivadasCanceladas;
		this.reservasAdicionalesCanceladas = reservasAdicionalesCanceladas;
	}

	public Integer getNumeroSecuencia() {
		return numeroSecuencia;
	}

	public void setNumeroSecuencia(Integer numeroSecuencia) {
		this.numeroSecuencia = numeroSecuencia;
	}

	public Long getReporte() {
		return reporte;
	}

	public void setReporte(Long reporte) {
		this.reporte = reporte;
	}

	public String getIdCreditoAsignado() {
		return idCreditoAsignado;
	}

	public void setIdCreditoAsignado(String idCreditoAsignado) {
		this.idCreditoAsignado = idCreditoAsignado;
	}

	public Long getTipoBajaCredito() {
		return tipoBajaCredito;
	}

	public void setTipoBajaCredito(Long tipoBajaCredito) {
		this.tipoBajaCredito = tipoBajaCredito;
	}

	public Double getSaldoDelPrincipal() {
		return saldoDelPrincipal;
	}

	public void setSaldoDelPrincipal(Double saldoDelPrincipal) {
		this.saldoDelPrincipal = saldoDelPrincipal;
	}

	public Double getSaldoInsoluto() {
		return saldoInsoluto;
	}

	public void setSaldoInsoluto(Double saldoInsoluto) {
		this.saldoInsoluto = saldoInsoluto;
	}

	public Double getMontoTotalPagado() {
		return montoTotalPagado;
	}

	public void setMontoTotalPagado(Double montoTotalPagado) {
		this.montoTotalPagado = montoTotalPagado;
	}

	public Double getMontoReconocidoCastigos() {
		return montoReconocidoCastigos;
	}

	public void setMontoReconocidoCastigos(Double montoReconocidoCastigos) {
		this.montoReconocidoCastigos = montoReconocidoCastigos;
	}

	public Double getMontoReconocidoCondonacion() {
		return montoReconocidoCondonacion;
	}

 void setMontoReconocidoCondonacion(Double montoReconocidoCondonacion) {
		this.montoReconocidoCondonacion = montoReconocidoCondonacion;
	}

	public Double getMontoReconocidoQuita() {
		return montoReconocidoQuita;
	}

	public void setMontoReconocidoQuita(Double montoReconocidoQuita) {
		this.montoReconocidoQuita = montoReconocidoQuita;
	}

	public Double getMontoReconocidoBonificaciones() {
		return montoReconocidoBonificaciones;
	}

	public void setMontoReconocidoBonificaciones(
			Double montoReconocidoBonificaciones) {
		this.montoReconocidoBonificaciones = montoReconocidoBonificaciones;
	}

	public Double getMontoReconocidoDescuentos() {
		return montoReconocidoDescuentos;
	}

	public void setMontoReconocidoDescuentos(Double montoReconocidoDescuentos) {
		this.montoReconocidoDescuentos = montoReconocidoDescuentos;
	}

	public Double getMontoValorBienRecibido() {
		return montoValorBienRecibido;
	}

	public void setMontoValorBienRecibido(Double montoValorBienRecibido) {
		this.montoValorBienRecibido = montoValorBienRecibido;
	}

	public Double getReservasDerivadasCanceladas() {
		return reservasDerivadasCanceladas;
	}

	public void setReservasDerivadasCanceladas(Double reservasDerivadasCanceladas) {
		this.reservasDerivadasCanceladas = reservasDerivadasCanceladas;
	}

	public Double getReservasAdicionalesCanceladas() {
		return reservasAdicionalesCanceladas;
	}

	public void setReservasAdicionalesCanceladas(
			Double reservasAdicionalesCanceladas) {
		this.reservasAdicionalesCanceladas = reservasAdicionalesCanceladas;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
}
