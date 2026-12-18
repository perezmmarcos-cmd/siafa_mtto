package finanmadrid.forms.autorizaciones;

import finanmadrid.persistencia.pojo.CatPerfiles;



public class AutorizacionesHomeForm extends AutorizacionBaseForm {

	private static final long serialVersionUID = 1L;

	private CatPerfiles perfilAutorizaciones;
	private boolean facultadHabilitada;

	private Double  brutosTxt;
	private Double  netoTxt;
	private Double  variableTxt;
	private Double  otrosIngresosTxt;
	
	private String ingresoOtroConceptoTxt;
	private String ingresoBienRaizOtroConceptoTxt;
	
	
	
	
	public Double getBrutosTxt() {
		return brutosTxt;
	}

	public void setBrutosTxt(Double brutosTxt) {
		this.brutosTxt = brutosTxt;
	}

	public Double getNetoTxt() {
		return netoTxt;
	}

	public void setNetoTxt(Double netoTxt) {
		this.netoTxt = netoTxt;
	}

	public Double getVariableTxt() {
		return variableTxt;
	}

	public void setVariableTxt(Double variableTxt) {
		this.variableTxt = variableTxt;
	}

	public Double getOtrosIngresosTxt() {
		return otrosIngresosTxt;
	}

	public void setOtrosIngresosTxt(Double otrosIngresosTxt) {
		this.otrosIngresosTxt = otrosIngresosTxt;
	}

	public String getIngresoOtroConceptoTxt() {
		return ingresoOtroConceptoTxt;
	}

	public void setIngresoOtroConceptoTxt(String ingresoOtroConceptoTxt) {
		this.ingresoOtroConceptoTxt = ingresoOtroConceptoTxt;
	}

	public String getIngresoBienRaizOtroConceptoTxt() {
		return ingresoBienRaizOtroConceptoTxt;
	}

	public void setIngresoBienRaizOtroConceptoTxt(
			String ingresoBienRaizOtroConceptoTxt) {
		this.ingresoBienRaizOtroConceptoTxt = ingresoBienRaizOtroConceptoTxt;
	}

	public CatPerfiles getPerfilAutorizaciones() {
		if (perfilAutorizaciones == null){
			perfilAutorizaciones = new CatPerfiles();
		}
		return perfilAutorizaciones;
	}

	public void setPerfilAutorizaciones(CatPerfiles perfilAutorizaciones) {
		this.perfilAutorizaciones = perfilAutorizaciones;
	}

	public boolean isFacultadHabilitada() {
		return facultadHabilitada;
	}

	public void setFacultadHabilitada(boolean facultadHabilitada) {
		this.facultadHabilitada = facultadHabilitada;
	}
	
}
