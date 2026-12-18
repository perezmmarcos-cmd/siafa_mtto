package finanmadrid.forms.apertura.pmorales;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.BaseForm;

public class RegimenMoralesForm extends BaseForm{

	private Long comboRegimen;
	private List<ClaveDescripcion> listaRegimen;
	private Long comboCargoPuestoReal;
	private List<ClaveDescripcion> listaCargoPuestoReal ;
	
	private Long idProsOper;
	private Long idPersona;
	
	private String mensajeSalida;
	
	
	
	public String getMensajeSalida() {
		return mensajeSalida;
	}
	public void setMensajeSalida(String mensajeSalida) {
		this.mensajeSalida = mensajeSalida;
	}
	public Long getComboCargoPuestoReal() {
		return comboCargoPuestoReal;
	}
	public void setComboCargoPuestoReal(Long comboCargoPuestoReal) {
		this.comboCargoPuestoReal = comboCargoPuestoReal;
	}
	public List<ClaveDescripcion> getListaCargoPuestoReal() {
		if(listaCargoPuestoReal ==null){
			listaCargoPuestoReal = new ArrayList<ClaveDescripcion>();
		}
		return listaCargoPuestoReal;
	}
	public void setListaCargoPuestoReal(List<ClaveDescripcion> listaCargoPuestoReal) {
		this.listaCargoPuestoReal = listaCargoPuestoReal;
	}
	public Long getIdPersona() {
		return idPersona;
	}
	public void setIdPersona(Long idPersona) {
		this.idPersona = idPersona;
	}
	public Long getComboRegimen() {
		return comboRegimen;
	}
	public void setComboRegimen(Long comboRegimen) {
		this.comboRegimen = comboRegimen;
	}
	public List<ClaveDescripcion> getListaRegimen() {
		if(listaRegimen == null){
			listaRegimen = new ArrayList<ClaveDescripcion>();
		}
		return listaRegimen;
	}
	public void setListaRegimen(List<ClaveDescripcion> listaRegimen) {
		this.listaRegimen = listaRegimen;
	}
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	
	
	
	
}
