package finanmadrid.test;

import org.junit.runner.JUnitCore;

import finanmadrid.test.cobros.CobrosDetalleHistoricoTest2;

public class EjecutableTest {

	
	
	public static void main(String[] args) throws Exception {                    
//	       JUnitCore.main("finanmadrid.test.cobros.CobrosDetalleHistoricoTest2");
	       
	       JUnitCore runner = new JUnitCore();
	       runner.run(CobrosDetalleHistoricoTest2.class); 	
	}
	
}
