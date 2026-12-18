package finanmadrid.dominio.regulatorios.eprc;

import java.io.InputStream;

import finanmadrid.exceptions.FinanMadridException;


/**
 * 
 * @author AMARROQUIN
 *
 */
public interface EPRCService {
	
	
	/**
	 * 
	 * @param idPeriodo
	 * @param idUsuario
	 * @throws FinanMadridException
	 */
	public void ejecutarCalculoReservasYCalificacion(final Long idUsuario) throws FinanMadridException;
	
	/**
	 * 
	 * @param nombreArchivo
	 * @param contenido
	 * @param idUsuario
	 * @param validadorOguardar
	 * @throws FinanMadridException
	 */
	public void guardarMontoReservaConfiguracionGeneral(String nombreArchivo, 
			InputStream contenido, Long idUsuario, boolean validadorOguardar) throws FinanMadridException;
	
}
