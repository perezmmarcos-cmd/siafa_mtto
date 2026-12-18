package finanmadrid.forms.cobranza.masivo;

import java.util.List;

import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.forms.apertura.pfisicas.InfLaboralForm;

@SuppressWarnings("serial")
public class LaboralesCobranzaReestructuraForm extends InfLaboralForm   {
	
	private String mensajeLaborales;
	
	private Double brutosTxt;
	private Double netoTxt;
	private Double variableTxt;
	private Double otrosIngresosTxt;
	private String ingresoBienRaizOtroConceptoTxt;
	private String ingresoOtroConceptoTxt;

	private Long cboEmpleoInegi;
	private List<NombreValor> listaClienteEmpleado;

	
	private Long cboActividadCnbv;
	private List<NombreValor> listaActividadCnbv;

	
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
	public String getIngresoBienRaizOtroConceptoTxt() {
		return ingresoBienRaizOtroConceptoTxt;
	}
	public void setIngresoBienRaizOtroConceptoTxt(
			String ingresoBienRaizOtroConceptoTxt) {
		this.ingresoBienRaizOtroConceptoTxt = ingresoBienRaizOtroConceptoTxt;
	}
	public String getIngresoOtroConceptoTxt() {
		return ingresoOtroConceptoTxt;
	}
	public void setIngresoOtroConceptoTxt(String ingresoOtroConceptoTxt) {
		this.ingresoOtroConceptoTxt = ingresoOtroConceptoTxt;
	}
	public String getMensajeLaborales() {
		return mensajeLaborales;
	}
	public void setMensajeLaborales(String mensajeLaborales) {
		this.mensajeLaborales = mensajeLaborales;
	}
	public Long getCboEmpleoInegi() {
		return cboEmpleoInegi;
	}
	public void setCboEmpleoInegi(Long cboEmpleoInegi) {
		this.cboEmpleoInegi = cboEmpleoInegi;
	}
	public List<NombreValor> getListaClienteEmpleado() {
		return listaClienteEmpleado;
	}
	public void setListaClienteEmpleado(List<NombreValor> listaClienteEmpleado) {
		this.listaClienteEmpleado = listaClienteEmpleado;
	}
	public Long getCboActividadCnbv() {
		return cboActividadCnbv;
	}
	public void setCboActividadCnbv(Long cboActividadCnbv) {
		this.cboActividadCnbv = cboActividadCnbv;
	}
	public List<NombreValor> getListaActividadCnbv() {
		return listaActividadCnbv;
	}
	public void setListaActividadCnbv(List<NombreValor> listaActividadCnbv) {
		this.listaActividadCnbv = listaActividadCnbv;
	}
	
	
}
