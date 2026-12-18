package finanmadrid.dominio.amortizador.detalle;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlDatosTablaAmortizacion;
import finanmadrid.persistencia.pojo.amortizacion.SqlReciboDetalle;
import finanmadrid.persistencia.pojo.amortizacion.SqlReciboIncremento;

/**
 * Extraccion de información de tablas de amortización
 * 
 * 
 * @author AMARROQUIN
 *
 */
public interface ConsultasAmortizacionesDetalleService {

	/**
	 * 
	 * @param idOper
	 * @param fechaCalculo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReciboDetalle> consultarImpagados(final Long idOper, final Date fechaCalculo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idOper
	 * @param fechaCalculo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReciboDetalle> consultarNoExigibles(final Long idOper, final Date fechaCalculo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idOper
	 * @param fechaCalculo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReciboDetalle> consultarNoExigiblesSinCobro(final Long idOper, final Date fechaPivote) throws FinanMadridException;
	
	
	/**
	 * 
	 * @param idOper
	 * @param fechaCalculo
	 * @param numRecibos
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReciboDetalle> consultarNoExigibles(final Long idOper, final Date fechaCalculo, final Integer numRecibos) throws FinanMadridException;
	
	
	/**
	 * 
	 * @param idOper
	 * @param fechaCalculo
	 * @param numRecibos
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReciboDetalle> consultarReciboParcialAdelantado(final Long idOper, final Date fechaCalculo, final Integer numRecibos) throws FinanMadridException;
	
	/**
	 * 
	 * @param idOper
	 * @return
	 * @throws FinanMadridException
	 */
	public SqlDatosTablaAmortizacion consultarPlazoActual(final Long idOper) throws FinanMadridException;
	
	
	/**
	 * 
	 * @param idOper
	 * @param fechaCalculo
	 * @return
	 * @throws FinanMadridException
	 */
	public Map<Date,Double> obtenerPagosExtraordinadios(Long idOper, Date fechaCalculo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idOper
	 * @param fechaCalculo
	 * @return
	 * @throws FinanMadridException
	 */
	public BigDecimal consultarTotalPagosExtraordinadios(final Long idOper) throws FinanMadridException;
	
	/**
	 * 
	 * @param idOper
	 * @param fechaCalculo
	 * @param proporcion
	 * @return
	 * @throws FinanMadridException
	 */
	public Map<Date,Double> obtenerPagosExtraordinadios(Long idOper, Date fechaCalculo, Double proporcion) throws FinanMadridException;
	
	/**
	 * 
	 * @param idOper
	 * @param numeroRecibo
	 * @return
	 * @throws FinanMadridException
	 */
	public SqlReciboIncremento consultarIncremento(final Long idOper, final Long numeroRecibo) throws FinanMadridException;
}
