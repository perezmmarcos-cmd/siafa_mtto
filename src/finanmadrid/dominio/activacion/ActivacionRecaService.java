package finanmadrid.dominio.activacion;

import finanmadrid.exceptions.FinanMadridException;

public interface ActivacionRecaService {
	/***
	 * Obtener el numero de conducef para personas fisicas, fisicas con 
	 * actividad empresarial y morales
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerRECA(Long idProsOper)throws FinanMadridException;

}
