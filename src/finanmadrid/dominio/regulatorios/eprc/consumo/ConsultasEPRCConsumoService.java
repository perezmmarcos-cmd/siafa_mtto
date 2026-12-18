package finanmadrid.dominio.regulatorios.eprc.consumo;

import java.util.Date;
import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcConsumo;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCBaseConsumo;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCConsumo;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCConsumo2017;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCConsumo2017Previo;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCConsumoClientesContratos;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCHistoricos;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCm2017BaseConsumo;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface ConsultasEPRCConsumoService {

	
	
	/**
	 * 
	 * @param fechaFinPeriodo
	 * @param idPropietario
	 * @param tipoCartera
	 * @param estatusCartera
	 * @throws FinanMadridException
	 */
	public List<SqlEPRCBaseConsumo> consultarBaseCalculoConsumo(final Date fechaFinPeriodo, final Long idPropietario, final Long tipoCartera, final Long estatusCartera) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlEPRCBaseConsumo> consultarBaseCalculoConsumo(final Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCm2017BaseConsumo> consultarBaseCalculom2017(final Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @param idOper
	 * @return
	 * @throws FinanMadridException
	 */
	public finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCm2017BaseConsumo consultarBaseCalculom2017(final Long idPeriodo, final Long idOper) throws FinanMadridException;

	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCm2017BaseConsumo> consultarBaseCalculomCi2017(final Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @param idOper
	 * @return
	 * @throws FinanMadridException
	 */
	public finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCm2017BaseConsumo consultarBaseCalculomCi2017(final Long idPeriodo, final Long idOper) throws FinanMadridException;

	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCm2017BaseConsumo> consultarBaseCalculomBc2017(final Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @param idOper
	 * @return
	 * @throws FinanMadridException
	 */
	public finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCm2017BaseConsumo consultarBaseCalculomBcci2017(final Long idPeriodo, final Long idOper) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCm2017BaseConsumo> consultarBaseCalculomBcci2017(final Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @param idOper
	 * @return
	 * @throws FinanMadridException
	 */
	public finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCm2017BaseConsumo consultarBaseCalculomBc2017(final Long idPeriodo, final Long idOper) throws FinanMadridException;	
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlEPRCConsumo> consultaEPRCCm2012(final Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlEPRCConsumo2017> consultaEPRCCm2017(final Long idPeriodo, final Long idPropietario) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlEPRCConsumo2017> consultaEPRCCm2017Bc(final Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlEPRCConsumo2017Previo> consultaEPRCCm2017Previo(final Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlEPRCConsumoClientesContratos> consultaEPRCClientes(final Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @param idOper
	 * @return
	 * @throws FinanMadridException
	 */
	public SqlEPRCHistoricos consultarHistoricosReestructuras(final Long idPeriodo, final Long idOper) throws FinanMadridException;

	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */	
	public List<SqlEPRCm2017BaseConsumo> consultarBaseCalculomPp2017(final Long idPeriodo) throws FinanMadridException;
	
}
