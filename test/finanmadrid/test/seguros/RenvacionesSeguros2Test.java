package finanmadrid.test.seguros;

import org.springframework.test.AbstractDependencyInjectionSpringContextTests;

import finanmadrid.dominio.SiafaService;
import finanmadrid.dominio.procesos.renovacionSeguros.RenovacionesSegurosService;

/**
 * 
 * @author amarroqu
 * 
 */
public class RenvacionesSeguros2Test extends AbstractDependencyInjectionSpringContextTests {

	private RenovacionesSegurosService renovacionesSegurosManejador = (RenovacionesSegurosService) getApplicationContext().getBean("renovacionesSegurosManejador");
	private SiafaService siafaManejador = (SiafaService) getApplicationContext().getBean("siafaManejador");
	
	
	
	
	
	

	@Override
	protected String[] getConfigLocations() {
		return new String[] { "/applicationContext-business-test.xml","/applicationContext-logger.xml", "/applicationContext-archivos.xml","/applicationContext-business.xml", "/applicationContext-db.xml" };
	 
	}

}
