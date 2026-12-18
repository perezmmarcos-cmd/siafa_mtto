package org.fmm.sc;



/**
 * 
 * 
 * 
 * @author AMARROQUIN
 *
 */
public class ServerClient {

	protected Servicio servicio;
	
	
	public ServerClient() {
		super();
	}


	public ServerClient(Servicio accesoServidor) {
		super();
		this.servicio = accesoServidor;
	}


	public Servicio getAccesoServidor() {
		return servicio;
	}


	public void setAccesoServidor(Servicio accesoServidor) {
		this.servicio = accesoServidor;
	}

	
}
