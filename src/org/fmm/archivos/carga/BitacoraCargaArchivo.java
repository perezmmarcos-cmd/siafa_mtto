package org.fmm.archivos.carga;


import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.archivos.ArchivoException;
import org.fmm.archivos.ArchivoUtil;


/**
 * Genera una bitacora de errores en la lectura del archivo.
 * 
 * 
 * @author AMARROQUIN
 * @version 17/02/2016 - versión inicial
 */
public class BitacoraCargaArchivo {
	private static Log log = LogFactory.getLog(BitacoraCargaArchivo.class);
	
	private Short encabezado = 0;
	private Long contErrores = 0l;
	private Long contExitos = 0l;
	private StringBuilder bitProcesados = new StringBuilder();
	private StringBuilder bitNoProcesadosXErrores = new StringBuilder();
	
	public BitacoraCargaArchivo() {
		super();
	}

	public void agregarMensajeExito(String mensaje) {
		bitProcesados.append("\r\nExito: "+mensaje);
		contExitos++;
	}
	
	public void sumarExito() {
		contExitos++;
	}
	
	public void restarExito() {
		contExitos--;
	}
	
	public void agregarMensajeError(Exception e, String mensaje) {
		bitNoProcesadosXErrores.append("\r\n"+ mensaje +": " + e.getLocalizedMessage());
		contErrores++;
	}
	
	
	public void construirBitacora(String ruta,String nombreArchivo, String prefijoNombreArchivo) throws ArchivoException {
		log.debug("Creando bitacora de lectura de archivo "+nombreArchivo+"...");
		try {
			if (contErrores > 0){
				
				StringBuilder archivoEstadisticas = new StringBuilder();
				SimpleDateFormat forma = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
				archivoEstadisticas.append("Bitacora Lectura de Arcihvo "+forma.format(new Date()));
				archivoEstadisticas.append("\r\n");
				archivoEstadisticas.append("\r\nEncabezado: " + encabezado);
				archivoEstadisticas.append("\r\n");	
				archivoEstadisticas.append("\r\nValidos: " + contExitos);			
				archivoEstadisticas.append("\r\nCon errores: " + contErrores);
				archivoEstadisticas.append("\r\n");
				archivoEstadisticas.append("\r\nTotal: "+ (contErrores + contExitos));
				archivoEstadisticas.append("\r\n");
				archivoEstadisticas.append(bitNoProcesadosXErrores);
				archivoEstadisticas.append(bitProcesados);
				
				nombreArchivo = ArchivoUtil.removeExtension(nombreArchivo);
				forma = new SimpleDateFormat("yyMMddHHmm");
				ArchivoUtil.crearArchivoTxt(ruta,prefijoNombreArchivo+nombreArchivo+"_"+forma.format(new Date()), archivoEstadisticas);
			}
		} catch (Exception e) {
			throw new ArchivoException(e,"Error al construir bitacora de lectura de archivo "+nombreArchivo);
		}
	}

	public long getContExitos() {
		return contExitos;
	}

	public Long getContErrores() {
		return contErrores;
	}

	public StringBuilder getBitAplicados() {
		return bitProcesados;
	}

	public StringBuilder getBitNoAplicadoXErrores() {
		return bitNoProcesadosXErrores;
	}

	public void setEncabezado(Short encabezado) {
		this.encabezado = encabezado;
	}

	public void setContExitos(Long contExitos) {
		this.contExitos = contExitos;
	}

	
	
}
