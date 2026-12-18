package finanmadrid.dominio.regulatorios.eprc.consumo;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.VwFechaPeriodoConta;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcBancoppelCiConsumo;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcBancoppelConsumo;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcCibcoConsumo;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcConsumo;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcIpanCiConsumo;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcIpanFnConsumo;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEstReservPrev;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCm2017BaseConsumo;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface EPRCConsumoService {

	/**
	 * 
	 * @param periodo
	 * @param consecutivo
	 * @param infoBaseEprc
	 * @throws FinanMadridException
	 */
	public FmatfTEstReservPrev guardarEPRCm2012(VwFechaPeriodoConta periodo, Long consecutivo, finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCBaseConsumo infoBaseEprc) throws FinanMadridException;
	
	/**
	 * 
	 * @param periodo
	 * @param infoBaseEprc
	 * @param idUsuario
	 * @return
	 * @throws FinanMadridException
	 */
	public FmatfTEprcConsumo guardarEPRCm2017(VwFechaPeriodoConta periodo, SqlEPRCm2017BaseConsumo infoBaseEprc, Long idUsuario) throws FinanMadridException;
	
	/**
	 * 
	 * @param periodo
	 * @param infoBaseEprc
	 * @param idUsuario
	 * @return
	 * @throws FinanMadridException
	 */
	public FmatfTEprcCibcoConsumo guardarEPRCmCi2017(VwFechaPeriodoConta periodo, SqlEPRCm2017BaseConsumo infoBaseEprc, Long idUsuario) throws FinanMadridException;	
	
	/**
	 * 
	 * @param periodo
	 * @param infoBaseEprc
	 * @param idUsuario
	 * @return
	 * @throws FinanMadridException
	 */
	public FmatfTEprcIpanCiConsumo guardarEPRCmBc2017(VwFechaPeriodoConta periodo, SqlEPRCm2017BaseConsumo infoBaseEprc, Long idUsuario) throws FinanMadridException;
	
	/**
	 * 
	 * @param periodo
	 * @param infoBaseEprc
	 * @param idUsuario
	 * @return
	 * @throws FinanMadridException
	 */
	public FmatfTEprcIpanFnConsumo guardarEPRCmBcci2017(VwFechaPeriodoConta periodo, SqlEPRCm2017BaseConsumo infoBaseEprc, Long idUsuario) throws FinanMadridException;
	
	/**
	 * 
	 * @param periodo
	 * @param infoBaseEprc
	 * @param idUsuario
	 * @return
	 * @throws FinanMadridException
	 */
	public FmatfTEprcBancoppelConsumo guardarEPRCmPp2017(VwFechaPeriodoConta periodo, SqlEPRCm2017BaseConsumo infoBaseEprc, Long idUsuario) throws FinanMadridException;	
	
	/**
	 * 
	 * @param idPeriodo
	 * @throws FinanMadridException
	 */
	public void eliminarEPRCm2012(final Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @throws FinanMadridException
	 */
	public void eliminarEPRCm2017(final Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @throws FinanMadridException
	 */
	public void eliminarEPRCmCi2017(final Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @throws FinanMadridException
	 */
	public void eliminarEPRCmBc2017(final Long idPeriodo) throws FinanMadridException;	
	
	/**
	 * 
	 * @param idPeriodo
	 * @throws FinanMadridException
	 */
	public void eliminarEPRCmBcci2017(final Long idPeriodo) throws FinanMadridException;

	/**
	 * 
	 * @param idPeriodo
	 * @throws FinanMadridException
	 */	
	public void eliminarEPRCmPp2017(final Long idPeriodo) throws FinanMadridException;	
	
	
}
