package hildebrando.framework.util.jsonNodes;

import java.util.List;

public class RamoJson 
{
	private Long cveRamo;
	private String descripcion;
	private List<TipoVehiculoJson> tiposVehiculo;
	
	public Long getCveRamo() {
		return cveRamo;
	}
	public void setCveRamo(Long cveRamo) {
		this.cveRamo = cveRamo;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public List<TipoVehiculoJson> getTiposVehiculo() {
		return tiposVehiculo;
	}
	public void setTiposVehiculo(List<TipoVehiculoJson> tiposVehiculo) {
		this.tiposVehiculo = tiposVehiculo;
	}
}
