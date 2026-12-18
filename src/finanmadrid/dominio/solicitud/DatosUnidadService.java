package finanmadrid.dominio.solicitud;

import java.util.List;

import finanmadrid.beans.solicitud.DatosUnidadBean;
import finanmadrid.constantes.AperturaConstantes.AccesoriosFinanciados;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacion;
import finanmadrid.persistencia.pojo.VariantesExtra;
import finanmadrid.persistencia.pojo.Vehiculos;
import finanmadrid.persistencia.pojo.VwBitCotizaciones;
import finanmadrid.persistencia.pojo.VwProspectoProveedor;

/**
 * 
 * @author flagunas
 * @author amarroqu
 *
 */
public interface DatosUnidadService {

	/**
	 * Entrega una lista de elementos que contienen 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public List<ResidenciaMovtosCotizacion> consultaFinanciamientos(final Long idProsOper) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Vehiculos consultaInfVehiculo(final Long idProsOper) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Double totalFinanciado(final Long idProsOper) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @param prosOpe
	 * @return
	 * @throws FinanMadridException
	 */
	public VwProspectoProveedor consultaProveedor(final Long idProsOper, AccesoriosFinanciados accesorioFinanciado) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public List<VwBitCotizaciones> bitacoraCotizaciones(final Long idProsOper) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public List<VariantesExtra> consultaPagosIrregulates(final Long idProsOper) throws FinanMadridException;

	
	/**
	 * Consulta los datos de la unidad de  la solicitud.
	 * 
	 * @param prospectoOperaciones
	 * @return
	 * @throws FinanMadridException
	 */
	public DatosUnidadBean consultarDatosDeUnidad(final ProspectoOperaciones prospectoOperaciones) throws FinanMadridException;
}
