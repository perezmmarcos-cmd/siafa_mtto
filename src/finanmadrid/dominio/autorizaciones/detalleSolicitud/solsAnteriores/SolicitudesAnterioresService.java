package finanmadrid.dominio.autorizaciones.detalleSolicitud.solsAnteriores;

import java.util.List;

import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.autorizaciones.detalleSolicitud.SolicitudesAnteriores;
import finanmadrid.persistencia.pojo.SqlConsultaAmortizaciones;

/**
 * 
 * @author flagunas
 *
 */
public interface SolicitudesAnterioresService {

	/**
	 * Regresa la lista de los elementos para llenar la tabla de solicitudes anteriores 
	 * @param prosOper
	 * @param fisica
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SolicitudesAnteriores> consultaSolicitudesAnteriores(final Long idProsOper, final Long idPersona, final TipoPersona tipoPersona) throws FinanMadridException ;
	
	/**
	 * Regresa la lista de las amortizaciones para una solicitud
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlConsultaAmortizaciones> consultaAmortizaciones (final Long idProsOper) throws FinanMadridException;
	
}
