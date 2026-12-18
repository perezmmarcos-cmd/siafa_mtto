package finanmadrid.dominio.cat;

import hildebrando.framework.util.FechaUtil;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.time.DateUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.poi.ss.formula.functions.Irr;

import finanmadrid.constantes.AperturaConstantes.TipoFinanciamiento;
import finanmadrid.constantes.SiafaConstantes.FormaLiquidacion;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlCotizacionSeguro;

/**
 * Objeto para manejo del Costo Anual Totalizado CAT
 * 
 */
public class CATGenerico {
	
	private static final Long TIPO_POLIZA_MULTIANUAL = 2L;
//	private static final BigDecimal MESES_POR_ANIO = new BigDecimal(12);

		private static final Log log = LogFactory.getLog(Cat2015Manejador.class);
		
		private static final int MESES_POR_ANIO = 12;
		
		
		/**
		 * 
		 * @param seguroAuto
		 * @param seguroVida
		 * @return
		 * @throws FinanMadridException
		 */
		public static double calcularCAT(Double tasa, Date vencimientoRecibo1, Double montoFinanciado,  double comisionApertura, List<BigDecimal> lstMensualidades, SqlCotizacionSeguro... segurosArray) throws FinanMadridException  {
			log.debug("Calculando CAT mensual..."); 
			try {
		        
				BigDecimal montoNegativo = new BigDecimal(montoFinanciado).multiply(BigDecimal.ONE.negate());        		        			
				int plazo = lstMensualidades.size();
				
				Map<Integer,BigDecimal> incrementos = new HashMap<Integer, BigDecimal>();
				BigDecimal montoAdicionalAlNegativo = BigDecimal.ZERO;
				BigDecimal montoSeguroExterno = BigDecimal.ZERO;
				
				for (SqlCotizacionSeguro seguro : segurosArray) {

					Long idTipoFinanciamiento = seguro.getTipoFinanciamiento();
					if (idTipoFinanciamiento == null) {
						idTipoFinanciamiento = TipoFinanciamiento.MULTIANUAL.getId();	
					}					
					
					if (FormaLiquidacion.FINANCIADO.getId().equals(seguro.getIdFormaPago())) {
						if(idTipoFinanciamiento.equals(1L) && seguro.getTipoSeguro().equals(2L)) {
							idTipoFinanciamiento = 3L;
						}
						switch(TipoFinanciamiento.getById(idTipoFinanciamiento)) {
						
							case ANUALIZADO:
								obtenerCuotasXFinanciamientoAnualizado2(new BigDecimal(seguro.getMontoAnual()), lstMensualidades, tasa, incrementos);
								break;
							case ANUAL:
								obtenerCuotasDeContadoPorSeguro(seguro, vencimientoRecibo1, plazo, incrementos);
								break;
							case MULTIANUAL:
								break;
						}
					} else if (FormaLiquidacion.CONTADO.getId().equals(seguro.getIdFormaPago())) {
						//montoAdicionalAlNegativo = montoAdicionalAlNegativo.add(new BigDecimal(seguro.getMontoAnual()/1.16));
						obtenerCuotasDeContadoPorSeguro(seguro, vencimientoRecibo1, plazo, incrementos);
						//TODO: Validar factor IVA
						montoSeguroExterno = new BigDecimal(seguro.getMontoAnual()/1.16);
						//lstMensualidades.add(0, new BigDecimal(seguro.getMontoAnual()/1.16));
					} else if (FormaLiquidacion.GRATIS.getId().equals(seguro.getIdFormaPago())) {
						obtenerCuotasDeContadoPorSeguro(seguro, vencimientoRecibo1, plazo, incrementos);
						montoSeguroExterno = new BigDecimal(0.00);
						//lstMensualidades.add(0, new BigDecimal(0.00));
					}
					
				}
				
				montoNegativo = montoNegativo.add(montoAdicionalAlNegativo);
	    		
	    		int i = 0;
	    		for (BigDecimal mensualidad : lstMensualidades) {
	    				BigDecimal incremento = incrementos.get(i);
	    				
	    				if(i == 0){
	    					mensualidad = mensualidad.add(montoSeguroExterno);
	    				}
	    				
	    				if (incremento != null) {
	    					mensualidad = mensualidad.add(incrementos.get(i));
	    				} 
	    				lstMensualidades.set(i, mensualidad);
	    				//System.out.println("Mensualidad con incrementos: "+mensualidad);
	    			i++;
				} 
		    	
	    		//lstMensualidades.add(0, montoSeguroExterno);
	    		lstMensualidades.add(0, montoNegativo);
	    		
	    		return calcularCat(lstMensualidades);
	    		
			} catch (FinanMadridException e) {	
				throw e;
			} catch (Exception e) {
				e.printStackTrace();
				throw new FinanMadridException("error.general","Al calcular CAT mensual");
			}
		}
		
