/**
 * 
 */
package finanmadrid.dominio.amortizador;

import hildebrando.framework.util.FechaUtil;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.comun.dominio.DataHard;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.CatParametros;

/**
 * @author AMARROQUIN
 *
 */
public class MensualidadManejador extends SiafaManejador implements MensualidadService {
	private static Log log = LogFactory.getLog(MensualidadManejador.class);
	
//	private static final Integer PRESICION = CobrosConstantes.PRESICION_EN_CALCULOS;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.MensualidadService#calcularVarianza(java.util.List, java.lang.Long, java.lang.Double, java.lang.Double)
	 */
	@Override
	public Double calcularVarianza(List<Amortizaciones> recibosList, Long plazo, Double tasa, Double iva) throws FinanMadridException {
		log.debug("Calculando varianza de pagos extraordinarios...");
		try {
		
			double varianza = 0.0;
			for(int i = 0; i < plazo && i < recibosList.size(); i++) {
				Amortizaciones recibo = (Amortizaciones) recibosList.get(i);
				varianza += recibo.getExtra() / Math.pow((1 +(tasa) * (1 +(iva))/12), i+1);
	        }
			return varianza;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "al calcular varianza de pagos extraordinarios.");
		}
		
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.MensualidadService#calcularVarianza(java.util.Date, java.lang.Long, java.lang.Double, java.lang.Double, java.util.Map)
	 */
	@Override
	public Double calcularVarianza(Date fechaInicio, Long plazo, Double tasa, Double iva, Map<Date,Double> extraordinariosMap) throws FinanMadridException {
		log.debug("Calculando varianza de pagos extraordinarios...");
		try {		
			
			
			Date fechaFin = obtenerFechaFin(fechaInicio);
			Date primerExigible =  FechaUtil.sumarDias(fechaFin, 1);
			double varianza = 0.0;
			
			for (Date fechaPago : extraordinariosMap.keySet()) {
				Date fecha = FechaUtil.sumarMeses(fechaPago, 1);
				int i = FechaUtil.diferenciaMeses(primerExigible, fecha)+1;
				if (i <= plazo) {
					Double extra = extraordinariosMap.get(fechaPago);
					varianza += extra/Math.pow((1 +(tasa) * (1 +(iva))/12), i);
				}
			}
			return varianza;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "al calcular varianza de pagos extraordinarios.");
		}
		
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.MensualidadService#calcularVarianzaReestructura(java.util.Date, java.lang.Long, java.lang.Double, java.lang.Double, java.util.Map)
	 */
	@Override
	public Double calcularVarianzaReestructura(Date fechaInicio, Long plazo, Double tasa, Double iva, Map<Date,Double> extraordinariosMap) throws FinanMadridException {
		log.debug("Calculando varianza de pagos extraordinarios...");
		try {		
			
			
			Date fechaFin = obtenerFechaFinReestructura(fechaInicio);
			Date primerExigible =  FechaUtil.sumarDias(fechaFin, 1);
			double varianza = 0.0;
			
			for (Date fechaPago : extraordinariosMap.keySet()) {
				Date fecha = FechaUtil.sumarMeses(fechaPago, 1);
				int i = FechaUtil.diferenciaMeses(primerExigible, fecha)+1;
				if (i <= plazo) {
					Double extra = extraordinariosMap.get(fechaPago);
					varianza += extra/Math.pow((1 +(tasa) * (1 +(iva))/12), i);
				}
			}
			return varianza;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "al calcular varianza de pagos extraordinarios.");
		}
		
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.MensualidadService#obtenerFechaFin(java.util.Date)
	 */
	@Override
	public Date obtenerFechaFin(Date fechaInicio) throws FinanMadridException {
		try {
			Date fechaFin = new Date();
			
			long day = FechaUtil.obtenerDia(fechaInicio);
			if (day < 24) {
				fechaFin = FechaUtil.ultimoDiaMes(fechaInicio);
			} else {
				fechaFin = FechaUtil.sumarMeses(fechaInicio, 1);
				fechaFin = FechaUtil.ultimoDiaMes(fechaFin);
			}
			return fechaFin;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Al calcular Tasa de Interes"); 
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.MensualidadService#obtenerFechaFinReestructura(java.util.Date)
	 */
	@Override
	public Date obtenerFechaFinReestructura(Date fechaInicio) throws FinanMadridException {
		try {
			Date fechaFin = new Date();
			fechaFin = FechaUtil.ultimoDiaMes(fechaInicio);
			return fechaFin;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Al calcular Tasa de Interes"); 
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.MensualidadService#calcularMensualidad(java.lang.Double, int, java.lang.Double, java.lang.Double, java.lang.Double)
	 */
	@Override
	public Double calcularMensualidad(final Double insoluto,final  Long plazo,final  Double tasa,final  Double iva,final  Double varianza
			, Long plazoCarencia, Double comisionConIva) throws FinanMadridException, ValidationException {
		log.debug("Calcular mensualidad con pagos extraordinarios...");
		try {
			double mensualidad = 0;
		
			if(tasa > 0){
				Double numerador = insoluto - varianza;
				Double denominador = (1 -Math.pow(1+(tasa * (1+ (iva))/12), -plazo)) / (tasa * (1+(iva))/12);
				mensualidad = new BigDecimal(numerador/denominador).setScale(0, RoundingMode.UP).doubleValue();
			}else{
				mensualidad = insoluto / plazo;
				mensualidad++;
				mensualidad = (int)mensualidad;
			}
			
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.CANDADO_CUOTA_MINIMA);
		
			if("ACTIVO".equals(catParametros.getValor())){
				if (mensualidad < DataHard.CUOTA_MINIMA) {
					throw new ValidationException("error.validacion", false,"la mensualidad es "+mensualidad+" y debe ser mayor o igual a "+DataHard.CUOTA_MINIMA);
				}				
			}
						
			return Parser.round2(mensualidad+comisionConIva);
		} catch (ValidationException e) {	
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "al calcular mensualidad con pagos extraordinarios.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.MensualidadService#calcularMensualidad2(java.lang.Double, java.lang.Long, java.lang.Double, java.lang.Double, java.lang.Double)
	 */
	@Override
	public Double calcularMensualidad2(final Double insoluto,final  Long plazo,final  Double tasa,final  Double iva,final  Double varianza) throws FinanMadridException {
		log.debug("Calcular mensualidad con pagos extraordinarios...");
		try {
			double mensualidad = 0;
		
			BigDecimal numerador = new BigDecimal(insoluto - varianza);
			BigDecimal denominador = new BigDecimal((1 -Math.pow(1+(tasa * (1+ (iva))/12), -plazo)) / (tasa * (1+(iva))/12));
			
			mensualidad = numerador.divide(denominador, 6,RoundingMode.HALF_UP).doubleValue();
			
			return mensualidad;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "al calcular mensualidad con pagos extraordinarios.");
		}
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.MensualidadService#calcularPlazo(double, double, double, double, double)
	 */
	@Override
	public Long calcularPlazo(double tasaBaseAnual, double tasaIVA, double mensualidad, double insoluto, double varianza) throws FinanMadridException {
		log.debug("Calcular plazo...");
		try {
			BigDecimal plazo = BigDecimal.ZERO;
			
			BigDecimal numerador = new BigDecimal(Math.log(1 - (  ( (insoluto-varianza) * tasaBaseAnual * ( (1+tasaIVA) / 12 ) ) / mensualidad ) ) ).negate();
			BigDecimal denominador = new BigDecimal(Math.log(1 + (   tasaBaseAnual* ( (1+tasaIVA) / 12 ) ) ) );
			
			plazo = numerador.divide(denominador, 0,RoundingMode.HALF_UP);
			return plazo.longValue();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "al calcular plazo.");
		}
	}
	
}

