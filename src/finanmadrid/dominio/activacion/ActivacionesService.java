package finanmadrid.dominio.activacion;

import java.util.Date;
import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.VwMenuActiva;


/**
 * 
 * @author AMARROQUIN
 *
 */
public interface ActivacionesService {
 
	/**
	 * 
	 * @param idOper
	 * @param fechaFirma
	 * @param poliza
	 * @param vigenciaPoliza
	 * @param idUsuario
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void ejecutarActivacionOperacion(final Long idOper, final Date fechaFirma,final String poliza, final Date vigenciaPoliza, final Long idUsuario)  throws FinanMadridException, ValidationException;
	
	/**
	 * 
	 * @param idProsOper
	 * @param nombre
	 * @param paterno
	 * @param materno
	 * @return
	 * @throws FinanMadridException
	 */
	public List<VwMenuActiva> consultarSolicitudes(Long idProsOper,String nombre, String paterno, String materno) throws FinanMadridException;


	/**
	 * validación de polizas de auto en caso de ser moral o fisico ó bien accesorio financiado 3 u 8
	 * Si regresa un true, existen polizas para la operación
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public boolean existenciaPolizaAuto(Long idProsOper)throws FinanMadridException;
	
	/**
	 * validación de polizas de vida en caso de ser moral o fisico ó bien accesorio financiado 2
	 * Si regresa un true, existen polizas para la operación
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public boolean existenciaPolizaVida(Long idProsOper)throws FinanMadridException;
	
	/**
	 * 
	 * @param operacion
	 * @param idProsOper
	 * @throws FinanMadridException
	 */
	public void guardarRegistroContable(Operaciones operacion) throws FinanMadridException;
		
	/**
	 * @param operacion
	 * @throws FinanMadridException
	 */
	public void guardarRegistroContableAccesorio(Long idOper,Long Tx) throws FinanMadridException; 
//	public void guardarRegistroContableAsistencia(Long idOper) throws FinanMadridException;
//	
//	/**
//	 * @param operacion
//	 * @throws FinanMadridException
//	 */
//	public void guardarRegistroContableGarantia(Long idOper) throws FinanMadridException;
//	
//	public void guardarRegistroContablePlusKey(Long idOper) throws FinanMadridException;
	/**
	 * 
	 * @param idOper
	 * @param idCotizacion
	 * @throws ValidationException
	 * @throws FinanMadridException
	 */
	public void validarIVAExcento2019(final Long idOper,final Long idCotizacion) throws ValidationException, FinanMadridException;
	
	
}