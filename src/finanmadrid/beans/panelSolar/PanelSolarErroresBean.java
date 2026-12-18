package finanmadrid.beans.panelSolar;

public class PanelSolarErroresBean {
	
	private String numero;
	private String noExistenDatos;
	private String contratoNoExiste;
	private String estatusEsInvalido;
	private String montoReservaInvalido;
	private String noSeTraspasa;
	private String propietarioInvalido;
	private String errorGeneral;
	
	
	public PanelSolarErroresBean() {

	}
	
	public String getPropietarioInvalido() {
		return propietarioInvalido;
	}

	public void setPropietarioInvalido(String propietarioInvalido) {
		this.propietarioInvalido = propietarioInvalido;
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

	public String getEstatusEsInvalido() {
		return estatusEsInvalido;
	}

	public void setEstatusEsInvalido(String estatusEsInvalido) {
		this.estatusEsInvalido = estatusEsInvalido;
	}

	public String getMontoReservaInvalido() {
		return montoReservaInvalido;
	}

	public void setMontoReservaInvalido(String montoReservaInvalido) {
		this.montoReservaInvalido = montoReservaInvalido;
	}

	public String getNoSeTraspasa() {
		return noSeTraspasa;
	}

	public void setNoSeTraspasa(String noSeTraspasa) {
		this.noSeTraspasa = noSeTraspasa;
	}

	public String getErrorGeneral() {
		return errorGeneral;
	}

	public void setErrorGeneral(String errorGeneral) {
		this.errorGeneral = errorGeneral;
	}
	
}


