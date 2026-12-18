package finanmadrid.persistencia.pojo.reportes.eprc;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

import org.fmm.archivos.batch.ObjetoLoteable;
import org.hibernate.annotations.Immutable;

/**
 * @author amarroqu
 * 
 */
@SuppressWarnings("serial")
@Entity
@Immutable
public class SqlEPRCm2017BaseConsumo implements Serializable, ObjetoLoteable {

	
	private Long idPropietario;
	private Long idOper;
	private Long idTipoCartera;
	private Long numeroContrato;
	private Long idPersona;
	private Long idEstatusCartera;
	private String folioRug;
	
	private Integer recibosImpagados;
	private Double saldoCapital;
	private Double saldoInteres;
	private Double saldoCredito;
	private Double ingresos;
	
	private Boolean consultaSICS;
	private Integer antiguedadSICS;
	private Integer mesesSICS;
	private Double montoPagarSICS;
	
	private Double vbf;
	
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
	
	private Long   etapa;
	private Double tasaInteres;
	private String fechaVencimiento;
	
	private String fechaVtoActual;
	private String fechaVtoPago;
	private Integer diasAtraso;	
	
	private Date fechaCreacion;
	private String informacionSic;
	
	public SqlEPRCm2017BaseConsumo() {
		super();
	}

	public SqlEPRCm2017BaseConsumo(Long idPropietario, Long idOper, Long numeroContrato, Long idEstatusCartera, Long idPersona, Integer recibosImpagados, Double saldoCredito, Double ingresos, Boolean consultaSICS,
			Integer antiguedadSICS, Integer mesesSICS, Double montoPagarSICS, Double t4Exigible, Double t4ExigibleMasPendiente, Double t4Pago, Double t4VolPago, Double t4Pendiente, Double t3Exigible,
			Double t3ExigibleMasPendiente, Double t3Pago, Double t3VolPago, Double t3Pendiente, Double t2Exigible, Double t2ExigibleMasPendiente, Double t2Pago, Double t2VolPago, Double t2Pendiente,
			Double t1Exigible, Double t1ExigibleMasPendiente, Double t1Pago, Double t1VolPago, Double t1Pendiente, Double t0Exigible, Double t0ExigibleMasPendiente, Double t0Pago, Double t0VolPago,
			Double t0Pendiente, Long etapa, Double tasaInteres, String fechaVencimiento, String fechaVtoActual, String fechaVtoPago, Integer diasAtraso, Date fechaCreacion, String informacionSic) {
		super();
		this.idPropietario = idPropietario;
		this.idOper = idOper;
		this.numeroContrato = numeroContrato;
		this.idEstatusCartera = idEstatusCartera;
		this.idPersona = idPersona;
		this.recibosImpagados = recibosImpagados;
		this.saldoCredito = saldoCredito;
		this.ingresos = ingresos;
		this.consultaSICS = consultaSICS;
		this.antiguedadSICS = antiguedadSICS;
		this.mesesSICS = mesesSICS;
		this.montoPagarSICS = montoPagarSICS;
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
		this.etapa = etapa;
		this.tasaInteres = tasaInteres;
		this.fechaVencimiento = fechaVencimiento;
		this.fechaVtoActual = fechaVtoActual;
		this.fechaVtoPago = fechaVtoPago;
		this.diasAtraso = diasAtraso;
		this.fechaCreacion = fechaCreacion;
		this.informacionSic = informacionSic;
	}

	@Id
	@Column(name="ID_OPER")
	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	
	@Column(name="ID_PROPIETARIO")
	public Long getIdPropietario() {
		return idPropietario;
	}

	public void setIdPropietario(Long idPropietario) {
		this.idPropietario = idPropietario;
	}

	@Column(name="NUMERO_CONTRATO")
	public Long getNumeroContrato() {
		return numeroContrato;
	}

	public void setNumeroContrato(Long numeroContrato) {
		this.numeroContrato = numeroContrato;
	}

	@Column(name="id_tipo_cartera")
	public Long getIdTipoCartera() {
		return idTipoCartera;
	}

	public void setIdPersona(Long idPersona) {
		this.idPersona = idPersona;
	}
	
	@Column(name="id_persona")
	public Long getIdPersona() {
		return idPersona;
	}

	public void setIdTipoCartera(Long idTipoCartera) {
		this.idTipoCartera = idTipoCartera;
	}

	@Column(name="saldo_capital")
	public Double getSaldoCapital() {
		return saldoCapital;
	}

