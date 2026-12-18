package finanmadrid.dominio.regulatorios.eprc.comercial;

import java.util.Date;

import finanmadrid.beans.procesos.reportes.CargaEPRCComercialBean;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCBaseComercial;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface EPRCComercialService {

	/**
	 * 
	 * @param idPeriodo
	 * @param eprcComercialBean
	 * @throws FinanMadridException
	 */
	public void guardarEPRCm2014(final Long idPeriodo, final CargaEPRCComercialBean eprcComercialBean) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @param consecutivo
	 * @param baseComercial
	 * @throws FinanMadridException
	 */
	public void guardarEPRCm2014(final Long idPeriodo, final Date fechaFinPeriodo, final Long consecutivo, final SqlEPRCBaseComercial baseComercial) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @param consecutivo
	 * @param baseComercial
	 * @throws FinanMadridException
	 */
	public void guardarEPRCCim2014(final Long idPeriodo, final Date fechaFinPeriodo, final Long consecutivo, final SqlEPRCBaseComercial baseComercial) throws FinanMadridException;	
	
	/**
	 * 
	 * @param idPeriodo
	 * @param consecutivo
	 * @param baseComercial
	 * @throws FinanMadridException
	 */
	public void guardarEPRCIpafm2014(final Long idPeriodo, final Date fechaFinPeriodo, final Long consecutivo, final SqlEPRCBaseComercial baseComercial) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @param consecutivo
	 * @param baseComercial
	 * @throws FinanMadridException
	 */
	public void guardarEPRCIpacm2014(final Long idPeriodo, final Date fechaFinPeriodo, final Long consecutivo, final SqlEPRCBaseComercial baseComercial) throws FinanMadridException;
	
	/**
	 * 
	 * @param tipoCartera
	 * @param idPeriodo
	 * @throws FinanMadridException
	 */
	public void eliminarEPRCm2014(final Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param tipoCartera
	 * @param idPeriodo
	 * @throws FinanMadridException
	 */
	public void eliminarEPRCmCi2014(final Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param tipoCartera
	 * @param idPeriodo
	 * @throws FinanMadridException
	 */
	public void eliminarEPRCmIpanFn2014(final Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param tipoCartera
	 * @param idPeriodo
	 * @throws FinanMadridException
	 */
	public void eliminarEPRCmIpanCi2014(final Long idPeriodo) throws FinanMadridException;	
	
}
