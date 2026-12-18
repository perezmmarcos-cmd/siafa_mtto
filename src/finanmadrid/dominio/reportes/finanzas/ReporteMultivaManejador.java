package finanmadrid.dominio.reportes.finanzas;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.reportes.ReporteMultivaPagosSqlFilter;
import finanmadrid.persistencia.pojo.reportes.ReporteMultivaPagos;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("unchecked")
public class ReporteMultivaManejador extends SiafaManejador implements ReporteMultivaService {
	private static Log log = LogFactory.getLog(ReporteMultivaManejador.class);
	
	private FilterService filterService;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.ReporteMultivaService#constularMultivaPagos(finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja, java.lang.Long, java.util.Date, java.util.Date)
	 */
	
	@Override
	public List<ReporteMultivaPagos>  constularMultivaPagos(ArchivosExcelHoja hoja,final Long idPeriodo, final Date fechaInicio, final Date fechaFin) throws FinanMadridException {
		log.debug("Consultando Multiva Pagos "+hoja.name()+"...");
		try {
			List<ReporteMultivaPagos> lista = (List<ReporteMultivaPagos>) filterService.findBySqlFilter(new ReporteMultivaPagosSqlFilter(hoja,idPeriodo, fechaInicio, fechaFin));
			return lista;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Al generar reporte "+hoja.name());
		}
	}	
	
	public List<ReporteMultivaPagos>  constularMultivaIncrementos(ArchivosExcelHoja hoja,final Long idPeriodo, final Date fechaInicio, final Date fechaFin) throws FinanMadridException {
		log.debug("Consultando Multiva Pagos "+hoja.name()+"...");
		try {
			List<ReporteMultivaPagos> lista = (List<ReporteMultivaPagos>) filterService.findBySqlFilter(new ReporteMultivaPagosSqlFilter(hoja,idPeriodo, fechaInicio, fechaFin));
			return lista;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Al generar reporte "+hoja.name());
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.ReporteMultivaService#constularMultivaPagos(finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja[], java.lang.Long, java.util.Date, java.util.Date)
	 */
	@Override
	public Map<String,List<?>> constularMultivaPagos(final Long idPeriodo, final Date fechaInicio, final Date fechaFin) throws FinanMadridException {
		try {
			Map<String,List<?>> contenidoMap = new HashMap<String, List<?>>();
			
			ArchivosExcelHoja[] reportesArray = ArchivosExcelHoja.getByArchivo(Archivos.MULTIVA_PAGOS);
			
			for (ArchivosExcelHoja hoja: reportesArray) {
				List<ReporteMultivaPagos> contenidoList = constularMultivaPagos(hoja, idPeriodo, fechaInicio, fechaFin);
				if (contenidoList != null  && !contenidoList.isEmpty()){
					contenidoMap.put(hoja.getTitulo(), contenidoList);
				}
			}
			
			return contenidoMap;
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Al generar reportes Multiva Pagos");
		}
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
}
