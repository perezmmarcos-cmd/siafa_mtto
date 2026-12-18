package finanmadrid.dominio.regulatorios.cargaInfoCarteraConsumo;

import java.io.InputStream;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;

public interface BatchCalificaService {

	/**
	 * 
	 * @author MCHAVEZ
	 * @since 16/05/2017 version 1.0.0 
	 * @param idPeriodo
	 * @param nombreArchivo
	 * @param contenido
	 * @param idUsuario
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void cargarCalifica(Long idPeriodo, String nombreArchivo, InputStream contenido, Long idUsuario) throws FinanMadridException, ValidationException;
	
}
