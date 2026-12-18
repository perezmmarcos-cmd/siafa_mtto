package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class FmatfTBitOperacionesPend implements Serializable {

	private String contrato;
	private String usuario;
	
	
	public FmatfTBitOperacionesPend() {
		super();
		this.contrato = "";
		this.usuario = "";
	}
	public String getContrato() {
		return contrato;
	}
	public void setContrato(String contrato) {
		this.contrato = contrato;
	}
	public String getUsuario() {
		return usuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	
	
}
