package finanmadrid.dominio.cobros;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.cobros.FmatfTPrelacionCobro;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface PrelacionCobrosService {

	
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public int obtenerTotalConceptos() throws FinanMadridException;
	
	/**
	 * 
	 * @param index
	 * @return
	 * @throws FinanMadridException
	 */
	public FmatfTPrelacionCobro obtenerConcepto(int index) throws FinanMadridException;
	
}
