package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class SqlMensualidadAntesDespuesAplicacionPlazo implements Serializable {

	private Long   idOper;
	private Long   recibo;
	private Double mensualidad;
	private Long   mensualidadesRemanente;
	private Long   plazoActual;
	
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public Long getRecibo() {
		return recibo;
	}
	public void setRecibo(Long recibo) {
		this.recibo = recibo;
	}
	public Double getMensualidad() {
		return mensualidad;
	}
	public void setMensualidad(Double mensualidad) {
		this.mensualidad = mensualidad;
	}
	public Long getMensualidadesRemanente() {
		return mensualidadesRemanente;
	}
	public void setMensualidadesRemanente(Long mensualidadesRemanente) {
		this.mensualidadesRemanente = mensualidadesRemanente;
	}
	public Long getPlazoActual() {
		return plazoActual;
	}
	public void setPlazoActual(Long plazoActual) {
		this.plazoActual = plazoActual;
	}
	
}