package finanmadrid.forms.autorizaciones.buro;

import finanmadrid.forms.autorizaciones.AutorizacionBaseForm;
import finanmadrid.persistencia.pojo.CatParametros;

public class PasswordBuroDeCreditoForm extends AutorizacionBaseForm {
	private static final long serialVersionUID = 1L;
	
	private CatParametros nuevaContrasenia;
	private String contrasenaActual;
	private String contrasenaActualConfirmacion;
	private String contrasenaAnterior;
	
	public void reset(){
		this.contrasenaActual = null;
		this.contrasenaActualConfirmacion = null; 
		this.contrasenaAnterior = null; 
	}
	
	public String getContrasenaActual() {
		return contrasenaActual;
	}
	public void setContrasenaActual(String contrasena) {
		this.contrasenaActual = contrasena;
	}
	
	public String getContrasenaActualConfirmacion() {
		return contrasenaActualConfirmacion;
	}
	public void setContrasenaActualConfirmacion(String contrasena) {
		this.contrasenaActualConfirmacion = contrasena;
	}

	public String getContrasenaAnterior() {
		return contrasenaAnterior;
	}
	public void setContrasenaAnterior(String contrasena) {
		this.contrasenaAnterior = contrasena;
	}

	public CatParametros getNuevaContrasenia() {
		if (nuevaContrasenia == null){
			nuevaContrasenia = new CatParametros();
		}
		return nuevaContrasenia;
	}

	public void setNuevaContrasenia(CatParametros nuevaContrasenia) {
		this.nuevaContrasenia = nuevaContrasenia;
	}
	
}
