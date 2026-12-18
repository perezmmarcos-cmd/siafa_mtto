package finanmadrid.test.contabilidad;

import org.springframework.test.AbstractDependencyInjectionSpringContextTests;

import finanmadrid.dominio.contabilidad.ConsultasContabilidadService;
import finanmadrid.persistencia.pojo.SqlProvisionIntereses;


/**
 * Costo Anual Total Mensual
 * 
 * 
 * @author AMARROQUIN
 *
 */
public class ConsultasContabilidadTest extends AbstractDependencyInjectionSpringContextTests {

	private ConsultasContabilidadService consultasContabilidadManejador = (ConsultasContabilidadService) getApplicationContext().getBean("consultasContabilidadManejador");
	
	
	public void testSaldoIntereses()  {
		try {
			Long idOper = 20486L;
			Long numeroRecibo = 35L;
			
			SqlProvisionIntereses SqlProvisionIntereses = consultasContabilidadManejador.consultarSaldoInteres(idOper, numeroRecibo);
			
			System.out.println(SqlProvisionIntereses.getInteres());
			System.out.println(SqlProvisionIntereses.getIva());

		} catch (Exception e) {
			
			e.printStackTrace();
		}
		
	}
	
	

	@Override
	protected String[] getConfigLocations(){
		return new String[] {"/finanmadrid/test/contabilidad/applicationContext-test-Contabilidad.xml","/applicationContext-logger.xml","/applicationContext-business.xml", "/applicationContext-db.xml" };
	}
}
