package finanmadrid.test.apertura;

import org.junit.Test;
import org.springframework.test.AbstractDependencyInjectionSpringContextTests;

import finanmadrid.dominio.operaciones.AccesoriosFinanService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlDatosOperacion;

/**
 * 
 * @author amarroqu
 * 
 */
public class AccesoriosFinanciadosTest extends AbstractDependencyInjectionSpringContextTests {

	private AccesoriosFinanService accesoriosFinanManejador = (AccesoriosFinanService) getApplicationContext().getBean("accesoriosFinanManejador");
	
	
	@Test
	public void testConsultaSaldoAccesorios() throws FinanMadridException {
		
		Long idOper = 17522L;
		Long numeroRecibo = 1L;
		
		SqlDatosOperacion sqlAccesorios = accesoriosFinanManejador.consultarSaldosAccesoriosFinanciados(idOper, numeroRecibo);
		sqlAccesorios.toString();
		
	}

	@Override
	protected String[] getConfigLocations() {
		return new String[] { "/finanmadrid/test/apertura/applicationContext-test-apertura.xml", "/applicationContext-business.xml", "/applicationContext-logger.xml","/applicationContext-db.xml" };
	}

}
