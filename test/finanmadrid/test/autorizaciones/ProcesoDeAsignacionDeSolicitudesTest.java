package finanmadrid.test.autorizaciones;

import org.junit.Test;
import org.springframework.test.AbstractDependencyInjectionSpringContextTests;

import finanmadrid.constantes.AutorizacionesConstantes.TipoLlamadoAsignacion;
import finanmadrid.dominio.procesos.autorizaciones.ProcesosService;
import finanmadrid.exceptions.FinanMadridException;

/**
 * @author amarroqu
 *
 */
public class ProcesoDeAsignacionDeSolicitudesTest extends AbstractDependencyInjectionSpringContextTests {
	
	private ProcesosService asignacionSolicitudesManejador = (ProcesosService) getApplicationContext().getBean("asignacionSolicitudesManejador");
		
	@Test
	public void testProcesoAsignacionDeSolicitudes() throws FinanMadridException {
		asignacionSolicitudesManejador.asignacionDeSolicitudesProcess();
	}

	@Override
	protected String[] getConfigLocations()
	{
		return new String[] { "/autorizaciones/applicationContext-business-autorizaciones.xml","/applicationContext-business.xml","/applicationContext-db.xml" };
	}
	
}
