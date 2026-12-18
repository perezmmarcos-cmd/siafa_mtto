package finanmadrid.test.contabilidad;

import org.springframework.test.AbstractDependencyInjectionSpringContextTests;

import finanmadrid.dominio.SiafaService;
import finanmadrid.dominio.activacion.ActivacionesService;
import finanmadrid.persistencia.pojo.Operaciones;


/**
 * Costo Anual Total Mensual
 * 
 * 
 * @author AMARROQUIN
 *
 */
public class GeneracionContablesTest extends AbstractDependencyInjectionSpringContextTests {

	private SiafaService siafaManejador = (SiafaService) getApplicationContext().getBean("siafaManejador");
	private ActivacionesService activacionesManejador = (ActivacionesService) getApplicationContext().getBean("activacionesManejador");
	
	
	public void testGenerarAltaCredito()  {
		try {
			
			Long idOper = 28157L;
			Operaciones operacion = (Operaciones) siafaManejador.findById(idOper, Operaciones.class);
			activacionesManejador.guardarRegistroContable(operacion);

		} catch (Exception e) {
			
			e.printStackTrace();
		}
		
	}
	
	

	@Override
	protected String[] getConfigLocations(){
		return new String[] {"/finanmadrid/test/contabilidad/applicationContext-test-Contabilidad.xml","/applicationContext-logger.xml","/applicationContext-business.xml", "/applicationContext-db.xml" };
	}
}
