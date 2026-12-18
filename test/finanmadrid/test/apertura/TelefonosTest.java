package finanmadrid.test.apertura;

import org.junit.Test;
import org.springframework.test.AbstractDependencyInjectionSpringContextTests;

import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoTelefono;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.SiafaService;
import finanmadrid.dominio.telefonos.TelefonosService;
import finanmadrid.persistencia.pojo.SqlTelefonos;

/**
 * 
 * @author amarroqu
 * 
 */
public class TelefonosTest extends AbstractDependencyInjectionSpringContextTests {

	private SiafaService siafaManejador = (SiafaService) getApplicationContext().getBean("siafaManejador");
	private TelefonosService telefonosManejador = (TelefonosService) getApplicationContext().getBean("telefonosManejador");
	
	
	@Test
	public void testAjustePagosProvision() {
		try {
			SqlTelefonos clienteBean = telefonosManejador.consultarTelefono(62301L, 63719L, TipoPersona.FISICA, Rol.TITULAR, TipoTelefono.CASA);
			clienteBean.toString();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	protected String[] getConfigLocations() {
		return new String[] { "/applicationContext-business-test.xml", "/applicationContext-business.xml", "/applicationContext-db.xml" };
	}

}
