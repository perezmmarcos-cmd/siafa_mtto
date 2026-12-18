package finanmadrid.persistencia.pojo;

import java.util.Date;

@SuppressWarnings("serial")
public class SqlConsultaFallidosCobranza implements java.io.Serializable {

	private String nombre;
	private String numeroContrato;
	private String subEstatus;
	private String oficina;
	private String propietario;
	private String subEstatusAnterior;
	private String tipoCartera;
	private Long indicador;
	private String periodo;
	private Double sumaTotalInteres;
	private Double sumaTotalCapital;
	private Double montoReserva;
	private Long   idProsOper;
	private Double totalComisionApertura;
	private Double totalIvaComisionApertura;
	private Double ivaIntereses;
	private Long   idFallidosSubEstatus;
	private Date   fecha;
	
	public SqlConsultaFallidosCobranza(String nombre, String numeroContrato, String subEstatus, String oficina,
			String propietario, String subEstatusAnterior, String tipoCartera, Long indicador, String periodo,
			Double sumaTotalInteres, Double sumaTotalCapital, Double montoReserva, Long idProsOper,
			Double totalComisionApertura, Double totalIvaComisionApertura, Double ivaIntereses,
			Long idFallidosSubEstatus) {
		super();
		this.nombre = nombre;
		this.numeroContrato = numeroContrato;
		this.subEstatus = subEstatus;
		this.oficina = oficina;
		this.propietario = propietario;
		this.subEstatusAnterior = subEstatusAnterior;
		this.tipoCartera = tipoCartera;
		this.indicador = indicador;
		this.periodo = periodo;
		this.sumaTotalInteres = sumaTotalInteres;
		this.sumaTotalCapital = sumaTotalCapital;
		this.montoReserva = montoReserva;
		this.idProsOper = idProsOper;
		this.totalComisionApertura = totalComisionApertura;
		this.totalIvaComisionApertura = totalIvaComisionApertura;
		this.ivaIntereses = ivaIntereses;
		this.idFallidosSubEstatus = idFallidosSubEstatus;
	}

	public SqlConsultaFallidosCobranza() {
		super();
	}
	
	public Double getSumaTotalInteres() {
		return sumaTotalInteres;
	}
	public void setSumaTotalInteres(Double sumaTotalInteres) {
		this.sumaTotalInteres = sumaTotalInteres;
	}
	public Double getSumaTotalCapital() {
		return sumaTotalCapital;
	}
	public void setSumaTotalCapital(Double sumaTotalCapital) {
		this.sumaTotalCapital = sumaTotalCapital;
	}
	public Double getMontoReserva() {
		return montoReserva;
	}
	public void setMontoReserva(Double montoReserva) {
		this.montoReserva = montoReserva;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getNumeroContrato() {
		return numeroContrato;
	}
	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}
	public String getSubEstatus() {
		return subEstatus;
	}
	public void setSubEstatus(String subEstatus) {
		this.subEstatus = subEstatus;
	}
	public String getOficina() {
		return oficina;
	}
	public void setOficina(String oficina) {
		this.oficina = oficina;
	}
	public String getPropietario() {
		return propietario;
	}
	public void setPropietario(String propietario) {
		this.propietario = propietario;
	}
	public String getSubEstatusAnterior() {
		return subEstatusAnterior;
	}
	public void setSubEstatusAnterior(String subEstatusAnterior) {
		this.subEstatusAnterior = subEstatusAnterior;
	}
	public String getTipoCartera() {
		return tipoCartera;
	}
	public void setTipoCartera(String tipoCartera) {
		this.tipoCartera = tipoCartera;
	}
	public Long getIndicador() {
		return indicador;
	}
	public void setIndicador(Long indicador) {
		this.indicador = indicador;
	}
	public String getPeriodo() {
		return periodo;
	}
	public void setPeriodo(String periodo) {
		this.periodo = periodo;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public Double getTotalComisionApertura() {
		return totalComisionApertura;
	}

	public void setTotalComisionApertura(Double totalComisionApertura) {
		this.totalComisionApertura = totalComisionApertura;
	}

	public Double getTotalIvaComisionApertura() {
		return totalIvaComisionApertura;
	}

	public void setTotalIvaComisionApertura(Double totalIvaComisionApertura) {
		this.totalIvaComisionApertura = totalIvaComisionApertura;
	}

	public Double getIvaIntereses() {
		return ivaIntereses;
	}

	public void setIvaIntereses(Double ivaIntereses) {
		this.ivaIntereses = ivaIntereses;
	}

	public Long getIdFallidosSubEstatus() {
		return idFallidosSubEstatus;
	}

	public void setIdFallidosSubEstatus(Long idFallidosSubEstatus) {
		this.idFallidosSubEstatus = idFallidosSubEstatus;
	}

	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}
	
	
}