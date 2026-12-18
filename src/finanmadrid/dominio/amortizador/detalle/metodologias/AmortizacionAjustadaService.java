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
public interface AmortizacionAjustadaService {
	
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
	 * @param datosOperacion
	 * @param recibosList
	 * @return
	 * @throws FinanMadridException
	 */
	public List<FmatfTAmortizacionesDetalle> generarDetalleTablaAmortizacion(SqlDatosOperacion datosOperacion, List<Amortizaciones> recibosList) throws FinanMadridException;
	/**
	 * 
	 * @param datosOperacion
	 * @param fecha
	 * @return
	 * @throws FinanMadridException
	 */	
	public List<FmatfTAmortizacionesDetalle> generarDetalleTablaAmortizacion(Long idOper, Double pendiente, Double pendienteIva, List<Amortizaciones> recibosList) throws FinanMadridException;
	
	
	/**
	 * 
	 * @param datosOperacion
	 * @param recibosList
	 * @return
	 * @throws FinanMadridException
	 */
	public List<FmatfTAmortizacionesDetalle> generarDetalleTablaAmortizacion(SqlDatosOperacion datosOperacion, Double pendiente, List<Amortizaciones> recibosList) throws FinanMadridException;
	
}
