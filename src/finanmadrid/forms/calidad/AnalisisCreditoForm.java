package finanmadrid.forms.calidad;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.autorizaciones.AutorizacionBaseForm;

public class AnalisisCreditoForm extends AutorizacionBaseForm {
	private static final long serialVersionUID = 1L;

	private Long idProsOper;
	private List<ClaveDescripcion> listaCausaAval;
	private List<ClaveDescripcion> listaEstudio;
	private List<ClaveDescripcion> listaVisitaOcular;
	private List<ClaveDescripcion> listaCausaRechazo;
	private List<ClaveDescripcion> listaQuienRecomienda;
	private List<ClaveDescripcion> listaCausaIncompleto;
	private List<ClaveDescripcion> listaAtribuibleComercial;
	
	
	private Long comboCausaAval;
	private Long comboEstudio;
	private Long comboVisitaOcular;
	private Long comboCausaRechazo;
	private Long comboQuienRecomienda;
	private Long comboCausaIncompleto;
	private Long comboAtribuibleComercial;

	
	
	
	public List<ClaveDescripcion> getListaAtribuibleComercial() {
		if(listaAtribuibleComercial == null){
			listaAtribuibleComercial = new ArrayList<ClaveDescripcion>();
		}
		return listaAtribuibleComercial;
	}
	public void setListaAtribuibleComercial(
			List<ClaveDescripcion> listaAtribuibleComercial) {
		this.listaAtribuibleComercial = listaAtribuibleComercial;
	}
	public Long getComboAtribuibleComercial() {
		return comboAtribuibleComercial;
	}
	public void setComboAtribuibleComercial(Long comboAtribuibleComercial) {
		this.comboAtribuibleComercial = comboAtribuibleComercial;
	}
	public List<ClaveDescripcion> getListaCausaIncompleto() {
		if(listaCausaIncompleto ==null){
			listaCausaIncompleto = new ArrayList<ClaveDescripcion>();
		}
		return listaCausaIncompleto;
	}
	public void setListaCausaIncompleto(List<ClaveDescripcion> listaCausaIncompleto) {
		this.listaCausaIncompleto = listaCausaIncompleto;
	}
	public Long getComboCausaIncompleto() {
		return comboCausaIncompleto;
	}
	public void setComboCausaIncompleto(Long comboCausaIncompleto) {
		this.comboCausaIncompleto = comboCausaIncompleto;
	}
	public Long getComboCausaAval() {
		return comboCausaAval;
	}
	public void setComboCausaAval(Long comboCausaAval) {
		this.comboCausaAval = comboCausaAval;
	}
	public Long getComboEstudio() {
		return comboEstudio;
	}
	public void setComboEstudio(Long comboEstudio) {
		this.comboEstudio = comboEstudio;
	}
	public Long getComboVisitaOcular() {
		return comboVisitaOcular;
	}
	public void setComboVisitaOcular(Long comboVisitaOcular) {
		this.comboVisitaOcular = comboVisitaOcular;
	}
	public Long getComboCausaRechazo() {
		return comboCausaRechazo;
	}
	public void setComboCausaRechazo(Long comboCausaRechazo) {
		this.comboCausaRechazo = comboCausaRechazo;
	}
	public Long getComboQuienRecomienda() {
		return comboQuienRecomienda;
	}
	public void setComboQuienRecomienda(Long comboQuienRecomienda) {
		this.comboQuienRecomienda = comboQuienRecomienda;
	}
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public List<ClaveDescripcion> getListaCausaAval() {
		if(listaCausaAval ==null){
			listaCausaAval =new ArrayList<ClaveDescripcion>();
		}
		return listaCausaAval;
	}
	public void setListaCausaAval(List<ClaveDescripcion> listaCausaAval) {
		this.listaCausaAval = listaCausaAval;
	}
	public List<ClaveDescripcion> getListaEstudio() {
		if(listaEstudio ==null){
			listaEstudio =new ArrayList<ClaveDescripcion>();
		}
		return listaEstudio;
	}
	public void setListaEstudio(List<ClaveDescripcion> listaEstudio) {
		this.listaEstudio = listaEstudio;
	}
	public List<ClaveDescripcion> getListaVisitaOcular() {
		if(listaVisitaOcular ==null){
			listaVisitaOcular =new ArrayList<ClaveDescripcion>();
		}
		return listaVisitaOcular;
	}
	public void setListaVisitaOcular(List<ClaveDescripcion> listaVisitaOcular) {
		this.listaVisitaOcular = listaVisitaOcular;
	}
	public List<ClaveDescripcion> getListaCausaRechazo() {
		if(listaCausaRechazo ==null){
			listaCausaRechazo =new ArrayList<ClaveDescripcion>();
		}
		return listaCausaRechazo;
	}
	public void setListaCausaRechazo(List<ClaveDescripcion> listaCausaRechazo) {
		this.listaCausaRechazo = listaCausaRechazo;
	}
	public List<ClaveDescripcion> getListaQuienRecomienda() {
		if(listaQuienRecomienda ==null){
			listaQuienRecomienda =new ArrayList<ClaveDescripcion>();
		}
		return listaQuienRecomienda;
	}
	public void setListaQuienRecomienda(
			List<ClaveDescripcion> listaQuienRecomienda) {
		this.listaQuienRecomienda = listaQuienRecomienda;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	

	
	
	
}