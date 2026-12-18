package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

public class SqlReporteSeguros implements Serializable {

	private static final long serialVersionUID = 1L;

	private Long   idOper;
	private String contrato;
	private String nombreCliente;
	private Double montoSeguroAuto;
	private Double montoSeguroVida;
	private String aseguradora;
	private String tipoPoliza;
	private Double financiado;
	private Date   fechaVencimiento;
	private Date   fechaActivacion;
	private Long   plazo;
	private String seguroEspecial;
	private String polizaAuto;
	private String polizaVida;
	
	private String nombreAseguradora;
	private String nombrePaquete;
	private String tipoBroker;
	
	private String oficina;
	private String asesor;
	private Date fechaFinalContrato;
	
	private String solicitud;
	private String serie;
	
	private Double montoSeguroContado;
	private Double montoSeguroExterno;
	
	private String seguroGratis;
	
	public SqlReporteSeguros() {

	}

	public SqlReporteSeguros(Long idOper, String contrato,
			String nombreCliente, Double montoSeguroAuto,
			Double montoSeguroVida, String aseguradora, String tipoPoliza,
			Double financiado, Date fechaVencimiento, Date fechaActivacion,
			Long plazo, String seguroEspecial, String polizaAuto,
			String polizaVida, String nombreAseguradora, String nombrePaquete,
			String tipoBroker, String oficina, String asesor,
			Date fechaFinalContrato, String solicitud, String serie,
			Double montoSeguroContado, Double montoSeguroExterno,
			String seguroGratis) {
		super();
		this.idOper = idOper;
		this.contrato = contrato;
		this.nombreCliente = nombreCliente;
		this.montoSeguroAuto = montoSeguroAuto;
		this.montoSeguroVida = montoSeguroVida;
		this.aseguradora = aseguradora;
		this.tipoPoliza = tipoPoliza;
		this.financiado = financiado;
		this.fechaVencimiento = fechaVencimiento;
		this.fechaActivacion = fechaActivacion;
		this.plazo = plazo;
		this.seguroEspecial = seguroEspecial;
		this.polizaAuto = polizaAuto;
		this.polizaVida = polizaVida;
		this.nombreAseguradora = nombreAseguradora;
		this.nombrePaquete = nombrePaquete;
		this.tipoBroker = tipoBroker;
		this.oficina = oficina;
		this.asesor = asesor;
		this.fechaFinalContrato = fechaFinalContrato;
		this.solicitud = solicitud;
		this.serie = serie;
		this.montoSeguroContado = montoSeguroContado;
		this.montoSeguroExterno = montoSeguroExterno;
		this.seguroGratis = seguroGratis;
	}

	public String getSeguroGratis() {
		return seguroGratis;
	}

	public void setSeguroGratis(String seguroGratis) {
		this.seguroGratis = seguroGratis;
	}

	public String getSeguroEspecial() {
		return seguroEspecial;
	}

	public void setSeguroEspecial(String seguroEspecial) {
		this.seguroEspecial = seguroEspecial;
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public String getContrato() {
		return contrato;
	}

	public void setContrato(String contrato) {
		this.contrato = contrato;
	}

	public String getNombreCliente() {
		return nombreCliente;
	}

	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}

	public Double getMontoSeguroAuto() {
		return montoSeguroAuto;
	}

	public void setMontoSeguroAuto(Double montoSeguroAuto) {
		this.montoSeguroAuto = montoSeguroAuto;
	}

	public String getAseguradora() {
		return aseguradora;
	}

	public void setAseguradora(String aseguradora) {
		this.aseguradora = aseguradora;
	}

	public String getTipoPoliza() {
		return tipoPoliza;
	}

	public void setTipoPoliza(String tipoPoliza) {
		this.tipoPoliza = tipoPoliza;
	}

	public Double getFinanciado() {
		return financiado;
	}

	public void setFinanciado(Double financiado) {
		this.financiado = financiado;
	}

	public Date getFechaVencimiento() {
		return fechaVencimiento;
	}

	public void setFechaVencimiento(Date fechaVencimiento) {
		this.fechaVencimiento = fechaVencimiento;
	}

	public Date getFechaActivacion() {
		return fechaActivacion;
	}

	public void setFechaActivacion(Date fechaActivacion) {
		this.fechaActivacion = fechaActivacion;
	}

	public Double getMontoSeguroVida() {
		return montoSeguroVida;
	}

	public void setMontoSeguroVida(Double montoSeguroVida) {
		this.montoSeguroVida = montoSeguroVida;
	}

	public Long getPlazo() {
		return plazo;
	}

	public void setPlazo(Long plazo) {
		this.plazo = plazo;
	}

	public String getPolizaAuto() {
		return polizaAuto;
	}

	public void setPolizaAuto(String polizaAuto) {
		this.polizaAuto = polizaAuto;
	}

	public String getPolizaVida() {
		return polizaVida;
	}

	public void setPolizaVida(String polizaVida) {
		this.polizaVida = polizaVida;
	}

	public String getNombreAseguradora() {
		return nombreAseguradora;
	}

	public void setNombreAseguradora(String nombreAseguradora) {
		this.nombreAseguradora = nombreAseguradora;
	}

	public String getNombrePaquete() {
		return nombrePaquete;
	}

	public void setNombrePaquete(String nombrePaquete) {
		this.nombrePaquete = nombrePaquete;
	}

	public String getTipoBroker() {
		return tipoBroker;
	}

	public void setTipoBroker(String tipoBroker) {
		this.tipoBroker = tipoBroker;
	}

	public String getOficina() {
		return oficina;
	}

	public void setOficina(String oficina) {
		this.oficina = oficina;
	}

	public String getAsesor() {
		return asesor;
	}

	public void setAsesor(String asesor) {
		this.asesor = asesor;
	}

	public Date getFechaFinalContrato() {
		return fechaFinalContrato;
	}

	public void setFechaFinalContrato(Date fechaFinalContrato) {
		this.fechaFinalContrato = fechaFinalContrato;
	}

	public String getSolicitud() {
		return solicitud;
	}

	public void setSolicitud(String solicitud) {
		this.solicitud = solicitud;
	}

	public String getSerie() {
		return serie;
	}

	public void setSerie(String serie) {
		this.serie = serie;
	}

	public Double getMontoSeguroContado() {
		return montoSeguroContado;
	}

	public void setMontoSeguroContado(Double montoSeguroContado) {
		this.montoSeguroContado = montoSeguroContado;
	}

	public Double getMontoSeguroExterno() {
		return montoSeguroExterno;
	}

	public void setMontoSeguroExterno(Double montoSeguroExterno) {
		this.montoSeguroExterno = montoSeguroExterno;
	}
	
	
}
