package finanmadrid.dominio.cobros.historico;

import finanmadrid.exceptions.FinanMadridException;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface CobrosDetalleService {

	/**
	 * Consulta la cobranza aplicada y genera el detalle aplicando la disperción configurada
	 * 
	 * @param idOper
	 * @throws FinanMadridException
	 */
	public void guardarDetalleHistoricoDeCobro(final Long idOper) throws FinanMadridException;

}
