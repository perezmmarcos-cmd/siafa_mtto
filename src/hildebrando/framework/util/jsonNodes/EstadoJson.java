package hildebrando.framework.util.jsonNodes;

import java.util.List;

public class EstadoJson 
{
	private Long cveEstado;
	private String descripcion;
	//private String abreviatura;
	private List<CiudadJson> ciudades;

	public Long getCveEstado() {
		return cveEstado;
	}
	public void setCveEstado(Long cveEstado) {
		this.cveEstado = cveEstado;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public List<CiudadJson> getCiudades() {
		return ciudades;
	}
	public void setCiudades(List<CiudadJson> ciudades) {
		this.ciudades = ciudades;
	}

}
