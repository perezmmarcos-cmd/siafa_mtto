package org.fmm.logger;
import org.apache.commons.lang.StringUtils;

public class RegistroPorNivel {
	
	private Long time; 
	private String mensaje;
	private String tipoProceso;
	private String usuario;
	private String ip;
	
	public RegistroPorNivel() {
	}
	
//	public RegistroPorNivel(long time) {
//		this.time =-time;
//	}
//	
//	
//	public RegistroPorNivel(String mensaje, String tipoProceso) {
//		this.mensaje = mensaje;
//		this.tipoProceso = tipoProceso;
//	}

	public void start() {
		this.time =- System.currentTimeMillis();
    }
	
	public void start(String mensaje, String proceso) {
		this.mensaje = mensaje;
		this.tipoProceso = proceso;
		this.time =- System.currentTimeMillis();
    }
	
    public void detener() {
    	this.time += System.currentTimeMillis();
    }
    
    public long getTiempoParcial() {
    	if (this.time < 0) {
    		return  this.time + System.currentTimeMillis();
    	} else {
    		return  this.time;
    	}
    }
    
    public String imprimir() {
    	StringBuilder mensajeLog = new StringBuilder("");
    	if (!StringUtils.isBlank(ip)) {
    		mensajeLog.append(ip);	
    		mensajeLog.append(":");
    	}
    	if (!StringUtils.isBlank(usuario)) {
    		mensajeLog.append(usuario);	
    		mensajeLog.append(": ");
    	}
    	if (!StringUtils.isBlank(tipoProceso)) {
    		mensajeLog.append(tipoProceso);	
    		mensajeLog.append(" ");
    	}
    	if (!StringUtils.isBlank(this.mensaje)) {
    		mensajeLog.append(this.mensaje);
    		mensajeLog.append(" ");
    	}
    	if (time != null) {
	    	mensajeLog.append(getTiempoParcial());
	    	mensajeLog.append(" ms");
    	}
    	
   		return mensajeLog.toString();
    }


	public void setMensaje(String mensaje) {
		this.mensaje = mensaje;
	}

	public void setTipoProceso(String tipoProceso) {
		this.tipoProceso = tipoProceso;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public void setIp(String ip) {
		this.ip = ip;
	}

	public void setTime(Long time) {
		this.time = -time;
	}

	
}