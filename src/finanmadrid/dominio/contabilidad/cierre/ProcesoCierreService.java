package finanmadrid.dominio.contabilidad.cierre;

import java.util.List;

import finanmadrid.dominio.SiafaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.CatProcesos;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.VwBitacora;

public interface ProcesoCierreService extends SiafaService {
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public List<VwBitacora> consultaProcesos() throws FinanMadridException;

	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public String extraePeriodo() throws FinanMadridException ;

	/**
	 * 
	 * @throws FinanMadridException
	 */
	public abstract void ejecutarCierre() throws FinanMadridException,ValidationException;
	
	
	/**
	 * 
	 * @throws FinanMadridException
	 */
	public abstract void guardarSaldosCartera(CatUsuarios usuario) throws FinanMadridException,ValidationException;
	
	

	/**
	 * 
	 * 
	 * @param process
	 * @param usr
	 * @throws ValidationException
	 * @throws FinanMadridException
	 */
	public void generarContabilidadPorProceso(CatProcesos process, CatUsuarios usr) throws ValidationException,FinanMadridException;
	
	/**
	 * Registra el valor actualizado del CAT en base de datos para todos los contratos que esten en cartera viva   
	 * y contratos liquidados y quebrantos con movimientos contables en el periodo contable activo
	 * 
	 * @param idUsuario
	 * @throws FinanMadridException
	 */
	public void aplicarActualizacionLoteCAT(Long idUsuario) throws FinanMadridException;

}