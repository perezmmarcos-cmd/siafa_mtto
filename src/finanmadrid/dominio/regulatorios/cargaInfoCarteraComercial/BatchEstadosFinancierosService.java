package finanmadrid.dominio.regulatorios.cargaInfoCarteraComercial;

import java.io.InputStream;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;

public interface BatchEstadosFinancierosService {

	/**
	 * 
	 * @param idPeriodo
	 * @param nombreArchivo
	 * @param contenido
	 * @param idUsuario
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void cargarEstadosFinancieros(Long idPeriodo, String nombreArchivo, InputStream contenido, Long idUsuario) throws FinanMadridException, ValidationException;

	
}
