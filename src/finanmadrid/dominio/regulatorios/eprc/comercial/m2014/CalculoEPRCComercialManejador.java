package finanmadrid.dominio.regulatorios.eprc.comercial.m2014;

import hildebrando.framework.util.FechaUtil;

import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.constantes.SiafaConstantes.TipoCartera;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.regulatorios.eprc.TabuladorEPRCService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.reportes.eprc.EeffAuditados;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTCatAgenciasCalific;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTCatCaractCompetencia;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTCatClasifEntidades;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTCatCompAccionaria;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTCatConcentrClientes;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTCatConcentrProveedor;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTCatEstrucOrg;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTCatIndepConsejoAdmn;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTCoberturaGarantia;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcCibcoComercial;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcCibcoComercialId;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcCibcoComercialPi;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcCibcoComercialSp;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcCibcoComercialSpId;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcComercial;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcComercialId;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcComercialPi;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcComercialSp;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcComercialSpId;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcIpanCiCom;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcIpanCiComId;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcIpanCiComPi;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcIpanCiComSp;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcIpanCiComSpId;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcIpanFnCom;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcIpanFnComId;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcIpanFnComPi;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcIpanFnComSp;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcIpanFnComSpId;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlDiasDeAtrasoContratosCliente;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCBaseComercial;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlPorcentajeSaldoSinAtrasos;

/**
 * 
 * 
 * @author AMARROQUIN
 *
 */
public class CalculoEPRCComercialManejador extends SiafaManejador implements CalculoEPRCComercialService {
	private static Log log = LogFactory.getLog(CalculoEPRCComercialManejador.class);
	
	
	private TabuladorEPRCService tabuladorEPRCManejador;
	
	
	private final static Double SP_CUBIERTO = 0.40;
	private final static Double SP_EXPUESTO = 0.45;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.calculo.EPRCConsumoService#guardarCaculoReserva(double, double, double, java.lang.Long, double, double)
	 */
	@Override
	public void guardarReservaComercial(final Long idPeriodo, final Date fechaFinPeriodo, final Integer consecutivo, final SqlEPRCBaseComercial baseComercial) throws FinanMadridException {
		log.debug("Guardando calculo de reservas cartera consumo...");
		try {
			System.out.println("CONTRATO: "+baseComercial.getIdOper());
			if(baseComercial.getIdOper().equals(48438L)) {
				System.out.println("CHECAR ERROR");
			}
			Double ventasAnualizadas = calcularVentasAnualizadas(baseComercial);
			
			// Menor a 14 000 000 de UDIS
			Integer idTamanio = 1; 
			if (baseComercial.getFECHA_EDO_FINAN() != null && FechaUtil.diferenciaMeses(baseComercial.getFECHA_EDO_FINAN(), fechaFinPeriodo) <= 18) {
				idTamanio = calcularTamanio(ventasAnualizadas, baseComercial.getUdi());
			}
			
			Integer cveAtrasos = obtenerClaveAtrasos(baseComercial.getBK12_CLEAN(),baseComercial.getRecibosImpagados());
			
			Double ei = baseComercial.getCARTERA_TOTAL();
			
			//TODO Cambiar el cálculo de la PI
			FmatfTEprcComercialPi eprcComercialPi = calcularPI(idTamanio, ventasAnualizadas, cveAtrasos, baseComercial);
	
			FmatfTEprcComercial eprcComercial = new FmatfTEprcComercial();
			eprcComercial.setId(new FmatfTEprcComercialId(idPeriodo, baseComercial.getIdOper()));			
			
			//TODO Cálcular Etapa Actual y Anterior
			//if(atr > )
			FmatfTEprcComercial eprcCom = (FmatfTEprcComercial) findUniqueByProperties(FmatfTEprcComercial.class, "id.idOper = ? and catPeriodosContables.idPeriodo = ? - 1L", baseComercial.getIdOper(), idPeriodo);
			
			if(eprcCom != null){
				if(eprcCom.getEtapaActual() != null && eprcCom.getEtapaAnterior() != null){

					if(baseComercial.getRecibosImpagados() >= 0 && baseComercial.getRecibosImpagados() < 2){
							
						if(baseComercial.getRecibosImpagados() == 1 && (eprcCom.getEtapaActual() == 2 || eprcCom.getEtapaActual() == 3)){
							if(eprcCom.getEtapaActual() == 2){
								eprcComercial.setEtapaActual(2);
							}else{
								eprcComercial.setEtapaActual(3);
							}
						}else{
							eprcComercial.setEtapaActual(1);
						}
							
					}else if(baseComercial.getRecibosImpagados() >= 2 && baseComercial.getRecibosImpagados() < 4){
						eprcComercial.setEtapaActual(2);
					}else if(baseComercial.getRecibosImpagados() > 3){
						eprcComercial.setEtapaActual(3);
					}

					if(baseComercial.getDiasAtraso() >= 90){
						eprcComercial.setEtapaActual(3);
					}
					
					eprcComercial.setEtapaAnterior(eprcCom.getEtapaActual()); //Se asigna la etapa actual de periodo pasado a la etapa anterior del periodo actual
						
				}else{
						
					if(baseComercial.getRecibosImpagados() >= 0 && baseComercial.getRecibosImpagados() < 2){
						eprcComercial.setEtapaActual(1);
					}else if(baseComercial.getRecibosImpagados() >= 2 && baseComercial.getRecibosImpagados() < 4){
						eprcComercial.setEtapaActual(2);
					}else if(baseComercial.getRecibosImpagados() > 3){
						eprcComercial.setEtapaActual(3);
					}					
						
					eprcComercial.setEtapaAnterior(0);
				}
			}else{
				eprcComercial.setEtapaActual(1);				
				eprcComercial.setEtapaAnterior(0);
			}			
			
			
//			if(eprcCom != null){
//				if(eprcCom.getEtapaActual() != null && eprcCom.getEtapaAnterior() != null){
//
//					if(baseComercial.getRecibosImpagados() >= 0 && baseComercial.getRecibosImpagados() < 2){
//						
//						if(baseComercial.getRecibosImpagados() == 1 && (eprcCom.getEtapaAnterior() == 2 || eprcCom.getEtapaAnterior() == 3)){
//							if(eprcCom.getEtapaAnterior() == 2){
//								eprcComercial.setEtapaActual(2);
//							}else{
//								eprcComercial.setEtapaActual(3);
//							}
//						}else{
//							eprcComercial.setEtapaActual(1);
//						}
//						
//					}else if(baseComercial.getRecibosImpagados() >= 2 && baseComercial.getRecibosImpagados() < 4){
//						eprcComercial.setEtapaActual(2);
//					}else if(baseComercial.getRecibosImpagados() > 3){
//						eprcComercial.setEtapaActual(3);
//					}
//					
//					eprcComercial.setEtapaAnterior(eprcCom.getEtapaActual()); //Se asigna la etapa actual de periodo pasado a la etapa anterior del periodo actual
//					
//				}else{
//					
//					if(baseComercial.getRecibosImpagados() >= 0 && baseComercial.getRecibosImpagados() < 2){
//						eprcComercial.setEtapaActual(1);
//					}else if(baseComercial.getRecibosImpagados() >= 2 && baseComercial.getRecibosImpagados() < 4){
//						eprcComercial.setEtapaActual(2);
//					}else if(baseComercial.getRecibosImpagados() > 3){
//						eprcComercial.setEtapaActual(3);
//					}					
//					
//					eprcComercial.setEtapaAnterior(0);
//				}
//			}else{
//				eprcComercial.setEtapaActual(1);				
//				eprcComercial.setEtapaAnterior(0);
//			}
			
						
			
			
			FmatfTEprcComercialSp eprcComercialSp = calcularSP(baseComercial.getCARTERA_TOTAL(), baseComercial.getVALOR_BIEN(), baseComercial.getRecibosImpagados());
			eprcComercialSp.setId(new FmatfTEprcComercialSpId(idPeriodo, baseComercial.getIdOper()));
			
			Double reservaCubierta = 0.0;
			Double reservaExpuesta = 0.0;
			Double reservaTotal = 0.0; 
			Double porcReserva  = 0.0;
			
			//TODO Aplicar cálculo de reservas comerciales para la etapa 2
			//if(baseComercial.getEtapa().equals(2L)){
			if(eprcComercial.getEtapaActual().equals(2)){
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
				Date fechaFin = null;
				DateFormat formatter;
				formatter = new SimpleDateFormat("yyyy-MM-dd");
				fechaFin = (Date) formatter.parse(baseComercial.getFechaVencimiento().substring(0, 10));
				n = FechaUtil.diferenciaDias(fechaFin, new Date())/365.25;
				
				if(n < 1.0){
					n = 1.0;
				}
				
				pagoTeoricoAnual = ei * (100 + baseComercial.getTasaInteres()) * ((1 - Math.pow((100 + baseComercial.getTasaInteres()), -1))/(1 - Math.pow((100 + baseComercial.getTasaInteres()), -n)));
								
				//spAjustada = 1 - (recuperacion/ei);
				
				reservaVidaCompleta_1_1 = (eprcComercialPi.getPi() * eprcComercialSp.getSpAjustada() * ei)/(100 + baseComercial.getTasaInteres());
				reservaVidaCompleta_1_2 = (1 - Math.pow(1 - eprcComercialPi.getPi(), n))/ eprcComercialPi.getPi();
				reservaVidaCompleta_1_0 = reservaVidaCompleta_1_1 * reservaVidaCompleta_1_2;

				reservaVidaCompleta_2_1 = (eprcComercialPi.getPi() * eprcComercialSp.getSpAjustada() * pagoTeoricoAnual)/(baseComercial.getTasaInteres() * (100 + baseComercial.getTasaInteres()));
				reservaVidaCompleta_2_0 = reservaVidaCompleta_2_1 * reservaVidaCompleta_1_2;
				
				reservaVidaCompleta_3_1 = (eprcComercialPi.getPi() * eprcComercialSp.getSpAjustada() * pagoTeoricoAnual)/(baseComercial.getTasaInteres() * (baseComercial.getTasaInteres() + eprcComercialPi.getPi()));
				reservaVidaCompleta_3_2 = 1 - Math.pow(((1 - eprcComercialPi.getPi())/(100 + baseComercial.getTasaInteres())), n);
				reservaVidaCompleta_3_0 = reservaVidaCompleta_3_1 * reservaVidaCompleta_3_2;
				
				reservaVidaCompleta = reservaVidaCompleta_1_0 - reservaVidaCompleta_2_0 + reservaVidaCompleta_3_0;
				
				//PREGUNTAR A BENJA EL VALOR DE EI
				reservaCubierta = eprcComercialPi.getPi() * (eprcComercialSp.getSpCubierta() * ei);
				reservaExpuesta = eprcComercialPi.getPi() * (eprcComercialSp.getSpExpuesta() * ei);
				
				reservaTotal = reservaCubierta + reservaExpuesta; 
				
				reservaTotal = Math.max(reservaTotal, reservaVidaCompleta);
				
			}
			
			
			else if(baseComercial.getRecibosImpagados() >= 18){
				reservaCubierta = eprcComercialPi.getPi() * (1.0 * eprcComercialSp.getMontoCubierto());
				reservaExpuesta = eprcComercialPi.getPi() * (1.0 * eprcComercialSp.getMontoExpuesto());
			}else{
				reservaCubierta = eprcComercialPi.getPi() * (SP_CUBIERTO * eprcComercialSp.getMontoCubierto());
				reservaExpuesta = eprcComercialPi.getPi() * (SP_EXPUESTO * eprcComercialSp.getMontoExpuesto());
			}
			
			reservaTotal = reservaCubierta + reservaExpuesta; 
			porcReserva  = reservaTotal / baseComercial.getCARTERA_TOTAL();
			
//			FmatfTEprcComercial eprcComercial = new FmatfTEprcComercial();
//			eprcComercial.setId(new FmatfTEprcComercialId(idPeriodo, baseComercial.getIdOper()));
			
			Short atrasos = null;
			if (cveAtrasos != null) {
				atrasos = cveAtrasos.shortValue();	
			}
			eprcComercial.setCveAtrasos(atrasos);
			
			Integer recibosImpagados = null;
			if (baseComercial.getRecibosImpagados() != null) {
				recibosImpagados = baseComercial.getRecibosImpagados().intValue();	
			}			
			eprcComercial.setRecibosImpagados(recibosImpagados);
			
			eprcComercial.setFmatfTEprcComercialPi(eprcComercialPi);
			eprcComercial.setMontoReserva(reservaTotal);
			eprcComercial.setNumContratos(baseComercial.getNUM_CREDITOS().doubleValue());
			eprcComercial.setOperaciones(new Operaciones(baseComercial.getIdOper()));
			eprcComercial.setReserva(porcReserva);
			eprcComercial.setSaldoCartera(ei);
			eprcComercial.setRevocable("SI");
			eprcComercial.setCatPeriodosContables(new CatPeriodosContables(idPeriodo));
			eprcComercial.setConsecutivo(consecutivo.shortValue());
			eprcComercial.setPlazo(baseComercial.getPLAZO().shortValue());
			eprcComercial.setFmatfTCatClasifEntidades(new FmatfTCatClasifEntidades(idTamanio.longValue()));
			eprcComercial.setUdi(baseComercial.getUdi());			
			eprcComercialSp.setFmatfTEprcComercial(eprcComercial);
			
			eprcComercial.setDiasAtraso(baseComercial.getDiasAtraso());
			SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd"); 
			Date fechaVtoActual = formato.parse(baseComercial.getFechaVtoActual().substring(0, 10));
			Date fechaVtoPago = formato.parse(baseComercial.getFechaVtoPago().substring(0, 10));
			eprcComercial.setFechaVtoActual(fechaVtoActual);
			eprcComercial.setFechaVtoPago(fechaVtoPago);			
			
			guardar(eprcComercialPi);
			guardar(eprcComercial);
			guardar(eprcComercialSp);
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","guardar calculo de reservas cartera comercial");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.calculo.EPRCConsumoService#guardarCaculoReserva(double, double, double, java.lang.Long, double, double)
	 */
	@Override
	public void guardarReservaComercialIpaf(final Long idPeriodo, final Date fechaFinPeriodo, final Integer consecutivo, final SqlEPRCBaseComercial baseComercial) throws FinanMadridException {
		log.debug("Guardando calculo de reservas cartera comercial IPANEMA FN...");
		try {
			System.out.println("CONTRATO: "+baseComercial.getIdOper());
			if(baseComercial.getIdOper().equals(48438L)) {
				System.out.println("CHECAR ERROR");
			}
			Double ventasAnualizadas = calcularVentasAnualizadas(baseComercial);
			
			// Menor a 14 000 000 de UDIS
			Integer idTamanio = 1; 
			if (baseComercial.getFECHA_EDO_FINAN() != null && FechaUtil.diferenciaMeses(baseComercial.getFECHA_EDO_FINAN(), fechaFinPeriodo) <= 18) {
				idTamanio = calcularTamanio(ventasAnualizadas, baseComercial.getUdi());
			}
			
			Integer cveAtrasos = obtenerClaveAtrasos(baseComercial.getBK12_CLEAN(),baseComercial.getRecibosImpagados());
			
			Double ei = baseComercial.getCARTERA_TOTAL();
			
			//TODO Cambiar el cálculo de la PI
			FmatfTEprcIpanFnComPi eprcComercialPi = calcularIpanFnPI(idTamanio, ventasAnualizadas, cveAtrasos, baseComercial);
	
			FmatfTEprcIpanFnCom eprcComercial = new FmatfTEprcIpanFnCom();
			eprcComercial.setId(new FmatfTEprcIpanFnComId(idPeriodo, baseComercial.getIdOper()));			
			
			//TODO Cálcular Etapa Actual y Anterior
			//if(atr > )
			FmatfTEprcIpanFnCom eprcCom = (FmatfTEprcIpanFnCom) findUniqueByProperties(FmatfTEprcIpanFnCom.class, "id.idOper = ? and catPeriodosContables.idPeriodo = ? - 1L", baseComercial.getIdOper(), idPeriodo);
			
			if(eprcCom != null){
				if(eprcCom.getEtapaActual() != null && eprcCom.getEtapaAnterior() != null){

					if(baseComercial.getRecibosImpagados() >= 0 && baseComercial.getRecibosImpagados() < 2){
							
						if(baseComercial.getRecibosImpagados() == 1 && (eprcCom.getEtapaActual() == 2 || eprcCom.getEtapaActual() == 3)){
							if(eprcCom.getEtapaActual() == 2){
								eprcComercial.setEtapaActual(2);
							}else{
								eprcComercial.setEtapaActual(3);
							}
						}else{
							eprcComercial.setEtapaActual(1);
						}
							
					}else if(baseComercial.getRecibosImpagados() >= 2 && baseComercial.getRecibosImpagados() < 4){
						eprcComercial.setEtapaActual(2);
					}else if(baseComercial.getRecibosImpagados() > 3){
						eprcComercial.setEtapaActual(3);
					}

					if(baseComercial.getDiasAtraso() >= 90){
						eprcComercial.setEtapaActual(3);
					}
					
					eprcComercial.setEtapaAnterior(eprcCom.getEtapaActual()); //Se asigna la etapa actual de periodo pasado a la etapa anterior del periodo actual
						
				}else{
						
					if(baseComercial.getRecibosImpagados() >= 0 && baseComercial.getRecibosImpagados() < 2){
						eprcComercial.setEtapaActual(1);
					}else if(baseComercial.getRecibosImpagados() >= 2 && baseComercial.getRecibosImpagados() < 4){
						eprcComercial.setEtapaActual(2);
					}else if(baseComercial.getRecibosImpagados() > 3){
						eprcComercial.setEtapaActual(3);
					}					
						
					eprcComercial.setEtapaAnterior(0);
				}
			}else{
				eprcComercial.setEtapaActual(1);				
				eprcComercial.setEtapaAnterior(0);
			}			
			
			FmatfTEprcIpanFnComSp eprcComercialSp = calcularSPIpaf(baseComercial.getCARTERA_TOTAL(), baseComercial.getVALOR_BIEN(), baseComercial.getRecibosImpagados());
			eprcComercialSp.setId(new FmatfTEprcIpanFnComSpId(idPeriodo, baseComercial.getIdOper()));
			
			Double reservaCubierta = 0.0;
			Double reservaExpuesta = 0.0;
			Double reservaTotal = 0.0; 
			Double porcReserva  = 0.0;
			
			//TODO Aplicar cálculo de reservas comerciales para la etapa 2
			//if(baseComercial.getEtapa().equals(2L)){
			if(eprcComercial.getEtapaActual().equals(2)){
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
				Date fechaFin = null;
				DateFormat formatter;
				formatter = new SimpleDateFormat("yyyy-MM-dd");
				fechaFin = (Date) formatter.parse(baseComercial.getFechaVencimiento().substring(0, 10));
				n = FechaUtil.diferenciaDias(fechaFin, new Date())/365.25;
				
				if(n < 1.0){
					n = 1.0;
				}
				
				pagoTeoricoAnual = ei * (100 + baseComercial.getTasaInteres()) * ((1 - Math.pow((100 + baseComercial.getTasaInteres()), -1))/(1 - Math.pow((100 + baseComercial.getTasaInteres()), -n)));
								
				//spAjustada = 1 - (recuperacion/ei);
				
				reservaVidaCompleta_1_1 = (eprcComercialPi.getPi() * eprcComercialSp.getSpAjustada() * ei)/(100 + baseComercial.getTasaInteres());
				reservaVidaCompleta_1_2 = (1 - Math.pow(1 - eprcComercialPi.getPi(), n))/ eprcComercialPi.getPi();
				reservaVidaCompleta_1_0 = reservaVidaCompleta_1_1 * reservaVidaCompleta_1_2;

				reservaVidaCompleta_2_1 = (eprcComercialPi.getPi() * eprcComercialSp.getSpAjustada() * pagoTeoricoAnual)/(baseComercial.getTasaInteres() * (100 + baseComercial.getTasaInteres()));
				reservaVidaCompleta_2_0 = reservaVidaCompleta_2_1 * reservaVidaCompleta_1_2;
				
				reservaVidaCompleta_3_1 = (eprcComercialPi.getPi() * eprcComercialSp.getSpAjustada() * pagoTeoricoAnual)/(baseComercial.getTasaInteres() * (baseComercial.getTasaInteres() + eprcComercialPi.getPi()));
				reservaVidaCompleta_3_2 = 1 - Math.pow(((1 - eprcComercialPi.getPi())/(100 + baseComercial.getTasaInteres())), n);
				reservaVidaCompleta_3_0 = reservaVidaCompleta_3_1 * reservaVidaCompleta_3_2;
				
				reservaVidaCompleta = reservaVidaCompleta_1_0 - reservaVidaCompleta_2_0 + reservaVidaCompleta_3_0;
				
				//PREGUNTAR A BENJA EL VALOR DE EI
				reservaCubierta = eprcComercialPi.getPi() * (eprcComercialSp.getSpCubierta() * ei);
				reservaExpuesta = eprcComercialPi.getPi() * (eprcComercialSp.getSpExpuesta() * ei);
				
				reservaTotal = reservaCubierta + reservaExpuesta; 
				
				reservaTotal = Math.max(reservaTotal, reservaVidaCompleta);
				
			}
			
			
			else if(baseComercial.getRecibosImpagados() >= 18){
				reservaCubierta = eprcComercialPi.getPi() * (1.0 * eprcComercialSp.getMontoCubierto());
				reservaExpuesta = eprcComercialPi.getPi() * (1.0 * eprcComercialSp.getMontoExpuesto());
			}else{
				reservaCubierta = eprcComercialPi.getPi() * (SP_CUBIERTO * eprcComercialSp.getMontoCubierto());
				reservaExpuesta = eprcComercialPi.getPi() * (SP_EXPUESTO * eprcComercialSp.getMontoExpuesto());
			}
			
			reservaTotal = reservaCubierta + reservaExpuesta; 
			porcReserva  = reservaTotal / baseComercial.getCARTERA_TOTAL();
			
//			FmatfTEprcComercial eprcComercial = new FmatfTEprcComercial();
//			eprcComercial.setId(new FmatfTEprcComercialId(idPeriodo, baseComercial.getIdOper()));
			
			Short atrasos = null;
			if (cveAtrasos != null) {
				atrasos = cveAtrasos.shortValue();	
			}
			eprcComercial.setCveAtrasos(atrasos);
			
			Integer recibosImpagados = null;
			if (baseComercial.getRecibosImpagados() != null) {
				recibosImpagados = baseComercial.getRecibosImpagados().intValue();	
			}			
			eprcComercial.setRecibosImpagados(recibosImpagados);
			
			eprcComercial.setFmatfTEprcComercialPi(eprcComercialPi);
			eprcComercial.setMontoReserva(reservaTotal);
			eprcComercial.setNumContratos(baseComercial.getNUM_CREDITOS().doubleValue());
			eprcComercial.setOperaciones(new Operaciones(baseComercial.getIdOper()));
			eprcComercial.setReserva(porcReserva);
			eprcComercial.setSaldoCartera(ei);
			eprcComercial.setRevocable("SI");
			eprcComercial.setCatPeriodosContables(new CatPeriodosContables(idPeriodo));
			eprcComercial.setConsecutivo(consecutivo.shortValue());
			eprcComercial.setPlazo(baseComercial.getPLAZO().shortValue());
			eprcComercial.setFmatfTCatClasifEntidades(new FmatfTCatClasifEntidades(idTamanio.longValue()));
			eprcComercial.setUdi(baseComercial.getUdi());			
			eprcComercialSp.setFmatfTEprcComercial(eprcComercial);
			
			eprcComercial.setDiasAtraso(baseComercial.getDiasAtraso());
			SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd"); 
			Date fechaVtoActual = formato.parse(baseComercial.getFechaVtoActual().substring(0, 10));
			Date fechaVtoPago = formato.parse(baseComercial.getFechaVtoPago().substring(0, 10));
			eprcComercial.setFechaVtoActual(fechaVtoActual);
			eprcComercial.setFechaVtoPago(fechaVtoPago);			
			
			guardar(eprcComercialPi);
			guardar(eprcComercial);
			guardar(eprcComercialSp);
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","guardar calculo de reservas cartera comercial");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.calculo.EPRCConsumoService#guardarCaculoReserva(double, double, double, java.lang.Long, double, double)
	 */
	@Override
	public void guardarReservaComercialIpac(final Long idPeriodo, final Date fechaFinPeriodo, final Integer consecutivo, final SqlEPRCBaseComercial baseComercial) throws FinanMadridException {
		log.debug("Guardando calculo de reservas cartera comercial IPANEMA FN...");
		try {
			System.out.println("CONTRATO: "+baseComercial.getIdOper());
			if(baseComercial.getIdOper().equals(48438L)) {
				System.out.println("CHECAR ERROR");
			}
			Double ventasAnualizadas = calcularVentasAnualizadas(baseComercial);
			
			// Menor a 14 000 000 de UDIS
			Integer idTamanio = 1; 
			if (baseComercial.getFECHA_EDO_FINAN() != null && FechaUtil.diferenciaMeses(baseComercial.getFECHA_EDO_FINAN(), fechaFinPeriodo) <= 18) {
				idTamanio = calcularTamanio(ventasAnualizadas, baseComercial.getUdi());
			}
			
			Integer cveAtrasos = obtenerClaveAtrasos(baseComercial.getBK12_CLEAN(),baseComercial.getRecibosImpagados());
			
			Double ei = baseComercial.getCARTERA_TOTAL();
			
			//TODO Cambiar el cálculo de la PI
			FmatfTEprcIpanCiComPi eprcComercialPi = calcularIpanCiPI(idTamanio, ventasAnualizadas, cveAtrasos, baseComercial);
	
			FmatfTEprcIpanCiCom eprcComercial = new FmatfTEprcIpanCiCom();
			eprcComercial.setId(new FmatfTEprcIpanCiComId(idPeriodo, baseComercial.getIdOper()));			
			
			//TODO Cálcular Etapa Actual y Anterior
			//if(atr > )
			FmatfTEprcIpanCiCom eprcCom = (FmatfTEprcIpanCiCom) findUniqueByProperties(FmatfTEprcIpanCiCom.class, "id.idOper = ? and catPeriodosContables.idPeriodo = ? - 1L", baseComercial.getIdOper(), idPeriodo);
			
			if(eprcCom != null){
				if(eprcCom.getEtapaActual() != null && eprcCom.getEtapaAnterior() != null){

					if(baseComercial.getRecibosImpagados() >= 0 && baseComercial.getRecibosImpagados() < 2){
							
						if(baseComercial.getRecibosImpagados() == 1 && (eprcCom.getEtapaActual() == 2 || eprcCom.getEtapaActual() == 3)){
							if(eprcCom.getEtapaActual() == 2){
								eprcComercial.setEtapaActual(2);
							}else{
								eprcComercial.setEtapaActual(3);
							}
						}else{
							eprcComercial.setEtapaActual(1);
						}
							
					}else if(baseComercial.getRecibosImpagados() >= 2 && baseComercial.getRecibosImpagados() < 4){
						eprcComercial.setEtapaActual(2);
					}else if(baseComercial.getRecibosImpagados() > 3){
						eprcComercial.setEtapaActual(3);
					}

					if(baseComercial.getDiasAtraso() >= 90){
						eprcComercial.setEtapaActual(3);
					}
					
					eprcComercial.setEtapaAnterior(eprcCom.getEtapaActual()); //Se asigna la etapa actual de periodo pasado a la etapa anterior del periodo actual
						
				}else{
						
					if(baseComercial.getRecibosImpagados() >= 0 && baseComercial.getRecibosImpagados() < 2){
						eprcComercial.setEtapaActual(1);
					}else if(baseComercial.getRecibosImpagados() >= 2 && baseComercial.getRecibosImpagados() < 4){
						eprcComercial.setEtapaActual(2);
					}else if(baseComercial.getRecibosImpagados() > 3){
						eprcComercial.setEtapaActual(3);
					}					
						
					eprcComercial.setEtapaAnterior(0);
				}
			}else{
				eprcComercial.setEtapaActual(1);				
				eprcComercial.setEtapaAnterior(0);
			}			
			
			FmatfTEprcIpanCiComSp eprcComercialSp = calcularSPIpac(baseComercial.getCARTERA_TOTAL(), baseComercial.getVALOR_BIEN(), baseComercial.getRecibosImpagados());
			eprcComercialSp.setId(new FmatfTEprcIpanCiComSpId(idPeriodo, baseComercial.getIdOper()));
			
			Double reservaCubierta = 0.0;
			Double reservaExpuesta = 0.0;
			Double reservaTotal = 0.0; 
			Double porcReserva  = 0.0;
			
			//TODO Aplicar cálculo de reservas comerciales para la etapa 2
			//if(baseComercial.getEtapa().equals(2L)){
			if(eprcComercial.getEtapaActual().equals(2)){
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
				Date fechaFin = null;
				DateFormat formatter;
				formatter = new SimpleDateFormat("yyyy-MM-dd");
				fechaFin = (Date) formatter.parse(baseComercial.getFechaVencimiento().substring(0, 10));
				n = FechaUtil.diferenciaDias(fechaFin, new Date())/365.25;
				
				if(n < 1.0){
					n = 1.0;
				}
				
				pagoTeoricoAnual = ei * (100 + baseComercial.getTasaInteres()) * ((1 - Math.pow((100 + baseComercial.getTasaInteres()), -1))/(1 - Math.pow((100 + baseComercial.getTasaInteres()), -n)));
								
				//spAjustada = 1 - (recuperacion/ei);
				
				reservaVidaCompleta_1_1 = (eprcComercialPi.getPi() * eprcComercialSp.getSpAjustada() * ei)/(100 + baseComercial.getTasaInteres());
				reservaVidaCompleta_1_2 = (1 - Math.pow(1 - eprcComercialPi.getPi(), n))/ eprcComercialPi.getPi();
				reservaVidaCompleta_1_0 = reservaVidaCompleta_1_1 * reservaVidaCompleta_1_2;

				reservaVidaCompleta_2_1 = (eprcComercialPi.getPi() * eprcComercialSp.getSpAjustada() * pagoTeoricoAnual)/(baseComercial.getTasaInteres() * (100 + baseComercial.getTasaInteres()));
				reservaVidaCompleta_2_0 = reservaVidaCompleta_2_1 * reservaVidaCompleta_1_2;
				
				reservaVidaCompleta_3_1 = (eprcComercialPi.getPi() * eprcComercialSp.getSpAjustada() * pagoTeoricoAnual)/(baseComercial.getTasaInteres() * (baseComercial.getTasaInteres() + eprcComercialPi.getPi()));
				reservaVidaCompleta_3_2 = 1 - Math.pow(((1 - eprcComercialPi.getPi())/(100 + baseComercial.getTasaInteres())), n);
				reservaVidaCompleta_3_0 = reservaVidaCompleta_3_1 * reservaVidaCompleta_3_2;
				
				reservaVidaCompleta = reservaVidaCompleta_1_0 - reservaVidaCompleta_2_0 + reservaVidaCompleta_3_0;
				
				//PREGUNTAR A BENJA EL VALOR DE EI
				reservaCubierta = eprcComercialPi.getPi() * (eprcComercialSp.getSpCubierta() * ei);
				reservaExpuesta = eprcComercialPi.getPi() * (eprcComercialSp.getSpExpuesta() * ei);
				
				reservaTotal = reservaCubierta + reservaExpuesta; 
				
				reservaTotal = Math.max(reservaTotal, reservaVidaCompleta);
				
			}
			
			
			else if(baseComercial.getRecibosImpagados() >= 18){
				reservaCubierta = eprcComercialPi.getPi() * (1.0 * eprcComercialSp.getMontoCubierto());
				reservaExpuesta = eprcComercialPi.getPi() * (1.0 * eprcComercialSp.getMontoExpuesto());
			}else{
				reservaCubierta = eprcComercialPi.getPi() * (SP_CUBIERTO * eprcComercialSp.getMontoCubierto());
				reservaExpuesta = eprcComercialPi.getPi() * (SP_EXPUESTO * eprcComercialSp.getMontoExpuesto());
			}
			
			reservaTotal = reservaCubierta + reservaExpuesta; 
			porcReserva  = reservaTotal / baseComercial.getCARTERA_TOTAL();
			
//			FmatfTEprcComercial eprcComercial = new FmatfTEprcComercial();
//			eprcComercial.setId(new FmatfTEprcComercialId(idPeriodo, baseComercial.getIdOper()));
			
			Short atrasos = null;
			if (cveAtrasos != null) {
				atrasos = cveAtrasos.shortValue();	
			}
			eprcComercial.setCveAtrasos(atrasos);
			
			Integer recibosImpagados = null;
			if (baseComercial.getRecibosImpagados() != null) {
				recibosImpagados = baseComercial.getRecibosImpagados().intValue();	
			}			
			eprcComercial.setRecibosImpagados(recibosImpagados);
			
			eprcComercial.setFmatfTEprcComercialPi(eprcComercialPi);
			eprcComercial.setMontoReserva(reservaTotal);
			eprcComercial.setNumContratos(baseComercial.getNUM_CREDITOS().doubleValue());
			eprcComercial.setOperaciones(new Operaciones(baseComercial.getIdOper()));
			eprcComercial.setReserva(porcReserva);
			eprcComercial.setSaldoCartera(ei);
			eprcComercial.setRevocable("SI");
			eprcComercial.setCatPeriodosContables(new CatPeriodosContables(idPeriodo));
			eprcComercial.setConsecutivo(consecutivo.shortValue());
			eprcComercial.setPlazo(baseComercial.getPLAZO().shortValue());
			eprcComercial.setFmatfTCatClasifEntidades(new FmatfTCatClasifEntidades(idTamanio.longValue()));
			eprcComercial.setUdi(baseComercial.getUdi());			
			eprcComercialSp.setFmatfTEprcComercial(eprcComercial);
			
			eprcComercial.setDiasAtraso(baseComercial.getDiasAtraso());
			SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd"); 
			Date fechaVtoActual = formato.parse(baseComercial.getFechaVtoActual().substring(0, 10));
			Date fechaVtoPago = formato.parse(baseComercial.getFechaVtoPago().substring(0, 10));
			eprcComercial.setFechaVtoActual(fechaVtoActual);
			eprcComercial.setFechaVtoPago(fechaVtoPago);			
			
			guardar(eprcComercialPi);
			guardar(eprcComercial);
			guardar(eprcComercialSp);
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","guardar calculo de reservas cartera comercial");
		}
	}
	
	/*
	 * Validación de atrasos en cartera FMM y en Buro
	 * 
	 * Buro califica (BK12_CLEAN): 1 - No tiene atrasos; 0 - Con atrasos
	 * Clave siafa (cveAtrasos): 1 - Con atrasos; 2 - No tiene atrasos
	 * 
	 */
	private Integer obtenerClaveAtrasos(Double cveCleanBuroCalifica, Long recibosImpagados) throws FinanMadridException {
		try {
			Integer cveAtrasos = null;

			
			if (recibosImpagados <= 0) {
						
				// Se validan atrassos en Buro
				if (Double.valueOf(1.0).equals(cveCleanBuroCalifica)) {
					cveAtrasos = 1;	
				} else if (Double.valueOf(0).equals(cveCleanBuroCalifica)) {
					cveAtrasos = 2;	
				} 
				
			} else {
				cveAtrasos = 2;
			}
			
			return cveAtrasos;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","calcular tamaño de empresa");
		}
	}
	
	
	/**
	 * 
	 * @param ventasAnualizadas
	 * @param udi
	 * @return
	 * @throws FinanMadridException
	 */
	private Integer calcularTamanio(Double ventasAnualizadas, final double udi) throws FinanMadridException {
		log.debug("Calculando tamañ de empresa...");
		try {
			
			Double ventasEnUDIS = ventasAnualizadas / udi;
			Integer cveTamanio = tabuladorEPRCManejador.evaluarTabuladorInf(TipoCartera.COMERCIAL.getId(), 40L, null, ventasEnUDIS);
			
			return cveTamanio;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","calcular tamaño de empresa");
		}
	}
	
	/**
	 * 
	 * @param baseComercial
	 * @return
	 * @throws FinanMadridException
	 */
	public double calcularVentasAnualizadas(SqlEPRCBaseComercial baseComercial)  throws FinanMadridException {
		log.debug("Calculando ventas anualizadas...");
		try {
			Double ventasAnualizadas= baseComercial.getVENTAS_ANUALES();
			if(ventasAnualizadas != null) {
				if(baseComercial.getFECHA_EDO_FINAN() != null) {
					Integer mes = FechaUtil.obtenerMes(baseComercial.getFECHA_EDO_FINAN());
					ventasAnualizadas = baseComercial.getVENTAS_ANUALES() * (mes.doubleValue()/ 12.0);
				}
				else {
					ventasAnualizadas = 1000000.0;
				}
			}else {
				ventasAnualizadas = 1000000.0;
			}

			return ventasAnualizadas;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","calcular Probabilidad de Incumplimiento");
		}
		
	}
	
	/**
	 *  Tipo Garantia - No Financiera
	 *  SubTipo Garantia - Bienes Muebles
	 * @return
	 * @throws FinanMadridException
	 */
	private FmatfTEprcComercialSp calcularSP(Double carteraTotal, Double valorFactura, Long impagados) throws FinanMadridException {
		log.debug("Calculando Severidad de la Perdida...");
		//TODO Validar cuando tenga de 18 recibos impagados para arriba
		try {
			Double montoCubierto = 0.0;
			
			Double minimoCobertura = 0.3;
			Double nivelPaReconSobreCob = 1.4;
			
			Double cobertura = valorFactura/carteraTotal;
			
			if (cobertura > minimoCobertura) {
				montoCubierto = valorFactura/nivelPaReconSobreCob;
				if (montoCubierto > carteraTotal) {
					montoCubierto = carteraTotal;
				}
			}
			
			Double montoExpuesto = carteraTotal - montoCubierto;
			Double recuperacion = 0.0;
			
			//if(impagados >= 18){
			//	recuperacion = montoCubierto * (1 - 1)  + (montoExpuesto * (1 - 1));
			//}else{
			recuperacion = montoCubierto * (1 - SP_CUBIERTO)  + (montoExpuesto * (1 - SP_EXPUESTO));
			//}
			
			
			Double spAjustada = 0.0;
			if (carteraTotal > 0){
				spAjustada = 1 - (recuperacion/carteraTotal);
			}
			
			Double spInicial = 0.45;
			if(impagados >= 4 && impagados <= 7){
				spInicial = 0.45;
			}else if(impagados > 7 && impagados <= 10){
				spInicial = 0.55;
			}else if(impagados > 10 && impagados <= 13){
				spInicial = 0.62;
			}else if(impagados > 13 && impagados <= 16){
				spInicial = 0.66;
			}else if(impagados > 16 && impagados <= 19){
				spInicial = 0.72;
			}else if(impagados > 19 && impagados <= 22){
				spInicial = 0.75;
			}else if(impagados > 22 && impagados <= 25){
				spInicial = 0.78;
			}else if(impagados > 25 && impagados <= 28){
				spInicial = 0.81;
			}else if(impagados > 28 && impagados <= 31){
				spInicial = 0.88;
			}else if(impagados > 31 && impagados <= 34){
				spInicial = 0.91;
			}else if(impagados > 34 && impagados <= 37){
				spInicial = 0.94;
			}else if(impagados > 37 && impagados <= 40){
				spInicial = 0.96;
			}else if(impagados > 40){
				spInicial = 1.0;
			} 
			
			Double sp = spAjustada;
			if (spAjustada > spInicial) {
				sp = spInicial;
			}
			  
			FmatfTEprcComercialSp eprcComercialSp = new FmatfTEprcComercialSp();
			eprcComercialSp.setEi(carteraTotal);
			eprcComercialSp.setMontoCubierto(montoCubierto);
			eprcComercialSp.setMontoExpuesto(montoExpuesto);
			eprcComercialSp.setCobertura(cobertura);
			
			if(impagados >= 18){
				eprcComercialSp.setSpInicial(1.0);
				eprcComercialSp.setSpCubierta(1.0);
				eprcComercialSp.setSpExpuesta(1.0);			
				eprcComercialSp.setSpAjustada(1.0);
				eprcComercialSp.setSp(1.0);
			}else{
				eprcComercialSp.setSpInicial(spInicial);
				eprcComercialSp.setSpCubierta(SP_CUBIERTO);
				eprcComercialSp.setSpExpuesta(SP_EXPUESTO);			
				eprcComercialSp.setSpAjustada(spAjustada);
				eprcComercialSp.setSp(sp);
			}
			
			//eprcComercialSp.setSpInicial(spInicial);
			//eprcComercialSp.setSpCubierta(SP_CUBIERTO);
			//eprcComercialSp.setSpExpuesta(SP_EXPUESTO);			
			//eprcComercialSp.setSpAjustada(spAjustada);
			//eprcComercialSp.setSp(sp);
			eprcComercialSp.setRecuperacion(recuperacion);
			eprcComercialSp.setCobertura(cobertura);
			eprcComercialSp.setFmatfTCoberturaGarantia(new FmatfTCoberturaGarantia(10L));			
			
			return eprcComercialSp;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","calcular Probabilidad de Incumplimiento");
		}
	}
	
	/**
	 *  Tipo Garantia - No Financiera
	 *  SubTipo Garantia - Bienes Muebles
	 * @return
	 * @throws FinanMadridException
	 */
	private FmatfTEprcIpanFnComSp calcularSPIpaf(Double carteraTotal, Double valorFactura, Long impagados) throws FinanMadridException {
		log.debug("Calculando Severidad de la Perdida...");
		//TODO Validar cuando tenga de 18 recibos impagados para arriba
		try {
			Double montoCubierto = 0.0;
			
			Double minimoCobertura = 0.3;
			Double nivelPaReconSobreCob = 1.4;
			
			Double cobertura = valorFactura/carteraTotal;
			
			if (cobertura > minimoCobertura) {
				montoCubierto = valorFactura/nivelPaReconSobreCob;
				if (montoCubierto > carteraTotal) {
					montoCubierto = carteraTotal;
				}
			}
			
			Double montoExpuesto = carteraTotal - montoCubierto;
			Double recuperacion = 0.0;
			
			//if(impagados >= 18){
			//	recuperacion = montoCubierto * (1 - 1)  + (montoExpuesto * (1 - 1));
			//}else{
			recuperacion = montoCubierto * (1 - SP_CUBIERTO)  + (montoExpuesto * (1 - SP_EXPUESTO));
			//}
			
			
			Double spAjustada = 0.0;
			if (carteraTotal > 0){
				spAjustada = 1 - (recuperacion/carteraTotal);
			}
			
			Double spInicial = 0.45;
			if(impagados >= 4 && impagados <= 7){
				spInicial = 0.45;
			}else if(impagados > 7 && impagados <= 10){
				spInicial = 0.55;
			}else if(impagados > 10 && impagados <= 13){
				spInicial = 0.62;
			}else if(impagados > 13 && impagados <= 16){
				spInicial = 0.66;
			}else if(impagados > 16 && impagados <= 19){
				spInicial = 0.72;
			}else if(impagados > 19 && impagados <= 22){
				spInicial = 0.75;
			}else if(impagados > 22 && impagados <= 25){
				spInicial = 0.78;
			}else if(impagados > 25 && impagados <= 28){
				spInicial = 0.81;
			}else if(impagados > 28 && impagados <= 31){
				spInicial = 0.88;
			}else if(impagados > 31 && impagados <= 34){
				spInicial = 0.91;
			}else if(impagados > 34 && impagados <= 37){
				spInicial = 0.94;
			}else if(impagados > 37 && impagados <= 40){
				spInicial = 0.96;
			}else if(impagados > 40){
				spInicial = 1.0;
			} 
			
			Double sp = spAjustada;
			if (spAjustada > spInicial) {
				sp = spInicial;
			}
			  
			FmatfTEprcIpanFnComSp eprcComercialSp = new FmatfTEprcIpanFnComSp();
			eprcComercialSp.setEi(carteraTotal);
			eprcComercialSp.setMontoCubierto(montoCubierto);
			eprcComercialSp.setMontoExpuesto(montoExpuesto);
			eprcComercialSp.setCobertura(cobertura);
			
			if(impagados >= 18){
				eprcComercialSp.setSpInicial(1.0);
				eprcComercialSp.setSpCubierta(1.0);
				eprcComercialSp.setSpExpuesta(1.0);			
				eprcComercialSp.setSpAjustada(1.0);
				eprcComercialSp.setSp(1.0);
			}else{
				eprcComercialSp.setSpInicial(spInicial);
				eprcComercialSp.setSpCubierta(SP_CUBIERTO);
				eprcComercialSp.setSpExpuesta(SP_EXPUESTO);			
				eprcComercialSp.setSpAjustada(spAjustada);
				eprcComercialSp.setSp(sp);
			}
			
			//eprcComercialSp.setSpInicial(spInicial);
			//eprcComercialSp.setSpCubierta(SP_CUBIERTO);
			//eprcComercialSp.setSpExpuesta(SP_EXPUESTO);			
			//eprcComercialSp.setSpAjustada(spAjustada);
			//eprcComercialSp.setSp(sp);
			eprcComercialSp.setRecuperacion(recuperacion);
			eprcComercialSp.setCobertura(cobertura);
			eprcComercialSp.setFmatfTCoberturaGarantia(new FmatfTCoberturaGarantia(10L));			
			
			return eprcComercialSp;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","calcular Probabilidad de Incumplimiento");
		}
	}
	
	/**
	 *  Tipo Garantia - No Financiera
	 *  SubTipo Garantia - Bienes Muebles
	 * @return
	 * @throws FinanMadridException
	 */
	private FmatfTEprcIpanCiComSp calcularSPIpac(Double carteraTotal, Double valorFactura, Long impagados) throws FinanMadridException {
		log.debug("Calculando Severidad de la Perdida...");
		//TODO Validar cuando tenga de 18 recibos impagados para arriba
		try {
			Double montoCubierto = 0.0;
			
			Double minimoCobertura = 0.3;
			Double nivelPaReconSobreCob = 1.4;
			
			Double cobertura = valorFactura/carteraTotal;
			
			if (cobertura > minimoCobertura) {
				montoCubierto = valorFactura/nivelPaReconSobreCob;
				if (montoCubierto > carteraTotal) {
					montoCubierto = carteraTotal;
				}
			}
			
			Double montoExpuesto = carteraTotal - montoCubierto;
			Double recuperacion = 0.0;
			
			//if(impagados >= 18){
			//	recuperacion = montoCubierto * (1 - 1)  + (montoExpuesto * (1 - 1));
			//}else{
			recuperacion = montoCubierto * (1 - SP_CUBIERTO)  + (montoExpuesto * (1 - SP_EXPUESTO));
			//}
			
			
			Double spAjustada = 0.0;
			if (carteraTotal > 0){
				spAjustada = 1 - (recuperacion/carteraTotal);
			}
			
			Double spInicial = 0.45;
			if(impagados >= 4 && impagados <= 7){
				spInicial = 0.45;
			}else if(impagados > 7 && impagados <= 10){
				spInicial = 0.55;
			}else if(impagados > 10 && impagados <= 13){
				spInicial = 0.62;
			}else if(impagados > 13 && impagados <= 16){
				spInicial = 0.66;
			}else if(impagados > 16 && impagados <= 19){
				spInicial = 0.72;
			}else if(impagados > 19 && impagados <= 22){
				spInicial = 0.75;
			}else if(impagados > 22 && impagados <= 25){
				spInicial = 0.78;
			}else if(impagados > 25 && impagados <= 28){
				spInicial = 0.81;
			}else if(impagados > 28 && impagados <= 31){
				spInicial = 0.88;
			}else if(impagados > 31 && impagados <= 34){
				spInicial = 0.91;
			}else if(impagados > 34 && impagados <= 37){
				spInicial = 0.94;
			}else if(impagados > 37 && impagados <= 40){
				spInicial = 0.96;
			}else if(impagados > 40){
				spInicial = 1.0;
			} 
			
			Double sp = spAjustada;
			if (spAjustada > spInicial) {
				sp = spInicial;
			}
			  
			FmatfTEprcIpanCiComSp eprcComercialSp = new FmatfTEprcIpanCiComSp();
			eprcComercialSp.setEi(carteraTotal);
			eprcComercialSp.setMontoCubierto(montoCubierto);
			eprcComercialSp.setMontoExpuesto(montoExpuesto);
			eprcComercialSp.setCobertura(cobertura);
			
			if(impagados >= 18){
				eprcComercialSp.setSpInicial(1.0);
				eprcComercialSp.setSpCubierta(1.0);
				eprcComercialSp.setSpExpuesta(1.0);			
				eprcComercialSp.setSpAjustada(1.0);
				eprcComercialSp.setSp(1.0);
			}else{
				eprcComercialSp.setSpInicial(spInicial);
				eprcComercialSp.setSpCubierta(SP_CUBIERTO);
				eprcComercialSp.setSpExpuesta(SP_EXPUESTO);			
				eprcComercialSp.setSpAjustada(spAjustada);
				eprcComercialSp.setSp(sp);
			}
			
			//eprcComercialSp.setSpInicial(spInicial);
			//eprcComercialSp.setSpCubierta(SP_CUBIERTO);
			//eprcComercialSp.setSpExpuesta(SP_EXPUESTO);			
			//eprcComercialSp.setSpAjustada(spAjustada);
			//eprcComercialSp.setSp(sp);
			eprcComercialSp.setRecuperacion(recuperacion);
			eprcComercialSp.setCobertura(cobertura);
			eprcComercialSp.setFmatfTCoberturaGarantia(new FmatfTCoberturaGarantia(10L));			
			
			return eprcComercialSp;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","calcular Probabilidad de Incumplimiento");
		}
	}
	
	/**
	 * 
	 * @param idTamanio
	 * @param ventasAnualizadas
	 * @param baseComercial
	 * @return
	 * @throws FinanMadridException
	 */
	public FmatfTEprcComercialPi calcularPI(final Integer idTamanio, final Double ventasAnualizadas, final Integer cveAtrasos, final SqlEPRCBaseComercial baseComercial) throws FinanMadridException {
		log.debug("Calculando Probabilidad de Incumplimiento...");
		try {
			FmatfTEprcComercialPi eprcComercialPi = new finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcComercialPi();
			
			Integer puntajeCuantitativo = calcularPuntajeCuantitativo(idTamanio, ventasAnualizadas, cveAtrasos, baseComercial, eprcComercialPi);
			Integer puntajeCualitativo = calcularPuntajeCualitativo(idTamanio, baseComercial, eprcComercialPi);
			
			double porcentajeTamanio = 1;
			
			//Mediano
			if (Integer.valueOf(112).equals(idTamanio)) {
				porcentajeTamanio = 0.85;
			} else if (Long.valueOf(113).equals(idTamanio)) {
				porcentajeTamanio = 0.65;
			}
			
			Double puntajeTotal =  (porcentajeTamanio * puntajeCuantitativo) + ((1-porcentajeTamanio)*puntajeCualitativo);
			puntajeTotal = Math.floor(puntajeTotal);
			eprcComercialPi.setPuntajeTotal(puntajeTotal);
			
			//TODO Buscar etapa del contrato, si es 1 o 2: Hacer calculo, si es 3 o tiene de 4 recibos impagados en adelante: pi = 1.0
			Operaciones op = (Operaciones) findById(baseComercial.getIdOper(), Operaciones.class);
			ProspectoOperaciones pros = (ProspectoOperaciones) findById(op.getProspectoOperaciones().getIdProsOper(), ProspectoOperaciones.class);
			//ProspectoOperaciones pros = (ProspectoOperaciones) findUniqueByProperty("idProsOper = ?", op.getProspectoOperaciones().getIdProsOper(), ProspectoOperaciones.class);
			Double e = null;
			Double pi = null;
			
			if(pros != null){
				if(baseComercial.getEtapa().equals(3L) || baseComercial.getRecibosImpagados() > 3 || baseComercial.getDiasAtraso() >= 90){
					pi = 1.0;
					eprcComercialPi.setPi(pi);
				}else{
					e = Math.exp(-(500-puntajeTotal)*(Math.log(2)/40));
					pi = 1 / (1+ e);
					eprcComercialPi.setPi(pi);					
				}
				/*if(pros.getCatStatusOperacion().getCveStatus().equals(8L)){
					pi = 1.0;
					eprcComercialPi.setPi(pi);
				}else{
					e = Math.exp(-(500-puntajeTotal)*(Math.log(2)/40));
					pi = 1 / (1+ e);
					eprcComercialPi.setPi(pi);
				}*/
				
			}
			
			//Double e = Math.exp(-(500-puntajeTotal)*(Math.log(2)/40));
			
			//Double pi = 1 / (1+ e);
			
			//eprcComercialPi.setPi(pi);
			
			return eprcComercialPi;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","calcular Probabilidad de Incumplimiento");
		}
	}
	
	/**
	 * 
	 * @param idTamanio
	 * @param ventasAnualizadas
	 * @param baseComercial
	 * @return
	 * @throws FinanMadridException
	 */
	public FmatfTEprcIpanFnComPi calcularIpanFnPI(final Integer idTamanio, final Double ventasAnualizadas, final Integer cveAtrasos, final SqlEPRCBaseComercial baseComercial) throws FinanMadridException {
		log.debug("Calculando Probabilidad de Incumplimiento...");
		try {
			FmatfTEprcIpanFnComPi eprcComercialPi = new finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcIpanFnComPi();
			
			Integer puntajeCuantitativo = calcularPuntajeCuantitativoIpf(idTamanio, ventasAnualizadas, cveAtrasos, baseComercial, eprcComercialPi);
			Integer puntajeCualitativo = calcularPuntajeCualitativoIpf(idTamanio, baseComercial, eprcComercialPi);
			
			double porcentajeTamanio = 1;
			
			//Mediano
			if (Integer.valueOf(112).equals(idTamanio)) {
				porcentajeTamanio = 0.85;
			} else if (Long.valueOf(113).equals(idTamanio)) {
				porcentajeTamanio = 0.65;
			}
			
			Double puntajeTotal =  (porcentajeTamanio * puntajeCuantitativo) + ((1-porcentajeTamanio)*puntajeCualitativo);
			puntajeTotal = Math.floor(puntajeTotal);
			eprcComercialPi.setPuntajeTotal(puntajeTotal);
			
			//TODO Buscar etapa del contrato, si es 1 o 2: Hacer calculo, si es 3 o tiene de 4 recibos impagados en adelante: pi = 1.0
			Operaciones op = (Operaciones) findById(baseComercial.getIdOper(), Operaciones.class);
			ProspectoOperaciones pros = (ProspectoOperaciones) findById(op.getProspectoOperaciones().getIdProsOper(), ProspectoOperaciones.class);
			//ProspectoOperaciones pros = (ProspectoOperaciones) findUniqueByProperty("idProsOper = ?", op.getProspectoOperaciones().getIdProsOper(), ProspectoOperaciones.class);
			Double e = null;
			Double pi = null;
			
			if(pros != null){
				if(baseComercial.getEtapa().equals(3L) || baseComercial.getRecibosImpagados() > 3 || baseComercial.getDiasAtraso() >= 90){
					pi = 1.0;
					eprcComercialPi.setPi(pi);
				}else{
					e = Math.exp(-(500-puntajeTotal)*(Math.log(2)/40));
					pi = 1 / (1+ e);
					eprcComercialPi.setPi(pi);					
				}
				
			}
			
			return eprcComercialPi;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","calcular Probabilidad de Incumplimiento");
		}
	}	
	
	/**
	 * 
	 * @param idTamanio
	 * @param ventasAnualizadas
	 * @param baseComercial
	 * @return
	 * @throws FinanMadridException
	 */
	public FmatfTEprcIpanCiComPi calcularIpanCiPI(final Integer idTamanio, final Double ventasAnualizadas, final Integer cveAtrasos, final SqlEPRCBaseComercial baseComercial) throws FinanMadridException {
		log.debug("Calculando Probabilidad de Incumplimiento...");
		try {
			FmatfTEprcIpanCiComPi eprcComercialPi = new finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcIpanCiComPi();
			
			Integer puntajeCuantitativo = calcularPuntajeCuantitativoIpc(idTamanio, ventasAnualizadas, cveAtrasos, baseComercial, eprcComercialPi);
			Integer puntajeCualitativo = calcularPuntajeCualitativoIpc(idTamanio, baseComercial, eprcComercialPi);
			
			double porcentajeTamanio = 1;
			
			//Mediano
			if (Integer.valueOf(112).equals(idTamanio)) {
				porcentajeTamanio = 0.85;
			} else if (Long.valueOf(113).equals(idTamanio)) {
				porcentajeTamanio = 0.65;
			}
			
			Double puntajeTotal =  (porcentajeTamanio * puntajeCuantitativo) + ((1-porcentajeTamanio)*puntajeCualitativo);
			puntajeTotal = Math.floor(puntajeTotal);
			eprcComercialPi.setPuntajeTotal(puntajeTotal);
			
			//TODO Buscar etapa del contrato, si es 1 o 2: Hacer calculo, si es 3 o tiene de 4 recibos impagados en adelante: pi = 1.0
			Operaciones op = (Operaciones) findById(baseComercial.getIdOper(), Operaciones.class);
			ProspectoOperaciones pros = (ProspectoOperaciones) findById(op.getProspectoOperaciones().getIdProsOper(), ProspectoOperaciones.class);
			//ProspectoOperaciones pros = (ProspectoOperaciones) findUniqueByProperty("idProsOper = ?", op.getProspectoOperaciones().getIdProsOper(), ProspectoOperaciones.class);
			Double e = null;
			Double pi = null;
			
			if(pros != null){
				if(baseComercial.getEtapa().equals(3L) || baseComercial.getRecibosImpagados() > 3 || baseComercial.getDiasAtraso() >= 90){
					pi = 1.0;
					eprcComercialPi.setPi(pi);
				}else{
					e = Math.exp(-(500-puntajeTotal)*(Math.log(2)/40));
					pi = 1 / (1+ e);
					eprcComercialPi.setPi(pi);					
				}
				
			}
			
			return eprcComercialPi;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","calcular Probabilidad de Incumplimiento");
		}
	}		
	
	/**
	 * 
	 * @param idTamanio
	 * @param ventasAnualizadas
	 * @param baseComercial
	 * @return
	 * @throws FinanMadridException
	 */
	public int calcularPuntajeCuantitativo(final Integer idTamanio, final Double ventasAnualizadas, final Integer cveAtrasos, final SqlEPRCBaseComercial baseComercial, final FmatfTEprcComercialPi eprcComercialPi) throws FinanMadridException {
		log.debug("Calculando puntaje cuantitativo...");
		try {
			
			Integer puntajeCuantitativo = 0;
//			if (cveAtrasos != null) {
//				atrasos = baseComercial.getBK12_CLEAN().intValue();
//			}
			
			Integer valor = 0;
			Long cveTab = 0L;
			//Periodo actual
			Long idPeriodo = 0L;
			idPeriodo = getMaxID(CatPeriodosContables.class, "idPeriodo") - 1L;			
			if (Integer.valueOf(1).equals(idTamanio)) {
				
				if(baseComercial.getSCIAN().equals(11L)){

					if(baseComercial.getBK12_PCT_PROMT() != null){
						if(baseComercial.getBK12_PCT_PROMT() >= 0.0 && baseComercial.getBK12_PCT_PROMT() <= 0.73){
							cveTab = 1L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.74 && baseComercial.getBK12_PCT_PROMT() <= 0.89){
							cveTab = 2L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.90 && baseComercial.getBK12_PCT_PROMT() <= 0.95){
							cveTab = 3L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.96 && baseComercial.getBK12_PCT_PROMT() <= 0.99){
							cveTab = 4L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 1.0){
							cveTab = 5L;
						}						
					}else {
						cveTab = 6L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 1L, cveTab);
					eprcComercialPi.setMenorCol1(valor.shortValue());
					puntajeCuantitativo += valor;
					
					
					if(baseComercial.getNBK12_PCT_PROMT() != null){
						if(baseComercial.getNBK12_PCT_PROMT() >= 0.0 && baseComercial.getNBK12_PCT_PROMT() <= 0.57){
							cveTab = 1L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.58 && baseComercial.getNBK12_PCT_PROMT() <= 0.91){
							cveTab = 2L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.92 ){
							cveTab = 3L;
						}						
					} else {
						cveTab = 4L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 2L, cveTab);
					eprcComercialPi.setMenorCol2(valor.shortValue());
					puntajeCuantitativo += valor;					
				
					if(baseComercial.getBK12_IND_QCRA() != null){
						if(baseComercial.getBK12_IND_QCRA() == 0.0){
							cveTab = 1L;
						} else if (baseComercial.getBK12_IND_QCRA() == 1.0){
							cveTab = 2L;
						}						
					} else {
						cveTab = 3L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 3L, cveTab);
					eprcComercialPi.setMenorCol3(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					
					//Max Recibos Impagados en los últimos 4 periodos
					Long recibosImpagados = 0L;
					recibosImpagados = getMax(FmatfTEprcComercial.class, "recibosImpagados", "catPeriodosContables.idPeriodo in ("+idPeriodo+" - 1,"+idPeriodo+" - 2,"+idPeriodo+" -3,"+idPeriodo+" -4) and id.idOper = "+baseComercial.getIdOper());
					
					if(recibosImpagados == 0L){
						cveTab = 1L;
					} else if (recibosImpagados == 1L){
						cveTab = 2L;
					}else if(recibosImpagados >= 2L){
						cveTab = 3L;
					}else {
						cveTab = 4L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 4L, cveTab);
					eprcComercialPi.setMenorCol4(valor.shortValue());
					puntajeCuantitativo += valor;
					
					
					SqlDiasDeAtrasoContratosCliente diasDeAtrasoCliente = tabuladorEPRCManejador.evaluarDiasDeAtrasoPorCliente(baseComercial.getIdPersona(), idPeriodo);
					Long promedioDias = diasDeAtrasoCliente.getRecibosImpagados()/diasDeAtrasoCliente.getContratosCliente();
					
					if(promedioDias == 0L){
						cveTab = 1L;
					} else if (promedioDias == 1L || promedioDias == 6L){
						cveTab = 2L;
					}else if(promedioDias == 7L || promedioDias == 30L){
						cveTab = 3L;
					}else if(promedioDias > 30L){
						cveTab = 4L;
					}else {
						cveTab = 5L;	
					}					
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 5L, cveTab);
					eprcComercialPi.setMenorCol5(valor.shortValue());
					puntajeCuantitativo += valor;
					
				} else if (baseComercial.getSCIAN().equals(21L) || baseComercial.getSCIAN().equals(22L) || baseComercial.getSCIAN().equals(23L) || baseComercial.getSCIAN().equals(0L)){

					if(baseComercial.getBK12_PCT_PROMT() != null){
						if(baseComercial.getBK12_PCT_PROMT() >= 0.0 && baseComercial.getBK12_PCT_PROMT() <= 0.67){
							cveTab = 1L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.68 && baseComercial.getBK12_PCT_PROMT() <= 0.85){
							cveTab = 2L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.86 && baseComercial.getBK12_PCT_PROMT() <= 0.92){
							cveTab = 3L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.93 && baseComercial.getBK12_PCT_PROMT() <= 0.97){
							cveTab = 4L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.98){
							cveTab = 5L;
						} 						
					} else {
						cveTab = 6L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(2L, 1L, cveTab);
					eprcComercialPi.setMenorCol1(valor.shortValue());
					puntajeCuantitativo += valor;
					
					if(baseComercial.getNBK12_PCT_PROMT() != null){
						if(baseComercial.getNBK12_PCT_PROMT() >= 0.0 && baseComercial.getNBK12_PCT_PROMT() <= 0.50){
							cveTab = 1L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.51 && baseComercial.getNBK12_PCT_PROMT() <= 0.86){
							cveTab = 2L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.87 && baseComercial.getNBK12_PCT_PROMT() <= 0.99){
							cveTab = 3L;
						} else if (baseComercial.getNBK12_PCT_PROMT() == 1.0 ){
							cveTab = 4L;
						}						
					} else {
						cveTab = 5L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(2L, 2L, cveTab);
					eprcComercialPi.setMenorCol2(valor.shortValue());
					puntajeCuantitativo += valor;					
				
					
					if(baseComercial.getBK12_IND_QCRA() != null){
						if(baseComercial.getBK12_IND_QCRA() == 0.0){
							cveTab = 1L;
						} else if (baseComercial.getBK12_IND_QCRA() == 1.0){
							cveTab = 2L;
						}						
					} else {
						cveTab = 3L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(2L, 3L, cveTab);
					eprcComercialPi.setMenorCol3(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					
					//Max Recibos Impagados en los últimos 4 periodos
					Long recibosImpagados = 0L;
					recibosImpagados = getMax(FmatfTEprcComercial.class, "recibosImpagados", "catPeriodosContables.idPeriodo in ("+idPeriodo+" - 1,"+idPeriodo+" - 2,"+idPeriodo+" -3,"+idPeriodo+" -4) and id.idOper = "+baseComercial.getIdOper());
					
					if(recibosImpagados == 0L){
						cveTab = 1L;
					} else if (recibosImpagados == 1L){
						cveTab = 2L;
					}else if(recibosImpagados >= 2L){
						cveTab = 3L;
					}else {
						cveTab = 4L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(2L, 4L, cveTab);
					eprcComercialPi.setMenorCol4(valor.shortValue());
					puntajeCuantitativo += valor;
					
					
					SqlDiasDeAtrasoContratosCliente diasDeAtrasoCliente = tabuladorEPRCManejador.evaluarDiasDeAtrasoPorCliente(baseComercial.getIdPersona(), idPeriodo);
					Long promedioDias = diasDeAtrasoCliente.getRecibosImpagados()/diasDeAtrasoCliente.getContratosCliente();
					
					if(promedioDias == 0L){
						cveTab = 1L;
					} else if (promedioDias == 1L || promedioDias == 7L){
						cveTab = 2L;
					}else if(promedioDias == 8L || promedioDias == 27L){
						cveTab = 3L;
					}else if(promedioDias == 28L || promedioDias == 38L){
						cveTab = 4L;
					}else if(promedioDias > 38L){
						cveTab = 5L;
					}else {
						cveTab = 6L;	
					}					
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(2L, 5L, cveTab);
					eprcComercialPi.setMenorCol5(valor.shortValue());
					puntajeCuantitativo += valor;					
					
				} else if (baseComercial.getSCIAN().equals(31L) || baseComercial.getSCIAN().equals(32L) || baseComercial.getSCIAN().equals(33L)) {

					if(baseComercial.getBK12_PCT_PROMT() != null){
						if(baseComercial.getBK12_PCT_PROMT() >= 0.0 && baseComercial.getBK12_PCT_PROMT() <= 0.68){
							cveTab = 1L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.69 && baseComercial.getBK12_PCT_PROMT() <= 0.84){
							cveTab = 2L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.85 && baseComercial.getBK12_PCT_PROMT() <= 0.91){
							cveTab = 3L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.92 && baseComercial.getBK12_PCT_PROMT() <= 0.95){
							cveTab = 4L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.96 && baseComercial.getBK12_PCT_PROMT() <= 0.98){
							cveTab = 5L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.99){
							cveTab = 6L;
						}						
					} else {
						cveTab = 7L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(3L, 1L, cveTab);
					eprcComercialPi.setMenorCol1(valor.shortValue());
					puntajeCuantitativo += valor;
					
					if(baseComercial.getNBK12_PCT_PROMT() != null){
						if(baseComercial.getNBK12_PCT_PROMT() >= 0.0 && baseComercial.getNBK12_PCT_PROMT() <= 0.75){
							cveTab = 1L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.76 && baseComercial.getNBK12_PCT_PROMT() <= 0.98){
							cveTab = 2L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.99 ){
							cveTab = 3L;
						}						
					} else {
						cveTab = 4L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(3L, 2L, cveTab);
					eprcComercialPi.setMenorCol2(valor.shortValue());
					puntajeCuantitativo += valor;					
				
					if(baseComercial.getBK12_IND_QCRA() != null){
						if(baseComercial.getBK12_IND_QCRA() == 0.0){
							cveTab = 1L;
						} else if (baseComercial.getBK12_IND_QCRA() == 1.0){
							cveTab = 2L;
						}						
					} else {
						cveTab = 3L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(3L, 3L, cveTab);
					eprcComercialPi.setMenorCol3(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					
					//Max Recibos Impagados en los últimos 4 periodos
					Long recibosImpagados = 0L;
					recibosImpagados = getMax(FmatfTEprcComercial.class, "recibosImpagados", "catPeriodosContables.idPeriodo in ("+idPeriodo+" - 1,"+idPeriodo+" - 2,"+idPeriodo+" -3,"+idPeriodo+" -4) and id.idOper = "+baseComercial.getIdOper());
					
					if(recibosImpagados == 0L){
						cveTab = 1L;
					} else if (recibosImpagados == 1L){
						cveTab = 2L;
					} else if(recibosImpagados == 2L){
						cveTab = 3L;
					} else if(recibosImpagados >= 3L){
						cveTab = 4L;
					} else {
						cveTab = 4L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(3L, 4L, cveTab);
					eprcComercialPi.setMenorCol4(valor.shortValue());
					puntajeCuantitativo += valor;
					
					
					SqlDiasDeAtrasoContratosCliente diasDeAtrasoCliente = tabuladorEPRCManejador.evaluarDiasDeAtrasoPorCliente(baseComercial.getIdPersona(), idPeriodo);
					Long promedioDias = diasDeAtrasoCliente.getRecibosImpagados()/diasDeAtrasoCliente.getContratosCliente();
					
					if(promedioDias == 0L){
						cveTab = 1L;
					} else if (promedioDias == 1L || promedioDias == 15L){
						cveTab = 2L;
					}else if(promedioDias == 16L || promedioDias == 30L){
						cveTab = 3L;
					}else if(promedioDias > 30L){
						cveTab = 4L;
					}else {
						cveTab = 5L;	
					}					
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(3L, 5L, cveTab);
					eprcComercialPi.setMenorCol5(valor.shortValue());
					puntajeCuantitativo += valor;						
					
				} else if (baseComercial.getSCIAN().equals(43L) || baseComercial.getSCIAN().equals(46L)){
					
					if(baseComercial.getBK12_PCT_PROMT() != null){
						if(baseComercial.getBK12_PCT_PROMT() >= 0.0 && baseComercial.getBK12_PCT_PROMT() <= 0.74){
							cveTab = 1L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.75 && baseComercial.getBK12_PCT_PROMT() <= 0.88){
							cveTab = 2L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.89 && baseComercial.getBK12_PCT_PROMT() <= 0.94){
							cveTab = 3L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.95 && baseComercial.getBK12_PCT_PROMT() <= 0.97){
							cveTab = 4L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.98){
							cveTab = 5L;
						}						
					} else {
						cveTab = 6L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(4L, 1L, cveTab);
					eprcComercialPi.setMenorCol1(valor.shortValue());
					puntajeCuantitativo += valor;
					
					
					if(baseComercial.getNBK12_PCT_PROMT() != null){
						if(baseComercial.getNBK12_PCT_PROMT() >= 0.0 && baseComercial.getNBK12_PCT_PROMT() <= 0.39){
							cveTab = 1L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.40 && baseComercial.getNBK12_PCT_PROMT() <= 0.86){
							cveTab = 2L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.87 && baseComercial.getNBK12_PCT_PROMT() <= 0.99){
							cveTab = 3L;
						} else if (baseComercial.getNBK12_PCT_PROMT() == 1.0 ){
							cveTab = 4L;
						}						
					} else {
						cveTab = 5L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(4L, 2L, cveTab);
					eprcComercialPi.setMenorCol2(valor.shortValue());
					puntajeCuantitativo += valor;					
				
					if(baseComercial.getBK12_IND_QCRA() != null){
						if(baseComercial.getBK12_IND_QCRA() == 0.0){
							cveTab = 1L;
						} else if (baseComercial.getBK12_IND_QCRA() == 1.0){
							cveTab = 2L;
						}						
					} else {
						cveTab = 3L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(4L, 3L, cveTab);
					eprcComercialPi.setMenorCol3(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					
					//Max Recibos Impagados en los últimos 4 periodos
					Long recibosImpagados = 0L;
					recibosImpagados = getMax(FmatfTEprcComercial.class, "recibosImpagados", "catPeriodosContables.idPeriodo in ("+idPeriodo+" - 1,"+idPeriodo+" - 2,"+idPeriodo+" -3,"+idPeriodo+" -4) and id.idOper = "+baseComercial.getIdOper());
					
					if(recibosImpagados == 0L){
						cveTab = 1L;
					} else if (recibosImpagados == 1L || recibosImpagados == 2L){
						cveTab = 2L;
					} else if(recibosImpagados >= 3L){
						cveTab = 3L;
					} else {
						cveTab = 4L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(4L, 4L, cveTab);
					eprcComercialPi.setMenorCol4(valor.shortValue());
					puntajeCuantitativo += valor;
					
					
					SqlDiasDeAtrasoContratosCliente diasDeAtrasoCliente = tabuladorEPRCManejador.evaluarDiasDeAtrasoPorCliente(baseComercial.getIdPersona(), idPeriodo);
					Long promedioDias = diasDeAtrasoCliente.getRecibosImpagados()/diasDeAtrasoCliente.getContratosCliente();
					
					if(promedioDias == 0L){
						cveTab = 1L;
					} else if (promedioDias == 1L || promedioDias == 13L){
						cveTab = 2L;
					}else if(promedioDias == 14L || promedioDias == 30L){
						cveTab = 3L;
					}else if(promedioDias > 30L){
						cveTab = 4L;
					}else {
						cveTab = 5L;	
					}					
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(4L, 5L, cveTab);
					eprcComercialPi.setMenorCol5(valor.shortValue());
					puntajeCuantitativo += valor;					
					
				} else if (baseComercial.getSCIAN().equals(48L) || baseComercial.getSCIAN().equals(49L) || baseComercial.getSCIAN().equals(51L) ||
						   baseComercial.getSCIAN().equals(52L) || baseComercial.getSCIAN().equals(53L) || baseComercial.getSCIAN().equals(54L) ||
						   baseComercial.getSCIAN().equals(55L) || baseComercial.getSCIAN().equals(56L) || baseComercial.getSCIAN().equals(61L) ||
						   baseComercial.getSCIAN().equals(62L) || baseComercial.getSCIAN().equals(71L) || baseComercial.getSCIAN().equals(72L) ||
					       baseComercial.getSCIAN().equals(81L) || baseComercial.getSCIAN().equals(93L)){
				
					if(baseComercial.getBK12_PCT_PROMT() != null){
						if(baseComercial.getBK12_PCT_PROMT() >= 0.0 && baseComercial.getBK12_PCT_PROMT() <= 0.64){
							cveTab = 1L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.65 && baseComercial.getBK12_PCT_PROMT() <= 0.82){
							cveTab = 2L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.83 && baseComercial.getBK12_PCT_PROMT() <= 0.90){
							cveTab = 3L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.91 && baseComercial.getBK12_PCT_PROMT() <= 0.94){
							cveTab = 4L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.95 && baseComercial.getBK12_PCT_PROMT() <= 0.97){
							cveTab = 5L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.98){
							cveTab = 6L;
						}						
					} else {
						cveTab = 7L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(5L, 1L, cveTab);
					eprcComercialPi.setMenorCol1(valor.shortValue());
					puntajeCuantitativo += valor;
					
					
					if(baseComercial.getNBK12_PCT_PROMT() != null){
						if(baseComercial.getNBK12_PCT_PROMT() >= 0.0 && baseComercial.getNBK12_PCT_PROMT() <= 0.40){
							cveTab = 1L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.41 && baseComercial.getNBK12_PCT_PROMT() <= 0.83){
							cveTab = 2L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.84 && baseComercial.getNBK12_PCT_PROMT() <= 0.96){
							cveTab = 3L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.97 ){
							cveTab = 4L;
						}						
					} else {
						cveTab = 5L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(5L, 2L, cveTab);
					eprcComercialPi.setMenorCol2(valor.shortValue());
					puntajeCuantitativo += valor;					
				
					
					if(baseComercial.getBK12_IND_QCRA() != null){
						if(baseComercial.getBK12_IND_QCRA() == 0.0){
							cveTab = 1L;
						} else if (baseComercial.getBK12_IND_QCRA() == 1.0){
							cveTab = 2L;
						}						
					} else {
						cveTab = 3L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(5L, 3L, cveTab);
					eprcComercialPi.setMenorCol3(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					
					//Max Recibos Impagados en los últimos 4 periodos
					Long recibosImpagados = 0L;
					recibosImpagados = getMax(FmatfTEprcComercial.class, "recibosImpagados", "catPeriodosContables.idPeriodo in ("+idPeriodo+" - 1,"+idPeriodo+" - 2,"+idPeriodo+" -3,"+idPeriodo+" -4) and id.idOper = "+baseComercial.getIdOper());
					
					if(recibosImpagados == 0L){
						cveTab = 1L;
					} else if (recibosImpagados == 1L){
						cveTab = 2L;
					}  else if (recibosImpagados == 2L){
						cveTab = 3L;
					} else if(recibosImpagados >= 3L){
						cveTab = 4L;
					} else {
						cveTab = 5L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(5L, 4L, cveTab);
					eprcComercialPi.setMenorCol4(valor.shortValue());
					puntajeCuantitativo += valor;
					
					
					SqlDiasDeAtrasoContratosCliente diasDeAtrasoCliente = tabuladorEPRCManejador.evaluarDiasDeAtrasoPorCliente(baseComercial.getIdPersona(), idPeriodo);
					Long promedioDias = diasDeAtrasoCliente.getRecibosImpagados()/diasDeAtrasoCliente.getContratosCliente();
					
					if(promedioDias == 0L){
						cveTab = 1L;
					} else if (promedioDias == 1L || promedioDias == 6L){
						cveTab = 2L;
					}else if(promedioDias == 7L || promedioDias == 24L){
						cveTab = 3L;
					}else if(promedioDias == 25L || promedioDias == 25L){
						cveTab = 4L;
					}else if(promedioDias > 35L){
						cveTab = 5L;
					}else {
						cveTab = 6L;	
					}					
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(5L, 5L, cveTab);
					eprcComercialPi.setMenorCol5(valor.shortValue());
					puntajeCuantitativo += valor;						
					
				}
								
			//MAS DE 14 MILLONES DE UDIS
			} else {
				
				//Sector Agricola
				if(baseComercial.getSCIAN().equals(11L)){
					
					//BK12_PCT_PROMT
					if(baseComercial.getBK12_PCT_PROMT() != null){
						if(baseComercial.getBK12_PCT_PROMT() >= 0.0 && baseComercial.getBK12_PCT_PROMT() <= 0.60){
							cveTab = 1L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.61 && baseComercial.getBK12_PCT_PROMT() <= 0.74){
							cveTab = 2L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.75 && baseComercial.getBK12_PCT_PROMT() <= 0.94){
							cveTab = 3L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.95 && baseComercial.getBK12_PCT_PROMT() <= 1.0){
							cveTab = 4L;
						} 		
					}else {
						cveTab = 5L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 6L, cveTab);
					eprcComercialPi.setMayorCol1(valor.shortValue());
					puntajeCuantitativo += valor;
					
					//NBK12_PCT_PROMT
					if(baseComercial.getNBK12_PCT_PROMT() != null){
						if(baseComercial.getNBK12_PCT_PROMT() >= 0.0 && baseComercial.getNBK12_PCT_PROMT() <= 0.78){
							cveTab = 1L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.79 && baseComercial.getNBK12_PCT_PROMT() <= 0.96){
							cveTab = 2L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.97 && baseComercial.getNBK12_PCT_PROMT() <= 1.0){
							cveTab = 3L;
						}						
					} else {
						cveTab = 4L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 7L, cveTab);
					eprcComercialPi.setMayorCol2(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					//Max Recibos Impagados en los últimos 7 periodos
					Long recibosImpagados = 0L;
					recibosImpagados = getMax(FmatfTEprcComercial.class, "recibosImpagados", "catPeriodosContables.idPeriodo in ("+idPeriodo+","+idPeriodo+" - 1,"+idPeriodo+" - 2,"+idPeriodo+" - 3,"+idPeriodo+" - 4,"+idPeriodo+" - 5,"+idPeriodo+" - 6) " +
							"and id.idOper = "+baseComercial.getIdOper());
					
					if(recibosImpagados == 0L){
						cveTab = 1L;
					} else if (recibosImpagados == 1L){
						cveTab = 2L;
					}  else if (recibosImpagados == 2L){
						cveTab = 3L;
					} else if(recibosImpagados >= 3L){
						cveTab = 4L;
					} else {
						cveTab = 5L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 8L, cveTab);
					eprcComercialPi.setMayorCol3(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					
					//Porcentaje de saldos sin días de atraso en los últimos 4 meses
					List<SqlPorcentajeSaldoSinAtrasos> porcentajeAtrasos = (List<SqlPorcentajeSaldoSinAtrasos>) tabuladorEPRCManejador.porcentajeSaldoSinAtrasos(baseComercial.getIdOper(), idPeriodo);
					Double num = 0.0;
					Double den = 0.0;
					//Long promedioDias = porcentajeAtrasos.getRecibosImpagados()/porcentajeAtrasos.getContratosCliente();
					for (SqlPorcentajeSaldoSinAtrasos sqlPorcentajeSaldoSinAtrasos : porcentajeAtrasos) {
						den += sqlPorcentajeSaldoSinAtrasos.getSaldoCartera();
						if(sqlPorcentajeSaldoSinAtrasos.getRecibosImpagados() == 0){
							num += sqlPorcentajeSaldoSinAtrasos.getSaldoCartera();
						}
					}
					
					Double pct = num/den;
					

					if(Double.compare(pct,0.0) > 0 && Double.compare(pct,0.47) < 0){
						cveTab = 1L;
					}else if (Double.compare(pct,0.47) > 0 && Double.compare(pct,0.68) < 0){
						cveTab = 2L;
					}else if(Double.compare(pct,0.68) >= 0 && Double.compare(pct,0.98) < 0){
						cveTab = 3L;
					}else if(pct >= 0.98){
						cveTab = 4L;
					}else{
						cveTab = 5L;
					}					
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 9L, cveTab);
					eprcComercialPi.setMayorCol4(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					
//					//Porcentaje de saldos sin días de atraso en los últimos 4 meses
//					SqlDiasDeAtrasoContratosCliente diasDeAtrasoCliente = tabuladorEPRCManejador.evaluarDiasDeAtrasoPorCliente(baseComercial.getIdPersona(), idPeriodo);
//					Long promedioDias = diasDeAtrasoCliente.getRecibosImpagados()/diasDeAtrasoCliente.getContratosCliente();
//					
//					if(promedioDias == 0L){
//						cveTab = 1L;
//					} else if (promedioDias == 1L || promedioDias == 6L){
//						cveTab = 2L;
//					}else if(promedioDias == 7L || promedioDias == 24L){
//						cveTab = 3L;
//					}else if(promedioDias == 25L || promedioDias == 35L){
//						cveTab = 4L;
//					}else if(promedioDias > 35L){
//						cveTab = 5L;
//					}else {
//						cveTab = 6L;	
//					}					
//					
//					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 9L, cveTab);
//					eprcComercialPi.setMayorCol4(valor.shortValue());
//					puntajeCuantitativo += valor;
					
					//Rendimiento sobre capital
					Double rsc = null;
					
					if(baseComercial.getUTILIDAD_NETA() != null && baseComercial.getCAPITAL_CONTABLE() != null) {
						rsc = baseComercial.getUTILIDAD_NETA()/baseComercial.getCAPITAL_CONTABLE();						
					}else {
						rsc = null;
					}
					
					if(rsc != null) {
						if(baseComercial.getUTILIDAD_NETA() < 0 && baseComercial.getCAPITAL_CONTABLE() < 0){
							cveTab = 1L;
						}else if (rsc < -0.7){
							cveTab = 2L;
						}else if(rsc >= -0.7 || rsc < 3.2){
							cveTab = 3L;
						}else if(rsc >= 3.2 || rsc < 13.4){
							cveTab = 4L;
						}else if(rsc >= 13.4){
							cveTab = 5L;
						}						
					}else {
						cveTab = 6L;
					}					
					

					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 10L, cveTab);
					eprcComercialPi.setMayorCol5(valor.shortValue());
					puntajeCuantitativo += valor;					
						
					
					//Periodo de cobro a deudores
					Double psd = null;
					
					if(baseComercial.getCTAS_Y_DOCS_POR_COBRAR() != null && baseComercial.getVENTAS_ANUALES() != null) {
						psd = 365*(baseComercial.getCTAS_Y_DOCS_POR_COBRAR()/baseComercial.getVENTAS_ANUALES());
					}else {
						psd = null;
					}
							
					
					if(psd != null) {
						if(psd < 38){
							cveTab = 1L;
						}else if (psd >= 38 || psd < 91){
							cveTab = 2L;
						}else if(psd >= 91){
							cveTab = 3L;
						}						
					}else {
						cveTab = 4L;
					}

					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 11L, cveTab);
					eprcComercialPi.setMayorCol6(valor.shortValue());
					puntajeCuantitativo += valor;
					
					
					//Razón de efectivo a activo total
					Double reat = null;
					
					if(baseComercial.getEFECTIVO() != null && baseComercial.getACTIVO_TOTAL() != null) {
						reat = baseComercial.getEFECTIVO()/baseComercial.getACTIVO_TOTAL();
					}else {
						reat = null;
					}
					
					
					if(reat != null) {
						if(reat < 0.1){
							cveTab = 1L;
						}else if (reat >= 0.1 || reat < 2.2){
							cveTab = 2L;
						}else if(reat >= 2.2){
							cveTab = 3L;
						}
					}	
					else {
						cveTab = 4L;						
					}

				
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 12L, cveTab);
					eprcComercialPi.setMayorCol7(valor.shortValue());
					puntajeCuantitativo += valor;
					
					
					//Razón de cobertura de interes
					Double rci = null;
					
					if(baseComercial.getUTILIDAD_OPERATIVA() != null && baseComercial.getGASTOS_POR_INTERESES() != null) {
						rci = baseComercial.getUTILIDAD_OPERATIVA()/baseComercial.getGASTOS_POR_INTERESES();
					}else {
						rci = null;
					}
					
					if(rci != null) {
						if(rci < 0.0){
							cveTab = 1L;
						}else if (rci >= 0.0 || rci < 2.4){
							cveTab = 2L;
						}else if(rci >= 2.4 || rci < 3.5){
							cveTab = 3L;
						}else if(rci >= 3.5){
							cveTab = 4L;
						}						
					}
					else {
						cveTab = 5L;						
					}

		
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 13L, cveTab);
					eprcComercialPi.setMayorCol8(valor.shortValue());
					puntajeCuantitativo += valor;					

				} 
				//Sector Energia, Explotación y Construcción
				else if (baseComercial.getSCIAN().equals(21L) || baseComercial.getSCIAN().equals(22L) || baseComercial.getSCIAN().equals(23L) || baseComercial.getSCIAN().equals(0L)){
				
					//BK12_PCT_PROMT
					if(baseComercial.getBK12_PCT_PROMT() != null){
						if(baseComercial.getBK12_PCT_PROMT() >= 0.0 && baseComercial.getBK12_PCT_PROMT() <= 0.92){
							cveTab = 1L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.93 && baseComercial.getBK12_PCT_PROMT() <= 0.99){
							cveTab = 2L;
						} else if (baseComercial.getBK12_PCT_PROMT() == 1.0){
							cveTab = 3L;
						} 		
					}else {
						cveTab = 4L;
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(2L, 6L, cveTab);
					eprcComercialPi.setMayorCol1(valor.shortValue());
					puntajeCuantitativo += valor;
					
					//NBK12_PCT_PROMT
					if(baseComercial.getNBK12_PCT_PROMT() != null){
						if(baseComercial.getNBK12_PCT_PROMT() >= 0.0 && baseComercial.getNBK12_PCT_PROMT() <= 0.78){
							cveTab = 1L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.79 && baseComercial.getNBK12_PCT_PROMT() <= 0.99){
							cveTab = 2L;
						} else if (baseComercial.getNBK12_PCT_PROMT() == 1.0){
							cveTab = 3L;
						}						
					} else {
						cveTab = 4L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(2L, 7L, cveTab);
					eprcComercialPi.setMayorCol2(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					//Max Recibos Impagados en los últimos 7 periodos
					Long recibosImpagados = 0L;
					recibosImpagados = getMax(FmatfTEprcComercial.class, "recibosImpagados", "catPeriodosContables.idPeriodo in ("+idPeriodo+","+idPeriodo+" - 1,"+idPeriodo+" - 2,"+idPeriodo+" - 3,"+idPeriodo+" - 4,"+idPeriodo+" - 5,"+idPeriodo+" - 6) " +
							"and id.idOper = "+baseComercial.getIdOper());
					
					if(recibosImpagados == 0L){
						cveTab = 1L;
					} else if (recibosImpagados == 1L){
						cveTab = 2L;
					}  else if (recibosImpagados == 2L){
						cveTab = 3L;
					} else if(recibosImpagados >= 3L){
						cveTab = 4L;
					} else {
						cveTab = 5L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(2L, 8L, cveTab);
					eprcComercialPi.setMayorCol3(valor.shortValue());
					puntajeCuantitativo += valor;					
					

					//Porcentaje de saldos sin días de atraso en los últimos 4 meses
					List<SqlPorcentajeSaldoSinAtrasos> porcentajeAtrasos = (List<SqlPorcentajeSaldoSinAtrasos>) tabuladorEPRCManejador.porcentajeSaldoSinAtrasos(baseComercial.getIdOper(), idPeriodo);
					Double num = 0.0;
					Double den = 0.0;
					//Long promedioDias = porcentajeAtrasos.getRecibosImpagados()/porcentajeAtrasos.getContratosCliente();
					for (SqlPorcentajeSaldoSinAtrasos sqlPorcentajeSaldoSinAtrasos : porcentajeAtrasos) {
						den += sqlPorcentajeSaldoSinAtrasos.getSaldoCartera();
						if(sqlPorcentajeSaldoSinAtrasos.getRecibosImpagados() == 0){
							num += sqlPorcentajeSaldoSinAtrasos.getSaldoCartera();
						}
					}
					
					Double pct = num/den;
					

					if(Double.compare(pct,0.0) > 0 && Double.compare(pct,0.5) < 0){
						cveTab = 1L;
					}else if (Double.compare(pct,0.5) > 0 && Double.compare(pct,0.71) < 0){
						cveTab = 2L;
					}else if(Double.compare(pct,0.71) >= 0 && Double.compare(pct,0.95) < 0){
						cveTab = 3L;
					}else if(Double.compare(pct,0.95) >= 0 && Double.compare(pct,1.0) < 0){
						cveTab = 4L;
					}else if(pct == 1.0){
						cveTab = 5L;
					}else{
						cveTab = 6L;
					}					
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(2L, 9L, cveTab);
					eprcComercialPi.setMayorCol4(valor.shortValue());
					puntajeCuantitativo += valor;
					
					
//					//Porcentaje de saldos sin días de atraso en los últimos 4 meses
//					SqlDiasDeAtrasoContratosCliente diasDeAtrasoCliente = tabuladorEPRCManejador.evaluarDiasDeAtrasoPorCliente(baseComercial.getIdPersona(), idPeriodo);
//					Long promedioDias = diasDeAtrasoCliente.getRecibosImpagados()/diasDeAtrasoCliente.getContratosCliente();
//					
//					if(promedioDias == 0L){
//						cveTab = 1L;
//					} else if (promedioDias == 1L || promedioDias == 6L){
//						cveTab = 2L;
//					}else if(promedioDias == 7L || promedioDias == 24L){
//						cveTab = 3L;
//					}else if(promedioDias == 25L || promedioDias == 35L){
//						cveTab = 4L;
//					}else if(promedioDias > 35L){
//						cveTab = 5L;
//					}else {
//						cveTab = 6L;	
//					}					
//					
//					valor = tabuladorEPRCManejador.evaluarTabulador2022(2L, 9L, cveTab);
//					eprcComercialPi.setMayorCol4(valor.shortValue());
//					puntajeCuantitativo += valor;
					
					//Razón del Efectivo
					Double ref = null;
					//Double ref = (baseComercial.getEFECTIVO() + baseComercial.getINVERSIONES_A_CORTO())/baseComercial.getPASIVO_CIRCULANTE();
					
					if(baseComercial.getEFECTIVO() != null && baseComercial.getINVERSIONES_A_CORTO() != null) {
						ref = (baseComercial.getEFECTIVO() + baseComercial.getINVERSIONES_A_CORTO())/baseComercial.getPASIVO_CIRCULANTE();
					}else {
						ref = null;
					}
					
					if(ref != null) {
						if(Double.compare(ref,0.007) < 0){
							cveTab = 1L;
						}else if (Double.compare(ref,0.007) >= 0 && Double.compare(ref,0.019) < 0){
							cveTab = 2L;
						}else if(Double.compare(ref,0.019) >= 0){
							cveTab = 3L;
						}else{
							cveTab = 4L;
						}						
					}else {
						cveTab = 4L;
					}

					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(2L, 14L, cveTab);
					eprcComercialPi.setMayorCol9(valor.shortValue());
					puntajeCuantitativo += valor;					
						
					
					//Razón de uso de activos fijos
					Double uaf = null;
					
					if(baseComercial.getVENTAS_ANUALES() != null && baseComercial.getPROPIEDAD_PLANTA_EQUIPO() != null) {
						uaf = baseComercial.getVENTAS_ANUALES()/baseComercial.getPROPIEDAD_PLANTA_EQUIPO(); 
					}else {
						uaf = null;
					}
					
					if(uaf != null) {
						if(uaf < 3.87){
							cveTab = 1L;
						}else if (uaf >= 3.87 || uaf < 26.6){
							cveTab = 2L;
						}else if(uaf >= 26.6){
							cveTab = 3L;
						}else{
							cveTab = 4L;
						}						
					}else {
						cveTab = 4L;
					}

					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(2L, 15L, cveTab);
					eprcComercialPi.setMayorCol10(valor.shortValue());
					puntajeCuantitativo += valor;
					
					//Razón de cobertura de interes
					//Double rci = baseComercial.getUTILIDAD_OPERATIVA()/baseComercial.getGASTOS_POR_INTERESES();
					Double rci = null;
					
					if(baseComercial.getUTILIDAD_OPERATIVA() != null && baseComercial.getGASTOS_POR_INTERESES() != null) {
						rci = baseComercial.getUTILIDAD_OPERATIVA()/baseComercial.getGASTOS_POR_INTERESES();
					}else {
						rci = null;
					}
					
					if(rci != null) {
						if(rci < -3.69){
							cveTab = 1L;
						}else if (rci >= -3.69 && rci < 0.0){
							cveTab = 2L;
						}else if(rci >= 0.0 && rci < 1.6){
							cveTab = 3L;
						}else if(rci >= 1.6){
							cveTab = 4L;
						}else{
							cveTab = 5L;
						}
					}else{
						cveTab = 5L;
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(2L, 13L, cveTab);
					eprcComercialPi.setMayorCol8(valor.shortValue());
					puntajeCuantitativo += valor;
					
					
				}
				
				//Sector Manufactura
				else if (baseComercial.getSCIAN().equals(31L) || baseComercial.getSCIAN().equals(32L) || baseComercial.getSCIAN().equals(33L)) {
					
					//BK12_PCT_PROMT
					if(baseComercial.getBK12_PCT_PROMT() != null){
						if(baseComercial.getBK12_PCT_PROMT() >= 0.0 && baseComercial.getBK12_PCT_PROMT() <= 0.85){
							cveTab = 1L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.86 && baseComercial.getBK12_PCT_PROMT() <= 0.92){
							cveTab = 2L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.93 && baseComercial.getBK12_PCT_PROMT() <= 0.95){
							cveTab = 3L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.96 && baseComercial.getBK12_PCT_PROMT() <= 0.99){
							cveTab = 4L;
						}else if (baseComercial.getBK12_PCT_PROMT() == 1.0){
							cveTab = 5L;
						} 		
					}else {
						cveTab = 6L;
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(3L, 6L, cveTab);
					eprcComercialPi.setMayorCol1(valor.shortValue());
					puntajeCuantitativo += valor;
					
					//NBK12_PCT_PROMT
					if(baseComercial.getNBK12_PCT_PROMT() != null){
						if(baseComercial.getNBK12_PCT_PROMT() >= 0.0 && baseComercial.getNBK12_PCT_PROMT() <= 0.73){
							cveTab = 1L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.74 && baseComercial.getNBK12_PCT_PROMT() <= 0.91){
							cveTab = 2L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.92 && baseComercial.getNBK12_PCT_PROMT() <= 0.98){
							cveTab = 3L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.99 && baseComercial.getNBK12_PCT_PROMT() <= 1.0){
							cveTab = 4L;
						} 						
					} else {
						cveTab = 5L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(3L, 7L, cveTab);
					eprcComercialPi.setMayorCol2(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					//Max Recibos Impagados en los últimos 7 periodos
					Long recibosImpagados = 0L;
					recibosImpagados = getMax(FmatfTEprcComercial.class, "recibosImpagados", "catPeriodosContables.idPeriodo in ("+idPeriodo+","+idPeriodo+" - 1,"+idPeriodo+" - 2,"+idPeriodo+" - 3,"+idPeriodo+" - 4,"+idPeriodo+" - 5,"+idPeriodo+" - 6) " +
							"and id.idOper = "+baseComercial.getIdOper());
					
					if(recibosImpagados == 0L){
						cveTab = 1L;
					} else if (recibosImpagados == 1L){
						cveTab = 2L;
					}  else if (recibosImpagados == 2L){
						cveTab = 3L;
					} else if(recibosImpagados >= 3L){
						cveTab = 4L;
					} else {
						cveTab = 5L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(3L, 8L, cveTab);
					eprcComercialPi.setMayorCol3(valor.shortValue());
					puntajeCuantitativo += valor;					
					

					//Porcentaje de saldos sin días de atraso en los últimos 4 meses
					List<SqlPorcentajeSaldoSinAtrasos> porcentajeAtrasos = (List<SqlPorcentajeSaldoSinAtrasos>) tabuladorEPRCManejador.porcentajeSaldoSinAtrasos(baseComercial.getIdOper(), idPeriodo);
					Double num = 0.0;
					Double den = 0.0;
					//Long promedioDias = porcentajeAtrasos.getRecibosImpagados()/porcentajeAtrasos.getContratosCliente();
					for (SqlPorcentajeSaldoSinAtrasos sqlPorcentajeSaldoSinAtrasos : porcentajeAtrasos) {
						den += sqlPorcentajeSaldoSinAtrasos.getSaldoCartera();
						if(sqlPorcentajeSaldoSinAtrasos.getRecibosImpagados() == 0){
							num += sqlPorcentajeSaldoSinAtrasos.getSaldoCartera();
						}
					}
					
					Double pct = num/den;
					

					if(Double.compare(pct,0.0) > 0 && Double.compare(pct,0.67) < 0){
						cveTab = 1L;
					}else if (Double.compare(pct,0.67) > 0 && Double.compare(pct,0.82) < 0){
						cveTab = 2L;
					}else if(Double.compare(pct,0.82) >= 0 && Double.compare(pct,0.96) < 0){
						cveTab = 3L;
					}else if(pct >= 0.96){
						cveTab = 4L;
					}else{
						cveTab = 5L;
					}					
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(3L, 9L, cveTab);
					eprcComercialPi.setMayorCol4(valor.shortValue());
					puntajeCuantitativo += valor;
					
					//Razón de ventas a capital operativo empleado
					//16
					Double rvc = null; 
					
					if(baseComercial.getACTIVO_TOTAL() != null || baseComercial.getPASIVO_CIRCULANTE() != null) {
						rvc = baseComercial.getVENTAS_ANUALES()/(baseComercial.getACTIVO_TOTAL() - baseComercial.getPASIVO_CIRCULANTE());
					}
					
					if(rvc != null) {
						if(rvc <= 0.0){
							cveTab = 1L;
						}else if (rvc > 0.0 || rvc < 1.26){
							cveTab = 2L;
						}else if(rvc >= 1.27 || rvc < 2.9){
							cveTab = 3L;
						}else if(rvc >= 2.9){
							cveTab = 4L;
						}						
					} else{
						cveTab = 5L;
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(3L, 16L, cveTab);
					eprcComercialPi.setMayorCol11(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					//Razón de costo de financiamiento a ventas
					//17
					Double rcf = null;
					
					if(baseComercial.getGASTOS_POR_INTERESES() != null) {
						rcf = baseComercial.getGASTOS_POR_INTERESES()/baseComercial.getVENTAS_ANUALES();
					}
					
					if(rcf != null) {
						if(Double.compare(rcf,0.018) < 0){
							cveTab = 1L;
						}else if (Double.compare(rcf,0.019) > 0 && Double.compare(rcf,0.024) < 0){
							cveTab = 2L;
						}else if(Double.compare(rcf,0.025) >= 0 && Double.compare(rcf,0.045) < 0){
							cveTab = 3L;
						}else if(rcf >= 0.045){
							cveTab = 4L;
						}						
					} else{
						cveTab = 5L;
					}	
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(3L, 17L, cveTab);
					eprcComercialPi.setMayorCol12(valor.shortValue());
					puntajeCuantitativo += valor;						
					
					//Periodo de cobro a deudores
					Double psd = null;
					
					if(baseComercial.getCTAS_Y_DOCS_POR_COBRAR() != null) {
						psd = 365*(baseComercial.getCTAS_Y_DOCS_POR_COBRAR()/baseComercial.getVENTAS_ANUALES());
					}
					
					
					if(psd != null) {
						if(psd < 63){
							cveTab = 1L;
						}else if (psd >= 63 || psd < 200){
							cveTab = 2L;
						}else if(psd >= 200){
							cveTab = 3L;
						}						
					} else{
						cveTab = 4L;
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(3L, 11L, cveTab);
					eprcComercialPi.setMayorCol6(valor.shortValue());
					puntajeCuantitativo += valor;
					
					
					//Razón de efectivo a activo total
					Double reat = null;
					
					if(baseComercial.getEFECTIVO() != null || baseComercial.getACTIVO_TOTAL() != null) {
						reat = baseComercial.getEFECTIVO()/baseComercial.getACTIVO_TOTAL();
					}
					
					if(reat != null) {
						if(reat < 0.6){
							cveTab = 1L;
						}else if (reat >= 0.6 || reat < 7.7){
							cveTab = 2L;
						}else if(reat >= 7.7){
							cveTab = 3L;
						}						
					} else{
						cveTab = 4L;
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(3L, 12L, cveTab);
					eprcComercialPi.setMayorCol7(valor.shortValue());
					puntajeCuantitativo += valor;

					
				}
				//Sector Comercio
				else if (baseComercial.getSCIAN().equals(43L) || baseComercial.getSCIAN().equals(46L)){
					
					//BK12_PCT_PROMT
					if(baseComercial.getBK12_PCT_PROMT() != null){
						if(baseComercial.getBK12_PCT_PROMT() >= 0.0 && baseComercial.getBK12_PCT_PROMT() <= 0.65){
							cveTab = 1L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.66 && baseComercial.getBK12_PCT_PROMT() <= 0.82){
							cveTab = 2L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.83 && baseComercial.getBK12_PCT_PROMT() <= 0.88){
							cveTab = 3L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.89 && baseComercial.getBK12_PCT_PROMT() <= 0.93){
							cveTab = 4L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.94 && baseComercial.getBK12_PCT_PROMT() <= 1.0){
							cveTab = 5L;
						} 
					}else {
						cveTab = 6L;
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(4L, 6L, cveTab);
					eprcComercialPi.setMayorCol1(valor.shortValue());
					puntajeCuantitativo += valor;
					
					//NBK12_PCT_PROMT
					if(baseComercial.getNBK12_PCT_PROMT() != null){
						if(baseComercial.getNBK12_PCT_PROMT() >= 0.0 && baseComercial.getNBK12_PCT_PROMT() <= 0.88){
							cveTab = 1L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.89 && baseComercial.getNBK12_PCT_PROMT() <= 0.98){
							cveTab = 2L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.99 && baseComercial.getNBK12_PCT_PROMT() <= 1.0){
							cveTab = 3L;
						}  						
					} else {
						cveTab = 4L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(4L, 7L, cveTab);
					eprcComercialPi.setMayorCol2(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					//Max Recibos Impagados en los últimos 7 periodos
					Long recibosImpagados = 0L;
					recibosImpagados = getMax(FmatfTEprcComercial.class, "recibosImpagados", "catPeriodosContables.idPeriodo in ("+idPeriodo+","+idPeriodo+" - 1,"+idPeriodo+" - 2,"+idPeriodo+" - 3,"+idPeriodo+" - 4,"+idPeriodo+" - 5,"+idPeriodo+" - 6) " +
							"and id.idOper = "+baseComercial.getIdOper());
					
					if(recibosImpagados == 0L){
						cveTab = 1L;
					} else if (recibosImpagados == 1L){
						cveTab = 2L;
					}  else if (recibosImpagados == 2L){
						cveTab = 3L;
					} else if(recibosImpagados >= 3L){
						cveTab = 4L;
					} else {
						cveTab = 5L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(4L, 8L, cveTab);
					eprcComercialPi.setMayorCol3(valor.shortValue());
					puntajeCuantitativo += valor;					
					

					//Porcentaje de saldos sin días de atraso en los últimos 4 meses
					List<SqlPorcentajeSaldoSinAtrasos> porcentajeAtrasos = (List<SqlPorcentajeSaldoSinAtrasos>) tabuladorEPRCManejador.porcentajeSaldoSinAtrasos(baseComercial.getIdOper(), idPeriodo);
					Double num = 0.0;
					Double den = 0.0;
					//Long promedioDias = porcentajeAtrasos.getRecibosImpagados()/porcentajeAtrasos.getContratosCliente();
					for (SqlPorcentajeSaldoSinAtrasos sqlPorcentajeSaldoSinAtrasos : porcentajeAtrasos) {
						den += sqlPorcentajeSaldoSinAtrasos.getSaldoCartera();
						if(sqlPorcentajeSaldoSinAtrasos.getRecibosImpagados() == 0){
							num += sqlPorcentajeSaldoSinAtrasos.getSaldoCartera();
						}
					}
					
					if (porcentajeAtrasos.isEmpty()) {
						num = 1.0;
						den = 1.0;
					}
					
					Double pct = num/den;
					

					if(Double.compare(pct,0.0) > 0 && Double.compare(pct,0.56) < 0){
						cveTab = 1L;
					}else if (Double.compare(pct,0.56) > 0 && Double.compare(pct,0.93) < 0){
						cveTab = 2L;
					}else if(Double.compare(pct,0.93) >= 0 && Double.compare(pct,1.0) < 0){
						cveTab = 3L;
					}else if(pct >= 1.0){
						cveTab = 4L;
					}else{
						cveTab = 5L;
					}					
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(4L, 9L, cveTab);
					eprcComercialPi.setMayorCol4(valor.shortValue());
					puntajeCuantitativo += valor;
					
					//Rotación de activos totales
					//18 Col13
					Double rat = null;
					if(baseComercial.getVENTAS_ANUALES() != null && baseComercial.getACTIVO_TOTAL() != null) {
						rat = baseComercial.getVENTAS_ANUALES()/baseComercial.getACTIVO_TOTAL();
					}else {
						rat = null;
					}
					
					if(rat != null) {
						if(rat <= 0.93){
							cveTab = 1L;
						}else if (rat > 0.93 || rat < 1.28){
							cveTab = 2L;
						}else if(rat >= 1.28 || rat < 1.57){
							cveTab = 3L;
						}else if(rat >= 1.57){
							cveTab = 4L;
						}
					} else {
						cveTab = 5L;
					}					
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(4L, 18L, cveTab);
					eprcComercialPi.setMayorCol13(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					//Razón de costo de financiamiento a ventas
					//17
					Double rcf = null;
					
					if(baseComercial.getGASTOS_POR_INTERESES() != null && baseComercial.getVENTAS_ANUALES() != null) {
						rcf = baseComercial.getGASTOS_POR_INTERESES()/baseComercial.getVENTAS_ANUALES();
					} else {
						rcf = null;
					}					
					
					
					if(rcf != null) {
						if(Double.compare(rcf,0.014) < 0){
							cveTab = 1L;
						}else if (Double.compare(rcf,0.014) > 0 && Double.compare(rcf,0.048) < 0){
							cveTab = 2L;
						}else if(rcf >= 0.048){
							cveTab = 3L;
						}						
					} else {
						cveTab = 4L;
					}	
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(4L, 17L, cveTab);
					eprcComercialPi.setMayorCol12(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					//Periodo de pago a acreedores
					//19 Col14  
					Double ppa = null;
					if(baseComercial.getPROVEEDORES() != null && baseComercial.getPRESTAMOS_A_CORTO() != null && baseComercial.getCOSTO_DE_VENTAS() != null) {
						ppa = 365*((baseComercial.getPROVEEDORES() + baseComercial.getPRESTAMOS_A_CORTO())/baseComercial.getCOSTO_DE_VENTAS());
					}else {
						ppa = null;
					}

					if(ppa != null) {
						if(ppa < 100){
							cveTab = 1L;
						}else if (ppa >= 100 && ppa < 215){
							cveTab = 2L;
						}else if (ppa >= 215 && ppa < 431){
							cveTab = 3L;
						}else if(ppa >= 431){
							cveTab = 4L;
						}						
					} else {
						cveTab = 5L;
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(4L, 19L, cveTab);
					eprcComercialPi.setMayorCol14(valor.shortValue());
					puntajeCuantitativo += valor;										
					
					//Razón de efectivo a activo total
					//12
					Double reat = null;
					if(baseComercial.getEFECTIVO() != null && baseComercial.getACTIVO_TOTAL() != null) {
						reat = baseComercial.getEFECTIVO()/baseComercial.getACTIVO_TOTAL();
					} else {
						reat = null;
					}
					
					if(reat != null) {
						if(reat < 0.3){
							cveTab = 1L;
						}else if (reat >= 0.3 || reat < 1.6){
							cveTab = 2L;
						}else if(reat >= 1.6){
							cveTab = 3L;
						}						
					} else {
						cveTab = 4L;
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(4L, 12L, cveTab);
					eprcComercialPi.setMayorCol7(valor.shortValue());
					puntajeCuantitativo += valor;					
					
				}
				//Sector Servicios
				else if (baseComercial.getSCIAN().equals(48L) || baseComercial.getSCIAN().equals(49L) || baseComercial.getSCIAN().equals(51L) ||
						   baseComercial.getSCIAN().equals(52L) || baseComercial.getSCIAN().equals(53L) || baseComercial.getSCIAN().equals(54L) ||
						   baseComercial.getSCIAN().equals(55L) || baseComercial.getSCIAN().equals(56L) || baseComercial.getSCIAN().equals(61L) ||
						   baseComercial.getSCIAN().equals(62L) || baseComercial.getSCIAN().equals(71L) || baseComercial.getSCIAN().equals(72L) ||
					       baseComercial.getSCIAN().equals(81L) || baseComercial.getSCIAN().equals(93L)){
					
					System.out.println("SOY SERVICIOS");
					
					//BK12_PCT_PROMT
					if(baseComercial.getBK12_PCT_PROMT() != null){
						if(baseComercial.getBK12_PCT_PROMT() >= 0.0 && baseComercial.getBK12_PCT_PROMT() <= 0.57){
							cveTab = 1L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.58 && baseComercial.getBK12_PCT_PROMT() <= 0.76){
							cveTab = 2L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.77 && baseComercial.getBK12_PCT_PROMT() <= 0.91){
							cveTab = 3L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.92 && baseComercial.getBK12_PCT_PROMT() <= 0.97){
							cveTab = 4L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.98 && baseComercial.getBK12_PCT_PROMT() <= 0.99){
							cveTab = 5L;
						} else if (baseComercial.getBK12_PCT_PROMT() == 1.00){
							cveTab = 6L;
						} 						
					}else {
						cveTab = 7L;
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(5L, 6L, cveTab);
					eprcComercialPi.setMayorCol1(valor.shortValue());
					puntajeCuantitativo += valor;
					
					//NBK12_PCT_PROMT
					if(baseComercial.getNBK12_PCT_PROMT() != null){
						if(baseComercial.getNBK12_PCT_PROMT() >= 0.0 && baseComercial.getNBK12_PCT_PROMT() <= 0.81){
							cveTab = 1L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.82 && baseComercial.getNBK12_PCT_PROMT() <= 0.99){
							cveTab = 2L;
						} else if (baseComercial.getNBK12_PCT_PROMT() == 1.00){
							cveTab = 3L;
						}						
					} else {
						cveTab = 4L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(5L, 7L, cveTab);
					eprcComercialPi.setMayorCol2(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					//Max Recibos Impagados en los últimos 7 periodos
					Long recibosImpagados = 0L;
					recibosImpagados = getMax(FmatfTEprcComercial.class, "recibosImpagados", "catPeriodosContables.idPeriodo in ("+idPeriodo+","+idPeriodo+" - 1,"+idPeriodo+" - 2,"+idPeriodo+" - 3,"+idPeriodo+" - 4,"+idPeriodo+" - 5,"+idPeriodo+" - 6) " +
							"and id.idOper = "+baseComercial.getIdOper());
					
					if(recibosImpagados == 0L){
						cveTab = 1L;
					} else if (recibosImpagados == 1L){
						cveTab = 2L;
					}  else if (recibosImpagados == 2L){
						cveTab = 3L;
					} else if(recibosImpagados >= 3L){
						cveTab = 4L;
					} else {
						cveTab = 5L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(5L, 8L, cveTab);
					eprcComercialPi.setMayorCol3(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					//Porcentaje de saldos sin días de atraso en los últimos 4 meses
					List<SqlPorcentajeSaldoSinAtrasos> porcentajeAtrasos = (List<SqlPorcentajeSaldoSinAtrasos>) tabuladorEPRCManejador.porcentajeSaldoSinAtrasos(baseComercial.getIdOper(), idPeriodo);
					Double num = 0.0;
					Double den = 0.0;
					//Long promedioDias = porcentajeAtrasos.getRecibosImpagados()/porcentajeAtrasos.getContratosCliente();
					for (SqlPorcentajeSaldoSinAtrasos sqlPorcentajeSaldoSinAtrasos : porcentajeAtrasos) {
						den += sqlPorcentajeSaldoSinAtrasos.getSaldoCartera();
						if(sqlPorcentajeSaldoSinAtrasos.getRecibosImpagados() == 0){
							num += sqlPorcentajeSaldoSinAtrasos.getSaldoCartera();
						}
					}
					
					Double pct = num/den;
					
					if(porcentajeAtrasos.isEmpty()) {
						pct = 1.0;
					}
					

					if(Double.compare(pct,0.0) > 0 && Double.compare(pct,0.65) < 0){
						cveTab = 1L;
					}else if (Double.compare(pct,0.65) > 0 && Double.compare(pct,0.87) < 0){
						cveTab = 2L;
					}else if(Double.compare(pct,0.87) >= 0 && Double.compare(pct,1.0) < 0){
						cveTab = 3L;
					}else if(pct == 1.0){
						cveTab = 4L;
					}else{
						cveTab = 5L;
					}					
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(5L, 9L, cveTab);
					eprcComercialPi.setMayorCol4(valor.shortValue());
					puntajeCuantitativo += valor;
					

					//Razón de capital de trabajo a ventas
					//Double rct = ((baseComercial.getACTIVO_CIRCULANTE()==null?0:baseComercial.getACTIVO_CIRCULANTE()) - (baseComercial.getPASIVO_CIRCULANTE()==null?0:baseComercial.getPASIVO_CIRCULANTE()))/baseComercial.getVENTAS_ANUALES();
					Double rct = 0.0;
					if(baseComercial.getACTIVO_CIRCULANTE() != null && baseComercial.getPASIVO_CIRCULANTE() != null) {
						rct = (baseComercial.getACTIVO_CIRCULANTE() - baseComercial.getPASIVO_CIRCULANTE())/baseComercial.getVENTAS_ANUALES();
					}else {
						rct = null;
					}
					
//					if(rct <= 0.0){
//						cveTab = 1L;
//					}else if (rct > 0.0 || rct < 0.114){
//						cveTab = 2L;
//					}else if(rct >= 0.114 || rct < 0.25){
//						cveTab = 3L;
//					}else if(rct >= 0.25){
//						cveTab = 4L;
//					}else{
//						cveTab = 5L;
//					}
					if(rct != null) {
						if(Double.compare(rct,0.0) == 0 || Double.compare(rct,0.0) < 0){
							cveTab = 1L;
						}else if (Double.compare(rct,0.0) > 0 && Double.compare(rct,0.114) < 0){
							cveTab = 2L;
						}else if(Double.compare(rct,0.114) >= 0 && Double.compare(rct,0.25) < 0){
							cveTab = 3L;
						}else if(Double.compare(rct,0.25) > 0 || Double.compare(rct,0.25) == 0){
							cveTab = 4L;
						}else{
							cveTab = 5L;
						}
					}else {
						cveTab = 5L;
					}
			
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(5L, 20L, cveTab);
					eprcComercialPi.setMayorCol15(valor.shortValue());
					puntajeCuantitativo += valor;					


					//Margen bruto de utilidad
					Double mbu = 0.0;
					//Double mbu = baseComercial.getUTILIDAD_BRUTA()/baseComercial.getVENTAS_ANUALES();
					
					if(baseComercial.getUTILIDAD_BRUTA() != null) {
						mbu = baseComercial.getUTILIDAD_BRUTA()/baseComercial.getVENTAS_ANUALES();
					}else {
						mbu = null;
					}
					
					if(mbu != null) {
						if(Double.compare(mbu,0.06) < 0){
							cveTab = 1L;
						}else if (Double.compare(mbu,0.06) >= 0 && Double.compare(mbu,0.57) < 0){
							cveTab = 2L;
						}else if(Double.compare(mbu,0.57) > 0 || Double.compare(mbu,0.57) == 0){
							cveTab = 3L;
						}else{
							cveTab = 4L;
						}						
					}else {
						cveTab = 4L;
					}

					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(5L, 21L, cveTab);
					eprcComercialPi.setMayorCol16(valor.shortValue());
					puntajeCuantitativo += valor;
										
					
					//Razón de efectivo
					Double ref = null;
					//Double ref = (baseComercial.getEFECTIVO() + baseComercial.getINVERSIONES_A_CORTO())/baseComercial.getPASIVO_CIRCULANTE();
					
					if(baseComercial.getEFECTIVO() != null && baseComercial.getINVERSIONES_A_CORTO() != null) {
						ref = (baseComercial.getEFECTIVO() + baseComercial.getINVERSIONES_A_CORTO())/baseComercial.getPASIVO_CIRCULANTE();
					}else {
						ref = null;
					}
					
					if(ref != null) {
						if(Double.compare(ref,0.003) < 0){
							cveTab = 1L;
						}else if (Double.compare(ref,0.003) >= 0 && Double.compare(ref,0.041) < 0){
							cveTab = 2L;
						}else if(Double.compare(ref,0.041) >= 0 && Double.compare(ref,0.234) < 0){
							cveTab = 3L;
						}else if(Double.compare(ref,0.234) >= 0){
							cveTab = 4L;
						}else{
							cveTab = 5L;
						}						
					}else {
						cveTab = 5L;
					}

					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(5L, 14L, cveTab);
					eprcComercialPi.setMayorCol9(valor.shortValue());
					puntajeCuantitativo += valor;
					
				}
				
//				valor = tabuladorEPRCManejador.evaluarTabuladorInf(TipoCartera.COMERCIAL.getId(), 18L, null, idTamanio==null?null:idTamanio.doubleValue());
//				eprcComercialPi.setMenorCol18(valor.shortValue());
//				puntajeCuantitativo += valor; 
//				
//				valor = tabuladorEPRCManejador.evaluarTabuladorInf(TipoCartera.COMERCIAL.getId(), 19L, null, baseComercial.getBK12_DPD_PROM());
//				eprcComercialPi.setMayorCol1(valor.shortValue());
//				puntajeCuantitativo += valor; 
//				
//				valor = tabuladorEPRCManejador.evaluarTabuladorInf(TipoCartera.COMERCIAL.getId(), 20L, null, baseComercial.getBK12_PCT_PROMT());
//				eprcComercialPi.setMayorCol2(valor.shortValue());
//				puntajeCuantitativo += valor; 
//				
//				valor = tabuladorEPRCManejador.evaluarTabuladorInf(TipoCartera.COMERCIAL.getId(), 21L, null, baseComercial.getBK_12_INST());
//				eprcComercialPi.setMayorCol3(valor.shortValue());
//				puntajeCuantitativo += valor; 
//				
//				valor = tabuladorEPRCManejador.evaluarTabuladorInf(TipoCartera.COMERCIAL.getId(), 22L, null, baseComercial.getNBK12_PCT_PROMT());
//				eprcComercialPi.setMayorCol4(valor.shortValue());
//				puntajeCuantitativo += valor; 
//				
//				valor = tabuladorEPRCManejador.evaluarTabuladorInf(TipoCartera.COMERCIAL.getId(), 23L, null, null); //Aportaciones al infonavit
//				eprcComercialPi.setMayorCol5(valor.shortValue());
//				puntajeCuantitativo += valor; 
//				
//				valor = tabuladorEPRCManejador.evaluarTabuladorInf(TipoCartera.COMERCIAL.getId(), 24L, null, null); //Dias atrasados con el infonavit
//				eprcComercialPi.setMayorCol6(valor.shortValue());
//				puntajeCuantitativo += valor; 
//				
//				valor = tabuladorEPRCManejador.evaluarTabuladorInf(TipoCartera.COMERCIAL.getId(), 25L, null, null);  //Tasa de retencion laboral
//				eprcComercialPi.setMayorCol7(valor.shortValue());
//				puntajeCuantitativo += valor; 
//				
//				
//				
//				Double rotacionActivosTotales =  null;
//				if (baseComercial.getACTIVO_TOTAL() != null && baseComercial.getACTIVO_TOTAL() != 0) {
//					rotacionActivosTotales = ventasAnualizadas / baseComercial.getACTIVO_TOTAL();
//				}
//				valor = tabuladorEPRCManejador.evaluarTabuladorInf(TipoCartera.COMERCIAL.getId(), 26L, null, rotacionActivosTotales);
//				eprcComercialPi.setMayorCol8(valor.shortValue());
//				puntajeCuantitativo += valor; 
//				
//				
//				Double rotacionCapitalTrabajo =  null;
//				if (baseComercial.getACTIVO_CIRCULANTE() != null && baseComercial.getPASIVO_CIRCULANTE() != null ) {
//					rotacionCapitalTrabajo = ventasAnualizadas / (baseComercial.getACTIVO_CIRCULANTE() - baseComercial.getPASIVO_CIRCULANTE());
//				}
//				valor = tabuladorEPRCManejador.evaluarTabuladorInf(TipoCartera.COMERCIAL.getId(), 27L, null, rotacionCapitalTrabajo);
//				eprcComercialPi.setMayorCol9(valor.shortValue());
//				puntajeCuantitativo += valor; 
//				
//				
//				Double rendimientoSobreCapital =  null;
//				if (baseComercial.getCAPITAL_CONTABLE() != null && baseComercial.getUTILIDAD_NETA() != null ) {
//					rendimientoSobreCapital = baseComercial.getUTILIDAD_NETA() / baseComercial.getCAPITAL_CONTABLE();
//				}
//				valor = tabuladorEPRCManejador.evaluarTabuladorInf(TipoCartera.COMERCIAL.getId(), 28L, null, rendimientoSobreCapital);
//				eprcComercialPi.setMayorCol10(valor.shortValue());
//				puntajeCuantitativo += valor; 
				
			}
			
			eprcComercialPi.setPuntajeCuantitativo(puntajeCuantitativo.longValue());
			return puntajeCuantitativo;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","calcular Puntaje Cuantitativo");
		}
			
	}
	
	/**
	 * 
	 * @param idTamanio
	 * @param baseComercial
	 * @return
	 * @throws FinanMadridException
	 */
	public int calcularPuntajeCualitativo(final Integer idTamanio, final SqlEPRCBaseComercial baseComercial, final FmatfTEprcComercialPi eprcComercialPi) throws FinanMadridException {
		log.debug("Calculando puntaje cualitativo...");
		try {
			Integer puntajeCualitativo = 0;
			Long valor = 0L;
			
			if (!Integer.valueOf(1).equals(idTamanio)) {
				

				// Estabilidad Económica
				if(baseComercial.getESTAB_ECONOMICA().equals(1L)){
					valor = 124L;
				}else if(baseComercial.getESTAB_ECONOMICA().equals(2L)){
					valor = 120L;
				}else{
					valor = 121L;
				}
				//valor += tabuladorEPRCManejador.evaluarTabuladorInf(TipoCartera.COMERCIAL.getId(), 29L, null, baseComercial.getESTAB_ECONOMICA()==null?null:baseComercial.getESTAB_ECONOMICA().doubleValue());
				//eprcComercialPi.setMayorCol11(valor.shortValue());
				puntajeCualitativo +=  valor.intValue();
				

				// Intensidad y caracterísitca de la competencia
				//Long clave = baseComercial.getCARACT_COMPETEN();
				
				if (baseComercial.getCARACT_COMPETEN().equals(1L)) {
					valor = 118L; 
				}else if (baseComercial.getCARACT_COMPETEN().equals(2L)) {
					valor = 125L; 
				}else if (baseComercial.getCARACT_COMPETEN().equals(3L)) {
					valor = 131L; 
				}else {
					valor = 123L; 
				}
				//valor = (Long) findUniqueByProperty(UniqueOperation.sum("valorEprcComercial"), "clave", clave, FmatfTCatCaractCompetencia.class);
				//eprcComercialPi.setMayorCol12(valor.shortValue());
				puntajeCualitativo +=  valor.intValue();
				

/*				// Campo 31
				clave = baseComercial.getCONCENTR_PROVEEDOR();
				if (clave == null) {
					clave = 4L; //SIN INFORMACION
				}
				valor = (Long) findUniqueByProperty(UniqueOperation.sum("valorEprcComercial"), "clave",clave, FmatfTCatConcentrProveedor.class);
				//eprcComercialPi.setMayorCol13(valor.shortValue());
				puntajeCualitativo +=  valor.intValue();
*/

				// Clientes
				//clave = baseComercial.getCONCENTR_CLIENTES();
				if (baseComercial.getCONCENTR_CLIENTES().equals(1L)) {
					valor = 141L; 
				}else if (baseComercial.getCONCENTR_CLIENTES().equals(2L)) {
					valor = 123L; 
				}else if (baseComercial.getCONCENTR_CLIENTES().equals(3L)) {
					valor = 97L; 
				}else {
					valor = 100L; 
				}
				//valor = (Long) findUniqueByProperty(UniqueOperation.sum("valorEprcComercial"), "clave", clave, FmatfTCatConcentrClientes.class);
				//eprcComercialPi.setMayorCol14(valor.shortValue());
				puntajeCualitativo +=  valor.intValue();
							

				// Estados Financieros Auditados
				//clave = baseComercial.getAUDITADOS();
				if (baseComercial.getFINANCIEROS_AUDITADOS().equals(1L)) {
					valor = 124L; 
				}else if (baseComercial.getFINANCIEROS_AUDITADOS().equals(2L)) {
					valor = 130L; 
				}else {
					valor = 118L; 
				}
				//valor = (Long) findUniqueByProperty(UniqueOperation.sum("valorEprcComercial"), "clave", clave, EeffAuditados.class);
				//eprcComercialPi.setMayorCol15(valor.shortValue());
				puntajeCualitativo +=  valor.intValue();
				

/*				// Campo 34
				clave = baseComercial.getAGENCIAS_CALIF();
				if (clave == null) {
					clave = 3L; //NO TIENE CALIFICACIONES
				}
				valor = (Long) findUniqueByProperty(UniqueOperation.sum("valorEprcComercial"), "clave", clave, FmatfTCatAgenciasCalific.class);
				//eprcComercialPi.setMayorCol16(valor.shortValue());
				puntajeCualitativo +=  valor.intValue();
				
				// Campo 35
				clave = baseComercial.getINDEPEND_CONSEJO_ADMN();
				if (clave == null) {
					clave = 5L; //SIN INFORMACION
				}
				valor = (Long) findUniqueByProperty(UniqueOperation.sum("valorEprcComercial"), "clave", clave, FmatfTCatIndepConsejoAdmn.class);
				//eprcComercialPi.setMayorCol17(valor.shortValue());
				puntajeCualitativo +=  valor.intValue();
*/
				
				// Estructura Organizacional
				//clave = baseComercial.getESTRUCTURA_ORGA();
				if (baseComercial.getESTRUCTURA_ORGA().equals(1L)) {
					valor = 128L; 
				}else if (baseComercial.getESTRUCTURA_ORGA().equals(2L)) {
					valor = 106L; 
				}else if (baseComercial.getESTRUCTURA_ORGA().equals(3L)) {
					valor = 60L; 
				}else {
					valor = 70L; 
				}
				//valor = (Long) findUniqueByProperty(UniqueOperation.sum("valorEprcComercial"), "clave", clave, FmatfTCatEstrucOrg.class);
				//eprcComercialPi.setMayorCol18(valor.shortValue());
				puntajeCualitativo +=  valor.intValue();
				

				// Composición Accionaria
				//clave = baseComercial.getCOMP_ACCIONARIA();
				if (baseComercial.getCOMP_ACCIONARIA().equals(1L)) {
					valor = 123L; 
				}else if (baseComercial.getCOMP_ACCIONARIA().equals(2L)) {
					valor = 131L; 
				}else if (baseComercial.getCOMP_ACCIONARIA().equals(3L)) {
					valor = 147L; 
				}else {
					valor = 127L; 
				}
				//valor = (Long) findUniqueByProperty(UniqueOperation.sum("valorEprcComercial"), "clave", clave, FmatfTCatCompAccionaria.class);
				//eprcComercialPi.setMayorCol19(valor.shortValue());
				puntajeCualitativo +=  valor.intValue();
				
/*				
				Double liquidezOperativa = null;
				if ((baseComercial.getPASIVO_CIRCULANTE() != null && Math.round(baseComercial.getPASIVO_CIRCULANTE()) > 0) && (baseComercial.getACTIVO_CIRCULANTE() != null && Math.round(baseComercial.getACTIVO_CIRCULANTE()) > 0)) {
					liquidezOperativa = baseComercial.getACTIVO_CIRCULANTE() / baseComercial.getPASIVO_CIRCULANTE();
				}
				valor = ((Integer) tabuladorEPRCManejador.evaluarTabuladorInf(TipoCartera.COMERCIAL.getId(), 38L, null, liquidezOperativa)).longValue();
				//eprcComercialPi.setMayorCol20(valor.shortValue());
				puntajeCualitativo +=  valor.intValue();
				
				Double gastoFinancieros = null;
				if (baseComercial.getUTILIDAD_OPERATIVA() != null && baseComercial.getGASTOS_FINANCIEROS() != null) {
					gastoFinancieros = baseComercial.getUTILIDAD_OPERATIVA() / baseComercial.getGASTOS_FINANCIEROS();
				}
				
				valor = ((Integer) tabuladorEPRCManejador.evaluarTabuladorInf(TipoCartera.COMERCIAL.getId(), 39L, null, gastoFinancieros)).longValue();
				//eprcComercialPi.setMayorCol21(valor.shortValue());
				puntajeCualitativo +=  valor.intValue();
*/
			
			}
			
			eprcComercialPi.setPuntajeCualitativo(puntajeCualitativo.longValue());
			return puntajeCualitativo;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","calcular Puntaje Cualitativo");
		}
	}

	/**
	 * 
	 * @param idTamanio
	 * @param ventasAnualizadas
	 * @param baseComercial
	 * @return
	 * @throws FinanMadridException
	 */
	public int calcularPuntajeCuantitativoIpf(final Integer idTamanio, final Double ventasAnualizadas, final Integer cveAtrasos, final SqlEPRCBaseComercial baseComercial, final FmatfTEprcIpanFnComPi eprcComercialPi) throws FinanMadridException {
		log.debug("Calculando puntaje cuantitativo...");
		try {
			
			Integer puntajeCuantitativo = 0;
//			if (cveAtrasos != null) {
//				atrasos = baseComercial.getBK12_CLEAN().intValue();
//			}
			
			Integer valor = 0;
			Long cveTab = 0L;
			//Periodo actual
			Long idPeriodo = 0L;
			idPeriodo = getMaxID(CatPeriodosContables.class, "idPeriodo") - 1L;	
			
			if(baseComercial.getSCIAN() != null) {
				
			}else {
				baseComercial.setSCIAN(11L);
			}
			
			
			if (Integer.valueOf(1).equals(idTamanio)) {
				
				if(baseComercial.getSCIAN().equals(11L)){

					if(baseComercial.getBK12_PCT_PROMT() != null){
						if(baseComercial.getBK12_PCT_PROMT() >= 0.0 && baseComercial.getBK12_PCT_PROMT() <= 0.73){
							cveTab = 1L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.74 && baseComercial.getBK12_PCT_PROMT() <= 0.89){
							cveTab = 2L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.90 && baseComercial.getBK12_PCT_PROMT() <= 0.95){
							cveTab = 3L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.96 && baseComercial.getBK12_PCT_PROMT() <= 0.99){
							cveTab = 4L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 1.0){
							cveTab = 5L;
						}						
					}else {
						cveTab = 6L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 1L, cveTab);
					eprcComercialPi.setMenorCol1(valor.shortValue());
					puntajeCuantitativo += valor;
					
					
					if(baseComercial.getNBK12_PCT_PROMT() != null){
						if(baseComercial.getNBK12_PCT_PROMT() >= 0.0 && baseComercial.getNBK12_PCT_PROMT() <= 0.57){
							cveTab = 1L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.58 && baseComercial.getNBK12_PCT_PROMT() <= 0.91){
							cveTab = 2L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.92 ){
							cveTab = 3L;
						}						
					} else {
						cveTab = 4L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 2L, cveTab);
					eprcComercialPi.setMenorCol2(valor.shortValue());
					puntajeCuantitativo += valor;					
				
					if(baseComercial.getBK12_IND_QCRA() != null){
						if(baseComercial.getBK12_IND_QCRA() == 0.0){
							cveTab = 1L;
						} else if (baseComercial.getBK12_IND_QCRA() == 1.0){
							cveTab = 2L;
						}						
					} else {
						cveTab = 3L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 3L, cveTab);
					eprcComercialPi.setMenorCol3(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					
					//Max Recibos Impagados en los últimos 4 periodos
					Long recibosImpagados = 0L;
					recibosImpagados = getMax(FmatfTEprcComercial.class, "recibosImpagados", "catPeriodosContables.idPeriodo in ("+idPeriodo+" - 1,"+idPeriodo+" - 2,"+idPeriodo+" -3,"+idPeriodo+" -4) and id.idOper = "+baseComercial.getIdOper());
					
					if(recibosImpagados == 0L){
						cveTab = 1L;
					} else if (recibosImpagados == 1L){
						cveTab = 2L;
					}else if(recibosImpagados >= 2L){
						cveTab = 3L;
					}else {
						cveTab = 4L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 4L, cveTab);
					eprcComercialPi.setMenorCol4(valor.shortValue());
					puntajeCuantitativo += valor;
					
					
					SqlDiasDeAtrasoContratosCliente diasDeAtrasoCliente = tabuladorEPRCManejador.evaluarDiasDeAtrasoPorClienteIpaf(baseComercial.getIdPersona(), idPeriodo);
					Long promedioDias = diasDeAtrasoCliente.getRecibosImpagados()/diasDeAtrasoCliente.getContratosCliente();
					
					if(promedioDias == 0L){
						cveTab = 1L;
					} else if (promedioDias == 1L || promedioDias == 6L){
						cveTab = 2L;
					}else if(promedioDias == 7L || promedioDias == 30L){
						cveTab = 3L;
					}else if(promedioDias > 30L){
						cveTab = 4L;
					}else {
						cveTab = 5L;	
					}					
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 5L, cveTab);
					eprcComercialPi.setMenorCol5(valor.shortValue());
					puntajeCuantitativo += valor;
					
				} else if (baseComercial.getSCIAN().equals(21L) || baseComercial.getSCIAN().equals(22L) || baseComercial.getSCIAN().equals(23L) || baseComercial.getSCIAN().equals(0L)){

					if(baseComercial.getBK12_PCT_PROMT() != null){
						if(baseComercial.getBK12_PCT_PROMT() >= 0.0 && baseComercial.getBK12_PCT_PROMT() <= 0.67){
							cveTab = 1L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.68 && baseComercial.getBK12_PCT_PROMT() <= 0.85){
							cveTab = 2L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.86 && baseComercial.getBK12_PCT_PROMT() <= 0.92){
							cveTab = 3L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.93 && baseComercial.getBK12_PCT_PROMT() <= 0.97){
							cveTab = 4L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.98){
							cveTab = 5L;
						} 						
					} else {
						cveTab = 6L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(2L, 1L, cveTab);
					eprcComercialPi.setMenorCol1(valor.shortValue());
					puntajeCuantitativo += valor;
					
					if(baseComercial.getNBK12_PCT_PROMT() != null){
						if(baseComercial.getNBK12_PCT_PROMT() >= 0.0 && baseComercial.getNBK12_PCT_PROMT() <= 0.50){
							cveTab = 1L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.51 && baseComercial.getNBK12_PCT_PROMT() <= 0.86){
							cveTab = 2L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.87 && baseComercial.getNBK12_PCT_PROMT() <= 0.99){
							cveTab = 3L;
						} else if (baseComercial.getNBK12_PCT_PROMT() == 1.0 ){
							cveTab = 4L;
						}						
					} else {
						cveTab = 5L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(2L, 2L, cveTab);
					eprcComercialPi.setMenorCol2(valor.shortValue());
					puntajeCuantitativo += valor;					
				
					
					if(baseComercial.getBK12_IND_QCRA() != null){
						if(baseComercial.getBK12_IND_QCRA() == 0.0){
							cveTab = 1L;
						} else if (baseComercial.getBK12_IND_QCRA() == 1.0){
							cveTab = 2L;
						}						
					} else {
						cveTab = 3L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(2L, 3L, cveTab);
					eprcComercialPi.setMenorCol3(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					
					//Max Recibos Impagados en los últimos 4 periodos
					Long recibosImpagados = 0L;
					recibosImpagados = getMax(FmatfTEprcComercial.class, "recibosImpagados", "catPeriodosContables.idPeriodo in ("+idPeriodo+" - 1,"+idPeriodo+" - 2,"+idPeriodo+" -3,"+idPeriodo+" -4) and id.idOper = "+baseComercial.getIdOper());
					
					if(recibosImpagados == 0L){
						cveTab = 1L;
					} else if (recibosImpagados == 1L){
						cveTab = 2L;
					}else if(recibosImpagados >= 2L){
						cveTab = 3L;
					}else {
						cveTab = 4L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(2L, 4L, cveTab);
					eprcComercialPi.setMenorCol4(valor.shortValue());
					puntajeCuantitativo += valor;
					
					
					SqlDiasDeAtrasoContratosCliente diasDeAtrasoCliente = tabuladorEPRCManejador.evaluarDiasDeAtrasoPorClienteIpaf(baseComercial.getIdPersona(), idPeriodo);
					Long promedioDias = diasDeAtrasoCliente.getRecibosImpagados()/diasDeAtrasoCliente.getContratosCliente();
					
					if(promedioDias == 0L){
						cveTab = 1L;
					} else if (promedioDias == 1L || promedioDias == 7L){
						cveTab = 2L;
					}else if(promedioDias == 8L || promedioDias == 27L){
						cveTab = 3L;
					}else if(promedioDias == 28L || promedioDias == 38L){
						cveTab = 4L;
					}else if(promedioDias > 38L){
						cveTab = 5L;
					}else {
						cveTab = 6L;	
					}					
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(2L, 5L, cveTab);
					eprcComercialPi.setMenorCol5(valor.shortValue());
					puntajeCuantitativo += valor;					
					
				} else if (baseComercial.getSCIAN().equals(31L) || baseComercial.getSCIAN().equals(32L) || baseComercial.getSCIAN().equals(33L)) {

					if(baseComercial.getBK12_PCT_PROMT() != null){
						if(baseComercial.getBK12_PCT_PROMT() >= 0.0 && baseComercial.getBK12_PCT_PROMT() <= 0.68){
							cveTab = 1L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.69 && baseComercial.getBK12_PCT_PROMT() <= 0.84){
							cveTab = 2L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.85 && baseComercial.getBK12_PCT_PROMT() <= 0.91){
							cveTab = 3L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.92 && baseComercial.getBK12_PCT_PROMT() <= 0.95){
							cveTab = 4L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.96 && baseComercial.getBK12_PCT_PROMT() <= 0.98){
							cveTab = 5L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.99){
							cveTab = 6L;
						}						
					} else {
						cveTab = 7L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(3L, 1L, cveTab);
					eprcComercialPi.setMenorCol1(valor.shortValue());
					puntajeCuantitativo += valor;
					
					if(baseComercial.getNBK12_PCT_PROMT() != null){
						if(baseComercial.getNBK12_PCT_PROMT() >= 0.0 && baseComercial.getNBK12_PCT_PROMT() <= 0.75){
							cveTab = 1L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.76 && baseComercial.getNBK12_PCT_PROMT() <= 0.98){
							cveTab = 2L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.99 ){
							cveTab = 3L;
						}						
					} else {
						cveTab = 4L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(3L, 2L, cveTab);
					eprcComercialPi.setMenorCol2(valor.shortValue());
					puntajeCuantitativo += valor;					
				
					if(baseComercial.getBK12_IND_QCRA() != null){
						if(baseComercial.getBK12_IND_QCRA() == 0.0){
							cveTab = 1L;
						} else if (baseComercial.getBK12_IND_QCRA() == 1.0){
							cveTab = 2L;
						}						
					} else {
						cveTab = 3L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(3L, 3L, cveTab);
					eprcComercialPi.setMenorCol3(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					
					//Max Recibos Impagados en los últimos 4 periodos
					Long recibosImpagados = 0L;
					recibosImpagados = getMax(FmatfTEprcComercial.class, "recibosImpagados", "catPeriodosContables.idPeriodo in ("+idPeriodo+" - 1,"+idPeriodo+" - 2,"+idPeriodo+" -3,"+idPeriodo+" -4) and id.idOper = "+baseComercial.getIdOper());
					
					if(recibosImpagados == 0L){
						cveTab = 1L;
					} else if (recibosImpagados == 1L){
						cveTab = 2L;
					} else if(recibosImpagados == 2L){
						cveTab = 3L;
					} else if(recibosImpagados >= 3L){
						cveTab = 4L;
					} else {
						cveTab = 4L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(3L, 4L, cveTab);
					eprcComercialPi.setMenorCol4(valor.shortValue());
					puntajeCuantitativo += valor;
					
					
					SqlDiasDeAtrasoContratosCliente diasDeAtrasoCliente = tabuladorEPRCManejador.evaluarDiasDeAtrasoPorClienteIpaf(baseComercial.getIdPersona(), idPeriodo);
					Long promedioDias = diasDeAtrasoCliente.getRecibosImpagados()/diasDeAtrasoCliente.getContratosCliente();
					
					if(promedioDias == 0L){
						cveTab = 1L;
					} else if (promedioDias == 1L || promedioDias == 15L){
						cveTab = 2L;
					}else if(promedioDias == 16L || promedioDias == 30L){
						cveTab = 3L;
					}else if(promedioDias > 30L){
						cveTab = 4L;
					}else {
						cveTab = 5L;	
					}					
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(3L, 5L, cveTab);
					eprcComercialPi.setMenorCol5(valor.shortValue());
					puntajeCuantitativo += valor;						
					
				} else if (baseComercial.getSCIAN().equals(43L) || baseComercial.getSCIAN().equals(46L)){
					
					if(baseComercial.getBK12_PCT_PROMT() != null){
						if(baseComercial.getBK12_PCT_PROMT() >= 0.0 && baseComercial.getBK12_PCT_PROMT() <= 0.74){
							cveTab = 1L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.75 && baseComercial.getBK12_PCT_PROMT() <= 0.88){
							cveTab = 2L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.89 && baseComercial.getBK12_PCT_PROMT() <= 0.94){
							cveTab = 3L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.95 && baseComercial.getBK12_PCT_PROMT() <= 0.97){
							cveTab = 4L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.98){
							cveTab = 5L;
						}						
					} else {
						cveTab = 6L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(4L, 1L, cveTab);
					eprcComercialPi.setMenorCol1(valor.shortValue());
					puntajeCuantitativo += valor;
					
					
					if(baseComercial.getNBK12_PCT_PROMT() != null){
						if(baseComercial.getNBK12_PCT_PROMT() >= 0.0 && baseComercial.getNBK12_PCT_PROMT() <= 0.39){
							cveTab = 1L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.40 && baseComercial.getNBK12_PCT_PROMT() <= 0.86){
							cveTab = 2L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.87 && baseComercial.getNBK12_PCT_PROMT() <= 0.99){
							cveTab = 3L;
						} else if (baseComercial.getNBK12_PCT_PROMT() == 1.0 ){
							cveTab = 4L;
						}						
					} else {
						cveTab = 5L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(4L, 2L, cveTab);
					eprcComercialPi.setMenorCol2(valor.shortValue());
					puntajeCuantitativo += valor;					
				
					if(baseComercial.getBK12_IND_QCRA() != null){
						if(baseComercial.getBK12_IND_QCRA() == 0.0){
							cveTab = 1L;
						} else if (baseComercial.getBK12_IND_QCRA() == 1.0){
							cveTab = 2L;
						}						
					} else {
						cveTab = 3L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(4L, 3L, cveTab);
					eprcComercialPi.setMenorCol3(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					
					//Max Recibos Impagados en los últimos 4 periodos
					Long recibosImpagados = 0L;
					recibosImpagados = getMax(FmatfTEprcComercial.class, "recibosImpagados", "catPeriodosContables.idPeriodo in ("+idPeriodo+" - 1,"+idPeriodo+" - 2,"+idPeriodo+" -3,"+idPeriodo+" -4) and id.idOper = "+baseComercial.getIdOper());
					
					if(recibosImpagados == 0L){
						cveTab = 1L;
					} else if (recibosImpagados == 1L || recibosImpagados == 2L){
						cveTab = 2L;
					} else if(recibosImpagados >= 3L){
						cveTab = 3L;
					} else {
						cveTab = 4L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(4L, 4L, cveTab);
					eprcComercialPi.setMenorCol4(valor.shortValue());
					puntajeCuantitativo += valor;
					
					
					SqlDiasDeAtrasoContratosCliente diasDeAtrasoCliente = tabuladorEPRCManejador.evaluarDiasDeAtrasoPorClienteIpaf(baseComercial.getIdPersona(), idPeriodo);
					Long promedioDias = diasDeAtrasoCliente.getRecibosImpagados()/diasDeAtrasoCliente.getContratosCliente();
					
					if(promedioDias == 0L){
						cveTab = 1L;
					} else if (promedioDias == 1L || promedioDias == 13L){
						cveTab = 2L;
					}else if(promedioDias == 14L || promedioDias == 30L){
						cveTab = 3L;
					}else if(promedioDias > 30L){
						cveTab = 4L;
					}else {
						cveTab = 5L;	
					}					
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(4L, 5L, cveTab);
					eprcComercialPi.setMenorCol5(valor.shortValue());
					puntajeCuantitativo += valor;					
					
				} else if (baseComercial.getSCIAN().equals(48L) || baseComercial.getSCIAN().equals(49L) || baseComercial.getSCIAN().equals(51L) ||
						   baseComercial.getSCIAN().equals(52L) || baseComercial.getSCIAN().equals(53L) || baseComercial.getSCIAN().equals(54L) ||
						   baseComercial.getSCIAN().equals(55L) || baseComercial.getSCIAN().equals(56L) || baseComercial.getSCIAN().equals(61L) ||
						   baseComercial.getSCIAN().equals(62L) || baseComercial.getSCIAN().equals(71L) || baseComercial.getSCIAN().equals(72L) ||
					       baseComercial.getSCIAN().equals(81L) || baseComercial.getSCIAN().equals(93L)){
				
					if(baseComercial.getBK12_PCT_PROMT() != null){
						if(baseComercial.getBK12_PCT_PROMT() >= 0.0 && baseComercial.getBK12_PCT_PROMT() <= 0.64){
							cveTab = 1L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.65 && baseComercial.getBK12_PCT_PROMT() <= 0.82){
							cveTab = 2L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.83 && baseComercial.getBK12_PCT_PROMT() <= 0.90){
							cveTab = 3L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.91 && baseComercial.getBK12_PCT_PROMT() <= 0.94){
							cveTab = 4L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.95 && baseComercial.getBK12_PCT_PROMT() <= 0.97){
							cveTab = 5L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.98){
							cveTab = 6L;
						}						
					} else {
						cveTab = 7L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(5L, 1L, cveTab);
					eprcComercialPi.setMenorCol1(valor.shortValue());
					puntajeCuantitativo += valor;
					
					
					if(baseComercial.getNBK12_PCT_PROMT() != null){
						if(baseComercial.getNBK12_PCT_PROMT() >= 0.0 && baseComercial.getNBK12_PCT_PROMT() <= 0.40){
							cveTab = 1L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.41 && baseComercial.getNBK12_PCT_PROMT() <= 0.83){
							cveTab = 2L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.84 && baseComercial.getNBK12_PCT_PROMT() <= 0.96){
							cveTab = 3L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.97 ){
							cveTab = 4L;
						}						
					} else {
						cveTab = 5L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(5L, 2L, cveTab);
					eprcComercialPi.setMenorCol2(valor.shortValue());
					puntajeCuantitativo += valor;					
				
					
					if(baseComercial.getBK12_IND_QCRA() != null){
						if(baseComercial.getBK12_IND_QCRA() == 0.0){
							cveTab = 1L;
						} else if (baseComercial.getBK12_IND_QCRA() == 1.0){
							cveTab = 2L;
						}						
					} else {
						cveTab = 3L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(5L, 3L, cveTab);
					eprcComercialPi.setMenorCol3(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					
					//Max Recibos Impagados en los últimos 4 periodos
					Long recibosImpagados = 0L;
					recibosImpagados = getMax(FmatfTEprcComercial.class, "recibosImpagados", "catPeriodosContables.idPeriodo in ("+idPeriodo+" - 1,"+idPeriodo+" - 2,"+idPeriodo+" -3,"+idPeriodo+" -4) and id.idOper = "+baseComercial.getIdOper());
					
					if(recibosImpagados == 0L){
						cveTab = 1L;
					} else if (recibosImpagados == 1L){
						cveTab = 2L;
					}  else if (recibosImpagados == 2L){
						cveTab = 3L;
					} else if(recibosImpagados >= 3L){
						cveTab = 4L;
					} else {
						cveTab = 5L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(5L, 4L, cveTab);
					eprcComercialPi.setMenorCol4(valor.shortValue());
					puntajeCuantitativo += valor;
					
					
					SqlDiasDeAtrasoContratosCliente diasDeAtrasoCliente = tabuladorEPRCManejador.evaluarDiasDeAtrasoPorClienteIpaf(baseComercial.getIdPersona(), idPeriodo);
					Long promedioDias = diasDeAtrasoCliente.getRecibosImpagados()/diasDeAtrasoCliente.getContratosCliente();
					
					if(promedioDias == 0L){
						cveTab = 1L;
					} else if (promedioDias == 1L || promedioDias == 6L){
						cveTab = 2L;
					}else if(promedioDias == 7L || promedioDias == 24L){
						cveTab = 3L;
					}else if(promedioDias == 25L || promedioDias == 25L){
						cveTab = 4L;
					}else if(promedioDias > 35L){
						cveTab = 5L;
					}else {
						cveTab = 6L;	
					}					
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(5L, 5L, cveTab);
					eprcComercialPi.setMenorCol5(valor.shortValue());
					puntajeCuantitativo += valor;						
					
				}
								
			//MAS DE 14 MILLONES DE UDIS
			} else {
				
				//Sector Agricola
				if(baseComercial.getSCIAN().equals(11L)){
					
					//BK12_PCT_PROMT
					if(baseComercial.getBK12_PCT_PROMT() != null){
						if(baseComercial.getBK12_PCT_PROMT() >= 0.0 && baseComercial.getBK12_PCT_PROMT() <= 0.60){
							cveTab = 1L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.61 && baseComercial.getBK12_PCT_PROMT() <= 0.74){
							cveTab = 2L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.75 && baseComercial.getBK12_PCT_PROMT() <= 0.94){
							cveTab = 3L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.95 && baseComercial.getBK12_PCT_PROMT() <= 1.0){
							cveTab = 4L;
						} 		
					}else {
						cveTab = 5L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 6L, cveTab);
					eprcComercialPi.setMayorCol1(valor.shortValue());
					puntajeCuantitativo += valor;
					
					//NBK12_PCT_PROMT
					if(baseComercial.getNBK12_PCT_PROMT() != null){
						if(baseComercial.getNBK12_PCT_PROMT() >= 0.0 && baseComercial.getNBK12_PCT_PROMT() <= 0.78){
							cveTab = 1L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.79 && baseComercial.getNBK12_PCT_PROMT() <= 0.96){
							cveTab = 2L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.97 && baseComercial.getNBK12_PCT_PROMT() <= 1.0){
							cveTab = 3L;
						}						
					} else {
						cveTab = 4L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 7L, cveTab);
					eprcComercialPi.setMayorCol2(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					//Max Recibos Impagados en los últimos 7 periodos
					Long recibosImpagados = 0L;
					recibosImpagados = getMax(FmatfTEprcComercial.class, "recibosImpagados", "catPeriodosContables.idPeriodo in ("+idPeriodo+","+idPeriodo+" - 1,"+idPeriodo+" - 2,"+idPeriodo+" - 3,"+idPeriodo+" - 4,"+idPeriodo+" - 5,"+idPeriodo+" - 6) " +
							"and id.idOper = "+baseComercial.getIdOper());
					
					if(recibosImpagados == 0L){
						cveTab = 1L;
					} else if (recibosImpagados == 1L){
						cveTab = 2L;
					}  else if (recibosImpagados == 2L){
						cveTab = 3L;
					} else if(recibosImpagados >= 3L){
						cveTab = 4L;
					} else {
						cveTab = 5L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 8L, cveTab);
					eprcComercialPi.setMayorCol3(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					
					//Porcentaje de saldos sin días de atraso en los últimos 4 meses
					List<SqlPorcentajeSaldoSinAtrasos> porcentajeAtrasos = (List<SqlPorcentajeSaldoSinAtrasos>) tabuladorEPRCManejador.porcentajeSaldoSinAtrasos(baseComercial.getIdOper(), idPeriodo);
					Double num = 0.0;
					Double den = 0.0;
					//Long promedioDias = porcentajeAtrasos.getRecibosImpagados()/porcentajeAtrasos.getContratosCliente();
					for (SqlPorcentajeSaldoSinAtrasos sqlPorcentajeSaldoSinAtrasos : porcentajeAtrasos) {
						den += sqlPorcentajeSaldoSinAtrasos.getSaldoCartera();
						if(sqlPorcentajeSaldoSinAtrasos.getRecibosImpagados() == 0){
							num += sqlPorcentajeSaldoSinAtrasos.getSaldoCartera();
						}
					}
					
					Double pct = num/den;
					

					if(Double.compare(pct,0.0) > 0 && Double.compare(pct,0.47) < 0){
						cveTab = 1L;
					}else if (Double.compare(pct,0.47) > 0 && Double.compare(pct,0.68) < 0){
						cveTab = 2L;
					}else if(Double.compare(pct,0.68) >= 0 && Double.compare(pct,0.98) < 0){
						cveTab = 3L;
					}else if(pct >= 0.98){
						cveTab = 4L;
					}else{
						cveTab = 5L;
					}					
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 9L, cveTab);
					eprcComercialPi.setMayorCol4(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					
					//Rendimiento sobre capital
					Double rsc = null;
					
					if(baseComercial.getUTILIDAD_NETA() != null && baseComercial.getCAPITAL_CONTABLE() != null) {
						rsc = baseComercial.getUTILIDAD_NETA()/baseComercial.getCAPITAL_CONTABLE();						
					}else {
						rsc = null;
					}
					
					if(rsc != null) {
						if(baseComercial.getUTILIDAD_NETA() < 0 && baseComercial.getCAPITAL_CONTABLE() < 0){
							cveTab = 1L;
						}else if (rsc < -0.7){
							cveTab = 2L;
						}else if(rsc >= -0.7 || rsc < 3.2){
							cveTab = 3L;
						}else if(rsc >= 3.2 || rsc < 13.4){
							cveTab = 4L;
						}else if(rsc >= 13.4){
							cveTab = 5L;
						}						
					}else {
						cveTab = 6L;
					}					
					

					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 10L, cveTab);
					eprcComercialPi.setMayorCol5(valor.shortValue());
					puntajeCuantitativo += valor;					
						
					
					//Periodo de cobro a deudores
					Double psd = null;
					
					if(baseComercial.getCTAS_Y_DOCS_POR_COBRAR() != null && baseComercial.getVENTAS_ANUALES() != null) {
						psd = 365*(baseComercial.getCTAS_Y_DOCS_POR_COBRAR()/baseComercial.getVENTAS_ANUALES());
					}else {
						psd = null;
					}
							
					
					if(psd != null) {
						if(psd < 38){
							cveTab = 1L;
						}else if (psd >= 38 || psd < 91){
							cveTab = 2L;
						}else if(psd >= 91){
							cveTab = 3L;
						}						
					}else {
						cveTab = 4L;
					}

					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 11L, cveTab);
					eprcComercialPi.setMayorCol6(valor.shortValue());
					puntajeCuantitativo += valor;
					
					
					//Razón de efectivo a activo total
					Double reat = null;
					
					if(baseComercial.getEFECTIVO() != null && baseComercial.getACTIVO_TOTAL() != null) {
						reat = baseComercial.getEFECTIVO()/baseComercial.getACTIVO_TOTAL();
					}else {
						reat = null;
					}
					
					
					if(reat != null) {
						if(reat < 0.1){
							cveTab = 1L;
						}else if (reat >= 0.1 || reat < 2.2){
							cveTab = 2L;
						}else if(reat >= 2.2){
							cveTab = 3L;
						}
					}	
					else {
						cveTab = 4L;						
					}

				
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 12L, cveTab);
					eprcComercialPi.setMayorCol7(valor.shortValue());
					puntajeCuantitativo += valor;
					
					
					//Razón de cobertura de interes
					Double rci = null;
					
					if(baseComercial.getUTILIDAD_OPERATIVA() != null && baseComercial.getGASTOS_POR_INTERESES() != null) {
						rci = baseComercial.getUTILIDAD_OPERATIVA()/baseComercial.getGASTOS_POR_INTERESES();
					}else {
						rci = null;
					}
					
					if(rci != null) {
						if(rci < 0.0){
							cveTab = 1L;
						}else if (rci >= 0.0 || rci < 2.4){
							cveTab = 2L;
						}else if(rci >= 2.4 || rci < 3.5){
							cveTab = 3L;
						}else if(rci >= 3.5){
							cveTab = 4L;
						}						
					}
					else {
						cveTab = 5L;						
					}

		
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 13L, cveTab);
					eprcComercialPi.setMayorCol8(valor.shortValue());
					puntajeCuantitativo += valor;					

				} 
				//Sector Energia, Explotación y Construcción
				else if (baseComercial.getSCIAN().equals(21L) || baseComercial.getSCIAN().equals(22L) || baseComercial.getSCIAN().equals(23L) || baseComercial.getSCIAN().equals(0L)){
				
					//BK12_PCT_PROMT
					if(baseComercial.getBK12_PCT_PROMT() != null){
						if(baseComercial.getBK12_PCT_PROMT() >= 0.0 && baseComercial.getBK12_PCT_PROMT() <= 0.92){
							cveTab = 1L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.93 && baseComercial.getBK12_PCT_PROMT() <= 0.99){
							cveTab = 2L;
						} else if (baseComercial.getBK12_PCT_PROMT() == 1.0){
							cveTab = 3L;
						} 		
					}else {
						cveTab = 4L;
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(2L, 6L, cveTab);
					eprcComercialPi.setMayorCol1(valor.shortValue());
					puntajeCuantitativo += valor;
					
					//NBK12_PCT_PROMT
					if(baseComercial.getNBK12_PCT_PROMT() != null){
						if(baseComercial.getNBK12_PCT_PROMT() >= 0.0 && baseComercial.getNBK12_PCT_PROMT() <= 0.78){
							cveTab = 1L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.79 && baseComercial.getNBK12_PCT_PROMT() <= 0.99){
							cveTab = 2L;
						} else if (baseComercial.getNBK12_PCT_PROMT() == 1.0){
							cveTab = 3L;
						}						
					} else {
						cveTab = 4L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(2L, 7L, cveTab);
					eprcComercialPi.setMayorCol2(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					//Max Recibos Impagados en los últimos 7 periodos
					Long recibosImpagados = 0L;
					recibosImpagados = getMax(FmatfTEprcComercial.class, "recibosImpagados", "catPeriodosContables.idPeriodo in ("+idPeriodo+","+idPeriodo+" - 1,"+idPeriodo+" - 2,"+idPeriodo+" - 3,"+idPeriodo+" - 4,"+idPeriodo+" - 5,"+idPeriodo+" - 6) " +
							"and id.idOper = "+baseComercial.getIdOper());
					
					if(recibosImpagados == 0L){
						cveTab = 1L;
					} else if (recibosImpagados == 1L){
						cveTab = 2L;
					}  else if (recibosImpagados == 2L){
						cveTab = 3L;
					} else if(recibosImpagados >= 3L){
						cveTab = 4L;
					} else {
						cveTab = 5L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(2L, 8L, cveTab);
					eprcComercialPi.setMayorCol3(valor.shortValue());
					puntajeCuantitativo += valor;					
					

					//Porcentaje de saldos sin días de atraso en los últimos 4 meses
					List<SqlPorcentajeSaldoSinAtrasos> porcentajeAtrasos = (List<SqlPorcentajeSaldoSinAtrasos>) tabuladorEPRCManejador.porcentajeSaldoSinAtrasos(baseComercial.getIdOper(), idPeriodo);
					Double num = 0.0;
					Double den = 0.0;
					//Long promedioDias = porcentajeAtrasos.getRecibosImpagados()/porcentajeAtrasos.getContratosCliente();
					for (SqlPorcentajeSaldoSinAtrasos sqlPorcentajeSaldoSinAtrasos : porcentajeAtrasos) {
						den += sqlPorcentajeSaldoSinAtrasos.getSaldoCartera();
						if(sqlPorcentajeSaldoSinAtrasos.getRecibosImpagados() == 0){
							num += sqlPorcentajeSaldoSinAtrasos.getSaldoCartera();
						}
					}
					
					Double pct = num/den;
					

					if(Double.compare(pct,0.0) > 0 && Double.compare(pct,0.5) < 0){
						cveTab = 1L;
					}else if (Double.compare(pct,0.5) > 0 && Double.compare(pct,0.71) < 0){
						cveTab = 2L;
					}else if(Double.compare(pct,0.71) >= 0 && Double.compare(pct,0.95) < 0){
						cveTab = 3L;
					}else if(Double.compare(pct,0.95) >= 0 && Double.compare(pct,1.0) < 0){
						cveTab = 4L;
					}else if(pct == 1.0){
						cveTab = 5L;
					}else{
						cveTab = 6L;
					}					
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(2L, 9L, cveTab);
					eprcComercialPi.setMayorCol4(valor.shortValue());
					puntajeCuantitativo += valor;
					
					//Razón del Efectivo
					Double ref = null;
					//Double ref = (baseComercial.getEFECTIVO() + baseComercial.getINVERSIONES_A_CORTO())/baseComercial.getPASIVO_CIRCULANTE();
					
					if(baseComercial.getEFECTIVO() != null && baseComercial.getINVERSIONES_A_CORTO() != null) {
						ref = (baseComercial.getEFECTIVO() + baseComercial.getINVERSIONES_A_CORTO())/baseComercial.getPASIVO_CIRCULANTE();
					}else {
						ref = null;
					}
					
					if(ref != null) {
						if(Double.compare(ref,0.007) < 0){
							cveTab = 1L;
						}else if (Double.compare(ref,0.007) >= 0 && Double.compare(ref,0.019) < 0){
							cveTab = 2L;
						}else if(Double.compare(ref,0.019) >= 0){
							cveTab = 3L;
						}else{
							cveTab = 4L;
						}						
					}else {
						cveTab = 4L;
					}

					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(2L, 14L, cveTab);
					eprcComercialPi.setMayorCol9(valor.shortValue());
					puntajeCuantitativo += valor;					
						
					
					//Razón de uso de activos fijos
					Double uaf = null;
					
					if(baseComercial.getVENTAS_ANUALES() != null && baseComercial.getPROPIEDAD_PLANTA_EQUIPO() != null) {
						uaf = baseComercial.getVENTAS_ANUALES()/baseComercial.getPROPIEDAD_PLANTA_EQUIPO(); 
					}else {
						uaf = null;
					}
					
					if(uaf != null) {
						if(uaf < 3.87){
							cveTab = 1L;
						}else if (uaf >= 3.87 || uaf < 26.6){
							cveTab = 2L;
						}else if(uaf >= 26.6){
							cveTab = 3L;
						}else{
							cveTab = 4L;
						}						
					}else {
						cveTab = 4L;
					}

					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(2L, 15L, cveTab);
					eprcComercialPi.setMayorCol10(valor.shortValue());
					puntajeCuantitativo += valor;
					
					//Razón de cobertura de interes
					//Double rci = baseComercial.getUTILIDAD_OPERATIVA()/baseComercial.getGASTOS_POR_INTERESES();
					Double rci = null;
					
					if(baseComercial.getUTILIDAD_OPERATIVA() != null && baseComercial.getGASTOS_POR_INTERESES() != null) {
						rci = baseComercial.getUTILIDAD_OPERATIVA()/baseComercial.getGASTOS_POR_INTERESES();
					}else {
						rci = null;
					}
					
					if(rci != null) {
						if(rci < -3.69){
							cveTab = 1L;
						}else if (rci >= -3.69 && rci < 0.0){
							cveTab = 2L;
						}else if(rci >= 0.0 && rci < 1.6){
							cveTab = 3L;
						}else if(rci >= 1.6){
							cveTab = 4L;
						}else{
							cveTab = 5L;
						}
					}else{
						cveTab = 5L;
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(2L, 13L, cveTab);
					eprcComercialPi.setMayorCol8(valor.shortValue());
					puntajeCuantitativo += valor;
					
					
				}
				
				//Sector Manufactura
				else if (baseComercial.getSCIAN().equals(31L) || baseComercial.getSCIAN().equals(32L) || baseComercial.getSCIAN().equals(33L)) {
					
					//BK12_PCT_PROMT
					if(baseComercial.getBK12_PCT_PROMT() != null){
						if(baseComercial.getBK12_PCT_PROMT() >= 0.0 && baseComercial.getBK12_PCT_PROMT() <= 0.85){
							cveTab = 1L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.86 && baseComercial.getBK12_PCT_PROMT() <= 0.92){
							cveTab = 2L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.93 && baseComercial.getBK12_PCT_PROMT() <= 0.95){
							cveTab = 3L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.96 && baseComercial.getBK12_PCT_PROMT() <= 0.99){
							cveTab = 4L;
						}else if (baseComercial.getBK12_PCT_PROMT() == 1.0){
							cveTab = 5L;
						} 		
					}else {
						cveTab = 6L;
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(3L, 6L, cveTab);
					eprcComercialPi.setMayorCol1(valor.shortValue());
					puntajeCuantitativo += valor;
					
					//NBK12_PCT_PROMT
					if(baseComercial.getNBK12_PCT_PROMT() != null){
						if(baseComercial.getNBK12_PCT_PROMT() >= 0.0 && baseComercial.getNBK12_PCT_PROMT() <= 0.73){
							cveTab = 1L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.74 && baseComercial.getNBK12_PCT_PROMT() <= 0.91){
							cveTab = 2L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.92 && baseComercial.getNBK12_PCT_PROMT() <= 0.98){
							cveTab = 3L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.99 && baseComercial.getNBK12_PCT_PROMT() <= 1.0){
							cveTab = 4L;
						} 						
					} else {
						cveTab = 5L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(3L, 7L, cveTab);
					eprcComercialPi.setMayorCol2(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					//Max Recibos Impagados en los últimos 7 periodos
					Long recibosImpagados = 0L;
					recibosImpagados = getMax(FmatfTEprcComercial.class, "recibosImpagados", "catPeriodosContables.idPeriodo in ("+idPeriodo+","+idPeriodo+" - 1,"+idPeriodo+" - 2,"+idPeriodo+" - 3,"+idPeriodo+" - 4,"+idPeriodo+" - 5,"+idPeriodo+" - 6) " +
							"and id.idOper = "+baseComercial.getIdOper());
					
					if(recibosImpagados == 0L){
						cveTab = 1L;
					} else if (recibosImpagados == 1L){
						cveTab = 2L;
					}  else if (recibosImpagados == 2L){
						cveTab = 3L;
					} else if(recibosImpagados >= 3L){
						cveTab = 4L;
					} else {
						cveTab = 5L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(3L, 8L, cveTab);
					eprcComercialPi.setMayorCol3(valor.shortValue());
					puntajeCuantitativo += valor;					
					

					//Porcentaje de saldos sin días de atraso en los últimos 4 meses
					List<SqlPorcentajeSaldoSinAtrasos> porcentajeAtrasos = (List<SqlPorcentajeSaldoSinAtrasos>) tabuladorEPRCManejador.porcentajeSaldoSinAtrasos(baseComercial.getIdOper(), idPeriodo);
					Double num = 0.0;
					Double den = 0.0;
					//Long promedioDias = porcentajeAtrasos.getRecibosImpagados()/porcentajeAtrasos.getContratosCliente();
					for (SqlPorcentajeSaldoSinAtrasos sqlPorcentajeSaldoSinAtrasos : porcentajeAtrasos) {
						den += sqlPorcentajeSaldoSinAtrasos.getSaldoCartera();
						if(sqlPorcentajeSaldoSinAtrasos.getRecibosImpagados() == 0){
							num += sqlPorcentajeSaldoSinAtrasos.getSaldoCartera();
						}
					}
					
					Double pct = num/den;
					

					if(Double.compare(pct,0.0) > 0 && Double.compare(pct,0.67) < 0){
						cveTab = 1L;
					}else if (Double.compare(pct,0.67) > 0 && Double.compare(pct,0.82) < 0){
						cveTab = 2L;
					}else if(Double.compare(pct,0.82) >= 0 && Double.compare(pct,0.96) < 0){
						cveTab = 3L;
					}else if(pct >= 0.96){
						cveTab = 4L;
					}else{
						cveTab = 5L;
					}					
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(3L, 9L, cveTab);
					eprcComercialPi.setMayorCol4(valor.shortValue());
					puntajeCuantitativo += valor;
					
					//Razón de ventas a capital operativo empleado
					//16
					Double rvc = null; 
					
					if(baseComercial.getACTIVO_TOTAL() != null || baseComercial.getPASIVO_CIRCULANTE() != null) {
						rvc = baseComercial.getVENTAS_ANUALES()/(baseComercial.getACTIVO_TOTAL() - baseComercial.getPASIVO_CIRCULANTE());
					}
					
					if(rvc != null) {
						if(rvc <= 0.0){
							cveTab = 1L;
						}else if (rvc > 0.0 || rvc < 1.26){
							cveTab = 2L;
						}else if(rvc >= 1.27 || rvc < 2.9){
							cveTab = 3L;
						}else if(rvc >= 2.9){
							cveTab = 4L;
						}						
					} else{
						cveTab = 5L;
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(3L, 16L, cveTab);
					eprcComercialPi.setMayorCol11(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					//Razón de costo de financiamiento a ventas
					//17
					Double rcf = null;
					
					if(baseComercial.getGASTOS_POR_INTERESES() != null) {
						rcf = baseComercial.getGASTOS_POR_INTERESES()/baseComercial.getVENTAS_ANUALES();
					}
					
					if(rcf != null) {
						if(Double.compare(rcf,0.018) < 0){
							cveTab = 1L;
						}else if (Double.compare(rcf,0.019) > 0 && Double.compare(rcf,0.024) < 0){
							cveTab = 2L;
						}else if(Double.compare(rcf,0.025) >= 0 && Double.compare(rcf,0.045) < 0){
							cveTab = 3L;
						}else if(rcf >= 0.045){
							cveTab = 4L;
						}						
					} else{
						cveTab = 5L;
					}	
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(3L, 17L, cveTab);
					eprcComercialPi.setMayorCol12(valor.shortValue());
					puntajeCuantitativo += valor;						
					
					//Periodo de cobro a deudores
					Double psd = null;
					
					if(baseComercial.getCTAS_Y_DOCS_POR_COBRAR() != null) {
						psd = 365*(baseComercial.getCTAS_Y_DOCS_POR_COBRAR()/baseComercial.getVENTAS_ANUALES());
					}
					
					
					if(psd != null) {
						if(psd < 63){
							cveTab = 1L;
						}else if (psd >= 63 || psd < 200){
							cveTab = 2L;
						}else if(psd >= 200){
							cveTab = 3L;
						}						
					} else{
						cveTab = 4L;
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(3L, 11L, cveTab);
					eprcComercialPi.setMayorCol6(valor.shortValue());
					puntajeCuantitativo += valor;
					
					
					//Razón de efectivo a activo total
					Double reat = null;
					
					if(baseComercial.getEFECTIVO() != null || baseComercial.getACTIVO_TOTAL() != null) {
						reat = baseComercial.getEFECTIVO()/baseComercial.getACTIVO_TOTAL();
					}
					
					if(reat != null) {
						if(reat < 0.6){
							cveTab = 1L;
						}else if (reat >= 0.6 || reat < 7.7){
							cveTab = 2L;
						}else if(reat >= 7.7){
							cveTab = 3L;
						}						
					} else{
						cveTab = 4L;
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(3L, 12L, cveTab);
					eprcComercialPi.setMayorCol7(valor.shortValue());
					puntajeCuantitativo += valor;

					
				}
				//Sector Comercio
				else if (baseComercial.getSCIAN().equals(43L) || baseComercial.getSCIAN().equals(46L)){
					
					//BK12_PCT_PROMT
					if(baseComercial.getBK12_PCT_PROMT() != null){
						if(baseComercial.getBK12_PCT_PROMT() >= 0.0 && baseComercial.getBK12_PCT_PROMT() <= 0.65){
							cveTab = 1L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.66 && baseComercial.getBK12_PCT_PROMT() <= 0.82){
							cveTab = 2L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.83 && baseComercial.getBK12_PCT_PROMT() <= 0.88){
							cveTab = 3L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.89 && baseComercial.getBK12_PCT_PROMT() <= 0.93){
							cveTab = 4L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.94 && baseComercial.getBK12_PCT_PROMT() <= 1.0){
							cveTab = 5L;
						} 
					}else {
						cveTab = 6L;
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(4L, 6L, cveTab);
					eprcComercialPi.setMayorCol1(valor.shortValue());
					puntajeCuantitativo += valor;
					
					//NBK12_PCT_PROMT
					if(baseComercial.getNBK12_PCT_PROMT() != null){
						if(baseComercial.getNBK12_PCT_PROMT() >= 0.0 && baseComercial.getNBK12_PCT_PROMT() <= 0.88){
							cveTab = 1L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.89 && baseComercial.getNBK12_PCT_PROMT() <= 0.98){
							cveTab = 2L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.99 && baseComercial.getNBK12_PCT_PROMT() <= 1.0){
							cveTab = 3L;
						}  						
					} else {
						cveTab = 4L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(4L, 7L, cveTab);
					eprcComercialPi.setMayorCol2(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					//Max Recibos Impagados en los últimos 7 periodos
					Long recibosImpagados = 0L;
					recibosImpagados = getMax(FmatfTEprcComercial.class, "recibosImpagados", "catPeriodosContables.idPeriodo in ("+idPeriodo+","+idPeriodo+" - 1,"+idPeriodo+" - 2,"+idPeriodo+" - 3,"+idPeriodo+" - 4,"+idPeriodo+" - 5,"+idPeriodo+" - 6) " +
							"and id.idOper = "+baseComercial.getIdOper());
					
					if(recibosImpagados == 0L){
						cveTab = 1L;
					} else if (recibosImpagados == 1L){
						cveTab = 2L;
					}  else if (recibosImpagados == 2L){
						cveTab = 3L;
					} else if(recibosImpagados >= 3L){
						cveTab = 4L;
					} else {
						cveTab = 5L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(4L, 8L, cveTab);
					eprcComercialPi.setMayorCol3(valor.shortValue());
					puntajeCuantitativo += valor;					
					

					//Porcentaje de saldos sin días de atraso en los últimos 4 meses
					List<SqlPorcentajeSaldoSinAtrasos> porcentajeAtrasos = (List<SqlPorcentajeSaldoSinAtrasos>) tabuladorEPRCManejador.porcentajeSaldoSinAtrasos(baseComercial.getIdOper(), idPeriodo);
					Double num = 0.0;
					Double den = 0.0;
					//Long promedioDias = porcentajeAtrasos.getRecibosImpagados()/porcentajeAtrasos.getContratosCliente();
					for (SqlPorcentajeSaldoSinAtrasos sqlPorcentajeSaldoSinAtrasos : porcentajeAtrasos) {
						den += sqlPorcentajeSaldoSinAtrasos.getSaldoCartera();
						if(sqlPorcentajeSaldoSinAtrasos.getRecibosImpagados() == 0){
							num += sqlPorcentajeSaldoSinAtrasos.getSaldoCartera();
						}
					}
					
					if (porcentajeAtrasos.isEmpty()) {
						num = 1.0;
						den = 1.0;
					}
					
					Double pct = num/den;
					

					if(Double.compare(pct,0.0) > 0 && Double.compare(pct,0.56) < 0){
						cveTab = 1L;
					}else if (Double.compare(pct,0.56) > 0 && Double.compare(pct,0.93) < 0){
						cveTab = 2L;
					}else if(Double.compare(pct,0.93) >= 0 && Double.compare(pct,1.0) < 0){
						cveTab = 3L;
					}else if(pct >= 1.0){
						cveTab = 4L;
					}else{
						cveTab = 5L;
					}					
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(4L, 9L, cveTab);
					eprcComercialPi.setMayorCol4(valor.shortValue());
					puntajeCuantitativo += valor;
					
					//Rotación de activos totales
					//18 Col13
					Double rat = null;
					if(baseComercial.getVENTAS_ANUALES() != null && baseComercial.getACTIVO_TOTAL() != null) {
						rat = baseComercial.getVENTAS_ANUALES()/baseComercial.getACTIVO_TOTAL();
					}else {
						rat = null;
					}
					
					if(rat != null) {
						if(rat <= 0.93){
							cveTab = 1L;
						}else if (rat > 0.93 || rat < 1.28){
							cveTab = 2L;
						}else if(rat >= 1.28 || rat < 1.57){
							cveTab = 3L;
						}else if(rat >= 1.57){
							cveTab = 4L;
						}
					} else {
						cveTab = 5L;
					}					
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(4L, 18L, cveTab);
					eprcComercialPi.setMayorCol13(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					//Razón de costo de financiamiento a ventas
					//17
					Double rcf = null;
					
					if(baseComercial.getGASTOS_POR_INTERESES() != null && baseComercial.getVENTAS_ANUALES() != null) {
						rcf = baseComercial.getGASTOS_POR_INTERESES()/baseComercial.getVENTAS_ANUALES();
					} else {
						rcf = null;
					}					
					
					
					if(rcf != null) {
						if(Double.compare(rcf,0.014) < 0){
							cveTab = 1L;
						}else if (Double.compare(rcf,0.014) > 0 && Double.compare(rcf,0.048) < 0){
							cveTab = 2L;
						}else if(rcf >= 0.048){
							cveTab = 3L;
						}						
					} else {
						cveTab = 4L;
					}	
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(4L, 17L, cveTab);
					eprcComercialPi.setMayorCol12(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					//Periodo de pago a acreedores
					//19 Col14  
					Double ppa = null;
					if(baseComercial.getPROVEEDORES() != null && baseComercial.getPRESTAMOS_A_CORTO() != null && baseComercial.getCOSTO_DE_VENTAS() != null) {
						ppa = 365*((baseComercial.getPROVEEDORES() + baseComercial.getPRESTAMOS_A_CORTO())/baseComercial.getCOSTO_DE_VENTAS());
					}else {
						ppa = null;
					}

					if(ppa != null) {
						if(ppa < 100){
							cveTab = 1L;
						}else if (ppa >= 100 && ppa < 215){
							cveTab = 2L;
						}else if (ppa >= 215 && ppa < 431){
							cveTab = 3L;
						}else if(ppa >= 431){
							cveTab = 4L;
						}						
					} else {
						cveTab = 5L;
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(4L, 19L, cveTab);
					eprcComercialPi.setMayorCol14(valor.shortValue());
					puntajeCuantitativo += valor;										
					
					//Razón de efectivo a activo total
					//12
					Double reat = null;
					if(baseComercial.getEFECTIVO() != null && baseComercial.getACTIVO_TOTAL() != null) {
						reat = baseComercial.getEFECTIVO()/baseComercial.getACTIVO_TOTAL();
					} else {
						reat = null;
					}
					
					if(reat != null) {
						if(reat < 0.3){
							cveTab = 1L;
						}else if (reat >= 0.3 || reat < 1.6){
							cveTab = 2L;
						}else if(reat >= 1.6){
							cveTab = 3L;
						}						
					} else {
						cveTab = 4L;
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(4L, 12L, cveTab);
					eprcComercialPi.setMayorCol7(valor.shortValue());
					puntajeCuantitativo += valor;					
					
				}
				//Sector Servicios
				else if (baseComercial.getSCIAN().equals(48L) || baseComercial.getSCIAN().equals(49L) || baseComercial.getSCIAN().equals(51L) ||
						   baseComercial.getSCIAN().equals(52L) || baseComercial.getSCIAN().equals(53L) || baseComercial.getSCIAN().equals(54L) ||
						   baseComercial.getSCIAN().equals(55L) || baseComercial.getSCIAN().equals(56L) || baseComercial.getSCIAN().equals(61L) ||
						   baseComercial.getSCIAN().equals(62L) || baseComercial.getSCIAN().equals(71L) || baseComercial.getSCIAN().equals(72L) ||
					       baseComercial.getSCIAN().equals(81L) || baseComercial.getSCIAN().equals(93L)){
					
					System.out.println("SOY SERVICIOS");
					
					//BK12_PCT_PROMT
					if(baseComercial.getBK12_PCT_PROMT() != null){
						if(baseComercial.getBK12_PCT_PROMT() >= 0.0 && baseComercial.getBK12_PCT_PROMT() <= 0.57){
							cveTab = 1L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.58 && baseComercial.getBK12_PCT_PROMT() <= 0.76){
							cveTab = 2L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.77 && baseComercial.getBK12_PCT_PROMT() <= 0.91){
							cveTab = 3L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.92 && baseComercial.getBK12_PCT_PROMT() <= 0.97){
							cveTab = 4L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.98 && baseComercial.getBK12_PCT_PROMT() <= 0.99){
							cveTab = 5L;
						} else if (baseComercial.getBK12_PCT_PROMT() == 1.00){
							cveTab = 6L;
						} 						
					}else {
						cveTab = 7L;
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(5L, 6L, cveTab);
					eprcComercialPi.setMayorCol1(valor.shortValue());
					puntajeCuantitativo += valor;
					
					//NBK12_PCT_PROMT
					if(baseComercial.getNBK12_PCT_PROMT() != null){
						if(baseComercial.getNBK12_PCT_PROMT() >= 0.0 && baseComercial.getNBK12_PCT_PROMT() <= 0.81){
							cveTab = 1L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.82 && baseComercial.getNBK12_PCT_PROMT() <= 0.99){
							cveTab = 2L;
						} else if (baseComercial.getNBK12_PCT_PROMT() == 1.00){
							cveTab = 3L;
						}						
					} else {
						cveTab = 4L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(5L, 7L, cveTab);
					eprcComercialPi.setMayorCol2(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					//Max Recibos Impagados en los últimos 7 periodos
					Long recibosImpagados = 0L;
					recibosImpagados = getMax(FmatfTEprcComercial.class, "recibosImpagados", "catPeriodosContables.idPeriodo in ("+idPeriodo+","+idPeriodo+" - 1,"+idPeriodo+" - 2,"+idPeriodo+" - 3,"+idPeriodo+" - 4,"+idPeriodo+" - 5,"+idPeriodo+" - 6) " +
							"and id.idOper = "+baseComercial.getIdOper());
					
					if(recibosImpagados == 0L){
						cveTab = 1L;
					} else if (recibosImpagados == 1L){
						cveTab = 2L;
					}  else if (recibosImpagados == 2L){
						cveTab = 3L;
					} else if(recibosImpagados >= 3L){
						cveTab = 4L;
					} else {
						cveTab = 5L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(5L, 8L, cveTab);
					eprcComercialPi.setMayorCol3(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					//Porcentaje de saldos sin días de atraso en los últimos 4 meses
					List<SqlPorcentajeSaldoSinAtrasos> porcentajeAtrasos = (List<SqlPorcentajeSaldoSinAtrasos>) tabuladorEPRCManejador.porcentajeSaldoSinAtrasos(baseComercial.getIdOper(), idPeriodo);
					Double num = 0.0;
					Double den = 0.0;
					//Long promedioDias = porcentajeAtrasos.getRecibosImpagados()/porcentajeAtrasos.getContratosCliente();
					for (SqlPorcentajeSaldoSinAtrasos sqlPorcentajeSaldoSinAtrasos : porcentajeAtrasos) {
						den += sqlPorcentajeSaldoSinAtrasos.getSaldoCartera();
						if(sqlPorcentajeSaldoSinAtrasos.getRecibosImpagados() == 0){
							num += sqlPorcentajeSaldoSinAtrasos.getSaldoCartera();
						}
					}
					
					Double pct = num/den;
					
					if(porcentajeAtrasos.isEmpty()) {
						pct = 1.0;
					}
					

					if(Double.compare(pct,0.0) > 0 && Double.compare(pct,0.65) < 0){
						cveTab = 1L;
					}else if (Double.compare(pct,0.65) > 0 && Double.compare(pct,0.87) < 0){
						cveTab = 2L;
					}else if(Double.compare(pct,0.87) >= 0 && Double.compare(pct,1.0) < 0){
						cveTab = 3L;
					}else if(pct == 1.0){
						cveTab = 4L;
					}else{
						cveTab = 5L;
					}					
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(5L, 9L, cveTab);
					eprcComercialPi.setMayorCol4(valor.shortValue());
					puntajeCuantitativo += valor;
					

					//Razón de capital de trabajo a ventas
					//Double rct = ((baseComercial.getACTIVO_CIRCULANTE()==null?0:baseComercial.getACTIVO_CIRCULANTE()) - (baseComercial.getPASIVO_CIRCULANTE()==null?0:baseComercial.getPASIVO_CIRCULANTE()))/baseComercial.getVENTAS_ANUALES();
					Double rct = 0.0;
					if(baseComercial.getACTIVO_CIRCULANTE() != null && baseComercial.getPASIVO_CIRCULANTE() != null) {
						rct = (baseComercial.getACTIVO_CIRCULANTE() - baseComercial.getPASIVO_CIRCULANTE())/baseComercial.getVENTAS_ANUALES();
					}else {
						rct = null;
					}
					
//					if(rct <= 0.0){
//						cveTab = 1L;
//					}else if (rct > 0.0 || rct < 0.114){
//						cveTab = 2L;
//					}else if(rct >= 0.114 || rct < 0.25){
//						cveTab = 3L;
//					}else if(rct >= 0.25){
//						cveTab = 4L;
//					}else{
//						cveTab = 5L;
//					}
					if(rct != null) {
						if(Double.compare(rct,0.0) == 0 || Double.compare(rct,0.0) < 0){
							cveTab = 1L;
						}else if (Double.compare(rct,0.0) > 0 && Double.compare(rct,0.114) < 0){
							cveTab = 2L;
						}else if(Double.compare(rct,0.114) >= 0 && Double.compare(rct,0.25) < 0){
							cveTab = 3L;
						}else if(Double.compare(rct,0.25) > 0 || Double.compare(rct,0.25) == 0){
							cveTab = 4L;
						}else{
							cveTab = 5L;
						}
					}else {
						cveTab = 5L;
					}
			
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(5L, 20L, cveTab);
					eprcComercialPi.setMayorCol15(valor.shortValue());
					puntajeCuantitativo += valor;					


					//Margen bruto de utilidad
					Double mbu = 0.0;
					//Double mbu = baseComercial.getUTILIDAD_BRUTA()/baseComercial.getVENTAS_ANUALES();
					
					if(baseComercial.getUTILIDAD_BRUTA() != null) {
						mbu = baseComercial.getUTILIDAD_BRUTA()/baseComercial.getVENTAS_ANUALES();
					}else {
						mbu = null;
					}
					
					if(mbu != null) {
						if(Double.compare(mbu,0.06) < 0){
							cveTab = 1L;
						}else if (Double.compare(mbu,0.06) >= 0 && Double.compare(mbu,0.57) < 0){
							cveTab = 2L;
						}else if(Double.compare(mbu,0.57) > 0 || Double.compare(mbu,0.57) == 0){
							cveTab = 3L;
						}else{
							cveTab = 4L;
						}						
					}else {
						cveTab = 4L;
					}

					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(5L, 21L, cveTab);
					eprcComercialPi.setMayorCol16(valor.shortValue());
					puntajeCuantitativo += valor;
										
					
					//Razón de efectivo
					Double ref = null;
					//Double ref = (baseComercial.getEFECTIVO() + baseComercial.getINVERSIONES_A_CORTO())/baseComercial.getPASIVO_CIRCULANTE();
					
					if(baseComercial.getEFECTIVO() != null && baseComercial.getINVERSIONES_A_CORTO() != null) {
						ref = (baseComercial.getEFECTIVO() + baseComercial.getINVERSIONES_A_CORTO())/baseComercial.getPASIVO_CIRCULANTE();
					}else {
						ref = null;
					}
					
					if(ref != null) {
						if(Double.compare(ref,0.003) < 0){
							cveTab = 1L;
						}else if (Double.compare(ref,0.003) >= 0 && Double.compare(ref,0.041) < 0){
							cveTab = 2L;
						}else if(Double.compare(ref,0.041) >= 0 && Double.compare(ref,0.234) < 0){
							cveTab = 3L;
						}else if(Double.compare(ref,0.234) >= 0){
							cveTab = 4L;
						}else{
							cveTab = 5L;
						}						
					}else {
						cveTab = 5L;
					}

					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(5L, 14L, cveTab);
					eprcComercialPi.setMayorCol9(valor.shortValue());
					puntajeCuantitativo += valor;
					
				}
				
				
			}
			
			eprcComercialPi.setPuntajeCuantitativo(puntajeCuantitativo.longValue());
			return puntajeCuantitativo;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","calcular Puntaje Cuantitativo");
		}
			
	}
	
	/**
	 * 
	 * @param idTamanio
	 * @param baseComercial
	 * @return
	 * @throws FinanMadridException
	 */
	public int calcularPuntajeCualitativoIpf(final Integer idTamanio, final SqlEPRCBaseComercial baseComercial, final FmatfTEprcIpanFnComPi eprcComercialPi) throws FinanMadridException {
		log.debug("Calculando puntaje cualitativo...");
		try {
			Integer puntajeCualitativo = 0;
			Long valor = 0L;
			
			if (!Integer.valueOf(1).equals(idTamanio)) {
				

				// Estabilidad Económica
				if(baseComercial.getESTAB_ECONOMICA().equals(1L)){
					valor = 124L;
				}else if(baseComercial.getESTAB_ECONOMICA().equals(2L)){
					valor = 120L;
				}else{
					valor = 121L;
				}
				//valor += tabuladorEPRCManejador.evaluarTabuladorInf(TipoCartera.COMERCIAL.getId(), 29L, null, baseComercial.getESTAB_ECONOMICA()==null?null:baseComercial.getESTAB_ECONOMICA().doubleValue());
				//eprcComercialPi.setMayorCol11(valor.shortValue());
				puntajeCualitativo +=  valor.intValue();
				

				// Intensidad y caracterísitca de la competencia
				//Long clave = baseComercial.getCARACT_COMPETEN();
				
				if (baseComercial.getCARACT_COMPETEN().equals(1L)) {
					valor = 118L; 
				}else if (baseComercial.getCARACT_COMPETEN().equals(2L)) {
					valor = 125L; 
				}else if (baseComercial.getCARACT_COMPETEN().equals(3L)) {
					valor = 131L; 
				}else {
					valor = 123L; 
				}
				//valor = (Long) findUniqueByProperty(UniqueOperation.sum("valorEprcComercial"), "clave", clave, FmatfTCatCaractCompetencia.class);
				//eprcComercialPi.setMayorCol12(valor.shortValue());
				puntajeCualitativo +=  valor.intValue();
				

/*				// Campo 31
				clave = baseComercial.getCONCENTR_PROVEEDOR();
				if (clave == null) {
					clave = 4L; //SIN INFORMACION
				}
				valor = (Long) findUniqueByProperty(UniqueOperation.sum("valorEprcComercial"), "clave",clave, FmatfTCatConcentrProveedor.class);
				//eprcComercialPi.setMayorCol13(valor.shortValue());
				puntajeCualitativo +=  valor.intValue();
*/

				// Clientes
				//clave = baseComercial.getCONCENTR_CLIENTES();
				if (baseComercial.getCONCENTR_CLIENTES().equals(1L)) {
					valor = 141L; 
				}else if (baseComercial.getCONCENTR_CLIENTES().equals(2L)) {
					valor = 123L; 
				}else if (baseComercial.getCONCENTR_CLIENTES().equals(3L)) {
					valor = 97L; 
				}else {
					valor = 100L; 
				}
				//valor = (Long) findUniqueByProperty(UniqueOperation.sum("valorEprcComercial"), "clave", clave, FmatfTCatConcentrClientes.class);
				//eprcComercialPi.setMayorCol14(valor.shortValue());
				puntajeCualitativo +=  valor.intValue();
							

				// Estados Financieros Auditados
				//clave = baseComercial.getAUDITADOS();
				if (baseComercial.getFINANCIEROS_AUDITADOS().equals(1L)) {
					valor = 124L; 
				}else if (baseComercial.getFINANCIEROS_AUDITADOS().equals(2L)) {
					valor = 130L; 
				}else {
					valor = 118L; 
				}
				//valor = (Long) findUniqueByProperty(UniqueOperation.sum("valorEprcComercial"), "clave", clave, EeffAuditados.class);
				//eprcComercialPi.setMayorCol15(valor.shortValue());
				puntajeCualitativo +=  valor.intValue();
				

/*				// Campo 34
				clave = baseComercial.getAGENCIAS_CALIF();
				if (clave == null) {
					clave = 3L; //NO TIENE CALIFICACIONES
				}
				valor = (Long) findUniqueByProperty(UniqueOperation.sum("valorEprcComercial"), "clave", clave, FmatfTCatAgenciasCalific.class);
				//eprcComercialPi.setMayorCol16(valor.shortValue());
				puntajeCualitativo +=  valor.intValue();
				
				// Campo 35
				clave = baseComercial.getINDEPEND_CONSEJO_ADMN();
				if (clave == null) {
					clave = 5L; //SIN INFORMACION
				}
				valor = (Long) findUniqueByProperty(UniqueOperation.sum("valorEprcComercial"), "clave", clave, FmatfTCatIndepConsejoAdmn.class);
				//eprcComercialPi.setMayorCol17(valor.shortValue());
				puntajeCualitativo +=  valor.intValue();
*/
				
				// Estructura Organizacional
				//clave = baseComercial.getESTRUCTURA_ORGA();
				if (baseComercial.getESTRUCTURA_ORGA().equals(1L)) {
					valor = 128L; 
				}else if (baseComercial.getESTRUCTURA_ORGA().equals(2L)) {
					valor = 106L; 
				}else if (baseComercial.getESTRUCTURA_ORGA().equals(3L)) {
					valor = 60L; 
				}else {
					valor = 70L; 
				}
				//valor = (Long) findUniqueByProperty(UniqueOperation.sum("valorEprcComercial"), "clave", clave, FmatfTCatEstrucOrg.class);
				//eprcComercialPi.setMayorCol18(valor.shortValue());
				puntajeCualitativo +=  valor.intValue();
				

				// Composición Accionaria
				//clave = baseComercial.getCOMP_ACCIONARIA();
				if (baseComercial.getCOMP_ACCIONARIA().equals(1L)) {
					valor = 123L; 
				}else if (baseComercial.getCOMP_ACCIONARIA().equals(2L)) {
					valor = 131L; 
				}else if (baseComercial.getCOMP_ACCIONARIA().equals(3L)) {
					valor = 147L; 
				}else {
					valor = 127L; 
				}
				//valor = (Long) findUniqueByProperty(UniqueOperation.sum("valorEprcComercial"), "clave", clave, FmatfTCatCompAccionaria.class);
				//eprcComercialPi.setMayorCol19(valor.shortValue());
				puntajeCualitativo +=  valor.intValue();
				
/*				
				Double liquidezOperativa = null;
				if ((baseComercial.getPASIVO_CIRCULANTE() != null && Math.round(baseComercial.getPASIVO_CIRCULANTE()) > 0) && (baseComercial.getACTIVO_CIRCULANTE() != null && Math.round(baseComercial.getACTIVO_CIRCULANTE()) > 0)) {
					liquidezOperativa = baseComercial.getACTIVO_CIRCULANTE() / baseComercial.getPASIVO_CIRCULANTE();
				}
				valor = ((Integer) tabuladorEPRCManejador.evaluarTabuladorInf(TipoCartera.COMERCIAL.getId(), 38L, null, liquidezOperativa)).longValue();
				//eprcComercialPi.setMayorCol20(valor.shortValue());
				puntajeCualitativo +=  valor.intValue();
				
				Double gastoFinancieros = null;
				if (baseComercial.getUTILIDAD_OPERATIVA() != null && baseComercial.getGASTOS_FINANCIEROS() != null) {
					gastoFinancieros = baseComercial.getUTILIDAD_OPERATIVA() / baseComercial.getGASTOS_FINANCIEROS();
				}
				
				valor = ((Integer) tabuladorEPRCManejador.evaluarTabuladorInf(TipoCartera.COMERCIAL.getId(), 39L, null, gastoFinancieros)).longValue();
				//eprcComercialPi.setMayorCol21(valor.shortValue());
				puntajeCualitativo +=  valor.intValue();
*/
			
			}
			
			eprcComercialPi.setPuntajeCualitativo(puntajeCualitativo.longValue());
			return puntajeCualitativo;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","calcular Puntaje Cualitativo");
		}
	}
	
	/**
	 * 
	 * @param idTamanio
	 * @param ventasAnualizadas
	 * @param baseComercial
	 * @return
	 * @throws FinanMadridException
	 */
	public int calcularPuntajeCuantitativoIpc(final Integer idTamanio, final Double ventasAnualizadas, final Integer cveAtrasos, final SqlEPRCBaseComercial baseComercial, final FmatfTEprcIpanCiComPi eprcComercialPi) throws FinanMadridException {
		log.debug("Calculando puntaje cuantitativo...");
		try {
			
			Integer puntajeCuantitativo = 0;
//			if (cveAtrasos != null) {
//				atrasos = baseComercial.getBK12_CLEAN().intValue();
//			}
			
			Integer valor = 0;
			Long cveTab = 0L;
			//Periodo actual
			Long idPeriodo = 0L;
			idPeriodo = getMaxID(CatPeriodosContables.class, "idPeriodo") - 1L;
			
			if(baseComercial.getSCIAN() != null) {
				
			}else {
				baseComercial.setSCIAN(11L);
			}			
			
			if (Integer.valueOf(1).equals(idTamanio)) {
				
				if(baseComercial.getSCIAN().equals(11L)){

					if(baseComercial.getBK12_PCT_PROMT() != null){
						if(baseComercial.getBK12_PCT_PROMT() >= 0.0 && baseComercial.getBK12_PCT_PROMT() <= 0.73){
							cveTab = 1L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.74 && baseComercial.getBK12_PCT_PROMT() <= 0.89){
							cveTab = 2L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.90 && baseComercial.getBK12_PCT_PROMT() <= 0.95){
							cveTab = 3L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.96 && baseComercial.getBK12_PCT_PROMT() <= 0.99){
							cveTab = 4L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 1.0){
							cveTab = 5L;
						}						
					}else {
						cveTab = 6L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 1L, cveTab);
					eprcComercialPi.setMenorCol1(valor.shortValue());
					puntajeCuantitativo += valor;
					
					
					if(baseComercial.getNBK12_PCT_PROMT() != null){
						if(baseComercial.getNBK12_PCT_PROMT() >= 0.0 && baseComercial.getNBK12_PCT_PROMT() <= 0.57){
							cveTab = 1L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.58 && baseComercial.getNBK12_PCT_PROMT() <= 0.91){
							cveTab = 2L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.92 ){
							cveTab = 3L;
						}						
					} else {
						cveTab = 4L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 2L, cveTab);
					eprcComercialPi.setMenorCol2(valor.shortValue());
					puntajeCuantitativo += valor;					
				
					if(baseComercial.getBK12_IND_QCRA() != null){
						if(baseComercial.getBK12_IND_QCRA() == 0.0){
							cveTab = 1L;
						} else if (baseComercial.getBK12_IND_QCRA() == 1.0){
							cveTab = 2L;
						}						
					} else {
						cveTab = 3L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 3L, cveTab);
					eprcComercialPi.setMenorCol3(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					
					//Max Recibos Impagados en los últimos 4 periodos
					Long recibosImpagados = 0L;
					recibosImpagados = getMax(FmatfTEprcComercial.class, "recibosImpagados", "catPeriodosContables.idPeriodo in ("+idPeriodo+" - 1,"+idPeriodo+" - 2,"+idPeriodo+" -3,"+idPeriodo+" -4) and id.idOper = "+baseComercial.getIdOper());
					
					if(recibosImpagados == 0L){
						cveTab = 1L;
					} else if (recibosImpagados == 1L){
						cveTab = 2L;
					}else if(recibosImpagados >= 2L){
						cveTab = 3L;
					}else {
						cveTab = 4L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 4L, cveTab);
					eprcComercialPi.setMenorCol4(valor.shortValue());
					puntajeCuantitativo += valor;
					
					
					SqlDiasDeAtrasoContratosCliente diasDeAtrasoCliente = tabuladorEPRCManejador.evaluarDiasDeAtrasoPorClienteIpac(baseComercial.getIdPersona(), idPeriodo);
					Long promedioDias = diasDeAtrasoCliente.getRecibosImpagados()/diasDeAtrasoCliente.getContratosCliente();
					
					if(promedioDias == 0L){
						cveTab = 1L;
					} else if (promedioDias == 1L || promedioDias == 6L){
						cveTab = 2L;
					}else if(promedioDias == 7L || promedioDias == 30L){
						cveTab = 3L;
					}else if(promedioDias > 30L){
						cveTab = 4L;
					}else {
						cveTab = 5L;	
					}					
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 5L, cveTab);
					eprcComercialPi.setMenorCol5(valor.shortValue());
					puntajeCuantitativo += valor;
					
				} else if (baseComercial.getSCIAN().equals(21L) || baseComercial.getSCIAN().equals(22L) || baseComercial.getSCIAN().equals(23L) || baseComercial.getSCIAN().equals(0L)){

					if(baseComercial.getBK12_PCT_PROMT() != null){
						if(baseComercial.getBK12_PCT_PROMT() >= 0.0 && baseComercial.getBK12_PCT_PROMT() <= 0.67){
							cveTab = 1L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.68 && baseComercial.getBK12_PCT_PROMT() <= 0.85){
							cveTab = 2L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.86 && baseComercial.getBK12_PCT_PROMT() <= 0.92){
							cveTab = 3L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.93 && baseComercial.getBK12_PCT_PROMT() <= 0.97){
							cveTab = 4L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.98){
							cveTab = 5L;
						} 						
					} else {
						cveTab = 6L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(2L, 1L, cveTab);
					eprcComercialPi.setMenorCol1(valor.shortValue());
					puntajeCuantitativo += valor;
					
					if(baseComercial.getNBK12_PCT_PROMT() != null){
						if(baseComercial.getNBK12_PCT_PROMT() >= 0.0 && baseComercial.getNBK12_PCT_PROMT() <= 0.50){
							cveTab = 1L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.51 && baseComercial.getNBK12_PCT_PROMT() <= 0.86){
							cveTab = 2L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.87 && baseComercial.getNBK12_PCT_PROMT() <= 0.99){
							cveTab = 3L;
						} else if (baseComercial.getNBK12_PCT_PROMT() == 1.0 ){
							cveTab = 4L;
						}						
					} else {
						cveTab = 5L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(2L, 2L, cveTab);
					eprcComercialPi.setMenorCol2(valor.shortValue());
					puntajeCuantitativo += valor;					
				
					
					if(baseComercial.getBK12_IND_QCRA() != null){
						if(baseComercial.getBK12_IND_QCRA() == 0.0){
							cveTab = 1L;
						} else if (baseComercial.getBK12_IND_QCRA() == 1.0){
							cveTab = 2L;
						}						
					} else {
						cveTab = 3L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(2L, 3L, cveTab);
					eprcComercialPi.setMenorCol3(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					
					//Max Recibos Impagados en los últimos 4 periodos
					Long recibosImpagados = 0L;
					recibosImpagados = getMax(FmatfTEprcComercial.class, "recibosImpagados", "catPeriodosContables.idPeriodo in ("+idPeriodo+" - 1,"+idPeriodo+" - 2,"+idPeriodo+" -3,"+idPeriodo+" -4) and id.idOper = "+baseComercial.getIdOper());
					
					if(recibosImpagados == 0L){
						cveTab = 1L;
					} else if (recibosImpagados == 1L){
						cveTab = 2L;
					}else if(recibosImpagados >= 2L){
						cveTab = 3L;
					}else {
						cveTab = 4L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(2L, 4L, cveTab);
					eprcComercialPi.setMenorCol4(valor.shortValue());
					puntajeCuantitativo += valor;
					
					
					SqlDiasDeAtrasoContratosCliente diasDeAtrasoCliente = tabuladorEPRCManejador.evaluarDiasDeAtrasoPorClienteIpac(baseComercial.getIdPersona(), idPeriodo);
					Long promedioDias = diasDeAtrasoCliente.getRecibosImpagados()/diasDeAtrasoCliente.getContratosCliente();
					
					if(promedioDias == 0L){
						cveTab = 1L;
					} else if (promedioDias == 1L || promedioDias == 7L){
						cveTab = 2L;
					}else if(promedioDias == 8L || promedioDias == 27L){
						cveTab = 3L;
					}else if(promedioDias == 28L || promedioDias == 38L){
						cveTab = 4L;
					}else if(promedioDias > 38L){
						cveTab = 5L;
					}else {
						cveTab = 6L;	
					}					
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(2L, 5L, cveTab);
					eprcComercialPi.setMenorCol5(valor.shortValue());
					puntajeCuantitativo += valor;					
					
				} else if (baseComercial.getSCIAN().equals(31L) || baseComercial.getSCIAN().equals(32L) || baseComercial.getSCIAN().equals(33L)) {

					if(baseComercial.getBK12_PCT_PROMT() != null){
						if(baseComercial.getBK12_PCT_PROMT() >= 0.0 && baseComercial.getBK12_PCT_PROMT() <= 0.68){
							cveTab = 1L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.69 && baseComercial.getBK12_PCT_PROMT() <= 0.84){
							cveTab = 2L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.85 && baseComercial.getBK12_PCT_PROMT() <= 0.91){
							cveTab = 3L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.92 && baseComercial.getBK12_PCT_PROMT() <= 0.95){
							cveTab = 4L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.96 && baseComercial.getBK12_PCT_PROMT() <= 0.98){
							cveTab = 5L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.99){
							cveTab = 6L;
						}						
					} else {
						cveTab = 7L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(3L, 1L, cveTab);
					eprcComercialPi.setMenorCol1(valor.shortValue());
					puntajeCuantitativo += valor;
					
					if(baseComercial.getNBK12_PCT_PROMT() != null){
						if(baseComercial.getNBK12_PCT_PROMT() >= 0.0 && baseComercial.getNBK12_PCT_PROMT() <= 0.75){
							cveTab = 1L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.76 && baseComercial.getNBK12_PCT_PROMT() <= 0.98){
							cveTab = 2L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.99 ){
							cveTab = 3L;
						}						
					} else {
						cveTab = 4L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(3L, 2L, cveTab);
					eprcComercialPi.setMenorCol2(valor.shortValue());
					puntajeCuantitativo += valor;					
				
					if(baseComercial.getBK12_IND_QCRA() != null){
						if(baseComercial.getBK12_IND_QCRA() == 0.0){
							cveTab = 1L;
						} else if (baseComercial.getBK12_IND_QCRA() == 1.0){
							cveTab = 2L;
						}						
					} else {
						cveTab = 3L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(3L, 3L, cveTab);
					eprcComercialPi.setMenorCol3(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					
					//Max Recibos Impagados en los últimos 4 periodos
					Long recibosImpagados = 0L;
					recibosImpagados = getMax(FmatfTEprcComercial.class, "recibosImpagados", "catPeriodosContables.idPeriodo in ("+idPeriodo+" - 1,"+idPeriodo+" - 2,"+idPeriodo+" -3,"+idPeriodo+" -4) and id.idOper = "+baseComercial.getIdOper());
					
					if(recibosImpagados == 0L){
						cveTab = 1L;
					} else if (recibosImpagados == 1L){
						cveTab = 2L;
					} else if(recibosImpagados == 2L){
						cveTab = 3L;
					} else if(recibosImpagados >= 3L){
						cveTab = 4L;
					} else {
						cveTab = 4L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(3L, 4L, cveTab);
					eprcComercialPi.setMenorCol4(valor.shortValue());
					puntajeCuantitativo += valor;
					
					
					SqlDiasDeAtrasoContratosCliente diasDeAtrasoCliente = tabuladorEPRCManejador.evaluarDiasDeAtrasoPorClienteIpac(baseComercial.getIdPersona(), idPeriodo);
					Long promedioDias = diasDeAtrasoCliente.getRecibosImpagados()/diasDeAtrasoCliente.getContratosCliente();
					
					if(promedioDias == 0L){
						cveTab = 1L;
					} else if (promedioDias == 1L || promedioDias == 15L){
						cveTab = 2L;
					}else if(promedioDias == 16L || promedioDias == 30L){
						cveTab = 3L;
					}else if(promedioDias > 30L){
						cveTab = 4L;
					}else {
						cveTab = 5L;	
					}					
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(3L, 5L, cveTab);
					eprcComercialPi.setMenorCol5(valor.shortValue());
					puntajeCuantitativo += valor;						
					
				} else if (baseComercial.getSCIAN().equals(43L) || baseComercial.getSCIAN().equals(46L)){
					
					if(baseComercial.getBK12_PCT_PROMT() != null){
						if(baseComercial.getBK12_PCT_PROMT() >= 0.0 && baseComercial.getBK12_PCT_PROMT() <= 0.74){
							cveTab = 1L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.75 && baseComercial.getBK12_PCT_PROMT() <= 0.88){
							cveTab = 2L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.89 && baseComercial.getBK12_PCT_PROMT() <= 0.94){
							cveTab = 3L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.95 && baseComercial.getBK12_PCT_PROMT() <= 0.97){
							cveTab = 4L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.98){
							cveTab = 5L;
						}						
					} else {
						cveTab = 6L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(4L, 1L, cveTab);
					eprcComercialPi.setMenorCol1(valor.shortValue());
					puntajeCuantitativo += valor;
					
					
					if(baseComercial.getNBK12_PCT_PROMT() != null){
						if(baseComercial.getNBK12_PCT_PROMT() >= 0.0 && baseComercial.getNBK12_PCT_PROMT() <= 0.39){
							cveTab = 1L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.40 && baseComercial.getNBK12_PCT_PROMT() <= 0.86){
							cveTab = 2L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.87 && baseComercial.getNBK12_PCT_PROMT() <= 0.99){
							cveTab = 3L;
						} else if (baseComercial.getNBK12_PCT_PROMT() == 1.0 ){
							cveTab = 4L;
						}						
					} else {
						cveTab = 5L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(4L, 2L, cveTab);
					eprcComercialPi.setMenorCol2(valor.shortValue());
					puntajeCuantitativo += valor;					
				
					if(baseComercial.getBK12_IND_QCRA() != null){
						if(baseComercial.getBK12_IND_QCRA() == 0.0){
							cveTab = 1L;
						} else if (baseComercial.getBK12_IND_QCRA() == 1.0){
							cveTab = 2L;
						}						
					} else {
						cveTab = 3L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(4L, 3L, cveTab);
					eprcComercialPi.setMenorCol3(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					
					//Max Recibos Impagados en los últimos 4 periodos
					Long recibosImpagados = 0L;
					recibosImpagados = getMax(FmatfTEprcComercial.class, "recibosImpagados", "catPeriodosContables.idPeriodo in ("+idPeriodo+" - 1,"+idPeriodo+" - 2,"+idPeriodo+" -3,"+idPeriodo+" -4) and id.idOper = "+baseComercial.getIdOper());
					
					if(recibosImpagados == 0L){
						cveTab = 1L;
					} else if (recibosImpagados == 1L || recibosImpagados == 2L){
						cveTab = 2L;
					} else if(recibosImpagados >= 3L){
						cveTab = 3L;
					} else {
						cveTab = 4L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(4L, 4L, cveTab);
					eprcComercialPi.setMenorCol4(valor.shortValue());
					puntajeCuantitativo += valor;
					
					
					SqlDiasDeAtrasoContratosCliente diasDeAtrasoCliente = tabuladorEPRCManejador.evaluarDiasDeAtrasoPorClienteIpac(baseComercial.getIdPersona(), idPeriodo);
					Long promedioDias = diasDeAtrasoCliente.getRecibosImpagados()/diasDeAtrasoCliente.getContratosCliente();
					
					if(promedioDias == 0L){
						cveTab = 1L;
					} else if (promedioDias == 1L || promedioDias == 13L){
						cveTab = 2L;
					}else if(promedioDias == 14L || promedioDias == 30L){
						cveTab = 3L;
					}else if(promedioDias > 30L){
						cveTab = 4L;
					}else {
						cveTab = 5L;	
					}					
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(4L, 5L, cveTab);
					eprcComercialPi.setMenorCol5(valor.shortValue());
					puntajeCuantitativo += valor;					
					
				} else if (baseComercial.getSCIAN().equals(48L) || baseComercial.getSCIAN().equals(49L) || baseComercial.getSCIAN().equals(51L) ||
						   baseComercial.getSCIAN().equals(52L) || baseComercial.getSCIAN().equals(53L) || baseComercial.getSCIAN().equals(54L) ||
						   baseComercial.getSCIAN().equals(55L) || baseComercial.getSCIAN().equals(56L) || baseComercial.getSCIAN().equals(61L) ||
						   baseComercial.getSCIAN().equals(62L) || baseComercial.getSCIAN().equals(71L) || baseComercial.getSCIAN().equals(72L) ||
					       baseComercial.getSCIAN().equals(81L) || baseComercial.getSCIAN().equals(93L)){
				
					if(baseComercial.getBK12_PCT_PROMT() != null){
						if(baseComercial.getBK12_PCT_PROMT() >= 0.0 && baseComercial.getBK12_PCT_PROMT() <= 0.64){
							cveTab = 1L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.65 && baseComercial.getBK12_PCT_PROMT() <= 0.82){
							cveTab = 2L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.83 && baseComercial.getBK12_PCT_PROMT() <= 0.90){
							cveTab = 3L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.91 && baseComercial.getBK12_PCT_PROMT() <= 0.94){
							cveTab = 4L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.95 && baseComercial.getBK12_PCT_PROMT() <= 0.97){
							cveTab = 5L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.98){
							cveTab = 6L;
						}						
					} else {
						cveTab = 7L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(5L, 1L, cveTab);
					eprcComercialPi.setMenorCol1(valor.shortValue());
					puntajeCuantitativo += valor;
					
					
					if(baseComercial.getNBK12_PCT_PROMT() != null){
						if(baseComercial.getNBK12_PCT_PROMT() >= 0.0 && baseComercial.getNBK12_PCT_PROMT() <= 0.40){
							cveTab = 1L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.41 && baseComercial.getNBK12_PCT_PROMT() <= 0.83){
							cveTab = 2L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.84 && baseComercial.getNBK12_PCT_PROMT() <= 0.96){
							cveTab = 3L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.97 ){
							cveTab = 4L;
						}						
					} else {
						cveTab = 5L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(5L, 2L, cveTab);
					eprcComercialPi.setMenorCol2(valor.shortValue());
					puntajeCuantitativo += valor;					
				
					
					if(baseComercial.getBK12_IND_QCRA() != null){
						if(baseComercial.getBK12_IND_QCRA() == 0.0){
							cveTab = 1L;
						} else if (baseComercial.getBK12_IND_QCRA() == 1.0){
							cveTab = 2L;
						}						
					} else {
						cveTab = 3L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(5L, 3L, cveTab);
					eprcComercialPi.setMenorCol3(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					
					//Max Recibos Impagados en los últimos 4 periodos
					Long recibosImpagados = 0L;
					recibosImpagados = getMax(FmatfTEprcComercial.class, "recibosImpagados", "catPeriodosContables.idPeriodo in ("+idPeriodo+" - 1,"+idPeriodo+" - 2,"+idPeriodo+" -3,"+idPeriodo+" -4) and id.idOper = "+baseComercial.getIdOper());
					
					if(recibosImpagados == 0L){
						cveTab = 1L;
					} else if (recibosImpagados == 1L){
						cveTab = 2L;
					}  else if (recibosImpagados == 2L){
						cveTab = 3L;
					} else if(recibosImpagados >= 3L){
						cveTab = 4L;
					} else {
						cveTab = 5L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(5L, 4L, cveTab);
					eprcComercialPi.setMenorCol4(valor.shortValue());
					puntajeCuantitativo += valor;
					
					
					SqlDiasDeAtrasoContratosCliente diasDeAtrasoCliente = tabuladorEPRCManejador.evaluarDiasDeAtrasoPorClienteIpac(baseComercial.getIdPersona(), idPeriodo);
					Long promedioDias = diasDeAtrasoCliente.getRecibosImpagados()/diasDeAtrasoCliente.getContratosCliente();
					
					if(promedioDias == 0L){
						cveTab = 1L;
					} else if (promedioDias == 1L || promedioDias == 6L){
						cveTab = 2L;
					}else if(promedioDias == 7L || promedioDias == 24L){
						cveTab = 3L;
					}else if(promedioDias == 25L || promedioDias == 25L){
						cveTab = 4L;
					}else if(promedioDias > 35L){
						cveTab = 5L;
					}else {
						cveTab = 6L;	
					}					
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(5L, 5L, cveTab);
					eprcComercialPi.setMenorCol5(valor.shortValue());
					puntajeCuantitativo += valor;						
					
				}
								
			//MAS DE 14 MILLONES DE UDIS
			} else {
				
				//Sector Agricola
				if(baseComercial.getSCIAN().equals(11L)){
					
					//BK12_PCT_PROMT
					if(baseComercial.getBK12_PCT_PROMT() != null){
						if(baseComercial.getBK12_PCT_PROMT() >= 0.0 && baseComercial.getBK12_PCT_PROMT() <= 0.60){
							cveTab = 1L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.61 && baseComercial.getBK12_PCT_PROMT() <= 0.74){
							cveTab = 2L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.75 && baseComercial.getBK12_PCT_PROMT() <= 0.94){
							cveTab = 3L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.95 && baseComercial.getBK12_PCT_PROMT() <= 1.0){
							cveTab = 4L;
						} 		
					}else {
						cveTab = 5L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 6L, cveTab);
					eprcComercialPi.setMayorCol1(valor.shortValue());
					puntajeCuantitativo += valor;
					
					//NBK12_PCT_PROMT
					if(baseComercial.getNBK12_PCT_PROMT() != null){
						if(baseComercial.getNBK12_PCT_PROMT() >= 0.0 && baseComercial.getNBK12_PCT_PROMT() <= 0.78){
							cveTab = 1L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.79 && baseComercial.getNBK12_PCT_PROMT() <= 0.96){
							cveTab = 2L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.97 && baseComercial.getNBK12_PCT_PROMT() <= 1.0){
							cveTab = 3L;
						}						
					} else {
						cveTab = 4L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 7L, cveTab);
					eprcComercialPi.setMayorCol2(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					//Max Recibos Impagados en los últimos 7 periodos
					Long recibosImpagados = 0L;
					recibosImpagados = getMax(FmatfTEprcComercial.class, "recibosImpagados", "catPeriodosContables.idPeriodo in ("+idPeriodo+","+idPeriodo+" - 1,"+idPeriodo+" - 2,"+idPeriodo+" - 3,"+idPeriodo+" - 4,"+idPeriodo+" - 5,"+idPeriodo+" - 6) " +
							"and id.idOper = "+baseComercial.getIdOper());
					
					if(recibosImpagados == 0L){
						cveTab = 1L;
					} else if (recibosImpagados == 1L){
						cveTab = 2L;
					}  else if (recibosImpagados == 2L){
						cveTab = 3L;
					} else if(recibosImpagados >= 3L){
						cveTab = 4L;
					} else {
						cveTab = 5L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 8L, cveTab);
					eprcComercialPi.setMayorCol3(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					
					//Porcentaje de saldos sin días de atraso en los últimos 4 meses
					List<SqlPorcentajeSaldoSinAtrasos> porcentajeAtrasos = (List<SqlPorcentajeSaldoSinAtrasos>) tabuladorEPRCManejador.porcentajeSaldoSinAtrasos(baseComercial.getIdOper(), idPeriodo);
					Double num = 0.0;
					Double den = 0.0;
					//Long promedioDias = porcentajeAtrasos.getRecibosImpagados()/porcentajeAtrasos.getContratosCliente();
					for (SqlPorcentajeSaldoSinAtrasos sqlPorcentajeSaldoSinAtrasos : porcentajeAtrasos) {
						den += sqlPorcentajeSaldoSinAtrasos.getSaldoCartera();
						if(sqlPorcentajeSaldoSinAtrasos.getRecibosImpagados() == 0){
							num += sqlPorcentajeSaldoSinAtrasos.getSaldoCartera();
						}
					}
					
					Double pct = num/den;
					

					if(Double.compare(pct,0.0) > 0 && Double.compare(pct,0.47) < 0){
						cveTab = 1L;
					}else if (Double.compare(pct,0.47) > 0 && Double.compare(pct,0.68) < 0){
						cveTab = 2L;
					}else if(Double.compare(pct,0.68) >= 0 && Double.compare(pct,0.98) < 0){
						cveTab = 3L;
					}else if(pct >= 0.98){
						cveTab = 4L;
					}else{
						cveTab = 5L;
					}					
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 9L, cveTab);
					eprcComercialPi.setMayorCol4(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					//Rendimiento sobre capital
					Double rsc = null;
					
					if(baseComercial.getUTILIDAD_NETA() != null && baseComercial.getCAPITAL_CONTABLE() != null) {
						rsc = baseComercial.getUTILIDAD_NETA()/baseComercial.getCAPITAL_CONTABLE();						
					}else {
						rsc = null;
					}
					
					if(rsc != null) {
						if(baseComercial.getUTILIDAD_NETA() < 0 && baseComercial.getCAPITAL_CONTABLE() < 0){
							cveTab = 1L;
						}else if (rsc < -0.7){
							cveTab = 2L;
						}else if(rsc >= -0.7 || rsc < 3.2){
							cveTab = 3L;
						}else if(rsc >= 3.2 || rsc < 13.4){
							cveTab = 4L;
						}else if(rsc >= 13.4){
							cveTab = 5L;
						}						
					}else {
						cveTab = 6L;
					}					
					

					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 10L, cveTab);
					eprcComercialPi.setMayorCol5(valor.shortValue());
					puntajeCuantitativo += valor;					
						
					
					//Periodo de cobro a deudores
					Double psd = null;
					
					if(baseComercial.getCTAS_Y_DOCS_POR_COBRAR() != null && baseComercial.getVENTAS_ANUALES() != null) {
						psd = 365*(baseComercial.getCTAS_Y_DOCS_POR_COBRAR()/baseComercial.getVENTAS_ANUALES());
					}else {
						psd = null;
					}
							
					
					if(psd != null) {
						if(psd < 38){
							cveTab = 1L;
						}else if (psd >= 38 || psd < 91){
							cveTab = 2L;
						}else if(psd >= 91){
							cveTab = 3L;
						}						
					}else {
						cveTab = 4L;
					}

					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 11L, cveTab);
					eprcComercialPi.setMayorCol6(valor.shortValue());
					puntajeCuantitativo += valor;
					
					
					//Razón de efectivo a activo total
					Double reat = null;
					
					if(baseComercial.getEFECTIVO() != null && baseComercial.getACTIVO_TOTAL() != null) {
						reat = baseComercial.getEFECTIVO()/baseComercial.getACTIVO_TOTAL();
					}else {
						reat = null;
					}
					
					
					if(reat != null) {
						if(reat < 0.1){
							cveTab = 1L;
						}else if (reat >= 0.1 || reat < 2.2){
							cveTab = 2L;
						}else if(reat >= 2.2){
							cveTab = 3L;
						}
					}	
					else {
						cveTab = 4L;						
					}

				
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 12L, cveTab);
					eprcComercialPi.setMayorCol7(valor.shortValue());
					puntajeCuantitativo += valor;
					
					
					//Razón de cobertura de interes
					Double rci = null;
					
					if(baseComercial.getUTILIDAD_OPERATIVA() != null && baseComercial.getGASTOS_POR_INTERESES() != null) {
						rci = baseComercial.getUTILIDAD_OPERATIVA()/baseComercial.getGASTOS_POR_INTERESES();
					}else {
						rci = null;
					}
					
					if(rci != null) {
						if(rci < 0.0){
							cveTab = 1L;
						}else if (rci >= 0.0 || rci < 2.4){
							cveTab = 2L;
						}else if(rci >= 2.4 || rci < 3.5){
							cveTab = 3L;
						}else if(rci >= 3.5){
							cveTab = 4L;
						}						
					}
					else {
						cveTab = 5L;						
					}

		
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 13L, cveTab);
					eprcComercialPi.setMayorCol8(valor.shortValue());
					puntajeCuantitativo += valor;					

				} 
				//Sector Energia, Explotación y Construcción
				else if (baseComercial.getSCIAN().equals(21L) || baseComercial.getSCIAN().equals(22L) || baseComercial.getSCIAN().equals(23L) || baseComercial.getSCIAN().equals(0L)){
				
					//BK12_PCT_PROMT
					if(baseComercial.getBK12_PCT_PROMT() != null){
						if(baseComercial.getBK12_PCT_PROMT() >= 0.0 && baseComercial.getBK12_PCT_PROMT() <= 0.92){
							cveTab = 1L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.93 && baseComercial.getBK12_PCT_PROMT() <= 0.99){
							cveTab = 2L;
						} else if (baseComercial.getBK12_PCT_PROMT() == 1.0){
							cveTab = 3L;
						} 		
					}else {
						cveTab = 4L;
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(2L, 6L, cveTab);
					eprcComercialPi.setMayorCol1(valor.shortValue());
					puntajeCuantitativo += valor;
					
					//NBK12_PCT_PROMT
					if(baseComercial.getNBK12_PCT_PROMT() != null){
						if(baseComercial.getNBK12_PCT_PROMT() >= 0.0 && baseComercial.getNBK12_PCT_PROMT() <= 0.78){
							cveTab = 1L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.79 && baseComercial.getNBK12_PCT_PROMT() <= 0.99){
							cveTab = 2L;
						} else if (baseComercial.getNBK12_PCT_PROMT() == 1.0){
							cveTab = 3L;
						}						
					} else {
						cveTab = 4L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(2L, 7L, cveTab);
					eprcComercialPi.setMayorCol2(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					//Max Recibos Impagados en los últimos 7 periodos
					Long recibosImpagados = 0L;
					recibosImpagados = getMax(FmatfTEprcComercial.class, "recibosImpagados", "catPeriodosContables.idPeriodo in ("+idPeriodo+","+idPeriodo+" - 1,"+idPeriodo+" - 2,"+idPeriodo+" - 3,"+idPeriodo+" - 4,"+idPeriodo+" - 5,"+idPeriodo+" - 6) " +
							"and id.idOper = "+baseComercial.getIdOper());
					
					if(recibosImpagados == 0L){
						cveTab = 1L;
					} else if (recibosImpagados == 1L){
						cveTab = 2L;
					}  else if (recibosImpagados == 2L){
						cveTab = 3L;
					} else if(recibosImpagados >= 3L){
						cveTab = 4L;
					} else {
						cveTab = 5L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(2L, 8L, cveTab);
					eprcComercialPi.setMayorCol3(valor.shortValue());
					puntajeCuantitativo += valor;					
					

					//Porcentaje de saldos sin días de atraso en los últimos 4 meses
					List<SqlPorcentajeSaldoSinAtrasos> porcentajeAtrasos = (List<SqlPorcentajeSaldoSinAtrasos>) tabuladorEPRCManejador.porcentajeSaldoSinAtrasos(baseComercial.getIdOper(), idPeriodo);
					Double num = 0.0;
					Double den = 0.0;
					//Long promedioDias = porcentajeAtrasos.getRecibosImpagados()/porcentajeAtrasos.getContratosCliente();
					for (SqlPorcentajeSaldoSinAtrasos sqlPorcentajeSaldoSinAtrasos : porcentajeAtrasos) {
						den += sqlPorcentajeSaldoSinAtrasos.getSaldoCartera();
						if(sqlPorcentajeSaldoSinAtrasos.getRecibosImpagados() == 0){
							num += sqlPorcentajeSaldoSinAtrasos.getSaldoCartera();
						}
					}
					
					Double pct = num/den;
					

					if(Double.compare(pct,0.0) > 0 && Double.compare(pct,0.5) < 0){
						cveTab = 1L;
					}else if (Double.compare(pct,0.5) > 0 && Double.compare(pct,0.71) < 0){
						cveTab = 2L;
					}else if(Double.compare(pct,0.71) >= 0 && Double.compare(pct,0.95) < 0){
						cveTab = 3L;
					}else if(Double.compare(pct,0.95) >= 0 && Double.compare(pct,1.0) < 0){
						cveTab = 4L;
					}else if(pct == 1.0){
						cveTab = 5L;
					}else{
						cveTab = 6L;
					}					
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(2L, 9L, cveTab);
					eprcComercialPi.setMayorCol4(valor.shortValue());
					puntajeCuantitativo += valor;
					
					//Razón del Efectivo
					Double ref = null;
					//Double ref = (baseComercial.getEFECTIVO() + baseComercial.getINVERSIONES_A_CORTO())/baseComercial.getPASIVO_CIRCULANTE();
					
					if(baseComercial.getEFECTIVO() != null && baseComercial.getINVERSIONES_A_CORTO() != null) {
						ref = (baseComercial.getEFECTIVO() + baseComercial.getINVERSIONES_A_CORTO())/baseComercial.getPASIVO_CIRCULANTE();
					}else {
						ref = null;
					}
					
					if(ref != null) {
						if(Double.compare(ref,0.007) < 0){
							cveTab = 1L;
						}else if (Double.compare(ref,0.007) >= 0 && Double.compare(ref,0.019) < 0){
							cveTab = 2L;
						}else if(Double.compare(ref,0.019) >= 0){
							cveTab = 3L;
						}else{
							cveTab = 4L;
						}						
					}else {
						cveTab = 4L;
					}

					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(2L, 14L, cveTab);
					eprcComercialPi.setMayorCol9(valor.shortValue());
					puntajeCuantitativo += valor;					
						
					
					//Razón de uso de activos fijos
					Double uaf = null;
					
					if(baseComercial.getVENTAS_ANUALES() != null && baseComercial.getPROPIEDAD_PLANTA_EQUIPO() != null) {
						uaf = baseComercial.getVENTAS_ANUALES()/baseComercial.getPROPIEDAD_PLANTA_EQUIPO(); 
					}else {
						uaf = null;
					}
					
					if(uaf != null) {
						if(uaf < 3.87){
							cveTab = 1L;
						}else if (uaf >= 3.87 || uaf < 26.6){
							cveTab = 2L;
						}else if(uaf >= 26.6){
							cveTab = 3L;
						}else{
							cveTab = 4L;
						}						
					}else {
						cveTab = 4L;
					}

					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(2L, 15L, cveTab);
					eprcComercialPi.setMayorCol10(valor.shortValue());
					puntajeCuantitativo += valor;
					
					//Razón de cobertura de interes
					//Double rci = baseComercial.getUTILIDAD_OPERATIVA()/baseComercial.getGASTOS_POR_INTERESES();
					Double rci = null;
					
					if(baseComercial.getUTILIDAD_OPERATIVA() != null && baseComercial.getGASTOS_POR_INTERESES() != null) {
						rci = baseComercial.getUTILIDAD_OPERATIVA()/baseComercial.getGASTOS_POR_INTERESES();
					}else {
						rci = null;
					}
					
					if(rci != null) {
						if(rci < -3.69){
							cveTab = 1L;
						}else if (rci >= -3.69 && rci < 0.0){
							cveTab = 2L;
						}else if(rci >= 0.0 && rci < 1.6){
							cveTab = 3L;
						}else if(rci >= 1.6){
							cveTab = 4L;
						}else{
							cveTab = 5L;
						}
					}else{
						cveTab = 5L;
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(2L, 13L, cveTab);
					eprcComercialPi.setMayorCol8(valor.shortValue());
					puntajeCuantitativo += valor;
					
					
				}
				
				//Sector Manufactura
				else if (baseComercial.getSCIAN().equals(31L) || baseComercial.getSCIAN().equals(32L) || baseComercial.getSCIAN().equals(33L)) {
					
					//BK12_PCT_PROMT
					if(baseComercial.getBK12_PCT_PROMT() != null){
						if(baseComercial.getBK12_PCT_PROMT() >= 0.0 && baseComercial.getBK12_PCT_PROMT() <= 0.85){
							cveTab = 1L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.86 && baseComercial.getBK12_PCT_PROMT() <= 0.92){
							cveTab = 2L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.93 && baseComercial.getBK12_PCT_PROMT() <= 0.95){
							cveTab = 3L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.96 && baseComercial.getBK12_PCT_PROMT() <= 0.99){
							cveTab = 4L;
						}else if (baseComercial.getBK12_PCT_PROMT() == 1.0){
							cveTab = 5L;
						} 		
					}else {
						cveTab = 6L;
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(3L, 6L, cveTab);
					eprcComercialPi.setMayorCol1(valor.shortValue());
					puntajeCuantitativo += valor;
					
					//NBK12_PCT_PROMT
					if(baseComercial.getNBK12_PCT_PROMT() != null){
						if(baseComercial.getNBK12_PCT_PROMT() >= 0.0 && baseComercial.getNBK12_PCT_PROMT() <= 0.73){
							cveTab = 1L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.74 && baseComercial.getNBK12_PCT_PROMT() <= 0.91){
							cveTab = 2L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.92 && baseComercial.getNBK12_PCT_PROMT() <= 0.98){
							cveTab = 3L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.99 && baseComercial.getNBK12_PCT_PROMT() <= 1.0){
							cveTab = 4L;
						} 						
					} else {
						cveTab = 5L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(3L, 7L, cveTab);
					eprcComercialPi.setMayorCol2(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					//Max Recibos Impagados en los últimos 7 periodos
					Long recibosImpagados = 0L;
					recibosImpagados = getMax(FmatfTEprcComercial.class, "recibosImpagados", "catPeriodosContables.idPeriodo in ("+idPeriodo+","+idPeriodo+" - 1,"+idPeriodo+" - 2,"+idPeriodo+" - 3,"+idPeriodo+" - 4,"+idPeriodo+" - 5,"+idPeriodo+" - 6) " +
							"and id.idOper = "+baseComercial.getIdOper());
					
					if(recibosImpagados == 0L){
						cveTab = 1L;
					} else if (recibosImpagados == 1L){
						cveTab = 2L;
					}  else if (recibosImpagados == 2L){
						cveTab = 3L;
					} else if(recibosImpagados >= 3L){
						cveTab = 4L;
					} else {
						cveTab = 5L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(3L, 8L, cveTab);
					eprcComercialPi.setMayorCol3(valor.shortValue());
					puntajeCuantitativo += valor;					
					

					//Porcentaje de saldos sin días de atraso en los últimos 4 meses
					List<SqlPorcentajeSaldoSinAtrasos> porcentajeAtrasos = (List<SqlPorcentajeSaldoSinAtrasos>) tabuladorEPRCManejador.porcentajeSaldoSinAtrasos(baseComercial.getIdOper(), idPeriodo);
					Double num = 0.0;
					Double den = 0.0;
					//Long promedioDias = porcentajeAtrasos.getRecibosImpagados()/porcentajeAtrasos.getContratosCliente();
					for (SqlPorcentajeSaldoSinAtrasos sqlPorcentajeSaldoSinAtrasos : porcentajeAtrasos) {
						den += sqlPorcentajeSaldoSinAtrasos.getSaldoCartera();
						if(sqlPorcentajeSaldoSinAtrasos.getRecibosImpagados() == 0){
							num += sqlPorcentajeSaldoSinAtrasos.getSaldoCartera();
						}
					}
					
					Double pct = num/den;
					

					if(Double.compare(pct,0.0) > 0 && Double.compare(pct,0.67) < 0){
						cveTab = 1L;
					}else if (Double.compare(pct,0.67) > 0 && Double.compare(pct,0.82) < 0){
						cveTab = 2L;
					}else if(Double.compare(pct,0.82) >= 0 && Double.compare(pct,0.96) < 0){
						cveTab = 3L;
					}else if(pct >= 0.96){
						cveTab = 4L;
					}else{
						cveTab = 5L;
					}					
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(3L, 9L, cveTab);
					eprcComercialPi.setMayorCol4(valor.shortValue());
					puntajeCuantitativo += valor;
					
					//Razón de ventas a capital operativo empleado
					//16
					Double rvc = null; 
					
					if(baseComercial.getACTIVO_TOTAL() != null || baseComercial.getPASIVO_CIRCULANTE() != null) {
						rvc = baseComercial.getVENTAS_ANUALES()/(baseComercial.getACTIVO_TOTAL() - baseComercial.getPASIVO_CIRCULANTE());
					}
					
					if(rvc != null) {
						if(rvc <= 0.0){
							cveTab = 1L;
						}else if (rvc > 0.0 || rvc < 1.26){
							cveTab = 2L;
						}else if(rvc >= 1.27 || rvc < 2.9){
							cveTab = 3L;
						}else if(rvc >= 2.9){
							cveTab = 4L;
						}						
					} else{
						cveTab = 5L;
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(3L, 16L, cveTab);
					eprcComercialPi.setMayorCol11(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					//Razón de costo de financiamiento a ventas
					//17
					Double rcf = null;
					
					if(baseComercial.getGASTOS_POR_INTERESES() != null) {
						rcf = baseComercial.getGASTOS_POR_INTERESES()/baseComercial.getVENTAS_ANUALES();
					}
					
					if(rcf != null) {
						if(Double.compare(rcf,0.018) < 0){
							cveTab = 1L;
						}else if (Double.compare(rcf,0.019) > 0 && Double.compare(rcf,0.024) < 0){
							cveTab = 2L;
						}else if(Double.compare(rcf,0.025) >= 0 && Double.compare(rcf,0.045) < 0){
							cveTab = 3L;
						}else if(rcf >= 0.045){
							cveTab = 4L;
						}						
					} else{
						cveTab = 5L;
					}	
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(3L, 17L, cveTab);
					eprcComercialPi.setMayorCol12(valor.shortValue());
					puntajeCuantitativo += valor;						
					
					//Periodo de cobro a deudores
					Double psd = null;
					
					if(baseComercial.getCTAS_Y_DOCS_POR_COBRAR() != null) {
						psd = 365*(baseComercial.getCTAS_Y_DOCS_POR_COBRAR()/baseComercial.getVENTAS_ANUALES());
					}
					
					
					if(psd != null) {
						if(psd < 63){
							cveTab = 1L;
						}else if (psd >= 63 || psd < 200){
							cveTab = 2L;
						}else if(psd >= 200){
							cveTab = 3L;
						}						
					} else{
						cveTab = 4L;
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(3L, 11L, cveTab);
					eprcComercialPi.setMayorCol6(valor.shortValue());
					puntajeCuantitativo += valor;
					
					
					//Razón de efectivo a activo total
					Double reat = null;
					
					if(baseComercial.getEFECTIVO() != null || baseComercial.getACTIVO_TOTAL() != null) {
						reat = baseComercial.getEFECTIVO()/baseComercial.getACTIVO_TOTAL();
					}
					
					if(reat != null) {
						if(reat < 0.6){
							cveTab = 1L;
						}else if (reat >= 0.6 || reat < 7.7){
							cveTab = 2L;
						}else if(reat >= 7.7){
							cveTab = 3L;
						}						
					} else{
						cveTab = 4L;
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(3L, 12L, cveTab);
					eprcComercialPi.setMayorCol7(valor.shortValue());
					puntajeCuantitativo += valor;

					
				}
				//Sector Comercio
				else if (baseComercial.getSCIAN().equals(43L) || baseComercial.getSCIAN().equals(46L)){
					
					//BK12_PCT_PROMT
					if(baseComercial.getBK12_PCT_PROMT() != null){
						if(baseComercial.getBK12_PCT_PROMT() >= 0.0 && baseComercial.getBK12_PCT_PROMT() <= 0.65){
							cveTab = 1L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.66 && baseComercial.getBK12_PCT_PROMT() <= 0.82){
							cveTab = 2L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.83 && baseComercial.getBK12_PCT_PROMT() <= 0.88){
							cveTab = 3L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.89 && baseComercial.getBK12_PCT_PROMT() <= 0.93){
							cveTab = 4L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.94 && baseComercial.getBK12_PCT_PROMT() <= 1.0){
							cveTab = 5L;
						} 
					}else {
						cveTab = 6L;
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(4L, 6L, cveTab);
					eprcComercialPi.setMayorCol1(valor.shortValue());
					puntajeCuantitativo += valor;
					
					//NBK12_PCT_PROMT
					if(baseComercial.getNBK12_PCT_PROMT() != null){
						if(baseComercial.getNBK12_PCT_PROMT() >= 0.0 && baseComercial.getNBK12_PCT_PROMT() <= 0.88){
							cveTab = 1L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.89 && baseComercial.getNBK12_PCT_PROMT() <= 0.98){
							cveTab = 2L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.99 && baseComercial.getNBK12_PCT_PROMT() <= 1.0){
							cveTab = 3L;
						}  						
					} else {
						cveTab = 4L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(4L, 7L, cveTab);
					eprcComercialPi.setMayorCol2(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					//Max Recibos Impagados en los últimos 7 periodos
					Long recibosImpagados = 0L;
					recibosImpagados = getMax(FmatfTEprcComercial.class, "recibosImpagados", "catPeriodosContables.idPeriodo in ("+idPeriodo+","+idPeriodo+" - 1,"+idPeriodo+" - 2,"+idPeriodo+" - 3,"+idPeriodo+" - 4,"+idPeriodo+" - 5,"+idPeriodo+" - 6) " +
							"and id.idOper = "+baseComercial.getIdOper());
					
					if(recibosImpagados == 0L){
						cveTab = 1L;
					} else if (recibosImpagados == 1L){
						cveTab = 2L;
					}  else if (recibosImpagados == 2L){
						cveTab = 3L;
					} else if(recibosImpagados >= 3L){
						cveTab = 4L;
					} else {
						cveTab = 5L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(4L, 8L, cveTab);
					eprcComercialPi.setMayorCol3(valor.shortValue());
					puntajeCuantitativo += valor;					
					

					//Porcentaje de saldos sin días de atraso en los últimos 4 meses
					List<SqlPorcentajeSaldoSinAtrasos> porcentajeAtrasos = (List<SqlPorcentajeSaldoSinAtrasos>) tabuladorEPRCManejador.porcentajeSaldoSinAtrasos(baseComercial.getIdOper(), idPeriodo);
					Double num = 0.0;
					Double den = 0.0;
					//Long promedioDias = porcentajeAtrasos.getRecibosImpagados()/porcentajeAtrasos.getContratosCliente();
					for (SqlPorcentajeSaldoSinAtrasos sqlPorcentajeSaldoSinAtrasos : porcentajeAtrasos) {
						den += sqlPorcentajeSaldoSinAtrasos.getSaldoCartera();
						if(sqlPorcentajeSaldoSinAtrasos.getRecibosImpagados() == 0){
							num += sqlPorcentajeSaldoSinAtrasos.getSaldoCartera();
						}
					}
					
					if (porcentajeAtrasos.isEmpty()) {
						num = 1.0;
						den = 1.0;
					}
					
					Double pct = num/den;
					

					if(Double.compare(pct,0.0) > 0 && Double.compare(pct,0.56) < 0){
						cveTab = 1L;
					}else if (Double.compare(pct,0.56) > 0 && Double.compare(pct,0.93) < 0){
						cveTab = 2L;
					}else if(Double.compare(pct,0.93) >= 0 && Double.compare(pct,1.0) < 0){
						cveTab = 3L;
					}else if(pct >= 1.0){
						cveTab = 4L;
					}else{
						cveTab = 5L;
					}					
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(4L, 9L, cveTab);
					eprcComercialPi.setMayorCol4(valor.shortValue());
					puntajeCuantitativo += valor;
					
					//Rotación de activos totales
					//18 Col13
					Double rat = null;
					if(baseComercial.getVENTAS_ANUALES() != null && baseComercial.getACTIVO_TOTAL() != null) {
						rat = baseComercial.getVENTAS_ANUALES()/baseComercial.getACTIVO_TOTAL();
					}else {
						rat = null;
					}
					
					if(rat != null) {
						if(rat <= 0.93){
							cveTab = 1L;
						}else if (rat > 0.93 || rat < 1.28){
							cveTab = 2L;
						}else if(rat >= 1.28 || rat < 1.57){
							cveTab = 3L;
						}else if(rat >= 1.57){
							cveTab = 4L;
						}
					} else {
						cveTab = 5L;
					}					
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(4L, 18L, cveTab);
					eprcComercialPi.setMayorCol13(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					//Razón de costo de financiamiento a ventas
					//17
					Double rcf = null;
					
					if(baseComercial.getGASTOS_POR_INTERESES() != null && baseComercial.getVENTAS_ANUALES() != null) {
						rcf = baseComercial.getGASTOS_POR_INTERESES()/baseComercial.getVENTAS_ANUALES();
					} else {
						rcf = null;
					}					
					
					
					if(rcf != null) {
						if(Double.compare(rcf,0.014) < 0){
							cveTab = 1L;
						}else if (Double.compare(rcf,0.014) > 0 && Double.compare(rcf,0.048) < 0){
							cveTab = 2L;
						}else if(rcf >= 0.048){
							cveTab = 3L;
						}						
					} else {
						cveTab = 4L;
					}	
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(4L, 17L, cveTab);
					eprcComercialPi.setMayorCol12(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					//Periodo de pago a acreedores
					//19 Col14  
					Double ppa = null;
					if(baseComercial.getPROVEEDORES() != null && baseComercial.getPRESTAMOS_A_CORTO() != null && baseComercial.getCOSTO_DE_VENTAS() != null) {
						ppa = 365*((baseComercial.getPROVEEDORES() + baseComercial.getPRESTAMOS_A_CORTO())/baseComercial.getCOSTO_DE_VENTAS());
					}else {
						ppa = null;
					}

					if(ppa != null) {
						if(ppa < 100){
							cveTab = 1L;
						}else if (ppa >= 100 && ppa < 215){
							cveTab = 2L;
						}else if (ppa >= 215 && ppa < 431){
							cveTab = 3L;
						}else if(ppa >= 431){
							cveTab = 4L;
						}						
					} else {
						cveTab = 5L;
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(4L, 19L, cveTab);
					eprcComercialPi.setMayorCol14(valor.shortValue());
					puntajeCuantitativo += valor;										
					
					//Razón de efectivo a activo total
					//12
					Double reat = null;
					if(baseComercial.getEFECTIVO() != null && baseComercial.getACTIVO_TOTAL() != null) {
						reat = baseComercial.getEFECTIVO()/baseComercial.getACTIVO_TOTAL();
					} else {
						reat = null;
					}
					
					if(reat != null) {
						if(reat < 0.3){
							cveTab = 1L;
						}else if (reat >= 0.3 || reat < 1.6){
							cveTab = 2L;
						}else if(reat >= 1.6){
							cveTab = 3L;
						}						
					} else {
						cveTab = 4L;
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(4L, 12L, cveTab);
					eprcComercialPi.setMayorCol7(valor.shortValue());
					puntajeCuantitativo += valor;					
					
				}
				//Sector Servicios
				else if (baseComercial.getSCIAN().equals(48L) || baseComercial.getSCIAN().equals(49L) || baseComercial.getSCIAN().equals(51L) ||
						   baseComercial.getSCIAN().equals(52L) || baseComercial.getSCIAN().equals(53L) || baseComercial.getSCIAN().equals(54L) ||
						   baseComercial.getSCIAN().equals(55L) || baseComercial.getSCIAN().equals(56L) || baseComercial.getSCIAN().equals(61L) ||
						   baseComercial.getSCIAN().equals(62L) || baseComercial.getSCIAN().equals(71L) || baseComercial.getSCIAN().equals(72L) ||
					       baseComercial.getSCIAN().equals(81L) || baseComercial.getSCIAN().equals(93L)){
					
					System.out.println("SOY SERVICIOS");
					
					//BK12_PCT_PROMT
					if(baseComercial.getBK12_PCT_PROMT() != null){
						if(baseComercial.getBK12_PCT_PROMT() >= 0.0 && baseComercial.getBK12_PCT_PROMT() <= 0.57){
							cveTab = 1L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.58 && baseComercial.getBK12_PCT_PROMT() <= 0.76){
							cveTab = 2L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.77 && baseComercial.getBK12_PCT_PROMT() <= 0.91){
							cveTab = 3L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.92 && baseComercial.getBK12_PCT_PROMT() <= 0.97){
							cveTab = 4L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.98 && baseComercial.getBK12_PCT_PROMT() <= 0.99){
							cveTab = 5L;
						} else if (baseComercial.getBK12_PCT_PROMT() == 1.00){
							cveTab = 6L;
						} 						
					}else {
						cveTab = 7L;
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(5L, 6L, cveTab);
					eprcComercialPi.setMayorCol1(valor.shortValue());
					puntajeCuantitativo += valor;
					
					//NBK12_PCT_PROMT
					if(baseComercial.getNBK12_PCT_PROMT() != null){
						if(baseComercial.getNBK12_PCT_PROMT() >= 0.0 && baseComercial.getNBK12_PCT_PROMT() <= 0.81){
							cveTab = 1L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.82 && baseComercial.getNBK12_PCT_PROMT() <= 0.99){
							cveTab = 2L;
						} else if (baseComercial.getNBK12_PCT_PROMT() == 1.00){
							cveTab = 3L;
						}						
					} else {
						cveTab = 4L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(5L, 7L, cveTab);
					eprcComercialPi.setMayorCol2(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					//Max Recibos Impagados en los últimos 7 periodos
					Long recibosImpagados = 0L;
					recibosImpagados = getMax(FmatfTEprcComercial.class, "recibosImpagados", "catPeriodosContables.idPeriodo in ("+idPeriodo+","+idPeriodo+" - 1,"+idPeriodo+" - 2,"+idPeriodo+" - 3,"+idPeriodo+" - 4,"+idPeriodo+" - 5,"+idPeriodo+" - 6) " +
							"and id.idOper = "+baseComercial.getIdOper());
					
					if(recibosImpagados == 0L){
						cveTab = 1L;
					} else if (recibosImpagados == 1L){
						cveTab = 2L;
					}  else if (recibosImpagados == 2L){
						cveTab = 3L;
					} else if(recibosImpagados >= 3L){
						cveTab = 4L;
					} else {
						cveTab = 5L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(5L, 8L, cveTab);
					eprcComercialPi.setMayorCol3(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					//Porcentaje de saldos sin días de atraso en los últimos 4 meses
					List<SqlPorcentajeSaldoSinAtrasos> porcentajeAtrasos = (List<SqlPorcentajeSaldoSinAtrasos>) tabuladorEPRCManejador.porcentajeSaldoSinAtrasos(baseComercial.getIdOper(), idPeriodo);
					Double num = 0.0;
					Double den = 0.0;
					//Long promedioDias = porcentajeAtrasos.getRecibosImpagados()/porcentajeAtrasos.getContratosCliente();
					for (SqlPorcentajeSaldoSinAtrasos sqlPorcentajeSaldoSinAtrasos : porcentajeAtrasos) {
						den += sqlPorcentajeSaldoSinAtrasos.getSaldoCartera();
						if(sqlPorcentajeSaldoSinAtrasos.getRecibosImpagados() == 0){
							num += sqlPorcentajeSaldoSinAtrasos.getSaldoCartera();
						}
					}
					
					Double pct = num/den;
					
					if(porcentajeAtrasos.isEmpty()) {
						pct = 1.0;
					}
					

					if(Double.compare(pct,0.0) > 0 && Double.compare(pct,0.65) < 0){
						cveTab = 1L;
					}else if (Double.compare(pct,0.65) > 0 && Double.compare(pct,0.87) < 0){
						cveTab = 2L;
					}else if(Double.compare(pct,0.87) >= 0 && Double.compare(pct,1.0) < 0){
						cveTab = 3L;
					}else if(pct == 1.0){
						cveTab = 4L;
					}else{
						cveTab = 5L;
					}					
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(5L, 9L, cveTab);
					eprcComercialPi.setMayorCol4(valor.shortValue());
					puntajeCuantitativo += valor;
					

					//Razón de capital de trabajo a ventas
					//Double rct = ((baseComercial.getACTIVO_CIRCULANTE()==null?0:baseComercial.getACTIVO_CIRCULANTE()) - (baseComercial.getPASIVO_CIRCULANTE()==null?0:baseComercial.getPASIVO_CIRCULANTE()))/baseComercial.getVENTAS_ANUALES();
					Double rct = 0.0;
					if(baseComercial.getACTIVO_CIRCULANTE() != null && baseComercial.getPASIVO_CIRCULANTE() != null) {
						rct = (baseComercial.getACTIVO_CIRCULANTE() - baseComercial.getPASIVO_CIRCULANTE())/baseComercial.getVENTAS_ANUALES();
					}else {
						rct = null;
					}
					
//					if(rct <= 0.0){
//						cveTab = 1L;
//					}else if (rct > 0.0 || rct < 0.114){
//						cveTab = 2L;
//					}else if(rct >= 0.114 || rct < 0.25){
//						cveTab = 3L;
//					}else if(rct >= 0.25){
//						cveTab = 4L;
//					}else{
//						cveTab = 5L;
//					}
					if(rct != null) {
						if(Double.compare(rct,0.0) == 0 || Double.compare(rct,0.0) < 0){
							cveTab = 1L;
						}else if (Double.compare(rct,0.0) > 0 && Double.compare(rct,0.114) < 0){
							cveTab = 2L;
						}else if(Double.compare(rct,0.114) >= 0 && Double.compare(rct,0.25) < 0){
							cveTab = 3L;
						}else if(Double.compare(rct,0.25) > 0 || Double.compare(rct,0.25) == 0){
							cveTab = 4L;
						}else{
							cveTab = 5L;
						}
					}else {
						cveTab = 5L;
					}
			
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(5L, 20L, cveTab);
					eprcComercialPi.setMayorCol15(valor.shortValue());
					puntajeCuantitativo += valor;					


					//Margen bruto de utilidad
					Double mbu = 0.0;
					//Double mbu = baseComercial.getUTILIDAD_BRUTA()/baseComercial.getVENTAS_ANUALES();
					
					if(baseComercial.getUTILIDAD_BRUTA() != null) {
						mbu = baseComercial.getUTILIDAD_BRUTA()/baseComercial.getVENTAS_ANUALES();
					}else {
						mbu = null;
					}
					
					if(mbu != null) {
						if(Double.compare(mbu,0.06) < 0){
							cveTab = 1L;
						}else if (Double.compare(mbu,0.06) >= 0 && Double.compare(mbu,0.57) < 0){
							cveTab = 2L;
						}else if(Double.compare(mbu,0.57) > 0 || Double.compare(mbu,0.57) == 0){
							cveTab = 3L;
						}else{
							cveTab = 4L;
						}						
					}else {
						cveTab = 4L;
					}

					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(5L, 21L, cveTab);
					eprcComercialPi.setMayorCol16(valor.shortValue());
					puntajeCuantitativo += valor;
										
					
					//Razón de efectivo
					Double ref = null;
					//Double ref = (baseComercial.getEFECTIVO() + baseComercial.getINVERSIONES_A_CORTO())/baseComercial.getPASIVO_CIRCULANTE();
					
					if(baseComercial.getEFECTIVO() != null && baseComercial.getINVERSIONES_A_CORTO() != null) {
						ref = (baseComercial.getEFECTIVO() + baseComercial.getINVERSIONES_A_CORTO())/baseComercial.getPASIVO_CIRCULANTE();
					}else {
						ref = null;
					}
					
					if(ref != null) {
						if(Double.compare(ref,0.003) < 0){
							cveTab = 1L;
						}else if (Double.compare(ref,0.003) >= 0 && Double.compare(ref,0.041) < 0){
							cveTab = 2L;
						}else if(Double.compare(ref,0.041) >= 0 && Double.compare(ref,0.234) < 0){
							cveTab = 3L;
						}else if(Double.compare(ref,0.234) >= 0){
							cveTab = 4L;
						}else{
							cveTab = 5L;
						}						
					}else {
						cveTab = 5L;
					}

					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(5L, 14L, cveTab);
					eprcComercialPi.setMayorCol9(valor.shortValue());
					puntajeCuantitativo += valor;
					
				}
				
			
			}
			
			eprcComercialPi.setPuntajeCuantitativo(puntajeCuantitativo.longValue());
			return puntajeCuantitativo;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","calcular Puntaje Cuantitativo");
		}
			
	}
	
	/**
	 * 
	 * @param idTamanio
	 * @param baseComercial
	 * @return
	 * @throws FinanMadridException
	 */
	public int calcularPuntajeCualitativoIpc(final Integer idTamanio, final SqlEPRCBaseComercial baseComercial, final FmatfTEprcIpanCiComPi eprcComercialPi) throws FinanMadridException {
		log.debug("Calculando puntaje cualitativo...");
		try {
			Integer puntajeCualitativo = 0;
			Long valor = 0L;
			
			if (!Integer.valueOf(1).equals(idTamanio)) {
				

				// Estabilidad Económica
				if(baseComercial.getESTAB_ECONOMICA().equals(1L)){
					valor = 124L;
				}else if(baseComercial.getESTAB_ECONOMICA().equals(2L)){
					valor = 120L;
				}else{
					valor = 121L;
				}
				//valor += tabuladorEPRCManejador.evaluarTabuladorInf(TipoCartera.COMERCIAL.getId(), 29L, null, baseComercial.getESTAB_ECONOMICA()==null?null:baseComercial.getESTAB_ECONOMICA().doubleValue());
				//eprcComercialPi.setMayorCol11(valor.shortValue());
				puntajeCualitativo +=  valor.intValue();
				

				// Intensidad y caracterísitca de la competencia
				//Long clave = baseComercial.getCARACT_COMPETEN();
				
				if (baseComercial.getCARACT_COMPETEN().equals(1L)) {
					valor = 118L; 
				}else if (baseComercial.getCARACT_COMPETEN().equals(2L)) {
					valor = 125L; 
				}else if (baseComercial.getCARACT_COMPETEN().equals(3L)) {
					valor = 131L; 
				}else {
					valor = 123L; 
				}
				//valor = (Long) findUniqueByProperty(UniqueOperation.sum("valorEprcComercial"), "clave", clave, FmatfTCatCaractCompetencia.class);
				//eprcComercialPi.setMayorCol12(valor.shortValue());
				puntajeCualitativo +=  valor.intValue();
				

/*				// Campo 31
				clave = baseComercial.getCONCENTR_PROVEEDOR();
				if (clave == null) {
					clave = 4L; //SIN INFORMACION
				}
				valor = (Long) findUniqueByProperty(UniqueOperation.sum("valorEprcComercial"), "clave",clave, FmatfTCatConcentrProveedor.class);
				//eprcComercialPi.setMayorCol13(valor.shortValue());
				puntajeCualitativo +=  valor.intValue();
*/

				// Clientes
				//clave = baseComercial.getCONCENTR_CLIENTES();
				if (baseComercial.getCONCENTR_CLIENTES().equals(1L)) {
					valor = 141L; 
				}else if (baseComercial.getCONCENTR_CLIENTES().equals(2L)) {
					valor = 123L; 
				}else if (baseComercial.getCONCENTR_CLIENTES().equals(3L)) {
					valor = 97L; 
				}else {
					valor = 100L; 
				}
				//valor = (Long) findUniqueByProperty(UniqueOperation.sum("valorEprcComercial"), "clave", clave, FmatfTCatConcentrClientes.class);
				//eprcComercialPi.setMayorCol14(valor.shortValue());
				puntajeCualitativo +=  valor.intValue();
							

				// Estados Financieros Auditados
				//clave = baseComercial.getAUDITADOS();
				if (baseComercial.getFINANCIEROS_AUDITADOS().equals(1L)) {
					valor = 124L; 
				}else if (baseComercial.getFINANCIEROS_AUDITADOS().equals(2L)) {
					valor = 130L; 
				}else {
					valor = 118L; 
				}
				//valor = (Long) findUniqueByProperty(UniqueOperation.sum("valorEprcComercial"), "clave", clave, EeffAuditados.class);
				//eprcComercialPi.setMayorCol15(valor.shortValue());
				puntajeCualitativo +=  valor.intValue();
				

/*				// Campo 34
				clave = baseComercial.getAGENCIAS_CALIF();
				if (clave == null) {
					clave = 3L; //NO TIENE CALIFICACIONES
				}
				valor = (Long) findUniqueByProperty(UniqueOperation.sum("valorEprcComercial"), "clave", clave, FmatfTCatAgenciasCalific.class);
				//eprcComercialPi.setMayorCol16(valor.shortValue());
				puntajeCualitativo +=  valor.intValue();
				
				// Campo 35
				clave = baseComercial.getINDEPEND_CONSEJO_ADMN();
				if (clave == null) {
					clave = 5L; //SIN INFORMACION
				}
				valor = (Long) findUniqueByProperty(UniqueOperation.sum("valorEprcComercial"), "clave", clave, FmatfTCatIndepConsejoAdmn.class);
				//eprcComercialPi.setMayorCol17(valor.shortValue());
				puntajeCualitativo +=  valor.intValue();
*/
				
				// Estructura Organizacional
				//clave = baseComercial.getESTRUCTURA_ORGA();
				if (baseComercial.getESTRUCTURA_ORGA().equals(1L)) {
					valor = 128L; 
				}else if (baseComercial.getESTRUCTURA_ORGA().equals(2L)) {
					valor = 106L; 
				}else if (baseComercial.getESTRUCTURA_ORGA().equals(3L)) {
					valor = 60L; 
				}else {
					valor = 70L; 
				}
				//valor = (Long) findUniqueByProperty(UniqueOperation.sum("valorEprcComercial"), "clave", clave, FmatfTCatEstrucOrg.class);
				//eprcComercialPi.setMayorCol18(valor.shortValue());
				puntajeCualitativo +=  valor.intValue();
				

				// Composición Accionaria
				//clave = baseComercial.getCOMP_ACCIONARIA();
				if (baseComercial.getCOMP_ACCIONARIA().equals(1L)) {
					valor = 123L; 
				}else if (baseComercial.getCOMP_ACCIONARIA().equals(2L)) {
					valor = 131L; 
				}else if (baseComercial.getCOMP_ACCIONARIA().equals(3L)) {
					valor = 147L; 
				}else {
					valor = 127L; 
				}
				//valor = (Long) findUniqueByProperty(UniqueOperation.sum("valorEprcComercial"), "clave", clave, FmatfTCatCompAccionaria.class);
				//eprcComercialPi.setMayorCol19(valor.shortValue());
				puntajeCualitativo +=  valor.intValue();
				
/*				
				Double liquidezOperativa = null;
				if ((baseComercial.getPASIVO_CIRCULANTE() != null && Math.round(baseComercial.getPASIVO_CIRCULANTE()) > 0) && (baseComercial.getACTIVO_CIRCULANTE() != null && Math.round(baseComercial.getACTIVO_CIRCULANTE()) > 0)) {
					liquidezOperativa = baseComercial.getACTIVO_CIRCULANTE() / baseComercial.getPASIVO_CIRCULANTE();
				}
				valor = ((Integer) tabuladorEPRCManejador.evaluarTabuladorInf(TipoCartera.COMERCIAL.getId(), 38L, null, liquidezOperativa)).longValue();
				//eprcComercialPi.setMayorCol20(valor.shortValue());
				puntajeCualitativo +=  valor.intValue();
				
				Double gastoFinancieros = null;
				if (baseComercial.getUTILIDAD_OPERATIVA() != null && baseComercial.getGASTOS_FINANCIEROS() != null) {
					gastoFinancieros = baseComercial.getUTILIDAD_OPERATIVA() / baseComercial.getGASTOS_FINANCIEROS();
				}
				
				valor = ((Integer) tabuladorEPRCManejador.evaluarTabuladorInf(TipoCartera.COMERCIAL.getId(), 39L, null, gastoFinancieros)).longValue();
				//eprcComercialPi.setMayorCol21(valor.shortValue());
				puntajeCualitativo +=  valor.intValue();
*/
			
			}
			
			eprcComercialPi.setPuntajeCualitativo(puntajeCualitativo.longValue());
			return puntajeCualitativo;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","calcular Puntaje Cualitativo");
		}
	}	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.calculo.EPRCConsumoService#guardarCaculoReserva(double, double, double, java.lang.Long, double, double)
	 */
	@Override
	public void guardarReservaComercialCi(final Long idPeriodo, final Date fechaFinPeriodo, final Integer consecutivo, final SqlEPRCBaseComercial baseComercial) throws FinanMadridException {
		log.debug("Guardando calculo de reservas cartera consumo...");
		try {

			Double ventasAnualizadas = calcularVentasAnualizadas(baseComercial);
			
			// Menor a 14 000 000 de UDIS
			Integer idTamanio = 1; 
			if (baseComercial.getFECHA_EDO_FINAN() != null && FechaUtil.diferenciaMeses(baseComercial.getFECHA_EDO_FINAN(), fechaFinPeriodo) < 18) {
				idTamanio = calcularTamanio(ventasAnualizadas, baseComercial.getUdi());
			}
			
			Integer cveAtrasos = obtenerClaveAtrasos(baseComercial.getBK12_CLEAN(),baseComercial.getRecibosImpagados());
			
			Double ei = baseComercial.getCARTERA_TOTAL();
			
			//TODO Cambiar el cálculo de la PI
			FmatfTEprcCibcoComercialPi eprcComercialPi = calcularPICibco(idTamanio, ventasAnualizadas, cveAtrasos, baseComercial);
	
			FmatfTEprcCibcoComercial eprcComercial = new FmatfTEprcCibcoComercial();
			eprcComercial.setId(new FmatfTEprcCibcoComercialId(idPeriodo, baseComercial.getIdOper()));			
			
			//TODO Cálcular Etapa Actual y Anterior
			//if(atr > )
			FmatfTEprcCibcoComercial eprcCom = (FmatfTEprcCibcoComercial) findUniqueByProperties(FmatfTEprcCibcoComercial.class, "id.idOper = ? and catPeriodosContables.idPeriodo = ? - 1L", baseComercial.getIdOper(), idPeriodo);
			
			if(eprcCom != null){
				if(eprcCom.getEtapaActual() != null && eprcCom.getEtapaAnterior() != null){

					if(baseComercial.getRecibosImpagados() >= 0 && baseComercial.getRecibosImpagados() < 2){
							
						if(baseComercial.getRecibosImpagados() == 1 && (eprcCom.getEtapaActual() == 2 || eprcCom.getEtapaActual() == 3)){
							if(eprcCom.getEtapaActual() == 2){
								eprcComercial.setEtapaActual(2);
							}else{
								eprcComercial.setEtapaActual(3);
							}
						}else{
							eprcComercial.setEtapaActual(1);
						}
							
					}else if(baseComercial.getRecibosImpagados() >= 2 && baseComercial.getRecibosImpagados() < 4){
						eprcComercial.setEtapaActual(2);
					}else if(baseComercial.getRecibosImpagados() > 3){
						eprcComercial.setEtapaActual(3);
					}
						
					eprcComercial.setEtapaAnterior(eprcCom.getEtapaActual()); //Se asigna la etapa actual de periodo pasado a la etapa anterior del periodo actual
						
				}else{
						
					if(baseComercial.getRecibosImpagados() >= 0 && baseComercial.getRecibosImpagados() < 2){
						eprcComercial.setEtapaActual(1);
					}else if(baseComercial.getRecibosImpagados() >= 2 && baseComercial.getRecibosImpagados() < 4){
						eprcComercial.setEtapaActual(2);
					}else if(baseComercial.getRecibosImpagados() > 3){
						eprcComercial.setEtapaActual(3);
					}					
						
					eprcComercial.setEtapaAnterior(0);
				}
			}else{
				eprcComercial.setEtapaActual(1);				
				eprcComercial.setEtapaAnterior(0);
			}			
			
			
//			if(eprcCom != null){
//				if(eprcCom.getEtapaActual() != null && eprcCom.getEtapaAnterior() != null){
//
//					if(baseComercial.getRecibosImpagados() >= 0 && baseComercial.getRecibosImpagados() < 2){
//						
//						if(baseComercial.getRecibosImpagados() == 1 && (eprcCom.getEtapaAnterior() == 2 || eprcCom.getEtapaAnterior() == 3)){
//							if(eprcCom.getEtapaAnterior() == 2){
//								eprcComercial.setEtapaActual(2);
//							}else{
//								eprcComercial.setEtapaActual(3);
//							}
//						}else{
//							eprcComercial.setEtapaActual(1);
//						}
//						
//					}else if(baseComercial.getRecibosImpagados() >= 2 && baseComercial.getRecibosImpagados() < 4){
//						eprcComercial.setEtapaActual(2);
//					}else if(baseComercial.getRecibosImpagados() > 3){
//						eprcComercial.setEtapaActual(3);
//					}
//					
//					eprcComercial.setEtapaAnterior(eprcCom.getEtapaActual()); //Se asigna la etapa actual de periodo pasado a la etapa anterior del periodo actual
//					
//				}else{
//					
//					if(baseComercial.getRecibosImpagados() >= 0 && baseComercial.getRecibosImpagados() < 2){
//						eprcComercial.setEtapaActual(1);
//					}else if(baseComercial.getRecibosImpagados() >= 2 && baseComercial.getRecibosImpagados() < 4){
//						eprcComercial.setEtapaActual(2);
//					}else if(baseComercial.getRecibosImpagados() > 3){
//						eprcComercial.setEtapaActual(3);
//					}					
//					
//					eprcComercial.setEtapaAnterior(0);
//				}
//			}else{
//				eprcComercial.setEtapaActual(1);				
//				eprcComercial.setEtapaAnterior(0);
//			}
			
						
			
			
			FmatfTEprcCibcoComercialSp eprcComercialSp = calcularSPCi(baseComercial.getCARTERA_TOTAL(), baseComercial.getVALOR_BIEN(), baseComercial.getRecibosImpagados());
			eprcComercialSp.setId(new FmatfTEprcCibcoComercialSpId(idPeriodo, baseComercial.getIdOper()));
			
			Double reservaCubierta = 0.0;
			Double reservaExpuesta = 0.0;
			Double reservaTotal = 0.0; 
			Double porcReserva  = 0.0;
			
			//TODO Aplicar cálculo de reservas comerciales para la etapa 2
			//if(baseComercial.getEtapa().equals(2L)){
			if(eprcComercial.getEtapaActual().equals(2)){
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
				Date fechaFin = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.S").parse(baseComercial.getFechaVencimiento());
				n = FechaUtil.diferenciaDias(fechaFin, new Date())/365.25;
				
				if(n < 1.0){
					n = 1.0;
				}
				
				pagoTeoricoAnual = ei * (100 + baseComercial.getTasaInteres()) * ((1 - Math.pow((100 + baseComercial.getTasaInteres()), -1))/(1 - Math.pow((100 + baseComercial.getTasaInteres()), -n)));
								
				//spAjustada = 1 - (recuperacion/ei);
				
				reservaVidaCompleta_1_1 = (eprcComercialPi.getPi() * eprcComercialSp.getSpAjustada() * ei)/(100 + baseComercial.getTasaInteres());
				reservaVidaCompleta_1_2 = (1 - Math.pow(1 - eprcComercialPi.getPi(), n))/ eprcComercialPi.getPi();
				reservaVidaCompleta_1_0 = reservaVidaCompleta_1_1 * reservaVidaCompleta_1_2;

				reservaVidaCompleta_2_1 = (eprcComercialPi.getPi() * eprcComercialSp.getSpAjustada() * pagoTeoricoAnual)/(baseComercial.getTasaInteres() * (100 + baseComercial.getTasaInteres()));
				reservaVidaCompleta_2_0 = reservaVidaCompleta_2_1 * reservaVidaCompleta_1_2;
				
				reservaVidaCompleta_3_1 = (eprcComercialPi.getPi() * eprcComercialSp.getSpAjustada() * pagoTeoricoAnual)/(baseComercial.getTasaInteres() * (baseComercial.getTasaInteres() + eprcComercialPi.getPi()));
				reservaVidaCompleta_3_2 = 1 - Math.pow(((1 - eprcComercialPi.getPi())/(100 + baseComercial.getTasaInteres())), n);
				reservaVidaCompleta_3_0 = reservaVidaCompleta_3_1 * reservaVidaCompleta_3_2;
				
				reservaVidaCompleta = reservaVidaCompleta_1_0 - reservaVidaCompleta_2_0 + reservaVidaCompleta_3_0;
				
				//PREGUNTAR A BENJA EL VALOR DE EI
				reservaCubierta = eprcComercialPi.getPi() * (eprcComercialSp.getSpCubierta() * ei);
				reservaExpuesta = eprcComercialPi.getPi() * (eprcComercialSp.getSpExpuesta() * ei);
				
				reservaTotal = reservaCubierta + reservaExpuesta; 
				
				reservaTotal = Math.max(reservaTotal, reservaVidaCompleta);
				
			}
			
			
			else if(baseComercial.getRecibosImpagados() >= 18){
				reservaCubierta = eprcComercialPi.getPi() * (1.0 * eprcComercialSp.getMontoCubierto());
				reservaExpuesta = eprcComercialPi.getPi() * (1.0 * eprcComercialSp.getMontoExpuesto());
			}else{
				reservaCubierta = eprcComercialPi.getPi() * (SP_CUBIERTO * eprcComercialSp.getMontoCubierto());
				reservaExpuesta = eprcComercialPi.getPi() * (SP_EXPUESTO * eprcComercialSp.getMontoExpuesto());
			}
			
			reservaTotal = reservaCubierta + reservaExpuesta; 
			porcReserva  = reservaTotal / baseComercial.getCARTERA_TOTAL();
			
//			FmatfTEprcComercial eprcComercial = new FmatfTEprcComercial();
//			eprcComercial.setId(new FmatfTEprcComercialId(idPeriodo, baseComercial.getIdOper()));
			
			Short atrasos = null;
			if (cveAtrasos != null) {
				atrasos = cveAtrasos.shortValue();	
			}
			eprcComercial.setCveAtrasos(atrasos);
			
			Integer recibosImpagados = null;
			if (baseComercial.getRecibosImpagados() != null) {
				recibosImpagados = baseComercial.getRecibosImpagados().intValue();	
			}			
			eprcComercial.setRecibosImpagados(recibosImpagados);
			
			eprcComercial.setFmatfTEprcCibcoComercialPi(eprcComercialPi);
			eprcComercial.setMontoReserva(reservaTotal);
			eprcComercial.setNumContratos(baseComercial.getNUM_CREDITOS().doubleValue());
			eprcComercial.setOperaciones(new Operaciones(baseComercial.getIdOper()));
			eprcComercial.setReserva(porcReserva);
			eprcComercial.setSaldoCartera(ei);
			eprcComercial.setRevocable("SI");
			eprcComercial.setCatPeriodosContables(new CatPeriodosContables(idPeriodo));
			eprcComercial.setConsecutivo(consecutivo.shortValue());
			eprcComercial.setPlazo(baseComercial.getPLAZO().shortValue());
			eprcComercial.setFmatfTCatClasifEntidades(new FmatfTCatClasifEntidades(idTamanio.longValue()));
			eprcComercial.setUdi(baseComercial.getUdi());			
			eprcComercialSp.setFmatfTEprcComercial(eprcComercial);
			
			eprcComercial.setDiasAtraso(baseComercial.getDiasAtraso());
			SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd"); 
			Date fechaVtoActual = formato.parse(baseComercial.getFechaVtoActual().substring(0, 10));
			Date fechaVtoPago = formato.parse(baseComercial.getFechaVtoPago().substring(0, 10));
			eprcComercial.setFechaVtoActual(fechaVtoActual);
			eprcComercial.setFechaVtoPago(fechaVtoPago);				
			
			guardar(eprcComercialPi);
			guardar(eprcComercial);
			guardar(eprcComercialSp);
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","guardar calculo de reservas cartera comercial");
		}
	}	
	
	/**
	 * 
	 * @param idTamanio
	 * @param ventasAnualizadas
	 * @param baseComercial
	 * @return
	 * @throws FinanMadridException
	 */
	public FmatfTEprcCibcoComercialPi calcularPICibco(final Integer idTamanio, final Double ventasAnualizadas, final Integer cveAtrasos, final SqlEPRCBaseComercial baseComercial) throws FinanMadridException {
		log.debug("Calculando Probabilidad de Incumplimiento...");
		try {
			FmatfTEprcCibcoComercialPi eprcComercialPi = new finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcCibcoComercialPi();
			
			Integer puntajeCuantitativo = calcularPuntajeCuantitativoCi(idTamanio, ventasAnualizadas, cveAtrasos, baseComercial, eprcComercialPi);
			Integer puntajeCualitativo = calcularPuntajeCualitativoCi(idTamanio, baseComercial, eprcComercialPi);
			
			double porcentajeTamanio = 1;
			
			//Mediano
			if (Integer.valueOf(112).equals(idTamanio)) {
				porcentajeTamanio = 0.75;
			} else if (Long.valueOf(113).equals(idTamanio)) {
				porcentajeTamanio = 0.65;
			}
			
			Double puntajeTotal =  (porcentajeTamanio * puntajeCuantitativo) + ((1-porcentajeTamanio)*puntajeCualitativo);
			eprcComercialPi.setPuntajeTotal(puntajeTotal);
			
			//TODO Buscar etapa del contrato, si es 1 o 2: Hacer calculo, si es 3 o tiene de 4 recibos impagados en adelante: pi = 1.0
			Operaciones op = (Operaciones) findById(baseComercial.getIdOper(), Operaciones.class);
			ProspectoOperaciones pros = (ProspectoOperaciones) findById(op.getProspectoOperaciones().getIdProsOper(), ProspectoOperaciones.class);
			//ProspectoOperaciones pros = (ProspectoOperaciones) findUniqueByProperty("idProsOper = ?", op.getProspectoOperaciones().getIdProsOper(), ProspectoOperaciones.class);
			Double e = null;
			Double pi = null;
			
			if(pros != null){
				if(baseComercial.getEtapa().equals(3L) || baseComercial.getRecibosImpagados() > 3){
					pi = 1.0;
					eprcComercialPi.setPi(pi);
				}else{
					e = Math.exp(-(500-puntajeTotal)*(Math.log(2)/40));
					pi = 1 / (1+ e);
					eprcComercialPi.setPi(pi);					
				}
				/*if(pros.getCatStatusOperacion().getCveStatus().equals(8L)){
					pi = 1.0;
					eprcComercialPi.setPi(pi);
				}else{
					e = Math.exp(-(500-puntajeTotal)*(Math.log(2)/40));
					pi = 1 / (1+ e);
					eprcComercialPi.setPi(pi);
				}*/
				
			}
			
			//Double e = Math.exp(-(500-puntajeTotal)*(Math.log(2)/40));
			
			//Double pi = 1 / (1+ e);
			
			//eprcComercialPi.setPi(pi);
			
			return eprcComercialPi;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","calcular Probabilidad de Incumplimiento");
		}
	}	
	
	
	/**
	 * 
	 * @param idTamanio
	 * @param ventasAnualizadas
	 * @param baseComercial
	 * @return
	 * @throws FinanMadridException
	 */
	public int calcularPuntajeCuantitativoCi(final Integer idTamanio, final Double ventasAnualizadas, final Integer cveAtrasos, final SqlEPRCBaseComercial baseComercial, final FmatfTEprcCibcoComercialPi eprcComercialPi) throws FinanMadridException {
		log.debug("Calculando puntaje cuantitativo...");
		try {
			
			Integer puntajeCuantitativo = 0;
//			if (cveAtrasos != null) {
//				atrasos = baseComercial.getBK12_CLEAN().intValue();
//			}
			
			Integer valor = 0;
			Long cveTab = 0L;
			//Periodo actual
			Long idPeriodo = 0L;
			idPeriodo = getMaxID(CatPeriodosContables.class, "idPeriodo");	
			if (Integer.valueOf(1).equals(idTamanio)) {
				
				if(baseComercial.getSCIAN().equals(11L)){

					if(baseComercial.getBK12_PCT_PROMT() != null){
						if(baseComercial.getBK12_PCT_PROMT() >= 0.0 && baseComercial.getBK12_PCT_PROMT() <= 0.73){
							cveTab = 1L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.74 && baseComercial.getBK12_PCT_PROMT() <= 0.89){
							cveTab = 2L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.90 && baseComercial.getBK12_PCT_PROMT() <= 0.95){
							cveTab = 3L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.96 && baseComercial.getBK12_PCT_PROMT() <= 0.99){
							cveTab = 4L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 1.0){
							cveTab = 5L;
						}						
					}else {
						cveTab = 6L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 1L, cveTab);
					eprcComercialPi.setMenorCol1(valor.shortValue());
					puntajeCuantitativo += valor;
					
					
					if(baseComercial.getNBK12_PCT_PROMT() != null){
						if(baseComercial.getNBK12_PCT_PROMT() >= 0.0 && baseComercial.getNBK12_PCT_PROMT() <= 0.57){
							cveTab = 1L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.58 && baseComercial.getNBK12_PCT_PROMT() <= 0.91){
							cveTab = 2L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.92 ){
							cveTab = 3L;
						}						
					} else {
						cveTab = 4L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 2L, cveTab);
					eprcComercialPi.setMenorCol2(valor.shortValue());
					puntajeCuantitativo += valor;					
				
					if(baseComercial.getBK12_IND_QCRA() != null){
						if(baseComercial.getBK12_IND_QCRA() == 0.0){
							cveTab = 1L;
						} else if (baseComercial.getBK12_IND_QCRA() == 1.0){
							cveTab = 2L;
						}						
					} else {
						cveTab = 3L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 3L, cveTab);
					eprcComercialPi.setMenorCol3(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					
					//Max Recibos Impagados en los últimos 4 periodos
					Long recibosImpagados = 0L;
					recibosImpagados = getMax(FmatfTEprcCibcoComercial.class, "recibosImpagados", "catPeriodosContables.idPeriodo in ("+idPeriodo+" - 1,"+idPeriodo+" - 2,"+idPeriodo+" -3,"+idPeriodo+" -4) and id.idOper = "+baseComercial.getIdOper());
					
					if(recibosImpagados == 0L){
						cveTab = 1L;
					} else if (recibosImpagados == 1L){
						cveTab = 2L;
					}else if(recibosImpagados >= 2L){
						cveTab = 3L;
					}else {
						cveTab = 4L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 4L, cveTab);
					eprcComercialPi.setMenorCol4(valor.shortValue());
					puntajeCuantitativo += valor;
					
					
					SqlDiasDeAtrasoContratosCliente diasDeAtrasoCliente = tabuladorEPRCManejador.evaluarDiasDeAtrasoPorClienteCi(baseComercial.getIdPersona(), idPeriodo);
					Long promedioDias = diasDeAtrasoCliente.getRecibosImpagados()/diasDeAtrasoCliente.getContratosCliente();
					
					if(promedioDias == 0L){
						cveTab = 1L;
					} else if (promedioDias == 1L || promedioDias == 6L){
						cveTab = 2L;
					}else if(promedioDias == 7L || promedioDias == 30L){
						cveTab = 3L;
					}else if(promedioDias > 30L){
						cveTab = 4L;
					}else {
						cveTab = 5L;	
					}					
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 5L, cveTab);
					eprcComercialPi.setMenorCol5(valor.shortValue());
					puntajeCuantitativo += valor;
					
				} else if (baseComercial.getSCIAN().equals(21L) || baseComercial.getSCIAN().equals(22L) || baseComercial.getSCIAN().equals(23L) || baseComercial.getSCIAN().equals(0L)){

					if(baseComercial.getBK12_PCT_PROMT() != null){
						if(baseComercial.getBK12_PCT_PROMT() >= 0.0 && baseComercial.getBK12_PCT_PROMT() <= 0.67){
							cveTab = 1L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.68 && baseComercial.getBK12_PCT_PROMT() <= 0.85){
							cveTab = 2L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.86 && baseComercial.getBK12_PCT_PROMT() <= 0.92){
							cveTab = 3L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.93 && baseComercial.getBK12_PCT_PROMT() <= 0.97){
							cveTab = 4L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.98){
							cveTab = 5L;
						} 						
					} else {
						cveTab = 6L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(2L, 1L, cveTab);
					eprcComercialPi.setMenorCol1(valor.shortValue());
					puntajeCuantitativo += valor;
					
					if(baseComercial.getNBK12_PCT_PROMT() != null){
						if(baseComercial.getNBK12_PCT_PROMT() >= 0.0 && baseComercial.getNBK12_PCT_PROMT() <= 0.50){
							cveTab = 1L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.51 && baseComercial.getNBK12_PCT_PROMT() <= 0.86){
							cveTab = 2L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.87 && baseComercial.getNBK12_PCT_PROMT() <= 0.99){
							cveTab = 3L;
						} else if (baseComercial.getNBK12_PCT_PROMT() == 1.0 ){
							cveTab = 4L;
						}						
					} else {
						cveTab = 5L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(2L, 2L, cveTab);
					eprcComercialPi.setMenorCol2(valor.shortValue());
					puntajeCuantitativo += valor;					
				
					
					if(baseComercial.getBK12_IND_QCRA() != null){
						if(baseComercial.getBK12_IND_QCRA() == 0.0){
							cveTab = 1L;
						} else if (baseComercial.getBK12_IND_QCRA() == 1.0){
							cveTab = 2L;
						}						
					} else {
						cveTab = 3L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(2L, 3L, cveTab);
					eprcComercialPi.setMenorCol3(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					
					//Max Recibos Impagados en los últimos 4 periodos
					Long recibosImpagados = 0L;
					recibosImpagados = getMax(FmatfTEprcCibcoComercial.class, "recibosImpagados", "catPeriodosContables.idPeriodo in ("+idPeriodo+" - 1,"+idPeriodo+" - 2,"+idPeriodo+" -3,"+idPeriodo+" -4) and id.idOper = "+baseComercial.getIdOper());
					
					if(recibosImpagados == 0L){
						cveTab = 1L;
					} else if (recibosImpagados == 1L){
						cveTab = 2L;
					}else if(recibosImpagados >= 2L){
						cveTab = 3L;
					}else {
						cveTab = 4L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(2L, 4L, cveTab);
					eprcComercialPi.setMenorCol4(valor.shortValue());
					puntajeCuantitativo += valor;
					
					
					SqlDiasDeAtrasoContratosCliente diasDeAtrasoCliente = tabuladorEPRCManejador.evaluarDiasDeAtrasoPorClienteCi(baseComercial.getIdPersona(), idPeriodo);
					Long promedioDias = diasDeAtrasoCliente.getRecibosImpagados()/diasDeAtrasoCliente.getContratosCliente();
					
					if(promedioDias == 0L){
						cveTab = 1L;
					} else if (promedioDias == 1L || promedioDias == 7L){
						cveTab = 2L;
					}else if(promedioDias == 8L || promedioDias == 27L){
						cveTab = 3L;
					}else if(promedioDias == 28L || promedioDias == 38L){
						cveTab = 4L;
					}else if(promedioDias > 38L){
						cveTab = 5L;
					}else {
						cveTab = 6L;	
					}					
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(2L, 5L, cveTab);
					eprcComercialPi.setMenorCol5(valor.shortValue());
					puntajeCuantitativo += valor;					
					
				} else if (baseComercial.getSCIAN().equals(31L) || baseComercial.getSCIAN().equals(32L) || baseComercial.getSCIAN().equals(33L)) {

					if(baseComercial.getBK12_PCT_PROMT() != null){
						if(baseComercial.getBK12_PCT_PROMT() >= 0.0 && baseComercial.getBK12_PCT_PROMT() <= 0.68){
							cveTab = 1L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.69 && baseComercial.getBK12_PCT_PROMT() <= 0.84){
							cveTab = 2L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.85 && baseComercial.getBK12_PCT_PROMT() <= 0.91){
							cveTab = 3L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.92 && baseComercial.getBK12_PCT_PROMT() <= 0.95){
							cveTab = 4L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.96 && baseComercial.getBK12_PCT_PROMT() <= 0.98){
							cveTab = 5L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.99){
							cveTab = 6L;
						}						
					} else {
						cveTab = 7L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(3L, 1L, cveTab);
					eprcComercialPi.setMenorCol1(valor.shortValue());
					puntajeCuantitativo += valor;
					
					if(baseComercial.getNBK12_PCT_PROMT() != null){
						if(baseComercial.getNBK12_PCT_PROMT() >= 0.0 && baseComercial.getNBK12_PCT_PROMT() <= 0.75){
							cveTab = 1L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.76 && baseComercial.getNBK12_PCT_PROMT() <= 0.98){
							cveTab = 2L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.99 ){
							cveTab = 3L;
						}						
					} else {
						cveTab = 4L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(3L, 2L, cveTab);
					eprcComercialPi.setMenorCol2(valor.shortValue());
					puntajeCuantitativo += valor;					
				
					if(baseComercial.getBK12_IND_QCRA() != null){
						if(baseComercial.getBK12_IND_QCRA() == 0.0){
							cveTab = 1L;
						} else if (baseComercial.getBK12_IND_QCRA() == 1.0){
							cveTab = 2L;
						}						
					} else {
						cveTab = 3L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(3L, 3L, cveTab);
					eprcComercialPi.setMenorCol3(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					
					//Max Recibos Impagados en los últimos 4 periodos
					Long recibosImpagados = 0L;
					recibosImpagados = getMax(FmatfTEprcCibcoComercial.class, "recibosImpagados", "catPeriodosContables.idPeriodo in ("+idPeriodo+" - 1,"+idPeriodo+" - 2,"+idPeriodo+" -3,"+idPeriodo+" -4) and id.idOper = "+baseComercial.getIdOper());
					
					if(recibosImpagados == 0L){
						cveTab = 1L;
					} else if (recibosImpagados == 1L){
						cveTab = 2L;
					} else if(recibosImpagados == 2L){
						cveTab = 3L;
					} else if(recibosImpagados >= 3L){
						cveTab = 4L;
					} else {
						cveTab = 4L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(3L, 4L, cveTab);
					eprcComercialPi.setMenorCol4(valor.shortValue());
					puntajeCuantitativo += valor;
					
					
					SqlDiasDeAtrasoContratosCliente diasDeAtrasoCliente = tabuladorEPRCManejador.evaluarDiasDeAtrasoPorClienteCi(baseComercial.getIdPersona(), idPeriodo);
					Long promedioDias = diasDeAtrasoCliente.getRecibosImpagados()/diasDeAtrasoCliente.getContratosCliente();
					
					if(promedioDias == 0L){
						cveTab = 1L;
					} else if (promedioDias == 1L || promedioDias == 15L){
						cveTab = 2L;
					}else if(promedioDias == 16L || promedioDias == 30L){
						cveTab = 3L;
					}else if(promedioDias > 30L){
						cveTab = 4L;
					}else {
						cveTab = 5L;	
					}					
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(3L, 5L, cveTab);
					eprcComercialPi.setMenorCol5(valor.shortValue());
					puntajeCuantitativo += valor;						
					
				} else if (baseComercial.getSCIAN().equals(43L) || baseComercial.getSCIAN().equals(46L)){
					
					if(baseComercial.getBK12_PCT_PROMT() != null){
						if(baseComercial.getBK12_PCT_PROMT() >= 0.0 && baseComercial.getBK12_PCT_PROMT() <= 0.74){
							cveTab = 1L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.75 && baseComercial.getBK12_PCT_PROMT() <= 0.88){
							cveTab = 2L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.89 && baseComercial.getBK12_PCT_PROMT() <= 0.94){
							cveTab = 3L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.95 && baseComercial.getBK12_PCT_PROMT() <= 0.97){
							cveTab = 4L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.98){
							cveTab = 5L;
						}						
					} else {
						cveTab = 6L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(4L, 1L, cveTab);
					eprcComercialPi.setMenorCol1(valor.shortValue());
					puntajeCuantitativo += valor;
					
					
					if(baseComercial.getNBK12_PCT_PROMT() != null){
						if(baseComercial.getNBK12_PCT_PROMT() >= 0.0 && baseComercial.getNBK12_PCT_PROMT() <= 0.39){
							cveTab = 1L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.40 && baseComercial.getNBK12_PCT_PROMT() <= 0.86){
							cveTab = 2L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.87 && baseComercial.getNBK12_PCT_PROMT() <= 0.99){
							cveTab = 3L;
						} else if (baseComercial.getNBK12_PCT_PROMT() == 1.0 ){
							cveTab = 4L;
						}						
					} else {
						cveTab = 5L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(4L, 2L, cveTab);
					eprcComercialPi.setMenorCol2(valor.shortValue());
					puntajeCuantitativo += valor;					
				
					if(baseComercial.getBK12_IND_QCRA() != null){
						if(baseComercial.getBK12_IND_QCRA() == 0.0){
							cveTab = 1L;
						} else if (baseComercial.getBK12_IND_QCRA() == 1.0){
							cveTab = 2L;
						}						
					} else {
						cveTab = 3L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(4L, 3L, cveTab);
					eprcComercialPi.setMenorCol3(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					
					//Max Recibos Impagados en los últimos 4 periodos
					Long recibosImpagados = 0L;
					recibosImpagados = getMax(FmatfTEprcCibcoComercial.class, "recibosImpagados", "catPeriodosContables.idPeriodo in ("+idPeriodo+" - 1,"+idPeriodo+" - 2,"+idPeriodo+" -3,"+idPeriodo+" -4) and id.idOper = "+baseComercial.getIdOper());
					
					if(recibosImpagados == 0L){
						cveTab = 1L;
					} else if (recibosImpagados == 1L || recibosImpagados == 2L){
						cveTab = 2L;
					} else if(recibosImpagados >= 3L){
						cveTab = 3L;
					} else {
						cveTab = 4L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(4L, 4L, cveTab);
					eprcComercialPi.setMenorCol4(valor.shortValue());
					puntajeCuantitativo += valor;
					
					
					SqlDiasDeAtrasoContratosCliente diasDeAtrasoCliente = tabuladorEPRCManejador.evaluarDiasDeAtrasoPorClienteCi(baseComercial.getIdPersona(), idPeriodo);
					Long promedioDias = diasDeAtrasoCliente.getRecibosImpagados()/diasDeAtrasoCliente.getContratosCliente();
					
					if(promedioDias == 0L){
						cveTab = 1L;
					} else if (promedioDias == 1L || promedioDias == 13L){
						cveTab = 2L;
					}else if(promedioDias == 14L || promedioDias == 30L){
						cveTab = 3L;
					}else if(promedioDias > 30L){
						cveTab = 4L;
					}else {
						cveTab = 5L;	
					}					
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(4L, 5L, cveTab);
					eprcComercialPi.setMenorCol5(valor.shortValue());
					puntajeCuantitativo += valor;					
					
				} else if (baseComercial.getSCIAN().equals(48L) || baseComercial.getSCIAN().equals(49L) || baseComercial.getSCIAN().equals(51L) ||
						   baseComercial.getSCIAN().equals(52L) || baseComercial.getSCIAN().equals(53L) || baseComercial.getSCIAN().equals(54L) ||
						   baseComercial.getSCIAN().equals(55L) || baseComercial.getSCIAN().equals(56L) || baseComercial.getSCIAN().equals(61L) ||
						   baseComercial.getSCIAN().equals(62L) || baseComercial.getSCIAN().equals(71L) || baseComercial.getSCIAN().equals(72L) ||
					       baseComercial.getSCIAN().equals(81L) || baseComercial.getSCIAN().equals(93L)){
				
					if(baseComercial.getBK12_PCT_PROMT() != null){
						if(baseComercial.getBK12_PCT_PROMT() >= 0.0 && baseComercial.getBK12_PCT_PROMT() <= 0.64){
							cveTab = 1L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.65 && baseComercial.getBK12_PCT_PROMT() <= 0.82){
							cveTab = 2L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.83 && baseComercial.getBK12_PCT_PROMT() <= 0.90){
							cveTab = 3L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.91 && baseComercial.getBK12_PCT_PROMT() <= 0.94){
							cveTab = 4L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.95 && baseComercial.getBK12_PCT_PROMT() <= 0.97){
							cveTab = 5L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.98){
							cveTab = 6L;
						}						
					} else {
						cveTab = 7L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(5L, 1L, cveTab);
					eprcComercialPi.setMenorCol1(valor.shortValue());
					puntajeCuantitativo += valor;
					
					
					if(baseComercial.getNBK12_PCT_PROMT() != null){
						if(baseComercial.getNBK12_PCT_PROMT() >= 0.0 && baseComercial.getNBK12_PCT_PROMT() <= 0.40){
							cveTab = 1L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.41 && baseComercial.getNBK12_PCT_PROMT() <= 0.83){
							cveTab = 2L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.84 && baseComercial.getNBK12_PCT_PROMT() <= 0.96){
							cveTab = 3L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.97 ){
							cveTab = 4L;
						}						
					} else {
						cveTab = 5L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(5L, 2L, cveTab);
					eprcComercialPi.setMenorCol2(valor.shortValue());
					puntajeCuantitativo += valor;					
				
					
					if(baseComercial.getBK12_IND_QCRA() != null){
						if(baseComercial.getBK12_IND_QCRA() == 0.0){
							cveTab = 1L;
						} else if (baseComercial.getBK12_IND_QCRA() == 1.0){
							cveTab = 2L;
						}						
					} else {
						cveTab = 3L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(5L, 3L, cveTab);
					eprcComercialPi.setMenorCol3(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					
					//Max Recibos Impagados en los últimos 4 periodos
					Long recibosImpagados = 0L;
					recibosImpagados = getMax(FmatfTEprcCibcoComercial.class, "recibosImpagados", "catPeriodosContables.idPeriodo in ("+idPeriodo+" - 1,"+idPeriodo+" - 2,"+idPeriodo+" -3,"+idPeriodo+" -4) and id.idOper = "+baseComercial.getIdOper());
					
					if(recibosImpagados == 0L){
						cveTab = 1L;
					} else if (recibosImpagados == 1L){
						cveTab = 2L;
					}  else if (recibosImpagados == 2L){
						cveTab = 3L;
					} else if(recibosImpagados >= 3L){
						cveTab = 4L;
					} else {
						cveTab = 5L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(5L, 4L, cveTab);
					eprcComercialPi.setMenorCol4(valor.shortValue());
					puntajeCuantitativo += valor;
					
					
					SqlDiasDeAtrasoContratosCliente diasDeAtrasoCliente = tabuladorEPRCManejador.evaluarDiasDeAtrasoPorClienteCi(baseComercial.getIdPersona(), idPeriodo);
					Long promedioDias = diasDeAtrasoCliente.getRecibosImpagados()/diasDeAtrasoCliente.getContratosCliente();
					
					if(promedioDias == 0L){
						cveTab = 1L;
					} else if (promedioDias == 1L || promedioDias == 6L){
						cveTab = 2L;
					}else if(promedioDias == 7L || promedioDias == 24L){
						cveTab = 3L;
					}else if(promedioDias == 25L || promedioDias == 25L){
						cveTab = 4L;
					}else if(promedioDias > 35L){
						cveTab = 5L;
					}else {
						cveTab = 6L;	
					}					
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(5L, 5L, cveTab);
					eprcComercialPi.setMenorCol5(valor.shortValue());
					puntajeCuantitativo += valor;						
					
				}
								
			//MAS DE 14 MILLONES DE UDIS
			} else {
				
				//Sector Agricola
				if(baseComercial.getSCIAN().equals(11L)){
					
					//BK12_PCT_PROMT
					if(baseComercial.getBK12_PCT_PROMT() != null){
						if(baseComercial.getBK12_PCT_PROMT() >= 0.0 && baseComercial.getBK12_PCT_PROMT() <= 0.60){
							cveTab = 1L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.61 && baseComercial.getBK12_PCT_PROMT() <= 0.74){
							cveTab = 2L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.75 && baseComercial.getBK12_PCT_PROMT() <= 0.94){
							cveTab = 3L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.95 && baseComercial.getBK12_PCT_PROMT() <= 1.0){
							cveTab = 4L;
						} 		
					}else {
						cveTab = 5L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 6L, cveTab);
					eprcComercialPi.setMayorCol1(valor.shortValue());
					puntajeCuantitativo += valor;
					
					//NBK12_PCT_PROMT
					if(baseComercial.getNBK12_PCT_PROMT() != null){
						if(baseComercial.getNBK12_PCT_PROMT() >= 0.0 && baseComercial.getNBK12_PCT_PROMT() <= 0.78){
							cveTab = 1L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.79 && baseComercial.getNBK12_PCT_PROMT() <= 0.96){
							cveTab = 2L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.97 && baseComercial.getNBK12_PCT_PROMT() <= 1.0){
							cveTab = 3L;
						}						
					} else {
						cveTab = 4L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 7L, cveTab);
					eprcComercialPi.setMayorCol2(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					//Max Recibos Impagados en los últimos 7 periodos
					Long recibosImpagados = 0L;
					recibosImpagados = getMax(FmatfTEprcCibcoComercial.class, "recibosImpagados", "catPeriodosContables.idPeriodo in ("+idPeriodo+","+idPeriodo+" - 1,"+idPeriodo+" - 2,"+idPeriodo+" - 3,"+idPeriodo+" - 4,"+idPeriodo+" - 5,"+idPeriodo+" - 6) " +
							"and id.idOper = "+baseComercial.getIdOper());
					
					if(recibosImpagados == 0L){
						cveTab = 1L;
					} else if (recibosImpagados == 1L){
						cveTab = 2L;
					}  else if (recibosImpagados == 2L){
						cveTab = 3L;
					} else if(recibosImpagados >= 3L){
						cveTab = 4L;
					} else {
						cveTab = 5L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 8L, cveTab);
					eprcComercialPi.setMayorCol3(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					//Porcentaje de saldos sin días de atraso en los últimos 4 meses
					SqlDiasDeAtrasoContratosCliente diasDeAtrasoCliente = tabuladorEPRCManejador.evaluarDiasDeAtrasoPorClienteCi(baseComercial.getIdPersona(), idPeriodo);
					Long promedioDias = diasDeAtrasoCliente.getRecibosImpagados()/diasDeAtrasoCliente.getContratosCliente();
					
					if(promedioDias == 0L){
						cveTab = 1L;
					} else if (promedioDias == 1L || promedioDias == 6L){
						cveTab = 2L;
					}else if(promedioDias == 7L || promedioDias == 24L){
						cveTab = 3L;
					}else if(promedioDias == 25L || promedioDias == 35L){
						cveTab = 4L;
					}else if(promedioDias > 35L){
						cveTab = 5L;
					}else {
						cveTab = 6L;	
					}					
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 9L, cveTab);
					eprcComercialPi.setMayorCol4(valor.shortValue());
					puntajeCuantitativo += valor;
					
					//Rendimiento sobre capital
					Double rsc = baseComercial.getUTILIDAD_NETA()/baseComercial.getCAPITAL_CONTABLE();
					
					if(baseComercial.getUTILIDAD_NETA() < 0 && baseComercial.getCAPITAL_CONTABLE() < 0){
						cveTab = 1L;
					}else if (rsc < -0.7){
						cveTab = 2L;
					}else if(rsc >= -0.7 || rsc < 3.2){
						cveTab = 3L;
					}else if(rsc >= 3.2 || rsc < 13.4){
						cveTab = 4L;
					}else if(rsc >= 13.4){
						cveTab = 5L;
					}else{
						cveTab = 6L;
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 10L, cveTab);
					eprcComercialPi.setMayorCol5(valor.shortValue());
					puntajeCuantitativo += valor;					
						
					
					//Periodo de cobro a deudores
					Double psd = 365*(baseComercial.getCTAS_Y_DOCS_POR_COBRAR()/baseComercial.getVENTAS_ANUALES());
					
					if(psd < 38){
						cveTab = 1L;
					}else if (psd >= 38 || psd < 91){
						cveTab = 2L;
					}else if(psd >= 91){
						cveTab = 3L;
					}else{
						cveTab = 4L;
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 11L, cveTab);
					eprcComercialPi.setMayorCol6(valor.shortValue());
					puntajeCuantitativo += valor;
					
					
					//Razón de efectivo a activo total
					Double reat = baseComercial.getEFECTIVO()/baseComercial.getACTIVO_TOTAL();
					
					if(reat < 0.1){
						cveTab = 1L;
					}else if (reat >= 0.1 || reat < 2.2){
						cveTab = 2L;
					}else if(reat >= 2.2){
						cveTab = 3L;
					}else{
						cveTab = 4L;
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 12L, cveTab);
					eprcComercialPi.setMayorCol7(valor.shortValue());
					puntajeCuantitativo += valor;
					
					
					//Razón de cobertura de interes
					Double rci = baseComercial.getUTILIDAD_OPERATIVA()/baseComercial.getGASTOS_POR_INTERESES();
					
					if(rci < 0.0){
						cveTab = 1L;
					}else if (rci >= 0.0 || rci < 2.4){
						cveTab = 2L;
					}else if(rci >= 2.4 || rci < 3.5){
						cveTab = 3L;
					}else if(rci >= 3.5){
						cveTab = 4L;
					}else{
						cveTab = 5L;
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(1L, 13L, cveTab);
					eprcComercialPi.setMayorCol8(valor.shortValue());
					puntajeCuantitativo += valor;					

				} 
				//Sector Energia, Explotación y Construcción
				else if (baseComercial.getSCIAN().equals(21L) || baseComercial.getSCIAN().equals(22L) || baseComercial.getSCIAN().equals(23L) || baseComercial.getSCIAN().equals(0L)){
				
				
					
				}
				//Sector Manufactura
				else if (baseComercial.getSCIAN().equals(31L) || baseComercial.getSCIAN().equals(32L) || baseComercial.getSCIAN().equals(33L)) {
					
					
					
				}
				//Sector Comercio
				else if (baseComercial.getSCIAN().equals(43L) || baseComercial.getSCIAN().equals(46L)){
					
					
					
				}
				//Sector Servicios
				else if (baseComercial.getSCIAN().equals(48L) || baseComercial.getSCIAN().equals(49L) || baseComercial.getSCIAN().equals(51L) ||
						   baseComercial.getSCIAN().equals(52L) || baseComercial.getSCIAN().equals(53L) || baseComercial.getSCIAN().equals(54L) ||
						   baseComercial.getSCIAN().equals(55L) || baseComercial.getSCIAN().equals(56L) || baseComercial.getSCIAN().equals(61L) ||
						   baseComercial.getSCIAN().equals(62L) || baseComercial.getSCIAN().equals(71L) || baseComercial.getSCIAN().equals(72L) ||
					       baseComercial.getSCIAN().equals(81L) || baseComercial.getSCIAN().equals(93L)){
					
					System.out.println("SOY SERVICIOS");
					
					//BK12_PCT_PROMT
					if(baseComercial.getBK12_PCT_PROMT() != null){
						if(baseComercial.getBK12_PCT_PROMT() >= 0.0 && baseComercial.getBK12_PCT_PROMT() <= 0.57){
							cveTab = 1L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.58 && baseComercial.getBK12_PCT_PROMT() <= 0.76){
							cveTab = 2L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.77 && baseComercial.getBK12_PCT_PROMT() <= 0.91){
							cveTab = 3L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.92 && baseComercial.getBK12_PCT_PROMT() <= 0.97){
							cveTab = 4L;
						} else if (baseComercial.getBK12_PCT_PROMT() >= 0.98 && baseComercial.getBK12_PCT_PROMT() <= 0.99){
							cveTab = 5L;
						} else if (baseComercial.getBK12_PCT_PROMT() == 1.00){
							cveTab = 6L;
						} 						
					}else {
						cveTab = 7L;
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(5L, 6L, cveTab);
					eprcComercialPi.setMayorCol1(valor.shortValue());
					puntajeCuantitativo += valor;
					
					//NBK12_PCT_PROMT
					if(baseComercial.getNBK12_PCT_PROMT() != null){
						if(baseComercial.getNBK12_PCT_PROMT() >= 0.0 && baseComercial.getNBK12_PCT_PROMT() <= 0.81){
							cveTab = 1L;
						} else if (baseComercial.getNBK12_PCT_PROMT() >= 0.82 && baseComercial.getNBK12_PCT_PROMT() <= 0.99){
							cveTab = 2L;
						} else if (baseComercial.getNBK12_PCT_PROMT() == 1.00){
							cveTab = 3L;
						}						
					} else {
						cveTab = 4L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(5L, 7L, cveTab);
					eprcComercialPi.setMayorCol2(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					//Max Recibos Impagados en los últimos 7 periodos
					Long recibosImpagados = 0L;
					recibosImpagados = getMax(FmatfTEprcCibcoComercial.class, "recibosImpagados", "catPeriodosContables.idPeriodo in ("+idPeriodo+","+idPeriodo+" - 1,"+idPeriodo+" - 2,"+idPeriodo+" - 3,"+idPeriodo+" - 4,"+idPeriodo+" - 5,"+idPeriodo+" - 6) " +
							"and id.idOper = "+baseComercial.getIdOper());
					
					if(recibosImpagados == 0L){
						cveTab = 1L;
					} else if (recibosImpagados == 1L){
						cveTab = 2L;
					}  else if (recibosImpagados == 2L){
						cveTab = 3L;
					} else if(recibosImpagados >= 3L){
						cveTab = 4L;
					} else {
						cveTab = 5L;	
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(5L, 8L, cveTab);
					eprcComercialPi.setMayorCol3(valor.shortValue());
					puntajeCuantitativo += valor;					
					
					//Porcentaje de saldos sin días de atraso en los últimos 4 meses
					List<SqlPorcentajeSaldoSinAtrasos> porcentajeAtrasos = (List<SqlPorcentajeSaldoSinAtrasos>) tabuladorEPRCManejador.porcentajeSaldoSinAtrasosCi(baseComercial.getIdOper(), idPeriodo);
					Double num = 0.0;
					Double den = 0.0;
					//Long promedioDias = porcentajeAtrasos.getRecibosImpagados()/porcentajeAtrasos.getContratosCliente();
					for (SqlPorcentajeSaldoSinAtrasos sqlPorcentajeSaldoSinAtrasos : porcentajeAtrasos) {
						num += sqlPorcentajeSaldoSinAtrasos.getSaldoCartera();
						if(sqlPorcentajeSaldoSinAtrasos.getRecibosImpagados() == 0){
							den += sqlPorcentajeSaldoSinAtrasos.getSaldoCartera();
						}
					}
					
					Double pct = num/den;
					
					if(pct.equals(1.0)){
						cveTab = 4L;
					}else {
						cveTab = 5L;	
					}					
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(5L, 9L, cveTab);
					eprcComercialPi.setMayorCol4(valor.shortValue());
					puntajeCuantitativo += valor;
					
					//Razón de capital de trabajo a ventas
//					double rct = (baseComercial.getACTIVO_CIRCULANTE() - baseComercial.getPASIVO_CIRCULANTE())/baseComercial.getVENTAS_ANUALES();
					Double rct = 0.0;
					if(baseComercial.getACTIVO_CIRCULANTE() != null && baseComercial.getPASIVO_CIRCULANTE() != null) {
						rct = (baseComercial.getACTIVO_CIRCULANTE() - baseComercial.getPASIVO_CIRCULANTE())/baseComercial.getVENTAS_ANUALES();
					}else {
						rct = null;
					}					
					
//					if(rct <= 0.0){
//						cveTab = 1L;
//					}else if (rct > 0.0 || rct < 0.114){
//						cveTab = 2L;
//					}else if(rct >= 0.114 || rct < 0.25){
//						cveTab = 3L;
//					}else if(rct >= 0.25){
//						cveTab = 4L;
//					}else{
//						cveTab = 5L;
//					}
					
					if(rct != null) {
						if(Double.compare(rct,0.0) == 0 || Double.compare(rct,0.0) < 0){
							cveTab = 1L;
						}else if (Double.compare(rct,0.0) > 0 && Double.compare(rct,0.114) < 0){
							cveTab = 2L;
						}else if(Double.compare(rct,0.114) >= 0 && Double.compare(rct,0.25) < 0){
							cveTab = 3L;
						}else if(Double.compare(rct,0.25) > 0 || Double.compare(rct,0.25) == 0){
							cveTab = 4L;
						}else{
							cveTab = 5L;
						}
					}else {
						cveTab = 5L;
					}					
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(5L, 20L, cveTab);
					eprcComercialPi.setMayorCol15(valor.shortValue());
					puntajeCuantitativo += valor;					


					//Margen bruto de utilidad
					Double mbu = 0.0;
					//Double mbu = baseComercial.getUTILIDAD_BRUTA()/baseComercial.getVENTAS_ANUALES();
					
					if(baseComercial.getUTILIDAD_BRUTA() != null) {
						mbu = baseComercial.getUTILIDAD_BRUTA()/baseComercial.getVENTAS_ANUALES();
					}else {
						mbu = null;
					}
					
					if(mbu != null) {
						if(Double.compare(mbu,0.06) < 0){
							cveTab = 1L;
						}else if (Double.compare(mbu,0.06) >= 0 && Double.compare(mbu,0.57) < 0){
							cveTab = 2L;
						}else if(Double.compare(mbu,0.57) > 0 || Double.compare(mbu,0.57) == 0){
							cveTab = 3L;
						}else{
							cveTab = 4L;
						}						
					}else {
						cveTab = 4L;
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(5L, 21L, cveTab);
					eprcComercialPi.setMayorCol16(valor.shortValue());
					puntajeCuantitativo += valor;
										
					
					//Razón de efectivo					
					Double ref = null;
					//Double ref = (baseComercial.getEFECTIVO() + baseComercial.getINVERSIONES_A_CORTO())/baseComercial.getPASIVO_CIRCULANTE();
					
					if(baseComercial.getEFECTIVO() != null && baseComercial.getINVERSIONES_A_CORTO() != null) {
						ref = (baseComercial.getEFECTIVO() + baseComercial.getINVERSIONES_A_CORTO())/baseComercial.getPASIVO_CIRCULANTE();
					}else {
						ref = null;
					}
					
					if(ref != null) {
						if(Double.compare(ref,0.003) < 0){
							cveTab = 1L;
						}else if (Double.compare(ref,0.003) >= 0 && Double.compare(ref,0.041) < 0){
							cveTab = 2L;
						}else if(Double.compare(ref,0.041) >= 0 && Double.compare(ref,0.234) < 0){
							cveTab = 3L;
						}else if(Double.compare(ref,0.234) >= 0){
							cveTab = 4L;
						}else{
							cveTab = 5L;
						}						
					}else {
						cveTab = 5L;
					}
					
					valor = tabuladorEPRCManejador.evaluarTabulador2022(5L, 14L, cveTab);
					eprcComercialPi.setMayorCol9(valor.shortValue());
					puntajeCuantitativo += valor;
					
				}
				
//				valor = tabuladorEPRCManejador.evaluarTabuladorInf(TipoCartera.COMERCIAL.getId(), 18L, null, idTamanio==null?null:idTamanio.doubleValue());
//				eprcComercialPi.setMenorCol18(valor.shortValue());
//				puntajeCuantitativo += valor; 
//				
//				valor = tabuladorEPRCManejador.evaluarTabuladorInf(TipoCartera.COMERCIAL.getId(), 19L, null, baseComercial.getBK12_DPD_PROM());
//				eprcComercialPi.setMayorCol1(valor.shortValue());
//				puntajeCuantitativo += valor; 
//				
//				valor = tabuladorEPRCManejador.evaluarTabuladorInf(TipoCartera.COMERCIAL.getId(), 20L, null, baseComercial.getBK12_PCT_PROMT());
//				eprcComercialPi.setMayorCol2(valor.shortValue());
//				puntajeCuantitativo += valor; 
//				
//				valor = tabuladorEPRCManejador.evaluarTabuladorInf(TipoCartera.COMERCIAL.getId(), 21L, null, baseComercial.getBK_12_INST());
//				eprcComercialPi.setMayorCol3(valor.shortValue());
//				puntajeCuantitativo += valor; 
//				
//				valor = tabuladorEPRCManejador.evaluarTabuladorInf(TipoCartera.COMERCIAL.getId(), 22L, null, baseComercial.getNBK12_PCT_PROMT());
//				eprcComercialPi.setMayorCol4(valor.shortValue());
//				puntajeCuantitativo += valor; 
//				
//				valor = tabuladorEPRCManejador.evaluarTabuladorInf(TipoCartera.COMERCIAL.getId(), 23L, null, null); //Aportaciones al infonavit
//				eprcComercialPi.setMayorCol5(valor.shortValue());
//				puntajeCuantitativo += valor; 
//				
//				valor = tabuladorEPRCManejador.evaluarTabuladorInf(TipoCartera.COMERCIAL.getId(), 24L, null, null); //Dias atrasados con el infonavit
//				eprcComercialPi.setMayorCol6(valor.shortValue());
//				puntajeCuantitativo += valor; 
//				
//				valor = tabuladorEPRCManejador.evaluarTabuladorInf(TipoCartera.COMERCIAL.getId(), 25L, null, null);  //Tasa de retencion laboral
//				eprcComercialPi.setMayorCol7(valor.shortValue());
//				puntajeCuantitativo += valor; 
//				
//				
//				
//				Double rotacionActivosTotales =  null;
//				if (baseComercial.getACTIVO_TOTAL() != null && baseComercial.getACTIVO_TOTAL() != 0) {
//					rotacionActivosTotales = ventasAnualizadas / baseComercial.getACTIVO_TOTAL();
//				}
//				valor = tabuladorEPRCManejador.evaluarTabuladorInf(TipoCartera.COMERCIAL.getId(), 26L, null, rotacionActivosTotales);
//				eprcComercialPi.setMayorCol8(valor.shortValue());
//				puntajeCuantitativo += valor; 
//				
//				
//				Double rotacionCapitalTrabajo =  null;
//				if (baseComercial.getACTIVO_CIRCULANTE() != null && baseComercial.getPASIVO_CIRCULANTE() != null ) {
//					rotacionCapitalTrabajo = ventasAnualizadas / (baseComercial.getACTIVO_CIRCULANTE() - baseComercial.getPASIVO_CIRCULANTE());
//				}
//				valor = tabuladorEPRCManejador.evaluarTabuladorInf(TipoCartera.COMERCIAL.getId(), 27L, null, rotacionCapitalTrabajo);
//				eprcComercialPi.setMayorCol9(valor.shortValue());
//				puntajeCuantitativo += valor; 
//				
//				
//				Double rendimientoSobreCapital =  null;
//				if (baseComercial.getCAPITAL_CONTABLE() != null && baseComercial.getUTILIDAD_NETA() != null ) {
//					rendimientoSobreCapital = baseComercial.getUTILIDAD_NETA() / baseComercial.getCAPITAL_CONTABLE();
//				}
//				valor = tabuladorEPRCManejador.evaluarTabuladorInf(TipoCartera.COMERCIAL.getId(), 28L, null, rendimientoSobreCapital);
//				eprcComercialPi.setMayorCol10(valor.shortValue());
//				puntajeCuantitativo += valor; 
				
			}
			
			eprcComercialPi.setPuntajeCuantitativo(puntajeCuantitativo.longValue());
			return puntajeCuantitativo;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","calcular Puntaje Cuantitativo");
		}
			
	}
	
	/**
	 * 
	 * @param idTamanio
	 * @param baseComercial
	 * @return
	 * @throws FinanMadridException
	 */
	public int calcularPuntajeCualitativoCi(final Integer idTamanio, final SqlEPRCBaseComercial baseComercial, final FmatfTEprcCibcoComercialPi eprcComercialPi) throws FinanMadridException {
		log.debug("Calculando puntaje cualitativo...");
		try {
			Integer puntajeCualitativo = 0;
			Long valor = 0L;
			
			if (!Integer.valueOf(1).equals(idTamanio)) {
				

				// Estabilidad Económica
				if(baseComercial.getESTAB_ECONOMICA().equals(1L)){
					valor = 124L;
				}else if(baseComercial.getESTAB_ECONOMICA().equals(2L)){
					valor = 120L;
				}else{
					valor = 121L;
				}
				//valor += tabuladorEPRCManejador.evaluarTabuladorInf(TipoCartera.COMERCIAL.getId(), 29L, null, baseComercial.getESTAB_ECONOMICA()==null?null:baseComercial.getESTAB_ECONOMICA().doubleValue());
				//eprcComercialPi.setMayorCol11(valor.shortValue());
				puntajeCualitativo +=  valor.intValue();
				

				// Intensidad y caracterísitca de la competencia
				//Long clave = baseComercial.getCARACT_COMPETEN();
				
				if (baseComercial.getCARACT_COMPETEN().equals(1L)) {
					valor = 118L; 
				}else if (baseComercial.getCARACT_COMPETEN().equals(2L)) {
					valor = 125L; 
				}else if (baseComercial.getCARACT_COMPETEN().equals(3L)) {
					valor = 131L; 
				}else {
					valor = 123L; 
				}
				//valor = (Long) findUniqueByProperty(UniqueOperation.sum("valorEprcComercial"), "clave", clave, FmatfTCatCaractCompetencia.class);
				//eprcComercialPi.setMayorCol12(valor.shortValue());
				puntajeCualitativo +=  valor.intValue();
				

/*				// Campo 31
				clave = baseComercial.getCONCENTR_PROVEEDOR();
				if (clave == null) {
					clave = 4L; //SIN INFORMACION
				}
				valor = (Long) findUniqueByProperty(UniqueOperation.sum("valorEprcComercial"), "clave",clave, FmatfTCatConcentrProveedor.class);
				//eprcComercialPi.setMayorCol13(valor.shortValue());
				puntajeCualitativo +=  valor.intValue();
*/

				// Clientes
				//clave = baseComercial.getCONCENTR_CLIENTES();
				if (baseComercial.getCONCENTR_CLIENTES().equals(1L)) {
					valor = 141L; 
				}else if (baseComercial.getCONCENTR_CLIENTES().equals(2L)) {
					valor = 123L; 
				}else if (baseComercial.getCONCENTR_CLIENTES().equals(3L)) {
					valor = 97L; 
				}else {
					valor = 100L; 
				}
				//valor = (Long) findUniqueByProperty(UniqueOperation.sum("valorEprcComercial"), "clave", clave, FmatfTCatConcentrClientes.class);
				//eprcComercialPi.setMayorCol14(valor.shortValue());
				puntajeCualitativo +=  valor.intValue();
							

				// Estados Financieros Auditados
				//clave = baseComercial.getAUDITADOS();
				if (baseComercial.getFINANCIEROS_AUDITADOS().equals(1L)) {
					valor = 124L; 
				}else if (baseComercial.getFINANCIEROS_AUDITADOS().equals(2L)) {
					valor = 130L; 
				}else {
					valor = 118L; 
				}
				//valor = (Long) findUniqueByProperty(UniqueOperation.sum("valorEprcComercial"), "clave", clave, EeffAuditados.class);
				//eprcComercialPi.setMayorCol15(valor.shortValue());
				puntajeCualitativo +=  valor.intValue();
				

/*				// Campo 34
				clave = baseComercial.getAGENCIAS_CALIF();
				if (clave == null) {
					clave = 3L; //NO TIENE CALIFICACIONES
				}
				valor = (Long) findUniqueByProperty(UniqueOperation.sum("valorEprcComercial"), "clave", clave, FmatfTCatAgenciasCalific.class);
				//eprcComercialPi.setMayorCol16(valor.shortValue());
				puntajeCualitativo +=  valor.intValue();
				
				// Campo 35
				clave = baseComercial.getINDEPEND_CONSEJO_ADMN();
				if (clave == null) {
					clave = 5L; //SIN INFORMACION
				}
				valor = (Long) findUniqueByProperty(UniqueOperation.sum("valorEprcComercial"), "clave", clave, FmatfTCatIndepConsejoAdmn.class);
				//eprcComercialPi.setMayorCol17(valor.shortValue());
				puntajeCualitativo +=  valor.intValue();
*/
				
				// Estructura Organizacional
				//clave = baseComercial.getESTRUCTURA_ORGA();
				if (baseComercial.getESTRUCTURA_ORGA().equals(1L)) {
					valor = 128L; 
				}else if (baseComercial.getESTRUCTURA_ORGA().equals(2L)) {
					valor = 106L; 
				}else if (baseComercial.getESTRUCTURA_ORGA().equals(3L)) {
					valor = 60L; 
				}else {
					valor = 70L; 
				}
				//valor = (Long) findUniqueByProperty(UniqueOperation.sum("valorEprcComercial"), "clave", clave, FmatfTCatEstrucOrg.class);
				//eprcComercialPi.setMayorCol18(valor.shortValue());
				puntajeCualitativo +=  valor.intValue();
				

				// Composición Accionaria
				//clave = baseComercial.getCOMP_ACCIONARIA();
				if (baseComercial.getCOMP_ACCIONARIA().equals(1L)) {
					valor = 123L; 
				}else if (baseComercial.getCOMP_ACCIONARIA().equals(2L)) {
					valor = 131L; 
				}else if (baseComercial.getCOMP_ACCIONARIA().equals(3L)) {
					valor = 147L; 
				}else {
					valor = 127L; 
				}
				//valor = (Long) findUniqueByProperty(UniqueOperation.sum("valorEprcComercial"), "clave", clave, FmatfTCatCompAccionaria.class);
				//eprcComercialPi.setMayorCol19(valor.shortValue());
				puntajeCualitativo +=  valor.intValue();
				
/*				
				Double liquidezOperativa = null;
				if ((baseComercial.getPASIVO_CIRCULANTE() != null && Math.round(baseComercial.getPASIVO_CIRCULANTE()) > 0) && (baseComercial.getACTIVO_CIRCULANTE() != null && Math.round(baseComercial.getACTIVO_CIRCULANTE()) > 0)) {
					liquidezOperativa = baseComercial.getACTIVO_CIRCULANTE() / baseComercial.getPASIVO_CIRCULANTE();
				}
				valor = ((Integer) tabuladorEPRCManejador.evaluarTabuladorInf(TipoCartera.COMERCIAL.getId(), 38L, null, liquidezOperativa)).longValue();
				//eprcComercialPi.setMayorCol20(valor.shortValue());
				puntajeCualitativo +=  valor.intValue();
				
				Double gastoFinancieros = null;
				if (baseComercial.getUTILIDAD_OPERATIVA() != null && baseComercial.getGASTOS_FINANCIEROS() != null) {
					gastoFinancieros = baseComercial.getUTILIDAD_OPERATIVA() / baseComercial.getGASTOS_FINANCIEROS();
				}
				
				valor = ((Integer) tabuladorEPRCManejador.evaluarTabuladorInf(TipoCartera.COMERCIAL.getId(), 39L, null, gastoFinancieros)).longValue();
				//eprcComercialPi.setMayorCol21(valor.shortValue());
				puntajeCualitativo +=  valor.intValue();
*/
			
			}
			
			eprcComercialPi.setPuntajeCualitativo(puntajeCualitativo.longValue());
			return puntajeCualitativo;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","calcular Puntaje Cualitativo");
		}
	}	
	
	/**
	 *  Tipo Garantia - No Financiera
	 *  SubTipo Garantia - Bienes Muebles
	 * @return
	 * @throws FinanMadridException
	 */
	private FmatfTEprcCibcoComercialSp calcularSPCi(Double carteraTotal, Double valorFactura, Long impagados) throws FinanMadridException {
		log.debug("Calculando Severidad de la Perdida...");
		//TODO Validar cuando tenga de 18 recibos impagados para arriba
		try {
			Double montoCubierto = 0.0;
			
			Double minimoCobertura = 0.3;
			Double nivelPaReconSobreCob = 1.4;
			
			Double cobertura = valorFactura/carteraTotal;
			
			if (cobertura > minimoCobertura) {
				montoCubierto = valorFactura/nivelPaReconSobreCob;
				if (montoCubierto > carteraTotal) {
					montoCubierto = carteraTotal;
				}
			}
			
			Double montoExpuesto = carteraTotal - montoCubierto;
			Double recuperacion = 0.0;
			
			//if(impagados >= 18){
			//	recuperacion = montoCubierto * (1 - 1)  + (montoExpuesto * (1 - 1));
			//}else{
			recuperacion = montoCubierto * (1 - SP_CUBIERTO)  + (montoExpuesto * (1 - SP_EXPUESTO));
			//}
			
			
			Double spAjustada = 0.0;
			if (carteraTotal > 0){
				spAjustada = 1 - (recuperacion/carteraTotal);
			}
			
			Double spInicial = 0.45;
			if(impagados >= 4 && impagados <= 7){
				spInicial = 0.45;
			}else if(impagados > 7 && impagados <= 10){
				spInicial = 0.55;
			}else if(impagados > 10 && impagados <= 13){
				spInicial = 0.62;
			}else if(impagados > 13 && impagados <= 16){
				spInicial = 0.66;
			}else if(impagados > 16 && impagados <= 19){
				spInicial = 0.72;
			}else if(impagados > 19 && impagados <= 22){
				spInicial = 0.75;
			}else if(impagados > 22 && impagados <= 25){
				spInicial = 0.78;
			}else if(impagados > 25 && impagados <= 28){
				spInicial = 0.81;
			}else if(impagados > 28 && impagados <= 31){
				spInicial = 0.88;
			}else if(impagados > 31 && impagados <= 34){
				spInicial = 0.91;
			}else if(impagados > 34 && impagados <= 37){
				spInicial = 0.94;
			}else if(impagados > 37 && impagados <= 40){
				spInicial = 0.96;
			}else if(impagados > 40){
				spInicial = 1.0;
			} 
			
			Double sp = spAjustada;
			if (spAjustada > spInicial) {
				sp = spInicial;
			}
			  
			FmatfTEprcCibcoComercialSp eprcComercialSp = new FmatfTEprcCibcoComercialSp();
			eprcComercialSp.setEi(carteraTotal);
			eprcComercialSp.setMontoCubierto(montoCubierto);
			eprcComercialSp.setMontoExpuesto(montoExpuesto);
			eprcComercialSp.setCobertura(cobertura);
			
			if(impagados >= 18){
				eprcComercialSp.setSpInicial(1.0);
				eprcComercialSp.setSpCubierta(1.0);
				eprcComercialSp.setSpExpuesta(1.0);			
				eprcComercialSp.setSpAjustada(1.0);
				eprcComercialSp.setSp(1.0);
			}else{
				eprcComercialSp.setSpInicial(spInicial);
				eprcComercialSp.setSpCubierta(SP_CUBIERTO);
				eprcComercialSp.setSpExpuesta(SP_EXPUESTO);			
				eprcComercialSp.setSpAjustada(spAjustada);
				eprcComercialSp.setSp(sp);
			}
			
			//eprcComercialSp.setSpInicial(spInicial);
			//eprcComercialSp.setSpCubierta(SP_CUBIERTO);
			//eprcComercialSp.setSpExpuesta(SP_EXPUESTO);			
			//eprcComercialSp.setSpAjustada(spAjustada);
			//eprcComercialSp.setSp(sp);
			eprcComercialSp.setRecuperacion(recuperacion);
			eprcComercialSp.setCobertura(cobertura);
			eprcComercialSp.setFmatfTCoberturaGarantia(new FmatfTCoberturaGarantia(10L));			
			
			return eprcComercialSp;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","calcular Probabilidad de Incumplimiento");
		}
	}
	
	public void setTabuladorEPRCManejador(TabuladorEPRCService tabuladorEPRCManejador) {
		this.tabuladorEPRCManejador = tabuladorEPRCManejador;
	}

}

