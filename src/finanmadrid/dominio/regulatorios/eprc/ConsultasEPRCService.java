package finanmadrid.dominio.regulatorios.eprc;

import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCResumen;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface ConsultasEPRCService {

	
	/**
	 * 
	 * @param tipoCartera
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlEPRCResumen> consultarResumenEPRC(Long tipoCartera, Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param tipoCartera
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlEPRCResumen> consultarResumenEPRCCi(Long tipoCartera, Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param tipoCartera
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlEPRCResumen> consultarResumenEPRCb(Long tipoCartera, Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param tipoCartera
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlEPRCResumen> consultarResumenEPRCCib(Long tipoCartera, Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param tipoCartera
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlEPRCResumen> consultarResumenEPRCTodos(Long tipoCartera, Long idPeriodo, Long idPropietario) throws FinanMadridException;
	
}
