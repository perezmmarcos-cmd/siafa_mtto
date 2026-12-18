package finanmadrid.dominio.comisionistas;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.beans.comision.PagoComisionImportesBean;
import finanmadrid.comun.dominio.contabilidad.ImpuestosService;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.procesos.comisiones.ReportePagoComisionistasSqlFilter;
import finanmadrid.persistencia.filters.procesos.comisiones.RptAsimiladosSqlFilter;
import finanmadrid.persistencia.filters.procesos.comisiones.RptPagoComisionistaDetalleSqlFilter;
import finanmadrid.persistencia.filters.procesos.comisiones.RptPagoComisionistaSqlFilter;
import finanmadrid.persistencia.pojo.CatComisionistas;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.PagoComisiones;
import finanmadrid.persistencia.pojo.SqlReportePagoComisionistas;
import finanmadrid.persistencia.pojo.SqlRptPagoAsimilados;
import finanmadrid.persistencia.pojo.SqlRptPagoComision;
import finanmadrid.persistencia.pojo.SqlRptPagoComisionDetallado;
import finanmadrid.persistencia.servicios.FilterService;

@SuppressWarnings("unchecked")
public class ReportesComisionistasManejador extends SiafaManejador implements ReportePagoComisionistasService {
	private static Log log = LogFactory.getLog(ReportesComisionistasManejador.class);
	
	private FilterService filterService;
	private ImpuestosService impuestosManejador;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisionistas.ReportePagoComisionistasService#consultarReportesPagoComisionistas(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String)
	 */
	public Map<String,List<?>> consultarReportesPagoComisionistas(
			String FechaInicio,
			String CboHoraIni,
			String CboMinIni,
			String FechaFin,
			String HoraFin,
			String MinFin
	) throws FinanMadridException {
		try {
			Map<String,List<?>> contenidoMap = new HashMap<String, List<?>>();
			
			ArchivosExcelHoja[] reportesArray = ArchivosExcelHoja.getByArchivo(Archivos.PAGO_COMISIONES_DETALLE_LO);
			
			for (ArchivosExcelHoja hoja: reportesArray) {
				
				if(hoja.getTitulo().equals("PagoComisionesLo")){
					List<SqlRptPagoComision> listaFin = new ArrayList<SqlRptPagoComision>(); 
					List<SqlRptPagoComision> lista = (List<SqlRptPagoComision>) filterService.findBySqlFilter(new RptPagoComisionistaSqlFilter(
							FechaInicio,
							CboHoraIni,
							CboMinIni,
							FechaFin,
							HoraFin,
							MinFin		
					));
					if (lista != null){
						for (SqlRptPagoComision elem: lista) {
							if(elem.getComisionPagada()!=0) {
								listaFin.add(elem);
							}
						}
						contenidoMap.put(hoja.getTitulo(), listaFin);
					}
				}else if (hoja.getTitulo().equals("PagoComisionesDetallesLo")){
					List<SqlRptPagoComisionDetallado> listaFin = new ArrayList<SqlRptPagoComisionDetallado>(); 
					List<SqlRptPagoComisionDetallado> lista = (List<SqlRptPagoComisionDetallado>) filterService.findBySqlFilter(new RptPagoComisionistaDetalleSqlFilter(
							FechaInicio,
							CboHoraIni,
							CboMinIni,
							FechaFin,
							HoraFin,
							MinFin		
					));
					if (lista != null){
						for (SqlRptPagoComisionDetallado elem: lista) {
							if(elem.getComisionPagada()!=0) {
								listaFin.add(elem);
							}
						}
						contenidoMap.put(hoja.getTitulo(), listaFin);
					}
				}else if(hoja.getTitulo().equals("PagoAsimiladosLo")){
					List<SqlRptPagoAsimilados> lista = (List<SqlRptPagoAsimilados>) filterService.findBySqlFilter(new RptAsimiladosSqlFilter(
							FechaInicio,
							CboHoraIni,
							CboMinIni,
							FechaFin,
							HoraFin,
							MinFin		
					));
					if (lista != null){
						contenidoMap.put(hoja.getTitulo(), lista);
					}
				}
				
			}
			
			return contenidoMap;
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Al generar consultarReportesPagoComisionistas");
		}
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comision.ReportePagoComisionistasService#consultarPagoComisionistas(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Long, boolean)
	 */
	@Override
	public List<SqlReportePagoComisionistas> consultarPagoComisionistas(String fechaInicial, String fechaFinal, String nombre, String paterno, String materno, String rfc) throws FinanMadridException {
		try {
			List<SqlReportePagoComisionistas> list = (List<SqlReportePagoComisionistas>) filterService.findBySqlFilter(new ReportePagoComisionistasSqlFilter(fechaInicial, fechaFinal, nombre, paterno, materno, rfc));
			List<SqlReportePagoComisionistas> list2 = new ArrayList<SqlReportePagoComisionistas>();
			
			for (SqlReportePagoComisionistas element : list) {
				PagoComisiones pagoComisiones = (PagoComisiones) findUniqueByProperties(PagoComisiones.class, "idPagoComision = ? ", element.getId().getIdPagoComision());
					
				CatComisionistas catComisionistas = (CatComisionistas) findUniqueByProperties(CatComisionistas.class, "idComisionista = ? ", pagoComisiones.getRelComisionistaOperaciones().getId().getCatComisionistas().getIdComisionista());
				Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, "numeroContrato = ? ", element.getNumeroContrato());
				
				PagoComisionImportesBean pagoComision = impuestosManejador.calcularImpuestosComisionista(
						  operaciones.getIdOper()
						, Parser.mkDate(element.getFechaPago())
						, catComisionistas
						, element.getImportePago()
						);
				element.setImportePago(Parser.redondear(pagoComision.getImporte()));
				
				list2.add(element);
			}
			
			return list;
		} catch (Exception e) {
			log.error(e);
			throw new FinanMadridException("");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comision.ReportePagoComisionistasService#contarPagoComisionistas(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String)
	 */
	@Override
	public Integer contarPagoComisionistas(String fechaInicial, String fechaFinal, String nombre, String paterno, String materno, String rfc) throws FinanMadridException {
		try {
			ReportePagoComisionistasSqlFilter reportePagoComisionistasSqlFilter = new ReportePagoComisionistasSqlFilter(fechaInicial, fechaFinal, nombre, paterno, materno, rfc);
			reportePagoComisionistasSqlFilter.setUniqueOperation(UniqueOperation.count());			
			return ((BigDecimal)filterService.getUniqueResultBySqlFilter(reportePagoComisionistasSqlFilter)).intValue();
			
		} catch (Exception e) {
			log.error(e);
			throw new FinanMadridException("");
		}
	}
	

	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setImpuestosManejador(ImpuestosService impuestosManejador) {
		this.impuestosManejador = impuestosManejador;
	}
	
	
}
