package finanmadrid.dominio.telefonos;

import java.util.List;

import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoTelefono;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlTelefonos;
import finanmadrid.persistencia.pojo.Telefonos;

/**
 * 
 * @author amarroqu
 */
public interface TelefonosService {

	/**
	 * Regresa una lista de Telefonos 
	 * 
	 * @param prospectoOperacion
	 * @param idPersona
	 * @param idRol
	 * @return
	 */
	public List<Telefonos> consultarTelefonos(final Long idProsOper, final Long idPersona,TipoPersona tipoPersona,Long idRol) throws FinanMadridException;
	
	/**
	 * Regresa la informacion de un telefono en un pojo SqlTelefonos
	 * 
	 * @param idProsOper
	 * @param idPersona
	 * @param tipoPersona
	 * @param rol
	 * @param tipoTelefono
	 * @return
	 * @throws FinanMadridException
	 */
	public SqlTelefonos consultarTelefono(final Long idProsOper, final Long idPersona, final TipoPersona tipoPersona,final Rol rol, final TipoTelefono tipoTelefono) throws FinanMadridException;
	
	/**
	 * Guarda o actualiza un telefono 
	 * 
	 * @param telefonoBean
	 * @return
	 * @throws FinanMadridException
	 */
	public Telefonos guardarTelefono(final SqlTelefonos telefonoBean) throws FinanMadridException;
	
	/**
	 * Elimina fisicamente telefeno de la base de datos
	 * 
	 * @param idTelefono
	 * @throws FinanMadridException
	 */
	public void eliminarTelefono(final Long idTelefono) throws FinanMadridException;
}
