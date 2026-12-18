package finanmadrid.dominio.regulatorios.calificacion.carga;

import java.io.InputStream;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;

/**
 * @author MCHAVEZ
 * @version 1.0 28/07/2016
 */
public interface BatchCargaCalificacionCarteraService {
	
	/**
	 * 
	 * @param nombreArchivo
	 * @param contenido
	 * @param idUsuario
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void cargarCalificacionCartera(Long idPeriodo, Long tipoCartera, String nombreArchivo, InputStream contenido, Long idUsuario) throws FinanMadridException, ValidationException;

	
}
