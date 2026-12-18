package finanmadrid.dominio.procesos.estadoCuenta;

import java.io.PrintWriter;
import java.util.List;

import javax.servlet.http.HttpServletResponse;

import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.constantes.SiafaConstantes.PropietarioEdoCuenta;
import finanmadrid.dominio.SiafaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlEstadoCuenta;

public interface EstadoCuentaService extends SiafaService {
	
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public int conteoEstadosDeCuentaTxt(PropietarioEdoCuenta propietario)  throws FinanMadridException;

	/**
	 * Genera el LAYOUT del Estado de Cuenta; bajo dos proceso de tratamiento de la información
	 * @param listaUno
	 * @param response
	 * @throws FinanMadridException
	 */
	public void generarProcesoEstadoCuenta(List<SqlEstadoCuenta> listaUno, HttpServletResponse response)throws FinanMadridException;
	
	/**
	 * Genera el LAYOUT del Estado de Cuenta; lo escribe en una ruta especifica en el servidor
	 * @param listaUno
	 * @param path
	 * @param nombreArchivo
	 * @throws FinanMadridException
	 */
	public void generarArchivoEstadoCuenta(List<SqlEstadoCuenta> listaUno, PrintWriter out) throws FinanMadridException;
	
	/**
	 * 
	 * @param idUsuario
	 * @throws FinanMadridException
	 */
	public void aplicarActualizacionLoteCAT(Long idUsuario) throws FinanMadridException;
	
	/**
	 * 
	 * @param propietario
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlEstadoCuenta> consultaEstadosDeCuenta(PropietarioEdoCuenta propietario, Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param contratos
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlEstadoCuenta> consultaEstadosDeCuenta(Long[] contratos) throws FinanMadridException;
}
