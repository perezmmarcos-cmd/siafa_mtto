package finanmadrid.dominio.amortizador.detalle;

import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.Filter.SortDirection;
import finanmadrid.persistencia.filters.HqlFilter;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.amortizaciones.ReciboIncrementoSqlFilter;
import finanmadrid.persistencia.filters.cobros.DatosTablaAmortizacionSqlFilter;
import finanmadrid.persistencia.filters.cobros.PagosExtraordinariosSqlFilter;
import finanmadrid.persistencia.filters.cobros.ReciboIncrementoHqlFilter;
import finanmadrid.persistencia.filters.cobros.ReciboParcialAdelantadoHqlFilter;
import finanmadrid.persistencia.filters.cobros.RecibosImpagadosHqlFilter;
import finanmadrid.persistencia.filters.cobros.RecibosPorAdelantarHqlFilter;
import finanmadrid.persistencia.filters.cobros.SaldoCapitalHqlFilter;
import finanmadrid.persistencia.pojo.SqlDatosTablaAmortizacion;
import finanmadrid.persistencia.pojo.SqlPagoExtraordinario;
import finanmadrid.persistencia.pojo.amortizacion.SqlReciboDetalle;
import finanmadrid.persistencia.pojo.amortizacion.SqlReciboIncremento;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * Extraccion de información de tablas de amortización
 * 
 * 
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("unchecked")
public class ConsultasAmortizacionesDetalleManejador extends SiafaManejador implements ConsultasAmortizacionesDetalleService {
	private static Log log = LogFactory.getLog(ConsultasAmortizacionesDetalleManejador.class);
	
