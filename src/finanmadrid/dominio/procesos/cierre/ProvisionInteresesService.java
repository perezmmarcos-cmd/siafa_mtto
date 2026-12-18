package finanmadrid.dominio.procesos.cierre;

import java.util.List;

import finanmadrid.dominio.SiafaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.reportes.RptProvisionIntereses;

/**
 * 
 * @author jbaldera
 * @author amarroqu
 *
 */
public interface ProvisionInteresesService extends SiafaService {
	
	
	/**
	 * Ejecuta proceso de cierre para contratos vencidos a cuentas de orden, cuento el impago sea despues de 4 meses
	 * 
	 * @throws ValidationException
	 * @throws FinanMadridException
	 */
	public void ejecutarProvisionVencidosCuentasOrden() throws ValidationException, FinanMadridException;
	
	/**
	 * Ejecuta proceso de cierre Provision de Intereses
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public void ejecutarProvisionIntereses() throws ValidationException, FinanMadridException;


	/**
	 * Regresa reporte provision de intereses
	 * 
	 * @param periodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<RptProvisionIntereses> reporteProvisionInteres(String periodo,Long[] idPropietariosArray,Long[] carterasCIBanco) throws FinanMadridException;
}