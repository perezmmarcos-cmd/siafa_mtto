package finanmadrid.beans.autorizaciones;

public class UsuarioBean {
	private String nombre, formaAutenticacion;

	/**
     * Reinicia todos los atributos a su valor default
     */
	public void reset(){
		nombre = null;			
		formaAutenticacion = null;
    }
	
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	public String getFormaAutenticacion() {
		return formaAutenticacion;
	}
	public void setFormaAutenticacion(String forma) {
		this.formaAutenticacion = forma;
	}
}
