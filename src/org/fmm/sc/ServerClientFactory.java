package org.fmm.sc;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.sc.ftp.FtpSClient;
import org.fmm.sc.ftp.SftpSClient;
import org.fmm.sc.ws.WebServiceSClient;

import finanmadrid.dominio.serverClients.ws.WSConfiguracion.TipoServicio;


/**
 * 
 * @author AMARROQUIN
 *
 */
public class ServerClientFactory  {
	private static Log log = LogFactory.getLog(ServerClientFactory.class);
	
	private ServerClientSetUp serverClientSetUp;
	
	/**
	 * 
	 * @return
	 * @throws ServerClientException
	 */
	public ServerClient construirServerClient(Long idProveedorServicio, Long idTipoServicio, Long idServicio) throws ServerClientException {
		ServerClient serverClient = null;
		Servicio accesoServidor = getServerClientConfig(idProveedorServicio, idTipoServicio, idServicio);
		if (accesoServidor == null ) {
			log.warn("El servicio "+idServicio+" del proveedor "+ idProveedorServicio+ " del tipo " + idTipoServicio + "no ha sido configurado");
			throw new ServerClientException("El servicio "+idServicio+" del proveedor "+ idProveedorServicio+ " del tipo " + idTipoServicio + "no ha sido configurado");
		}
		
		if (TipoServicio.WEB_SERVICE.getIdTipoServicio().equals(idTipoServicio)) {
			serverClient = new WebServiceSClient(accesoServidor);
		} else if (TipoServicio.FTP.getIdTipoServicio().equals(idTipoServicio)) {
			serverClient = new FtpSClient(accesoServidor);
		} else if (TipoServicio.SFTP.getIdTipoServicio().equals(idTipoServicio)) {
			serverClient = new SftpSClient(accesoServidor);
		}
			
		
		return serverClient;
	}
	
	
	/**
	 * 
	 * @param proveedor
	 * @return
	 */
	private Servicio getServerClientConfig(Long idProveedorServicio, Long idTipoServicio, Long idServicio) {
		Servicio accesoServidor = null;
		for(Servicio element :serverClientSetUp.getAccesosServidorList()) {
			if (serverClientSetUp.getAmbiente().equals(element.getAmbiente().getIdAmbiente())) {				
				if (idProveedorServicio.equals(element.getProveedorServicio().getIdProveedor()) && idTipoServicio.equals(element.getTipoServicio().getIdTipoServicio()) && idServicio.equals(element.getIdServicio()) ) {
					accesoServidor = element;
					break;
				}
			}
		}
		
		return accesoServidor;
	}


	public void setServerClientSetUp(ServerClientSetUp serverClientSetUp) {
		this.serverClientSetUp = serverClientSetUp;
	}
	
}
