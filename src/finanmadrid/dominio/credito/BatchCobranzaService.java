package finanmadrid.dominio.credito;

import java.io.InputStream;
import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.reportes.SqlConsultaCobranza;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface BatchCobranzaService {

	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlConsultaCobranza> consultarResumenCobranza() throws FinanMadridException;
	
	/**
	 * 
	 * @param tipoCartera
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlConsultaCobranza> consultarResumenCobranza(Long idPeriodo, Long idPropietario) throws FinanMadridException;
	
	/**
	 * 
	 * @param periodo
	 * @param nombreArchivo
	 * @param contenido
	 * @param idUsuario
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void cargarArchivo(Long idPropietario, Long periodo, String nombreArchivo, InputStream contenido, Long idUsuario) throws  FinanMadridException, ValidationException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @param nombreArchivo
	 * @param contenido
	 * @param idUsuario
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
//	public void cargaBatchComercial(Long idPeriodo, String nombreArchivo, InputStream contenido, Long idUsuario) throws  FinanMadridException, ValidationException;
	
	
}
