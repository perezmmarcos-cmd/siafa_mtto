package finanmadrid.dominio.archivos;

import java.util.List;

import org.fmm.archivos.ArchivoException;
import org.fmm.archivos.carga.ArchivoCargado;
import org.fmm.archivos.carga.BitacoraCargaArchivo;
import org.fmm.archivos.carga.CargaArchivoErrores;

import finanmadrid.dominio.SiafaService;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlCargaArchivos;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface ArchivosService extends SiafaService {

	/**
	 * 
	 * @param nombreArchivo
	 * @param idEstatus
	 * @param idArchivo
	 * @param idUsuario
	 * @throws ArchivoException
	 */
	public ArchivoCargado guardarCargaArchivo(String nombreArchivo, Long idEstatus ,Long idArchivo, Long idUsuario) throws ArchivoException;
	
	/**
	 * 
	 * @param nombreArchivo
	 * @param exitos
	 * @param errores
	 * @param idArchivo
	 * @param idUsuario
	 * @throws ArchivoException
	 */
	public ArchivoCargado guardarCargaArchivo(String nombreArchivo, Long exitos, Long errores, Long idArchivo, Long idUsuario) throws ArchivoException;

	/**
	 * 
	 * @param cargaArchivo
	 * @param bitacora
	 * @throws ArchivoException
	 */
	public void guardarErroresCargaArchivo(Long idCargaArchivo, BitacoraCargaArchivo bitacora);

	/**
	 * 
	 * @param tipoCarga
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlCargaArchivos> consultarCargaArchivos(Archivos archivo) throws FinanMadridException;
	
	/**
	 * 
	 * @param tipoCarga
	 * @param nombreArchivo
	 * @param fechaInicial
	 * @param fechaFinal
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlCargaArchivos> consultarCargaArchivos(Archivos archivo, String nombreArchivo, String fechaInicial, String fechaFinal)throws FinanMadridException;

	/**
	 * 
	 * @param idCargaArchivoErrores
	 * @return
	 * @throws FinanMadridException
	 */
	public List<CargaArchivoErrores> consultarErroresArchivoSeguros(String idCargaArchivoErrores)throws FinanMadridException;
}
	
	
