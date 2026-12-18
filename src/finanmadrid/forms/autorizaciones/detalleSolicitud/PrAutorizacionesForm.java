package finanmadrid.forms.autorizaciones.detalleSolicitud;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.BaseForm;

public class PrAutorizacionesForm extends BaseForm {
	private Long idProsOper;
	private Long comboPr;
	private List<ClaveDescripcion> listaPr;
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public Long getComboPr() {
		return comboPr;
	}
	public void setComboPr(Long comboPr) {
		this.comboPr = comboPr;
	}
	public List<ClaveDescripcion> getListaPr() {
		if(listaPr == null){
			listaPr = new ArrayList<ClaveDescripcion>();
		}
		return listaPr;
	}
	public void setListaPr(List<ClaveDescripcion> listaPr) {
		this.listaPr = listaPr;
	}
	
	
	
	
}
