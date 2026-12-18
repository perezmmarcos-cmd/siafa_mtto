package finanmadrid.dominio.serverClients.ws;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.sc.ServerClient;
import org.fmm.sc.ServerClientFactory;
import org.fmm.sc.ServerClientSetUp;
import org.fmm.sc.Servicio;

import finanmadrid.dominio.serverClients.ws.WSConfiguracion.ProveedorServicio;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.Servicios;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.TipoServicio;
import finanmadrid.exceptions.FinanMadridException;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class ServerClientLocator {
	private static Log log = LogFactory.getLog(ServerClientLocator.class);

	private ServerClientFactory serverClientFactory;
	private ServerClientSetUp serverClientSetUp;
	
	public ServerClientLocator() {
	}
	
	public void initLocator() {
	}
	
	/**
	 * 
	 * @param cliente
	 * @return
	 */
	public ServerClient getService(Servicios servicio, TipoServicio tipoServicio, ProveedorServicio proveedorServicio) throws FinanMadridException {
		log.debug("Localizando cliente de servicio externo...");
		try {
			ServerClient serverClient = null;			
			for(Servicio element : serverClientSetUp.getAccesosServidorList()) {

				if( element.getAmbiente().getIdAmbiente().equals(serverClientSetUp.getAmbiente()) 
					&& element.getIdServicio().equals(servicio.getIdServicio())
					&& element.getTipoServicio().getIdTipoServicio().equals(tipoServicio.getIdTipoServicio())
					&& element.getProveedorServicio().getIdProveedor().equals(proveedorServicio.getIdProveedor())
						) {
					serverClient = serverClientFactory.construirServerClient(element.getProveedorServicio().getIdProveedor(), element.getTipoServicio().getIdTipoServicio(), element.getIdServicio());
				}
			}
			return serverClient;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","El servicio no ha sido configurado.");
		}
	}
	

	public ServerClient getService(Servicios servicio, ProveedorServicio proveedorServicio) throws FinanMadridException {
		log.debug("Localizando cliente de servicio externo...");
		try {
			ServerClient serverClient = null;			
			for(Servicio element : serverClientSetUp.getAccesosServidorList()) {

				if( element.getAmbiente().getIdAmbiente().equals(serverClientSetUp.getAmbiente()) 
					&& element.getIdServicio().equals(servicio.getIdServicio())
					&& element.getProveedorServicio().getIdProveedor().equals(proveedorServicio.getIdProveedor())
						) {
					serverClient = serverClientFactory.construirServerClient(element.getProveedorServicio().getIdProveedor(), element.getTipoServicio().getIdTipoServicio(), element.getIdServicio());
				}
			}
			return serverClient;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","El servicio no ha sido configurado.");
		}
	}
	
	
	
	public void setServerClientFactory(ServerClientFactory serverClientFactory) {
		this.serverClientFactory = serverClientFactory;
	}

	public void setServerClientSetUp(ServerClientSetUp serverClientSetUp) {
		this.serverClientSetUp = serverClientSetUp;
	}

	
}
