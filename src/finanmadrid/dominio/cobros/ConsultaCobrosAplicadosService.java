package finanmadrid.dominio.cobros;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.cobros.SqlDatosOperacionCobro;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface ConsultaCobrosAplicadosService {

	/**
	 * 
	 * @param idOper
	 * @return
	 * @throws FinanMadridException
	 */
	public SqlDatosOperacionCobro consultarDispersionCobranza(final Long idOper) throws FinanMadridException;
	
}
