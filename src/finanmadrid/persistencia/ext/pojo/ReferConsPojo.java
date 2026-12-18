package finanmadrid.persistencia.ext.pojo;

public class ReferConsPojo implements java.io.Serializable{
	
	private String nombre;
	private String parentTitular;
	private String telef;
	private String tipo;
	
	
	
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getParentTitular() {
		return parentTitular;
	}
	public void setParentTitular(String parentTitular) {
		this.parentTitular = parentTitular;
	}
	public String getTelef() {
		return telef;
	}
	public void setTelef(String telef) {
		this.telef = telef;
	}
	public String getTipo() {
		return tipo;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

}
