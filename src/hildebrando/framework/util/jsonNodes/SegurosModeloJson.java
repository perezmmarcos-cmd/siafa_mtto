package hildebrando.framework.util.jsonNodes;

import java.util.List;

public class SegurosModeloJson 
{
	private ModelJson model;
	private List<SeguroJson> seguros;

	public ModelJson getModel() {
		return model;
	}
	public void setModel(ModelJson model) {
		this.model = model;
	}
	public List<SeguroJson> getSeguros() {
		return seguros;
	}
	public void setSeguros(List<SeguroJson> seguros) {
		this.seguros = seguros;
	}
}
