package finanmadrid.dominio.reportes.credito;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.constantes.ReportesConstantes.RptUniverso;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.cartera.RptCarteraXOficinaSqlFilter;
import finanmadrid.persistencia.filters.cartera.RptNuevosSeminuevosSqlFilter;
import finanmadrid.persistencia.filters.cartera.RptSaldosCarteraSqlFilter;
import finanmadrid.persistencia.filters.reportes.ReporteExcepcionesAutorizaSqlFilter;
import finanmadrid.persistencia.pojo.reportes.RptNuevosSeminuevos;
import finanmadrid.persistencia.pojo.reportes.SqlRptCarteraXOficina;
import finanmadrid.persistencia.pojo.reportes.SqlRptExcepciones;
import finanmadrid.persistencia.pojo.reportes.SqlRptSaldosCartera;
import finanmadrid.persistencia.servicios.FilterService;

@SuppressWarnings("unchecked")
public class ReporteExcepcionesManejador extends SiafaManejador implements ReporteExcepcionesService{
	
	private static Log log = LogFactory.getLog(ReporteCarterasManejador.class);
	private FilterService filterService;
	private static String ACTUAL = "S";
		
		
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.ReporteCarterasService#consultarSaldosCartera(java.lang.Long, java.lang.Long[])
	 */
//	@Override
//	public List<SqlRptSaldosCartera> consultarSaldosCartera(Long idPeriodo, Long cboClasfCarteraViva, Long... idPropietarios) throws FinanMadridException {
//		log.debug("Generando información de reporte Saldos Cartera...");
//		try {
//			RptSaldosCarteraSqlFilter filter = new  RptSaldosCarteraSqlFilter(idPeriodo,cboClasfCarteraViva, idPropietarios);
//			List<SqlRptSaldosCartera> saldosList = (List<SqlRptSaldosCartera>) filterService.findBySqlFilter(filter);
//			return saldosList;
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw new FinanMadridException(e, "error.general", "al consultar información de reporte Saldos Cartera.");
//		}
//	}	
	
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
			e.printStackTrace();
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
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "al consultar información de reporte nuevos y seminuevos.");
		}
	}
	
	@Override
	public Map<String,List<?>> consultarExcepciones(final int periodo) throws FinanMadridException {
		try {
			Map<String,List<?>> contenidoMap = new HashMap<String, List<?>>();
			
			ArchivosExcelHoja[] reportesArray = ArchivosExcelHoja.getByArchivo(Archivos.EXCEPCIONES_AUTORIZA);
			
			for (ArchivosExcelHoja hoja: reportesArray) {
				
				if (hoja.getTitulo().equals(SiafaConstantes.EXCEPCIONES_FISICAS)){
					List<SqlRptExcepciones> contenidoList = consultarExcepcionesFisicas(periodo);
					if (contenidoList != null){
						contenidoMap.put(hoja.getTitulo(), contenidoList);
					}
				}else if (hoja.getTitulo().equals(SiafaConstantes.EXCEPCIONES_MORALES)){
					List<SqlRptExcepciones> contenidoList = consultarExcepcionesMorales(periodo);
					if (contenidoList != null){
						contenidoMap.put(hoja.getTitulo(), contenidoList);
					}
				}
			}
			
			return contenidoMap;
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Al generar Seguimiento Comercial Diario");
		}
	}
	private List<SqlRptExcepciones> consultarExcepcionesFisicas(int periodo) throws FinanMadridException {
//		log.debug("Consultando Seguimiento Comercial Diario "+hoja.name()+"...");
		try {
			List<SqlRptExcepciones> lista = (List<SqlRptExcepciones>) filterService.findBySqlFilter(new ReporteExcepcionesAutorizaSqlFilter( periodo,1));
			return lista;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Al generar reporte Excepciones autorizaciones");
		}
	}
	private List<SqlRptExcepciones> consultarExcepcionesMorales(int periodo) throws FinanMadridException {
//		log.debug("Consultando Seguimiento Comercial Diario "+hoja.name()+"...");
		try {
			List<SqlRptExcepciones> lista = (List<SqlRptExcepciones>) filterService.findBySqlFilter(new ReporteExcepcionesAutorizaSqlFilter( periodo,2));
			return lista;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Al generar reporte Excepciones autorizaciones");
		}
	}
	
	public void setFilterService(FilterService filterservice) {
		this.filterService = filterservice;
	}

	
	
}
