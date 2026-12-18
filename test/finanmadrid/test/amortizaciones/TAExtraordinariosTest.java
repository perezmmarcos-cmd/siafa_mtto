package finanmadrid.test.amortizaciones;

import hildebrando.framework.util.FechaUtil;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.test.AbstractDependencyInjectionSpringContextTests;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.amortizador.AmortizacionService;
import finanmadrid.dominio.amortizador.ConsultasAmortizacionesService;
import finanmadrid.dominio.amortizador.MensualidadService;
import finanmadrid.persistencia.pojo.Amortizaciones;


/**
 * Costo Anual Total Mensual
 * 
 * 
 * @author AMARROQUIN
 *
 */
public class TAExtraordinariosTest extends AbstractDependencyInjectionSpringContextTests {

	private AmortizacionService amortizacionManejador = (AmortizacionService) getApplicationContext().getBean("amortizacionManejador");
	private MensualidadService mensualidadManejador = (MensualidadService) getApplicationContext().getBean("mensualidadManejador");
	private ConsultasAmortizacionesService consultasAmortizacionesManejador = (ConsultasAmortizacionesService) getApplicationContext().getBean("consultasAmortizacionesManejador");
	
	
	
	
	
	public void testGenerarTablaConExtraordinarios_1()  {
		try {
			Long idOper = 25208L;
			Long numeroRecibo = 1L;
			Date fechaInicio = Parser.mkDate("27/11/2015", "dd/MM/yyyy");		
			Double tasaBaseInteres = 0.14;
			Double tasaIva = 0.16;
			Long plazo = 60L;
			Double importeFinanciado = 154352.06;
			
			generarTablaConExtraordinarios(idOper, numeroRecibo, fechaInicio, tasaBaseInteres, tasaIva, plazo, importeFinanciado);
			
		} catch (Exception e) {
			
			e.printStackTrace();
		}
	}
	
	public void testGenerarTablaConExtraordinarios_2()  {
		try {
			Long idOper = 22086L;
			Long numeroRecibo = 1L;
			Date fechaInicio = Parser.mkDate("24/09/2014", "dd/MM/yyyy");		
			Double tasaBaseInteres = 0.119;
			Double tasaIva = 0.16;
			Long plazo = 60L;
			Double importeFinanciado = 232765.84;
			
			generarTablaConExtraordinarios(idOper, numeroRecibo, fechaInicio, tasaBaseInteres, tasaIva, plazo, importeFinanciado);
			
		} catch (Exception e) {
			
			e.printStackTrace();
		}
	}
	
	
	public void testGenerarTablaConExtraordinarios_3()  {
		try {
			Long idOper = 22089L;
			Long numeroRecibo = 1L;
			Date fechaInicio = Parser.mkDate("24/09/2014", "dd/MM/yyyy");		
			Double tasaBaseInteres = 0.119;
			Double tasaIva = 0.16;
			Long plazo = 48L;
			Double importeFinanciado = 227393.63;
			
			generarTablaConExtraordinarios(idOper, numeroRecibo, fechaInicio, tasaBaseInteres, tasaIva, plazo, importeFinanciado);
			
		} catch (Exception e) {
			
			e.printStackTrace();
		}
	}
	
	private void generarTablaConExtraordinarios(Long idOper, Long numeroRecibo, Date fechaInicio, Double tasaBaseInteres, Double tasaIva, Long plazo, Double importeFinanciado){
		try {
			Map<Date,Double> extraordinariosMap = consultasAmortizacionesManejador.obtenerPagosExtraordinadios(idOper, fechaInicio);
			Double varianza = mensualidadManejador.calcularVarianza(fechaInicio, plazo, tasaBaseInteres, tasaIva, extraordinariosMap);
			//ARREGLAR_PARAMETRO
			Double mensualidad = mensualidadManejador.calcularMensualidad(importeFinanciado, plazo, tasaBaseInteres, tasaIva, varianza,0L,0.0);
			
	  	    List<Amortizaciones> recibosList = amortizacionManejador.generarTablaAmortizacion(idOper, numeroRecibo, fechaInicio, mensualidad,tasaBaseInteres,tasaIva, importeFinanciado,extraordinariosMap);
	  	    
	  	    for (Amortizaciones recibo : recibosList) {
	  	    	System.out.println(recibo.getNumeroRecibo() 	  					
	  					+ "\t" + FechaUtil.getFechaFormateada(recibo.getFechaInicio(), "dd/MM/yyyy") 
	  					+ "\t" + FechaUtil.getFechaFormateada(recibo.getFechaFin(), "dd/MM/yyyy") 
	  					+ "\t" + Parser.redondear(recibo.getInsoluto(), 4)
	  					+ "\t" + Parser.redondear(recibo.getAmortizacion(), 4)
	  					+ "\t" + Parser.redondear(recibo.getExtra(), 4)
	  					+ "\t" + Parser.redondear(recibo.getInteres(), 4)
	  					+ "\t" + Parser.redondear(recibo.getIva(), 4));	
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	

	@Override
	protected String[] getConfigLocations(){
		return new String[] { "/applicationContext-business-test.xml","/applicationContext-logger.xml","/applicationContext-business.xml", "/applicationContext-db.xml" };
	}
}
