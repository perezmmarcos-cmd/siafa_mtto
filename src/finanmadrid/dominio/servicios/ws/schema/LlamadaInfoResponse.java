package finanmadrid.dominio.servicios.ws.schema;

/**
 * Representación la respuesta a una petición 
 * @author 
 */
public class LlamadaInfoResponse {
	private java.util.ArrayList<RespuestaLlamada> respuesta;
	
	public LlamadaInfoResponse(){
		this.respuesta = new java.util.ArrayList<RespuestaLlamada>();
	}

	public void addRespuesta(RespuestaLlamada detRespuesta){
		this.respuesta.add(detRespuesta);
	}
	
	public java.util.List<RespuestaLlamada> getrespuesta() {
		return this.respuesta;
	}
}