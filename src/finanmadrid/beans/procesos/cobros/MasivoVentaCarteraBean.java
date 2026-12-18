package finanmadrid.beans.procesos.cobros;

public class MasivoVentaCarteraBean {
	
	private String contrato;
	private String determinanteGuardarDato;

	public MasivoVentaCarteraBean() {
	}

	public MasivoVentaCarteraBean(String contrato, String determinanteGuardarDato) {
		super();
		this.contrato = contrato;
		this.determinanteGuardarDato = determinanteGuardarDato;
	}

	public String getContrato() {
		return contrato;
	}

	public void setContrato(String contrato) {
		this.contrato = contrato;
	}

	public String getDeterminanteGuardarDato() {
		return determinanteGuardarDato;
	}

	public void setDeterminanteGuardarDato(String determinanteGuardarDato) {
		this.determinanteGuardarDato = determinanteGuardarDato;
	}
}


