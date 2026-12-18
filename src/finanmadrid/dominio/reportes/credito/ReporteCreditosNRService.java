package finanmadrid.dominio.reportes.credito;
/**
 * @author jeanvega
 */
import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.reportesCIBanco.BajasBIBM;
import finanmadrid.persistencia.pojo.reportesCIBanco.ClientesBIBM;
import finanmadrid.persistencia.pojo.reportesCIBanco.ReservasBIBM;
import finanmadrid.persistencia.pojo.reportesCIBanco.SeguimientoBIBM;
import finanmadrid.persistencia.pojo.reportesCIBanco.ReestructuraBIBM;
import finanmadrid.persistencia.pojo.reportesCIBanco.ReporteBIBM;
import finanmadrid.persistencia.pojo.reportesCIBanco.ReporteCNR;

public interface ReporteCreditosNRService {

	/**
	 * obtiene la informacion correspondiente para el reporte de creditos no revolventes.
	 * 
	 * @author jeanvega
	 * @param ConsultaComisionistasBean
	 * @param index
	 * @param numPag
	 * @return 
	 * @return SqlReportePagoComisionistas
	 * @throws FinanMadridException
	 */
	public List<SeguimientoBIBM> generaReporteSeguimiento(String bimestre, int propietario, String fechaAct) throws FinanMadridException;
	
	/**
	 * obtiene la informacion correspondiente para el reporte de creditos no revolventes.
	 * 
	 * @author jeanvega
	 * @param ConsultaComisionistasBean
	 * @param index
	 * @param numPag
	 * @return 
	 * @return SqlReportePagoComisionistas
	 * @throws FinanMadridException
	 */
	public List<ReporteCNR> generaReporteSeguimientoCnr(String bimestre, int propietario, String fechaAct) throws FinanMadridException;
	
	/***
	 * Se obtiene la informacion para el reporte de reestructuras para creditos no revolventes.
	 *  
	 * @author jeanvega 
	 * @param bimestre
	 * @param propietario
	 * @param fechaAnt
	 * @param fechaAct
	 * @return
	 */
	public List<ReestructuraBIBM> generaReporteReestructuras(String bimestre,int propietario, String fechaAnt, String fechaAct) throws FinanMadridException ;
	
	/***
	 * Se obtiene la informacion para el reporte de bajas para creditos no revolventes.
	 * 
	 * @author jeanvega
	 * @param bimestre
	 * @param propietario
	 * @param tipoCartera
	 * @param fechaActual
	 * @return
	 */
	public List<BajasBIBM> generaReporteBajas(String bimestre,int propietario, Long tipoCartera, String fechaAct) throws FinanMadridException;
	
	/**
	 * Valida que se haya cargado las eprcs en el bimestre a evaluar
	 * 
	 * @param bimestre
	 * @param propietario
	 * @param tipoCartera
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void validarInfoPeridosAnteriores(String bimestre, int propietario, Long tipoCartera) throws FinanMadridException, ValidationException;

	/***
	 * Se obtiene la informacion para el reporte de clientes para creditos no revolventes.
	 * 
	 * @author MCHAVEZ
	 * @param bimestre
	 * @param propietario
	 * @param fechaAnt
	 * @param fechaAct
	 * @return
	 */	
	List<ClientesBIBM> generaReporteClientes(String bimestre, int propietario, String fechaAnt, String fechaAct)	throws FinanMadridException;
	
	/***
	 * Se obtiene la informacion para el reporte de reservas para creditos no revolventes.
	 * 
	 * @author MCHAVEZ
	 * @param bimestre
	 * @param propietario
	 * @return
	 */	
	List<ReservasBIBM> generaReporteReservas(String bimestre, int propietario)	throws FinanMadridException;	
}
