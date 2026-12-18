package finanmadrid.dominio.solicitud;

import finanmadrid.exceptions.FinanMadridException;
/**
 * 
 * @author amarroqu
 *
 */
public interface BitacoraSolicitudesService {

	/**
	 * Guarda en la Bitacora FmatfTTipoTxn el cambio de estatus
	 * 
	 *  Este metodo es utilizado en la arquitectura nueva
	 * 
	 * @param idUsuario
	 * @param idProsOper
	 * @param estatusAnterior
	 * @param estatusNuevo
	 */	
	public void guardarBitacoraCambioEstatusSolicitud(Long idUsuario, Long idProsOper, String estatusAnterior, String estatusNuevo) throws FinanMadridException;
}
