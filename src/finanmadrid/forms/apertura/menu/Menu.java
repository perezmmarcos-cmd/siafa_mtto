package finanmadrid.forms.apertura.menu;

import org.apache.struts.validator.ValidatorForm;

import finanmadrid.bo.VO.ValueObject;

public class Menu extends ValidatorForm implements ValueObject 
{
	private static final long serialVersionUID = 1L;
	private String link = "";
	private String descripcion = "";
	private String imagen = "";
	private String seleccionado = "";
	
	private String tag = "";

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getImagen() {
		return imagen;
	}

	public void setImagen(String imagen) {
		this.imagen = imagen;
	}

	public String getLink() {
		return link;
	}

	public void setLink(String link) {
		this.link = link;
	}

	public String getSeleccionado() {
		return seleccionado;
	}

	public void setSeleccionado(String seleccionado) {
		this.seleccionado = seleccionado;
	}

	public String getTag() {
		return tag;
	}

	public void setTag(String tag) {
		this.tag = tag;
	}
	
}
