package finanmadrid.dominio.regulatorios.cnbv_r04;

import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface ReportesCNBVService {	
	
	
	/**
	 * Valida que el contenido de reporte cobranza exista en el periodo dado
	 * 
	 * @param idPeriodo
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void validarReporteCobranza(Long idPeriodo) throws FinanMadridException, ValidationException;
	
	/**
	 * Valida que el contenido de reporte EPRC exista en el periodo dado
	 * 
	 * @param idPeriodo
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void validarReporteEPRC(Long idPeriodo, Long tipoCartera) throws FinanMadridException, ValidationException;
	
	/**
	 * Valida que el contenido de reporte Calificacion de cartera exista en el periodo dado
	 * 
	 * @param idPeriodo
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void validarReporteCalificacion(Long idPeriodo) throws FinanMadridException, ValidationException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<RptCNBV> generarContenido04411(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<RptCNBV> generarContenido04415(Long idPeriodo) throws FinanMadridException;

	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<RptCNBV> generarContenido04417(Long idPeriodo) throws FinanMadridException;

	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<RptCNBV> generarContenido04419(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<RptCNBV> generarContenido04420(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<RptCNBV> generarContenido04424(Long idPeriodo) throws FinanMadridException;
	
	
}
