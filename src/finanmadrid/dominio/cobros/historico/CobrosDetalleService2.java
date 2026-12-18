package finanmadrid.dominio.cobros.historico;

import finanmadrid.exceptions.FinanMadridException;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface CobrosDetalleService2 {

	/**
	 * Consulta la cobranza aplicada y genera el detalle aplicando la disperción configurada
	 * 
	 * @param idOper
	 * @throws FinanMadridException
	 */
	public void guardarDetalleHistoricoDeCobro(final Long idOper, final Long numeroRecibo) throws FinanMadridException;
	
	
	/**
	 * Elimina el detalle de cobro 
	 * 
	 * @param idOper
	 * @param idDetCobro
	 * @throws FinanMadridException
	 */
	public void eliminarDetalleCobro(final Long idOper, final Long numeroRecibo) throws FinanMadridException;

}
