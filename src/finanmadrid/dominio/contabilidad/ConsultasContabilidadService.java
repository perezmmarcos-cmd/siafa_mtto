package finanmadrid.dominio.contabilidad;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlProvisionIntereses;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface ConsultasContabilidadService {

	/**
	 * 
	 * @param idOper
	 * @param numeroRecibo
	 * @return
	 * @throws FinanMadridException
	 */
	public SqlProvisionIntereses consultarSaldoInteres(final Long idOper, final Long numeroRecibo) throws FinanMadridException;
	
}
