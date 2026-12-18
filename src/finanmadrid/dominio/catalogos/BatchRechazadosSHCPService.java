package finanmadrid.dominio.catalogos;

import java.io.InputStream;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface BatchRechazadosSHCPService {

	/**
	 * 
	 * @param nombreArchivo
	 * @param contenido
	 * @param idUsuario
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void cargarRechazadosSHCP(String nombreArchivo, InputStream contenido, Long idUsuario) throws FinanMadridException, ValidationException;
	
}
