package finanmadrid.dominio.servicios.ws.schema;

/**
 * Representación 
 * @author MPM
 */
public class RespuestaLlamada {
	private String descripcion;
	private long 	   codRespuesta;
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public long getRespuesta() {
		return codRespuesta;
	}
	public void setRespuesta(long respuesta) {
		this.codRespuesta = respuesta;
	}
	
	
	
}