package finanmadrid.beans.procesos.localizadores;

public class MasivoLocalizadoresInstaladosBean {
	
	private String contrato;
	private Long   estatus;
	private String fecha;
	private String usuario;
	private String password;
	
	private String determinanteGuardarDato;
	
	public MasivoLocalizadoresInstaladosBean() {

	}

	public MasivoLocalizadoresInstaladosBean(String contrato, Long estatus, String fecha, String usuario,
			String password, String determinanteGuardarDato) {
		super();
		this.contrato = contrato;
		this.estatus = estatus;
		this.fecha = fecha;
		this.usuario = usuario;
		this.password = password;
		this.determinanteGuardarDato = determinanteGuardarDato;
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

	public String getContrato() {
		return contrato;
	}

	public void setContrato(String contrato) {
		this.contrato = contrato;
	}

	public Long getEstatus() {
		return estatus;
	}

	public void setEstatus(Long estatus) {
		this.estatus = estatus;
	}

	public String getFecha() {
		return fecha;
	}

	public void setFecha(String fecha) {
		this.fecha = fecha;
	}

	public String getDeterminanteGuardarDato() {
		return determinanteGuardarDato;
	}

	public void setDeterminanteGuardarDato(String determinanteGuardarDato) {
		this.determinanteGuardarDato = determinanteGuardarDato;
	}
	
}