		private static double calcularCat(List<BigDecimal> lstMensualidades) throws FinanMadridException {
			try {
				double[] d = convertirColeccion(lstMensualidades);
				double tir = Irr.irr(d, -0.1d);
				double cat = Math.pow(1 + tir, MESES_POR_ANIO) - 1;
				return cat;
			} catch (Exception e) {
				e.printStackTrace();
				throw new FinanMadridException("Error al calcular CAT");
			}
			
		}
		
		
//		private static BigDecimal calcularMontoTotalAdicional(double montoAnualSeguro, int plazo) throws FinanMadridException {
//			log.debug("Calculando monto total adicional de seguros..."); 
//			try {
//				BigDecimal montoAnual = new BigDecimal(montoAnualSeguro);
//				
//				BigDecimal montoTotalAdicional = BigDecimal.ZERO;  
//				
//				if (plazo <= MESES_POR_ANIO) {
//					montoTotalAdicional = montoAnual;
//				} else {
//					BigDecimal factorProporcional = (new BigDecimal(plazo).divide(new BigDecimal(MESES_POR_ANIO), 4, RoundingMode.HALF_UP)).subtract(BigDecimal.ONE);
//					montoTotalAdicional = montoAnual.multiply(factorProporcional);
//				}
//				
//				return montoTotalAdicional;
//			} catch (Exception e) {
//				e.printStackTrace();
//				throw new FinanMadridException("error.general","Al calcular monto total adicional de seguros");
//			}
//			
//		}
		
		private static void obtenerCuotasXFinanciamientoAnualizado2(BigDecimal montoAdicionalSeguro, List<BigDecimal> lstMensualidades, double tasa, Map<Integer, BigDecimal> incrementos) throws FinanMadridException {
			
			
			for (int i = 0; i < lstMensualidades.size(); i++) {
				
				if (i > 0) {
					if (i%MESES_POR_ANIO == 0) {
						List<BigDecimal> periodoAIncrementar = new ArrayList<BigDecimal>();
						
						periodoAIncrementar = lstMensualidades.subList(i, lstMensualidades.size());
						
						Map<Integer,BigDecimal> incrementosParcialMap = generarIncrementoParcial(i,periodoAIncrementar,montoAdicionalSeguro,tasa);
						
						for (Integer indice :incrementosParcialMap.keySet()) {
							
							BigDecimal incrementoAcum = incrementos.get(indice);
							if (incrementoAcum != null) {
								incrementos.put(indice,incrementoAcum.add(incrementosParcialMap.get(indice)));
							} else {
								incrementos.put(indice,incrementosParcialMap.get(indice));
							}
							
						}
						
					}
				}
				
			}
			
		}
		
