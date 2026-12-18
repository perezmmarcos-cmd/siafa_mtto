package finanmadrid.dominio.procesos;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface CambioEstatusService {
	
	
	/**
	 * 
	 * @param idProsOper
	 * @param cveEstatusNvo
	 * @param idUsuario
	 * @throws FinanMadridException
	 */
	public void guardarEstatus(final Long idProsOper,final Long cveEstatusNvo,  final Long idUsuario) throws FinanMadridException, ValidationException;
	
	/**
	 * 
	 * @param idProsOper
	 * @param cveEstatusNvo
	 * @param idUsuario
	 * @throws FinanMadridException
	 */
	public void guardarCancelado(final Long idProsOper,final Long cveEstatusNvo,  final Long idUsuario) throws FinanMadridException, ValidationException;

	
}

