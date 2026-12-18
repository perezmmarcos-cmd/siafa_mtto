package finanmadrid.beans.procesos.cobros;

public class VentaCarteraErroresBean {
	
	private String numero;
	private String noExistenDatos;
	private String contratoNoExiste;
	private String propietarioNoFinanmadrid;
	private String congelamientoInexistente;

	public VentaCarteraErroresBean() {

	}

	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	public String getNoExistenDatos() {
		return noExistenDatos;
	}

	public void setNoExistenDatos(String noExistenDatos) {
		this.noExistenDatos = noExistenDatos;
	}

	public String getContratoNoExiste() {
		return contratoNoExiste;
	}

	public void setContratoNoExiste(String contratoNoExiste) {
		this.contratoNoExiste = contratoNoExiste;
	}

	public String getPropietarioNoFinanmadrid() {
		return propietarioNoFinanmadrid;
	}

	public void setPropietarioNoFinanmadrid(String propietarioNoFinanmadrid) {
		this.propietarioNoFinanmadrid = propietarioNoFinanmadrid;
	}

	public String getCongelamientoInexistente() {
		return congelamientoInexistente;
	}

	public void setCongelamientoInexistente(String congelamientoInexistente) {
		this.congelamientoInexistente = congelamientoInexistente;
	}
	
	
}
