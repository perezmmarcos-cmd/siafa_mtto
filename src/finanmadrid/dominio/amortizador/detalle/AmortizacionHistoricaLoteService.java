package finanmadrid.dominio.amortizador.detalle;

import java.util.Date;

import finanmadrid.exceptions.FinanMadridException;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface AmortizacionHistoricaLoteService  {
	
	/**
	 * 
	 * @param fecha
	 * @param idPropietarioArray
	 * @param idEstatusArray
	 * @throws FinanMadridException
	 */
	public void generarDetalleHistorico(Long[] idPropietarioArray, Long[] idEstatusArray) throws FinanMadridException;
	
	/**
	 * 
	 * @param fecha
	 * @param fechaInicio
	 * @param fechaFin
	 * @throws FinanMadridException
	 */
	public void generarDetalleHistoricoLiquidados(final Date fechaInicio, final Date fechaFin) throws FinanMadridException;
}
