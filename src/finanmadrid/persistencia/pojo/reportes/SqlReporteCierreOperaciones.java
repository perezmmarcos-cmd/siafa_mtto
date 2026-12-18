package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * 
 * @author MCHAVEZ	16/Oct/2015
 * @version 1.0		Clase pojo encargada de relacionar columnas con propiedades java
 */

@SuppressWarnings("serial") 
public class SqlReporteCierreOperaciones implements Serializable {

	private String contrato;   
	private String cliente;
	private String pagoAgencia;
	private String accesoriosGarantia;
	private String localizador;
	private String asistenciaIntegral;
	private String garantiaEstetica;
	private String plusKey;
	private String ceroDeducible;
	private String agencia;
	private String oficina;
	private String totalFinanciado;
	private Long solicitud;
	private String polizaAuto;
	private String compania; 
	
	public SqlReporteCierreOperaciones(){
		super();
	}
	
	public SqlReporteCierreOperaciones(Long solicitud){
		super();
		this.solicitud = solicitud;
	}

	


	public SqlReporteCierreOperaciones(String contrato, String cliente,
			String pagoAgencia, String accesoriosGarantia, String localizador,
			String asistenciaIntegral, String garantiaEstetica, String plusKey,
			String ceroDeducible, String agencia, String oficina,
			String totalFinanciado, Long solicitud, String polizaAuto,
			String compania) {
		super();
		this.contrato = contrato;
		this.cliente = cliente;
		this.pagoAgencia = pagoAgencia;
		this.accesoriosGarantia = accesoriosGarantia;
		this.localizador = localizador;
		this.asistenciaIntegral = asistenciaIntegral;
		this.garantiaEstetica = garantiaEstetica;
		this.plusKey = plusKey;
		this.ceroDeducible = ceroDeducible;
		this.agencia = agencia;
		this.oficina = oficina;
		this.totalFinanciado = totalFinanciado;
		this.solicitud = solicitud;
		this.polizaAuto = polizaAuto;
		this.compania = compania;
	}

	public String getContrato() {
		return contrato;
	}

	public void setContrato(String contrato) {
		this.contrato = contrato;
	}

	public String getCliente() {
		return cliente;
	}

	public void setCliente(String cliente) {
		this.cliente = cliente;
	}

	public String getOficina() {
		return oficina;
	}

	public void setOficina(String oficina) {
		this.oficina = oficina;
	}

	public String getPagoAgencia() {
		return pagoAgencia;
	}

	public void setPagoAgencia(String pagoAgencia) {
		this.pagoAgencia = pagoAgencia;
	}

	public String getAccesoriosGarantia() {
		return accesoriosGarantia;
	}

	public void setAccesoriosGarantia(String accesoriosGarantia) {
		this.accesoriosGarantia = accesoriosGarantia;
	}

	public String getLocalizador() {
		return localizador;
	}

	public void setLocalizador(String localizador) {
		this.localizador = localizador;
	}

	public String getAsistenciaIntegral() {
		return asistenciaIntegral;
	}

	public void setAsistenciaIntegral(String asistenciaIntegral) {
		this.asistenciaIntegral = asistenciaIntegral;
	}

	public String getAgencia() {
		return agencia;
	}

	public void setAgencia(String agencia) {
		this.agencia = agencia;
	}

	public String getTotalFinanciado() {
		return totalFinanciado;
	}

	public void setTotalFinanciado(String totalFinanciado) {
		this.totalFinanciado = totalFinanciado;
	}

	public Long getSolicitud() {
		return solicitud;
	}

	public void setSolicitud(Long solicitud) {
		this.solicitud = solicitud;
	}

	public String getPolizaAuto() {
		return polizaAuto;
	}

	public void setPolizaAuto(String polizaAuto) {
		this.polizaAuto = polizaAuto;
	}

	public String getCompania() {
		return compania;
	}

	public void setCompania(String compania) {
		this.compania = compania;
	}

	public String getGarantiaEstetica() {
		return garantiaEstetica;
	}

	public void setGarantiaEstetica(String garantiaEstetica) {
		this.garantiaEstetica = garantiaEstetica;
	}

	public String getPlusKey() {
		return plusKey;
	}

	public void setPlusKey(String plusKey) {
		this.plusKey = plusKey;
	}

	public String getCeroDeducible() {
		return ceroDeducible;
	}

	public void setCeroDeducible(String ceroDeducible) {
		this.ceroDeducible = ceroDeducible;
	}
	
}