	private FilterService filterService;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.ConsultasAmortizacionesService#consultarRecibosImpagados(java.lang.Long)
	 */
	@Override
	public List<SqlReciboDetalle> consultarImpagados(final Long idOper, final Date fechaCalculo) throws FinanMadridException {
		log.debug("Consultar recibos impagados de operacion "+idOper+"...");
		try {
			HqlFilter filter = new RecibosImpagadosHqlFilter(idOper, fechaCalculo);
			List<SqlReciboDetalle> recibosPendientesList = (List<SqlReciboDetalle>) filterService.findByHqlFilter(filter);
			return recibosPendientesList;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar recibos impagados");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.ConsultasAmortizacionesService#consultarNoExigibles(java.lang.Long, java.util.Date, java.lang.Integer)
	 */
	@Override
	public List<SqlReciboDetalle> consultarNoExigibles(final Long idOper, final Date fechaCalculo, final Integer numRecibos) throws FinanMadridException {
		log.debug("Consultar recibos impagados de operacion "+idOper+"...");
		try {
			
			HqlFilter filter = new RecibosPorAdelantarHqlFilter(idOper,fechaCalculo, numRecibos);
			List<SqlReciboDetalle> reciosNoExigibleList = (List<SqlReciboDetalle>) filterService.findByHqlFilter(filter);
			return reciosNoExigibleList;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar recibos impagados");
		}
	}
	
	@Override
	public List<SqlReciboDetalle> consultarNoExigiblesSinCobro(final Long idOper, final Date fechaCalculo) throws FinanMadridException {
		log.debug("Consultar recibos No exigible sin cobro de operacion "+idOper+"...");
		try {
			
			HqlFilter filter = new ReciboIncrementoHqlFilter(idOper,fechaCalculo);
			List<SqlReciboDetalle> reciosNoExigibleList = (List<SqlReciboDetalle>) filterService.findByHqlFilter(filter);
			return reciosNoExigibleList;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar recibos impagados");
		}
	}
	
	@Override
	public List<SqlReciboDetalle> consultarNoExigibles(final Long idOper, final Date fechaCalculo) throws FinanMadridException {
		log.debug("Consultar recibos impagados de operacion "+idOper+"...");
		try {
			
			HqlFilter filter = new RecibosPorAdelantarHqlFilter(idOper,fechaCalculo);
			List<SqlReciboDetalle> reciosNoExigibleList = (List<SqlReciboDetalle>) filterService.findByHqlFilter(filter);
			return reciosNoExigibleList;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar recibos impagados");
		}
	}
	
	
	@Override
	public SqlDatosTablaAmortizacion consultarPlazoActual(final Long idOper) throws FinanMadridException {
//		log.debug("Consultando exigibles y plazo actual de "+idOper+"...");
		try {
			
			SqlFilter filter = new DatosTablaAmortizacionSqlFilter(idOper);
			filter.setUniqueOperation(UniqueOperation.single());
			SqlDatosTablaAmortizacion plazoActualBean = (SqlDatosTablaAmortizacion) filterService.getUniqueResultBySqlFilter(filter);
			
			return plazoActualBean;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar exigibles y plazo actual de "+idOper);
		}
	}
	
	@Override
	public List<SqlReciboDetalle> consultarReciboParcialAdelantado(final Long idOper, final Date fechaCalculo, final Integer numRecibos) throws FinanMadridException {
		log.debug("Consultar recibos impagados de operacion "+idOper+"...");
		try {
			
			HqlFilter hqlFilter = new ReciboParcialAdelantadoHqlFilter(idOper, fechaCalculo, numRecibos);
			List<SqlReciboDetalle> reciosNoExigibleList = (List<SqlReciboDetalle>) filterService.findByHqlFilter(hqlFilter);
			return reciosNoExigibleList;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar recibos impagados");
		}
	}
	
	
	public Double consultarSaldoCapital(final Long idOper)  throws FinanMadridException {
		log.debug("Consultar recibos impagados de operacion "+idOper+"...");
		try {
			
			HqlFilter hqlFilter = new SaldoCapitalHqlFilter(idOper);
			hqlFilter.setUniqueOperation(UniqueOperation.single());
			filterService.findByHqlFilter(hqlFilter);
			return 0.0;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar recibos impagados");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.ConsultasAmortizacionesService#obtenerPagosExtraordinadios(java.lang.Long, java.util.Date)
	 */
	@Override
	public Map<Date,Double> obtenerPagosExtraordinadios(Long idOper, Date fechaCalculo) throws FinanMadridException {
		log.debug("Obteniendo pagos extraordinarios...");
		try {
			Map<Date,Double> extraordinariosMap = new HashMap<Date, Double>();
			
			SqlFilter sqlFilter = new PagosExtraordinariosSqlFilter(idOper,fechaCalculo);
			sqlFilter.setSort("ve.fecha_pago", SortDirection.ASCENDENTE);
			List<SqlPagoExtraordinario> pagosExtraList = (List<SqlPagoExtraordinario>) filterService.findBySqlFilter(sqlFilter);
			for (SqlPagoExtraordinario sqlPagoExtraordinario : pagosExtraList) {
				extraordinariosMap.put(sqlPagoExtraordinario.getFechaPago(), sqlPagoExtraordinario.getMonto());
			}
			return extraordinariosMap;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al obtener pagos extraordinarios");
		}
	}

	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.ConsultasAmortizacionesService#obtenerPagosExtraordinadios(java.lang.Long, java.util.Date, java.lang.Double)
	 */
	@Override
	public Map<Date,Double> obtenerPagosExtraordinadios(Long idOper, Date fechaCalculo, Double proporcion) throws FinanMadridException {
		log.debug("Obteniendo pagos extraordinarios...");
		try {
			Map<Date,Double> extraordinariosMap = new HashMap<Date, Double>();
			
			SqlFilter sqlFilter = new PagosExtraordinariosSqlFilter(idOper,fechaCalculo);
			sqlFilter.setSort("ve.fecha_pago", SortDirection.ASCENDENTE);
			List<SqlPagoExtraordinario> pagosExtraList = (List<SqlPagoExtraordinario>) filterService.findBySqlFilter(sqlFilter);
			for (SqlPagoExtraordinario sqlPagoExtraordinario : pagosExtraList) {
				extraordinariosMap.put(sqlPagoExtraordinario.getFechaPago(), sqlPagoExtraordinario.getMonto()*proporcion);
			}
			return extraordinariosMap;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al obtener pagos extraordinarios");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.ConsultasAmortizacionesService#consultarTotalPagosExtraordinadios(java.lang.Long)
	 */
	@Override
	public BigDecimal consultarTotalPagosExtraordinadios(final Long idOper) throws FinanMadridException {
		log.debug("Obteniendo monto total de  pagos extraordinarios...");
		try {
			BigDecimal monto = BigDecimal.ZERO;
			SqlFilter sqlFilter = new PagosExtraordinariosSqlFilter(idOper);
			sqlFilter.setUniqueOperation(UniqueOperation.sum("ve.importe_pago"));
			BigDecimal montoTotal = (BigDecimal) filterService.getUniqueResultBySqlFilter(sqlFilter);
			if (montoTotal != null) {
				monto = montoTotal;
			}
			return monto;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Error al obtener monto total de pagos extraordinarios");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.detalle.ConsultasAmortizacionesDetalleService#consultarIncremento(java.lang.Long, java.lang.Long)
	 */
	@Override
	public SqlReciboIncremento consultarIncremento(final Long idOper, final Long numeroRecibo) throws FinanMadridException {
		log.debug("Consultar incremento...");
		try {
			SqlFilter sqlfilter = new ReciboIncrementoSqlFilter(idOper, numeroRecibo);
			sqlfilter.setUniqueOperation(UniqueOperation.single());
			SqlReciboIncremento reciboIncremento = (SqlReciboIncremento) filterService.getUniqueResultBySqlFilter(sqlfilter);
			return reciboIncremento;
		} catch (Exception e) {
			e.printStackTrace();
			log.error("Error al obtener incremento",e);
			throw new FinanMadridException("error.general","Al obtener incremento");
		}
		
	}
	
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	
}
