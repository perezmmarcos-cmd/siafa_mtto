package finanmadrid.dominio.cobranza;


import finanmadrid.dominio.SiafaService;
import finanmadrid.exceptions.FinanMadridException;

/**
 * Comportamiento general del modulo autorizaciones
 *  
 * @author amarroqu
 */
public interface CobranzaService extends SiafaService{
	/**
	 * 
	 * @param idOper
	 * @throws FinanMadridException
	 */
	public void eliminarVinculoReestructura(Long idOper) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @throws FinanMadridException
	 */
	public void guardarCancelacionNuevaReestructurada(Long idProsOper) throws FinanMadridException;
}