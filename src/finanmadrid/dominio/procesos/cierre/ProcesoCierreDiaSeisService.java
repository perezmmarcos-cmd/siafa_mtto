package finanmadrid.dominio.procesos.cierre;

import finanmadrid.dominio.SiafaService;
import finanmadrid.exceptions.FinanMadridException;

public interface ProcesoCierreDiaSeisService extends SiafaService {
	
	/**
	 * Ejecuta el proceso para el cierre del dia uno
	 * 
	 * @throws FinanMadridException
	 */
	public void ejecutarProcesoDiaSeis() throws FinanMadridException;


}
