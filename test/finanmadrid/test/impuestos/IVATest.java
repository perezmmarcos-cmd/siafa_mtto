package finanmadrid.test.impuestos;

import java.util.Date;

import org.junit.Test;
import org.springframework.test.AbstractDependencyInjectionSpringContextTests;

import finanmadrid.comun.dominio.contabilidad.ImpuestosService;


/**
 * Genracion de detalle de tabla de amortizacion 
 * 
 * 
 * @author AMARROQUIN
 *
 */
public class IVATest extends AbstractDependencyInjectionSpringContextTests {
	
	private ImpuestosService impuestosManejador = (ImpuestosService) getApplicationContext().getBean("impuestosManejador");
	
	@Test
	public void testGuardarTabla2()  {
		try {
			Long idOper = 28303L;
			impuestosManejador.obtenerIvaAcreditable(idOper, new Date());
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	

	@Override
	protected String[] getConfigLocations() {
		return new String[] { "/finanmadrid/test/impuestos/applicationContext-test-impuestos.xml","/applicationContext-logger.xml","/applicationContext-business.xml", "/applicationContext-db.xml" };
	}
}

