package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class Carte3Id implements Serializable{
	private static final long serialVersionUID = 1L;
	private Short idCartera;
	private String detalle;
	
	public Short getIdCartera() {
		return idCartera;
	}
	public void setIdCartera(Short idCartera) {
		this.idCartera = idCartera;
	}
	public String getDetalle() {
		return detalle;
	}
	public void setDetalle(String detalle) {
		this.detalle = detalle;
	}

}
