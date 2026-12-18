package finanmadrid.dominio.regulatorios.eprc.consumo;

import finanmadrid.exceptions.FinanMadridException;


/**
 * 
 * @author AMARROQUIN
 *
 */
public interface BatchEPRCConsumoService {

	/**
	 * 
	 * @param idPeriodo
	 * @throws FinanMadridException
	 */
	public void generarCalculoEPRC(final Long idPropietario, final Long idPeriodo, Long idUsuario) throws FinanMadridException;
	
}
