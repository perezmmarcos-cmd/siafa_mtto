package finanmadrid.dominio.cobros;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.DetCobros;


/**
 * 
 * @author AMARROQUIN
 *
 */
public interface PlanConFianzaService {

	/**
	 * 
	 * @param detCobros
	 * @param bean
	 * @throws FinanMadridException
	 */
	public void generaPagoPlanConfianza(DetCobros detCobros, Long idOper, Long cveEstatus, Double impPago) throws FinanMadridException;
}
