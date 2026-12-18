/**
 * 
 */
package finanmadrid.dominio.catalogos.tarifas;

import java.util.Date;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.model.nopersistente.solicitud.SqlPrecondicionesTarifa;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.tarifas.CatTarifas;
import finanmadrid.persistencia.pojo.tarifas.SqlCondicionesTarifa;
import finanmadrid.persistencia.pojo.tarifas.SqlTarifas;
import finanmadrid.persistencia.pojo.tarifas.SqlTarifasRamoUso;
import finanmadrid.persistencia.pojo.tarifas.VwTarifas;

/**
 * @author AMARROQUIN
 *
 */
public interface ConsultasTarifasService {
	
	
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public List<ClaveDescripcion> consultarRangoAntiguedad(final Long modelo) throws FinanMadridException;
	
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public List<VwTarifas> consultarTarifas(final String nombre, final Date fechaFin, final Date fechaInicio, final Long tipoAuto, final Long tipoPersona, final Long tipoPlan, final Long anio, Long idClienteEmpleado) throws FinanMadridException;

	/**
	 * 
	 * @param cveTarifa
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlCondicionesTarifa> consultarCondiciones(final Long cveTarifa) throws FinanMadridException;
	
	/**
	 * 
	 * @param cveTarifa
	 * @param plazo
	 * @return
	 * @throws FinanMadridException
	 */
	public SqlCondicionesTarifa consultarCondiciones(Long cveTarifa, Long plazo) throws FinanMadridException;
	
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlTarifas> consultarActivas() throws FinanMadridException;
	
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlTarifasRamoUso> consultarTarifaUsoRamo(Long cveTarifa) throws FinanMadridException;
	
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public List<CatTarifas> consultarVencidas() throws FinanMadridException;
	
	/**
	 * 
	 * @param idUsuario
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public List<ClaveDescripcion> consultarTarifasCotizador(final Long idProsOper,final CatUsuarios... usuarios) throws FinanMadridException;
	
	/**
	 * 
	 * @param idUsuario
	 * @param tipoPersona
	 * @param tipoAuto
	 * @param modelo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<ClaveDescripcion> consultarTarifasCotizador(final Long tipoAuto, final Long antiguedad, final Long tipoPersona, final CatUsuarios... usuarios) throws FinanMadridException;
	
	/**
	 * 
	 * @param idUsuario
	 * @param tipoPersona
	 * @param tipoAuto
	 * @param modelo
	 * @param idEmpleado
	 * @return
	 * @throws FinanMadridException
	 */
	public List<ClaveDescripcion> consultarTarifasCotizador(final Long tipoAuto, final Long antiguedad, final Long tipoPersona, final Long idEmpleado, final Long cveRamo, final Long cveUsoVehiculo, final CatUsuarios... usuarios) throws FinanMadridException;
	
	public List<ClaveDescripcion> consultarTarifasCotizador(final Long tipoAuto, final Long antiguedad, final Long tipoPersona, final Long idEmpleado, final CatUsuarios... usuarios) throws FinanMadridException;
	
	public List<ClaveDescripcion> consultarTarifasCotizador2(final Long tipoAuto, final Long antiguedad, final Long tipoPersona, final Long idEmpleado, final Long cveRamo, final Long cveUsoVehiculo, final CatUsuarios... usuarios) throws FinanMadridException;
	
	/**
	 * 
	 * @param cveTarifa
	 * @param plazoInicial
	 * @param plazoFinal
	 * @return
	 * @throws FinanMadridException
	 */
	public SqlCondicionesTarifa consultarCondiciones(final Long cveTarifa, final Long plazoInicial, final Long plazoFinal) throws FinanMadridException;

	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public SqlPrecondicionesTarifa consultarPrecondicionesTarifa(final Long idProsOper) throws FinanMadridException;
}
