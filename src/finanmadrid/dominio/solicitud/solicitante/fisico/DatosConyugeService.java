package finanmadrid.dominio.solicitud.solicitante.fisico;

import finanmadrid.beans.solicitud.fisica.ConyugeBean;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface DatosConyugeService {

	/**
	 * Regresa infomracion del conyuge (ConyugeBean) filtrado por solicitud y id de titular
	 * 
	 * @param prospectoOperacion
	 * @param idPersona
	 * @return
	 * @throws FinanMadridException
	 */
	public ConyugeBean carga(ProspectoOperaciones prospectoOperacion,Long idPersona) throws FinanMadridException;
}
