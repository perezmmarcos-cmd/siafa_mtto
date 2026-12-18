package finanmadrid.dominio.expedientes;

import java.util.List;

import finanmadrid.beans.consulta.DocumentumBean;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface ValidacionExpedienteService {

	/**
	 * 
	 * @param idProsOper
	 * @param idUsuario
	 * @throws FinanMadridException
	 */
	public void ejecutarEnvioFormatoPago(final Long idProsOper, final Long idUsuario) throws FinanMadridException, ValidationException;
	
	/**
	 * Actualiza clave estatus de la solicitud
	 * 
	 * @param idProsOper
	 * @throws FinanMadridException
	 */
//	public void cambiarEstatusSolicitud(Long idProsOper) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @throws FinanMadridException
	 */
	public void guardarDatoControl(Long idProsOper)throws FinanMadridException;
	
	/**
	 * 
	 * @param numeroContrato
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerLeyendaControlExpediente(String numeroContrato, String idProsOper) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @throws FinanMadridException
	 */
	public void guardarValidarExpediente(Long idProsOper)throws FinanMadridException;

	/**
	 * 
	 * @param mkLong
	 * @param oficina
	 * @param cliente
	 * @param usuario
	 * @param tipoPersona
	 * @throws FinanMadridException
	 */
	public void enviarCorreo(String mkLong, String oficina, String cliente, String usuario, Long tipoPersona) throws FinanMadridException;
	
	/**
	 * 
	 * @param validaExpedienteBean
	 * @param forma
	 * @return
	 * @throws FinanMadridException
	 */
	public String validarExpedientes(List<DocumentumBean> validaExpedienteBean)throws FinanMadridException;
	
	/**
	 * 
	 * @param validaExpedienteBean
	 * @return
	 * @throws FinanMadridException
	 */
	public String validarExpedientesAvales(List<DocumentumBean> validaExpedienteBean)throws FinanMadridException;
	
	/**
	 * Inserta registro en la bitácora
	 * PASO: De Analista de Crédito a Mesa de Control
	 * 
	 * @param idProsOper
	 * @throws FinanMadridException
	 */
	public void guardarRegistroBitacora(Long idProsOper, Long idUsuario) throws FinanMadridException;
	
	/**
	 * 
	 * @param documentosList
	 * @param idProsOper
	 * @throws FinanMadridException
	 */
	public void validacionExpedientesEstudioSocioeconomico(final Long idProsOper, final String rfc) throws FinanMadridException, ValidationException;
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public String validacionEstatusSolicitud(final Long idProsOper) throws FinanMadridException;
	/**
	 * 
	 * @param idProsOper
	 * @param tipoCandado
	 * @return
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public boolean validarSolicitudConLocalizador(Long idProsOper, String tipoCandado)throws FinanMadridException, ValidationException;
}
