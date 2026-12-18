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
public class TAIncrementosTest extends AbstractDependencyInjectionSpringContextTests {

	private AmortizacionService amortizacionManejador = (AmortizacionService) getApplicationContext().getBean("amortizacionManejador");
	private MensualidadService mensualidadManejador = (MensualidadService) getApplicationContext().getBean("mensualidadManejador");
	private ConsultasAmortizacionesService consultasAmortizacionesManejador = (ConsultasAmortizacionesService) getApplicationContext().getBean("consultasAmortizacionesManejador");
	
	
	public void testTAIncrementosConExtraordinarios_2()  {
		try {
			Long idOper = 22086L;
			Long numeroRecibo = 1L;
			Date fechaInicio = Parser.mkDate("01/06/2016", "dd/MM/yyyy");		
			Double tasaBaseInteres = 0.119;
			Double tasaIva = 0.16;
			Long plazo = 40L;
			Double importeFinanciado = 172090.70;
			Double incremento = 15133.09;
			
			generarTablaConExtraordinarios(idOper, numeroRecibo, fechaInicio, tasaBaseInteres, tasaIva, plazo, importeFinanciado+incremento);
			
		} catch (Exception e) {
			
			e.printStackTrace();
		}
	}
	
	public void testTAIncrementosConExtraordinarios_3()  {
		try {
			Long idOper = 22089L;
			Long numeroRecibo = 1L;
			Date fechaInicio = Parser.mkDate("01/06/2016", "dd/MM/yyyy");		
			Double tasaBaseInteres = 0.119;
			Double tasaIva = 0.16;
			Long plazo = 28L;
			Double importeFinanciado = 142760.81;
			Double incremento = 9121.9558;
			
			generarTablaConExtraordinarios(idOper, numeroRecibo, fechaInicio, tasaBaseInteres, tasaIva, plazo, importeFinanciado+incremento);
			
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
