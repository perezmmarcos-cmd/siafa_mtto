/**
 * 
 */
package finanmadrid.dominio.originacion;

import finanmadrid.exceptions.FinanMadridException;

/**
 * @author AMARROQUIN
 *
 */
public interface BitacoraFormatoPagoService {

	/**
	 * 
	 * @param idProsOper
	 * @param idUsuario
	 * @throws FinanMadridException
	 */
	public void guardarEstatusPagado(final Long idProsOper, final Long idUsuario) throws FinanMadridException;

	
	/**
	 * 
	 * @param idProsOper
	 * @param estatusAnterior
	 * @param idUsuario
	 * @throws FinanMadridException
	 */
	public void guardarBitacora(Long idProsOper, Long estatusAnterior, Long idUsuario) throws FinanMadridException;
}
