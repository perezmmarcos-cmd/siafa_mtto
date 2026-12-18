package finanmadrid.test.cierre;

import org.junit.Test;
import org.springframework.test.AbstractDependencyInjectionSpringContextTests;

import finanmadrid.dominio.procesos.cierre.ProcesoCierreDiaSeisService;
import finanmadrid.dominio.procesos.cierre.TraspasosACarteraVencidaService;

/**
 * Prueba unitaria de los procesos de Cierre
 * 
 * @author amarroqu
 *
 */
public class testProcesosCierre extends AbstractDependencyInjectionSpringContextTests {
	
	private ProcesoCierreDiaSeisService procesoCierreDiaSeisManejador = (ProcesoCierreDiaSeisService) getApplicationContext().getBean("procesoCierreDiaSeisManejador");
	private TraspasosACarteraVencidaService procesoDiaUnoManejador = (TraspasosACarteraVencidaService) getApplicationContext().getBean("procesoCierreDiaUnoManejador");
	
//	@Test
//	public void testProcesoDiaSeis(){
//		try {
//			procesoCierreDiaSeisManejador.ejecutarProcesoDiaSeis();
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}
	
	@Test
	public void testProcesoDiaUno(){
		try {
			procesoDiaUnoManejador.ejecutarProcesoCierreDiaUno();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	@Override
	protected String[] getConfigLocations() {
		return new String[] {
				"/applicationContext-business-test.xml",
				"/contabilidad/applicationContext-business-contabilidad.xml",
				"/applicationContext-business.xml",
				"/applicationContext-db.xml" };
	}

}
