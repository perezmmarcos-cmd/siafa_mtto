package finanmadrid.test.reflex;

import org.junit.Test;

import finanmadrid.comun.dominio.parser.Reflex;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlComisionAperturaProvision;

public class ReflexTest {

	@Test
	public void testEvaluarFormula() throws FinanMadridException {
		
		SqlComisionAperturaProvision provision = new SqlComisionAperturaProvision(16705L, 1L, 1L, 60L, -46.0, 0.0);
		Double importe = Reflex.resolverFormula(provision, "provisionPeriodo");
		
		System.out.println(importe);
		
	}
}
