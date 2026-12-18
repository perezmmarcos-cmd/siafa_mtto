/**
 * 
 */
package finanmadrid.dominio.solicitud;

import finanmadrid.exceptions.FinanMadridException;

/**
 * @author AMARROQUIN
 *
 */
public interface SolicitudValidacionesService {

	/**
	 * 
	 * @param idProsOper
	 * @param cp
	 * @throws FinanMadridException
	 */
	public boolean validarCambioDeCodigoEnSolicitudConSeguroDanos(final Long idProsOper, final String cp) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @param cp
	 * @throws FinanMadridException
	 */
	public boolean validarCambioTipoCarteraEnSolicitudConCotizacion(final Long idProsOper, final Long tipoCartera) throws FinanMadridException;
	
	/**
	 * 
	 * @param idCp
	 * @return
	 * @throws FinanMadridException
	 */
	public boolean getValidaIdColonia(Long idCp) throws FinanMadridException;
	
	/**
	 * 
	 * @param cveTarifa
	 * @return
	 * @throws FinanMadridException
	 */
	public String[] getValidaTaarifaNivelada(final Long cveTarifa) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public String[] getValidaTaarifaNiveladaSolicitud(final Long idProsOper) throws FinanMadridException;
}
