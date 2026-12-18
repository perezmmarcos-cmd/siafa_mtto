package finanmadrid.test.cierre;

import org.junit.Test;
import org.springframework.test.AbstractDependencyInjectionSpringContextTests;

import finanmadrid.dominio.procesos.cierre.ProcesoCierreDiaSeisService;

/**
 * Prueba unitaria del proceceso de cierre dia seis
 * 
 * @author amarroqu
 *
 */
public class testProcesoDiaSeis extends AbstractDependencyInjectionSpringContextTests{
	
	private ProcesoCierreDiaSeisService procesoCierreDiaSeisManejador = (ProcesoCierreDiaSeisService) getApplicationContext().getBean("procesoCierreDiaSeisManejador");

	@Test
	public void testTraspaso(){
		try {
			procesoCierreDiaSeisManejador.ejecutarProcesoDiaSeis();
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	@Override
	protected String[] getConfigLocations() {
		return new String[] {
				"/applicationContext-business-test.xml",
//				"/procesos/applicationContext-business-procesos.xml",
				"/applicationContext-business.xml",
				"/applicationContext-db.xml" };
	}

}
