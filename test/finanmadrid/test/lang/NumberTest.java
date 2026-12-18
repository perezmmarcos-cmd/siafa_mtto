package finanmadrid.test.lang;

import org.junit.Test;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.exceptions.FinanMadridException;

/**
 * @author AMARROQUIN
 * 
 */
public class NumberTest {

	@Test
	public void testContarDias() throws FinanMadridException {

		Double monto = 23566.2356;

		System.out.println("Redondeo a 2:" + Parser.redondear(monto, 2));
		System.out.println("Redondeo a 3:" + Parser.redondear(monto, 3));

	}

	public static double delta(double d1, double d2) {
		return Math.abs(d1 - d2) / Math.max(Math.abs(d1), Math.abs(d2));
	}

	@Test
	public void testRedondeo() throws FinanMadridException {
		Double i = 1000d;
		Double j = 1001d;
		
		
		System.out.println(i - j);
		
		System.out.println(delta(0.1 * 0.1, 0.01));
		System.out.println(delta(1.0000000001 - 1.0, 0.0000000001));
		
	}
	
	@Test
	public void testTamanio()throws FinanMadridException {
		Long.valueOf(2062121046288284317L);
	}
	
}
