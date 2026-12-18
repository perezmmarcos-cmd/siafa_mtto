package finanmadrid.dominio.regulatorios.calificacion;

import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.reportes.SqlConsultaCobranza;
import finanmadrid.persistencia.pojo.reportes.SqlConsultaContratosComercial;
import finanmadrid.persistencia.pojo.reportes.SqlConsultaContratosConsumo;
import finanmadrid.persistencia.pojo.reportes.SqlConsultaInfoCarteraConsumo;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlInfoCarteraComercial;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface ConsultasCalificacionCarteraService {

	/**
	 * 
	 * @param idPeriodo
	 * @param idTipoCartera
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlConsultaCobranza> consultarResumenCalificacion(Long idPeriodo, Long idTipoCartera, Long idPropietario) throws FinanMadridException;
	
	
	/**
	 * @param idPeriodo
	 * @param tipo
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */

	public List<SqlInfoCarteraComercial> consultarInfoCarteraComercial(Long idPeriodo, Long tipo) throws FinanMadridException,ValidationException; 
	
	/**
	 * @param idPeriodo
	 * @param tipo
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public List<SqlConsultaInfoCarteraConsumo> consultarInfoCarteraConsumo(Long idPeriodo, Long tipo) throws FinanMadridException,ValidationException;
	
	/**
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public List<SqlConsultaContratosConsumo> consultarContratosConsumo(Long periodo) throws FinanMadridException,ValidationException;
	
	/**
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public List<SqlConsultaContratosComercial> consultarContratosComercial() throws FinanMadridException,ValidationException;

		
}
