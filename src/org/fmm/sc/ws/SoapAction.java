package org.fmm.sc.ws;

import java.io.Serializable;

import org.fmm.sc.Servicio;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class SoapAction implements Serializable {
	
	private static final long serialVersionUID = -3210270261085132375L;
	
	private Long idSoapAction;
	private Servicio servicio;
	private String action; 
	private Integer timeoutTransaccion;

	public SoapAction() {
		super();
	}

	public SoapAction(Long idSoapAction) {
		super();
		this.idSoapAction = idSoapAction;
	}

	public SoapAction(Long idSoapAction, Servicio accesoServidor, String action) {
		super();
		this.idSoapAction = idSoapAction;
		this.servicio = accesoServidor;
		this.action = action;
	}

	public Long getIdSoapAction() {
		return idSoapAction;
	}

	public void setIdSoapAction(Long idSoapAction) {
		this.idSoapAction = idSoapAction;
	}

	public Servicio getServicio() {
		return servicio;
	}

	public void setServicio(Servicio servicio) {
		this.servicio = servicio;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	public Integer getTimeoutTransaccion() {
		return timeoutTransaccion;
	}

	public void setTimeoutTransaccion(Integer timeoutTransaccion) {
		this.timeoutTransaccion = timeoutTransaccion;
	}
	
}
