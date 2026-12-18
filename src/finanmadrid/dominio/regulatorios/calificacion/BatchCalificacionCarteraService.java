package finanmadrid.dominio.regulatorios.calificacion;

import finanmadrid.exceptions.FinanMadridException;


/**
 * 
 * @author AMARROQUIN
 *
 */
public interface BatchCalificacionCarteraService {

	/**
	 * 
	 * @param idPeriodo
	 * @throws FinanMadridException
	 */
	public void generarCalificacionCartera(final Long idPeriodo, final Long idTipoCartera, Long idUsuario, Long idPropietario) throws FinanMadridException;
	
}
