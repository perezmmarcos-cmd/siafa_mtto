package finanmadrid.dominio.reportes.credito;

import java.util.Date;
import java.util.List;

import finanmadrid.constantes.ReportesConstantes.RptUniverso;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.SqlCarteraContable;
import finanmadrid.persistencia.pojo.SqlCarteraContable2;
import finanmadrid.persistencia.pojo.SqlCarteraDatos;
import finanmadrid.persistencia.pojo.reportes.RptNuevosSeminuevos;
import finanmadrid.persistencia.pojo.reportes.SqlRptCarteraXOficina;
import finanmadrid.persistencia.pojo.reportes.SqlRptSaldosCartera;

/**
 * 
 * @author RDIAZ  ENE/2014
 * @version 1.0   Interface del servicio que contiene los métodos para ejecutar
 * 				  los Reportes de Carteras y el Reporte Cartera de Datos.	
 */
public interface ReporteCarterasService {

	/**
	 * Método que genera Reportes de Cartera con base al tipo de Fuente de
	 * Datos: Reporte Cartera Amortizaciones Reporte Cartera Conta Consolidada
	 * Reporte Cartera Conta Diario
	 * 
	 * @author RDIAZ
	 * @param periodoCont
	 * @param cboCartera
	 * @param cboClasfCarteraViva
	 * @param cboFuenteDatos
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlCarteraContable> generaReporteCartera(String periodoCont, Long cboCartera, Long cboClasfCarteraViva, Long cboFuenteDatos) throws FinanMadridException;
	
	/**
	 * 
	 * @param periodoCont
	 * @param cboCartera
	 * @param cboClasfCarteraViva
	 * @param cboFuenteDatos
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlCarteraContable2> generaReporteCarteraDiario(String periodoCont, Long idPropietario, Long cboClasfCarteraViva, Long idOper) throws FinanMadridException;
	
	/**
	 * Método que genera el Reporte de Cartera de Datos.
	 * 
	 * @author RDIAZ
	 * @param periodContable
	 * @param idPropietario
	 * @return
	 */
	public List<SqlCarteraDatos> generarReporteCarteraDatos(CatPeriodosContables periodoContable, Long idPropietario, Long clasifEstatusCartera) throws FinanMadridException;

	
	/**
	 * 
	 * @param idPeriodo
	 * @param cboClasfCarteraViva
	 * @param idPropietariosArray
	 * @param carterasCIBanco
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlRptSaldosCartera> consultarSaldosCartera(Long idPeriodo, Long estatusCartera, Long[] idPropietariosArray, Long[] carterasCIBanco) throws FinanMadridException;
	
	/**
	 * 
	 * @param fechaActivacion
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlRptCarteraXOficina> consultarCarteraXOficina(Date fechaActivacion, Long idPeriodo) throws FinanMadridException;
	
	/**
	 * Genera informacion de cartera identificando si el vehiculo del credito se adquirio nuevo o seminuevo.
	 * 
	 * @param idPropietario
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<RptNuevosSeminuevos> consultarNuevosSeminuevos(Propietario propietario, Long idPeriodo, RptUniverso universo)  throws FinanMadridException;

	/**
	 * 
	 * @param periodoCont
	 * @param cboCartera
	 * @param cboClasfCarteraViva
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlCarteraContable2> generaReporteCarteraDiarioCompleto(String periodoCont, Long cboCartera, Long cboClasfCarteraViva) throws FinanMadridException;


}
