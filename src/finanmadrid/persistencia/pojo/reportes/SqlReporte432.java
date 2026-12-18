package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * 
 * @author MCHAVEZ
 * @since 17/05/2024
 *
 */
public class SqlReporte432 implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 4198304829594373521L;
	
	private Integer	numeroSecuencia;		
	private Long   reporte;
	private String idCreditoAsignado;	
	private String nombreAcreditado;
	private String rfcAcreditado;
	private String idCreditoCnbv;
	private Long   tipoBajaCredito;
	private Long   otroTipoBajaCredito;
	private Double  saldoInsoluto;
	private Double  montoTotalPagado;
	private Double  montoReconocidoCond;
	private Double  montoReconocidoQuitas;
	private Double  montoReconocidoCastigo;
	private Double  montoBonificado;
	private Double  montoReconocidoDescuento;
	private Double  montoReconocidoDacion;
	
	public SqlReporte432() {
		super();
	}

	public SqlReporte432(Integer numeroSecuencia, Long reporte, String idCreditoAsignado, String nombreAcreditado, String rfcAcreditado, 
			String idCreditoCnbv, Long tipoBajaCredito, Long otroTipoBajaCredito, Double saldoInsoluto, Double montoTotalPagado, 
			Double montoReconocidoCond, Double montoReconocidoQuitas, Double montoReconocidoCastigo, Double montoBonificado, 
			Double montoReconocidoDescuento, Double montoReconocidoDacion) {
		super();
		this.numeroSecuencia = numeroSecuencia;
		this.reporte = reporte;
		this.idCreditoAsignado = idCreditoAsignado;
		this.nombreAcreditado = nombreAcreditado;
		this.rfcAcreditado = rfcAcreditado;
		this.idCreditoCnbv = idCreditoCnbv;
		this.tipoBajaCredito = tipoBajaCredito;
		this.otroTipoBajaCredito = otroTipoBajaCredito;
		this.saldoInsoluto = saldoInsoluto;
		this.montoTotalPagado = montoTotalPagado;
		this.montoReconocidoCond = montoReconocidoCond;
		this.montoReconocidoQuitas = montoReconocidoQuitas;
		this.montoReconocidoCastigo = montoReconocidoCastigo;
		this.montoBonificado = montoBonificado;
		this.montoReconocidoDescuento = montoReconocidoDescuento;
		this.montoReconocidoDacion = montoReconocidoDacion
				;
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

	public String getNombreAcreditado() {
		return nombreAcreditado;
	}

	public void setNombreAcreditado(String nombreAcreditado) {
		this.nombreAcreditado = nombreAcreditado;
	}

	public String getRfcAcreditado() {
		return rfcAcreditado;
	}

	public void setRfcAcreditado(String rfcAcreditado) {
		this.rfcAcreditado = rfcAcreditado;
	}

	public String getIdCreditoCnbv() {
		return idCreditoCnbv;
	}

	public void setIdCreditoCnbv(String idCreditoCnbv) {
		this.idCreditoCnbv = idCreditoCnbv;
	}

	public Long getTipoBajaCredito() {
		return tipoBajaCredito;
	}

	public void setTipoBajaCredito(Long tipoBajaCredito) {
		this.tipoBajaCredito = tipoBajaCredito;
	}

	public Long getOtroTipoBajaCredito() {
		return otroTipoBajaCredito;
	}

	public void setOtroTipoBajaCredito(Long otroTipoBajaCredito) {
		this.otroTipoBajaCredito = otroTipoBajaCredito;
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

	public Double getMontoReconocidoCond() {
		return montoReconocidoCond;
	}

	public void setMontoReconocidoCond(Double montoReconocidoCond) {
		this.montoReconocidoCond = montoReconocidoCond;
	}

	public Double getMontoReconocidoQuitas() {
		return montoReconocidoQuitas;
	}

	public void setMontoReconocidoQuitas(Double montoReconocidoQuitas) {
		this.montoReconocidoQuitas = montoReconocidoQuitas;
	}

	public Double getMontoReconocidoCastigo() {
		return montoReconocidoCastigo;
	}

	public void setMontoReconocidoCastigo(Double montoReconocidoCastigo) {
		this.montoReconocidoCastigo = montoReconocidoCastigo;
	}

	public Double getMontoBonificado() {
		return montoBonificado;
	}

	public void setMontoBonificado(Double montoBonificado) {
		this.montoBonificado = montoBonificado;
	}

	public Double getMontoReconocidoDescuento() {
		return montoReconocidoDescuento;
	}

	public void setMontoReconocidoDescuento(Double montoReconocidoDescuento) {
		this.montoReconocidoDescuento = montoReconocidoDescuento;
	}

	public Double getMontoReconocidoDacion() {
		return montoReconocidoDacion;
	}

	public void setMontoReconocidoDacion(Double montoReconocidoDacion) {
		this.montoReconocidoDacion = montoReconocidoDacion;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	
}