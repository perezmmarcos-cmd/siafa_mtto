package finanmadrid.dominio.procesos.contables;

import finanmadrid.dominio.SiafaService;
import finanmadrid.exceptions.FinanMadridException;

/**
 * 
 * @author amarroqu
 *
 */
public interface TraspasosContablesService extends SiafaService {

	
	/**
	 * 
	 * @param cveStatus
	 * @param idOper
	 * @throws FinanMadridException
	 */
	public void ejecutarTraspasoContable(final Long cveStatus, final Long... idOper) throws FinanMadridException;
	
	
	/**
	 * 
	 * @param idOperArray
	 * @throws FinanMadridException
	 */
	public void ejecutarTraspasosLiquidados(final Long... idOperArray) throws FinanMadridException;
	/**
	 * 
	 * @param idOperArray
	 * @throws FinanMadridException
	 */
	public void ejecutarTraspasoVigenteVencido(final Long... idOperArray) throws FinanMadridException;
	
	/**
	 * 
	 * @param idOperArray
	 * @throws FinanMadridException
	 */
	public void ejecutarTraspasoVencidoVigente(final Long... idOperArray) throws FinanMadridException;
	
	/**
	 * 
	 * @param idOper
	 * @param guiable
	 * @throws FinanMadridException
	 */
	public void ejecutarTraspasoVigenteVencido(final Long idOper, final GuiableOperacion guiable) throws FinanMadridException;
	
	/**
	 * 
	 * @param idOper
	 * @param guiable
	 * @throws FinanMadridException
	 */
	public void ejecutarTraspasoVencidoVigente(final Long idOper, final GuiableOperacion GuiableOperacion) throws FinanMadridException;
	
	/**
	 * 
	 * @param idOperArray
	 * @throws FinanMadridException
	 */
	public void ejecutarTraspasosContableFallidos(final Long... idOperArray) throws FinanMadridException;
	
	/**
	 * Traspasar amortizacion (capital), interes, iva de recibo de operacion con deuda menor a 90 dias a vigente exigible
	 * 
	 * @param idOper
	 * @param GuiableOperacion
	 * @throws FinanMadridException
	 */
	public void ejecutarTraspasoVigenteNoExToVigenteExigible(final Long idOper, final GuiableOperacion GuiableOperacion) throws FinanMadridException;
	
	/**
	 * Traspasar amortizacion (capital) de recibo de operacion con deuda mayo a 90 dias a vencido exigible
	 * 
	 * @param idOper
	 * @param GuiableOperacion
	 * @throws FinanMadridException
	 */
	public void ejecutarTraspasoVencidoNoExToVencidoExigible(final Long idOper, final GuiableOperacion GuiableOperacion) throws FinanMadridException;
	
	
}
