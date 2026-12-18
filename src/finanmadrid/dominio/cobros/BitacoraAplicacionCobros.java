package finanmadrid.dominio.cobros;

import hildebrando.framework.util.FechaUtil;

import java.util.Date;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.archivos.ArchivoUtil;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class BitacoraAplicacionCobros {
	private static Log log = LogFactory.getLog(BitacoraAplicacionCobros.class);
	
	private String usuario;
	private Long total = 0l;
	private Long contNoAplicadoXErrores = 0l;
	private Long contNoAplicadoXValidacion = 0l;
	private Long contExitos = 0l;
	private StringBuilder bitAplicados = new StringBuilder();
	private StringBuilder bitNoAplicadoXErrores = new StringBuilder();
	private StringBuilder bitNoAplicadoXValidacion = new StringBuilder();
	
	
	public BitacoraAplicacionCobros(String usuario,Long total) {
		super();
		this.usuario = usuario;
		this.total = total;
	}

	public void agregarMensajeExito(String mensaje) {
		bitAplicados.append("\r\nExito: "+mensaje);
		contExitos++;
	}
	
	public void agregarMensajeError(Exception e, String mensaje) {
		if (e instanceof ValidationException) {
			ValidationException ve = (ValidationException) e;
			bitNoAplicadoXValidacion.append("\r\nValidacion: "+ mensaje +" - " +ve.getArgs()[0]);
			contNoAplicadoXValidacion++;
		} else if (e instanceof FinanMadridException) {
			FinanMadridException fe = (FinanMadridException) e;
			bitNoAplicadoXErrores.append("\r\nError: "+ mensaje +" - " +fe.getArgs()[0] +" - "+ fe.getLocalizedMessage()) ;
			contNoAplicadoXErrores++;
		} else {
			bitNoAplicadoXErrores.append("\r\nError: "+ mensaje +" - " + e.getLocalizedMessage());
			contNoAplicadoXErrores++;
		}
	}
	
	
	public void construirBitacora(String ruta,String nombreArchivo) throws FinanMadridException {
		log.info(usuario+": Creando bitacora de aplicacion de cobros...");
		try {
			
			StringBuilder archivoEstadisticas = new StringBuilder();
			archivoEstadisticas.append("Bitacora Aplicacion de Cobros "+FechaUtil.formateaFechas(new Date(),"dd/MM/yyyy HH:mm:ss")+" por usuario "+usuario);
			archivoEstadisticas.append("\r\n");
			archivoEstadisticas.append("\r\nTotal de cobros por aplicar: "+total);			
			archivoEstadisticas.append("\r\nAplicados: " + contExitos);			
			archivoEstadisticas.append("\r\nNO Aplicados por Validacion: " + contNoAplicadoXValidacion);
			archivoEstadisticas.append("\r\nNO Aplicados por Error: " + contNoAplicadoXErrores);
			archivoEstadisticas.append("\r\n");
			archivoEstadisticas.append(bitNoAplicadoXErrores);
			archivoEstadisticas.append(bitNoAplicadoXValidacion);
			archivoEstadisticas.append(bitAplicados);
			ArchivoUtil.generarArchivoTxt(ruta,nombreArchivo+"_"+FechaUtil.formateaFechas(new Date(),"yyyyMMddHHmmss"), archivoEstadisticas);			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "al construir bitacora de aplicación de cobros");
		}
	}

	public String construirBitacoraLocal() throws FinanMadridException {
		log.info(usuario+": Creando bitacora de aplicacion de cobros...");
		try {
			StringBuilder archivoEstadisticas = new StringBuilder();
			archivoEstadisticas.append("Bitacora Aplicacion de Cobros "+FechaUtil.formateaFechas(new Date(),"dd/MM/yyyy HH:mm:ss")+" por usuario "+usuario);
			archivoEstadisticas.append("\r\n");
			archivoEstadisticas.append("\r\nTotal de cobros por aplicar: "+total);			
			archivoEstadisticas.append("\r\nAplicados: " + contExitos);			
			archivoEstadisticas.append("\r\nNO Aplicados por Validacion: " + contNoAplicadoXValidacion);
			archivoEstadisticas.append("\r\nNO Aplicados por Error: " + contNoAplicadoXErrores);
			archivoEstadisticas.append("\r\n");
			archivoEstadisticas.append(bitNoAplicadoXErrores);
			archivoEstadisticas.append(bitNoAplicadoXValidacion);
			archivoEstadisticas.append(bitAplicados);
			return archivoEstadisticas.toString();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "al construir bitacora de aplicación de cobros");
		}
	}
	
	public String getUsuario() {
		return usuario;
	}

	public long getTotal() {
		return total;
	}

	public long getContNoAplicadoXErrores() {
		return contNoAplicadoXErrores;
	}

	public long getContNoAplicadoXValidacion() {
		return contNoAplicadoXValidacion;
	}

	public long getContExitos() {
		return contExitos;
	}

	public StringBuilder getBitAplicados() {
		return bitAplicados;
	}

	public StringBuilder getBitNoAplicadoXErrores() {
		return bitNoAplicadoXErrores;
	}

	public StringBuilder getBitNoAplicadoXValidacion() {
		return bitNoAplicadoXValidacion;
	}
	
}
