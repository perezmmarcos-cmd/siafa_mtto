package finanmadrid.persistencia.pojo.reportes.eprc;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

import org.hibernate.annotations.Immutable;

/**
 * @author MCHAVEZ
 * @since 21/07/2025
 * 
 */
@SuppressWarnings("serial")
@Entity
@Immutable
public class SqlEPRCHistoricos implements Serializable {

	private Long idOper;
	
	private Double t4Exigible;
	private Double t4ExigibleMasPendiente;
	private Double t4Pago;
	private Double t4VolPago;
	private Double t4Pendiente;

	private Double t3Exigible;
	private Double t3ExigibleMasPendiente;
	private Double t3Pago;
	private Double t3VolPago;
	private Double t3Pendiente;

	private Double t2Exigible;
	private Double t2ExigibleMasPendiente;
	private Double t2Pago;
	private Double t2VolPago;
	private Double t2Pendiente;

	private Double t1Exigible;
	private Double t1ExigibleMasPendiente;
	private Double t1Pago;
	private Double t1VolPago;
	private Double t1Pendiente;

	private Double t0Exigible;
	private Double t0ExigibleMasPendiente;
	private Double t0Pago;
	private Double t0VolPago;
	private Double t0Pendiente;
	
	public SqlEPRCHistoricos() {
		super();
	}

	public SqlEPRCHistoricos(Long idOper, Double t4Exigible, Double t4ExigibleMasPendiente, Double t4Pago, Double t4VolPago, Double t4Pendiente, Double t3Exigible,
			Double t3ExigibleMasPendiente, Double t3Pago, Double t3VolPago, Double t3Pendiente, Double t2Exigible, Double t2ExigibleMasPendiente, Double t2Pago, Double t2VolPago, Double t2Pendiente,
			Double t1Exigible, Double t1ExigibleMasPendiente, Double t1Pago, Double t1VolPago, Double t1Pendiente, Double t0Exigible, Double t0ExigibleMasPendiente, Double t0Pago, Double t0VolPago,
			Double t0Pendiente) {
		super();
		this.idOper = idOper;
		this.t4Exigible = t4Exigible;
		this.t4ExigibleMasPendiente = t4ExigibleMasPendiente;
		this.t4Pago = t4Pago;
		this.t4VolPago = t4VolPago;
		this.t4Pendiente = t4Pendiente;
		this.t3Exigible = t3Exigible;
		this.t3ExigibleMasPendiente = t3ExigibleMasPendiente;
		this.t3Pago = t3Pago;
		this.t3VolPago = t3VolPago;
		this.t3Pendiente = t3Pendiente;
		this.t2Exigible = t2Exigible;
		this.t2ExigibleMasPendiente = t2ExigibleMasPendiente;
		this.t2Pago = t2Pago;
		this.t2VolPago = t2VolPago;
		this.t2Pendiente = t2Pendiente;
		this.t1Exigible = t1Exigible;
		this.t1ExigibleMasPendiente = t1ExigibleMasPendiente;
		this.t1Pago = t1Pago;
		this.t1VolPago = t1VolPago;
		this.t1Pendiente = t1Pendiente;
		this.t0Exigible = t0Exigible;
		this.t0ExigibleMasPendiente = t0ExigibleMasPendiente;
		this.t0Pago = t0Pago;
		this.t0VolPago = t0VolPago;
		this.t0Pendiente = t0Pendiente;
	}

	@Id
	@Column(name="ID_OPER")
	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	
	@Column(name="t4_exigible")
	public Double getT4Exigible() {
		return t4Exigible;
	}

	public void setT4Exigible(Double t4Exigible) {
		this.t4Exigible = t4Exigible;
	}

	@Column(name="t4_exigible_mas_pendiente")
	public Double getT4ExigibleMasPendiente() {
		return t4ExigibleMasPendiente;
	}

	public void setT4ExigibleMasPendiente(Double t4ExigibleMasPendiente) {
		this.t4ExigibleMasPendiente = t4ExigibleMasPendiente;
	}

	@Column(name="t4_pago")
	public Double getT4Pago() {
		return t4Pago;
	}

	public void setT4Pago(Double t4Pago) {
		this.t4Pago = t4Pago;
	}

	@Column(name="t4_vol_pago")
	public Double getT4VolPago() {
		return t4VolPago;
	}

	public void setT4VolPago(Double t4VolPago) {
		this.t4VolPago = t4VolPago;
	}
	
	@Column(name="t4_pendiente")
	public Double getT4Pendiente() {
		return t4Pendiente;
	}

	public void setT4Pendiente(Double t4Pendiente) {
		this.t4Pendiente = t4Pendiente;
	}

	@Column(name="t3_exigible")
	public Double getT3Exigible() {
		return t3Exigible;
	}

