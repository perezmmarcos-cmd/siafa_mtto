package finanmadrid.forms.catalogos.tarifas;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.catalogos.CatalogosSiafaForm;

/**
 * 
 * @author AMARROQUIN
 * @since 20170914
 * 
 */
@SuppressWarnings("serial")
public class TarifaPlazosEdicionForm extends CatalogosSiafaForm {

	private Long cveTarifa;
	private Long modelo;
	private Long plazoMaximo;
	private Long plazoMinimo;
	
	private Long antiguedad;
	
	private List<ClaveDescripcion> modelosList = new ArrayList<ClaveDescripcion>();

	private Boolean guardarExito;
	
	public Long getCveTarifa() {
		return cveTarifa;
	}

	public void setCveTarifa(Long cveTarifa) {
		this.cveTarifa = cveTarifa;
	}

	public Long getModelo() {
		return modelo;
	}

	public void setModelo(Long modelo) {
		this.modelo = modelo;
	}

	public Long getPlazoMaximo() {
		return plazoMaximo;
	}

	public void setPlazoMaximo(Long plazoMaximo) {
		this.plazoMaximo = plazoMaximo;
	}

	public Long getPlazoMinimo() {
		return plazoMinimo;
	}

	public void setPlazoMinimo(Long plazoMinimo) {
		this.plazoMinimo = plazoMinimo;
	}

	public List<ClaveDescripcion> getModelosList() {
		return modelosList;
	}

	public void setModelosList(List<ClaveDescripcion> modelosList) {
		this.modelosList = modelosList;
	}

	public Long getAntiguedad() {
		return antiguedad;
	}

	public void setAntiguedad(Long antiguedad) {
		this.antiguedad = antiguedad;
	}

	public Boolean getGuardarExito() {
		return guardarExito;
	}

	public void setGuardarExito(Boolean guardarExito) {
		this.guardarExito = guardarExito;
	}

}
