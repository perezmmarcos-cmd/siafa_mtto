package finanmadrid.dominio.reportes.credito;

import hildebrando.framework.util.FechaUtil;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.constantes.ReportesConstantes.RptUniverso;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.Filter.SortDirection;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.cartera.ReporteCarteraAmortizacionesSqlFilter;
import finanmadrid.persistencia.filters.cartera.ReporteCarteraContaConsolidadaSqlFilter;
import finanmadrid.persistencia.filters.cartera.ReporteCarteraContaDiarioSqlFilter;
import finanmadrid.persistencia.filters.cartera.ReporteCarteraDatosSqlFilter;
import finanmadrid.persistencia.filters.cartera.RptCarteraXOficinaSqlFilter;
import finanmadrid.persistencia.filters.cartera.RptNuevosSeminuevosSqlFilter;
import finanmadrid.persistencia.filters.cartera.RptSaldosCarteraSqlFilter;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.SqlCarteraContable;
import finanmadrid.persistencia.pojo.SqlCarteraContable2;
import finanmadrid.persistencia.pojo.SqlCarteraDatos;
import finanmadrid.persistencia.pojo.reportes.RptNuevosSeminuevos;
import finanmadrid.persistencia.pojo.reportes.SqlRptCarteraXOficina;
import finanmadrid.persistencia.pojo.reportes.SqlRptSaldosCartera;
import finanmadrid.persistencia.servicios.FilterService;

@SuppressWarnings("unchecked")
public class ReporteCarterasManejador extends SiafaManejador implements ReporteCarterasService {
	
