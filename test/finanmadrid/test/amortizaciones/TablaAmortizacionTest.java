package finanmadrid.test.amortizaciones;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.junit.Test;
import org.springframework.test.AbstractDependencyInjectionSpringContextTests;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.SiafaService;
import finanmadrid.dominio.amortizador.AmortizacionService;
import finanmadrid.dominio.amortizador.ConsultasAmortizacionesService;
import finanmadrid.dominio.amortizador.IncrementosService;
import finanmadrid.dominio.amortizador.MensualidadService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.SqlDatosTablaAmortizacion;
import hildebrando.framework.util.FechaUtil;


/**
 * Costo Anual Total Mensual
 * 
 * 
 * @author AMARROQUIN
 *
 */
public class TablaAmortizacionTest extends AbstractDependencyInjectionSpringContextTests {

//	private Cat2015Service cat2015Manejador = (Cat2015Service) getApplicationContext().getBean("catsManejador");
	private SiafaService siafaManejador = (SiafaService) getApplicationContext().getBean("siafaManejador");
	private AmortizacionService amortizacionManejador = (AmortizacionService) getApplicationContext().getBean("amortizacionManejador");
	private MensualidadService mensualidadManejador = (MensualidadService) getApplicationContext().getBean("mensualidadManejador");
	private ConsultasAmortizacionesService consultasAmortizacionesManejador = (ConsultasAmortizacionesService) getApplicationContext().getBean("consultasAmortizacionesManejador");
	private IncrementosService incrementosManejador = (IncrementosService) getApplicationContext().getBean("incrementosManejador");
	
	
	
	public void testGenerarTablaOrdinaria()  {
		try {
			Long idOper = 27472L;
			Long numeroRecibo = 1L;
			Date fechaInicio = Parser.mkDate("28/11/2016", "dd/mm/yyyy");		
			Double tasaBaseInteres = 0.129;
			Double tasaIva = 0.16;
			Long plazo = 54L;
			Double importeFinanciado = 78478.86;
//			Double varianza = 0.0;
			
			Map<Date,Double> extraordinariosMap = consultasAmortizacionesManejador.obtenerPagosExtraordinadios(idOper, fechaInicio);
			Double varianza = mensualidadManejador.calcularVarianza(fechaInicio, plazo, tasaBaseInteres, tasaIva, extraordinariosMap);
			Double mensualidad = mensualidadManejador.calcularMensualidad(importeFinanciado, plazo, tasaBaseInteres, tasaIva, varianza,0L,0.0);
			List<Amortizaciones> recibosList = amortizacionManejador.generarTablaAmortizacion(idOper, numeroRecibo, fechaInicio, importeFinanciado, mensualidad);			    
			    for (Amortizaciones recibo : recibosList) {
			    	System.out.println(recibo.getNumeroRecibo() 
							+ "\t" + recibo.getInsoluto()
							+ "\t" + FechaUtil.getFechaFormateada(recibo.getFechaInicio(), "dd/MM/yyyy") 
							+ "\t" + FechaUtil.getFechaFormateada(recibo.getFechaFin(), "dd/MM/yyyy") 
							+ "\t" + recibo.getAmortizacion()
							+ "\t" + recibo.getExtra()
							+ "\t" + recibo.getInteres()
							+ "\t" + recibo.getIva());	
			}
		
		} catch (Exception e) {
			
			e.printStackTrace();
		}
		
	}
	
	
	
	public Date obtenerFechaFin(Date fechaInicio) throws FinanMadridException {
		try {
			Date fechaFin = new Date();
			
			long day = FechaUtil.obtenerDia(fechaInicio);
			if (day <= 25) {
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
	
	
	@Test
	public void testIncremento() {
		try {
					
			Long idOper = 22086L;			
			Double incremento = 15133.09;
			Long idUsuario = null;
			incrementosManejador.guardarIncremento(idOper,null, 1L, incremento, new CatUsuarios(idUsuario),null);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	@SuppressWarnings("unchecked")
	public void testConsultarPlazo() {
		
//		List<Operaciones>  operacionesList = (List<Operaciones>) siafaManejador.findByProperty("fmatfTCatEstatusCartera.idEstatusCartera", EstatusCartera.VIGENTE.getId(), Operaciones.class);
		
		List<Operaciones>  operacionesList = (List<Operaciones>) siafaManejador.findByProperty("idOper", 22623L, Operaciones.class);
		
		for (Operaciones operaciones : operacionesList) {
			try {
				SqlDatosTablaAmortizacion plazoBean = consultasAmortizacionesManejador.consultarPlazoActual(operaciones.getIdOper());
				
				System.out.println(operaciones.getIdOper() +"\t"+plazoBean.getPrimerExigible()+"\t"+plazoBean.getUltimoExigible()+"\t"+plazoBean.getPlazoActual()+"\t"+plazoBean.getPlazoRemanente());
				
				
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		
		
		
		
	}
	
	
	public void testExtraerExtraordinarios()  {
		try {
			Long idOper = 26327L;
			consultasAmortizacionesManejador.obtenerPagosExtraordinadios(idOper, null);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	

	@Override
	protected String[] getConfigLocations(){
		return new String[] {"/finanmadrid/test/amortizaciones/applicationContext-test-tablas.xml","/cobranza/applicationContext-business-amortizacion.xml","/applicationContext-logger.xml","/applicationContext-business.xml", "/applicationContext-db.xml" };
	}
}
