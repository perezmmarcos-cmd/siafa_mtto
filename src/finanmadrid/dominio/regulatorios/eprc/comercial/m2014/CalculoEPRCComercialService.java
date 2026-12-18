package finanmadrid.dominio.regulatorios.eprc.comercial.m2014;

import java.util.Date;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcComercialPi;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCBaseComercial;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface CalculoEPRCComercialService {

	/**
	 * 
	 * @param idPeriodo
	 * @param consecutivo
	 * @param baseComercial
	 * @throws FinanMadridException
	 */
	public void guardarReservaComercialIpaf(final Long idPeriodo, final Date fechaFinPeriodo, final Integer consecutivo, final SqlEPRCBaseComercial baseComercial) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @param consecutivo
	 * @param baseComercial
	 * @throws FinanMadridException
	 */
	public void guardarReservaComercialIpac(final Long idPeriodo, final Date fechaFinPeriodo, final Integer consecutivo, final SqlEPRCBaseComercial baseComercial) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @param consecutivo
	 * @param baseComercial
	 * @throws FinanMadridException
	 */
	//public void guardarReservaComercialIpac(final Long idPeriodo, final Date fechaFinPeriodo, final Integer consecutivo, final SqlEPRCBaseComercial baseComercial) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @param consecutivo
	 * @param baseComercial
	 * @throws FinanMadridException
	 */
	public void guardarReservaComercial(final Long idPeriodo, final Date fechaFinPeriodo, final Integer consecutivo, final SqlEPRCBaseComercial baseComercial) throws FinanMadridException;	
	
	
	/**
	 * 
	 * @param idTamanio
	 * @param ventasAnualizadas
	 * @param baseComercial
	 * @return
	 * @throws FinanMadridException
	 */
	public FmatfTEprcComercialPi calcularPI(final Integer idTamanio, final Double ventasAnualizadas, final Integer cveAtrasos, final SqlEPRCBaseComercial baseComercial) throws FinanMadridException;
	
	/**
	 * 
	 * @param idTamanio
	 * @param ventasAnualizadas
	 * @param baseComercial
	 * @param eprcComercialPi
	 * @return
	 * @throws FinanMadridException
	 */
	public int calcularPuntajeCuantitativo(final Integer idTamanio, final Double ventasAnualizadas, final Integer cveAtrasos, final SqlEPRCBaseComercial baseComercial, final FmatfTEprcComercialPi eprcComercialPi) throws FinanMadridException;
	
	/**
	 * 
	 * @param baseComercial
	 * @param eprcComercialPi
	 * @return
	 * @throws FinanMadridException
	 */
	public int calcularPuntajeCualitativo(final Integer idTamanio, final SqlEPRCBaseComercial baseComercial, final FmatfTEprcComercialPi eprcComercialPi) throws FinanMadridException;
	/**
	 * 
	 * @param ventasAnualizadas
	 * @param udi
	 * @return
	 * @throws FinanMadridException
	 */
//	public Integer calcularTamanio(Double ventasAnualizadas, final double udi)  throws FinanMadridException;
	
	/**
	 * 
	 * @param baseComercial
	 * @return
	 * @throws FinanMadridException
	 */
	public double calcularVentasAnualizadas(SqlEPRCBaseComercial baseComercial)  throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @param consecutivo
	 * @param baseComercial
	 * @throws FinanMadridException
	 */
	public void guardarReservaComercialCi(final Long idPeriodo, final Date fechaFinPeriodo, final Integer consecutivo, final SqlEPRCBaseComercial baseComercial) throws FinanMadridException;	
}
