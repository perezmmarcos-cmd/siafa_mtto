package finanmadrid.dominio.regulatorios.eprc.comercial;

import finanmadrid.exceptions.FinanMadridException;


/**
 * 
 * @author AMARROQUIN
 *
 */
public interface BatchEPRCComercialService {

	/**
	 * 
	 * @param idPeriodo
	 * @throws FinanMadridException
	 */
	public void generarCalculoEPRC(final Long idPropietario, final Long idPeriodo) throws FinanMadridException;
	
}
