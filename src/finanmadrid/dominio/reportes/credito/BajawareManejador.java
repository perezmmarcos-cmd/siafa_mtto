package finanmadrid.dominio.reportes.credito;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.constantes.ReportesConstantes.RptUniverso;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.Filter;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.credito.bajaware.Bajaware_112_BuroComerSqlFilter;
import finanmadrid.persistencia.filters.credito.bajaware.Bajaware_113_EF_ComercialSqlFilter;
import finanmadrid.persistencia.filters.credito.bajaware.Bajaware_11_DatosPMSqlFilter;
import finanmadrid.persistencia.filters.credito.bajaware.Bajaware_12_DatosPFSqlFilter;
import finanmadrid.persistencia.filters.credito.bajaware.Bajaware_1_ClientesSqlFilter;
import finanmadrid.persistencia.filters.credito.bajaware.Bajaware_2_LineaSqlFilter;
import finanmadrid.persistencia.filters.credito.bajaware.Bajaware_3_GarantiasSqlFilter;
import finanmadrid.persistencia.filters.credito.bajaware.Bajaware_4_CreditoSqlFilter;
import finanmadrid.persistencia.filters.credito.bajaware.Bajaware_5_Transac2SqlFilter;
import finanmadrid.persistencia.pojo.VwFechaPeriodoConta;
import finanmadrid.persistencia.pojo.reportesCIBanco.SqlBajaware5Transac;
import finanmadrid.persistencia.pojo.reportesCIBanco.SqlBajaware_112_BuroComer;
import finanmadrid.persistencia.pojo.reportesCIBanco.SqlBajaware_113_EFComercial;
import finanmadrid.persistencia.pojo.reportesCIBanco.SqlBajaware_11_DatosPM;
import finanmadrid.persistencia.pojo.reportesCIBanco.SqlBajaware_12_DatosPF;
import finanmadrid.persistencia.pojo.reportesCIBanco.SqlBajaware_1_Clientes;
import finanmadrid.persistencia.pojo.reportesCIBanco.SqlBajaware_2_Linea;
import finanmadrid.persistencia.pojo.reportesCIBanco.SqlBajaware_3_Garantias;
import finanmadrid.persistencia.pojo.reportesCIBanco.SqlBajaware_4_Credito;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("unchecked")
public class BajawareManejador extends SiafaManejador implements BajawareService  {	
	private static Log log = LogFactory.getLog(BajawareManejador.class);
	
