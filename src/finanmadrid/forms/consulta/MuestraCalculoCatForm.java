package finanmadrid.forms.consulta;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.FmatfTControlCatPonderado;
import finanmadrid.persistencia.pojo.FmatfTTasaPromedio;

@SuppressWarnings("serial")
public class MuestraCalculoCatForm extends BaseForm {

	private String txtMonto;
	private String txtMensualidad;
	private String txtMeses;
	private String txtCat;
	private String txtTasa;
	private Double catPromedio;
	private Double tasaPromedio;
	private List<FmatfTTasaPromedio> lstTasas;
	
	private List<FmatfTControlCatPonderado> fmatfTControlCatPonderadoList;
	
	private Double catPromedioConsumo;
	private Double catPromedioComercial;

	private Double tasaPromedioConsumo;
	private Double tasaPromedioComercial;

	private Long numeroContratosConsumo;
	private Long numeroContratosComercial;
	
	private Double catPonderadoConsumo;
	private Double catPonderadoComercial;
	
	private String mensajePeriodoNoValido;
	
	public void reset(){
		super.reset();
		txtMonto = null;
		txtMensualidad = null;
		txtMeses = null;
		txtCat = null;
		txtTasa = null;

	}
	
	public String getMensajePeriodoNoValido() {
		return mensajePeriodoNoValido;
	}

	public void setMensajePeriodoNoValido(String mensajePeriodoNoValido) {
		this.mensajePeriodoNoValido = mensajePeriodoNoValido;
	}

	public List<FmatfTControlCatPonderado> getFmatfTControlCatPonderadoList() {
		if(fmatfTControlCatPonderadoList==null){
			fmatfTControlCatPonderadoList = new ArrayList<FmatfTControlCatPonderado>();
		}
		return fmatfTControlCatPonderadoList;
	}

	public void setFmatfTControlCatPonderadoList(
			List<FmatfTControlCatPonderado> fmatfTControlCatPonderadoList) {
		this.fmatfTControlCatPonderadoList = fmatfTControlCatPonderadoList;
	}

	public Long getNumeroContratosConsumo() {
		return numeroContratosConsumo;
	}

	public void setNumeroContratosConsumo(Long numeroContratosConsumo) {
		this.numeroContratosConsumo = numeroContratosConsumo;
	}

	public Long getNumeroContratosComercial() {
		return numeroContratosComercial;
	}

	public void setNumeroContratosComercial(Long numeroContratosComercial) {
		this.numeroContratosComercial = numeroContratosComercial;
	}

	public Double getCatPonderadoConsumo() {
		return catPonderadoConsumo;
	}

	public void setCatPonderadoConsumo(Double catPonderadoConsumo) {
		this.catPonderadoConsumo = catPonderadoConsumo;
	}

	public Double getCatPonderadoComercial() {
		return catPonderadoComercial;
	}

	public void setCatPonderadoComercial(Double catPonderadoComercial) {
		this.catPonderadoComercial = catPonderadoComercial;
	}

	public Double getCatPromedioConsumo() {
		return catPromedioConsumo;
	}

	public void setCatPromedioConsumo(Double catPromedioConsumo) {
		this.catPromedioConsumo = catPromedioConsumo;
	}

	public Double getTasaPromedioConsumo() {
		return tasaPromedioConsumo;
	}

	public void setTasaPromedioConsumo(Double tasaPromedioConsumo) {
		this.tasaPromedioConsumo = tasaPromedioConsumo;
	}

	public Double getCatPromedioComercial() {
		return catPromedioComercial;
	}

	public void setCatPromedioComercial(Double catPromedioComercial) {
		this.catPromedioComercial = catPromedioComercial;
	}

	public Double getTasaPromedioComercial() {
		return tasaPromedioComercial;
	}

	public void setTasaPromedioComercial(Double tasaPromedioComercial) {
		this.tasaPromedioComercial = tasaPromedioComercial;
	}


	public String getTxtMonto() {
		return txtMonto;
	}

	public void setTxtMonto(String txtMonto) {
		this.txtMonto = txtMonto;
	}

	public String getTxtMensualidad() {
		return txtMensualidad;
	}

	public void setTxtMensualidad(String txtMensualidad) {
		this.txtMensualidad = txtMensualidad;
	}

	public String getTxtMeses() {
		return txtMeses;
	}

	public void setTxtMeses(String txtMeses) {
		this.txtMeses = txtMeses;
	}

	public String getTxtCat() {
		return txtCat;
	}

	public void setTxtCat(String txtCat) {
		this.txtCat = txtCat;
	}

	public String getTxtTasa() {
		return txtTasa;
	}

	public void setTxtTasa(String txtTasa) {
		this.txtTasa = txtTasa;
	}

	public List<FmatfTTasaPromedio> getLstTasas() {
		return lstTasas;
	}

	public void setLstTasas(List<FmatfTTasaPromedio> lstTasas) {
		this.lstTasas = lstTasas;
	}

	public Double getCatPromedio() {
		return catPromedio;
	}

	public void setCatPromedio(Double catPromedio) {
		this.catPromedio = catPromedio;
	}

	public Double getTasaPromedio() {
		return tasaPromedio;
	}

	public void setTasaPromedio(Double tasaPromedio) {
		this.tasaPromedio = tasaPromedio;
	}
	
}
