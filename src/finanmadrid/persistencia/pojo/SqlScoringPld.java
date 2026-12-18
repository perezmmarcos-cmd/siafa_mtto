package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class SqlScoringPld implements Serializable {

	private Long   idProsOper;
	private Double pesoLocalidad;
	private Double pesoOcupacion;
	private Double pesoActividad;
	private Double pesoNacionalidad;
	private Double pesoVehiculo;
	private Double pesoEdad;
	
	public SqlScoringPld(){
	}

	public SqlScoringPld(Long idProsOper,
			Double pesoLocalidad, Double pesoOcupacion, Double pesoActividad,
			Double pesoNacionalidad, Double pesoVehiculo, Double pesoEdad) {
		super();
		this.idProsOper = idProsOper;
		this.pesoLocalidad = pesoLocalidad;
		this.pesoOcupacion = pesoOcupacion;
		this.pesoActividad = pesoActividad;
		this.pesoNacionalidad = pesoNacionalidad;
		this.pesoVehiculo = pesoVehiculo;
		this.pesoEdad = pesoEdad;
	}
	
	public Double getPesoEdad() {
		return pesoEdad;
	}

	public void setPesoEdad(Double pesoEdad) {
		this.pesoEdad = pesoEdad;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public Double getPesoLocalidad() {
		return pesoLocalidad;
	}

	public void setPesoLocalidad(Double pesoLocalidad) {
		this.pesoLocalidad = pesoLocalidad;
	}

	public Double getPesoOcupacion() {
		return pesoOcupacion;
	}

	public void setPesoOcupacion(Double pesoOcupacion) {
		this.pesoOcupacion = pesoOcupacion;
	}

	public Double getPesoActividad() {
		return pesoActividad;
	}

	public void setPesoActividad(Double pesoActividad) {
		this.pesoActividad = pesoActividad;
	}

	public Double getPesoNacionalidad() {
		return pesoNacionalidad;
	}

	public void setPesoNacionalidad(Double pesoNacionalidad) {
		this.pesoNacionalidad = pesoNacionalidad;
	}

	public Double getPesoVehiculo() {
		return pesoVehiculo;
	}

	public void setPesoVehiculo(Double pesoVehiculo) {
		this.pesoVehiculo = pesoVehiculo;
	}
	
}
