package finanmadrid.test.regulatorios;

import org.springframework.test.AbstractDependencyInjectionSpringContextTests;

import finanmadrid.constantes.SiafaConstantes.TipoCartera;
import finanmadrid.dominio.regulatorios.eprc.TabuladorEPRCService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;


/**
 * Genracion de detalle de tabla de amortizacion 
 * 
 * 
 * @author AMARROQUIN
 *
 */
public class TabuladorEPRCTest extends AbstractDependencyInjectionSpringContextTests {
	
	private TabuladorEPRCService tabuladorEPRCManejador = (TabuladorEPRCService) getApplicationContext().getBean("tabuladorEPRCManejador");
	
	
	public void testTabulador1()  throws FinanMadridException, ValidationException {
		
		Long cveTipoTabulacion = 1L;
		
		Integer atrasos = 2;
		Double valor = 78.0;				
		int valorTabulado = tabuladorEPRCManejador.evaluarTabuladorInf(TipoCartera.COMERCIAL.getId(), cveTipoTabulacion, atrasos, valor);		
		assertEquals(53, valorTabulado);

		atrasos = 1;		
		valorTabulado = tabuladorEPRCManejador.evaluarTabuladorInf(TipoCartera.COMERCIAL.getId(), cveTipoTabulacion, atrasos, valor);		
		assertEquals(60, valorTabulado);

	}
	
	public void testTabulador2()  throws FinanMadridException, ValidationException {
		
		Long cveTipoTabulacion = 2L;
		
		Integer atrasos = 1;
		Double valor = 1.0;				
		int valorTabulado = tabuladorEPRCManejador.evaluarTabuladorInf(TipoCartera.COMERCIAL.getId(), cveTipoTabulacion, atrasos, valor);		
		assertEquals(-29, valorTabulado);

		atrasos = 2;	
		valor = 0.0;	
		valorTabulado = tabuladorEPRCManejador.evaluarTabuladorInf(TipoCartera.COMERCIAL.getId(), cveTipoTabulacion, atrasos, valor);		
		assertEquals(51, valorTabulado);

	}
	
	public void testTabulador3()  throws FinanMadridException, ValidationException {
		
		Long cveTipoTabulacion = 3L;
		
		Integer atrasos = 1;
		Double valor = null;						
		int valorTabulado = tabuladorEPRCManejador.evaluarTabuladorInf(TipoCartera.COMERCIAL.getId(), cveTipoTabulacion, atrasos, valor);		
		assertEquals(52, valorTabulado);

		atrasos = 2;	
		valor = 0.6;	
		valorTabulado = tabuladorEPRCManejador.evaluarTabuladorInf(TipoCartera.COMERCIAL.getId(), cveTipoTabulacion, atrasos, valor);		
		assertEquals(32, valorTabulado);

	}
	
	public void testTabulador4()  throws FinanMadridException, ValidationException {
		
		Long cveTipoTabulacion = 3L;
		
		Integer atrasos = 1;
		Double valor = null;						
		int valorTabulado = tabuladorEPRCManejador.evaluarTabuladorInf(TipoCartera.COMERCIAL.getId(), cveTipoTabulacion, atrasos, valor);		
		assertEquals(52, valorTabulado);

		atrasos = 2;	
		valor = 0.6;	
		valorTabulado = tabuladorEPRCManejador.evaluarTabuladorInf(TipoCartera.COMERCIAL.getId(), cveTipoTabulacion, atrasos, valor);		
		assertEquals(32, valorTabulado);

	}
	

	@Override
	protected String[] getConfigLocations() {
		return new String[] { "/finanmadrid/test/regulatorios/applicationContext-business-regulatorios.xml","/applicationContext-logger.xml","/applicationContext-business.xml", "/applicationContext-db.xml" };
//		return new String[] { "/applicationContext-logger.xml","/applicationContext-business.xml", "/applicationContext-db.xml" };
	}
}

