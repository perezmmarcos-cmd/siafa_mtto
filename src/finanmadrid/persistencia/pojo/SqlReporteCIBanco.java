package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

import finanmadrid.comun.dominio.parser.Parser;

public class SqlReporteCIBanco  implements Serializable{
	private static final long serialVersionUID = 1L;

	private String numeroContrato;
	private Date fechaFirma;
	private String estatus;
	private Double factura;
	private Long numeroImpagos;
	private Date fechaUltImpagado;
	private Double montoExigibleSept;
	private Double cobroSept;
	private Long indiceCobroSept;
	private String cuentaSept;
	private Double capitalSept;
	private Double montoExigibleAgosto;
	private Double cobroAgosto;
	private Long indiceCobroAgosto;
	private String cuentaAgosto;
	private Double capitalAgosto;
	private Double montoExigibleJulio;
	private Double cobroJulio;
	private Long indiceCobroJulio;
	private String cuentaJulio;
	private Double capitalJulio;
	private Double montoExigibleJunio;
	private Double cobroJunio;
	private Long indiceCobroJunio;
	private String cuentaJunio;
	private Double capitalJunio;
	private Double montoExigibleAntes;
	private Double cobroAntes;
	private Long indiceCobroAntes;
	private String cuentaAntes;
	private Double capitalAntes;
	
	public String getNumeroContrato() {
		return numeroContrato;
	}
	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}

	public String getFechaFirmaFormateada() {
		return Parser.shDate(fechaFirma);
	}

	public Date getFechaFirma() {
		return fechaFirma;
	}
	public void setFechaFirma(Date fechaFirma) {
		this.fechaFirma = fechaFirma;
	}
	public String getEstatus() {
		return estatus;
	}
	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}
	public Double getFactura() {
		return factura;
	}
	public void setFactura(Double factura) {
		this.factura = factura;
	}
	public Long getNumeroImpagos() {
		return numeroImpagos;
	}
	public void setNumeroImpagos(Long numeroImpagos) {
		this.numeroImpagos = numeroImpagos;
	}
	public String getFechaUltImpagadoFormateada() {
		return Parser.shDate(fechaUltImpagado);
	}
	public Date getFechaUltImpagado() {
		return fechaUltImpagado;
	}
	public void setFechaUltImpagado(Date fechaUltImpagado) {
		this.fechaUltImpagado = fechaUltImpagado;
	}
	public Double getMontoExigibleSept() {
		return montoExigibleSept;
	}
	public void setMontoExigibleSept(Double montoExigibleSept) {
		this.montoExigibleSept = montoExigibleSept;
	}
	public Double getCobroSept() {
		return cobroSept;
	}
	public void setCobroSept(Double cobroSept) {
		this.cobroSept = cobroSept;
	}
	public Long getIndiceCobroSept() {
		return indiceCobroSept;
	}
	public void setIndiceCobroSept(Long indiceCobroSept) {
		this.indiceCobroSept = indiceCobroSept;
	}
	public String getCuentaSept() {
		return cuentaSept;
	}
	public void setCuentaSept(String cuentaSept) {
		this.cuentaSept = cuentaSept;
	}
	public Double getCapitalSept() {
		return capitalSept;
	}
	public void setCapitalSept(Double capitalSept) {
		this.capitalSept = capitalSept;
	}
	public Double getMontoExigibleAgosto() {
		return montoExigibleAgosto;
	}
	public void setMontoExigibleAgosto(Double montoExigibleAgosto) {
		this.montoExigibleAgosto = montoExigibleAgosto;
	}
	public Double getCobroAgosto() {
		return cobroAgosto;
	}
	public void setCobroAgosto(Double cobroAgosto) {
		this.cobroAgosto = cobroAgosto;
	}
	public Long getIndiceCobroAgosto() {
		return indiceCobroAgosto;
	}
	public void setIndiceCobroAgosto(Long indiceCobroAgosto) {
		this.indiceCobroAgosto = indiceCobroAgosto;
	}
	public String getCuentaAgosto() {
		return cuentaAgosto;
	}
	public void setCuentaAgosto(String cuentaAgosto) {
		this.cuentaAgosto = cuentaAgosto;
	}
	public Double getCapitalAgosto() {
		return capitalAgosto;
	}
	public void setCapitalAgosto(Double capitalAgosto) {
		this.capitalAgosto = capitalAgosto;
	}
	public Double getMontoExigibleJulio() {
		return montoExigibleJulio;
	}
	public void setMontoExigibleJulio(Double montoExigibleJulio) {
		this.montoExigibleJulio = montoExigibleJulio;
	}
	public Double getCobroJulio() {
		return cobroJulio;
	}
	public void setCobroJulio(Double cobroJulio) {
		this.cobroJulio = cobroJulio;
	}
	public Long getIndiceCobroJulio() {
		return indiceCobroJulio;
	}
	public void setIndiceCobroJulio(Long indiceCobroJulio) {
		this.indiceCobroJulio = indiceCobroJulio;
	}
	public String getCuentaJulio() {
		return cuentaJulio;
	}
	public void setCuentaJulio(String cuentaJulio) {
		this.cuentaJulio = cuentaJulio;
	}
	public Double getCapitalJulio() {
		return capitalJulio;
	}
	public void setCapitalJulio(Double capitalJulio) {
		this.capitalJulio = capitalJulio;
	}
	public Double getMontoExigibleJunio() {
		return montoExigibleJunio;
	}
	public void setMontoExigibleJunio(Double montoExigibleJunio) {
		this.montoExigibleJunio = montoExigibleJunio;
	}
	public Double getCobroJunio() {
		return cobroJunio;
	}
	public void setCobroJunio(Double cobroJunio) {
		this.cobroJunio = cobroJunio;
	}
	public Long getIndiceCobroJunio() {
		return indiceCobroJunio;
	}
	public void setIndiceCobroJunio(Long indiceCobroJunio) {
		this.indiceCobroJunio = indiceCobroJunio;
	}
	public String getCuentaJunio() {
		return cuentaJunio;
	}
	public void setCuentaJunio(String cuentaJunio) {
		this.cuentaJunio = cuentaJunio;
	}
	public Double getCapitalJunio() {
		return capitalJunio;
	}
	public void setCapitalJunio(Double capitalJunio) {
		this.capitalJunio = capitalJunio;
	}
	public Double getMontoExigibleAntes() {
		return montoExigibleAntes;
	}
	public void setMontoExigibleAntes(Double montoExigibleAntes) {
		this.montoExigibleAntes = montoExigibleAntes;
	}
	public Double getCobroAntes() {
		return cobroAntes;
	}
	public void setCobroAntes(Double cobroAntes) {
		this.cobroAntes = cobroAntes;
	}
	public Long getIndiceCobroAntes() {
		return indiceCobroAntes;
	}
	public void setIndiceCobroAntes(Long indiceCobroAntes) {
		this.indiceCobroAntes = indiceCobroAntes;
	}
	public String getCuentaAntes() {
		return cuentaAntes;
	}
	public void setCuentaAntes(String cuentaAntes) {
		this.cuentaAntes = cuentaAntes;
	}
	public Double getCapitalAntes() {
		return capitalAntes;
	}
	public void setCapitalAntes(Double capitalAntes) {
		this.capitalAntes = capitalAntes;
	}
	
}
