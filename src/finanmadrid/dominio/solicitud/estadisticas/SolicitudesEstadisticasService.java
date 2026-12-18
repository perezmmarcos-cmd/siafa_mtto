package finanmadrid.dominio.solicitud.estadisticas;

import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.SqlSolicitantes;
import finanmadrid.persistencia.pojo.reportes.SqlRptHistoriaSolicitudes;


/**
 * Estadisticas generales de las operaciones
 *  
 * @author amarroqu
 */
public interface SolicitudesEstadisticasService {
	
	/**
	 * Regresa el numero de solicitudes por preescriptor
	 * 
	 * @param prescriptor
	 * @param incluye
	 * @param estatusOperacionId
	 * @return
	 * @throws FinanMadridException
	 */
	public int contarSolicitudes(final DatosPerNiveles prescriptor, final boolean incluye, final Long... estatusOperacionId) throws FinanMadridException;
	
	
	/**
	 * Regresa el monto financiado de todas a las operaciones del cliente
	 * 
	 * @param operacion
	 * @param prospectoOperacion
	 * @return
	 * @throws FinanMadridException
	 */
	public double consultarMontoFinanciado(final UniqueOperation operacion, final ProspectoOperaciones prospectoOperacion) throws FinanMadridException;
	
	/**
	 * Regresa el monto financiado de todas a las operaciones del cliente, filtrado por estatus de la operacion
	 * 
	 * @param operacion
	 * @param prospectoOperacion
	 * @param incluye
	 * @param estatusOperacionId
	 * @return
	 * @throws FinanMadridException
	 */
	public double consultarMontoFinanciado(final UniqueOperation operacion, final ProspectoOperaciones prospectoOperacion, final boolean incluye, final Long... estatusOperacionId) throws FinanMadridException;
	
	/**
	 * Regresa el monto financiado total por preescriptor, filtrado por estatus de la operacion
	 * 
	 * @param operacion
	 * @param prescriptor
	 * @param incluye
	 * @param estatusOperacionId
	 * @return
	 * @throws FinanMadridException
	 */
	public Double consultarMontoFinanciado(final UniqueOperation operacion, final DatosPerNiveles prescriptor, final boolean incluye, final Long... estatusOperacionId) throws FinanMadridException;
	
	/**
	 * Regresa el monto financiado total por preescriptor, filtrado por estatus de la operacion
	 * 
	 * @param operacion
	 * @param solicitante
	 * @param estatusOperacionId
	 * @return
	 * @throws FinanMadridException
	 */
	public double consultarMontoFinanciado(final UniqueOperation operacion, final SqlSolicitantes solicitante, final Long... estatusOperacionId) throws FinanMadridException;
	
	/**
	 * Regresa el monto financiado total por preescriptor, filtrado por estatus de la operacion
	 * 
	 * @param operacion
	 * @param solicitante
	 * @param estatusOperacionId
	 * @return
	 * @throws FinanMadridException
	 */
	public double consultarMontoFinanciado(UniqueOperation operacion, List<SqlSolicitantes> solicitante, Long... estatusOperacionId) throws FinanMadridException;
	
	
	/**
	 * Regresa coleccion de objetos que indican el cambio de estatus de las solicitudes generada en determinado mes.
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlRptHistoriaSolicitudes> consultarHistoriaSolicitudes(final Long idPeriodoInicio, final Long idPeriodoFin) throws FinanMadridException;
}