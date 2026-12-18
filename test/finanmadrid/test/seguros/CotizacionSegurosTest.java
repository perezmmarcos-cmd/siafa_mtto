package finanmadrid.test.seguros;

import org.junit.Test;
import org.springframework.test.AbstractDependencyInjectionSpringContextTests;

import finanmadrid.dominio.seguros.SegurosService;

/**
 * 
 * @author amarroqu
 * 
 */
public class CotizacionSegurosTest extends AbstractDependencyInjectionSpringContextTests {

	private SegurosService segurosManejador = (SegurosService) getApplicationContext().getBean("segurosManejador");
	
	
//	@Test
//	public void testConsultarXSolicitud() {
//		try {
//			segurosManejador.consultarSegurosXSolicitud(84901L);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}
	
//	@Test
//	public void testUltimaCotizacoin() {
//		try {
//			segurosManejador.obtenerUltimaCotizacionSeguro(84901L, TipoSeguro.AUTO.getId());
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}
	
	@Test
	public void testIdentificarAseguradora() {
		try {
			segurosManejador.identificarCatAseguradora(1l,"AXA");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	

	@Override
	protected String[] getConfigLocations() {
		return new String[] { "/applicationContext-business-test.xml","/applicationContext-logger.xml", "/applicationContext-business.xml", "/applicationContext-db.xml" };
	 
	}

}
