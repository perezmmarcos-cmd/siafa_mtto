package finanmadrid.dominio.cobros.historico;

import finanmadrid.exceptions.FinanMadridException;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface CobrosDetalleBatchService2 {

	/**
	 * 
	 * @param recibosArray
	 * @throws FinanMadridException
	 */
	public void generarDetalleHistoricoPorLote(Long[][] recibosArray) throws FinanMadridException;
	
	/**
	 * 
	 * @throws FinanMadridException
	 */
	public void generarDetalleHistoricoPorLote() throws FinanMadridException;

}
