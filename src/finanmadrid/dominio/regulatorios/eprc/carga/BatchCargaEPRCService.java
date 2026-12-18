package finanmadrid.dominio.regulatorios.eprc.carga;
/**
 * @author jeanvega
 */
import java.io.InputStream;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface BatchCargaEPRCService {


	/**
	 * 
	 * @param periodo
	 * @param nombreArchivo
	 * @param contenido
	 * @param idUsuario
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void cargaBatchConsumo(Long periodo, String nombreArchivo, InputStream contenido, Long idUsuario) throws  FinanMadridException, ValidationException;
	
	/**
	 * 
	 * @param periodo
	 * @param nombreArchivo
	 * @param contenido
	 * @param idUsuario
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void cargaBatchComercial(Long periodo, String nombreArchivo, InputStream contenido, Long idUsuario) throws  FinanMadridException, ValidationException;
	
}
