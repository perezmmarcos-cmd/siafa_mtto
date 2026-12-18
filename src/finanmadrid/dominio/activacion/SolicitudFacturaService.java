package finanmadrid.dominio.activacion;

import finanmadrid.exceptions.FinanMadridException;

/**
 * 
 * @author jeanvega
 *
 */
public interface SolicitudFacturaService {

	/**
	 * Regresa true si la solicitud debe facturarse, false si no debe facturarse y null si no se seleccionado si debe o no facturarse
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Boolean isFacturado(final Long idProsOper) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerCorreoFactura(Long idProsOper) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @param correo
	 * @throws FinanMadridException
	 */
	public void guardarCorreoFactura(Long idProsOper, String correo) throws FinanMadridException;
	
	
}
