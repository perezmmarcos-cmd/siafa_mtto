package hildebrando.framework.util.jsonNodes;

import java.util.List;


public class ModelJson 
{
	private Long cveModelo;
	private Long cveMarca;
	private Long cveTipoVehiculo;
	private Long anio;
	private RamoJson ramo;
	private String descripcion;
	private List<SeguroJson> seguros;
	
	public Long getCveModelo() {
		return cveModelo;
	}
	public void setCveModelo(Long cveModelo) {
		this.cveModelo = cveModelo;
	}
	public Long getAnio() {
		return anio;
	}
	public void setAnio(Long anio) {
		this.anio = anio;
	}
	public RamoJson getRamo() {
		return ramo;
	}
	public void setRamo(RamoJson ramo) {
		this.ramo = ramo;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public Long getCveMarca() {
		return cveMarca;
	}
	public void setCveMarca(Long cveMarca) {
		this.cveMarca = cveMarca;
	}
	public Long getCveTipoVehiculo() {
		return cveTipoVehiculo;
	}
	public void setCveTipoVehiculo(Long cveTipoVehiculo) {
		this.cveTipoVehiculo = cveTipoVehiculo;
	}
	public List<SeguroJson> getSeguros() {
		return seguros;
	}
	public void setSeguros(List<SeguroJson> seguros) {
		this.seguros = seguros;
	}
}