	public void setSaldoCapital(Double saldoCapital) {
		this.saldoCapital = saldoCapital;
	}

	@Column(name="saldo_interes")
	public Double getSaldoInteres() {
		return saldoInteres;
	}

	public void setSaldoInteres(Double saldoInteres) {
		this.saldoInteres = saldoInteres;
	}

	@Column(name="Id_Estatus_Cartera")
	public Long getIdEstatusCartera() {
		return idEstatusCartera;
	}

	public void setIdEstatusCartera(Long idEstatusCartera) {
		this.idEstatusCartera = idEstatusCartera;
	}

	@Column(name="recibos_impagados")
	public Integer getRecibosImpagados() {
		return recibosImpagados;
	}

	public void setRecibosImpagados(Integer recibosImpagados) {
		this.recibosImpagados = recibosImpagados;
	}

	@Column(name="saldo_credito")
	public Double getSaldoCredito() {
		return saldoCredito;
	}

	public void setSaldoCredito(Double saldoCredito) {
		this.saldoCredito = saldoCredito;
	}

	@Column(name="ingresos")
	public Double getIngresos() {
		return ingresos;
	}

	public void setIngresos(Double ingresos) {
		this.ingresos = ingresos;
	}

	@Column(name="CONSULTADO_EN_SICS")
	public Boolean getConsultaSICS() {
		return consultaSICS;
	}

	public void setConsultaSICS(Boolean consultaSICS) {
		this.consultaSICS = consultaSICS;
	}

	@Column(name="insumo6AntiguedadAcreditado")
	public Integer getAntiguedadSICS() {
		return antiguedadSICS;
	}

	public void setAntiguedadSICS(Integer antiguedadSICS) {
		this.antiguedadSICS = antiguedadSICS;
	}

	@Column(name="MESES_ULTIMO_ATRASO_BANCOS")
	public Integer getMesesSICS() {
		return mesesSICS;
	}

	public void setMesesSICS(Integer mesesSICS) {
		this.mesesSICS = mesesSICS;
	}

	@Column(name="INSUMO2_MONTO_PAGAR_SICS")
	public Double getMontoPagarSICS() {
		return montoPagarSICS;
	}

	public void setMontoPagarSICS(Double montoPagarSICS) {
		this.montoPagarSICS = montoPagarSICS;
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

	@Column(name="folio_rug")
	public String getFolioRug() {
		return folioRug;
	}

	public void setFolioRug(String folioRug) {
		this.folioRug = folioRug;
	}

	@Column(name="vbf")
	public Double getVbf() {
		return vbf;
	}

	public void setVbf(Double vbf) {
		this.vbf = vbf;
	}

	@Column(name="etapa")
	public Long getEtapa() {
		return etapa;
	}

	public void setEtapa(Long etapa) {
		this.etapa = etapa;
	}	
	
	@Column(name="tasa_interes")
	public Double getTasaInteres() {
		return tasaInteres;
	}

	@Column(name="fecha_fin")
	public String getFechaVencimiento() {
		return fechaVencimiento;
	}

	public void setFechaVencimiento(String fechaVencimiento) {
		this.fechaVencimiento = fechaVencimiento;
	}	

	@Column(name="fecha_fin_actual")
	public String getFechaVtoActual() {
		return fechaVtoActual;
	}

	public void setFechaVtoActual(String fechaVtoActual) {
		this.fechaVtoActual = fechaVtoActual;
	}

	@Column(name="ria")
	public String getFechaVtoPago() {
		return fechaVtoPago;
	}

	public void setFechaVtoPago(String fechaVtoPago) {
		this.fechaVtoPago = fechaVtoPago;
	}

	@Column(name="dias_atraso")
	public Integer getDiasAtraso() {
		return diasAtraso;
	}

	public void setDiasAtraso(Integer diasAtraso) {
		this.diasAtraso = diasAtraso;
	}

	public void setTasaInteres(Double tasaInteres) {
		this.tasaInteres = tasaInteres;
	}	
	
	@Override
	public String identificador() {
		return this.numeroContrato+"";
	}

	@Column(name="fecha_creacion")
	public Date getFechaCreacion() {
		return fechaCreacion;
	}

	public void setFechaCreacion(Date fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	@Column(name="informacion_sic")
	public String getInformacionSic() {
		return informacionSic;
	}

	public void setInformacionSic(String informacionSic) {
		this.informacionSic = informacionSic;
	}
	
}
