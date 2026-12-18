package finanmadrid.dominio.clientes;

import finanmadrid.beans.cliente.ClienteBean;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.cliente.SqlProspectosFisicos;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface ClienteFisicoService {

	/**
	 * 
	 * @param idProsOper
	 * @param rol
	 * @return
	 * @throws FinanMadridException
	 */
	public ClienteBean consultarCliente(final Long idPersona, final TipoPersona tipoPersona) throws FinanMadridException;
	
	/**
	 * 
	 * @param rfc
	 * @param tipoPersona
	 * @return
	 * @throws FinanMadridException
	 */
	public ClienteBean consultarCliente(final String rfc, final TipoPersona tipoPersona) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @param rol
	 * @return
	 * @throws FinanMadridException
	 */
	public SqlProspectosFisicos consultarProspectoFisico(final Long idProsOper,final Long idPersona, final Rol rol) throws FinanMadridException;
	
	
	/**
	 * 
	 * @param rfc
	 * @param fechaNacimiento
	 * @param nombre
	 * @param paterno
	 * @param materno
	 * @param isActividadEmpresarial
	 * @param claveBanxico
	 * @return
	 * @throws FinanMadridException
	 */
	public ClienteBean guardarClienteFisico(String rfc, String  fechaNacimiento, String nombre, String paterno, String materno, String isActividadEmpresarial, Long claveBanxico) throws FinanMadridException;
	
	
	/**
	 * 
	 * @param clienteBean
	 * @throws FinanMadridException
	 */
	public void actualizarClienteFisicoProspecto(ClienteBean clienteBean) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @throws FinanMadridException
	 */
	public void guardarRecepcionSolicitudSubprime(final Long idProsOper) throws FinanMadridException;
	
}
