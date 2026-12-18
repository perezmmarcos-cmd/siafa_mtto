package finanmadrid.dominio.reportes.credito;

import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.CriteriaFilter;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.cobranza.RptCobranzaCriteriaFilter;
import finanmadrid.persistencia.filters.cobros.RptDispersionCobranzaSqlFilter;
import finanmadrid.persistencia.filters.reportes.ReporteCobranzaSemSqlFilter;
import finanmadrid.persistencia.pojo.FmatfTRptCobranza;
import finanmadrid.persistencia.pojo.reportes.ReporteCobranzaSem;
import finanmadrid.persistencia.pojo.reportes.SqlRptDispersionCobranza;
import finanmadrid.persistencia.servicios.FilterService;

@SuppressWarnings("unchecked")
public class ReporteCobranzaManejador extends SiafaManejador implements ReporteCobranzaService  {
	private static Log log = LogFactory.getLog(ReporteCobranzaManejador.class);
	
	private FilterService filterService;

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.ReporteCobranzaService#generaReporte(java.lang.Long, java.lang.Long, java.lang.Integer)
	 */
	@Override
	public List<FmatfTRptCobranza> generaReporte(Long propietario, Long periodo, Integer tipoCartera) throws FinanMadridException {
		log.debug("Consultado informacion de reporte cobranza...");
		try {
			CriteriaFilter filter = new RptCobranzaCriteriaFilter(propietario, periodo, tipoCartera);
			List <FmatfTRptCobranza> lista = (List<FmatfTRptCobranza>) filterService.findByCriteriaFilter(filter);
			return lista;				
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al consultar reporte cobranza.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.ReporteCobranzaService#cobranzaSemanal(java.lang.String, java.lang.String)
	 */
	@Override
	public List<ReporteCobranzaSem> cobranzaSemanal(String fechaInicio, String fechaFin) throws FinanMadridException {
		log.debug("Consultado informacion de reporte cobranza semanal...");
		try {
			ReporteCobranzaSemSqlFilter filter = new ReporteCobranzaSemSqlFilter(fechaInicio, fechaFin); 
			List <ReporteCobranzaSem> lista = (List<ReporteCobranzaSem>) filterService.findBySqlFilter(filter);
			return lista;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al consultar reporte cobranza semanal.");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.ReporteCobranzaService#dispercionCobranza(java.lang.Long, java.lang.Long[])
	 */
	@Override
	public List<SqlRptDispersionCobranza> dispercionCobranza(Long idPeriodo, Date fechaInicio, Date fechaFin, Long[] idPropietarios, Long[] carterasCIBanco, Long tipoCartera, Long estatusCartera) throws FinanMadridException {
		log.debug("Consultado informacion de reporte dispercion cobranza...");
		try {
			
			SqlFilter filter = new RptDispersionCobranzaSqlFilter(idPeriodo, fechaInicio, fechaFin, idPropietarios,carterasCIBanco,tipoCartera,estatusCartera);
			List <SqlRptDispersionCobranza> lista = (List<SqlRptDispersionCobranza>) filterService.findBySqlFilter(filter);				
			
			return lista;			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al consultar reporte dispercion cobranza.");
		}
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
}
