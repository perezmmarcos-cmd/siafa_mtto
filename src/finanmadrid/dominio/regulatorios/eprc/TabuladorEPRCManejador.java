package finanmadrid.dominio.regulatorios.eprc;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.regulatorios.eprc.EPRCMujeresSqlFilter;
import finanmadrid.persistencia.filters.regulatorios.eprc.EPRCTabulador2022SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.eprc.EPRCTabuladorSqlFilter;
import finanmadrid.persistencia.filters.regulatorios.eprc.EvaluaDiasDeAtrasoClienteCiSqlFilter;
import finanmadrid.persistencia.filters.regulatorios.eprc.EvaluaDiasDeAtrasoClienteIpaFSqlFilter;
import finanmadrid.persistencia.filters.regulatorios.eprc.EvaluaDiasDeAtrasoClienteIpacSqlFilter;
import finanmadrid.persistencia.filters.regulatorios.eprc.EvaluaDiasDeAtrasoClienteSqlFilter;
import finanmadrid.persistencia.filters.regulatorios.eprc.PorcentajeSaldoSinAtrasosCiSqlFilter;
import finanmadrid.persistencia.filters.regulatorios.eprc.PorcentajeSaldoSinAtrasosSqlFilter;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlDiasDeAtrasoContratosCliente;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlPorcentajeSaldoSinAtrasos;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * @author AMARROQUIN
 * 
 * @since 20172519
 *
 */
public class TabuladorEPRCManejador extends SiafaManejador implements TabuladorEPRCService {
	private static Log log = LogFactory.getLog(TabuladorEPRCManejador.class);
	
