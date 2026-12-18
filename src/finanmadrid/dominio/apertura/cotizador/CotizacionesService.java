package finanmadrid.dominio.apertura.cotizador;

import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Cotizaciones;

/**
 * 
 * @author jeanvega
 * 
 */
public interface CotizacionesService {

	/**
	 * Regresa true si la solicitud debe facturarse, false si no debe facturarse
	 * y null si no se seleccionado si debe o no facturarse
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Boolean isFacturado(final Long idProsOper) throws FinanMadridException;

	/**
	 * Regresa el correo de la factura de una solicitud
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerCorreoFactura(final Long idProsOper) throws FinanMadridException;

	/**
	 * Regresa el correo de la factura de una solicitud
	 * 
	 * @param idProsOper
	 * @param correo
	 * @throws FinanMadridException
	 */
	public void guardarCorreoFactura(final Long idProsOper, String correo) throws FinanMadridException;
	
	/**
	 * Regresa la cotización activa de una solicitud
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Cotizaciones consultaCotizacion(final Long idProsOper) throws FinanMadridException;
	
	/**
	 * 
	 * @param idOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Double consultaTasaBaseInteres(final Long idOper) throws FinanMadridException;
	
	
	/**
	 * 
	 * @param idProsOper
	 * @param cveIVAPantalla
	 * @return
	 * @throws FinanMadridException
	 */
	public Boolean comparaIva(Long idProsOper, Long cveIVAPantalla) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @throws FinanMadridException
	 */
	public void eliminarSeguroDanosCotizado(final Long idProsOper) throws FinanMadridException;

	public  Boolean isFacturado(Long idProsOper, Long idPersona, TipoPersona tipoPersona) throws FinanMadridException;
	public  boolean tieneCorreo(Long idProsOper, Long idPersona, TipoPersona tipoPersona);
}
