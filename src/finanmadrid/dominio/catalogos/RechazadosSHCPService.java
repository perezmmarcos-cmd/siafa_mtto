package finanmadrid.dominio.catalogos;


import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.catalogos.RechazadosHacienda;



/**
 * 
 * @author AMARROQUIN
 * @version 20/07/2015 - version inicial
 *
 */
public interface RechazadosSHCPService {
	
	
	/**
	 * 
	 * @param rfc
	 * @param nombre
	 * @throws FinanMadridException
	 */
	public void guardarRechazado(String rfc, String nombre, Long idUsuario) throws FinanMadridException;
	
	/**
	 * 
	 * @param idRechazado
	 * @param rfc
	 * @param nombre
	 * @param idUsuario
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void guardarRechazado(Long idRechazado, String rfc, String nombre, Long idUsuario) throws FinanMadridException,ValidationException;
	
	
//	/**
//	 * Hace persistente listado de personas rechazadas por SHCP, a traves de un layout en formato excel.
//	 * 
//	 * @param nombreArchivo
//	 * @param contenido
//	 * @param idUsuario
//	 * @throws FinanMadridException
//	 */
//	public void cargarLoteRechazados(String nombreArchivo, InputStream contenido, Long idUsuario) throws ValidationException,FinanMadridException;
	
	
	/**
	 * Eliminación lógica por lote de las personas rechazas por SHCP
	 * 
	 * @param idRechazadosArray
	 * @throws FinanMadridException
	 */
	public void eliminarLoteRechazados(Long[] idRechazadosArray) throws FinanMadridException;
	
	
	/**
	 * Eliminación lógica de la persona rechaza por SHCP
	 * 
	 * @param idRechazado
	 * @throws FinanMadridException
	 */
	public void eliminarRechazado(Long idRechazado) throws FinanMadridException;
	
	/**
	 * Eliminación lógica de todos las personas rechazas por SHCP
	 * 
	 * @param idRechazado
	 * @throws FinanMadridException
	 */
	public void eliminarRechazados() throws FinanMadridException;
	
	/**
	 * 
	 * @param rfc
	 * @param nombre
	 * @return
	 * @throws FinanMadridException
	 */
	public List<RechazadosHacienda> consultaLoteRechazados(final String rfc, final String nombre) throws FinanMadridException;
	
	
}
