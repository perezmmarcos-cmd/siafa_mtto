package finanmadrid.dominio.reportes.credito;

import java.util.List;
import java.util.Map;

import finanmadrid.constantes.ReportesConstantes.RptUniverso;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.Filter;
import finanmadrid.persistencia.pojo.reportesCIBanco.SqlBajaware5Transac;
import finanmadrid.persistencia.pojo.reportesCIBanco.SqlBajaware_112_BuroComer;
import finanmadrid.persistencia.pojo.reportesCIBanco.SqlBajaware_113_EFComercial;
import finanmadrid.persistencia.pojo.reportesCIBanco.SqlBajaware_11_DatosPM;
import finanmadrid.persistencia.pojo.reportesCIBanco.SqlBajaware_12_DatosPF;
import finanmadrid.persistencia.pojo.reportesCIBanco.SqlBajaware_1_Clientes;
import finanmadrid.persistencia.pojo.reportesCIBanco.SqlBajaware_2_Linea;
import finanmadrid.persistencia.pojo.reportesCIBanco.SqlBajaware_3_Garantias;
import finanmadrid.persistencia.pojo.reportesCIBanco.SqlBajaware_4_Credito;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface BajawareService {

	/**
	 * Regresa información layout bajaware reporte "1_Cliente"
	 * 
	 * @param periodo
	 * @param propietario
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlBajaware_1_Clientes> generarRpt_1_Clientes(Long periodo, Propietario propietario, RptUniverso rptBajawareUniverso) throws FinanMadridException;
	
	/**
	 * Regresa información layout bajaware reporte ""
	 * 
	 * @param periodo
	 * @param propietario
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlBajaware_11_DatosPM> generarRpt_11_datosPersonasMorales(Long periodo, Propietario propietario, RptUniverso rptBajawareUniverso) throws FinanMadridException;

	/**
	 * Regresa información layout bajaware reporte "11_datosPersonasMorales"
	 * 
	 * @param periodo
	 * @param propietario
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlBajaware_112_BuroComer>  generarRpt_112_buroComercial(Long periodo, Propietario propietario, RptUniverso rptBajawareUniverso) throws FinanMadridException;
	
	/**
	 * Regresa información layout bajaware reporte "113_EF_Comercial"
	 * 
	 * @param periodo
	 * @param propietario
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlBajaware_113_EFComercial>  generarRpt_113_EF_Comercial(Long periodo, Propietario propietario, RptUniverso rptBajawareUniverso) throws FinanMadridException;
	
	/**
	 * Regresa información layout bajaware reporte "12_DatosPF"
	 * 
	 * @param periodo
	 * @param propietario
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlBajaware_12_DatosPF>  generarRpt_12_DatosPF(Long periodo, Propietario propietario, RptUniverso rptBajawareUniverso) throws FinanMadridException;
	
	/**
	 * Regresa información layout bajaware reporte "2_Linea"
	 * 
	 * @param periodo
	 * @param propietario
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlBajaware_2_Linea>  generarRpt_2_Linea(Long periodo, Propietario propietario, RptUniverso rptBajawareUniverso) throws FinanMadridException;
	
	/**
	 * Regresa información layout bajaware reporte "4_Credito"
	 *  
	 * @param periodo
	 * @param propietario
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlBajaware_4_Credito>  generarRpt_4_Credito(Long periodo, Propietario propietario, RptUniverso rptBajawareUniverso) throws FinanMadridException;
	
	/**
	 * Regresa información layout bajaware reporte "3_Garantias"
	 * 
	 * @param periodo
	 * @param propietario
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlBajaware_3_Garantias>  generarRpt_3_Garantias(Long periodo, Propietario propietario, RptUniverso rptBajawareUniverso) throws FinanMadridException;	
	
	/**
	 * Regresa información layout bajaware reporte "5_Transac"
	 * 
	 * @param periodo
	 * @param propietario
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlBajaware5Transac>  generarRpt_5_Transac(Long periodo, Propietario propietario) throws FinanMadridException;
	
	/**
	 * Regresa un Map con los 8 reportes Bajaware, o bien los especificados en reportesArray
	 * 
	 * @param periodo
	 * @param propietario
	 * @param reportesArray
	 * @param rptBajawareUniverso
	 * @return
	 * @throws FinanMadridException
	 */
	public Map<String,List<?>> generarReportesBajaware(Long periodo, Propietario propietario, ArchivosExcelHoja[] reportesArray, RptUniverso rptBajawareUniverso) throws FinanMadridException;
	
	/**
	 * Regresa un Map con los 8 reportes Bajaware, o bien los especificados en reportesArray
	 * 
	 * @param periodo
	 * @param propietario
	 * @param reportesArray
	 * @param rptBajawareUniverso
	 * @return
	 * @throws FinanMadridException
	 */
	public Map<String,Filter> generarFiltersBajaware(Long periodo, Propietario propietario, ArchivosExcelHoja[] reportesArray, RptUniverso rptBajawareUniverso) throws FinanMadridException;

}
