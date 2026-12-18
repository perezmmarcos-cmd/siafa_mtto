package finanmadrid.dominio.solicitud.solicitante.moral;

import java.util.List;

import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.InfJuridica;
import finanmadrid.persistencia.pojo.Morales;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.ProspectosFisicos;
import finanmadrid.persistencia.pojo.SqlRefComerciales;
import finanmadrid.persistencia.pojo.SqlSolicitantes;
import finanmadrid.persistencia.pojo.Telefonos;

public interface DatosGeneralesMoralesService {


	/**
	 * 
	 * @param rfc
	 * @return
	 * @throws FinanMadridException
	 */
	public Morales getMoralByRfc(final String rfc) throws FinanMadridException;
	
	/**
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
	 * 
	 * @param prospectoOperacion
	 * @param idPersona
	 * @param idRol
	 * @return
	 * @throws FinanMadridException
	 */
	public ProspectosFisicos consultarProspectosFisico(final ProspectoOperaciones prospectoOperacion, final Long idPersona, final Long idRol) throws FinanMadridException;
	
	
	/**
	 * 
	 * @param prospectoOperaciones
	 * @param idPersona
	 * @param tipoPersona
	 * @return
	 * @throws FinanMadridException
	 */
	public List<Telefonos> consultarTelefonos(ProspectoOperaciones prospectoOperaciones,Long idPersona,TipoPersona tipoPersona,Long rol) throws FinanMadridException;
	
	
	/**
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
