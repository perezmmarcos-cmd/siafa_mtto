/**
 * 
 */
package finanmadrid.dominio.soporte;

import java.util.List;

import org.fmm.sc.Servicio;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;

/**
 * @author AMARROQUIN
 *
 */
public interface ServiciosRemotosService {

	/**
	 * Consulta datos de conexión a servicios remotos del sistema
	 * 
	 * @param idTipoServicio
	 * @param idAmbiente
	 * @param idProveedor
	 * @param uri
	 * @param descripcion
	 * @return
	 * @throws FinanMadridException
	 */
	public List<Servicio> consultarServicios(final Long idTipoServicio, final Long idAmbiente, final Long idProveedor,final String uri, final String descripcion) throws FinanMadridException;
	

	/**
	 * Guarda datos de conexión a servicios remotos del sistema
	 * 
	 * @param idServicio
	 * @param idTipoServicio
	 * @param idAmbiente
	 * @param idProveedor
	 * @param uri
	 * @param port
	 * @param descripcion
	 * @param usuario
	 * @param password
	 * @param keyStorePath
	 * @param timeoutConexion
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void guardarServicio(final Long idServicio, final Long idTipoServicio, final Long idAmbiente, final Long idProveedor,final String uri, final Integer port,  final String descripcion, final String usuario, final String password, final String keyStorePath, final Integer timeoutConexion, final String alias) throws FinanMadridException, ValidationException;
	
	
	/**
	 * Elimina datos de conexión a servicios remotos del sistema
	 * 
	 * @param idServicio
	 * @param idTipoServicio
	 * @param idAmbiente
	 * @param idProveedor
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void eliminarServicio(final Long idServicio, final Long idTipoServicio, final Long idAmbiente, final Long idProveedor) throws FinanMadridException, ValidationException;
	
}
