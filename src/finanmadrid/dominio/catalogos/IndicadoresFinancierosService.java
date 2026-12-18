package finanmadrid.dominio.catalogos;

import java.util.Date;
import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.SqlIndicadorFinancieroCotizacion;


/**
 * 
 * @author AMARROQUIN
 *
 */
public interface IndicadoresFinancierosService {

	/**
	 * Actualiza el valor del dolar con respecto al peso mexicano
	 * 
	 * @param idIndicador
	 * @param valor
	 * @param fechaCotizacion
	 * @param idUsuarios
	 * @throws FinanMadridException
	 */
	public void guardarCotizacionInicador(Long idIndicador, Double valor, Date fechaCotizacion, Long idUsuarios) throws FinanMadridException,ValidationException;
	
	/**
	 * 
	 * @param idIndicador
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlIndicadorFinancieroCotizacion> consultarMercadoFinanciero(Long idIndicador) throws FinanMadridException;
	
	/**
	 * 
	 * @param fechaCotizacion
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlIndicadorFinancieroCotizacion> consultarMercadoFinanciero(Date fechaCotizacion) throws FinanMadridException;
	
	/**
	 * 
	 * @param idIndicador
	 * @param fechaCotizacion
	 * @return
	 * @throws FinanMadridException
	 */
	public SqlIndicadorFinancieroCotizacion consultarMercadoFinanciero(Long idIndicador, Date fechaCotizacion) throws FinanMadridException;
	
	/**
	 * 
	 * @param idIndicador
	 * @return
	 * @throws FinanMadridException
	 */
	public SqlIndicadorFinancieroCotizacion consultarMercadoFinancieroHoy(Long idIndicador) throws FinanMadridException;
	
}
