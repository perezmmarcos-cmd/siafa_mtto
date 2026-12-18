package hildebrando.framework.util.jsonNodes;

import java.util.List;

public class TarifaJson 
{
	private String tarifa;
	private Long id;
	private List<CondicionJson> condiciones;
	private List<Long>planes;
	
	public String getTarifa() {
		return tarifa;
	}
	public void setTarifa(String tarifa) {
		this.tarifa = tarifa;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public List<CondicionJson> getCondiciones() {
		return condiciones;
	}
	public void setCondiciones(List<CondicionJson> condiciones) {
		this.condiciones = condiciones;
	}
	public List<Long> getPlanes() {
		return planes;
	}
	public void setPlanes(List<Long> planes) {
		this.planes = planes;
	}
}
