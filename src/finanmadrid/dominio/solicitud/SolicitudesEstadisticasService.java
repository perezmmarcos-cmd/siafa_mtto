package finanmadrid.dominio.solicitud;

import java.util.List;

import finanmadrid.dominio.SiafaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.SqlSolicitantes;


/**
 * Estadisticas generales de las operaciones
 *  
 * @author amarroqu
 */
public interface SolicitudesEstadisticasService extends SiafaService{
	
	/**
	 * 
	 * @param prescriptor
	 * @param incluye
	 * @param estatusOperacionId
	 * @return
	 * @throws FinanMadridException
	 */
	public int contarSolicitudes(final DatosPerNiveles prescriptor, final boolean incluye, final Long... estatusOperacionId) throws FinanMadridException;
	
	
	/**
	 * 
	 * @param operacion
	 * @param prospectoOperacion
	 * @return
	 * @throws FinanMadridException
	 */
	public double consultarMontoFinanciado(final UniqueOperation operacion, final ProspectoOperaciones prospectoOperacion) throws FinanMadridException;
	
	/**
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
	 * public Double calcularMontoFinanciado(final UniqueOperation operacion, final DatosPerNiveles prescriptor, final boolean incluye, final Long... estatusOperacionId) throws FinanMadridException
	 * @param operacion
	 * @param prescriptor
	 * @param incluye
	 * @param estatusOperacionId
	 * @return
	 * @throws FinanMadridException
	 */
	public Double consultarMontoFinanciado(final UniqueOperation operacion, final DatosPerNiveles prescriptor, final boolean incluye, final Long... estatusOperacionId) throws FinanMadridException;
	
	/**
	 * 
	 * @param operacion
	 * @param solicitante
	 * @param estatusOperacionId
	 * @return
	 * @throws FinanMadridException
	 */
	public double consultarMontoFinanciado(final UniqueOperation operacion, final SqlSolicitantes solicitante, final Long... estatusOperacionId) throws FinanMadridException;
	
	/**
	 * 
	 * @param operacion
	 * @param solicitante
	 * @param estatusOperacionId
	 * @return
	 * @throws FinanMadridException
	 */
	public double consultarMontoFinanciado(UniqueOperation operacion, List<SqlSolicitantes> solicitante, Long... estatusOperacionId) throws FinanMadridException;
}