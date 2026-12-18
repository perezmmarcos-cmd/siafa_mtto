package finanmadrid.dominio.servicios.ws.SixBell;

import finanmadrid.dominio.servicios.ws.schema.LlamadaInfoRequest;
import finanmadrid.dominio.servicios.ws.schema.LlamadaInfoResponse;
//import com.autentia.tutoriales.spring.ws.entity.BooksInfoResponse;

/**
 * Tratamiento de una petición de búsqueda 
 * @author 
 */
public interface IRequestProcessorLlamadas {
	/**
	 * Procesa la petición de consulta
	 * @param request Datos de la consulta
	 * @return Devuelve la respuesta
	 */
//	public BooksInfoResponse process(BooksInfoRequest request);
	public LlamadaInfoResponse process(LlamadaInfoRequest request);
	
}