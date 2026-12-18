package finanmadrid.dominio.reportes.credito;

import java.util.Date;
import java.util.List;
import java.util.Map;

import finanmadrid.constantes.ReportesConstantes.RptUniverso;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.reportes.RptNuevosSeminuevos;
import finanmadrid.persistencia.pojo.reportes.SqlRptCarteraXOficina;

/**
 * 
 * @author RDIAZ  ENE/2014
 * @version 1.0   Interface del servicio que contiene los métodos para ejecutar
 * 				  los Reportes de Carteras y el Reporte Cartera de Datos.	
 */
public interface ReporteExcepcionesService {

	
	/**
	 * 
	 * @param idPeriodo
	 * @param idPropietarios
	 * @return
	 * @throws FinanMadridException
	 */
//	public List<SqlRptSaldosCartera> consultarSaldosCartera(Long idPeriodo, Long cboClasfCarteraViva, Long... idPropietarios) throws FinanMadridException;
	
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
	public Map<String,List<?>> consultarExcepciones(final int periodo) throws FinanMadridException;
}
