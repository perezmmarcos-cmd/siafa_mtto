package finanmadrid.dominio.usuarios;

import java.io.InputStream;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Cp;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.FmatfTDetLocalizador;
import finanmadrid.persistencia.pojo.reportes.RptInstLocalizadores;

public interface LocalizaService {

	public List<RptInstLocalizadores> consultaContratos(String fecha) throws FinanMadridException ;
	public List<RptInstLocalizadores> consultaContratos(Long idNivel1, String  contrato, 
			String rfc, 
			String nombre,
			String paterno,
			String materno,
			String fInicial,
			String fFinal) throws FinanMadridException ;
	public int guardaDetalleInstalacion(FmatfTDetLocalizador reg ) throws FinanMadridException ;
	public List<ClaveDescripcion> llenaOficinas();
	public Domicilios consultaDomicilioEmpleo(Long idProsOper ) throws FinanMadridException;
	public Domicilios consultaDomicilioPorId(Long idDom, boolean numerica) throws FinanMadridException;
	public Domicilios consultaDomicilioParticular(Long idProsOper) throws FinanMadridException;
	public Cp consultaCp(Long cveColonia);
	public void enviarCorreo(HSSFWorkbook input, String nombreArchivo) throws FinanMadridException;
	
	/**
	 * 
	 * @param nombreArchivo
	 * @param contenido
	 * @param idUsuario
	 * @param validadorOguardar
	 * @throws FinanMadridException
	 */
	public void guardarEstatusProveedorLozalizadorConfiguracionGeneral(String nombreArchivo, 
			InputStream contenido, Long idUsuario, boolean validadorOguardar) throws FinanMadridException;
}
