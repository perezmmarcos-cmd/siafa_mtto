package finanmadrid.dominio.cobros.historico;

import java.util.Date;

import finanmadrid.exceptions.FinanMadridException;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface CobrosDetalleBatchService {

	/**
	 * @param estatusArray
	 * 
	 * @throws FinanMadridException
	 */
	public void generarDetalleHistoricoPorLote(Long[] idPropietarioArray, Long[] idEstatusArray) throws FinanMadridException;

	/**
	 * 
	 * @param fechaInicio
	 * @param fechaFin
	 * @throws FinanMadridException
	 */
	public void generarDetalleHistoricoLiquidados(final Date fechaInicio, final Date fechaFin) throws FinanMadridException;
}
