package finanmadrid.dominio.apertura.consultas;

import java.util.List;

import finanmadrid.beans.cliente.ClienteBean;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.VwObservaciones;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface AperturaObservacionesService {

	/**
	 * 
	 * @param idProsOper
	 * @param cliente
	 * @param observacion
	 * @param nombreUsuario
	 * @throws FinanMadridException
	 */
	public void guardarObservacion(final Long idProsOper, final ClienteBean cliente, final String observacion, final String nombreUsuario) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @param idPersonaTitular
	 * @param usuario
	 * @throws FinanMadridException
	 */
	public void guardarComoRevisados(final Long idProsOper, final Long idPersonaTitular, final String usuario) throws FinanMadridException;
	
	/**
	 * Regresa una lista con observaciones de una solicitud
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public List<VwObservaciones> consultarObservaciones(final Long idProsOper) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public List<VwObservaciones> consultarObservacionesPendientes(final Long idProsOper) throws FinanMadridException;
}
