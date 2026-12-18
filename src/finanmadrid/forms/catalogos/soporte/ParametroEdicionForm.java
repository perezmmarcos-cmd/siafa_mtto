package finanmadrid.forms.catalogos.soporte;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.forms.catalogos.CatalogosSiafaForm;
import finanmadrid.persistencia.pojo.CatParametros;

/**
 * 
 * @author AMARROQUIN
 * @since 20180531
 * 
 */
@SuppressWarnings("serial")
public class ParametroEdicionForm extends CatalogosSiafaForm {

	private Long idParametro;
	private String valor;
	private String descripcion;
	
	private Boolean guardarExito;
	
	private List<CatParametros> parametrosList = new ArrayList<CatParametros>();
	
	
	public ParametroEdicionForm() {
		super();
	}

	public ParametroEdicionForm(Long idParametro, String valor, String descripcion) {
		super();
		this.idParametro = idParametro;
		this.valor = valor;
		this.descripcion = descripcion;
	}
	
	public ParametroEdicionForm(Long idParametro, String valor, String descripcion, List<CatParametros> parametrosList) {
		super();
		this.idParametro = idParametro;
		this.valor = valor;
		this.descripcion = descripcion;
		this.parametrosList = parametrosList;
	}
	
	public void reset(){
		this.idParametro = null;
		this.valor = null;
		this.descripcion = null;
		this.parametrosList = new ArrayList<CatParametros>();
	}

	public Long getIdParametro() {
		return idParametro;
	}

	public void setIdParametro(Long idParametro) {
		this.idParametro = idParametro;
	}

	public String getValor() {
		return valor;
	}

	public void setValor(String valor) {
		this.valor = valor;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public List<CatParametros> getParametrosList() {
		return parametrosList;
	}

	public void setParametrosList(List<CatParametros> parametrosList) {
		this.parametrosList = parametrosList;
	}

	public Boolean getGuardarExito() {
		return guardarExito;
	}

	public void setGuardarExito(Boolean guardarExito) {
		this.guardarExito = guardarExito;
	}

	
}
