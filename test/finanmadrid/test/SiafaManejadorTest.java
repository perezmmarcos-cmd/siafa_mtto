package finanmadrid.test;

import org.springframework.test.AbstractDependencyInjectionSpringContextTests;

import finanmadrid.dominio.SiafaService;
import finanmadrid.persistencia.servicios.FilterService;

public class SiafaManejadorTest extends AbstractDependencyInjectionSpringContextTests {
	private FilterService filterService = (FilterService) getApplicationContext().getBean("filterService");
	private SiafaService siafaManejador = (SiafaService) getApplicationContext().getBean("siafaManejador");
	
	
//	@Test
//	public void testSqlFilter() throws FinanMadridException {
//		
//		List<SqlMenus> menusList = (List<SqlMenus>) filterService.findBySqlFilter(new MenusSqlFilter(466L,40L));
//		menusList.size();
//		
//	}	
	
//	@Test
//	public void testHqlFilter() throws FinanMadridException {
//		try {
//			HqlFilter filter = new RecibosImpagadosHqlFilter(21427l, new Date());			
//			List<VwRecibosPendientes> recibosPendientes = (List<VwRecibosPendientes>) filterService.getUniqueResultByHqlFilter(filter);
//			recibosPendientes.size();
//			
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}

//	@Test
//	public void testCriteriaFilter() throws FinanMadridException {
//		
//		try {
//			
//			MenusHqlFilter hqlFilter = new MenusHqlFilter(466L,40L);
//			List<OpcionesMenuBean> operadoresList = (List<OpcionesMenuBean>) filterService.findByHqlFilter(hqlFilter);
//			System.out.println(operadoresList.size());	
//			
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}
	
	/* (non-Javadoc)
	 * @see org.springframework.test.AbstractSingleSpringContextTests#getConfigLocations()
	 */
	@Override
	protected String[] getConfigLocations() {
		return new String[] { "/applicationContext-business.xml", "/applicationContext-db.xml" };
	}
}
