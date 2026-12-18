package finanmadrid.dominio.domicilios;

import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoDomicilio;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.SqlConsultaDomicilios;
import finanmadrid.persistencia.pojo.SqlDomicilios;

/**
 * 
 * @author flagunas
 *
 */
public interface DomiciliosService {

	/**
	 *  Regresa lista de domicilios (Domicilios) filtrado por datos de la solicitud
	 * 
	 * @param prospectoOperaciones
	 * @param idPersona
	 * @param tipoPersona
	 * @return
	 * @throws FinanMadridException
	 */
	public List<Domicilios> consultarDomicilios(final ProspectoOperaciones prospectoOperaciones, final Long idPersona, final TipoPersona tipoPersona, Long rol) throws FinanMadridException;

	/**
	 * Regresa domicilio (Domicilios) filtrado por id la solicitud
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Domicilios consultarDomicilioActualTitular(final Long idProsOper) throws FinanMadridException;
	
	/**
	 * Regresa una lista con los domicilios para un idProsOper
	 * 
	 * @param idProsOper
	 * @param idRol
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlConsultaDomicilios> consultarDomiciliosColonia(final Long idProsOper, final Long idRol, final Long idPersona, TipoPersona tipoPersona) throws FinanMadridException;

	/**
	 * Regresa un registro del domicilio de un idProsOper, se debe especificar
	 * si se requiere el actual o el anterior
	 * 
	 * @param idProsOper
	 * @param idRol
	 * @param tipoDomicilio
	 * @return
	 * @throws FinanMadridException
	 */
	public SqlConsultaDomicilios consultarDomiciliosColonia(final Long idProsOper, final Long idRol, final String tipoDomicilio, final Long idPersona, TipoPersona tipoPersona) throws FinanMadridException;
	

	/**
	 * 
	 * @param idProsOper
	 * @param idPersona
	 * @param rol
	 * @param tipoDomicilio
	 * @return
	 * @throws FinanMadridException
	 */
	public SqlDomicilios consultarDomicilioVO(final Long idProsOper, final Long idPersona, final Rol rol,final TipoDomicilio tipoDomicilio) throws FinanMadridException;
	
	/**
	 * 
	 * @param domicilioVO
	 * @return
	 * @throws FinanMadridException
	 */
	public Domicilios guardarDomicilio(SqlDomicilios domiciliosBean) throws FinanMadridException;
	
	/**
	 * Elimina fisicamente un domicilio de la base de datos
	 * 
	 * @param idDomicilio
	 * @throws FinanMadridException
	 */
	public void eliminarDomicilio(final Long idDomicilio) throws FinanMadridException;

	/**
	 * 
	 * @param cp
	 * @return
	 * @throws FinanMadridException
	 */
	public List<ClaveDescripcion> consultarCatalogoCiudades(final String cp)  throws FinanMadridException;

	/**
	 * 
	 * @param cp
	 * @return
	 * @throws FinanMadridException
	 */
	public List<ClaveDescripcion> consultarCatalogoEstados(final String cp)  throws FinanMadridException;

	/**
	 * 
	 * @param cp
	 * @return
	 * @throws FinanMadridException
	 */
	public List<ClaveDescripcion> consultarCatalogoColonias(final String cp)  throws FinanMadridException;

	/**
	 * 
	 * @param cp
	 * @return
	 * @throws FinanMadridException
	 */
	public boolean isCodigoPostal(String cp) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Domicilios consultarDomicilioFiscal(final Long idProsOper) throws FinanMadridException;
}