	private FilterService filterService;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.calculo.TabuladorEPRCService#evaluarTabulador(java.lang.Long, java.lang.Long, java.lang.Integer, java.lang.Double)
	 */
	@Override
	public int evaluarTabuladorInf(final Long idTipoCartera, final Long cveTipoTabulacion, Integer atrasos, final Double valor) throws FinanMadridException {	
		log.debug("Evaluando tabulador EPRC...");
		try {
			
			SqlFilter sqlFilter =  new EPRCTabuladorSqlFilter(cveTipoTabulacion, idTipoCartera, atrasos, valor, EPRCTabuladorSqlFilter.LIMITE_INFERIOR);
			sqlFilter.setUniqueOperation(UniqueOperation.single());
			BigDecimal tabulacion = (BigDecimal) filterService.getUniqueResultBySqlFilter(sqlFilter);
			return tabulacion.intValue();
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al evaluar tabulador en calculo de reservas");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.calculo.TabuladorEPRCService#evaluarTabuladorSup(java.lang.Long, java.lang.Long, java.lang.Integer, java.lang.Double)
	 */
	@Override
	public int evaluarTabuladorSup(final Long idTipoCartera, final Long cveTipoTabulacion, Integer atrasos, final Double valor) throws FinanMadridException {	
		log.debug("Evaluando tabulador EPRC...");
		try {
			
			SqlFilter sqlFilter =  new EPRCTabuladorSqlFilter(cveTipoTabulacion, idTipoCartera, atrasos, valor, EPRCTabuladorSqlFilter.LIMITE_SUPERIOR);
			sqlFilter.setUniqueOperation(UniqueOperation.single());
			BigDecimal tabulacion = (BigDecimal) filterService.getUniqueResultBySqlFilter(sqlFilter);
			return tabulacion.intValue();
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al evaluar tabulador en calcuo de reservas");
		}
			
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.calculo.TabuladorEPRCService#evaluarTabuladorSup(java.lang.Long, java.lang.Long, java.lang.Integer, java.lang.Double)
	 */
	@Override
	public Long evaluarMujeres(final Long idOper) throws FinanMadridException {	
		log.debug("Evaluando tabulador EPRC...");
		try {
			
			SqlFilter sqlFilter =  new EPRCMujeresSqlFilter(idOper);
			sqlFilter.setUniqueOperation(UniqueOperation.single());
			BigDecimal contrato = (BigDecimal) filterService.getUniqueResultBySqlFilter(sqlFilter);
			Long contratoFinal = 0L;
			if(contrato != null){
				contratoFinal = contrato.longValue();
			}
			return contratoFinal;
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al evaluar cálculo de reservas");
		}
			
	}	
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	@Override
	public int evaluarTabulador2022(Long cveSector, Long cveIndicador, Long cveTab) throws FinanMadridException {
		log.debug("Evaluando tabulador EPRC 2022...");
		try {
			
			SqlFilter sqlFilter =  new EPRCTabulador2022SqlFilter(cveSector, cveIndicador, cveTab);
			sqlFilter.setUniqueOperation(UniqueOperation.single());
			BigDecimal tabulacion = (BigDecimal) filterService.getUniqueResultBySqlFilter(sqlFilter);
			return tabulacion.intValue();
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al evaluar tabulador en nuevo calculo de reservas 2022");
		}
	}

	@Override
	public SqlDiasDeAtrasoContratosCliente evaluarDiasDeAtrasoPorCliente(Long idPersona, Long idPeriodo)	throws FinanMadridException {
		log.debug("Evaluando Días de Atraso por Cliente...");
		try {
			
			SqlFilter sqlFilter =  new EvaluaDiasDeAtrasoClienteSqlFilter(idPersona, idPeriodo);
			sqlFilter.setUniqueOperation(UniqueOperation.single());
			SqlDiasDeAtrasoContratosCliente tabulacion = (SqlDiasDeAtrasoContratosCliente) filterService.getUniqueResultBySqlFilter(sqlFilter);
			return tabulacion;
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al evaluar tabulador en nuevo calculo de reservas 2022");
		}
	}
	
	@Override
	public SqlDiasDeAtrasoContratosCliente evaluarDiasDeAtrasoPorClienteCi(Long idPersona, Long idPeriodo)	throws FinanMadridException {
		log.debug("Evaluando Días de Atraso por Cliente...");
		try {
			
			SqlFilter sqlFilter =  new EvaluaDiasDeAtrasoClienteCiSqlFilter(idPersona, idPeriodo);
			sqlFilter.setUniqueOperation(UniqueOperation.single());
			SqlDiasDeAtrasoContratosCliente tabulacion = (SqlDiasDeAtrasoContratosCliente) filterService.getUniqueResultBySqlFilter(sqlFilter);
			return tabulacion;
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al evaluar tabulador en nuevo calculo de reservas 2022");
		}
	}	
	
	@Override
	public SqlDiasDeAtrasoContratosCliente evaluarDiasDeAtrasoPorClienteIpaf(Long idPersona, Long idPeriodo)	throws FinanMadridException {
		log.debug("Evaluando Días de Atraso por Cliente...");
		try {
			
			SqlFilter sqlFilter =  new EvaluaDiasDeAtrasoClienteIpaFSqlFilter(idPersona, idPeriodo);
			sqlFilter.setUniqueOperation(UniqueOperation.single());
			SqlDiasDeAtrasoContratosCliente tabulacion = (SqlDiasDeAtrasoContratosCliente) filterService.getUniqueResultBySqlFilter(sqlFilter);
			return tabulacion;
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al evaluar tabulador en nuevo calculo de reservas 2022");
		}
	}
	
	@Override
	public SqlDiasDeAtrasoContratosCliente evaluarDiasDeAtrasoPorClienteIpac(Long idPersona, Long idPeriodo)	throws FinanMadridException {
		log.debug("Evaluando Días de Atraso por Cliente...");
		try {
			
			SqlFilter sqlFilter =  new EvaluaDiasDeAtrasoClienteIpacSqlFilter(idPersona, idPeriodo);
			sqlFilter.setUniqueOperation(UniqueOperation.single());
			SqlDiasDeAtrasoContratosCliente tabulacion = (SqlDiasDeAtrasoContratosCliente) filterService.getUniqueResultBySqlFilter(sqlFilter);
			return tabulacion;
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al evaluar tabulador en nuevo calculo de reservas 2022");
		}
	}

	@Override
	public List<SqlPorcentajeSaldoSinAtrasos> porcentajeSaldoSinAtrasos(Long idOper, Long idPeriodo) throws FinanMadridException {
		log.debug("Evaluando procentaje de saldo Días de Atraso por Cliente...");
		try {
			
			SqlFilter sqlFilter =  new PorcentajeSaldoSinAtrasosSqlFilter(idOper, idPeriodo + 1L);
			List<SqlPorcentajeSaldoSinAtrasos> lstPct = (List<SqlPorcentajeSaldoSinAtrasos>) filterService.findBySqlFilter(sqlFilter);
			return lstPct;
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al evaluar tabulador en nuevo calculo de reservas 2022");
		}
	}
	
	@Override
	public List<SqlPorcentajeSaldoSinAtrasos> porcentajeSaldoSinAtrasosCi(Long idOper, Long idPeriodo) throws FinanMadridException {
		log.debug("Evaluando procentaje de saldo Días de Atraso por Cliente...");
		try {
			
			SqlFilter sqlFilter =  new PorcentajeSaldoSinAtrasosCiSqlFilter(idOper, idPeriodo);
			List<SqlPorcentajeSaldoSinAtrasos> lstPct = (List<SqlPorcentajeSaldoSinAtrasos>) filterService.findBySqlFilter(sqlFilter);
			return lstPct;
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al evaluar tabulador en nuevo calculo de reservas 2022");
		}
	}	

	@Override
	public List<SqlPorcentajeSaldoSinAtrasos> porcentajeSaldoSinAtrasosIpaf(Long idOper, Long idPeriodo) throws FinanMadridException {
		log.debug("Evaluando procentaje de saldo Días de Atraso por Cliente...");
		try {
			
			SqlFilter sqlFilter =  new PorcentajeSaldoSinAtrasosCiSqlFilter(idOper, idPeriodo);
			List<SqlPorcentajeSaldoSinAtrasos> lstPct = (List<SqlPorcentajeSaldoSinAtrasos>) filterService.findBySqlFilter(sqlFilter);
			return lstPct;
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al evaluar tabulador en nuevo calculo de reservas 2022");
		}
	}
	
	@Override
	public List<SqlPorcentajeSaldoSinAtrasos> porcentajeSaldoSinAtrasosIpac(Long idOper, Long idPeriodo) throws FinanMadridException {
		log.debug("Evaluando procentaje de saldo Días de Atraso por Cliente...");
		try {
			
			SqlFilter sqlFilter =  new PorcentajeSaldoSinAtrasosCiSqlFilter(idOper, idPeriodo);
			List<SqlPorcentajeSaldoSinAtrasos> lstPct = (List<SqlPorcentajeSaldoSinAtrasos>) filterService.findBySqlFilter(sqlFilter);
			return lstPct;
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al evaluar tabulador en nuevo calculo de reservas 2022");
		}
	}
	
}
