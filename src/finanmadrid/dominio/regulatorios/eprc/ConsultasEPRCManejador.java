package finanmadrid.dominio.regulatorios.eprc;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.regulatorios.eprc.ResumenReservasCiSqlFilter;
import finanmadrid.persistencia.filters.regulatorios.eprc.ResumenReservasCibSqlFilter;
import finanmadrid.persistencia.filters.regulatorios.eprc.ResumenReservasPropSqlFilter;
import finanmadrid.persistencia.filters.regulatorios.eprc.ResumenReservasSqlFilter;
import finanmadrid.persistencia.filters.regulatorios.eprc.ResumenReservasbSqlFilter;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCResumen;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * 
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("unchecked")
public class ConsultasEPRCManejador extends SiafaManejador implements ConsultasEPRCService  {
	private static Log log = LogFactory.getLog(ConsultasEPRCManejador.class);
	
	private FilterService filterService; 
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.EPRCService#consultarResumenEPRC(java.lang.Long, java.lang.Long)
	 */
	@Override
	public List<SqlEPRCResumen> consultarResumenEPRC(Long tipoCartera, Long idPeriodo) throws FinanMadridException {
		log.debug("Consultar resumen EPRC...");
		try {
			SqlFilter filter = new ResumenReservasSqlFilter(tipoCartera, idPeriodo);
			return (List<SqlEPRCResumen>) filterService.findBySqlFilter(filter);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Al consultar resumen EPRC");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.EPRCService#consultarResumenEPRC(java.lang.Long, java.lang.Long)
	 */
	@Override
	public List<SqlEPRCResumen> consultarResumenEPRCCi(Long tipoCartera, Long idPeriodo) throws FinanMadridException {
		log.debug("Consultar resumen EPRC...");
		try {
			SqlFilter filter = new ResumenReservasCiSqlFilter(tipoCartera, idPeriodo);
			return (List<SqlEPRCResumen>) filterService.findBySqlFilter(filter);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Al consultar resumen EPRC");
		}
	}	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.EPRCService#consultarResumenEPRC(java.lang.Long, java.lang.Long)
	 */
	@Override
	public List<SqlEPRCResumen> consultarResumenEPRCb(Long tipoCartera, Long idPeriodo) throws FinanMadridException {
		log.debug("Consultar resumen EPRC...");
		try {
			SqlFilter filter = new ResumenReservasbSqlFilter(tipoCartera, idPeriodo);
			return (List<SqlEPRCResumen>) filterService.findBySqlFilter(filter);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Al consultar resumen EPRC");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.EPRCService#consultarResumenEPRC(java.lang.Long, java.lang.Long)
	 */
	@Override
	public List<SqlEPRCResumen> consultarResumenEPRCCib(Long tipoCartera, Long idPeriodo) throws FinanMadridException {
		log.debug("Consultar resumen EPRC...");
		try {
			SqlFilter filter = new ResumenReservasCibSqlFilter(tipoCartera, idPeriodo);
			return (List<SqlEPRCResumen>) filterService.findBySqlFilter(filter);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Al consultar resumen EPRC");
		}
	}	

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.EPRCService#consultarResumenEPRC(java.lang.Long, java.lang.Long)
	 */
	@Override
	public List<SqlEPRCResumen> consultarResumenEPRCTodos(Long tipoCartera, Long idPeriodo, Long idPropietario) throws FinanMadridException {
		log.debug("Consultar resumen EPRC...");
		try {
			SqlFilter filter = new ResumenReservasPropSqlFilter(tipoCartera, idPeriodo, idPropietario);
			return (List<SqlEPRCResumen>) filterService.findBySqlFilter(filter);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Al consultar resumen EPRC");
		}
	}	
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
}
