package finanmadrid.beans.cobranza;

public class FallidosCargaFormatoErroresBean {
	
	private String numero;
	private String NO_EXISTEN_DATOS;
	private String CONTRATO_NO_EXISTE;
	private String ESTATUS_ES_INVALIDO;
	private String TIPO_FALLIDO;
	private String NO_SE_TRASPASA;
	
	
	public FallidosCargaFormatoErroresBean() {

	}
	
	
	
	public String getNumero() {
		return numero;
	}



	public void setNumero(String numero) {
		this.numero = numero;
	}



	public String getTIPO_FALLIDO() {
		return TIPO_FALLIDO;
	}

	public void setTIPO_FALLIDO(String tIPOFALLIDO) {
		TIPO_FALLIDO = tIPOFALLIDO;
	}

	public String getNO_SE_TRASPASA() {
		return NO_SE_TRASPASA;
	}

	public void setNO_SE_TRASPASA(String nOSETRASPASA) {
		NO_SE_TRASPASA = nOSETRASPASA;
	}

	public String getNO_EXISTEN_DATOS() {
		return NO_EXISTEN_DATOS;
	}

	public void setNO_EXISTEN_DATOS(String nOEXISTENDATOS) {
		NO_EXISTEN_DATOS = nOEXISTENDATOS;
	}

	public String getCONTRATO_NO_EXISTE() {
		return CONTRATO_NO_EXISTE;
	}

	public void setCONTRATO_NO_EXISTE(String cONTRATONOEXISTE) {
		CONTRATO_NO_EXISTE = cONTRATONOEXISTE;
	}

	public String getESTATUS_ES_INVALIDO() {
		return ESTATUS_ES_INVALIDO;
	}

	public void setESTATUS_ES_INVALIDO(String eSTATUSESINVALIDO) {
		ESTATUS_ES_INVALIDO = eSTATUSESINVALIDO;
	}

	
}


