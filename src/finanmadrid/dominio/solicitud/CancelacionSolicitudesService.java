package finanmadrid.dominio.solicitud;

import java.util.List;

import finanmadrid.beans.solicitud.DatosCancelacionBean;
import finanmadrid.dominio.SiafaService;
import finanmadrid.exceptions.FinanMadridException;

public interface CancelacionSolicitudesService extends SiafaService{
	/**
	 *  
	 * @return
	 * @throws FinanMadridException
	 */
	public List <DatosCancelacionBean> consultaSolicitudes() throws FinanMadridException;
	 /**
	  * 
	  * @param solicitudesActualizar
	  * @param idUsuario
	  * @throws FinanMadridException
	  */
	 public void cancelaSolicitudes(String solicitudesActualizar) throws FinanMadridException;

	 /**
	  * 
	  * @param idUsuario
	  * @param lista
	  * @throws FinanMadridException
	  */
	 public void guardarBitacoraExpedientes(Long idUsuario, List <DatosCancelacionBean> lista) throws FinanMadridException;
	
	 /**
	  * 
	  * @return
	  * @throws FinanMadridException
	  */
	 public String consultarAutomaticoCancelacionesActivo() throws FinanMadridException;
}
