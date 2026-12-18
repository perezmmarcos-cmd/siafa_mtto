package finanmadrid.dominio.catalogos;

import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.catalogos.ConsultaFormatoPagoForm;
import finanmadrid.persistencia.pojo.FmatfTBitacoraFormatopago;
import finanmadrid.persistencia.pojo.FmatfTCatRechazos;
import finanmadrid.persistencia.pojo.SqlFormatoPago;
import finanmadrid.persistencia.pojo.SqlFormatoPagoTesoreria;

public interface ConsultaFormatoPagoService {

	/**
	 * Consulta que obtiene una lista de solicitudes con datos especificos del Formato de Pago
	 * @return lstSolicitudes
	 * @throws FinanMadridException
	 */
	public List<SqlFormatoPago> lstSolicitudes(Boolean moral) throws FinanMadridException;
	
	/**
	 * @param idProsOper 
	 * Consulta que obtiene una lista de solicitudes con datos especificos del Formato de Pago mediante el número de solicitud
	 * @return lstSolicitudes
	 * @throws FinanMadridException
	 */
	public List<SqlFormatoPago> lstSolicitudes(Long idProsOper, Boolean moral) throws FinanMadridException;
	
	/**
	 * @param oficina 
	 * Consulta que obtiene una lista de solicitudes con datos especificos del Formato de Pago mediante la oficina
	 * @return lstSolicitudes
	 * @throws FinanMadridException
	 */
	public List<SqlFormatoPago> lstSolicitudesOficina(Long oficina, Boolean moral) throws FinanMadridException;
	
	/**
	 * Consulta que obtiene una lista de solicitudes con datos especificos del Formato de Pago
	 * @return lstSolicitudes
	 * @throws FinanMadridException
	 */
	public List<SqlFormatoPagoTesoreria> lstSolicitudesTesoreria() throws FinanMadridException;
	
	/**
	 * @param idProsOper 
	 * Consulta que obtiene una lista de solicitudes con datos especificos del Formato de Pago mediante el número de solicitud
	 * @return lstSolicitudes
	 * @throws FinanMadridException
	 */
	public List<SqlFormatoPagoTesoreria> lstSolicitudesTesoreria(Long idProsOper) throws FinanMadridException;

	/**
	 * @param idUsuario 
	 * Consulta que obtiene una lista de usuarios y la compara con el usuario firmado
	 * @return true, false
	 * @throws FinanMadridException
	 */
	boolean getActualizarPerfilAnalista(Long idUsuario) throws FinanMadridException;
	
	/**
	 * Consulta que obtiene una lista de solicitudes con todos los estatus del Formato de Pago
	 * @return lstSolicitudes
	 * @throws FinanMadridException
	 */
	public List<SqlFormatoPago> lstTodasSolicitudes() throws FinanMadridException;

	/**
	 * Consulta que obtiene una lista de solicitudes con todos los estatus del Formato de Pago por oficina
	 * @return lstSolicitudes
	 * @throws FinanMadridException
	 */
	public List<SqlFormatoPago> lstTodasSolicitudesOficina(Long oficina) throws FinanMadridException;

	/**
	 * Consulta que obtiene una lista de solicitudes con todos los estatus del Formato de Pago por oficina
	 * @return lstSolicitudesTesoreria
	 * @throws FinanMadridException
	 */
//	public List<SqlFormatoPago> lstSolicitudesTesoreriaOficina(Long oficina) throws FinanMadridException;
	
	/**
	 * Inserta un nuevo registro en la bitacora de Formato de Pago
	 * @throws FinanMadridException
	 */
	public void guardarRegistroBitacora(ConsultaFormatoPagoForm forma, Long idProsOper) throws FinanMadridException;
	
	/**
	 * Recupera el rechazo de la solicitud
	 * @throws FinanMadridException
	 */
	public FmatfTCatRechazos obtenerRechazo(Long idProsOper) throws FinanMadridException;
	
	/**
	 * Recupera la observación de la solicitud
	 * @throws FinanMadridException
	 */	
	public String obtenerObservacion(Long idProsOper)throws FinanMadridException;
	/**
	 * Determinar si el tipo de usuario es perfil de mesa de control
	 * @param idUsuario
	 * @return
	 */
	public boolean validarObservacionMesaDcontrol(Long idUsuario);
	
	
	public boolean validarUsuarioRevisaMorales(Long idUsuario);

	void guardarBitacoraAsignado( Long idProsOper, long idUser) throws FinanMadridException;
	
	/**
	 * @author MCHAVEZ
	 * @return historialRechazos
	 */
	public List<FmatfTBitacoraFormatopago> obtenerHistorialRechazos(Long idProsOper) throws FinanMadridException;
	
	/**
	 * @author MCHAVEZ
	 * @return true si tienes rechazo o falso si no tiene rechazo
	 */
	public boolean tieneRechazo(Long idProsOper) throws FinanMadridException;
	
	/**
	 * Recupera el correo del asesor comercial
	 * @throws FinanMadridException
	 */	
	public String obtenerCorreoAsesor(String numeroContrato)throws FinanMadridException;
	public void enviarCorreoContrato( Long idOper,String usuario) throws FinanMadridException;
}
