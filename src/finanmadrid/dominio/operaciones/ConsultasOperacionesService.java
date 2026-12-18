package finanmadrid.dominio.operaciones;

import java.util.Date;
import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlDatosOperacion;
import finanmadrid.persistencia.pojo.SqlDatosProspectoVehiculo;
import finanmadrid.persistencia.pojo.SqlOperacionCliente;


/**
 * Estadisticas generales de las operaciones
 *  
 * @author amarroqu
 */
public interface ConsultasOperacionesService {
	
	/**
	 * 
	 * @param fechaInicio
	 * @param fechaFin
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlDatosOperacion> consultarDatosIniciales(final Date fechaInicio, final Date fechaFin) throws FinanMadridException;
	
	/**
	 * 
	 * @param fechaInicio
	 * @param fechaFin
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlDatosOperacion> consultarLiquidados(final Date fechaInicio, final Date fechaFin) throws FinanMadridException;
	
	
	/**
	 * Regresa colleccion de datos basicos de operacion y cliente  (SqlOperacionCliente)
	 * 
	 * @param numeroContrato
	 * @param nombre - nombre cliente
	 * @param paterno - Apellido paterno cliente 
	 * @param materno - Apellido materno cliente
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlOperacionCliente> consultarOperacionesDatosCliente(final String numeroContrato, final String nombre , final String paterno, final String materno) throws FinanMadridException;

	/**
	 * Regresa objeto SqlOperacionCliente
	 * 
	 * @param idOper
	 * @return
	 * @throws FinanMadridException
	 */
	public SqlOperacionCliente consultarOperacionesDatosCliente(final Long idOper) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public SqlDatosProspectoVehiculo consultarDatosVehiculo(final Long idProsOper) throws FinanMadridException;
	
}