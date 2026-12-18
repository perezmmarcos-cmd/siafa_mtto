package org.fmm.logger;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class RegistroTiempos {
	
	private static Log log = LogFactory.getLog(RegistroTiempos.class);	
	
	private long time; 
	private String mensaje;
	private String tipoProceso;
	private double sizeFile;
	
	public RegistroTiempos(String mensaje, String tipoProceso) {
		this.mensaje = mensaje;
		this.tipoProceso = tipoProceso;
		time =- System.currentTimeMillis();
	}

	public void start() {
        time =- System.currentTimeMillis();
    }

    public void detener() {
       time += System.currentTimeMillis();
    }
    
    public long getTiempoParcial() {
    	if (time < 0) {
    		return  time + System.currentTimeMillis();
    	} else {
    		return  time;
    	}
    }
    
    public void imprimir() {
    	log.info(mensaje + " " + tipoProceso +": " + getTiempoParcial() + " ms");
//    	Logger.log(Logger.INFO, "Tiempo de ejecucion de "+tipoProceso+": " + toString()+", en REGISTRO_TIEMPOS_"+mensaje);
    }

    public void imprimirConTiempos() {
    	log.info(mensaje + " " + tipoProceso +": " + getTiempoParcial() + " ms" + "_  " + getSizeFileFormateado());
//    	Logger.log(Logger.INFO, "Tiempo de ejecucion de "+tipoProceso+": " + toString()+", en REGISTRO_TIEMPOS_"+mensaje+"_  "+getSizeFileFormateado());
    }

	
	private String getSizeFileFormateado() {
		if(sizeFile != 0.0) {
			return (sizeFile/1024.0)+" Kbs ";
		} else {
		    return "";	
		}
	}

	public void setSizeFile(double sizeFile) {
		this.sizeFile = sizeFile;
	}
    
}
