package finanmadrid.dominio.regulatorios.eprc.comercial;

import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCBaseComercial;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCComercial;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface ConsultasEPRCComercialService {

	
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlEPRCBaseComercial> consultarBaseCalculoComercial(final Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlEPRCBaseComercial> consultarBaseCalculoComercialCi(final Long idPeriodo) throws FinanMadridException;	
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlEPRCBaseComercial> consultarBaseCalculoComercialIpanFn(final Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlEPRCBaseComercial> consultarBaseCalculoComercialIpanCi(final Long idPeriodo) throws FinanMadridException;	
	
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlEPRCComercial> consultaEPRCCComercial(final Long idPeriodo) throws FinanMadridException;
}