		/**+
		 * 
		 * @param insoluto
		 * @param tasa
		 * @param plazo
		 */
		private static Map<Integer,BigDecimal> generarIncrementoParcial(int indice, List<BigDecimal> lstMensualidades, BigDecimal capital, double tasa) throws FinanMadridException {
			try {
				Map<Integer,BigDecimal> incrementosParcialMap = new HashMap<Integer,BigDecimal>();
				
				BigDecimal insoluto = BigDecimal.ZERO;
				for (BigDecimal mensualidad : lstMensualidades) {
					insoluto = insoluto.add(mensualidad);
				}
				
				BigDecimal insolutoActual = insoluto;
				BigDecimal sumInsolutos = BigDecimal.ZERO;
				List<BigDecimal> insolutosList = new ArrayList<BigDecimal>();
				for (BigDecimal mensualidad : lstMensualidades) {
					insolutosList.add(insolutoActual);
					sumInsolutos =  sumInsolutos.add(insolutoActual);
					insolutoActual = insolutoActual.subtract(mensualidad); 
				}
				
				BigDecimal capitalTotMes = capital; 
				int i = 0;
				for (BigDecimal insolutoMes : insolutosList) {
					BigDecimal factorProporcional = insolutoMes.divide(sumInsolutos, 10, RoundingMode.HALF_UP);
					BigDecimal capitalMes = capital.multiply(factorProporcional);					
					BigDecimal interesSeguro = capitalTotMes.multiply(new BigDecimal(tasa/MESES_POR_ANIO));
					BigDecimal incremento = capitalMes.add(interesSeguro);
					capitalTotMes = capitalTotMes.subtract(capitalMes);
					
//					BigDecimal mensualidad = incrementosParcialMap.get(i);
//					if (mensualidad != null) {
//						incrementosParcialMap.put(indice+i,mensualidad.add(incremento));
//					} else {
						incrementosParcialMap.put(indice+i,incremento);
//					}
					i++;
				}
				
				return incrementosParcialMap;
			} catch (Exception e) {
				e.printStackTrace();
				throw new FinanMadridException("Error al generar incremento parcial por seguro anualizado");
			}
			
		}
		
		
		
		
		
		
		
		
		private static void obtenerCuotasDeContadoPorSeguro(SqlCotizacionSeguro seguro, Date vencimientoRecibo1, int plazo, Map<Integer,BigDecimal> cuotasSeguros) throws FinanMadridException {
			
			vencimientoRecibo1 = DateUtils.round(vencimientoRecibo1, Calendar.DAY_OF_MONTH);
			Date vigenciaSeguro = DateUtils.round(seguro.getFechaFinVig(), Calendar.DAY_OF_MONTH);
			
			for (int i = 0; i < plazo; i++) {
				if (i > 0) { //Esto es porque el primer a�o no se agrega a la 1er mensualidad, se disminuye del monto financiado 
					if (i%(MESES_POR_ANIO) == 0) {
						Date vencimientoRecibo =  DateUtils.addMonths(vencimientoRecibo1, i);
						
						if (Long.valueOf(3L).equals(seguro.getIdFormaPago()) || Long.valueOf(2L).equals(seguro.getIdFormaPago()) || (Long.valueOf(1L).equals(seguro.getIdFormaPago()) && vigenciaSeguro.before(vencimientoRecibo))) {
							
							BigDecimal mensualidad = cuotasSeguros.get(i);
							BigDecimal factor = calcularFactorUltimoAnio(plazo, i);
							if (mensualidad != null) {
								//TODO: Validar factor IVA
								cuotasSeguros.put(i,mensualidad.add(new BigDecimal(seguro.getMontoAnual()/1.16).multiply(factor)));	
							} else {
								cuotasSeguros.put(i,new BigDecimal(seguro.getMontoAnual()/1.16).multiply(factor));
							}
						} 
					}
				}
			}
		}
		
