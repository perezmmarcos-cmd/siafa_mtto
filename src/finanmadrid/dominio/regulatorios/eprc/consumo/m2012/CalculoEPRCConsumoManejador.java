package finanmadrid.dominio.regulatorios.eprc.consumo.m2012;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;

/**
 * 
 * 
 * @author AMARROQUIN
 *
 */
public class CalculoEPRCConsumoManejador extends SiafaManejador implements CalculoEPRCConsumoService {
	private static Log log = LogFactory.getLog(CalculoEPRCConsumoManejador.class);
	
	// Constanes Severidad de la perdida
	private static final int ATR_SP_LIM = 10;
	private static final double SP_MENOR_CUBIERTO = 0.6;
	private static final double SP_MENOR_EXPUESTO = 0.65;
	private static final double SP_MAYOR = 1.0;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.calculo.EPRCConsumoService#guardarCaculoReserva(double, double, double, java.lang.Long, double, double)
	 */
	@Override
	public CalculoEPRCConsumo calcularReserva(final Double saldoCapital, final Double saldoIntereses, final Double vbf, final Long atr, final Double veces, final Double volPago) throws FinanMadridException {
		log.debug("Guardando calculo de reservas cartera consumo...");
		try {
			CalculoEPRCConsumo calculoEPRCConsumo = new CalculoEPRCConsumo();
			
			Double pi = calcularPI(atr, veces, volPago);
			
			Double eiCubierto = obtenerEI(saldoCapital, saldoIntereses, vbf, atr, true);
			Double eiExpuesto = obtenerEI(saldoCapital, saldoIntereses, vbf, atr, false);
			
			Double spCubierto = obtenerSP(atr, true);
			Double spExpuesto = obtenerSP(atr, false);
			
			Double reservaCubierta = pi * (spCubierto * eiCubierto);
			Double reservaExpuesta = pi * (spExpuesto * eiExpuesto);
			
			Double reservasAdicionales = obtenerReservasAdicionales(saldoIntereses, atr);
			
			Double reservaTotal = reservaCubierta + reservaExpuesta + reservasAdicionales; 
			Double porcReserva  = reservaTotal / (saldoCapital + saldoIntereses);
			
			calculoEPRCConsumo.setEiCubierto(eiCubierto);
			calculoEPRCConsumo.setEiExpuesto(eiExpuesto);
			calculoEPRCConsumo.setPi(pi);
			calculoEPRCConsumo.setPorcReserva(porcReserva);
			calculoEPRCConsumo.setReservaCubierta(reservaCubierta);
			calculoEPRCConsumo.setReservaExpuesta(reservaExpuesta);
			calculoEPRCConsumo.setReservaTotal(reservaTotal);
			calculoEPRCConsumo.setSp(spCubierto);
			return calculoEPRCConsumo;
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","guardar calculo de reservas cartera consumo");
		}
	}
	
	
	private Double obtenerReservasAdicionales(final double saldoIntereses, final Long atr) throws FinanMadridException {
		log.debug("Calculando reservas adicionales...");
		try {
			Double monto = 0.0;
			if (atr >= 3) {
				monto = saldoIntereses;
			}
			return monto;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Calcular reservas adicionales ");
		}
	}
	
	private Double obtenerEI(final double saldoCapital, final double saldoIntereses, final double vbf, final Long atr, boolean cubierto) throws FinanMadridException {
		log.debug("Calculando exposicion al incumplimiento...");
		try {
			Double ei = 0.0;
			Double carteraTotal = (saldoCapital + saldoIntereses);
			if (atr >= 3) {
				ei = saldoCapital;
			} else {
				ei = carteraTotal;
			}
			
			if (cubierto) {
				if (ei > vbf) {
					ei = vbf;
				}				 	
			} else {
				ei = 0.0;
				if (carteraTotal > vbf) {
					ei = carteraTotal - vbf;
				}
			}
		
			return ei;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Calcular exposicion al incumplimiento");
		}
	}
	
	private Double obtenerSP(final Long atr, final boolean cubierto) throws FinanMadridException {
		log.debug("Calculando Probabilidad de Incumplimiento...");
		try {
			Double sp = SP_MAYOR;
			
			if (atr < ATR_SP_LIM) {
				if (cubierto) {
					sp =  SP_MENOR_CUBIERTO;
				} else {
					sp =  SP_MENOR_EXPUESTO;
				}
			}
			
			return sp;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","calcular Probabilidad de Incumplimiento");
		}
	}
	

	private Double calcularPI(final Long atr, final double veces, final double volPago) throws FinanMadridException {
		log.debug("Calculando Probabilidad de Incumplimiento...");
		try {
			
			Double pi = 1.0;
			if (Long.valueOf(4).compareTo(atr) > 0) {
				
				// Coeficiente B
				double b =  -0.5753;
				double facATR = 0.4056 * atr;
				double facVeces = 0.7923 * veces;
				double facVolPago = -4.1891 * volPago;				
				
				double facCreditoAutomotriz = 0.0 * 1; //Automotriz es igual a 1 default
				double facCreditoPersonal = 0.9962 * 0; //Personal es igual a 1 pero como el credito es automotriz default entonces 0
				
				Double sumFactores = b + facATR + facVeces + facVolPago + facCreditoAutomotriz + facCreditoPersonal;
				
				Double e = Math.exp(sumFactores * -1);
				
				pi = 1 / (1+e);
				
			}
			
			return pi;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","calcular Probabilidad de Incumplimiento");
		}
	}
	
	
	
	
}

