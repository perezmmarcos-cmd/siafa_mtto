package finanmadrid.dominio.amortizador;

import java.math.BigDecimal;
import java.util.Date;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;


/**
 * 
 * @author AMARROQUIN
 *
 */
public interface InteresesService {


	/**
	 * 
	 * @param tasa
	 * @param insoluto
	 * @param fechaFin
	 * @return
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public BigDecimal calcularInteres(BigDecimal tasa, BigDecimal insoluto, Date fechaFin) throws FinanMadridException, ValidationException;
	
	/**
	 * 
	 * @param tasaAnual
	 * @param insoluto
	 * @param dias
	 * @return
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public BigDecimal calcularInteres(BigDecimal tasaAnual, BigDecimal insoluto, BigDecimal dias) throws FinanMadridException, ValidationException;

	/**
	 * 
	 * @param fechaInicio
	 * @param fechaFin
	 * @param tasaAnual
	 * @param insoluto
	 * @return
	 * @throws FinanMadridException
	 */
	public BigDecimal ajusteInteres(Date fechaInicio, Date fechaFin, BigDecimal tasaAnual, BigDecimal insoluto) throws FinanMadridException;
	
	public Double calcularInteres(Double tasaAnual, Double insoluto, Date fechaFin) throws FinanMadridException, ValidationException;
	
	public Double calcularInteres(Double tasaAnual, Double insoluto, Double dias) throws FinanMadridException, ValidationException;
	
	public Double ajusteInteres(Date fechaInicio, Date fechaFin, Double tasaAnual, Double insoluto) throws FinanMadridException;
	
	public Double ajusteInteresDouble(Date fechaInicio, Date fechaFin, Double tasaAnual, Double insoluto) throws FinanMadridException ;

}
