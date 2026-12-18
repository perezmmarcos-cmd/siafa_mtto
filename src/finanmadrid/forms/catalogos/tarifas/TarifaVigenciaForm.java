package finanmadrid.forms.catalogos.tarifas;

import finanmadrid.forms.catalogos.CatalogosSiafaForm;

/**
 * 
 * @author AMARROQUIN
 * @since 20180629
 * 
 */
@SuppressWarnings("serial")
public class TarifaVigenciaForm extends CatalogosSiafaForm {

	private Long cveTarifa;
	private String fechaVigencia;

	private Boolean guardarExito;
	
	public Long getCveTarifa() {
		return cveTarifa;
	}

	public void setCveTarifa(Long cveTarifa) {
		this.cveTarifa = cveTarifa;
	}

	public String getFechaVigencia() {
		return fechaVigencia;
	}

	public void setFechaVigencia(String fechaVigencia) {
		this.fechaVigencia = fechaVigencia;
	}

	public Boolean getGuardarExito() {
		return guardarExito;
	}

	public void setGuardarExito(Boolean guardarExito) {
		this.guardarExito = guardarExito;
	}
	
}
