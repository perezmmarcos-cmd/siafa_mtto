package finanmadrid.dominio.amortizador;

import java.util.Date;
import java.util.List;
import java.util.Map;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.Amortizaciones;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface MensualidadService {

	/**
	 * 
	 * @param insoluto
	 * @param plazo
	 * @param tasa
	 * @param iva
	 * @param varianza
	 * @return
	 * @throws FinanMadridException
	 */
	public Double calcularMensualidad2(final Double insoluto,final  Long plazo,final  Double tasa,final  Double iva,final  Double varianza) throws FinanMadridException;
	
	/**
	 * 
	 * @param recibosList
	 * @param plazo
	 * @param tasa
	 * @param iva
	 * @return
	 * @throws FinanMadridException
	 */
	public Double calcularVarianza(List<Amortizaciones> recibosList, Long plazo, Double tasa, Double iva) throws FinanMadridException;
	
	/**
	 * 
	 * @param primerExigible
	 * @param plazo
	 * @param tasa
	 * @param iva
	 * @param extraordinariosMap
	 * @return
	 * @throws FinanMadridException
	 */
	public Double calcularVarianza(Date fechaInicio, Long plazo, Double tasa, Double iva, Map<Date,Double> extraordinariosMap) throws FinanMadridException;

	/**
	 * 
	 * @param fechaInicio
	 * @param plazo
	 * @param tasa
	 * @param iva
	 * @param extraordinariosMap
	 * @return
	 * @throws FinanMadridException
	 */
	public Double calcularVarianzaReestructura(Date fechaInicio, Long plazo, Double tasa, Double iva, Map<Date,Double> extraordinariosMap) throws FinanMadridException;

	/**
	 * 
	 * @param insoluto
	 * @param plazo
	 * @param tasa
	 * @param iva
	 * @param varianza
	 * @return
	 */
	public Double calcularMensualidad(Double insoluto, Long plazo, Double tasa, Double iva, Double varianza, Long plazoCarencia, Double comisionConIva) throws FinanMadridException, ValidationException ;

	
	/**
	 * 
	 * @param tasaBaseAnual
	 * @param tasaIVA
	 * @param mensualidad
	 * @param insoluto
	 * @param varianza
	 * @return
	 * @throws FinanMadridException
	 */
	public Long calcularPlazo(double tasaBaseAnual, double tasaIVA, double mensualidad, double insoluto, double varianza) throws FinanMadridException;
	
	
	
	/**
	 * 
	 * @param fechaInicio
	 * @return
	 * @throws FinanMadridException
	 */
	public Date obtenerFechaFin(Date fechaInicio) throws FinanMadridException;
	
	/**
	 * 
	 * @param fechaInicio
	 * @return
	 * @throws FinanMadridException
	 */
	public Date obtenerFechaFinReestructura(Date fechaInicio) throws FinanMadridException;

}
