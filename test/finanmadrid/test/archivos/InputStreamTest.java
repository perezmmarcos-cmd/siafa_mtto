package finanmadrid.test.archivos;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

import org.apache.commons.io.IOUtils;
import org.junit.Test;
import org.springframework.test.AbstractDependencyInjectionSpringContextTests;

import finanmadrid.dominio.SiafaService;
import finanmadrid.persistencia.pojo.BurosAutenticados;
import finanmadrid.util.StreamUtil;

/**
 * 
 * @author amarroqu
 * 
 */
public class InputStreamTest extends AbstractDependencyInjectionSpringContextTests {

	private SiafaService siafaManejador = (SiafaService) getApplicationContext().getBean("siafaManejador");
	
	
	@Test
	public void testEliminar() throws IOException {
			
		BurosAutenticados burosAutenticados = (BurosAutenticados) siafaManejador.findById(81285l, BurosAutenticados.class);
		
		String cadenaRecibida = burosAutenticados.getCadRecibida();
		InputStream is = new ByteArrayInputStream(cadenaRecibida.getBytes());
	
		byte[] byte_array = IOUtils.toByteArray(is);
		
		String respuesta= StreamUtil.byteArrayToString(byte_array);
		
		assertEquals(respuesta, cadenaRecibida);
			
			
	}

	@Override
	protected String[] getConfigLocations() {
		return new String[] {  "/applicationContext-business.xml", "/applicationContext-db.xml" };
	}

}
