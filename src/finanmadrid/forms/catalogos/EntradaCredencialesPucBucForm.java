package finanmadrid.forms.catalogos;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.forms.index.IndexForm;
import finanmadrid.persistencia.pojo.FmatfTBitacPreguntasSesion;
import finanmadrid.persistencia.pojo.FmatfTCatPreguntasSesion;

@SuppressWarnings("serial")
public class EntradaCredencialesPucBucForm extends IndexForm{
	
	private String usuario;
	private String password;
	private String mensajeValidado;
	
	public String getMensajeValidado() {
		return mensajeValidado;
	}
	public void setMensajeValidado(String mensajeValidado) {
		this.mensajeValidado = mensajeValidado;
	}
	public String getUsuario() {
		return usuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
	
	
}
