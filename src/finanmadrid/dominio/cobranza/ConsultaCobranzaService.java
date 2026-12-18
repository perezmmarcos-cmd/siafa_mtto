package finanmadrid.dominio.cobranza;

import java.io.InputStream;

import finanmadrid.exceptions.FinanMadridException;

public interface ConsultaCobranzaService  {
	
	/**
	 * 
	 * @param nombreArchivo
	 * @param contenido
	 * @param idUsuario
	 * @param validadorOguardar
	 * @throws FinanMadridException
	 */
	public void cobranzaConfiguracionGeneral(String nombreArchivo, 
			InputStream contenido, Long idUsuario, boolean validadorOguardar) throws FinanMadridException;
	
	/**
	 * 
	 * @param nombreArchivo
	 * @param contenido
	 * @param idUsuario
	 * @param validadorOguardar
	 * @throws FinanMadridException
	 */
	public void guardarPaseFallidoConfiguracionGeneral(String nombreArchivo, 
			InputStream contenido, Long idUsuario, boolean validadorOguardar) throws FinanMadridException;
	
	/**
	 * 
	 * @param idFallidosSubEstatus
	 * @throws FinanMadridException
	 */
	public void guardarEstatusAnteriorFallido(Long idFallidosSubEstatus) throws FinanMadridException;
	
	/**
	 * 
	 * @param idFallidosSubEstatus
	 * @throws FinanMadridException
	 */
	public void eliminarFallido(Long idFallidosSubEstatus) throws FinanMadridException;
	
}
