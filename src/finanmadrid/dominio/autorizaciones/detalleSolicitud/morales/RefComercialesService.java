package finanmadrid.dominio.autorizaciones.detalleSolicitud.morales;

import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlRefComerciales;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface RefComercialesService {
	
	/**
	 * Regresa lista de referencias comerciales (sqlRefComerciales) filtrado por id de la solicitud
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlRefComerciales> consultaRefComerciales(final Long idProsOper) throws FinanMadridException;
		
}
