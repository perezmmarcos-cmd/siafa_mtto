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
public interface AmortizacionProporcionesService {

	/**
	 * 
	 * @param idOper
	 * @param recibosList
	 * @return
	 * @throws FinanMadridException
	 */
	public List<FmatfTAmortizacionesDetalle> generarDetalleTablaAmortizacion(Long idOper, List<Amortizaciones> recibosList, Long tipoAmortizaDetalle) throws FinanMadridException;

	/**
	 * 
	 * @param datosOperacion
	 * @param recibosList
	 * @return
	 * @throws FinanMadridException
	 */
	public List<FmatfTAmortizacionesDetalle> generarDetalleTablaAmortizacion(SqlDatosOperacion datosOperacion, List<Amortizaciones> recibosList, Long tipoAmortizaDetalle) throws FinanMadridException;
	
	/**
	 * 
	 * @param idOper
	 * @param numeroRecibo
	 * @param recibo
	 * @param datosOperacion
	 * @return
	 * @throws FinanMadridException
	 */
	public List<FmatfTAmortizacionesDetalle> generarDetalleRecibo(SqlDatosOperacion datosOperacion, Long numeroRecibo, Amortizaciones recibo, Long tipoAmortizaDetalle) throws FinanMadridException;
}
