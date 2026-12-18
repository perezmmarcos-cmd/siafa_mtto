package finanmadrid.dominio.cobros;

import java.math.BigDecimal;
import java.util.Calendar;
import java.util.Date;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.amortizador.AmortizadorManejador;
import finanmadrid.dominio.operaciones.OperacionesManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.ext.dao.AmortizacionesExtDAO;
import finanmadrid.persistencia.ext.dao.VwProsVehiculoCotizacionExtDAO;
import finanmadrid.persistencia.ext.dao.VwRecibosPendientesExtDAO;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.AmortizacionesId;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * @author AMARROQUIN 
 * @version 20141112 - Reingenieria
 * 
 * @deprecated Usar Liquidacion2Manejador
 */
public class LiquidacionManejador extends SiafaManejador implements LiquidacionService {
	private static Log log = LogFactory.getLog(LiquidacionManejador.class);
	
	private FilterService filterService;
	
	private transient final VwProsVehiculoCotizacionExtDAO vwProsVehDAO = new VwProsVehiculoCotizacionExtDAO();
	private transient final VwRecibosPendientesExtDAO vwRecPendExtDAO = new VwRecibosPendientesExtDAO();

	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobros.LiquidacionService#calculaLiquidacion(finanmadrid.persistencia.pojo.Operaciones, java.util.Date)
	 */
	@Override
	public double calculaLiquidacion(Operaciones operacion, Date fechaLiquidacion) throws FinanMadridException {
		log.debug("Calculando importe para liquidación anticipada...");
		try {
			
			VwProsVehiculoCotizacion carCot = vwProsVehDAO.findByPOper(operacion.getProspectoOperaciones().getIdProsOper());
			
			if (carCot == null) {
				return 0;
			}
			
			double insoluto = obtenIsoluto(operacion,true);
			//double insoluto2 = obtenIsoluto(operacion);
			double interes = calcularInteres(carCot.getCotizaciones().getCondicionesTarifa().getTasaBase(), insoluto,fechaLiquidacion);
			double iva = OperacionesManejador.getIva(operacion.getIdOper(),null,null,null);
			double impagados = obtenImpagados(operacion.getIdOper(), fechaLiquidacion);
			double result = insoluto + (interes * (1+iva))+impagados;

//			System.out.println("impagados: "+impagados);
//			System.out.println("insoluto: "+insoluto);
//			System.out.println("interes: "+interes);
//			System.out.println("iva: "+(interes * iva));
//			System.out.println("Resultado: "+result);
			
			return Parser.redondear(result, 2);
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "al calcular monto para liquidacion anticipada.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobros.LiquidacionService#obtenImpagados(java.lang.Long, java.util.Date)
	 */
	@Override
	public double obtenImpagados(Long idOper, Date at)  throws FinanMadridException {
		log.debug("Consultando importe impagado...");
		try {
			return vwRecPendExtDAO.saldoByOper(idOper, at);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "al consultar importe impagado.");
		}
	}
	
	@Override
	public double obtenIsoluto(Operaciones oper) throws FinanMadridException {
		log.debug("Consultando saldo insoluto...");
		try {
			AmortizadorManejador handler = new AmortizadorManejador();
			Amortizaciones pass = handler.initRedex(null, oper);
			if(pass == null)
				return 0;
			return pass.getInsoluto();
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "al consultar saldo insoluto.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobros.LiquidacionService#obtenIsoluto(finanmadrid.persistencia.pojo.Operaciones, boolean)
	 */
	@Override
	public double obtenIsoluto(Operaciones oper, boolean paraCalculo) throws FinanMadridException {
		log.debug("Consultando saldo insoluto...");
		try {
			AmortizacionesExtDAO amortizacionesExtDAO = new AmortizacionesExtDAO();

//			BigDecimal numeroReciboPeriodoCurso = amortizacionesExtDAO.buscaReciboPeriodoEnCurso(oper.getIdOper());
			BigDecimal numeroReciboPeriodoCurso = amortizacionesExtDAO.buscaReciboNoDevengado(oper.getIdOper());
			

			AmortizacionesId id = new AmortizacionesId();
			id.setOperaciones(oper);

			// Para el calculo: Cuando no exista un recibo del periodo en curso el
			// valor del insoluto es = a cero
			if (numeroReciboPeriodoCurso == null && paraCalculo) {
				return 0;
			}
			
			// Para la pantalla de pre-calculo: Cuando no exista un recibo del periodo en curso el valor
			// del insoluto es tomado de la tabla de Amortizaciones del primer recibo impagado.
			else if (numeroReciboPeriodoCurso == null && !paraCalculo) {
				AmortizadorManejador handler = new AmortizadorManejador();
				Amortizaciones pass = handler.initRedex(null, oper);
				return pass.getInsoluto();
			}
			// Para el calculo y pantalla de pre-calculo cuando exista un recibo en
			// el periodo en curso
			else {
				id.setNumeroRecibo(numeroReciboPeriodoCurso.longValue());
			}
			Amortizaciones pass = amortizacionesExtDAO.findById(id);

			if (pass == null)
				return 0;
			return pass.getInsoluto();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "al consultar saldo insoluto.");
		}

	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobros.LiquidacionService#calcularInteres(double, double, java.util.Date)
	 */
	@Override
	public double calcularInteres(double tasa, double saldo, Date fechaLiquidacion) throws FinanMadridException {
		log.debug("Calculando importe de interes...");
		try {
			if(fechaLiquidacion == null) {
				fechaLiquidacion = new Date();
			}
			Calendar cal = Calendar.getInstance();
			cal.setTime(fechaLiquidacion);
			int dias = cal.get(Calendar.DAY_OF_MONTH);	
			return AmortizadorManejador.dailyRate(tasa/100,saldo) * dias; 
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "al calcular importe de interes.");
		}
	}

	
//	public void amorEnd(Amortizaciones amor, Date fechaLiquidacion) throws FinanMadridException {
//		log.debug("Generando recibo para liquidacion anticipada...");
//		try {
//			if(amor != null) {
//				VwProsVehiculoCotizacion carCot = vwProsVehDAO.findByPOper(amor.getId().getOperaciones().getProspectoOperaciones().getIdProsOper());
//				amor.setAmortizacion(Parser.redondear(amor.getInsoluto()));
//				amor.setExtra(0.0);
//				amor.setInteres(Parser.redondear(calcularInteres(carCot.getCotizaciones().getCondicionesTarifa().getTasaBase(), amor.getInsoluto(),fechaLiquidacion)));
//				amor.setIva(Parser.redondear(amor.getInteres() * OperacionesManejador.getIva(amor.getId().getOperaciones().getIdOper(),null,null,null)));
//			}
//		} catch (Exception e) {
//			throw new FinanMadridException(e, "error.general", "al generar recibo para liquidacion anticipada.");
//		}
//	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
}
