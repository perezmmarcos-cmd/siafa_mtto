package finanmadrid.dominio.regulatorios.eprc.consumo.m2017;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import hildebrando.framework.util.FechaUtil;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.criterion.Order;

import finanmadrid.beans.operaciones.OperaStsParams.EstatusCartera;
import finanmadrid.constantes.SiafaConstantes.TipoCartera;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.regulatorios.eprc.TabuladorEPRCService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.VwFechaPeriodoConta;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcBancoppelCiConsumo;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcBancoppelConsumo;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcCibcoConsumo;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcConsumo;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcIpanCiConsumo;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcIpanFnConsumo;

/**
 * 
 * 
 * @author AMARROQUIN
 *
 */
public class CalculoEPRCConsumoManejador extends SiafaManejador implements CalculoEPRCConsumoService {
	private static Log log = LogFactory.getLog(CalculoEPRCConsumoManejador.class);
	
	// Constanes Severidad de la perdida
	private static final int ATR_SP_LIM = 12;
	
	private static final double B0 = -2.0471;
	private static final double B1 = 1.0837;
	private static final double B2 = -0.7863;
	private static final double B3 = 0.5473;
	private static final double B4 = 0.0587;
	private static final double B5 = -0.606;
	private static final double B6 = -0.1559;
	
	private static final Integer RIESGO_ALTO = 1;
	private static final Integer RIESGO_MEDIO = 2;
	private static final Integer RIESGO_BAJO = 3;
		
	private TabuladorEPRCService tabuladorEPRCManejador;
	
