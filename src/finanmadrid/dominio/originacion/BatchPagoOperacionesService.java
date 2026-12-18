package finanmadrid.dominio.originacion;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.CatUsuarios;


/**
 * 
 * @author AMARROQUIN
 *
 */
public interface BatchPagoOperacionesService {

	/**
	 * 
	 * @param idPeriodo
	 * @throws FinanMadridException
	 */
	public void cargarComprobantesPago(final String directorio, final CatUsuarios usuario) throws FinanMadridException, ValidationException;
	
}
