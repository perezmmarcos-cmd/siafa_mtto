package finanmadrid.persistencia.pojo.pucBuc.creditos;

public class InformacionCredito implements java.io.Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 7640529941225046545L;
	String codigoCredito;
	String montoSolicitado;
	Origen origen;
	
	Integer Plazo;



	public String getCodigoCredito() {
		return codigoCredito;
	}

	public void setCodigoCredito(String codigoCredito) {
		this.codigoCredito = codigoCredito;
	}

	public String getMontoSolicitado() {
		return montoSolicitado;
	}

	public void setMontoSolicitado(String montoSolicitado) {
		this.montoSolicitado = montoSolicitado;
	}

	public Origen getOrigen() {
		return origen;
	}

	public void setOrigen(Origen origen) {
		this.origen = origen;
	}

	public Integer getPlazo() {
		return Plazo;
	}

	public void setPlazo(Integer plazo) {
		Plazo = plazo;
	}
	
	
}