	private static final double FACT_CUBIERTO_GARANTIAS = 0.9;
	private static final double FACT_EXPUESTO_GARANTIAS = 1.0;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.calculo.EPRCConsumoService#guardarCaculoReserva(double, double, double, java.lang.Long, double, double)
	 */
	@Override
	public CalculoEPRCConsumo calcularReserva(final Double saldoCredito, final Long tipoCartera, final Long estatusCartera, final Integer atr, final Double volPago, final Double ingresos, final Double montoPagarSics, final Integer meses, final Integer antiguedad, final Boolean consultadoEnSics, final Double vbf, final String numRug, final Long idOper, final Long etapa, final Double tasaInteres, String fechaVencimiento, VwFechaPeriodoConta periodo, final Integer diasAtraso, final String informacionSic) throws FinanMadridException {
		log.debug("Guardando calculo de reservas cartera consumo...");
		try {
			
			//Amortizaciones amortizacion = (Amortizaciones) findByProperty("id.operaciones.idOper = ?", idOper, Amortizaciones.class);
			//List<Amortizaciones> amortizacion = (List<Amortizaciones>) findByProperty("id.operaciones.idOper", idOper, Amortizaciones.class, Order.desc("fechaFin"));//("id.operaciones.idOper = ?", idOper, Amortizaciones.class);
			
			//TODO Obtener fecha fin del periodo
			//CatPeriodosContables periodoContable = (CatPeriodosContables) findByWhere("abierto = 'S'", CatPeriodosContables.class);
			
			if(idOper.equals(47388L)) {
				System.out.println("DEBUGGEANDO");
			}
			
			CalculoEPRCConsumo calculoEPRCConsumo = new CalculoEPRCConsumo();
			
			Double endeudamiento = null;
			if (montoPagarSics != null && ingresos != null && ingresos > 0) {
				endeudamiento = montoPagarSics/ingresos;
			}
			
			List<FmatfTEprcConsumo> lstConsumo = new ArrayList<FmatfTEprcConsumo>();
			List<FmatfTEprcConsumo> lstSics = new ArrayList<FmatfTEprcConsumo>();
			lstConsumo = (List<FmatfTEprcConsumo>) findByProperties(FmatfTEprcConsumo.class, "idOper = ? and idPeriodo between ? - 14L and ? order by idPeriodo desc ", idOper, periodo.getIdPeriodo(), periodo.getIdPeriodo()); 

			/** Cuando Informacion SIC es "SI" **/
			int nivelRiesgo = obtenerNivelRiesgo(endeudamiento, antiguedad, consultadoEnSics);
			int m = validarMeses(atr, meses);

			//TODO Asignación de Nivel de riesgo Nueva Versión
			/** Cuando Informacion SIC es "NO" **/
			if(informacionSic != null) {
				if(informacionSic.equals("NO")) {
					nivelRiesgo = RIESGO_ALTO;
					if(atr == 0) {
						m = 10;
					}else {
						m = 0;
					}
				}
			} else {
				if(!(antiguedad != null && meses != null && montoPagarSics != null) && atr == 0) {
					nivelRiesgo = RIESGO_MEDIO;
					m = 13;					
				}else if(!(antiguedad != null && meses != null && montoPagarSics != null) && atr != 0) {
					nivelRiesgo = RIESGO_MEDIO;
					m = 0;
				}

			}

			asignarNivelRiesgo(nivelRiesgo, calculoEPRCConsumo);
			
			/** VERSION ANTIGUA			
			//TODO Reajustar cuando hay datos sin informacion
			if((meses == null || meses == -1) && (antiguedad == null || antiguedad == -1) && (montoPagarSics == null || montoPagarSics == -1)){
				nivelRiesgo = RIESGO_MEDIO;
				asignarNivelRiesgo(nivelRiesgo, calculoEPRCConsumo);
				
				if(lstConsumo.isEmpty()){
					m = 13;
				}else{
					for (FmatfTEprcConsumo fmatfTEprcConsumo : lstConsumo) {
						
						if(atr > 0){
							m = 0;
						}else if(fmatfTEprcConsumo.getAtr() > 0){
							m = (int) (periodo.getIdPeriodo() - fmatfTEprcConsumo.getIdPeriodo());
							break;
						}else{
							m = 13;
						}
					}
				}
				
			}else if ((meses == null || meses == -1) && antiguedad != null && montoPagarSics != null){
				nivelRiesgo = RIESGO_ALTO;
				asignarNivelRiesgo(nivelRiesgo, calculoEPRCConsumo);
				m = 10;
				if(atr > 0){
					m = 0;
				}
			}else if ((meses == null || meses == -1) && antiguedad != null && (montoPagarSics == null || montoPagarSics == -1)){
				nivelRiesgo = RIESGO_ALTO;
				asignarNivelRiesgo(nivelRiesgo, calculoEPRCConsumo);
				m = 10;
				if(atr > 0){
					m = 0;
				}
			}else if (meses != null && (antiguedad == null || antiguedad == -1) && (montoPagarSics == null || montoPagarSics == -1)){
				nivelRiesgo = RIESGO_ALTO;
				asignarNivelRiesgo(nivelRiesgo, calculoEPRCConsumo);
				m = 10;
				if(atr > 0){
					m = 0;
				}
			}else if (meses != null && (antiguedad == null || antiguedad == -1) && montoPagarSics != null){
				nivelRiesgo = RIESGO_ALTO;
				asignarNivelRiesgo(nivelRiesgo, calculoEPRCConsumo);
				m = 10;
				if(atr > 0){
					m = 0;
				}
			}else{
				m = meses;
				asignarNivelRiesgo(nivelRiesgo, calculoEPRCConsumo);
			}

			**/
			
			calculoEPRCConsumo.setMeses(m);
			Double z = calcularZ(atr, volPago, nivelRiesgo, m);			

			
			//TODO  Calcular Etapa Actual y Anterior
			FmatfTEprcConsumo eprcCon = (FmatfTEprcConsumo) findUniqueByProperties(FmatfTEprcConsumo.class, "idOper = ? and idPeriodo = ? - 1L", idOper, periodo.getIdPeriodo());
			if(eprcCon != null){
				if(eprcCon.getEtapaActual() != null && eprcCon.getEtapaAnterior() != null){

					if(atr >= 0 && atr < 2){
							
						if(atr == 1 && (eprcCon.getEtapaActual() == 2 || eprcCon.getEtapaActual() == 3)){
							if(eprcCon.getEtapaActual() == 2){
								calculoEPRCConsumo.setEtapaActual(2);
							}else{
								calculoEPRCConsumo.setEtapaActual(3);
							}
						}else{
							calculoEPRCConsumo.setEtapaActual(1);
						}
							
					}else if(atr >= 2 && atr < 4){
						calculoEPRCConsumo.setEtapaActual(2);
					}else if(atr > 3){
						calculoEPRCConsumo.setEtapaActual(3);
					}

					if(diasAtraso >= 90){
						calculoEPRCConsumo.setEtapaActual(3);
					}
					
					calculoEPRCConsumo.setEtapaAnterior(eprcCon.getEtapaActual()); //Se asigna la etapa actual de periodo pasado a la etapa anterior del periodo actual
						
				}else{
						
					if(atr >= 0 && atr < 2){
						calculoEPRCConsumo.setEtapaActual(1);
					}else if(atr >= 2 && atr < 4){
						calculoEPRCConsumo.setEtapaActual(2);
					}else if(atr > 3){
						calculoEPRCConsumo.setEtapaActual(3);
					}					
						
					calculoEPRCConsumo.setEtapaAnterior(0);
				}
			}else{
				calculoEPRCConsumo.setEtapaActual(1);				
				calculoEPRCConsumo.setEtapaAnterior(0);
			}				
			
//			FmatfTEprcConsumo eprcCon = (FmatfTEprcConsumo) findUniqueByProperties(FmatfTEprcConsumo.class, "idOper = ? and idPeriodo = ? - 1L", idOper, periodo.getIdPeriodo());
//			if(eprcCon != null){
//				if(eprcCon.getEtapaActual() != null && eprcCon.getEtapaAnterior() != null){
//
//					if(atr >= 0 && atr < 2){
//						
//						if(atr == 1 && (eprcCon.getEtapaAnterior() == 2 || eprcCon.getEtapaAnterior() == 3)){
//							if(eprcCon.getEtapaAnterior() == 2){
//								calculoEPRCConsumo.setEtapaActual(2);
//							}else{
//								calculoEPRCConsumo.setEtapaActual(3);
//							}
//						}else{
//							calculoEPRCConsumo.setEtapaActual(1);
//						}
//						
//					}else if(atr >= 2 && atr < 4){
//						calculoEPRCConsumo.setEtapaActual(2);
//					}else if(atr > 3){
//						calculoEPRCConsumo.setEtapaActual(3);
//					}
//					
//					calculoEPRCConsumo.setEtapaAnterior(eprcCon.getEtapaActual()); //Se asigna la etapa actual de periodo pasado a la etapa anterior del periodo actual
//					
//				}else{
//					
//					if(atr >= 0 && atr < 2){
//						calculoEPRCConsumo.setEtapaActual(1);
//					}else if(atr >= 2 && atr < 4){
//						calculoEPRCConsumo.setEtapaActual(2);
//					}else if(atr > 3){
//						calculoEPRCConsumo.setEtapaActual(3);
//					}					
//					
//					calculoEPRCConsumo.setEtapaAnterior(0);
//				}
//			}else{
//				calculoEPRCConsumo.setEtapaActual(1);				
//				calculoEPRCConsumo.setEtapaAnterior(0);
//			}
			
			
			
			Double piCalculado = calcularPI(z);
			
			Double pi = null;
			if(calculoEPRCConsumo.getEtapaActual().equals(3) || atr > 3 || diasAtraso >= 90){
				pi = 1.0;
			}	
			else{
				pi = piCalculado;
			}
//			if (Integer.valueOf(4).compareTo(atr) > 0 && EstatusCartera.VIGENTE.getId().equals(estatusCartera)) {
//				pi = piCalculado;
//			}
			
			Double coberturaGarantia = 0.0;
			if (StringUtils.isNotBlank(numRug)) {
				coberturaGarantia = caclcularIndiceCoberturaPorGarantia(vbf,saldoCredito);
			}
			calculoEPRCConsumo.setCoberturaGarantia(coberturaGarantia);
			
			if (Double.valueOf(1.0).compareTo(coberturaGarantia) < 0) {
				coberturaGarantia = 1.0;
			}
			
			Double ei = saldoCredito;
			Double eiCubierto = coberturaGarantia * ei;
			Double eiExpuesto = (1 - coberturaGarantia) * ei;
			
			
			Integer spInt = obtenerSP(atr, true);
			Double sp = spInt.doubleValue()/100;
			Double spExpuesto = sp;
			Double spCubierto = sp; 
			
			if (atr <= ATR_SP_LIM) {
				spExpuesto = FACT_EXPUESTO_GARANTIAS * sp;
				spCubierto = FACT_CUBIERTO_GARANTIAS * sp; 
			}
			
			// Calcular PI para mujeres - Vigente sin Impagados
			// Multiplicar por 0.96 para estos casos
			if(atr == 0){
				Long contrato = null;
				contrato = tabuladorEPRCManejador.evaluarMujeres(idOper);
				if(contrato != 0L && atr == 0){
					pi = pi*0.96;
				}
				/*else if (idOper.equals(41635L)){
					pi = pi*0.96;
				}*/

			}
			
			
			Double reservaCubierta = 0.0;
			Double reservaExpuesta = 0.0;
			Double reservaTotal = 0.0; 
			Double porcReserva  = 0.0;
			Double spAjustada = 0.0;
			Double recuperacion = 0.0;
			recuperacion = eiCubierto * (1 - spCubierto)  + (eiExpuesto * (1 - spExpuesto));
			//TODO Aplicar calculo de reservas consumo para la etapa 2
			//if(etapa.equals(2L)){
			if(calculoEPRCConsumo.getEtapaActual().equals(2)){			
				//System.out.println("PROGRAMAR A LO BESTIA");
				Double reservaVidaCompleta_1_0 = 0.0;
				Double reservaVidaCompleta_1_1 = 0.0;
				Double reservaVidaCompleta_1_2 = 0.0;
				Double reservaVidaCompleta_2_0 = 0.0;
				Double reservaVidaCompleta_2_1 = 0.0;
				Double reservaVidaCompleta_3_0 = 0.0;
				Double reservaVidaCompleta_3_1 = 0.0;
				Double reservaVidaCompleta_3_2 = 0.0;
				Double reservaVidaCompleta = 0.0;
				Double n = 0.0;
				Double pagoTeoricoAnual = 0.0;

				// n = (Fecha Vencimiento - Fecha Reporte)/365.25 (No puede ser menor a 1)
				fechaVencimiento = fechaVencimiento.substring(0, 10);
				Date fechaFinPeriodo = periodo.getFechaFin();
				Date fechaFin = new SimpleDateFormat("yyyy-MM-dd").parse(fechaVencimiento);
				//Date fechaFinPeriodo = new SimpleDateFormat("dd/MM/yyyy").parse(fechaFinP);
				n = FechaUtil.diferenciaDias(fechaFin, fechaFinPeriodo)/365.25;
				
				if(n < 1.0){
					n = 1.0;
				}
				
				pagoTeoricoAnual = ei * (1 + tasaInteres/100) * ((1 - Math.pow((1 + tasaInteres/100), -1))/(1 - Math.pow((1 + tasaInteres/100), -n)));
								
				spAjustada = 1 - (recuperacion/ei);
				spAjustada = spAjustada * 100;
				
				
				reservaVidaCompleta_1_1 = (pi*spAjustada*ei)/(100 + tasaInteres);
				reservaVidaCompleta_1_2 = (1 - Math.pow(1 - pi, n))/ pi;
				reservaVidaCompleta_1_0 = reservaVidaCompleta_1_1 * reservaVidaCompleta_1_2;

				reservaVidaCompleta_2_1 = (pi * spAjustada/100 * pagoTeoricoAnual)/(tasaInteres/100 * (1 + tasaInteres/100));
				reservaVidaCompleta_2_0 = reservaVidaCompleta_2_1 * reservaVidaCompleta_1_2;
				
				reservaVidaCompleta_3_1 = (pi * spAjustada/100 * pagoTeoricoAnual)/(tasaInteres/100 * (tasaInteres/100 + pi));
				reservaVidaCompleta_3_2 = 1 - Math.pow(((1 - pi)/(1 + tasaInteres/100)), n);
				reservaVidaCompleta_3_0 = reservaVidaCompleta_3_1 * reservaVidaCompleta_3_2;
				
				reservaVidaCompleta = reservaVidaCompleta_1_0 - reservaVidaCompleta_2_0 + reservaVidaCompleta_3_0;
				
				reservaCubierta = (pi) * (spCubierto * eiCubierto);
				reservaExpuesta = (pi) * (spExpuesto * eiExpuesto);
				
				reservaTotal = reservaCubierta + reservaExpuesta; 

//				if(reservaVidaCompleta > reservaTotal && reservaExpuesta.equals(0)){
//					//System.out.println("RESERVA MAYOR: "+reservaVidaCompleta);
//					reservaCubierta = reservaVidaCompleta;
//				}
//				System.out.println("Contrato: "+idOper+" Reserva Normal: "+reservaTotal+" - Reserva Etapa 2: "+reservaVidaCompleta);

				reservaTotal = Math.max(reservaTotal, reservaVidaCompleta);


				
			}else{
				reservaCubierta = pi * (spCubierto * eiCubierto);
				reservaExpuesta = pi * (spExpuesto * eiExpuesto);
				
				reservaTotal = reservaCubierta + reservaExpuesta; 
				
			}
			
			if(reservaTotal.equals(0.0) && saldoCredito.equals(0.0)){
				porcReserva = 0.0;
			}else{
				porcReserva  = reservaTotal / saldoCredito;	
			}
				
			
			//Double reservaCubierta = pi * (spCubierto * eiCubierto);
			//Double reservaExpuesta = pi * (spExpuesto * eiExpuesto);
			
			//Double reservaTotal = reservaCubierta + reservaExpuesta; 
			//Double porcReserva  = reservaTotal / saldoCredito;

			
			calculoEPRCConsumo.setZ(z);
			calculoEPRCConsumo.setPiCalculada(piCalculado);
			calculoEPRCConsumo.setPi(pi);
			
			calculoEPRCConsumo.setCoberturaGarantia(coberturaGarantia);
			calculoEPRCConsumo.setSp(sp);
			calculoEPRCConsumo.setSpExpuesto(spExpuesto);
			calculoEPRCConsumo.setSpCubierto(spCubierto);
			
			calculoEPRCConsumo.setEi(ei);
			calculoEPRCConsumo.setEiCubierto(eiCubierto);
			calculoEPRCConsumo.setEiExpuesto(eiExpuesto);
			
			calculoEPRCConsumo.setReservaCubierta(reservaCubierta);
			calculoEPRCConsumo.setReservaExpuesta(reservaExpuesta);
			calculoEPRCConsumo.setReservaTotal(reservaTotal);
			calculoEPRCConsumo.setPorcReserva(porcReserva);	
			
			return calculoEPRCConsumo;
				
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","guardar calculo de reservas cartera consumo");
		}
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.calculo.EPRCConsumoService#guardarCaculoReserva(double, double, double, java.lang.Long, double, double)
	 */
	@Override
	public CalculoEPRCConsumo calcularReservaBc(final Double saldoCredito, final Long tipoCartera, final Long estatusCartera, final Integer atr, final Double volPago, final Double ingresos, final Double montoPagarSics, final Integer meses, final Integer antiguedad, final Boolean consultadoEnSics, final Double vbf, final String numRug, final Long idOper, final Long etapa, final Double tasaInteres, String fechaVencimiento, VwFechaPeriodoConta periodo, final Integer diasAtraso, final String informacionSic) throws FinanMadridException {
		log.debug("Guardando calculo de reservas cartera consumo...");
		try {
			
			//Amortizaciones amortizacion = (Amortizaciones) findByProperty("id.operaciones.idOper = ?", idOper, Amortizaciones.class);
			//List<Amortizaciones> amortizacion = (List<Amortizaciones>) findByProperty("id.operaciones.idOper", idOper, Amortizaciones.class, Order.desc("fechaFin"));//("id.operaciones.idOper = ?", idOper, Amortizaciones.class);
			
			//TODO Obtener fecha fin del periodo
			//CatPeriodosContables periodoContable = (CatPeriodosContables) findByWhere("abierto = 'S'", CatPeriodosContables.class);
			
			if(idOper.equals(47388L)) {
				System.out.println("DEBUGGEANDO");
			}
			
			CalculoEPRCConsumo calculoEPRCConsumo = new CalculoEPRCConsumo();
			
			Double endeudamiento = null;
			if (montoPagarSics != null && ingresos != null && ingresos > 0) {
				endeudamiento = montoPagarSics/ingresos;
			}
			
			List<FmatfTEprcIpanCiConsumo> lstConsumo = new ArrayList<FmatfTEprcIpanCiConsumo>();
			List<FmatfTEprcIpanCiConsumo> lstSics = new ArrayList<FmatfTEprcIpanCiConsumo>();
			lstConsumo = (List<FmatfTEprcIpanCiConsumo>) findByProperties(FmatfTEprcIpanCiConsumo.class, "idOper = ? and idPeriodo between ? - 14L and ? order by idPeriodo desc ", idOper, periodo.getIdPeriodo(), periodo.getIdPeriodo()); 

			/** Cuando Informacion SIC es "SI" **/
			int nivelRiesgo = obtenerNivelRiesgo(endeudamiento, antiguedad, consultadoEnSics);
			int m = validarMeses(atr, meses);

			//TODO Asignación de Nivel de riesgo Nueva Versión
			/** Cuando Informacion SIC es "NO" **/
			if(informacionSic != null) {
				if(informacionSic.equals("NO")) {
					nivelRiesgo = RIESGO_ALTO;
					if(atr == 0) {
						m = 10;
					}else {
						m = 0;
					}
				}
			} else {
				if(!(antiguedad != null && meses != null && montoPagarSics != null) && atr == 0) {
					nivelRiesgo = RIESGO_MEDIO;
					m = 13;					
				}else if(!(antiguedad != null && meses != null && montoPagarSics != null) && atr != 0) {
					nivelRiesgo = RIESGO_MEDIO;
					m = 0;
				}

			}

			asignarNivelRiesgo(nivelRiesgo, calculoEPRCConsumo);
		
			calculoEPRCConsumo.setMeses(m);
			Double z = calcularZ(atr, volPago, nivelRiesgo, m);			

			
			//TODO  Calcular Etapa Actual y Anterior
			FmatfTEprcIpanCiConsumo eprcCon = (FmatfTEprcIpanCiConsumo) findUniqueByProperties(FmatfTEprcIpanCiConsumo.class, "idOper = ? and idPeriodo = ? - 1L", idOper, periodo.getIdPeriodo());
			if(eprcCon != null){
				if(eprcCon.getEtapaActual() != null && eprcCon.getEtapaAnterior() != null){

					if(atr >= 0 && atr < 2){
							
						if(atr == 1 && (eprcCon.getEtapaActual() == 2 || eprcCon.getEtapaActual() == 3)){
							if(eprcCon.getEtapaActual() == 2){
								calculoEPRCConsumo.setEtapaActual(2);
							}else{
								calculoEPRCConsumo.setEtapaActual(3);
							}
						}else{
							calculoEPRCConsumo.setEtapaActual(1);
						}
							
					}else if(atr >= 2 && atr < 4){
						calculoEPRCConsumo.setEtapaActual(2);
					}else if(atr > 3){
						calculoEPRCConsumo.setEtapaActual(3);
					}

					if(diasAtraso >= 90){
						calculoEPRCConsumo.setEtapaActual(3);
					}
					
					calculoEPRCConsumo.setEtapaAnterior(eprcCon.getEtapaActual()); //Se asigna la etapa actual de periodo pasado a la etapa anterior del periodo actual
						
				}else{
						
					if(atr >= 0 && atr < 2){
						calculoEPRCConsumo.setEtapaActual(1);
					}else if(atr >= 2 && atr < 4){
						calculoEPRCConsumo.setEtapaActual(2);
					}else if(atr > 3){
						calculoEPRCConsumo.setEtapaActual(3);
					}					
						
					calculoEPRCConsumo.setEtapaAnterior(0);
				}
			}else{
				calculoEPRCConsumo.setEtapaActual(1);				
				calculoEPRCConsumo.setEtapaAnterior(0);
			}				
			
			if(idOper.equals(49207L)) {
				System.out.println("DEBUGGEANDO");
			}
			
			Double piCalculado = calcularPI(z);
			
			Double pi = null;
			if(calculoEPRCConsumo.getEtapaActual().equals(3) || atr > 3 || diasAtraso >= 90){
				pi = 1.0;
			}	
			else{
				pi = piCalculado;
			}
//			if (Integer.valueOf(4).compareTo(atr) > 0 && EstatusCartera.VIGENTE.getId().equals(estatusCartera)) {
//				pi = piCalculado;
//			}
			
			Double coberturaGarantia = 0.0;
			if (StringUtils.isNotBlank(numRug)) {
				coberturaGarantia = caclcularIndiceCoberturaPorGarantia(vbf,saldoCredito);
			}
			calculoEPRCConsumo.setCoberturaGarantia(coberturaGarantia);
			
			if (Double.valueOf(1.0).compareTo(coberturaGarantia) < 0) {
				coberturaGarantia = 1.0;
			}
			
			Double ei = saldoCredito;
			Double eiCubierto = coberturaGarantia * ei;
			Double eiExpuesto = (1 - coberturaGarantia) * ei;
			
			
			Integer spInt = obtenerSP(atr, true);
			Double sp = spInt.doubleValue()/100;
			Double spExpuesto = sp;
			Double spCubierto = sp; 
			
			if (atr <= ATR_SP_LIM) {
				spExpuesto = FACT_EXPUESTO_GARANTIAS * sp;
				spCubierto = FACT_CUBIERTO_GARANTIAS * sp; 
			}
			
			// Calcular PI para mujeres - Vigente sin Impagados
			// Multiplicar por 0.96 para estos casos
			if(atr == 0){
				Long contrato = null;
				contrato = tabuladorEPRCManejador.evaluarMujeres(idOper);
				if(contrato != 0L && atr == 0){
					pi = pi*0.96;
				}
				/*else if (idOper.equals(41635L)){
					pi = pi*0.96;
				}*/

			}
			
			
			Double reservaCubierta = 0.0;
			Double reservaExpuesta = 0.0;
			Double reservaTotal = 0.0; 
			Double porcReserva  = 0.0;
			Double spAjustada = 0.0;
			Double recuperacion = 0.0;
			recuperacion = eiCubierto * (1 - spCubierto)  + (eiExpuesto * (1 - spExpuesto));
			//TODO Aplicar c�lculo de reservas consumo para la etapa 2
			//if(etapa.equals(2L)){
			if(calculoEPRCConsumo.getEtapaActual().equals(2)){			
				//System.out.println("PROGRAMAR A LO BESTIA");
				Double reservaVidaCompleta_1_0 = 0.0;
				Double reservaVidaCompleta_1_1 = 0.0;
				Double reservaVidaCompleta_1_2 = 0.0;
				Double reservaVidaCompleta_2_0 = 0.0;
				Double reservaVidaCompleta_2_1 = 0.0;
				Double reservaVidaCompleta_3_0 = 0.0;
				Double reservaVidaCompleta_3_1 = 0.0;
				Double reservaVidaCompleta_3_2 = 0.0;
				Double reservaVidaCompleta = 0.0;
				Double n = 0.0;
				Double pagoTeoricoAnual = 0.0;

				// n = (Fecha Vencimiento - Fecha Reporte)/365.25 (No puede ser menor a 1)
				fechaVencimiento = fechaVencimiento.substring(0, 10);
				Date fechaFinPeriodo = periodo.getFechaFin();
				Date fechaFin = new SimpleDateFormat("yyyy-MM-dd").parse(fechaVencimiento);
				//Date fechaFinPeriodo = new SimpleDateFormat("dd/MM/yyyy").parse(fechaFinP);
				n = FechaUtil.diferenciaDias(fechaFin, fechaFinPeriodo)/365.25;
				
				if(n < 1.0){
					n = 1.0;
				}
				
				pagoTeoricoAnual = ei * (1 + tasaInteres/100) * ((1 - Math.pow((1 + tasaInteres/100), -1))/(1 - Math.pow((1 + tasaInteres/100), -n)));
								
				spAjustada = 1 - (recuperacion/ei);
				spAjustada = spAjustada * 100;
				
				
				reservaVidaCompleta_1_1 = (pi*spAjustada*ei)/(100 + tasaInteres);
				reservaVidaCompleta_1_2 = (1 - Math.pow(1 - pi, n))/ pi;
				reservaVidaCompleta_1_0 = reservaVidaCompleta_1_1 * reservaVidaCompleta_1_2;

				reservaVidaCompleta_2_1 = (pi * spAjustada/100 * pagoTeoricoAnual)/(tasaInteres/100 * (1 + tasaInteres/100));
				reservaVidaCompleta_2_0 = reservaVidaCompleta_2_1 * reservaVidaCompleta_1_2;
				
				reservaVidaCompleta_3_1 = (pi * spAjustada/100 * pagoTeoricoAnual)/(tasaInteres/100 * (tasaInteres/100 + pi));
				reservaVidaCompleta_3_2 = 1 - Math.pow(((1 - pi)/(1 + tasaInteres/100)), n);
				reservaVidaCompleta_3_0 = reservaVidaCompleta_3_1 * reservaVidaCompleta_3_2;
				
				reservaVidaCompleta = reservaVidaCompleta_1_0 - reservaVidaCompleta_2_0 + reservaVidaCompleta_3_0;
				
				reservaCubierta = (pi) * (spCubierto * eiCubierto);
				reservaExpuesta = (pi) * (spExpuesto * eiExpuesto);
				
				reservaTotal = reservaCubierta + reservaExpuesta; 

//				if(reservaVidaCompleta > reservaTotal && reservaExpuesta.equals(0)){
//					//System.out.println("RESERVA MAYOR: "+reservaVidaCompleta);
//					reservaCubierta = reservaVidaCompleta;
//				}
//				System.out.println("Contrato: "+idOper+" Reserva Normal: "+reservaTotal+" - Reserva Etapa 2: "+reservaVidaCompleta);

				reservaTotal = Math.max(reservaTotal, reservaVidaCompleta);


				
			}else{
				reservaCubierta = pi * (spCubierto * eiCubierto);
				reservaExpuesta = pi * (spExpuesto * eiExpuesto);
				
				reservaTotal = reservaCubierta + reservaExpuesta; 
				
			}
			
			if(reservaTotal.equals(0.0) && saldoCredito.equals(0.0)){
				porcReserva = 0.0;
			}else{
				porcReserva  = reservaTotal / saldoCredito;	
			}
				
			
			//Double reservaCubierta = pi * (spCubierto * eiCubierto);
			//Double reservaExpuesta = pi * (spExpuesto * eiExpuesto);
			
			//Double reservaTotal = reservaCubierta + reservaExpuesta; 
			//Double porcReserva  = reservaTotal / saldoCredito;

			
			calculoEPRCConsumo.setZ(z);
			calculoEPRCConsumo.setPiCalculada(piCalculado);
			calculoEPRCConsumo.setPi(pi);
			
			calculoEPRCConsumo.setCoberturaGarantia(coberturaGarantia);
			calculoEPRCConsumo.setSp(sp);
			calculoEPRCConsumo.setSpExpuesto(spExpuesto);
			calculoEPRCConsumo.setSpCubierto(spCubierto);
			
			calculoEPRCConsumo.setEi(ei);
			calculoEPRCConsumo.setEiCubierto(eiCubierto);
			calculoEPRCConsumo.setEiExpuesto(eiExpuesto);
			
			calculoEPRCConsumo.setReservaCubierta(reservaCubierta);
			calculoEPRCConsumo.setReservaExpuesta(reservaExpuesta);
			calculoEPRCConsumo.setReservaTotal(reservaTotal);
			calculoEPRCConsumo.setPorcReserva(porcReserva);	
			
			return calculoEPRCConsumo;
				
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","guardar calculo de reservas cartera consumo");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.calculo.EPRCConsumoService#guardarCaculoReserva(double, double, double, java.lang.Long, double, double)
	 */
	@Override
	public CalculoEPRCConsumo calcularReservaPp(final Double saldoCredito, final Long tipoCartera, final Long estatusCartera, final Integer atr, final Double volPago, final Double ingresos, final Double montoPagarSics, final Integer meses, final Integer antiguedad, final Boolean consultadoEnSics, final Double vbf, final String numRug, final Long idOper, final Long etapa, final Double tasaInteres, String fechaVencimiento, VwFechaPeriodoConta periodo, final Integer diasAtraso, final String informacionSic) throws FinanMadridException {
		log.debug("Guardando calculo de reservas cartera consumo...");
		try {
			
			//Amortizaciones amortizacion = (Amortizaciones) findByProperty("id.operaciones.idOper = ?", idOper, Amortizaciones.class);
			//List<Amortizaciones> amortizacion = (List<Amortizaciones>) findByProperty("id.operaciones.idOper", idOper, Amortizaciones.class, Order.desc("fechaFin"));//("id.operaciones.idOper = ?", idOper, Amortizaciones.class);
			
			//TODO Obtener fecha fin del periodo
			//CatPeriodosContables periodoContable = (CatPeriodosContables) findByWhere("abierto = 'S'", CatPeriodosContables.class);
			
			if(idOper.equals(47388L)) {
				System.out.println("DEBUGGEANDO");
			}
			
			CalculoEPRCConsumo calculoEPRCConsumo = new CalculoEPRCConsumo();
			
			Double endeudamiento = null;
			if (montoPagarSics != null && ingresos != null && ingresos > 0) {
				endeudamiento = montoPagarSics/ingresos;
			}
			
			List<FmatfTEprcBancoppelConsumo> lstConsumo = new ArrayList<FmatfTEprcBancoppelConsumo>();
			List<FmatfTEprcBancoppelConsumo> lstSics = new ArrayList<FmatfTEprcBancoppelConsumo>();
			lstConsumo = (List<FmatfTEprcBancoppelConsumo>) findByProperties(FmatfTEprcBancoppelConsumo.class, "idOper = ? and idPeriodo between ? - 14L and ? order by idPeriodo desc ", idOper, periodo.getIdPeriodo(), periodo.getIdPeriodo()); 

			/** Cuando Informacion SIC es "SI" **/
			int nivelRiesgo = obtenerNivelRiesgo(endeudamiento, antiguedad, consultadoEnSics);
			int m = validarMeses(atr, meses);

			//TODO Asignación de Nivel de riesgo Nueva Versión
			/** Cuando Informacion SIC es "NO" **/
			if(informacionSic != null) {
				if(informacionSic.equals("NO")) {
					nivelRiesgo = RIESGO_ALTO;
					if(atr == 0) {
						m = 10;
					}else {
						m = 0;
					}
				}
			} else {
				if(!(antiguedad != null && meses != null && montoPagarSics != null) && atr == 0) {
					nivelRiesgo = RIESGO_MEDIO;
					m = 13;					
				}else if(!(antiguedad != null && meses != null && montoPagarSics != null) && atr != 0) {
					nivelRiesgo = RIESGO_MEDIO;
					m = 0;
				}

			}

			asignarNivelRiesgo(nivelRiesgo, calculoEPRCConsumo);
		
			calculoEPRCConsumo.setMeses(m);
			Double z = calcularZ(atr, volPago, nivelRiesgo, m);			

			
			//TODO  Calcular Etapa Actual y Anterior
			FmatfTEprcBancoppelConsumo eprcCon = (FmatfTEprcBancoppelConsumo) findUniqueByProperties(FmatfTEprcBancoppelConsumo.class, "idOper = ? and idPeriodo = ? - 1L", idOper, periodo.getIdPeriodo());
			if(eprcCon != null){
				if(eprcCon.getEtapaActual() != null && eprcCon.getEtapaAnterior() != null){

					if(atr >= 0 && atr < 2){
							
						if(atr == 1 && (eprcCon.getEtapaActual() == 2 || eprcCon.getEtapaActual() == 3)){
							if(eprcCon.getEtapaActual() == 2){
								calculoEPRCConsumo.setEtapaActual(2);
							}else{
								calculoEPRCConsumo.setEtapaActual(3);
							}
						}else{
							calculoEPRCConsumo.setEtapaActual(1);
						}
							
					}else if(atr >= 2 && atr < 4){
						calculoEPRCConsumo.setEtapaActual(2);
					}else if(atr > 3){
						calculoEPRCConsumo.setEtapaActual(3);
					}

					if(diasAtraso >= 90){
						calculoEPRCConsumo.setEtapaActual(3);
					}
					
					calculoEPRCConsumo.setEtapaAnterior(eprcCon.getEtapaActual()); //Se asigna la etapa actual de periodo pasado a la etapa anterior del periodo actual
						
				}else{
						
					if(atr >= 0 && atr < 2){
						calculoEPRCConsumo.setEtapaActual(1);
					}else if(atr >= 2 && atr < 4){
						calculoEPRCConsumo.setEtapaActual(2);
					}else if(atr > 3){
						calculoEPRCConsumo.setEtapaActual(3);
					}					
						
					calculoEPRCConsumo.setEtapaAnterior(0);
				}
			}else{
				calculoEPRCConsumo.setEtapaActual(1);				
				calculoEPRCConsumo.setEtapaAnterior(0);
			}				
			
			if(idOper.equals(49207L)) {
				System.out.println("DEBUGGEANDO");
			}
			
			Double piCalculado = calcularPI(z);
			
			Double pi = null;
			if(calculoEPRCConsumo.getEtapaActual().equals(3) || atr > 3 || diasAtraso >= 90){
				pi = 1.0;
			}	
			else{
				pi = piCalculado;
			}
//			if (Integer.valueOf(4).compareTo(atr) > 0 && EstatusCartera.VIGENTE.getId().equals(estatusCartera)) {
//				pi = piCalculado;
//			}
			
			Double coberturaGarantia = 0.0;
			if (StringUtils.isNotBlank(numRug)) {
				coberturaGarantia = caclcularIndiceCoberturaPorGarantia(vbf,saldoCredito);
			}
			calculoEPRCConsumo.setCoberturaGarantia(coberturaGarantia);
			
			if (Double.valueOf(1.0).compareTo(coberturaGarantia) < 0) {
				coberturaGarantia = 1.0;
			}
			
			Double ei = saldoCredito;
			Double eiCubierto = coberturaGarantia * ei;
			Double eiExpuesto = (1 - coberturaGarantia) * ei;
			
			
			Integer spInt = obtenerSP(atr, true);
			Double sp = spInt.doubleValue()/100;
			Double spExpuesto = sp;
			Double spCubierto = sp; 
			
			if (atr <= ATR_SP_LIM) {
				spExpuesto = FACT_EXPUESTO_GARANTIAS * sp;
				spCubierto = FACT_CUBIERTO_GARANTIAS * sp; 
			}
			
			// Calcular PI para mujeres - Vigente sin Impagados
			// Multiplicar por 0.96 para estos casos
			if(atr == 0){
				Long contrato = null;
				contrato = tabuladorEPRCManejador.evaluarMujeres(idOper);
				if(contrato != 0L && atr == 0){
					pi = pi*0.96;
				}
				/*else if (idOper.equals(41635L)){
					pi = pi*0.96;
				}*/

			}
			
			
			Double reservaCubierta = 0.0;
			Double reservaExpuesta = 0.0;
			Double reservaTotal = 0.0; 
			Double porcReserva  = 0.0;
			Double spAjustada = 0.0;
			Double recuperacion = 0.0;
			recuperacion = eiCubierto * (1 - spCubierto)  + (eiExpuesto * (1 - spExpuesto));
			//TODO Aplicar c�lculo de reservas consumo para la etapa 2
			//if(etapa.equals(2L)){
			if(calculoEPRCConsumo.getEtapaActual().equals(2)){			
				//System.out.println("PROGRAMAR A LO BESTIA");
				Double reservaVidaCompleta_1_0 = 0.0;
				Double reservaVidaCompleta_1_1 = 0.0;
				Double reservaVidaCompleta_1_2 = 0.0;
				Double reservaVidaCompleta_2_0 = 0.0;
				Double reservaVidaCompleta_2_1 = 0.0;
				Double reservaVidaCompleta_3_0 = 0.0;
				Double reservaVidaCompleta_3_1 = 0.0;
				Double reservaVidaCompleta_3_2 = 0.0;
				Double reservaVidaCompleta = 0.0;
				Double n = 0.0;
				Double pagoTeoricoAnual = 0.0;

				// n = (Fecha Vencimiento - Fecha Reporte)/365.25 (No puede ser menor a 1)
				fechaVencimiento = fechaVencimiento.substring(0, 10);
				Date fechaFinPeriodo = periodo.getFechaFin();
				Date fechaFin = new SimpleDateFormat("yyyy-MM-dd").parse(fechaVencimiento);
				//Date fechaFinPeriodo = new SimpleDateFormat("dd/MM/yyyy").parse(fechaFinP);
				n = FechaUtil.diferenciaDias(fechaFin, fechaFinPeriodo)/365.25;
				
				if(n < 1.0){
					n = 1.0;
				}
				
				pagoTeoricoAnual = ei * (1 + tasaInteres/100) * ((1 - Math.pow((1 + tasaInteres/100), -1))/(1 - Math.pow((1 + tasaInteres/100), -n)));
								
				spAjustada = 1 - (recuperacion/ei);
				spAjustada = spAjustada * 100;
				
				
				reservaVidaCompleta_1_1 = (pi*spAjustada*ei)/(100 + tasaInteres);
				reservaVidaCompleta_1_2 = (1 - Math.pow(1 - pi, n))/ pi;
				reservaVidaCompleta_1_0 = reservaVidaCompleta_1_1 * reservaVidaCompleta_1_2;

				reservaVidaCompleta_2_1 = (pi * spAjustada/100 * pagoTeoricoAnual)/(tasaInteres/100 * (1 + tasaInteres/100));
				reservaVidaCompleta_2_0 = reservaVidaCompleta_2_1 * reservaVidaCompleta_1_2;
				
				reservaVidaCompleta_3_1 = (pi * spAjustada/100 * pagoTeoricoAnual)/(tasaInteres/100 * (tasaInteres/100 + pi));
				reservaVidaCompleta_3_2 = 1 - Math.pow(((1 - pi)/(1 + tasaInteres/100)), n);
				reservaVidaCompleta_3_0 = reservaVidaCompleta_3_1 * reservaVidaCompleta_3_2;
				
				reservaVidaCompleta = reservaVidaCompleta_1_0 - reservaVidaCompleta_2_0 + reservaVidaCompleta_3_0;
				
				reservaCubierta = (pi) * (spCubierto * eiCubierto);
				reservaExpuesta = (pi) * (spExpuesto * eiExpuesto);
				
				reservaTotal = reservaCubierta + reservaExpuesta; 

//				if(reservaVidaCompleta > reservaTotal && reservaExpuesta.equals(0)){
//					//System.out.println("RESERVA MAYOR: "+reservaVidaCompleta);
//					reservaCubierta = reservaVidaCompleta;
//				}
//				System.out.println("Contrato: "+idOper+" Reserva Normal: "+reservaTotal+" - Reserva Etapa 2: "+reservaVidaCompleta);

				reservaTotal = Math.max(reservaTotal, reservaVidaCompleta);


				
			}else{
				reservaCubierta = pi * (spCubierto * eiCubierto);
				reservaExpuesta = pi * (spExpuesto * eiExpuesto);
				
				reservaTotal = reservaCubierta + reservaExpuesta; 
				
			}
			
			if(reservaTotal.equals(0.0) && saldoCredito.equals(0.0)){
				porcReserva = 0.0;
			}else{
				porcReserva  = reservaTotal / saldoCredito;	
			}
				
			
			//Double reservaCubierta = pi * (spCubierto * eiCubierto);
			//Double reservaExpuesta = pi * (spExpuesto * eiExpuesto);
			
			//Double reservaTotal = reservaCubierta + reservaExpuesta; 
			//Double porcReserva  = reservaTotal / saldoCredito;

			
			calculoEPRCConsumo.setZ(z);
			calculoEPRCConsumo.setPiCalculada(piCalculado);
			calculoEPRCConsumo.setPi(pi);
			
			calculoEPRCConsumo.setCoberturaGarantia(coberturaGarantia);
			calculoEPRCConsumo.setSp(sp);
			calculoEPRCConsumo.setSpExpuesto(spExpuesto);
			calculoEPRCConsumo.setSpCubierto(spCubierto);
			
			calculoEPRCConsumo.setEi(ei);
			calculoEPRCConsumo.setEiCubierto(eiCubierto);
			calculoEPRCConsumo.setEiExpuesto(eiExpuesto);
			
			calculoEPRCConsumo.setReservaCubierta(reservaCubierta);
			calculoEPRCConsumo.setReservaExpuesta(reservaExpuesta);
			calculoEPRCConsumo.setReservaTotal(reservaTotal);
			calculoEPRCConsumo.setPorcReserva(porcReserva);	
			
			return calculoEPRCConsumo;
				
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","guardar calculo de reservas cartera consumo");
		}
	}	
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.calculo.EPRCConsumoService#guardarCaculoReserva(double, double, double, java.lang.Long, double, double)
	 */
	@Override
	public CalculoEPRCConsumo calcularReservaBcci(final Double saldoCredito, final Long tipoCartera, final Long estatusCartera, final Integer atr, final Double volPago, final Double ingresos, final Double montoPagarSics, final Integer meses, final Integer antiguedad, final Boolean consultadoEnSics, final Double vbf, final String numRug, final Long idOper, final Long etapa, final Double tasaInteres, String fechaVencimiento, VwFechaPeriodoConta periodo, final Integer diasAtraso, final String informacionSic) throws FinanMadridException {
		log.debug("Guardando calculo de reservas cartera consumo...");
		try {
			
			//Amortizaciones amortizacion = (Amortizaciones) findByProperty("id.operaciones.idOper = ?", idOper, Amortizaciones.class);
			//List<Amortizaciones> amortizacion = (List<Amortizaciones>) findByProperty("id.operaciones.idOper", idOper, Amortizaciones.class, Order.desc("fechaFin"));//("id.operaciones.idOper = ?", idOper, Amortizaciones.class);
			
			//TODO Obtener fecha fin del periodo
			//CatPeriodosContables periodoContable = (CatPeriodosContables) findByWhere("abierto = 'S'", CatPeriodosContables.class);
			
			if(idOper.equals(47388L)) {
				System.out.println("DEBUGGEANDO");
			}
			
			CalculoEPRCConsumo calculoEPRCConsumo = new CalculoEPRCConsumo();
			
			Double endeudamiento = null;
			if (montoPagarSics != null && ingresos != null && ingresos > 0) {
				endeudamiento = montoPagarSics/ingresos;
			}
			
			List<FmatfTEprcIpanFnConsumo> lstConsumo = new ArrayList<FmatfTEprcIpanFnConsumo>();
			List<FmatfTEprcIpanFnConsumo> lstSics = new ArrayList<FmatfTEprcIpanFnConsumo>();
			lstConsumo = (List<FmatfTEprcIpanFnConsumo>) findByProperties(FmatfTEprcIpanFnConsumo.class, "idOper = ? and idPeriodo between ? - 14L and ? order by idPeriodo desc ", idOper, periodo.getIdPeriodo(), periodo.getIdPeriodo()); 

			/** Cuando Informacion SIC es "SI" **/
			int nivelRiesgo = obtenerNivelRiesgo(endeudamiento, antiguedad, consultadoEnSics);
			int m = validarMeses(atr, meses);

			//TODO Asignación de Nivel de riesgo Nueva Versión
			/** Cuando Informacion SIC es "NO" **/
			if(informacionSic != null) {
				if(informacionSic.equals("NO")) {
					nivelRiesgo = RIESGO_ALTO;
					if(atr == 0) {
						m = 10;
					}else {
						m = 0;
					}
				}
			} else {
				if(!(antiguedad != null && meses != null && montoPagarSics != null) && atr == 0) {
					nivelRiesgo = RIESGO_MEDIO;
					m = 13;					
				}else if(!(antiguedad != null && meses != null && montoPagarSics != null) && atr != 0) {
					nivelRiesgo = RIESGO_MEDIO;
					m = 0;
				}

			}

			asignarNivelRiesgo(nivelRiesgo, calculoEPRCConsumo);
		
			calculoEPRCConsumo.setMeses(m);
			Double z = calcularZ(atr, volPago, nivelRiesgo, m);			

			
			//TODO  Calcular Etapa Actual y Anterior
			FmatfTEprcIpanFnConsumo eprcCon = (FmatfTEprcIpanFnConsumo) findUniqueByProperties(FmatfTEprcIpanFnConsumo.class, "idOper = ? and idPeriodo = ? - 1L", idOper, periodo.getIdPeriodo());
			if(eprcCon != null){
				if(eprcCon.getEtapaActual() != null && eprcCon.getEtapaAnterior() != null){

					if(atr >= 0 && atr < 2){
							
						if(atr == 1 && (eprcCon.getEtapaActual() == 2 || eprcCon.getEtapaActual() == 3)){
							if(eprcCon.getEtapaActual() == 2){
								calculoEPRCConsumo.setEtapaActual(2);
							}else{
								calculoEPRCConsumo.setEtapaActual(3);
							}
						}else{
							calculoEPRCConsumo.setEtapaActual(1);
						}
							
					}else if(atr >= 2 && atr < 4){
						calculoEPRCConsumo.setEtapaActual(2);
					}else if(atr > 3){
						calculoEPRCConsumo.setEtapaActual(3);
					}

					if(diasAtraso >= 90){
						calculoEPRCConsumo.setEtapaActual(3);
					}
					
					calculoEPRCConsumo.setEtapaAnterior(eprcCon.getEtapaActual()); //Se asigna la etapa actual de periodo pasado a la etapa anterior del periodo actual
						
				}else{
						
					if(atr >= 0 && atr < 2){
						calculoEPRCConsumo.setEtapaActual(1);
					}else if(atr >= 2 && atr < 4){
						calculoEPRCConsumo.setEtapaActual(2);
					}else if(atr > 3){
						calculoEPRCConsumo.setEtapaActual(3);
					}					
						
					calculoEPRCConsumo.setEtapaAnterior(0);
				}
			}else{
				calculoEPRCConsumo.setEtapaActual(1);				
				calculoEPRCConsumo.setEtapaAnterior(0);
			}				
			
			if(idOper.equals(49207L)) {
				System.out.println("DEBUGGEANDO");
			}
			
			Double piCalculado = calcularPI(z);
			
			Double pi = null;
			if(calculoEPRCConsumo.getEtapaActual().equals(3) || atr > 3 || diasAtraso >= 90){
				pi = 1.0;
			}	
			else{
				pi = piCalculado;
			}
//			if (Integer.valueOf(4).compareTo(atr) > 0 && EstatusCartera.VIGENTE.getId().equals(estatusCartera)) {
//				pi = piCalculado;
//			}
			
			Double coberturaGarantia = 0.0;
			if (StringUtils.isNotBlank(numRug)) {
				coberturaGarantia = caclcularIndiceCoberturaPorGarantia(vbf,saldoCredito);
			}
			calculoEPRCConsumo.setCoberturaGarantia(coberturaGarantia);
			
			if (Double.valueOf(1.0).compareTo(coberturaGarantia) < 0) {
				coberturaGarantia = 1.0;
			}
			
			Double ei = saldoCredito;
			Double eiCubierto = coberturaGarantia * ei;
			Double eiExpuesto = (1 - coberturaGarantia) * ei;
			
			
			Integer spInt = obtenerSP(atr, true);
			Double sp = spInt.doubleValue()/100;
			Double spExpuesto = sp;
			Double spCubierto = sp; 
			
			if (atr <= ATR_SP_LIM) {
				spExpuesto = FACT_EXPUESTO_GARANTIAS * sp;
				spCubierto = FACT_CUBIERTO_GARANTIAS * sp; 
			}
			
			// Calcular PI para mujeres - Vigente sin Impagados
			// Multiplicar por 0.96 para estos casos
			if(atr == 0){
				Long contrato = null;
				contrato = tabuladorEPRCManejador.evaluarMujeres(idOper);
				if(contrato != 0L && atr == 0){
					pi = pi*0.96;
				}
				/*else if (idOper.equals(41635L)){
					pi = pi*0.96;
				}*/

			}
			
			
			Double reservaCubierta = 0.0;
			Double reservaExpuesta = 0.0;
			Double reservaTotal = 0.0; 
			Double porcReserva  = 0.0;
			Double spAjustada = 0.0;
			Double recuperacion = 0.0;
			recuperacion = eiCubierto * (1 - spCubierto)  + (eiExpuesto * (1 - spExpuesto));
			//TODO Aplicar c�lculo de reservas consumo para la etapa 2
			//if(etapa.equals(2L)){
			if(calculoEPRCConsumo.getEtapaActual().equals(2)){			
				//System.out.println("PROGRAMAR A LO BESTIA");
				Double reservaVidaCompleta_1_0 = 0.0;
				Double reservaVidaCompleta_1_1 = 0.0;
				Double reservaVidaCompleta_1_2 = 0.0;
				Double reservaVidaCompleta_2_0 = 0.0;
				Double reservaVidaCompleta_2_1 = 0.0;
				Double reservaVidaCompleta_3_0 = 0.0;
				Double reservaVidaCompleta_3_1 = 0.0;
				Double reservaVidaCompleta_3_2 = 0.0;
				Double reservaVidaCompleta = 0.0;
				Double n = 0.0;
				Double pagoTeoricoAnual = 0.0;

				// n = (Fecha Vencimiento - Fecha Reporte)/365.25 (No puede ser menor a 1)
				fechaVencimiento = fechaVencimiento.substring(0, 10);
				Date fechaFinPeriodo = periodo.getFechaFin();
				Date fechaFin = new SimpleDateFormat("yyyy-MM-dd").parse(fechaVencimiento);
				//Date fechaFinPeriodo = new SimpleDateFormat("dd/MM/yyyy").parse(fechaFinP);
				n = FechaUtil.diferenciaDias(fechaFin, fechaFinPeriodo)/365.25;
				
				if(n < 1.0){
					n = 1.0;
				}
				
				pagoTeoricoAnual = ei * (1 + tasaInteres/100) * ((1 - Math.pow((1 + tasaInteres/100), -1))/(1 - Math.pow((1 + tasaInteres/100), -n)));
								
				spAjustada = 1 - (recuperacion/ei);
				spAjustada = spAjustada * 100;
				
				
				reservaVidaCompleta_1_1 = (pi*spAjustada*ei)/(100 + tasaInteres);
				reservaVidaCompleta_1_2 = (1 - Math.pow(1 - pi, n))/ pi;
				reservaVidaCompleta_1_0 = reservaVidaCompleta_1_1 * reservaVidaCompleta_1_2;

				reservaVidaCompleta_2_1 = (pi * spAjustada/100 * pagoTeoricoAnual)/(tasaInteres/100 * (1 + tasaInteres/100));
				reservaVidaCompleta_2_0 = reservaVidaCompleta_2_1 * reservaVidaCompleta_1_2;
				
				reservaVidaCompleta_3_1 = (pi * spAjustada/100 * pagoTeoricoAnual)/(tasaInteres/100 * (tasaInteres/100 + pi));
				reservaVidaCompleta_3_2 = 1 - Math.pow(((1 - pi)/(1 + tasaInteres/100)), n);
				reservaVidaCompleta_3_0 = reservaVidaCompleta_3_1 * reservaVidaCompleta_3_2;
				
				reservaVidaCompleta = reservaVidaCompleta_1_0 - reservaVidaCompleta_2_0 + reservaVidaCompleta_3_0;
				
				reservaCubierta = (pi) * (spCubierto * eiCubierto);
				reservaExpuesta = (pi) * (spExpuesto * eiExpuesto);
				
				reservaTotal = reservaCubierta + reservaExpuesta; 

//				if(reservaVidaCompleta > reservaTotal && reservaExpuesta.equals(0)){
//					//System.out.println("RESERVA MAYOR: "+reservaVidaCompleta);
//					reservaCubierta = reservaVidaCompleta;
//				}
//				System.out.println("Contrato: "+idOper+" Reserva Normal: "+reservaTotal+" - Reserva Etapa 2: "+reservaVidaCompleta);

				reservaTotal = Math.max(reservaTotal, reservaVidaCompleta);


				
			}else{
				reservaCubierta = pi * (spCubierto * eiCubierto);
				reservaExpuesta = pi * (spExpuesto * eiExpuesto);
				
				reservaTotal = reservaCubierta + reservaExpuesta; 
				
			}
			
			if(reservaTotal.equals(0.0) && saldoCredito.equals(0.0)){
				porcReserva = 0.0;
			}else{
				porcReserva  = reservaTotal / saldoCredito;	
			}
				
			
			//Double reservaCubierta = pi * (spCubierto * eiCubierto);
			//Double reservaExpuesta = pi * (spExpuesto * eiExpuesto);
			
			//Double reservaTotal = reservaCubierta + reservaExpuesta; 
			//Double porcReserva  = reservaTotal / saldoCredito;

			
			calculoEPRCConsumo.setZ(z);
			calculoEPRCConsumo.setPiCalculada(piCalculado);
			calculoEPRCConsumo.setPi(pi);
			
			calculoEPRCConsumo.setCoberturaGarantia(coberturaGarantia);
			calculoEPRCConsumo.setSp(sp);
			calculoEPRCConsumo.setSpExpuesto(spExpuesto);
			calculoEPRCConsumo.setSpCubierto(spCubierto);
			
			calculoEPRCConsumo.setEi(ei);
			calculoEPRCConsumo.setEiCubierto(eiCubierto);
			calculoEPRCConsumo.setEiExpuesto(eiExpuesto);
			
			calculoEPRCConsumo.setReservaCubierta(reservaCubierta);
			calculoEPRCConsumo.setReservaExpuesta(reservaExpuesta);
			calculoEPRCConsumo.setReservaTotal(reservaTotal);
			calculoEPRCConsumo.setPorcReserva(porcReserva);	
			
			return calculoEPRCConsumo;
				
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","guardar calculo de reservas cartera consumo");
		}
	}	
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.calculo.EPRCConsumoService#guardarCaculoReserva(double, double, double, java.lang.Long, double, double)
	 */
	@Override
	public CalculoEPRCConsumo calcularReservaCi(final Double saldoCredito, final Long tipoCartera, final Long estatusCartera, final Integer atr, final Double volPago, final Double ingresos, final Double montoPagarSics, final Integer meses, final Integer antiguedad, final Boolean consultadoEnSics, final Double vbf, final String numRug, final Long idOper, final Long etapa, final Double tasaInteres, String fechaVencimiento, VwFechaPeriodoConta periodo) throws FinanMadridException {
		log.debug("Guardando calculo de reservas cartera consumo...");
		try {
			
			//Amortizaciones amortizacion = (Amortizaciones) findByProperty("id.operaciones.idOper = ?", idOper, Amortizaciones.class);
			//List<Amortizaciones> amortizacion = (List<Amortizaciones>) findByProperty("id.operaciones.idOper", idOper, Amortizaciones.class, Order.desc("fechaFin"));//("id.operaciones.idOper = ?", idOper, Amortizaciones.class);
			
			//TODO Obtener fecha fin del periodo
			//CatPeriodosContables periodoContable = (CatPeriodosContables) findByWhere("abierto = 'S'", CatPeriodosContables.class);
			
			CalculoEPRCConsumo calculoEPRCConsumo = new CalculoEPRCConsumo();
			
			Double endeudamiento = null;
			if (montoPagarSics != null && ingresos != null && ingresos > 0) {
				endeudamiento = montoPagarSics/ingresos;
			}
			
			int nivelRiesgo = obtenerNivelRiesgo(endeudamiento, antiguedad, consultadoEnSics);
			asignarNivelRiesgo(nivelRiesgo, calculoEPRCConsumo);
			int m = validarMeses(atr, meses);
			calculoEPRCConsumo.setMeses(m);
			Double z = calcularZ(atr, volPago, nivelRiesgo, m);			

			
			//TODO C�lcular Etapa Actual y Anterior
			FmatfTEprcCibcoConsumo eprcCon = (FmatfTEprcCibcoConsumo) findUniqueByProperties(FmatfTEprcCibcoConsumo.class, "idOper = ? and idPeriodo = ? - 1L", idOper, periodo.getIdPeriodo());
			if(eprcCon != null){
				if(eprcCon.getEtapaActual() != null && eprcCon.getEtapaAnterior() != null){

					if(atr >= 0 && atr < 2){
							
						if(atr == 1 && (eprcCon.getEtapaActual() == 2 || eprcCon.getEtapaActual() == 3)){
							if(eprcCon.getEtapaActual() == 2){
								calculoEPRCConsumo.setEtapaActual(2);
							}else{
								calculoEPRCConsumo.setEtapaActual(3);
							}
						}else{
							calculoEPRCConsumo.setEtapaActual(1);
						}
							
					}else if(atr >= 2 && atr < 4){
						calculoEPRCConsumo.setEtapaActual(2);
					}else if(atr > 3){
						calculoEPRCConsumo.setEtapaActual(3);
					}
						
					calculoEPRCConsumo.setEtapaAnterior(eprcCon.getEtapaActual()); //Se asigna la etapa actual de periodo pasado a la etapa anterior del periodo actual
						
				}else{
						
					if(atr >= 0 && atr < 2){
						calculoEPRCConsumo.setEtapaActual(1);
					}else if(atr >= 2 && atr < 4){
						calculoEPRCConsumo.setEtapaActual(2);
					}else if(atr > 3){
						calculoEPRCConsumo.setEtapaActual(3);
					}					
						
					calculoEPRCConsumo.setEtapaAnterior(0);
				}
			}else{
				calculoEPRCConsumo.setEtapaActual(1);				
				calculoEPRCConsumo.setEtapaAnterior(0);
			}				
			
//			FmatfTEprcConsumo eprcCon = (FmatfTEprcConsumo) findUniqueByProperties(FmatfTEprcConsumo.class, "idOper = ? and idPeriodo = ? - 1L", idOper, periodo.getIdPeriodo());
//			if(eprcCon != null){
//				if(eprcCon.getEtapaActual() != null && eprcCon.getEtapaAnterior() != null){
//
//					if(atr >= 0 && atr < 2){
//						
//						if(atr == 1 && (eprcCon.getEtapaAnterior() == 2 || eprcCon.getEtapaAnterior() == 3)){
//							if(eprcCon.getEtapaAnterior() == 2){
//								calculoEPRCConsumo.setEtapaActual(2);
//							}else{
//								calculoEPRCConsumo.setEtapaActual(3);
//							}
//						}else{
//							calculoEPRCConsumo.setEtapaActual(1);
//						}
//						
//					}else if(atr >= 2 && atr < 4){
//						calculoEPRCConsumo.setEtapaActual(2);
//					}else if(atr > 3){
//						calculoEPRCConsumo.setEtapaActual(3);
//					}
//					
//					calculoEPRCConsumo.setEtapaAnterior(eprcCon.getEtapaActual()); //Se asigna la etapa actual de periodo pasado a la etapa anterior del periodo actual
//					
//				}else{
//					
//					if(atr >= 0 && atr < 2){
//						calculoEPRCConsumo.setEtapaActual(1);
//					}else if(atr >= 2 && atr < 4){
//						calculoEPRCConsumo.setEtapaActual(2);
//					}else if(atr > 3){
//						calculoEPRCConsumo.setEtapaActual(3);
//					}					
//					
//					calculoEPRCConsumo.setEtapaAnterior(0);
//				}
//			}else{
//				calculoEPRCConsumo.setEtapaActual(1);				
//				calculoEPRCConsumo.setEtapaAnterior(0);
//			}
			
			
			
			Double piCalculado = calcularPI(z);
			
			Double pi = null;
			if(calculoEPRCConsumo.getEtapaActual().equals(3L) || atr > 3){
				pi = 1.0;
			}	
			else{
				pi = piCalculado;
			}
//			if (Integer.valueOf(4).compareTo(atr) > 0 && EstatusCartera.VIGENTE.getId().equals(estatusCartera)) {
//				pi = piCalculado;
//			}
			
			Double coberturaGarantia = 0.0;
			if (StringUtils.isNotBlank(numRug)) {
				coberturaGarantia = caclcularIndiceCoberturaPorGarantia(vbf,saldoCredito);
			}
			calculoEPRCConsumo.setCoberturaGarantia(coberturaGarantia);
			
			if (Double.valueOf(1.0).compareTo(coberturaGarantia) < 0) {
				coberturaGarantia = 1.0;
			}
			
			Double ei = saldoCredito;
			Double eiCubierto = coberturaGarantia * ei;
			Double eiExpuesto = (1 - coberturaGarantia) * ei;
			
			
			Integer spInt = obtenerSP(atr, true);
			Double sp = spInt.doubleValue()/100;
			Double spExpuesto = sp;
			Double spCubierto = sp; 
			
			if (atr <= ATR_SP_LIM) {
				spExpuesto = FACT_EXPUESTO_GARANTIAS * sp;
				spCubierto = FACT_CUBIERTO_GARANTIAS * sp; 
			}
			
			// Calcular PI para mujeres - Vigente sin Impagados
			// Multiplicar por 0.96 para estos casos
			if(atr == 0){
				Long contrato = null;
				contrato = tabuladorEPRCManejador.evaluarMujeres(idOper);
				if(contrato != 0L && atr == 0){
					pi = pi*0.96;
				}
				/*else if (idOper.equals(41635L)){
					pi = pi*0.96;
				}*/

			}
			
			
			Double reservaCubierta = 0.0;
			Double reservaExpuesta = 0.0;
			Double reservaTotal = 0.0; 
			Double porcReserva  = 0.0;
			Double spAjustada = 0.0;
			Double recuperacion = 0.0;
			recuperacion = eiCubierto * (1 - spCubierto)  + (eiExpuesto * (1 - spExpuesto));
			//TODO Aplicar c�lculo de reservas consumo para la etapa 2
			//if(etapa.equals(2L)){
			if(calculoEPRCConsumo.getEtapaActual().equals(2)){			
				//System.out.println("PROGRAMAR A LO BESTIA");
				Double reservaVidaCompleta_1_0 = 0.0;
				Double reservaVidaCompleta_1_1 = 0.0;
				Double reservaVidaCompleta_1_2 = 0.0;
				Double reservaVidaCompleta_2_0 = 0.0;
				Double reservaVidaCompleta_2_1 = 0.0;
				Double reservaVidaCompleta_3_0 = 0.0;
				Double reservaVidaCompleta_3_1 = 0.0;
				Double reservaVidaCompleta_3_2 = 0.0;
				Double reservaVidaCompleta = 0.0;
				Double n = 0.0;
				Double pagoTeoricoAnual = 0.0;

				// n = (Fecha Vencimiento - Fecha Reporte)/365.25 (No puede ser menor a 1)
				fechaVencimiento = fechaVencimiento.substring(0, 10);
				Date fechaFinPeriodo = periodo.getFechaFin();
				Date fechaFin = new SimpleDateFormat("yyyy-MM-dd").parse(fechaVencimiento);
				//Date fechaFinPeriodo = new SimpleDateFormat("dd/MM/yyyy").parse(fechaFinP);
				n = FechaUtil.diferenciaDias(fechaFin, fechaFinPeriodo)/365.25;
				
				if(n < 1.0){
					n = 1.0;
				}
				
				pagoTeoricoAnual = ei * (1 + tasaInteres/100) * ((1 - Math.pow((1 + tasaInteres/100), -1))/(1 - Math.pow((1 + tasaInteres/100), -n)));
								
				spAjustada = 1 - (recuperacion/ei);
				spAjustada = spAjustada * 100;
				
				
				reservaVidaCompleta_1_1 = (pi*spAjustada*ei)/(100 + tasaInteres);
				reservaVidaCompleta_1_2 = (1 - Math.pow(1 - pi, n))/ pi;
				reservaVidaCompleta_1_0 = reservaVidaCompleta_1_1 * reservaVidaCompleta_1_2;

				reservaVidaCompleta_2_1 = (pi * spAjustada/100 * pagoTeoricoAnual)/(tasaInteres/100 * (1 + tasaInteres/100));
				reservaVidaCompleta_2_0 = reservaVidaCompleta_2_1 * reservaVidaCompleta_1_2;
				
				reservaVidaCompleta_3_1 = (pi * spAjustada/100 * pagoTeoricoAnual)/(tasaInteres/100 * (tasaInteres/100 + pi));
				reservaVidaCompleta_3_2 = 1 - Math.pow(((1 - pi)/(1 + tasaInteres/100)), n);
				reservaVidaCompleta_3_0 = reservaVidaCompleta_3_1 * reservaVidaCompleta_3_2;
				
				reservaVidaCompleta = reservaVidaCompleta_1_0 - reservaVidaCompleta_2_0 + reservaVidaCompleta_3_0;
				
				reservaCubierta = (pi) * (spCubierto * eiCubierto);
				reservaExpuesta = (pi) * (spExpuesto * eiExpuesto);
				
				reservaTotal = reservaCubierta + reservaExpuesta; 

//				if(reservaVidaCompleta > reservaTotal && reservaExpuesta.equals(0)){
//					//System.out.println("RESERVA MAYOR: "+reservaVidaCompleta);
//					reservaCubierta = reservaVidaCompleta;
//				}
//				System.out.println("Contrato: "+idOper+" Reserva Normal: "+reservaTotal+" - Reserva Etapa 2: "+reservaVidaCompleta);

				reservaTotal = Math.max(reservaTotal, reservaVidaCompleta);


				
			}else{
				reservaCubierta = pi * (spCubierto * eiCubierto);
				reservaExpuesta = pi * (spExpuesto * eiExpuesto);
				
				reservaTotal = reservaCubierta + reservaExpuesta; 
				
			}
			
			if(reservaTotal.equals(0.0) && saldoCredito.equals(0.0)){
				porcReserva = 0.0;
			}else{
				porcReserva  = reservaTotal / saldoCredito;	
			}
				
			
			//Double reservaCubierta = pi * (spCubierto * eiCubierto);
			//Double reservaExpuesta = pi * (spExpuesto * eiExpuesto);
			
			//Double reservaTotal = reservaCubierta + reservaExpuesta; 
			//Double porcReserva  = reservaTotal / saldoCredito;

			
			calculoEPRCConsumo.setZ(z);
			calculoEPRCConsumo.setPiCalculada(piCalculado);
			calculoEPRCConsumo.setPi(pi);
			
			calculoEPRCConsumo.setCoberturaGarantia(coberturaGarantia);
			calculoEPRCConsumo.setSp(sp);
			calculoEPRCConsumo.setSpExpuesto(spExpuesto);
			calculoEPRCConsumo.setSpCubierto(spCubierto);
			
			calculoEPRCConsumo.setEi(ei);
			calculoEPRCConsumo.setEiCubierto(eiCubierto);
			calculoEPRCConsumo.setEiExpuesto(eiExpuesto);
			
			calculoEPRCConsumo.setReservaCubierta(reservaCubierta);
			calculoEPRCConsumo.setReservaExpuesta(reservaExpuesta);
			calculoEPRCConsumo.setReservaTotal(reservaTotal);
			calculoEPRCConsumo.setPorcReserva(porcReserva);			
			
			return calculoEPRCConsumo;
				
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","guardar calculo de reservas cartera consumo");
		}
	}	
	
	private double caclcularIndiceCoberturaPorGarantia(final Double vbf, final Double saldoCartera) throws FinanMadridException {
		log.debug("Calculando indice de cobertura por garantias");
		try {
			return vbf / saldoCartera;
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al calcular indice de cobertura por garantias.");
		}
	}
	
	private int validarMeses(final Integer atr, final Integer meses) throws FinanMadridException {
		log.debug("Validando meses ...");
		try {
			int m = 0;
			if (atr <= 0) {
				if (meses == null) {
					m = 10;
				} else if (meses <= -1) {
					m = 13;
				} else {
					m = meses;
				}
			}else {
				if(meses != null) {
					m = meses;
				}else {
					m = 10;
				}
				
			}
				
			return m;	
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","al validar meses ...");
		}
	}
	
	/**
	 * 
	 * @param nivelRiesgo
	 * @param calculoEPRCConsumo
	 * @throws FinanMadridException
	 */
	private void asignarNivelRiesgo(final int nivelRiesgo, final CalculoEPRCConsumo calculoEPRCConsumo) throws FinanMadridException {
		log.debug("Asignando nivel de riesgo...");
		try {
			
			if (RIESGO_ALTO.equals(nivelRiesgo)) {
				calculoEPRCConsumo.setAlto(true);
				calculoEPRCConsumo.setMedio(false);
				calculoEPRCConsumo.setBajo(false);				
			
			} else if (RIESGO_MEDIO.equals(nivelRiesgo)) {
				calculoEPRCConsumo.setAlto(false);
				calculoEPRCConsumo.setMedio(true);
				calculoEPRCConsumo.setBajo(false);				
			
			} else if (RIESGO_BAJO.equals(nivelRiesgo)) {
				calculoEPRCConsumo.setAlto(false);
				calculoEPRCConsumo.setMedio(false);
				calculoEPRCConsumo.setBajo(true);				
			}
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","al asignar el nivel de riesgo");
		}
		
	}
	
	/**
	 * 
	 * @param endeudamiento
	 * @param antiguedad
	 * @param consultadoEnSics
	 * @return
	 * @throws FinanMadridException
	 */
	private int obtenerNivelRiesgo(final Double endeudamiento, final Integer antiguedad, final Boolean consultadoEnSics) throws FinanMadridException {
		log.debug("Calculando nivel de riesgo...");
		try {
			int nivelRiesgo = RIESGO_ALTO; 
			
			if (consultadoEnSics) {
				nivelRiesgo = RIESGO_MEDIO;
			}
			
			if ((endeudamiento != null && endeudamiento >= 0) && (antiguedad  != null && antiguedad >= 0)) {
				 				
				if ((endeudamiento > 0.65 && antiguedad <= 54)) {
					nivelRiesgo = RIESGO_ALTO;
					
				} else if ((endeudamiento <= 0.65 && antiguedad <= 54) || (endeudamiento > 0.65 && antiguedad > 54)) {
					nivelRiesgo = RIESGO_MEDIO;
					
				} else if ((endeudamiento <= 0.65 && antiguedad > 54)) {
					nivelRiesgo = RIESGO_BAJO;
				}
				
			} 
			return nivelRiesgo;
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","al obtener el nivel de riesgo");
		}
	}	
	
	/**
	 * 
	 * @param atr
	 * @param cubierto
	 * @return
	 * @throws FinanMadridException
	 */
	private Integer obtenerSP(final Integer atr, final boolean cubierto) throws FinanMadridException {
		log.debug("Calculando Probabilidad de Incumplimiento...");
		try {
			
			Integer sp = tabuladorEPRCManejador.evaluarTabuladorSup(TipoCartera.CONSUMO.getId(), 41L, null, atr.doubleValue());
//			double sp = p.doubleValue() ; 
			
			return sp;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","calcular Probabilidad de Incumplimiento");
		}
	}
	
	/**
	 * 
	 * @param atr
	 * @param volPago
	 * @param nivelRiesgo
	 * @param meses
	 * @return
	 * @throws FinanMadridException
	 */
	private Double calcularZ(final Integer atr, final Double volPago, final int nivelRiesgo, final Integer meses)  throws FinanMadridException {
		log.debug("Calculando Probabilidad de Incumplimiento...");
		try {
			
			double z = 0.0;
			
			z += B0;
			z += B1 * atr;
			z += B2 * volPago;
			
			if (RIESGO_ALTO.equals(nivelRiesgo)) {
				z += B3;
			} else if (RIESGO_MEDIO.equals(nivelRiesgo)) {
				z += B4;
			} else if (RIESGO_BAJO.equals(nivelRiesgo)) {
				z += B5;
			}
			
			z += B6 * meses;
			
			return z;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","calcular Probabilidad de Incumplimiento");
		}
	}
	
	/**
	 * 
	 * @param atr
	 * @param z
	 * @return
	 * @throws FinanMadridException
	 */
	private Double calcularPI(final double z) throws FinanMadridException {
		log.debug("Calculando Probabilidad de Incumplimiento...");
		try {
			
				Double e = Math.exp(z * -1);
				Double pi = 1 / (1+e);
				
			return pi;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","calcular Probabilidad de Incumplimiento");
		}
	}

	public void setTabuladorEPRCManejador(TabuladorEPRCService tabuladorEPRCManejador) {
		this.tabuladorEPRCManejador = tabuladorEPRCManejador;
	}

}

