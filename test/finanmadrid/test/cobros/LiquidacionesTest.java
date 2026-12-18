package finanmadrid.test.cobros;

import java.util.Date;

import org.junit.Test;
import org.springframework.test.AbstractDependencyInjectionSpringContextTests;
import org.springframework.util.Assert;

import finanmadrid.dominio.SiafaService;
import finanmadrid.dominio.cobros.Liquidacion2Service;
import finanmadrid.dominio.cobros.LiquidacionService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Operaciones;

/**
 * 
 * @author amarroqu
 * 
 */
public class LiquidacionesTest extends AbstractDependencyInjectionSpringContextTests {

	private LiquidacionService liquidacionManejador = (LiquidacionService) getApplicationContext().getBean("liquidacionManejador");
	private Liquidacion2Service liquidacion2Manejador = (Liquidacion2Service) getApplicationContext().getBean("liquidacion2Manejador");
	private SiafaService siafaManejador = (SiafaService) getApplicationContext().getBean("siafaManejador");

	

	
	@Test
	public void testLiquidacionFilter() throws FinanMadridException {
		
		Long idOper = 22021L;
		Date fechaLiquidacion = new Date();
		
		Operaciones operacion = (Operaciones) siafaManejador.findById(idOper, Operaciones.class);
		Double montoLiquidacion1 = liquidacionManejador.calculaLiquidacion(operacion, fechaLiquidacion);
		
		Double montoLiquidacion2 = liquidacion2Manejador.calculaLiquidacion(idOper, fechaLiquidacion);
		
		System.out.println("Metodo 1: "+montoLiquidacion1);
		System.out.println("Metodo 2: "+montoLiquidacion2);
		Assert.isTrue(montoLiquidacion1 == montoLiquidacion2);
		
	}
	
	
	
	

	@Override
	protected String[] getConfigLocations(){
		return new String[] { "/finanmadrid/test/amortizaciones/applicationContext-test-tablas.xml","/cobranza/applicationContext-business-amortizacion.xml","/finanmadrid/test/cobros/applicationContext-test-cobros.xml","/applicationContext-logger.xml", "/applicationContext-business.xml", "/applicationContext-db.xml" };
	}

}
