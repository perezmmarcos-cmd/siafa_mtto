/**
 * 
 */
package finanmadrid.dominio.regulatorios.rug;

import java.io.FileNotFoundException;
import java.util.List;

import org.jibx.runtime.JiBXException;

import finanmadrid.dominio.SiafaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.FmatfTGarantiaRugm;
import finanmadrid.persistencia.pojo.SqlDatosCancelaAnticipada;
import finanmadrid.persistencia.pojo.SqlDatosCancelaPropietario;
import finanmadrid.persistencia.pojo.SqlDatosInscripcion;
import finanmadrid.persistencia.pojo.reportesCIBanco.SqlDatosRepRUG;


/**
 * @author amarroqu
 * @since 18/01/2011
 */
public interface RugService extends SiafaService {
	
	/**
	 * 
	 * @param catEmpresasCobranza
	 * @throws FinanMadridException
	 */
	public String createRUGInscripcion(String outFilePath,String fileName, String fechaActivacion, 
			boolean ejecutaFisica, boolean ejecutaMoral) throws FinanMadridException, JiBXException, FileNotFoundException ;

	List<SqlDatosInscripcion> consultaDatosInscripcion(boolean tipoPesona,
			String fechaActivacion) throws FinanMadridException;
	
	public void guardarGarantias(List<FmatfTGarantiaRugm> lista, String fechaPeriodo,List<String> errores) throws FinanMadridException;
	
	public void guardarGarantiasCanceladas(List<FmatfTGarantiaRugm> lista, String fechaPeriodo,List<String> errores) throws FinanMadridException;
		
	List<SqlDatosRepRUG> consultaDatosReporte(boolean fisica,boolean moral,
			String fechaIniActivacion, String fechaFinActivacion,Integer estatusRug)
			throws FinanMadridException;
	


	List<SqlDatosCancelaPropietario> consultaDatosCancelaciones(boolean tipoPesona,
			Integer propietario) throws FinanMadridException;

	String createRUGCancelaciones(String outFilePath, String fileName,
			int propietario, String tipoCancela, String fechaInicio,
			String fechaFin) throws FinanMadridException, JiBXException,
			FileNotFoundException;

	List<SqlDatosCancelaAnticipada> consultaDatosCancelaciones(
			boolean isAnulado, String fechaIni, String fechaFin, int propietario)
			throws FinanMadridException;
	
}
