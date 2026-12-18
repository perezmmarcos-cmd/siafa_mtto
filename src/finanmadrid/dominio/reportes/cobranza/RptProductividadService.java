package finanmadrid.dominio.reportes.cobranza;

import java.util.List;

import finanmadrid.beans.cobranza.GestoresIndicadoresBean;
import finanmadrid.beans.cobranza.GestoresIndicadoresPromedioBean;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.catalogos.SqlGestores;
import finanmadrid.persistencia.pojo.reportes.SqlReporteIndicadores;
import finanmadrid.persistencia.pojo.reportes.SqlReporteIndicadoresPromesas;
import finanmadrid.persistencia.pojo.reportes.SqlReporteProductividad;

/**
 * @author MCHAVEZ
 * @since 27/11/2015
 *
 */

public interface RptProductividadService {

	/**
	 * 
	 * @return lista de Productividad del área de cobranza
	 * @throws FinanMadridException
	 */
	public List<SqlReporteProductividad> listaProductividad(String fechaInicio, String fechaFin) throws FinanMadridException;
	
	/**
	 * 
	 * @return lista de Productividad del área de cobranza por fecha y gestor
	 * @throws FinanMadridException
	 */
	public List<SqlReporteProductividad> listaProductividad(String fechaInicio, String fechaFin, Long idUsuario) throws FinanMadridException;

	/**
	 * 
	 * @return lista de Gestores del área de cobranza
	 * @throws FinanMadridException
	 */
	public List<SqlGestores> listaGestores() throws FinanMadridException;
	
	/**
	 * 
	 * @return lista de Indicadores respuestas del cliente del área de cobranza
	 * @throws FinanMadridException
	 */
	public List<SqlReporteIndicadores> listaIndicadores(String fechaInicio, String fechaFin) throws FinanMadridException;
	
	/**
	 * 
	 * @return lista de Indicadores contacto del área de cobranza
	 * @throws FinanMadridException
	 */
	public List<SqlReporteIndicadores> listaIndicadoresContacto(String fechaInicio, String fechaFin) throws FinanMadridException;	

	/**
	 * 
	 * @return lista de Indicadores por gestor del área de cobranza
	 * @throws FinanMadridException
	 */
	public List<GestoresIndicadoresBean> listaIndicadoresBean(List<SqlGestores> lstGestores, List<SqlReporteIndicadores> lstIndicadores, List<SqlReporteIndicadores> lstIndicadoresContacto, List<SqlReporteIndicadoresPromesas> lstIndicadoresPromesas) throws FinanMadridException;

	/**
	 * 
	 * @return lista de Indicadores promesas del área de cobranza
	 * @throws FinanMadridException
	 */	
	public List<SqlReporteIndicadoresPromesas> listaIndicadoresPromesas(String fechaInicio, String fechaFin, boolean flag) throws FinanMadridException;
	
	/**
	 * 
	 * @return lista de Indicadores por gestor del área de cobranza (Promedio)
	 * @throws FinanMadridException
	 */
	public List<GestoresIndicadoresPromedioBean> listaIndicadoresBeanPromedio(List<SqlGestores> lstGestores, List<SqlReporteIndicadores> lstIndicadores, List<SqlReporteIndicadores> listIndicadoresContacto, List<SqlReporteIndicadoresPromesas> lstIndicadoresPromesas, int diasHabiles) throws FinanMadridException;
	
}
