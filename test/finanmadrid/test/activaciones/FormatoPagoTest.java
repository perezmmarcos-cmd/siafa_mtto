package finanmadrid.test.activaciones;

import org.junit.Test;
import org.springframework.test.AbstractDependencyInjectionSpringContextTests;

import finanmadrid.dominio.catalogos.ConsultaFormatoPagoService;
import finanmadrid.exceptions.FinanMadridException;


/**
 * Costo Anual Total Mensual
 * 
 * 
 * @author AMARROQUIN
 *
 */
public class FormatoPagoTest extends AbstractDependencyInjectionSpringContextTests {

	private ConsultaFormatoPagoService formatoPagoManejador = (ConsultaFormatoPagoService) getApplicationContext().getBean("formatoPagoManejador");
	
	
	@Test
	public void testGuardarFormato() throws FinanMadridException {
//		formatoPagoManejador.guardarRegistroBitacora(23456l, 1l, "asd", "enviar");
	}
	
	
	@Override
	protected String[] getConfigLocations(){
		return new String[] { "applicationContext-business-test.xml","/applicationContext-business.xml","/applicationContext-db.xml" };
	}
}
