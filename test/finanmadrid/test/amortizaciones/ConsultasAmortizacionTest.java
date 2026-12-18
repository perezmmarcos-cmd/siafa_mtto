package finanmadrid.test.amortizaciones;

import java.util.Date;

import org.springframework.test.AbstractDependencyInjectionSpringContextTests;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.amortizador.ConsultasAmortizacionesService;
import finanmadrid.persistencia.pojo.amortizacion.SqlPlazos;


/**
 * Genracion de detalle de tabla de amortizacion 
 * 
 * 
 * @author AMARROQUIN
 *
 */
public class ConsultasAmortizacionTest extends AbstractDependencyInjectionSpringContextTests {
	
	private ConsultasAmortizacionesService consultasAmortizacionesManejador = (ConsultasAmortizacionesService) getApplicationContext().getBean("consultasAmortizacionesManejador");
	
	
	public void testConsultarPlazos()  {
		try {
			Long idOper = 26226L;
			Date fecha = Parser.mkDate("18122016", "ddMMyyyy");
			SqlPlazos plazos = consultasAmortizacionesManejador.consultarPlazos(idOper,fecha);
			System.out.println(plazos.getPlazoRemanente());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	

	@Override
	protected String[] getConfigLocations() {
		return new String[] { "/finanmadrid/test/amortizaciones/applicationContext-test-tablas.xml","/cobranza/applicationContext-business-amortizacion.xml","/applicationContext-logger.xml","/applicationContext-business.xml", "/applicationContext-db.xml" };
	}
}

