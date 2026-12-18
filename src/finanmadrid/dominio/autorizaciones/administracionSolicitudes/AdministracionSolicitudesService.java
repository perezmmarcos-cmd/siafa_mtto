package finanmadrid.dominio.autorizaciones.administracionSolicitudes;

import java.util.List;

import finanmadrid.beans.autorizaciones.SolicitudAsignadaBean;
import finanmadrid.exceptions.FinanMadridException;

/**
 * 
 * @author amarroqu
 * @version 1.0.0 17032010
 */
public interface AdministracionSolicitudesService  {

	
	
	
	/**
	 * Actualiza la relación entre la solicitud y el nuevo analista al cual se le a reasignado dicha solicitud o conjunto de solicitudes
	 * 
	 * @param idDatosPerNivel
	 * @param solicitudesList
	 * @throws FinanMadridException
	 */
	public void reasignarSolicitud(final Long idDatosPerNivel, List<SolicitudAsignadaBean> solicitudesList) throws FinanMadridException;
	
	/**
	 * Actualiza la relación entre la solicitud y el nuevo analista al cual se le a reasignado dicha solicitud.
	 * 
	 * @param idDatosPerNivel
	 * @param solicitudesList
	 * @throws FinanMadridException
	 */
	public void reasignarSolicitud(final Long idDatosPerNivel, Long idAsignaSolPres) throws FinanMadridException;
}
