package finanmadrid.dominio.autorizaciones.detalleSolicitud.morales;

import java.util.List;

import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.InfJuridica;
import finanmadrid.persistencia.pojo.Morales;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.ProspectosMorales;
import finanmadrid.persistencia.pojo.SqlRefComerciales;
import finanmadrid.persistencia.pojo.SqlSolicitantes;
import finanmadrid.persistencia.pojo.Telefonos;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface DatosGeneralesMoralesService  {


	/**
	 * Regresa persona moral (Morales) filtrado por su RFC
	 * 
	 * @param rfc
	 * @return
	 * @throws FinanMadridException
	 */
	public Morales getMoralByRfc(final String rfc) throws FinanMadridException;
	
	/**
 	  * Regresa persona moral (Morales) filtrado por datos de la solicitud 	
	  * 
	  * @param prospectoOperacion
	  * @param idPersona
	  * @param tipoAccesorio
	  * @param rol
	  * @return
	  * @throws FinanMadridException
	  */
	 public Morales getMoral(final ProspectoOperaciones prospectoOperacion, final Long idPersona,final TipoAccesorio tipoAccesorio, final Rol rol) throws FinanMadridException ;
	
	/**
	 * Regresa informacion juridica (InfJuridica) de persona moral filtrado por datos de la solicitud
	 * 
	 * @param prospectoOperacion
	 * @param idPersona
	 * @param tipoAccesorio
	 * @param rol
	 * @return
	 * @throws FinanMadridException
	 */
	public InfJuridica getInfJuridica(final ProspectoOperaciones prospectoOperacion, final Long idPersona, final Long idRol) throws FinanMadridException ;
	
	 
	/**
	 * Regresa datos adicionales (InfJuridica) de persona moral filtrado por datos de la solicitud
	 * 
	 * @param prospectoOperacion
	 * @param idPersona
	 * @param idRol
	 * @return
	 * @throws FinanMadridException
	 */
	public ProspectosMorales consultarProspectosMoral(final ProspectoOperaciones prospectoOperacion, final Long idPersona, final Long idRol) throws FinanMadridException;
	
	
	/**
	 * Regresa telefono (Telefonos) de persona moral filtrado por datos de la solicitud
	 * 
	 * @param prospectoOperaciones
	 * @param idPersona
	 * @param tipoPersona
	 * @return
	 * @throws FinanMadridException
	 */
	public List<Telefonos> consultarTelefonos(ProspectoOperaciones prospectoOperaciones,Long idPersona,TipoPersona tipoPersona,Long rol) throws FinanMadridException;
	
	
	/**
	 * Regresa domicilio (Domicilios) de persona moral filtrado por datos de la solicitud
	 * 
	 * @param prospectoOperaciones
	 * @param idPersona
	 * @param tipoPersona
	 * @return
	 * @throws FinanMadridException
	 */
	public List<Domicilios> consultarDomicilios(ProspectoOperaciones prospectoOperaciones,Long idPersona,TipoPersona tipoPersona,Long rol) throws FinanMadridException;
	
	/**
	 * Regresa una lista de las referencias comerciales del titular de la solicitud.
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlRefComerciales> consultarRefComerciales(final Long idProsOper) throws FinanMadridException;
	
	/**
	 * Regresa una lista de accionistas pertenecientes al titular Moral de la solicitud.
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlSolicitantes> consultarAccionistas(final Long idProsOper) throws FinanMadridException;
}
