package finanmadrid.dominio.amortizador;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;

import finanmadrid.dominio.seguros.ConstantesSeguros.TipoSeguro;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.SqlDatosTablaAmortizacion;
import finanmadrid.persistencia.pojo.amortizacion.SqlPlazos;
import finanmadrid.persistencia.pojo.amortizacion.SqlRecibo;
import finanmadrid.persistencia.pojo.amortizacion.SqlReciboDetalle;

/**
 * Extraccion de información de tablas de amortización
 * 
 * 
 * @author AMARROQUIN
 *
 */
public interface ConsultasAmortizacionesService {

	/**
	 * 
	 * @param idOper
	 * @param fechaCalculo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlRecibo> consultarImpagados(final Long idOper, final Date fechaCalculo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idOper
	 * @param fechaCalculo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReciboDetalle> consultarImpagadosDetalle(final Long idOper, final Date fechaCalculo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idOper
	 * @param numeroRecibo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReciboDetalle> consultarImpagadosDetalle(final Long idOper, final Long numeroRecibo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idOper
	 * @param fechaCalculo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlRecibo> consultarNoExigibles(final Long idOper, final Date fechaCalculo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idOper
	 * @param fechaCalculo
	 * @param numRecibos
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReciboDetalle> consultarNoExigiblesDetalle(final Long idOper, final Date fechaCalculo, final Integer numRecibos) throws FinanMadridException;
	
	/**
	 * 
	 * @param idOper
	 * @param fechaCalculo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlRecibo> consultarNoExigiblesSinCobro(final Long idOper, final Date fechaPivote) throws FinanMadridException;
	
	
	/**
	 * 
	 * @param idOper
	 * @param fechaCalculo
	 * @param numRecibos
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlRecibo> consultarNoExigibles(final Long idOper, final Date fechaCalculo, final Integer numRecibos) throws FinanMadridException;
	
	
	/**
	 * 
	 * @param idOper
	 * @param fechaCalculo
	 * @param numRecibos
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlRecibo> consultarReciboParcialAdelantado(final Long idOper, final Date fechaCalculo, final Integer numRecibos) throws FinanMadridException;
	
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
	 * @return
	 * @throws FinanMadridException
	 */
	public SqlPlazos consultarPlazos(final Long idOper, final Date fecha) throws FinanMadridException;
	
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
	 * @param operacion
	 * @param numeroRecibo
	 * @return
	 * @throws FinanMadridException
	 */
	public Date obtenerSiguienteFechaInicio(Operaciones operacion, Long numeroRecibo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Long consultarNumRegistrosDetalleAmortizaciones(final Long idOper) throws FinanMadridException;

	/**
	 * 
	 * @param idOper
	 * @param tipoSeguro
	 * @return
	 * @throws FinanMadridException
	 */
	public Long consultarPrimerReciboSegurosSinRenovarEnCeros(Long idOper, TipoSeguro tipoSeguro, Long idNivelada) throws FinanMadridException;
	
	/**
	 * 
	 * @param idOper
	 * @param tipoSeguro
	 * @param idNivelada
	 * @return
	 * @throws FinanMadridException
	 */
	public Date consultarFechaNiveladoParametro(Long idOper, TipoSeguro tipoSeguro, Long idNivelada) throws FinanMadridException;
}
