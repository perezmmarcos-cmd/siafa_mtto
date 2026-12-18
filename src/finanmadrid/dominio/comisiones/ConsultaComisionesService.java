package finanmadrid.dominio.comisiones;

import java.io.InputStream;
import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlComisionesOperacion;

/**
 * 
 * @author amarroqu
 *
 */
public interface ConsultaComisionesService  {

	/**
	 * 
	 * @param parametros
	 * @param fechaInicial
	 * @param fechaFinal
	 * @throws FinanMadridException
	 */
	public Integer consultarComisionOperacionesTotal(SqlComisionesOperacion parametros, String fechaInicial, String fechaFinal) throws FinanMadridException;
	
	/**
	 * 
	 * 
	 * @param parametros
	 * @param fechaInicial
	 * @param fechaFinal
	 * @param index
	 * @param maxRows
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlComisionesOperacion> consultarComisionOperacionesLista(SqlComisionesOperacion parametros, String fechaInicial, String fechaFinal, final int index, final int maxRows) throws FinanMadridException;
	
	/**
	 * 
	 * @param parametros
	 * @param fechaInicial
	 * @param fechaFinal
	 * @param index
	 * @param maxRows
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlComisionesOperacion> consultarComisionOperacionesLista(SqlComisionesOperacion parametros, String fechaInicial, String fechaFinal) throws FinanMadridException;
	
	
	/**
	 * 
	 * @param nombreArchivo
	 * @param contenido
	 * @param idUsuario
	 * @param validacionOguardado
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
//	public void guardarAsignacionComisionesConfiguracionGeneral(String nombreArchivo, InputStream contenido, Long idUsuario, boolean validacionOguardado) 
//	throws FinanMadridException, ValidationException;

	/**
	 * 
	 * @param nombreArchivo
	 * @param contenido
	 * @param idUsuario
	 * @param validacionOguardado
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
//	public void guardarPagoComisionesConfiguracionGeneral(String nombreArchivo, InputStream contenido, Long idUsuario, boolean validacionOguardado) 
//	throws FinanMadridException, ValidationException;
	
	
	/**
	 * 
	 * @param nombreArchivo
	 * @param contenido
	 * @param idUsuario
	 * @param validadorOguardar
	 * @throws FinanMadridException
	 */
	public void relacionComisionesConfiguracionGeneral(String nombreArchivo, 
			InputStream contenido, Long idUsuario, boolean validadorOguardar) throws FinanMadridException;
	
}
