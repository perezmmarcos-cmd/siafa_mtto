package finanmadrid.dominio.operaciones;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface OperacionService {

	/**
	 * Valida referencia, en caso de que se a correcta regresa un objeto OPERACIONES
	 * 
	 * @param referencia
	 * @return
	 * @throws ValidationException
	 * @throws FinanMadridException
	 */
	public Long obtenerOperacion(String referencia) throws ValidationException,FinanMadridException ;
	
}