package finanmadrid.test.cobros;

import org.springframework.test.AbstractDependencyInjectionSpringContextTests;

import finanmadrid.dominio.cobros.historico.CobrosDetalleBatchService2;

/**
 * 
 * @author amarroqu
 * 
 */
public class CobrosDetalleHistoricoTest2 extends AbstractDependencyInjectionSpringContextTests {

//	private CobrosDetalleService2 cobrosDetalleManejador = (CobrosDetalleService2) getApplicationContext().getBean("cobrosDetalleManejador2");
	private CobrosDetalleBatchService2 cobrosDetalleBatchManejador = (CobrosDetalleBatchService2) getApplicationContext().getBean("cobrosDetalleBatchManejador2");
//	private CobrosDetalleService2 cobrosDetalleManejador = null;
//	private CobrosDetalleBatchService2 cobrosDetalleBatchManejador = null;
	
//	@Test
//	public void testGuardarDetalleHistorico() throws FinanMadridException {
//		try {
//			Long[][] idOperArray = { 
//				{27468L, 5L}
//			};
//			
//			int i = 1;
//			int total = idOperArray.length;
//			for (Long[] recibo : idOperArray) {
//				System.out.println(i +" de "+total+": oper "+ recibo[0] +" recibo " + recibo[1]);
//				
//				cobrosDetalleManejador.guardarDetalleHistoricoDeCobro(recibo[0], recibo[1]);
//				i++;
//			}
//			
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}
	
	public void testGuardarDetalleHistoricoPorLote()  {
		try {

			cobrosDetalleBatchManejador.generarDetalleHistoricoPorLote();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	

	@Override
	protected String[] getConfigLocations() {
		return new String[] {"/finanmadrid/test/cobros/applicationContext-test-cobros2.xml","/applicationContext-logger.xml", "/applicationContext-business.xml", "/applicationContext-db.xml" };
//		return new String[] {"/applicationContext-logger.xml", "/applicationContext-business.xml", "/applicationContext-db.xml" };
	}

}