	public void setT3Exigible(Double t3Exigible) {
		this.t3Exigible = t3Exigible;
	}

	@Column(name="t3_exigible_mas_pendiente")
	public Double getT3ExigibleMasPendiente() {
		return t3ExigibleMasPendiente;
	}

	public void setT3ExigibleMasPendiente(Double t3ExigibleMasPendiente) {
		this.t3ExigibleMasPendiente = t3ExigibleMasPendiente;
	}

	@Column(name="t3_pago")
	public Double getT3Pago() {
		return t3Pago;
	}

	public void setT3Pago(Double t3Pago) {
		this.t3Pago = t3Pago;
	}

	@Column(name="t3_vol_pago")
	public Double getT3VolPago() {
		return t3VolPago;
	}

	public void setT3VolPago(Double t3VolPago) {
		this.t3VolPago = t3VolPago;
	}
	
	@Column(name="t3_pendiente")
	public Double getT3Pendiente() {
		return t3Pendiente;
	}

	public void setT3Pendiente(Double t3Pendiente) {
		this.t3Pendiente = t3Pendiente;
	}

	@Column(name="t2_exigible")
	public Double getT2Exigible() {
		return t2Exigible;
	}

	public void setT2Exigible(Double t2Exigible) {
		this.t2Exigible = t2Exigible;
	}

	@Column(name="t2_exigible_mas_pendiente")
	public Double getT2ExigibleMasPendiente() {
		return t2ExigibleMasPendiente;
	}

	public void setT2ExigibleMasPendiente(Double t2ExigibleMasPendiente) {
		this.t2ExigibleMasPendiente = t2ExigibleMasPendiente;
	}

	@Column(name="t2_pago")
	public Double getT2Pago() {
		return t2Pago;
	}

	public void setT2Pago(Double t2Pago) {
		this.t2Pago = t2Pago;
	}

	@Column(name="t2_vol_pago")
	public Double getT2VolPago() {
		return t2VolPago;
	}

	public void setT2VolPago(Double t2VolPago) {
		this.t2VolPago = t2VolPago;
	}

	@Column(name="t2_pendiente")
	public Double getT2Pendiente() {
		return t2Pendiente;
	}

	public void setT2Pendiente(Double t2Pendiente) {
		this.t2Pendiente = t2Pendiente;
	}

	@Column(name="t1_exigible")
	public Double getT1Exigible() {
		return t1Exigible;
	}

	public void setT1Exigible(Double t1Exigible) {
		this.t1Exigible = t1Exigible;
	}

	@Column(name="t1_exigible_mas_pendiente")
	public Double getT1ExigibleMasPendiente() {
		return t1ExigibleMasPendiente;
	}

	public void setT1ExigibleMasPendiente(Double t1ExigibleMasPendiente) {
		this.t1ExigibleMasPendiente = t1ExigibleMasPendiente;
	}

	@Column(name="t1_pago")
	public Double getT1Pago() {
		return t1Pago;
	}

	public void setT1Pago(Double t1Pago) {
		this.t1Pago = t1Pago;
	}

	@Column(name="t1_vol_pago")
	public Double getT1VolPago() {
		return t1VolPago;
	}

	public void setT1VolPago(Double t1VolPago) {
		this.t1VolPago = t1VolPago;
	}

	@Column(name="t1_pendiente")
	public Double getT1Pendiente() {
		return t1Pendiente;
	}

	public void setT1Pendiente(Double t1Pendiente) {
		this.t1Pendiente = t1Pendiente;
	}

	@Column(name="t0_exigible")
	public Double getT0Exigible() {
		return t0Exigible;
	}

	public void setT0Exigible(Double t0Exigible) {
		this.t0Exigible = t0Exigible;
	}

	@Column(name="t0_exigible_mas_pendiente")
	public Double getT0ExigibleMasPendiente() {
		return t0ExigibleMasPendiente;
	}

	public void setT0ExigibleMasPendiente(Double t0ExigibleMasPendiente) {
		this.t0ExigibleMasPendiente = t0ExigibleMasPendiente;
	}

	@Column(name="t0_pago")
	public Double getT0Pago() {
		return t0Pago;
	}

	public void setT0Pago(Double t0Pago) {
		this.t0Pago = t0Pago;
	}

	@Column(name="t0_vol_pago")
	public Double getT0VolPago() {
		return t0VolPago;
	}

	public void setT0VolPago(Double t0VolPago) {
		this.t0VolPago = t0VolPago;
	}

	@Column(name="t0_pendiente")
	public Double getT0Pendiente() {
		return t0Pendiente;
	}

	public void setT0Pendiente(Double t0Pendiente) {
		this.t0Pendiente = t0Pendiente;
	}

}
