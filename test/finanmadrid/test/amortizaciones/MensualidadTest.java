package finanmadrid.test.amortizaciones;

import java.util.Date;
import java.util.Map;

import org.junit.Test;
import org.springframework.test.AbstractDependencyInjectionSpringContextTests;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.amortizador.AmortizacionService;
import finanmadrid.dominio.amortizador.ConsultasAmortizacionesService;
import finanmadrid.dominio.amortizador.MensualidadService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;

/**
 * 
 * 
 * 
 * @author amarroqu
 * 
 */
public class MensualidadTest extends AbstractDependencyInjectionSpringContextTests {

	private MensualidadService mensualidadManejador = (MensualidadService) getApplicationContext().getBean("mensualidadManejador");
	private AmortizacionService amortizacionManejador = (AmortizacionService) getApplicationContext().getBean("amortizacionManejador");
	private ConsultasAmortizacionesService consultasAmortizacionesManejador = (ConsultasAmortizacionesService) getApplicationContext().getBean("consultasAmortizacionesManejador");
	
	@Test
	public void testCalcularMensualidad() throws FinanMadridException, ValidationException{
		
		Double tasaBaseInteres = 0.119;
		Double tasaIva = 0.16;
		Double importeFinanciado = 134891.4;
		Long plazo = 25L;
		Double varianza = 0.0;
		//ARREGLAR_PARAMETRO
		Double mensualidad = mensualidadManejador.calcularMensualidad(importeFinanciado, plazo, tasaBaseInteres, tasaIva, varianza,0L,0.0);
		
		System.out.println("Mensualidad: "+mensualidad);
		
	}
	
	@Test
	public void testCalcularPlazo() throws FinanMadridException {
		
		Double tasaBaseInteres = 0.119;
		Double tasaIva = 0.16;
		Double importeFinanciado = 185263.30;
		Double varianza = 0.0;
		Double mensualidad = 4292.00;
		Long plazo = mensualidadManejador.calcularPlazo(tasaBaseInteres, tasaIva, mensualidad, importeFinanciado, varianza);
		
		System.out.println("Plazo: "+plazo);
	}

	

	@Test
	public void testCalcularVarianza() throws FinanMadridException {
		
		Long idOper = 25208L;
		Double tasaBaseInteres = 0.14;
		Double tasaIva = 0.16;
//		Double importeFinanciado = 154352.06;
		Long plazo = 60L;
		Double varianza = 0.0;
		Date primerExigible = Parser.mkDate("01/01/2016");
		
		Map<Date,Double> extraordinariosMap = consultasAmortizacionesManejador.obtenerPagosExtraordinadios(idOper, null);
		varianza = mensualidadManejador.calcularVarianza(primerExigible, plazo, tasaBaseInteres, tasaIva, extraordinariosMap);
		
		System.out.println("varianza: "+varianza);
		
	}
	
	
	
	
	@Override
	protected String[] getConfigLocations(){
		return new String[] { "/applicationContext-business-test.xml","/applicationContext-logger.xml","/applicationContext-business.xml","/applicationContext-db.xml" };
	}

}
