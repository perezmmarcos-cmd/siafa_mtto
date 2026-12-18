package finanmadrid.test;

import org.junit.Test;
import org.springframework.test.AbstractDependencyInjectionSpringContextTests;

//import finanmadrid.dominio.SiafaService;
import finanmadrid.dominio.SiafaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.servicios.FilterService;
//import finanmadrid.persistencia.pojo.DatosPerNiveles;

public class SingletonTest extends AbstractDependencyInjectionSpringContextTests {
	private FilterService filterService = (FilterService) getApplicationContext().getBean("filterService");
	private SiafaService siafaManejador = (SiafaService) getApplicationContext().getBean("siafaManejador");
	
	private String valor;
		
	
	@Test
	public void testSingleton() throws FinanMadridException {
		try {
//			valor = SingleCatParametros.getInstance().getPerfilesCobranza();
	
			System.out.println("Constante: " + valor);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	@Test
	public void testSingleton2() throws FinanMadridException {
		try {
//			valor = SingleCatParametros.getInstance().getPerfilesCobranza();
			
			System.out.println("Constante: " + valor);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	protected String[] getConfigLocations() {
		return new String[] { "/applicationContext-business.xml", "/applicationContext-db.xml" };
	}
}
