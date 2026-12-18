package finanmadrid.beans.cobranza;

public class FallidosMasivaCobranzaBean {
	
	private String credito;
	private String cliente;
	private String cartera;
	private String etapa;
	private String tipoFallido;
	private String propietario;
	private String determinanteGuardarDato;

	
	public FallidosMasivaCobranzaBean() {

	}

	

	public String getDeterminanteGuardarDato() {
		return determinanteGuardarDato;
	}



	public void setDeterminanteGuardarDato(String determinanteGuardarDato) {
		this.determinanteGuardarDato = determinanteGuardarDato;
	}



	public String getCredito() {
		return credito;
	}


	public void setCredito(String credito) {
		this.credito = credito;
	}


	public String getCliente() {
		return cliente;
	}


	public void setCliente(String cliente) {
		this.cliente = cliente;
	}


	public String getCartera() {
		return cartera;
	}


	public void setCartera(String cartera) {
		this.cartera = cartera;
	}


	public String getEtapa() {
		return etapa;
	}


	public void setEtapa(String etapa) {
		this.etapa = etapa;
	}


	public String getTipoFallido() {
		return tipoFallido;
	}


	public void setTipoFallido(String tipoFallido) {
		this.tipoFallido = tipoFallido;
	}


	public String getPropietario() {
		return propietario;
	}


	public void setPropietario(String propietario) {
		this.propietario = propietario;
	}
	
	
}


