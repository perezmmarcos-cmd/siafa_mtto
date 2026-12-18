package finanmadrid.dominio.regulatorios.calificacion;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;

/**
 * @author MCHAVEZ
 * @version 1.0 28/07/2016 
 */


public interface CalificacionCarteraService {

	/**
	 * 
	 * @param idTipoCartera
	 * @param idOper
	 * @param idPeriodo
	 * @param capitalValor
	 * @param interesesDevengados
	 * @param importeReserva
	 * @param reserva
	 * @param idUsuario
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void guardarCalificacionCartera(Long idTipoCartera, Long idOper, Long idPeriodo,	Double capitalValor, Double interesesDevengados, Double importeReserva, Double reserva, Long idUsuario, Long idPopietario)	throws FinanMadridException, ValidationException;
	
	/**
	 * 
	 * @param idTipoCartera
	 * @param idOper
	 * @param idPeriodo
	 * @param capitalValor
	 * @param interesesDevengados
	 * @param calificacionCartera
	 * @param importeReserva
	 * @param reserva
	 * @param idUsuario
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void guardarCalificacionCartera(Long idTipoCartera, Long idOper, Long idPeriodo,	Double capitalValor, Double interesesDevengados, Double importeReserva, String calificacionCartera, Long idUsuario, Long idPropietario)	throws FinanMadridException, ValidationException;
	
	/**
	 * 
	 * @param tipoCartera
	 * @param reserva
	 * @return
	 * @throws FinanMadridException
	 */
	public String calificarCartera(Long tipoCartera, Double reserva)throws FinanMadridException;

	/**
	 * 
	 * @param idPeriodo
	 * @param tipoCartera
	 * @throws FinanMadridException
	 */
	public void eliminarCalificacionCartera(final Long idPeriodo, final Long tipoCartera, final Long idPropietario) throws FinanMadridException;
}
