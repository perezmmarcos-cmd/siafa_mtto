package finanmadrid.dominio.regulatorios.eprc.consumo;

import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.constantes.SiafaConstantes.TipoCartera;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.Filter.SortDirection;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.regulatorios.eprc.BaseEPRCConsumoCovidSqlFilter;
import finanmadrid.persistencia.filters.regulatorios.eprc.BaseEPRCConsumoSqlFilter;
import finanmadrid.persistencia.filters.regulatorios.eprc.BaseEPRCHistoricosReestrSqlFilter;
import finanmadrid.persistencia.filters.regulatorios.eprc.BaseEPRCm2017ConsumoBcCovidSqlFilter;
import finanmadrid.persistencia.filters.regulatorios.eprc.BaseEPRCm2017ConsumoBcciCovidSqlFilter;
import finanmadrid.persistencia.filters.regulatorios.eprc.BaseEPRCm2017ConsumoCiCovidSqlFilter;
import finanmadrid.persistencia.filters.regulatorios.eprc.BaseEPRCm2017ConsumoCovidSqlFilter;
import finanmadrid.persistencia.filters.regulatorios.eprc.BaseEPRCm2017ConsumoPpCovidSqlFilter;
import finanmadrid.persistencia.filters.regulatorios.eprc.ConsultaClientesEPRCConsumoSqlFilter;
import finanmadrid.persistencia.filters.regulatorios.eprc.RptEPRCConsumoSqlFilter;
import finanmadrid.persistencia.filters.regulatorios.eprc.RptEPRCm2017ConsumoBcSqlFilter;
import finanmadrid.persistencia.filters.regulatorios.eprc.RptEPRCm2017ConsumoPrevioSqlFilter;
import finanmadrid.persistencia.filters.regulatorios.eprc.RptEPRCm2017ConsumoSqlFilter;
import finanmadrid.persistencia.pojo.VwFechaPeriodoConta;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcConsumo;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCBaseConsumo;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCConsumo;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCConsumo2017;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCConsumo2017Previo;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCConsumoClientesContratos;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCHistoricos;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCm2017BaseConsumo;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * 
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("unchecked")
public class ConsultasEPRCConsumoManejador extends SiafaManejador implements ConsultasEPRCConsumoService  {
	private static Log log = LogFactory.getLog(ConsultasEPRCConsumoManejador.class);
	
