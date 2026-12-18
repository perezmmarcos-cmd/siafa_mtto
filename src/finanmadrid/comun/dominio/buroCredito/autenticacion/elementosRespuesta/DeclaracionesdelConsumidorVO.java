package finanmadrid.comun.dominio.buroCredito.autenticacion.elementosRespuesta;

import java.io.Serializable;

public class DeclaracionesdelConsumidorVO implements Serializable {

	private static final long serialVersionUID = -1642276860114889020L;

	public DeclaracionesdelConsumidorVO() {
		super();
	}

	private String longituddelaDeclaracion;
	private String declaraciondelConsumidor;
	
	
	public String getDeclaraciondelConsumidor() {
		return declaraciondelConsumidor;
	}
	public void setDeclaraciondelConsumidor(String declaraciondelConsumidor) {
		this.declaraciondelConsumidor = declaraciondelConsumidor;
	}
	public String getLongituddelaDeclaracion() {
		return longituddelaDeclaracion;
	}
	public void setLongituddelaDeclaracion(String longituddelaDeclaracion) {
		this.longituddelaDeclaracion = longituddelaDeclaracion;
	}
	
}
