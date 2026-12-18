package finanmadrid.dominio.amortizador.detalle.metodologias;

import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.FmatfTAmortizacionesDetalle;
import finanmadrid.persistencia.pojo.SqlDatosOperacion;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface AmortizaDetalleService {

	/**
	 * 
	 * @param idOper
	 * @param recibosList
	 * @return
	 * @throws FinanMadridException
	 */
	public List<FmatfTAmortizacionesDetalle> generarDetalleTablaAmortizacion(Long idOper, List<Amortizaciones> recibosList) throws FinanMadridException;
	
	/**
	 * 
	 * @param idOper
	 * @param numeroRecibo
	 * @param recibo
	 * @param datosOperacion
	 * @return
	 * @throws FinanMadridException
	 */
	public List<FmatfTAmortizacionesDetalle> generarDetalleRecibo(Long idOper, Long numeroRecibo, Amortizaciones recibo, SqlDatosOperacion datosOperacion ) throws FinanMadridException;
	
}