		/**
		 * 
		 * @param vencimientoRecibo1
		 * @param montoFinanciado
		 * @param lstMensualidades
		 * @param comisionApertura
		 * @param vigenciaPolizaAuto
		 * @param polizaAutoFinanciada
		 * @param seguroAuto
		 * @param vigenciaPolizaVida
		 * @param polizaVidaFinanciada
		 * @param seguroVida
		 * @return
		 * @throws FinanMadridException
		 */
		public static double calcularCAT2015(Date vencimientoRecibo1, Double montoFinanciado, List<BigDecimal> lstMensualidades,  double comisionApertura, Date vigenciaPolizaAuto, boolean polizaAutoFinanciada,double seguroAuto, Date vigenciaPolizaVida, boolean polizaVidaFinanciada, double seguroVida) throws FinanMadridException  {
			log.debug("Calculando CAT mensual..."); 
			try {
		        
				BigDecimal montoNegativo = new BigDecimal(montoFinanciado).multiply(BigDecimal.ONE.negate());        
		        			
				int plazo = lstMensualidades.size();
		
				
				Map<Integer,BigDecimal> montosDeContadoSeguroAuto = obtenerCuotasDeContadoPorSeguro(polizaAutoFinanciada, seguroAuto, plazo, vencimientoRecibo1, vigenciaPolizaAuto);
				Map<Integer,BigDecimal> montosDeContadoSeguroVida = obtenerCuotasDeContadoPorSeguro(polizaVidaFinanciada, seguroVida, plazo, vencimientoRecibo1, vigenciaPolizaVida);
				
//				Map<Integer,BigDecimal> montosXAnualizadosSeguroVida = obtenerCuotasXFinanciamientoAnualizado();
	        		
				
	    		if (!polizaAutoFinanciada) { 
	    			montoNegativo = montoNegativo.add(montosDeContadoSeguroAuto.get(0));
	    		}
	    		if (!polizaVidaFinanciada) { 
	    			montoNegativo = montoNegativo.add(montosDeContadoSeguroVida.get(0));
	    		}
	    		
	    		montoNegativo = montoNegativo.add(new BigDecimal(comisionApertura));
	    		
	    		int i = 0;
	    		for (BigDecimal mensualidad : lstMensualidades) {
						    			
	    			if (i > 0) {
	    				BigDecimal factor = calcularFactorUltimoAnio(plazo, i);
	    				mensualidad = mensualidad.add(montosDeContadoSeguroAuto.get(i).multiply(factor));
	    				mensualidad = mensualidad.add(montosDeContadoSeguroVida.get(i).multiply(factor));
	    				lstMensualidades.set(i, mensualidad);
					}
	    			i++;
				}
		    	
	    		lstMensualidades.add(0, montoNegativo);
	    		
				double[] d = convertirColeccion(lstMensualidades);
				double tir = Irr.irr(d, -0.1d);
				double cat = Math.pow(1 + tir, MESES_POR_ANIO) - 1;
				return cat;
			} catch (Exception e) {
				e.printStackTrace();
				throw new FinanMadridException("error.general","Al calcular CAT mensual");
			}
		}
		
		
		
		private static Map<Integer,BigDecimal> obtenerCuotasDeContadoPorSeguro(boolean financiado, Double montoSeguro, Integer plazo, Date vencimientoRecibo1, Date vigenciaPoliza) throws FinanMadridException {
			
			vencimientoRecibo1 = DateUtils.round(vencimientoRecibo1, Calendar.DAY_OF_MONTH);
			vigenciaPoliza = DateUtils.round(vigenciaPoliza, Calendar.DAY_OF_MONTH);
			
			BigDecimal montoAnual = calcularMontoAnualSeguro(montoSeguro, vencimientoRecibo1, vigenciaPoliza);
			
			Map<Integer,BigDecimal> cuotasSeguros = new HashMap<Integer, BigDecimal>();
			for (int i = 0; i < plazo; i++) {
				cuotasSeguros.put(i, BigDecimal.ZERO);
				if (i%(MESES_POR_ANIO) == 0) {
					Date vencimientoRecibo =  DateUtils.addMonths(vencimientoRecibo1, i);				
					
					if (!financiado) {
						cuotasSeguros.put(i, montoAnual);
					} else if (vigenciaPoliza.before(vencimientoRecibo)) {
						cuotasSeguros.put(i, montoAnual);					
					}
				}
			}
	    	return cuotasSeguros;
		}
		
		
		/**
		 * Regresa la fecha de vigencia del seguro de vida o auto
		 * 
		 * @param plazo
		 * @param vencimientoRecibo1
		 * @param idTipoPoliza
		 * @return
		 */
		public static Date obtenerVigenciaSeguro(int plazo, Date vencimientoRecibo1, Long idTipoPoliza) {
			Date fechaInicio = DateUtils.addMonths(vencimientoRecibo1, -1);
			Date vigenciaPoliza = DateUtils.addMonths(fechaInicio, MESES_POR_ANIO);
			if (TIPO_POLIZA_MULTIANUAL.equals(idTipoPoliza)) {
				vigenciaPoliza = DateUtils.addMonths(vencimientoRecibo1, plazo);
			}	
			return vigenciaPoliza;
		}
		
		
		public static BigDecimal calcularMontoTotalSeguro(Double montoAnualSeguro, Date inicioPoliza, Date vigenciaPoliza) throws FinanMadridException {
			try {
				BigDecimal plazoSeguroMeses = new BigDecimal(FechaUtil.diferenciaMeses(inicioPoliza, vigenciaPoliza));
				BigDecimal plazoSeguro = plazoSeguroMeses.divide(new BigDecimal(MESES_POR_ANIO), 4, RoundingMode.HALF_EVEN);
				BigDecimal montoTotalAnual = new BigDecimal(montoAnualSeguro); 
				if (BigDecimal.ONE.compareTo(plazoSeguro) < 0) {
						montoTotalAnual = new BigDecimal(montoAnualSeguro).multiply(plazoSeguro);
				}
				return montoTotalAnual;	
			} catch (Exception e) {
				e.printStackTrace();
				throw new FinanMadridException("error.general","Al calcular monto anual del seguro");
			}
			
		}
		
		
		
