/**
 * 
 */
package finanmadrid.dominio.solicitud;

import finanmadrid.exceptions.FinanMadridException;

/**
 * @author AMARROQUIN
 *
 */
public interface SolicitudConsultasService {

	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Long consultarTipoCartera(final Long idProsOper)  throws FinanMadridException;
	public String buscarHabilita()throws FinanMadridException ;
}
