package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

public class SqlRepartoCobranza implements Serializable {
	private static final long serialVersionUID = 1L;

	private Long   idOper;
	private Double saldosImpagados;
	private Long   recibosImpagados;
	private Long   numReciboRia;
	private Date   fechaRia;
	private Date   fechaExigible;
	private String determinarVolumenCartera;
	private Long   cveStatus;
	
	public SqlRepartoCobranza() {

	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}


	public Double getSaldosImpagados() {
		return saldosImpagados;
	}

	public void setSaldosImpagados(Double saldosImpagados) {
		this.saldosImpagados = saldosImpagados;
	}
	
	public Long getNumReciboRia() {
		return numReciboRia;
	}

	public void setNumReciboRia(Long numReciboRia) {
		this.numReciboRia = numReciboRia;
	}

	public Date getFechaRia() {
		return fechaRia;
	}

	public void setFechaRia(Date fechaRia) {
		this.fechaRia = fechaRia;
	}

	public Date getFechaExigible() {
		return fechaExigible;
	}

	public void setFechaExigible(Date fechaExigible) {
		this.fechaExigible = fechaExigible;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public String getDeterminarVolumenCartera() {
		return determinarVolumenCartera;
	}

	public void setDeterminarVolumenCartera(String determinarVolumenCartera) {
		this.determinarVolumenCartera = determinarVolumenCartera;
	}

	public Long getRecibosImpagados() {
		return recibosImpagados;
	}

	public void setRecibosImpagados(Long recibosImpagados) {
		this.recibosImpagados = recibosImpagados;
	}

	public Long getCveStatus() {
		return cveStatus;
	}

	public void setCveStatus(Long cveStatus) {
		this.cveStatus = cveStatus;
	}
	
}
