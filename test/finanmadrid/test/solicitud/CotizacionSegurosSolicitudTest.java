package finanmadrid.test.solicitud;

import org.junit.Test;
import org.springframework.test.AbstractDependencyInjectionSpringContextTests;

import finanmadrid.dominio.solicitud.SolicitudesService;

/**
 * 
 * @author amarroqu
 * 
 */
public class CotizacionSegurosSolicitudTest extends AbstractDependencyInjectionSpringContextTests {

//	private SegurosService segurosManejador = (SegurosService) getApplicationContext().getBean("segurosManejador");	
	private SolicitudesService solicitudesManejador = (SolicitudesService) getApplicationContext().getBean("solicitudesManejador");
	
	
	@Test
	public void testGuardarProspectoCotizacionSeguro() {
		try {
			Long idCotizacionSeguro = 250944L;
			Long idProsOper = 26547L;
			
			solicitudesManejador.guardarVinculoCotizacionSeguroSolicitud(idCotizacionSeguro, idProsOper);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
//	@Test
//	public void testRelCotizacionesCotizacionSeguro() {
//		try {
//			Long idCotizacionSeguro = 247453L;
//			Long idProsOper = 85930L;
//			
//			solicitudesManejador.guardarViculoCotizacionSeguroCotizaciones(idCotizacionSeguro, idProsOper);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}
	
	

	@Override
	protected String[] getConfigLocations() {
		return new String[] { "/applicationContext-business-test.xml","/applicationContext-logger.xml", "/applicationContext-business.xml", "/applicationContext-db.xml" };
//		return new String[] { "/applicationContext-logger.xml", "/applicationContext-business.xml", "/applicationContext-db.xml" };
	 
	}

}
