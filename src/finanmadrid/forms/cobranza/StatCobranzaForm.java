package finanmadrid.forms.cobranza;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.BaseForm;

public class StatCobranzaForm extends BaseForm {
	private static final long serialVersionUID = 1L;
	
	private Long cboPropietario;
	private List<ClaveDescripcion> lstPropietario;
	
	public Long getCboPropietario() {
		return cboPropietario;
	}
	public void setCboPropietario(Long cboPropietario) {
		this.cboPropietario = cboPropietario;
	}
	public List<ClaveDescripcion> getLstPropietario() {
		if(lstPropietario == null){
			lstPropietario= new ArrayList<ClaveDescripcion>();
		}
		return lstPropietario;
	}
	public void setLstPropietario(List<ClaveDescripcion> lstPropietario) {
		this.lstPropietario = lstPropietario;
	}
	
}