		/**
		 * Regresa el monto anual del seguro de vida o auto
		 * 
		 * @param montoSeguro
		 * @param inicioPoliza
		 * @param vigenciaPoliza
		 * @return
		 * @throws FinanMadridException
		 */
		public static BigDecimal calcularMontoAnualSeguro(Double montoSeguro, Date inicioPoliza, Date vigenciaPoliza) throws FinanMadridException {
			try {
				BigDecimal plazoSeguroMeses = new BigDecimal(FechaUtil.diferenciaMeses(inicioPoliza, vigenciaPoliza));
				BigDecimal plazoSeguro = plazoSeguroMeses.divide(new BigDecimal(MESES_POR_ANIO), 4, RoundingMode.HALF_EVEN);
				BigDecimal montoAnual = new BigDecimal(0L);
				if(montoSeguro != null){
					montoAnual = new BigDecimal(montoSeguro);
				}
				else{
					montoAnual = new BigDecimal(0L);
				}
				 
				if (BigDecimal.ONE.compareTo(plazoSeguro) < 0) {
						montoAnual = new BigDecimal(montoSeguro).divide(plazoSeguro, 4, RoundingMode.HALF_EVEN);
				}
				return montoAnual;	
			} catch (Exception e) {
				e.printStackTrace();
				throw new FinanMadridException("error.general","Al calcular monto anual del seguro");
			}
		}
		
		/**
		 * 
		 * @param plazo
		 * @param mes
		 * @return
		 */
		private static BigDecimal calcularFactorUltimoAnio(int plazo, int mes) {
			
			BigDecimal factor = BigDecimal.ONE;
			if((plazo - mes) < MESES_POR_ANIO) {
				factor = new BigDecimal((plazo - mes)).divide(new BigDecimal(MESES_POR_ANIO), 4, RoundingMode.HALF_EVEN);
			}
			return factor;
		}
		
		/**
		 * 
		 * @param mensualidadList
		 * @return
		 */
		private static double[] convertirColeccion(List<BigDecimal> mensualidadList) {
			
			double[] mensualidadArray = new double[mensualidadList.size()];
			int i = 0;
			for (BigDecimal mensualidad : mensualidadList) {
				mensualidadArray[i++] = mensualidad.doubleValue();
			}
			return mensualidadArray;
		}

		
		public static double mkRedondeoCAT(double cat) {
			BigDecimal redondo = new BigDecimal(cat).multiply(new BigDecimal(100));
			return redondo.setScale(1, RoundingMode.HALF_UP).doubleValue();
		}

		
}


