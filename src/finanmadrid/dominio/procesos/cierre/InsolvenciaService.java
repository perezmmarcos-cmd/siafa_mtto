package finanmadrid.dominio.procesos.cierre;

import java.util.List;

import finanmadrid.dominio.SiafaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.VwInsolvencias;

public interface InsolvenciaService extends SiafaService {
	
	/**
	 * 
	 * @throws FinanMadridException
	 */
//	public void ejecutarProcesoInsolvencias() throws FinanMadridException;
	
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public List<VwInsolvencias> obtenerReporteInsolvencias() throws FinanMadridException;
	
	
	
}