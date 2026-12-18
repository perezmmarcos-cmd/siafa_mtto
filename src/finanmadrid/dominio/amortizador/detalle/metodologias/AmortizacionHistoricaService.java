package finanmadrid.dominio.amortizador.detalle.metodologias;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlDatosOperacion;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface AmortizacionHistoricaService {

	/**
	 * 
	 * @param idOper
	 * @param fecha
	 * @throws FinanMadridException
	 */
	public void guardarDetalleTablaAmortizacion(Long idOper) throws FinanMadridException;
	
	/**
	 * 
	 * @param datosOperacion
	 * @param fecha
	 * @throws FinanMadridException
	 */
	public void guardarDetalleTablaAmortizacion(SqlDatosOperacion datosOperacion) throws FinanMadridException;
}
