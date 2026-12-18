package finanmadrid.test.seguros;

import org.junit.Test;
import org.springframework.test.AbstractDependencyInjectionSpringContextTests;

import finanmadrid.dominio.seguros.SegurosService;

/**
 * 
 * @author amarroqu
 * 
 */
public class PolizaSegurosTest extends AbstractDependencyInjectionSpringContextTests {

	private SegurosService segurosManejador = (SegurosService) getApplicationContext().getBean("segurosManejador");
	
	@Test
	public void testConsultarXSolicitud() {
		try {
			
			//segurosManejador.guardarEnCotizacionSeguro(86147L);			
			segurosManejador.guardarPolizasSeguros(26433L);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	
	
	

	@Override
	protected String[] getConfigLocations() {
		return new String[] { "/applicationContext-business-test.xml","/applicationContext-logger.xml", "/applicationContext-business.xml", "/applicationContext-db.xml" };
	 
	}

}
