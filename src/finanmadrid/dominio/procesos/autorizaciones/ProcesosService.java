package finanmadrid.dominio.procesos.autorizaciones;

import finanmadrid.exceptions.FinanMadridException;

/**
 * 
 * @author amarroqu
 * @version 1.0.0 17032010
 */
public interface ProcesosService {

	/**
	 * Ejecuta el proceso de asignaciòn de solicitudes a analistas
	 * 
	 * @throws FinanMadridException
	 */
	public void asignacionDeSolicitudesProcess() throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @throws FinanMadridException
	 */
	public void guardarAsignacionDeSolicitudesProcessDetalle(Long idProsOper) throws FinanMadridException;
	
	
}