	private FilterService filterService; 
	
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.EPRCService#consultarInfoBaseEPRCConsumo(java.util.Date, java.lang.Long[], java.lang.Long[], java.lang.Long)
	 */
	@Override
	public List<SqlEPRCBaseConsumo> consultarBaseCalculoConsumo(Date fechaFinPeriodo, Long idPropietario, Long tipoCartera, Long estatusCartera) throws FinanMadridException {
		log.debug("Consultar informacion base EPRC Comercial Metodologia 2014...");
		try {
			SqlFilter filter = new BaseEPRCConsumoCovidSqlFilter(fechaFinPeriodo, idPropietario, tipoCartera, estatusCartera);
			filter.setSort(" ope.fecha_activacion, ope.id_oper ", SortDirection.DESCENDENTE);			
			return (List<SqlEPRCBaseConsumo>) filterService.findBySqlFilter(filter);
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al consultar informaci�n base EPRC");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.ConsultasEPRCService#consultarBaseCalculoConsumo(java.lang.Long)
	 */
	@Override
	public List<SqlEPRCBaseConsumo> consultarBaseCalculoConsumo(final Long idPeriodo) throws FinanMadridException {
		log.debug("Consultar informacion base para calculo de EPRC Consumo...");
		try {
			
			VwFechaPeriodoConta fechaPeriodoConta = (VwFechaPeriodoConta) findUniqueByProperty("idPeriodo", idPeriodo, VwFechaPeriodoConta.class);								
			BaseEPRCConsumoSqlFilter filter = new BaseEPRCConsumoSqlFilter(fechaPeriodoConta.getFechaFin(), Propietario.FINANMADRID.getId(), TipoCartera.CONSUMO.getId(), 2L);
			filter.setSort(" ope.fecha_activacion, ope.id_oper ", SortDirection.DESCENDENTE);			
			
			return (List<SqlEPRCBaseConsumo>) filterService.findBySqlFilter(filter);
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al informacion base para calculo de EPRC Consumo");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.consumo.ConsultasEPRCConsumoService#consultarBaseCalculom2017(java.lang.Long)
	 */
	@Override
	public List<SqlEPRCm2017BaseConsumo> consultarBaseCalculom2017(final Long idPeriodo) throws FinanMadridException {
		log.debug("Consultar informacion base para calculo de EPRC Consumo...");
		try {
			
			VwFechaPeriodoConta vwFechaPeriodo = (VwFechaPeriodoConta) findById(idPeriodo, VwFechaPeriodoConta.class);
			String fechaFin = vwFechaPeriodo.getFechaFin().toString();
			fechaFin = fechaFin.substring(8,10)+"/"+fechaFin.substring(5,7)+"/"+fechaFin.substring(0,4);
			SqlFilter filter = new BaseEPRCm2017ConsumoCovidSqlFilter(idPeriodo, fechaFin);
			//filter.setSort(" op.fecha_activacion", SortDirection.DESCENDENTE);
			//filter.setSort(" vcp.id_persona", SortDirection.ASCENDENTE);
			return (List<SqlEPRCm2017BaseConsumo>) filterService.findBySqlFilter(filter);
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al informacion base para calculo de EPRC Consumo");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.consumo.ConsultasEPRCConsumoService#consultarBaseCalculom2017(java.lang.Long, java.lang.Long)
	 */
	@Override
	public SqlEPRCHistoricos consultarHistoricosReestructuras(final Long idPeriodo, final Long idOper) throws FinanMadridException {
		log.debug("Consultar informacion base para calculo de EPRC Consumo...");
		try {
			
			SqlFilter filter = new BaseEPRCHistoricosReestrSqlFilter(idPeriodo,idOper);
			filter.setUniqueOperation(UniqueOperation.single());
			return (SqlEPRCHistoricos) filterService.getUniqueResultBySqlFilter(filter);
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al informacion base para calculo de EPRC Consumo");
		}
	}	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.consumo.ConsultasEPRCConsumoService#consultarBaseCalculom2017(java.lang.Long, java.lang.Long)
	 */
	@Override
	public SqlEPRCm2017BaseConsumo consultarBaseCalculom2017(final Long idPeriodo, final Long idOper) throws FinanMadridException {
		log.debug("Consultar informacion base para calculo de EPRC Consumo...");
		try {
			
			SqlFilter filter = new BaseEPRCm2017ConsumoCovidSqlFilter(idPeriodo,idOper);
			filter.setUniqueOperation(UniqueOperation.single());
			return (SqlEPRCm2017BaseConsumo) filterService.getUniqueResultBySqlFilter(filter);
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al informacion base para calculo de EPRC Consumo");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.consumo.ConsultasEPRCConsumoService#consultarBaseCalculom2017(java.lang.Long)
	 */
	@Override
	public List<SqlEPRCm2017BaseConsumo> consultarBaseCalculomCi2017(final Long idPeriodo) throws FinanMadridException {
		log.debug("Consultar informacion base para calculo de EPRC Consumo...");
		try {
			VwFechaPeriodoConta vwFechaPeriodo = (VwFechaPeriodoConta) findById(idPeriodo, VwFechaPeriodoConta.class);
			String fechaFin = vwFechaPeriodo.getFechaFin().toString();
			fechaFin = fechaFin.substring(8,10)+"/"+fechaFin.substring(5,7)+"/"+fechaFin.substring(0,4);			
			SqlFilter filter = new BaseEPRCm2017ConsumoCiCovidSqlFilter(idPeriodo, fechaFin);
			filter.setSort(" op.fecha_activacion", SortDirection.DESCENDENTE);			
			return (List<SqlEPRCm2017BaseConsumo>) filterService.findBySqlFilter(filter);
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al informacion base para calculo de EPRC Consumo CI BANCO");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.consumo.ConsultasEPRCConsumoService#consultarBaseCalculom2017(java.lang.Long, java.lang.Long)
	 */
	@Override
	public SqlEPRCm2017BaseConsumo consultarBaseCalculomCi2017(final Long idPeriodo, final Long idOper) throws FinanMadridException {
		log.debug("Consultar informacion base para calculo de EPRC Consumo...");
		try {
			
			SqlFilter filter = new BaseEPRCm2017ConsumoCiCovidSqlFilter(idPeriodo,idOper);
			filter.setUniqueOperation(UniqueOperation.single());
			return (SqlEPRCm2017BaseConsumo) filterService.getUniqueResultBySqlFilter(filter);
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al informacion base para calculo de EPRC Consumo CI BANCO");
		}
	}
	
	//INICIO BANCOPPEL
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.consumo.ConsultasEPRCConsumoService#consultarBaseCalculom2017(java.lang.Long)
	 */
	@Override
	public List<SqlEPRCm2017BaseConsumo> consultarBaseCalculomBc2017(final Long idPeriodo) throws FinanMadridException {
		log.debug("Consultar informacion base para calculo de EPRC Consumo...");
		try {
			
			VwFechaPeriodoConta vwFechaPeriodo = (VwFechaPeriodoConta) findById(idPeriodo, VwFechaPeriodoConta.class);
			String fechaFin = vwFechaPeriodo.getFechaFin().toString();
			fechaFin = fechaFin.substring(8,10)+"/"+fechaFin.substring(5,7)+"/"+fechaFin.substring(0,4);
			SqlFilter filter = new BaseEPRCm2017ConsumoBcCovidSqlFilter(idPeriodo, fechaFin);
			return (List<SqlEPRCm2017BaseConsumo>) filterService.findBySqlFilter(filter);
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al informacion base para calculo de EPRC Consumo BANCOPPEL");
		}
	}
	
	//INICIO BANCOPPEL
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.consumo.ConsultasEPRCConsumoService#consultarBaseCalculom2017(java.lang.Long)
	 */
	@Override
	public List<SqlEPRCm2017BaseConsumo> consultarBaseCalculomBcci2017(final Long idPeriodo) throws FinanMadridException {
		log.debug("Consultar informacion base para calculo de EPRC Consumo...");
		try {
			
			VwFechaPeriodoConta vwFechaPeriodo = (VwFechaPeriodoConta) findById(idPeriodo, VwFechaPeriodoConta.class);
			String fechaFin = vwFechaPeriodo.getFechaFin().toString();
			fechaFin = fechaFin.substring(8,10)+"/"+fechaFin.substring(5,7)+"/"+fechaFin.substring(0,4);
			SqlFilter filter = new BaseEPRCm2017ConsumoBcciCovidSqlFilter(idPeriodo, fechaFin);
			return (List<SqlEPRCm2017BaseConsumo>) filterService.findBySqlFilter(filter);
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al informacion base para calculo de EPRC Consumo BANCOPPEL");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.consumo.ConsultasEPRCConsumoService#consultarBaseCalculom2017(java.lang.Long)
	 */
	@Override
	public List<SqlEPRCm2017BaseConsumo> consultarBaseCalculomPp2017(final Long idPeriodo) throws FinanMadridException {
		log.debug("Consultar informacion base para calculo de EPRC Consumo...");
		try {
			
			VwFechaPeriodoConta vwFechaPeriodo = (VwFechaPeriodoConta) findById(idPeriodo, VwFechaPeriodoConta.class);
			String fechaFin = vwFechaPeriodo.getFechaFin().toString();
			fechaFin = fechaFin.substring(8,10)+"/"+fechaFin.substring(5,7)+"/"+fechaFin.substring(0,4);
			SqlFilter filter = new BaseEPRCm2017ConsumoPpCovidSqlFilter(idPeriodo, fechaFin);
			return (List<SqlEPRCm2017BaseConsumo>) filterService.findBySqlFilter(filter);
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al informacion base para calculo de EPRC Consumo BANCOPPEL");
		}
	}	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.consumo.ConsultasEPRCConsumoService#consultarBaseCalculom2017(java.lang.Long, java.lang.Long)
	 */
	@Override
	public SqlEPRCm2017BaseConsumo consultarBaseCalculomBc2017(final Long idPeriodo, final Long idOper) throws FinanMadridException {
		log.debug("Consultar informacion base para calculo de EPRC Consumo...");
		try {
			
			SqlFilter filter = new BaseEPRCm2017ConsumoBcCovidSqlFilter(idPeriodo,idOper);
			filter.setUniqueOperation(UniqueOperation.single());
			return (SqlEPRCm2017BaseConsumo) filterService.getUniqueResultBySqlFilter(filter);
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al informacion base para calculo de EPRC Consumo BANCOPPEL");
		}
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.consumo.ConsultasEPRCConsumoService#consultarBaseCalculom2017(java.lang.Long, java.lang.Long)
	 */
	@Override
	public SqlEPRCm2017BaseConsumo consultarBaseCalculomBcci2017(final Long idPeriodo, final Long idOper) throws FinanMadridException {
		log.debug("Consultar informacion base para calculo de EPRC Consumo...");
		try {
			
			SqlFilter filter = new BaseEPRCm2017ConsumoBcCovidSqlFilter(idPeriodo,idOper);
			filter.setUniqueOperation(UniqueOperation.single());
			return (SqlEPRCm2017BaseConsumo) filterService.getUniqueResultBySqlFilter(filter);
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al informacion base para calculo de EPRC Consumo BANCOPPEL");
		}
	}	
	
	//FIN BANCOPPEL
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.ConsultasEPRCService#consultaEPRCCConsumo(java.lang.Long)
	 */
	@Override
	public List<SqlEPRCConsumo> consultaEPRCCm2012(final Long idPeriodo) throws FinanMadridException {
		log.debug("Consultar informacion base para calculo de EPRC Comercial Metodologia 2014...");
		try {
			SqlFilter sqlFilter = new RptEPRCConsumoSqlFilter(idPeriodo, TipoCartera.CONSUMO.getId());
			return  (List<SqlEPRCConsumo>) filterService.findBySqlFilter(sqlFilter);
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al consultar informacion base para calculo de EPRC Comercial Metodologia 2014");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.consumo.ConsultasEPRCConsumoService#consultaEPRCCm2017(java.lang.Long)
	 */
	@Override
	public List<SqlEPRCConsumo2017> consultaEPRCCm2017(final Long idPeriodo, final Long idPropietario) throws FinanMadridException {
		log.debug("Consultar informacion base para calculo de EPRC Comercial Metodologia 2014...");
		try {
			VwFechaPeriodoConta periodoContable = (VwFechaPeriodoConta) findById(idPeriodo, VwFechaPeriodoConta.class);
			Date fechaMen = periodoContable.getFechaFin();
			SqlFilter sqlFilter = new RptEPRCm2017ConsumoSqlFilter(idPeriodo, TipoCartera.CONSUMO.getId(), fechaMen, idPropietario);
			return  (List<SqlEPRCConsumo2017>) filterService.findBySqlFilter(sqlFilter);
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al consultar informacion base para calculo de EPRC Comercial Metodologia 2014");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.consumo.ConsultasEPRCConsumoService#consultaEPRCCm2017(java.lang.Long)
	 */
	@Override
	public List<SqlEPRCConsumo2017> consultaEPRCCm2017Bc(final Long idPeriodo) throws FinanMadridException {
		log.debug("Consultar informacion base para calculo de EPRC Comercial Metodologia 2014...");
		try {
			VwFechaPeriodoConta periodoContable = (VwFechaPeriodoConta) findById(idPeriodo, VwFechaPeriodoConta.class);
			Date fechaMen = periodoContable.getFechaFin();
			SqlFilter sqlFilter = new RptEPRCm2017ConsumoBcSqlFilter(idPeriodo, TipoCartera.CONSUMO.getId(), fechaMen);
			return  (List<SqlEPRCConsumo2017>) filterService.findBySqlFilter(sqlFilter);
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al consultar informacion base para calculo de EPRC Comercial Metodologia 2014");
		}
	}
	
	@Override
	public List<SqlEPRCConsumo2017Previo> consultaEPRCCm2017Previo(final Long idPeriodo) throws FinanMadridException {
		log.debug("Consultar informacion base para calculo de EPRC Comercial Metodologia 2014...");
		try {
			VwFechaPeriodoConta periodoContable = (VwFechaPeriodoConta) findById(idPeriodo, VwFechaPeriodoConta.class);
			Date fechaMen = periodoContable.getFechaFin();
			SqlFilter sqlFilter = new RptEPRCm2017ConsumoPrevioSqlFilter(idPeriodo, TipoCartera.CONSUMO.getId(), fechaMen);
			return  (List<SqlEPRCConsumo2017Previo>) filterService.findBySqlFilter(sqlFilter);
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al consultar informacion base para calculo de EPRC Comercial Metodologia 2014");
		}
	}
	
	@Override
	public List<SqlEPRCConsumoClientesContratos> consultaEPRCClientes(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultar informacion de clientes con dos o más contratos en la EPRC Consumo...");
		try {
			
			SqlFilter filter = new ConsultaClientesEPRCConsumoSqlFilter(idPeriodo);
			return (List<SqlEPRCConsumoClientesContratos>) filterService.findBySqlFilter(filter);
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al consultar clientes con dos o más contratos en EPRC Consumo");
		}
	}	
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	
}
