package finanmadrid.dominio.operaciones.estadisticas;

import java.util.List;

import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.SqlSolicitantes;


/**
 * Estadisticas generales de las operaciones
 *  
 * @author amarroqu
 */
public interface OperacionesEstadisticasService {
	
	/**
	 * 
	 * @param prescriptor
	 * @param estatusOperacionId
	 * @return
	 * @throws FinanMadridException
	 */
	public int contarOperaciones(final DatosPerNiveles prescriptor, final boolean incluye, final Long... estatusOperacionId) throws FinanMadridException;
	
	/**
	 * 
	 * @param solicitante
	 * @param estatusOperacionId
	 * @return
	 * @throws FinanMadridException
	 */
	public double consultarCapitalExigible(final SqlSolicitantes solicitante, final Long... estatusOperacionId) throws FinanMadridException;
	
	
	/**
	 * 
	 * @param solicitante
	 * @param estatusOperacionId
	 * @return
	 * @throws FinanMadridException
	 */
	public double consultarCapitalNoExigible(final SqlSolicitantes solicitante, final Long... estatusOperacionId) throws FinanMadridException;
	/**
	 * 
	 * @param solicitantesList
	 * @param estatusOperacionId
	 * @return
	 * @throws FinanMadridException
	 */
	public double consultarSaldoInsoluto(final List<SqlSolicitantes> solicitantesList, final Long... estatusOperacionId) throws FinanMadridException;
	
	/**
	 * 
	 * @param operacion
	 * @param prescriptor
	 * @param incluye
	 * @param estatusOperacionId
	 * @return
	 * @throws FinanMadridException
	 */
	public double consultarSaldoInsoluto(final DatosPerNiveles prescriptor, final boolean incluye, final Long... estatusOperacionId) throws FinanMadridException;
	
	
	/**
	 * 
	 * @param sqlSolicitantesList
	 * @param rol
	 * @param estatusOperacionId
	 * @return
	 * @throws FinanMadridException
	 */
//	public Number calcularSaldos(final UniqueOperation operacion, final List<SqlSolicitantes> sqlSolicitantesList,final Rol rol, final Long... estatusOperacionId) throws FinanMadridException;
	
	/**
	 * 
	 * @param operacion
	 * @param solicitantesList
	 * @param estatusOperacionId
	 * @return
	 * @throws FinanMadridException
	 */
	public Number consultarImpagados(final UniqueOperation operacion, final List<SqlSolicitantes> solicitantesList, final Long... estatusOperacionId) throws FinanMadridException;

	/**
	 * 
	 * @param operacion
	 * @param sqlSolicitantesList
	 * @param rol
	 * @param estatusOperacionId
	 * @return
	 * @throws FinanMadridException
	 */
	public Number consultarImpagados(final UniqueOperation operacion, final List<SqlSolicitantes> sqlSolicitantesList,final Rol rol, final Long... estatusOperacionId) throws FinanMadridException;
	
	/**
	 * 
	 * @param operacion
	 * @param prescriptor
	 * @param incluye
	 * @param estatusOperacionId
	 * @return
	 * @throws FinanMadridException
	 */
	public Number consultarImpagados(final UniqueOperation operacion, final DatosPerNiveles prescriptor, final boolean incluye, final Long... estatusOperacionId) throws FinanMadridException;

	
}