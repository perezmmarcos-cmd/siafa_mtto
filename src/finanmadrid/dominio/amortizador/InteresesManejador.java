package finanmadrid.dominio.amortizador;

import hildebrando.framework.util.FechaUtil;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.Calendar;
import java.util.Date;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class InteresesManejador extends SiafaManejador implements InteresesService {
	private static Log log = LogFactory.getLog(InteresesManejador.class);
	
	private static final Integer PRESICION = 12;
	private static final BigDecimal MESES_POR_ANIO = new BigDecimal(12);
	private static final BigDecimal DIAS_TASA = new BigDecimal(30);
	private static final Integer DIAS_TASA_INT = 30;
	private static final Integer MESES_POR_ANIO_INT = 12;
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.AmortizacionService#calcularInteres(double, double, java.util.Date)
	 */
	@Override
	public BigDecimal calcularInteres(BigDecimal tasaAnual, BigDecimal insoluto, Date fechaFin) throws FinanMadridException, ValidationException {
		log.debug("Calculando importe de interes...");
		try {
			
			if(fechaFin == null) {
				fechaFin = new Date();
			}
			Calendar cal = Calendar.getInstance();
			cal.setTime(fechaFin);
			BigDecimal dias = new BigDecimal(cal.get(Calendar.DAY_OF_MONTH));	
			
			return calcularInteres(tasaAnual, insoluto, dias);
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "al calcular importe de interes.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.AmortizacionService#calcularInteres(double, double, java.lang.Long)
	 */
	@Override
	public BigDecimal calcularInteres(BigDecimal tasaAnual, BigDecimal insoluto, BigDecimal dias) throws FinanMadridException, ValidationException {
		log.debug("Calculando importe de interes...");
		try {
			
			if (tasaAnual.compareTo(BigDecimal.ONE) > 0) {
				throw new ValidationException("La tasa debe ser menor o igual a 1 ");
			}

			BigDecimal tasaMensual = tasaAnual.divide(MESES_POR_ANIO,PRESICION,RoundingMode.HALF_UP);
			
			return tasaMensual.multiply(insoluto);
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "al calcular importe de interes.");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.InteresesService#ajusteInteres(java.util.Date, java.util.Date, java.math.BigDecimal, java.math.BigDecimal)
	 */
	@Override
	public BigDecimal ajusteInteres(Date fechaInicio, Date fechaFin, BigDecimal tasaAnual, BigDecimal insoluto) throws FinanMadridException {
		try {
			BigDecimal dias = DIAS_TASA;
			
			if (FechaUtil.obtenerDia(fechaInicio) != 1) {
				dias = new BigDecimal(FechaUtil.diferenciaDias(fechaFin, fechaInicio));
				if (dias.compareTo(DIAS_TASA) > 1) {
					dias = DIAS_TASA;
				}
			}
			
			BigDecimal tasaMensual = tasaAnual.divide(MESES_POR_ANIO, PRESICION,RoundingMode.HALF_UP);
			
			BigDecimal tasa = dias.multiply(tasaMensual).divide(DIAS_TASA, PRESICION,RoundingMode.HALF_UP);
			
			return tasa.multiply(insoluto, new MathContext(PRESICION, RoundingMode.HALF_UP));
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al calcular el interes."); 
		}
	}
	public Double ajusteInteresDouble(Date fechaInicio, Date fechaFin, Double tasaAnual, Double insoluto) throws FinanMadridException {
		try {
			int dias = DIAS_TASA_INT;
			
			if (FechaUtil.obtenerDia(fechaInicio) != 1) {
				dias = FechaUtil.diferenciaDias(fechaFin, fechaInicio);
				if (dias> DIAS_TASA_INT) {
					dias = DIAS_TASA_INT;
				}
			}
			
			Double tasaMensual = tasaAnual/MESES_POR_ANIO_INT;
			
			Double tasa = (dias*tasaMensual)/DIAS_TASA_INT; 
			return tasa*insoluto;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al calcular el interes."); 
		}
	}
	
	
	@Override
	public Double calcularInteres(Double tasaAnual, Double insoluto, Date fechaFin) throws FinanMadridException, ValidationException {
		log.debug("Calculando importe de interes...");
		try {
			
			if(fechaFin == null) {
				fechaFin = new Date();
			}
			Calendar cal = Calendar.getInstance();
			cal.setTime(fechaFin);
			Double dias = new Double(cal.get(Calendar.DAY_OF_MONTH));	
			
			return calcularInteres(tasaAnual, insoluto, dias);
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "al calcular importe de interes.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.AmortizacionService#calcularInteres(double, double, java.lang.Long)
	 */
	@Override
	public Double calcularInteres(Double tasaAnual, Double insoluto, Double dias) throws FinanMadridException, ValidationException {
		log.debug("Calculando importe de interes...");
		try {
			
			if (tasaAnual.compareTo(1.0) > 0) {
				throw new ValidationException("La tasa debe ser menor o igual a 1 ");
			}

			Double tasaMensual = tasaAnual * (dias/360);
			
			return tasaMensual * insoluto;
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "al calcular importe de interes.");
		}
	}
	
	public Double ajusteInteres(Date fechaInicio, Date fechaFin, Double tasaAnual, Double insoluto) throws FinanMadridException {
		try {
			Double dias = DIAS_TASA.doubleValue();
			
			if (FechaUtil.obtenerDia(fechaInicio) != 1) {
				dias = new Double(FechaUtil.diferenciaDias(fechaFin, fechaInicio));
				if (dias.compareTo(DIAS_TASA.doubleValue()) > 1) {
					dias = DIAS_TASA.doubleValue();
				}
			}
			
			Double tasaMensual = tasaAnual / MESES_POR_ANIO.doubleValue();
			Double tasa = (dias/DIAS_TASA.doubleValue()) * tasaMensual;
			
			return tasa * insoluto;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al calcular el interes."); 
		}
	}
}
