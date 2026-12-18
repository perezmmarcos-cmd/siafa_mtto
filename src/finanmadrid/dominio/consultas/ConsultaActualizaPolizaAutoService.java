package finanmadrid.dominio.consultas;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.seguros.FmatfTCotizacionSeguro;

public interface ConsultaActualizaPolizaAutoService {
	
	/**
	 * 
	 * @param idProsOper
	 * @param aseguradora
	 * @param idUsuario
	 * @throws FinanMadridException
	 */
	public void guardarSeguroExternoAseguradora(Long idProsOper, Long aseguradora,Long idUsuario) throws FinanMadridException;
	/**
	 * 
	 * @param idProsOper
	 * @param broker
	 * @param idUsuario
	 * @throws FinanMadridException
	 */
	public void guardarSeguroExternoBroker(Long idProsOper, Long broker,Long idUsuario) throws FinanMadridException;
	/**
	 * 
	 * @param idProsOper
	 * @param origen
	 * @param idUsuario
	 * @throws FinanMadridException
	 */
	public void guardarSeguroExternoOrigen(Long idProsOper, Long origen,Long idUsuario) throws FinanMadridException;
	  /**
	  * Actualizar vigencia de la poliza de auto 
	  * @param idProsOper
	  * @throws FinanMadridException
	  */
	public void guardarPolizaAuto(Long idProsOper, String fechaPolizaAuto) throws FinanMadridException;
	/**
	 * 
	 * @param idProsOper
	 * @param poliza
	 * @throws FinanMadridException
	 */
	public void guardarPoliza(Long idProsOper, String poliza) throws FinanMadridException;
	void guardarPrimas(Long idProsOper, Double derecho, Double prima, Double iva)
			throws FinanMadridException;
	public FmatfTCotizacionSeguro obtenerUltimaCotizacionSeguro(Long idProsOper, Long idTipoPoliza) throws FinanMadridException;	
}
