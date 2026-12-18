package finanmadrid.dominio.procesos.cierre;

import finanmadrid.dominio.SiafaService;
import finanmadrid.exceptions.FinanMadridException;

public interface TraspasosACarteraVencidaService extends SiafaService {
	
	public void ejecutarProcesoCierreDiaUno() throws FinanMadridException;

}
