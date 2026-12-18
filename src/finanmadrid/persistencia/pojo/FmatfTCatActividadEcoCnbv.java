package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class FmatfTCatActividadEcoCnbv implements Serializable, Comparable<FmatfTCatActividadEcoCnbv>{

	private Long   idActividadEcoCnbv;
	private String claveActividad;
	private String descripcionActividad;
	private Double pesoScoringPldActividad;	
	
	public FmatfTCatActividadEcoCnbv() {
	}
	
	public FmatfTCatActividadEcoCnbv(Long idActividadEcoCnbv) {
		this.idActividadEcoCnbv = idActividadEcoCnbv;

	}
	
	public FmatfTCatActividadEcoCnbv(Long idActividadEcoCnbv,
			String claveActividad, String descripcionActividad) {
		super();
		this.idActividadEcoCnbv = idActividadEcoCnbv;
		this.claveActividad = claveActividad;
		this.descripcionActividad = descripcionActividad;
	}
	
	
	public Double getPesoScoringPldActividad() {
		return pesoScoringPldActividad;
	}
	public void setPesoScoringPldActividad(Double pesoScoringPldActividad) {
		this.pesoScoringPldActividad = pesoScoringPldActividad;
	}
	public Long getIdActividadEcoCnbv() {
		return idActividadEcoCnbv;
	}
	public void setIdActividadEcoCnbv(Long idActividadEcoCnbv) {
		this.idActividadEcoCnbv = idActividadEcoCnbv;
	}
	public String getClaveActividad() {
		return claveActividad;
	}
	public void setClaveActividad(String claveActividad) {
		this.claveActividad = claveActividad;
	}
	public String getDescripcionActividad() {
		return descripcionActividad;
	}
	public void setDescripcionActividad(String descripcionActividad) {
		this.descripcionActividad = descripcionActividad;
	}
	
	@Override
	public int compareTo(FmatfTCatActividadEcoCnbv o) {
		return descripcionActividad.compareToIgnoreCase(o.getDescripcionActividad());	
	}
	
	
	
}
