package finanmadrid.dominio.regulatorios.eprc.comercial;

import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.eprc.BaseEPRCCiComercialSqlFilter;
import finanmadrid.persistencia.filters.regulatorios.eprc.BaseEPRCComercialSqlFilter;
import finanmadrid.persistencia.filters.regulatorios.eprc.BaseEPRCIpanCiComercialSqlFilter;
import finanmadrid.persistencia.filters.regulatorios.eprc.BaseEPRCIpanFnComercialSqlFilter;
import finanmadrid.persistencia.filters.regulatorios.eprc.RptEPRCComercialSqlFilter;
import finanmadrid.persistencia.pojo.VwFechaPeriodoConta;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCBaseComercial;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCComercial;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * 
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("unchecked")
public class ConsultasEPRCComercialManejador extends SiafaManejador implements ConsultasEPRCComercialService  {
	private static Log log = LogFactory.getLog(ConsultasEPRCComercialManejador.class);
	
	private FilterService filterService; 
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.ConsultasEPRCService#consultarBaseCalculoComercial(java.lang.Long)
	 */
	@Override
	public List<SqlEPRCBaseComercial> consultarBaseCalculoComercial(final Long idPeriodo) throws FinanMadridException {
		log.debug("Consultar informacion base para calculo de EPRC Comercial Metodologia 2014...");
		try {
			
			VwFechaPeriodoConta vwFechaPeriodo = (VwFechaPeriodoConta) findById(idPeriodo, VwFechaPeriodoConta.class);
			String fechaFin = vwFechaPeriodo.getFechaFin().toString();
			fechaFin = fechaFin.substring(8,10)+"/"+fechaFin.substring(5,7)+"/"+fechaFin.substring(0,4);
			SqlFilter sqlfilter = new BaseEPRCComercialSqlFilter(idPeriodo, fechaFin);
			return (List<SqlEPRCBaseComercial>) filterService.findBySqlFilter(sqlfilter);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Al consultar informacion base para calculo de EPRC Comercial Metodologia 2014");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.ConsultasEPRCService#consultarBaseCalculoComercial(java.lang.Long)
	 */
	@Override
	public List<SqlEPRCBaseComercial> consultarBaseCalculoComercialCi(final Long idPeriodo) throws FinanMadridException {
		log.debug("Consultar informacion base para calculo de EPRC Comercial Metodologia 2014...");
		try {
			VwFechaPeriodoConta vwFechaPeriodo = (VwFechaPeriodoConta) findById(idPeriodo, VwFechaPeriodoConta.class);
			String fechaFin = vwFechaPeriodo.getFechaFin().toString();
			fechaFin = fechaFin.substring(8,10)+"/"+fechaFin.substring(5,7)+"/"+fechaFin.substring(0,4);			
			SqlFilter sqlfilter = new BaseEPRCCiComercialSqlFilter(idPeriodo, fechaFin);
			return (List<SqlEPRCBaseComercial>) filterService.findBySqlFilter(sqlfilter);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Al consultar informacion base para calculo de EPRC Comercial Metodologia 2014");
		}
	}	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.ConsultasEPRCService#consultarBaseCalculoComercial(java.lang.Long)
	 */
	@Override
	public List<SqlEPRCBaseComercial> consultarBaseCalculoComercialIpanFn(final Long idPeriodo) throws FinanMadridException {
		log.debug("Consultar informacion base para calculo de EPRC Comercial Metodologia 2014...");
		try {
			VwFechaPeriodoConta vwFechaPeriodo = (VwFechaPeriodoConta) findById(idPeriodo, VwFechaPeriodoConta.class);
			String fechaFin = vwFechaPeriodo.getFechaFin().toString();
			fechaFin = fechaFin.substring(8,10)+"/"+fechaFin.substring(5,7)+"/"+fechaFin.substring(0,4);			
			SqlFilter sqlfilter = new BaseEPRCIpanFnComercialSqlFilter(idPeriodo, fechaFin);
			return (List<SqlEPRCBaseComercial>) filterService.findBySqlFilter(sqlfilter);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Al consultar informacion base para calculo de EPRC Comercial Metodologia 2014");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.ConsultasEPRCService#consultarBaseCalculoComercial(java.lang.Long)
	 */
	@Override
	public List<SqlEPRCBaseComercial> consultarBaseCalculoComercialIpanCi(final Long idPeriodo) throws FinanMadridException {
		log.debug("Consultar informacion base para calculo de EPRC Comercial Metodologia 2014...");
		try {
			VwFechaPeriodoConta vwFechaPeriodo = (VwFechaPeriodoConta) findById(idPeriodo, VwFechaPeriodoConta.class);
			String fechaFin = vwFechaPeriodo.getFechaFin().toString();
			fechaFin = fechaFin.substring(8,10)+"/"+fechaFin.substring(5,7)+"/"+fechaFin.substring(0,4);			
			SqlFilter sqlfilter = new BaseEPRCIpanCiComercialSqlFilter(idPeriodo, fechaFin);
			return (List<SqlEPRCBaseComercial>) filterService.findBySqlFilter(sqlfilter);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Al consultar informacion base para calculo de EPRC Comercial Metodologia 2014");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.ConsultasEPRCService#consultaEPRCCComercial(java.lang.Long)
	 */
	@Override
	public List<SqlEPRCComercial> consultaEPRCCComercial(final Long idPeriodo) throws FinanMadridException {
		log.debug("Consultar informacion base para calculo de EPRC Consumo...");
		try {
			VwFechaPeriodoConta periodoContable = (VwFechaPeriodoConta) findById(idPeriodo, VwFechaPeriodoConta.class);
			Date fechaMen = periodoContable.getFechaFin();
			SqlFilter sqlFilter = new RptEPRCComercialSqlFilter(idPeriodo, fechaMen);
			return  (List<SqlEPRCComercial>) filterService.findBySqlFilter(sqlFilter);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Al consultar informacion base para calculo de EPRC Comercial.");
		}
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
}