	private FilterService filterService;

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.BajawareService#generarRpt_1_Clientes(java.lang.Long, finanmadrid.constantes.SiafaConstantes.Propietario)
	 */
	@Override
	public List<SqlBajaware_1_Clientes> generarRpt_1_Clientes(Long periodo, Propietario propietario, RptUniverso rptBajawareUniverso) throws FinanMadridException {
		log.debug("Generando reporte Bajaware 1_Clientes...");
		try {
			List<SqlBajaware_1_Clientes> reporteList = new ArrayList<SqlBajaware_1_Clientes>();
			Bajaware_1_ClientesSqlFilter sqlfilter = new Bajaware_1_ClientesSqlFilter(periodo, propietario,rptBajawareUniverso);
			reporteList =  (List<SqlBajaware_1_Clientes>) filterService.findBySqlFilter(sqlfilter);
			return reporteList;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al generar reporte Bajaware 1_Clientes");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.BajawareService#generarRpt_11_datosPersonasMorales(java.lang.Long, finanmadrid.constantes.SiafaConstantes.Propietario)
	 */
	@Override
	public List<SqlBajaware_11_DatosPM> generarRpt_11_datosPersonasMorales(Long periodo, Propietario propietario, RptUniverso rptBajawareUniverso) throws FinanMadridException {
		log.debug("Generando reporte Bajaware 11_DatosPM...");
		try {
			List<SqlBajaware_11_DatosPM> reporteList = new ArrayList<SqlBajaware_11_DatosPM>();
			Bajaware_11_DatosPMSqlFilter sqlfilter = new Bajaware_11_DatosPMSqlFilter(periodo, propietario,rptBajawareUniverso);
			reporteList =  (List<SqlBajaware_11_DatosPM>) filterService.findBySqlFilter(sqlfilter);
			return reporteList;
		} catch (Exception e) {			
			throw new FinanMadridException(e,"error.general","Al generar reporte Bajaware 11_DatosPM");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.BajawareService#generarRpt_111_buroComercial(java.lang.Long, finanmadrid.constantes.SiafaConstantes.Propietario)
	 */
	@Override
	public List<SqlBajaware_112_BuroComer>  generarRpt_112_buroComercial(Long periodo, Propietario propietario, RptUniverso rptBajawareUniverso) throws FinanMadridException {
		log.debug("Generando reporte Bajaware 112_BuroComer...");
		try {
			List<SqlBajaware_112_BuroComer> reporteList = new ArrayList<SqlBajaware_112_BuroComer>();
			Bajaware_112_BuroComerSqlFilter sqlfilter = new Bajaware_112_BuroComerSqlFilter(periodo, propietario,rptBajawareUniverso);
			reporteList =  (List<SqlBajaware_112_BuroComer>) filterService.findBySqlFilter(sqlfilter);			
			return reporteList;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al generar reporte Bajaware 112_BuroComer");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.BajawareService#generarRpt_113_EF_Comercial(java.lang.Long, finanmadrid.constantes.SiafaConstantes.Propietario)
	 */
	@Override
	public List<SqlBajaware_113_EFComercial>  generarRpt_113_EF_Comercial(Long periodo, Propietario propietario, RptUniverso rptBajawareUniverso) throws FinanMadridException {
		log.debug("Generando reporte Bajaware 113_EF_Comercial...");
		try {
			List<SqlBajaware_113_EFComercial> reporteList = new ArrayList<SqlBajaware_113_EFComercial>();
			SqlFilter sqlfilter = new Bajaware_113_EF_ComercialSqlFilter(periodo, propietario,rptBajawareUniverso);
			reporteList =  (List<SqlBajaware_113_EFComercial>) filterService.findBySqlFilter(sqlfilter);						
			return reporteList;
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al generar reporte Bajaware 113_EF_Comercial");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.BajawareService#generarRpt_12_DatosPF(java.lang.Long, finanmadrid.constantes.SiafaConstantes.Propietario)
	 */
	@Override
	public List<SqlBajaware_12_DatosPF>  generarRpt_12_DatosPF(Long periodo, Propietario propietario, RptUniverso rptBajawareUniverso) throws FinanMadridException {
		log.debug("Generando reporte Bajaware 12_DatosPF...");
		try {
			List<SqlBajaware_12_DatosPF> reporteList = new ArrayList<SqlBajaware_12_DatosPF>();
			Bajaware_12_DatosPFSqlFilter sqlfilter = new Bajaware_12_DatosPFSqlFilter(periodo, propietario,rptBajawareUniverso);
			reporteList =  (List<SqlBajaware_12_DatosPF>) filterService.findBySqlFilter(sqlfilter);
			return reporteList;
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al generar reporte Bajaware 12_DatosPF");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.BajawareService#generarRpt_2_Linea(java.lang.Long, finanmadrid.constantes.SiafaConstantes.Propietario)
	 */
	@Override
	public List<SqlBajaware_2_Linea>  generarRpt_2_Linea(Long periodo, Propietario propietario, RptUniverso rptBajawareUniverso) throws FinanMadridException {
		log.debug("Generando reporte Bajaware 2_Linea...");
		try {
			List<SqlBajaware_2_Linea> reporteList = new ArrayList<SqlBajaware_2_Linea>();
			Bajaware_2_LineaSqlFilter sqlfilter = new Bajaware_2_LineaSqlFilter(periodo, propietario,rptBajawareUniverso);
			reporteList =  (List<SqlBajaware_2_Linea>) filterService.findBySqlFilter(sqlfilter);
			return reporteList;
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al generar reporte Bajaware 2_Linea");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.BajawareService#generarRpt_4_Credito(java.lang.Long, finanmadrid.constantes.SiafaConstantes.Propietario)
	 */
	@Override
	public List<SqlBajaware_4_Credito>  generarRpt_4_Credito(Long periodo, Propietario propietario, RptUniverso rptBajawareUniverso) throws FinanMadridException {
		log.debug("Generando reporte Bajaware 4_Credito...");
		try {
			List<SqlBajaware_4_Credito> reporteList = new ArrayList<SqlBajaware_4_Credito>();
			Bajaware_4_CreditoSqlFilter sqlfilter = new Bajaware_4_CreditoSqlFilter(periodo, propietario,rptBajawareUniverso);
			reporteList =  (List<SqlBajaware_4_Credito>) filterService.findBySqlFilter(sqlfilter);
			return reporteList;
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al generar reporte Bajaware 4_Credito");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.BajawareService#generarRpt_3_Garantias(java.lang.Long, finanmadrid.constantes.SiafaConstantes.Propietario)
	 */
	@Override
	public List<SqlBajaware_3_Garantias>  generarRpt_3_Garantias(Long periodo, Propietario propietario, RptUniverso rptBajawareUniverso) throws FinanMadridException {
		log.debug("Generando reporte Bajaware 3_Garantias...");
		try {
			List<SqlBajaware_3_Garantias> reporteList = new ArrayList<SqlBajaware_3_Garantias>();
			Bajaware_3_GarantiasSqlFilter sqlfilter = new Bajaware_3_GarantiasSqlFilter(periodo, propietario,rptBajawareUniverso);
			reporteList =  (List<SqlBajaware_3_Garantias>) filterService.findBySqlFilter(sqlfilter);
			return reporteList;
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al generar reporte Bajaware 3_Garantias");
		}
	}	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.BajawareService#generarRpt_5_Transac(java.lang.Long, finanmadrid.constantes.SiafaConstantes.Propietario)
	 */
	@Override
	public List<SqlBajaware5Transac>  generarRpt_5_Transac(Long periodo, Propietario propietario) throws FinanMadridException {
		log.debug("Generando reporte Bajaware 5_Transac...");
		try {
			
			VwFechaPeriodoConta periodoFecha = (VwFechaPeriodoConta) findById(periodo, VwFechaPeriodoConta.class);  
			SqlFilter sqlfilter = new Bajaware_5_Transac2SqlFilter(periodo, propietario, periodoFecha.getFechaFin());
			return (List<SqlBajaware5Transac>) filterService.findBySqlFilter(sqlfilter);
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al generar reporte Bajaware 5_Transac");
		}
	}	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.BajawareService#generarReportesBajaware(java.lang.Long, finanmadrid.constantes.SiafaConstantes.Propietario, java.lang.Long[])
	 */
	@Override
	public Map<String,List<?>> generarReportesBajaware(Long periodo, Propietario propietario, ArchivosExcelHoja[] reportesArray, RptUniverso rptBajawareUniverso) throws FinanMadridException {
		try {
			Map<String,List<?>> contenidoMap = new HashMap<String, List<?>>();
			
			if (reportesArray == null){
				reportesArray = ArchivosExcelHoja.values();
			}
			
			for (ArchivosExcelHoja reporte: reportesArray) {
				List<?> contenidoList =  null;
				switch (reporte) {
				case BW_CLIENTES:
					contenidoList = generarRpt_1_Clientes(periodo, propietario, rptBajawareUniverso);
					break;
				case BW_BURO_COMERCIAL:
					contenidoList =  generarRpt_112_buroComercial(periodo, propietario, rptBajawareUniverso);
					break;
				case BW_CREDITO:
					contenidoList =  generarRpt_4_Credito(periodo, propietario, rptBajawareUniverso);
					break;
				case BW_EF_COMERCIAL:
					contenidoList =  generarRpt_113_EF_Comercial(periodo, propietario, rptBajawareUniverso);
					break;
				case BW_GARANTIAS:
					contenidoList = generarRpt_3_Garantias(periodo, propietario, rptBajawareUniverso);  
					break;
				case BW_LINEA:
					contenidoList = generarRpt_2_Linea(periodo, propietario, rptBajawareUniverso);
					break;
				case BW_PERSONAS_FISICAS:
					contenidoList =  generarRpt_12_DatosPF(periodo, propietario, rptBajawareUniverso);
					break;
				case BW_PERSONAS_MORALES:
					contenidoList =  generarRpt_11_datosPersonasMorales(periodo, propietario, rptBajawareUniverso);
					break;
				case BW_TRANSAC:
					contenidoList =  generarRpt_5_Transac(periodo, propietario);
					break;
				default:
					break;
				} 
				if (contenidoList != null  && !contenidoList.isEmpty()){
					contenidoMap.put(reporte.getTitulo(), contenidoList);
				}
			}
			
			return contenidoMap;
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al generar reportes Bajaware");
		}
		
	}
	
	
	public Map<String,Filter> generarFiltersBajaware(Long periodo, Propietario propietario, ArchivosExcelHoja[] reportesArray, RptUniverso rptBajawareUniverso) throws FinanMadridException {
		try {
			Map<String,Filter> contenidoMap = new HashMap<String, Filter>();
			
			if (reportesArray == null){
				reportesArray = ArchivosExcelHoja.values();
			}
			
			for (ArchivosExcelHoja reporte: reportesArray) {
//				List<?> contenidoList =  null;
				Filter filter = null;
				switch (reporte) {
				case BW_CLIENTES:
//					contenidoList = generarRpt_1_Clientes(periodo, propietario, rptBajawareUniverso);
					filter = new Bajaware_1_ClientesSqlFilter(periodo, propietario,rptBajawareUniverso);
					break;
				case BW_BURO_COMERCIAL:
//					contenidoList =  generarRpt_112_buroComercial(periodo, propietario, rptBajawareUniverso);
					filter = new Bajaware_112_BuroComerSqlFilter(periodo, propietario,rptBajawareUniverso);
					break;
				case BW_CREDITO:
//					contenidoList =  generarRpt_4_Credito(periodo, propietario, rptBajawareUniverso);
					filter = new Bajaware_4_CreditoSqlFilter(periodo, propietario,rptBajawareUniverso);
					break;
				case BW_EF_COMERCIAL:
//					contenidoList =  generarRpt_113_EF_Comercial(periodo, propietario, rptBajawareUniverso);
					filter = new Bajaware_113_EF_ComercialSqlFilter(periodo, propietario,rptBajawareUniverso);
					break;
				case BW_GARANTIAS:
//					contenidoList = generarRpt_3_Garantias(periodo, propietario, rptBajawareUniverso);
					filter = new Bajaware_3_GarantiasSqlFilter(periodo, propietario,rptBajawareUniverso);
					break;
				case BW_LINEA:
//					contenidoList = generarRpt_2_Linea(periodo, propietario, rptBajawareUniverso);
					filter = new Bajaware_2_LineaSqlFilter(periodo, propietario,rptBajawareUniverso);
					break;
				case BW_PERSONAS_FISICAS:
//					contenidoList =  generarRpt_12_DatosPF(periodo, propietario, rptBajawareUniverso);
					filter = new Bajaware_12_DatosPFSqlFilter(periodo, propietario,rptBajawareUniverso);
					break;
				case BW_PERSONAS_MORALES:
//					contenidoList =  generarRpt_11_datosPersonasMorales(periodo, propietario, rptBajawareUniverso);
					filter = new Bajaware_11_DatosPMSqlFilter(periodo, propietario,rptBajawareUniverso);
					break;
				case BW_TRANSAC:
//					contenidoList =  generarRpt_5_Transac(periodo, propietario);
					VwFechaPeriodoConta periodoFecha = (VwFechaPeriodoConta) findById(periodo, VwFechaPeriodoConta.class);  
					filter = new Bajaware_5_Transac2SqlFilter(periodo, propietario, periodoFecha.getFechaFin());
					break;
				default:
					break;
				} 
				if (filter != null){
					contenidoMap.put(reporte.getTitulo(), filter);
				}
			}
			
			return contenidoMap;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al generar reportes Bajaware");
		}
		
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
}
