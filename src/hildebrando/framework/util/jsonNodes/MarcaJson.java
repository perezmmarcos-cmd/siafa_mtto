package hildebrando.framework.util.jsonNodes;

import java.util.List;

public class MarcaJson 
{
	private Long cveMarca;
	private String descripcion;
	private List<ModelJson>models;
	private List<RamoJson> ramos;
	
	public Long getCveMarca() {
		return cveMarca;
	}
	public void setCveMarca(Long cveMarca) {
		this.cveMarca = cveMarca;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public List<ModelJson> getModels() {
		return models;
	}
	public void setModels(List<ModelJson> models) {
		this.models = models;
	}
	public List<RamoJson> getRamos() {
		return ramos;
	}
	public void setRamos(List<RamoJson> ramos) {
		this.ramos = ramos;
	}
}
