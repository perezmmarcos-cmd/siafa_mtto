package finanmadrid.persistencia.pojo;

import java.io.Serializable;

/**
 * 
 * @author MCHAVEZ
 * @since 13/Dic/2017
 * @version 1.0  
 *
 */

public class SqlCapacidadPredictivaScore implements Serializable {
	
	private static final long serialVersionUID = -3922239548352856416L;
	
	private String contrato;
	private String predictamen;
	private String bcscore;
	private String cadRecibida;
	private String scoring;
	private String estatus;
	private String diasAtraso;
	private String fechaDisposicion;	
	private String importeFinanciado;   
	private String plazo;
	private String importeImpagado;
	private String pi;
	private String propietario;
	
	
	public String getContrato() {
		return contrato;
	}
	public void setContrato(String contrato) {
		this.contrato = contrato;
	}
	public String getPredictamen() {
		return predictamen;
	}
	public void setPredictamen(String predictamen) {
		this.predictamen = predictamen;
	}
	public String getBcscore() {
		return bcscore;
	}
	public void setBcscore(String bcscore) {
		this.bcscore = bcscore;
	}
	public String getCadRecibida() {
		return cadRecibida;
	}
	public void setCadRecibida(String cadRecibida) {
		this.cadRecibida = cadRecibida;
	}
	public String getScoring() {
		return scoring;
	}
	public void setScoring(String scoring) {
		this.scoring = scoring;
	}
	public String getEstatus() {
		return estatus;
	}
	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}
	public String getDiasAtraso() {
		return diasAtraso;
	}
	public void setDiasAtraso(String diasAtraso) {
		this.diasAtraso = diasAtraso;
	}
	public String getFechaDisposicion() {
		return fechaDisposicion;
	}
	public void setFechaDisposicion(String fechaDisposicion) {
		this.fechaDisposicion = fechaDisposicion;
	}
	public String getImporteFinanciado() {
		return importeFinanciado;
	}
	public void setImporteFinanciado(String importeFinanciado) {
		this.importeFinanciado = importeFinanciado;
	}
	public String getPlazo() {
		return plazo;
	}
	public void setPlazo(String plazo) {
		this.plazo = plazo;
	}
	public String getImporteImpagado() {
		return importeImpagado;
	}
	public void setImporteImpagado(String importeImpagado) {
		this.importeImpagado = importeImpagado;
	}
	public String getPi() {
		return pi;
	}
	public void setPi(String pi) {
		this.pi = pi;
	}
	public String getPropietario() {
		return propietario;
	}
	public void setPropietario(String propietario) {
		this.propietario = propietario;
	}

		
}
