package finanmadrid.test.apertura;

import org.junit.Test;
import org.springframework.test.AbstractDependencyInjectionSpringContextTests;

import finanmadrid.beans.cliente.ClienteBean;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.SiafaService;
import finanmadrid.dominio.clientes.ClienteFisicoService;

/**
 * 
 * @author amarroqu
 * 
 */
public class AccesoriosTest extends AbstractDependencyInjectionSpringContextTests {

	private SiafaService siafaManejador = (SiafaService) getApplicationContext().getBean("siafaManejador");
	private ClienteFisicoService clientesManejador = (ClienteFisicoService) getApplicationContext().getBean("clientesManejador");
	
	
	@Test
	public void testAjustePagosProvision() {
		try {
			ClienteBean clienteBean = clientesManejador.consultarCliente(841L, TipoPersona.FISICA);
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
