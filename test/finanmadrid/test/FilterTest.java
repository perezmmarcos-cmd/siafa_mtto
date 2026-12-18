package finanmadrid.test;

import java.util.List;

import org.junit.Test;
import org.springframework.test.AbstractDependencyInjectionSpringContextTests;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.seguridad.MenusSqlFilter;
import finanmadrid.persistencia.pojo.SqlMenus;
import finanmadrid.persistencia.servicios.FilterService;

@SuppressWarnings("unchecked")
public class FilterTest extends AbstractDependencyInjectionSpringContextTests {
	private FilterService filterService = (FilterService) getApplicationContext().getBean("filterService");
	
	
	@Test
	public void testSqlFilter() throws FinanMadridException {
		List<SqlMenus> menusList = (List<SqlMenus>) filterService.findBySqlFilter(new MenusSqlFilter(466L,40L));
		menusList.size();
		
	}	
	
//	@Test
//	public void testHqlFilter() throws FinanMadridException {
//		try {
//			MarcasHqlFilter hqlFilter = new MarcasHqlFilter(1L);
//			List<CatMarcas> operadoresList = (List<CatMarcas>) filterService.findByHqlFilter(hqlFilter);
//			System.out.println(operadoresList.size());	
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
	
	@Override
	protected String[] getConfigLocations() {
		return new String[] { "/autorizaciones/applicationContext-business-autorizaciones.xml","/applicationContext-business.xml","/applicationContext-db.xml" };
	}
}
