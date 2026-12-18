package finanmadrid.dominio.procesos.cierre;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;

/**
 * 
 * 
 * @author amarroqu
 *
 */
public interface TraspasosACarteraVigenteService  {
	
	/**
	 * Traspasa a cartera vigente los contratos normales y reestructurados. Aplicando las relgas de la CNBV.
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public void ejecutarTraspaso() throws ValidationException, FinanMadridException;


}