	private static Log log = LogFactory.getLog(ReporteCarterasManejador.class);
	private FilterService filterService;
	private static String ACTUAL = "S";
		
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.ReporteCarterasService#generaReporteCartera(java.lang.String, java.lang.Long[], java.lang.Long, java.lang.Long)
	 */
	@Override 
	public List<SqlCarteraContable> generaReporteCartera(String periodoCont, Long idPropietario, Long cboClasfCarteraViva, Long cboFuenteDatos) throws FinanMadridException{
		log.debug("Generando información de reporte cartera...");
		try {
			String periodoContable = periodoCont;
			SqlFilter filter = null;
			
			if (cboFuenteDatos == 1) {
				filter = new ReporteCarteraAmortizacionesSqlFilter(FechaUtil.obtenerFechaPeriodo(periodoContable), idPropietario, cboClasfCarteraViva);
				filter.setSort(" OP.Fecha_Activacion, op.id_oper ", SortDirection.DESCENDENTE);
				
			} else if (cboFuenteDatos == 2) {
				filter = new ReporteCarteraContaConsolidadaSqlFilter(FechaUtil.obtenerFechaPeriodo(periodoContable), idPropietario, cboClasfCarteraViva);
				filter.setSort(" OP.Fecha_Activacion, op.id_oper ", SortDirection.DESCENDENTE);
				
			} else if (cboFuenteDatos == 3) {
				filter = new ReporteCarteraContaDiarioSqlFilter(FechaUtil.obtenerFechaPeriodo(periodoContable), idPropietario, cboClasfCarteraViva,null);
				filter.setSort(" OP.Fecha_Activacion, op.id_oper ", SortDirection.DESCENDENTE);
				
			}
			
			List<SqlCarteraContable> listCarteraCont = (List<SqlCarteraContable>) filterService.findBySqlFilter(filter);	
			
			return listCarteraCont;
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "al consultar información de reporte cartera.");
		}
	}
	
	public List<SqlCarteraContable2> generaReporteCarteraDiario(String periodoCont, Long cboCartera, Long cboClasfCarteraViva, Long idOper) throws FinanMadridException {
		log.debug("Generando información de reporte cartera...");
		try {
			
			List<SqlCarteraContable2> listCarteraCont =  new ArrayList<SqlCarteraContable2>();
			String periodoContable = periodoCont;
			SqlFilter filter = new ReporteCarteraContaDiarioSqlFilter(FechaUtil.obtenerFechaPeriodo(periodoContable), cboCartera, cboClasfCarteraViva,idOper);
			filter.setSort(" OP.Fecha_Activacion, op.id_oper ", SortDirection.DESCENDENTE);
			listCarteraCont = (List<SqlCarteraContable2>) filterService.findBySqlFilter(filter);	
			
			return listCarteraCont;
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "al consultar información de reporte cartera.");
		}
	}
	
	public List<SqlCarteraContable2> generaReporteCarteraDiarioCompleto(String periodoCont, Long cboCartera, Long cboClasfCarteraViva) throws FinanMadridException {
		log.debug("Generando información de reporte cartera...");
		try {
			
			List<SqlCarteraContable2> listCarteraCont =  new ArrayList<SqlCarteraContable2>();
			String periodoContable = periodoCont;
			SqlFilter filter = new ReporteCarteraContaDiarioSqlFilter(FechaUtil.obtenerFechaPeriodo(periodoContable), cboCartera, cboClasfCarteraViva);
			filter.setSort(" OP.Fecha_Activacion, op.id_oper ", SortDirection.DESCENDENTE);
			listCarteraCont = (List<SqlCarteraContable2>) filterService.findBySqlFilter(filter);	
			
			return listCarteraCont;
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "al consultar información de reporte cartera.");
		}
	}
		
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.ReporteCarterasService#generarReporteCarteraDatos(finanmadrid.persistencia.pojo.CatPeriodosContables, java.lang.Long[], java.lang.Long)
	 */
	@Override
	public List<SqlCarteraDatos> generarReporteCarteraDatos(CatPeriodosContables periodoContable, Long idPropietario, Long clasifEstatusCartera) throws FinanMadridException {
		log.debug("Generando información de reporte cartera datos...");
		try {
			String fecAnteriorPeriodo;
			ReporteCarteraDatosSqlFilter filter = null;
			
			if(ACTUAL.equals(periodoContable.getAbierto())){
				// Si el periodo contable es el ACTUAL, la fecha anterior que se debe utilizar es el SYSDATE del sistema
				fecAnteriorPeriodo = FechaUtil.getFechaFormateada("yyyyMM");
				filter = new ReporteCarteraDatosSqlFilter(FechaUtil.obtenerFechaPeriodo(periodoContable.getPeriodo()), FechaUtil.obtenerFechaPeriodo(fecAnteriorPeriodo), idPropietario, clasifEstatusCartera);
			} else {
				// Si el periodo contable es anterior a la fecha actual, se le resta un mes a la fecha que indica el periodo contable seleccionado.
				fecAnteriorPeriodo = periodoContable.getPeriodo();
				filter = new ReporteCarteraDatosSqlFilter(FechaUtil.obtenerFechaPeriodo(periodoContable.getPeriodo()), FechaUtil.sumarMeses(FechaUtil.obtenerFechaPeriodo(fecAnteriorPeriodo), -1), idPropietario, clasifEstatusCartera);
			}
					
			List<SqlCarteraDatos> carteraDatosList = (List<SqlCarteraDatos>) filterService.findBySqlFilter(filter);
			
			return carteraDatosList;
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "al consultar información de reporte cartera datos.");
		}
	}	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.ReporteCarterasService#consultarSaldosCartera(java.lang.Long, java.lang.Long[])
	 */
	@Override
	public List<SqlRptSaldosCartera> consultarSaldosCartera(Long idPeriodo, Long estatusCartera, Long[] idPropietariosArray, Long[] carterasCIBanco) throws FinanMadridException {
		log.debug("Generando información de reporte Saldos Cartera...");
		try {
			RptSaldosCarteraSqlFilter filter = new  RptSaldosCarteraSqlFilter(idPeriodo,estatusCartera, idPropietariosArray, carterasCIBanco);
			List<SqlRptSaldosCartera> saldosList = (List<SqlRptSaldosCartera>) filterService.findBySqlFilter(filter);
			return saldosList;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "al consultar información de reporte Saldos Cartera.");
		}
	}	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.ReporteCarterasService#consultarCarteraXOficina(java.util.Date, java.lang.Long)
	 */
	@Override
	public List<SqlRptCarteraXOficina> consultarCarteraXOficina(Date fechaActivacion, Long idPeriodo) throws FinanMadridException {
		log.debug("Generando información de reporte Cartera por Oficina...");
		try {
			RptCarteraXOficinaSqlFilter filter = new  RptCarteraXOficinaSqlFilter(fechaActivacion, idPeriodo);
			List<SqlRptCarteraXOficina> saldosList = (List<SqlRptCarteraXOficina>) filterService.findBySqlFilter(filter);
			return saldosList;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "al consultar información de reporte Cartera por Oficina.");
		}
	}	
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.credito.ReporteCarterasService#consultarNuevosSeminuevos(java.lang.Long, java.lang.Long)
	 */
	@Override
	public List<RptNuevosSeminuevos> consultarNuevosSeminuevos(Propietario propietario, Long idPeriodo, RptUniverso universo) throws FinanMadridException {
		log.debug("Generando información de reporte Nuevos y seminuevos...");
		try {
			SqlFilter filter = new RptNuevosSeminuevosSqlFilter(propietario, idPeriodo, universo);
			List<RptNuevosSeminuevos> saldosList = (List<RptNuevosSeminuevos>) filterService.findBySqlFilter(filter);
			return saldosList;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "al consultar información de reporte nuevos y seminuevos.");
		}
	}
	
	
	public void setFilterService(FilterService filterservice) {
		this.filterService = filterservice;
	}

	
	
}
