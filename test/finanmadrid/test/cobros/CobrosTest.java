package finanmadrid.test.cobros;

import org.junit.Test;
import org.springframework.test.AbstractDependencyInjectionSpringContextTests;

import finanmadrid.dominio.SiafaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.HqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.cobros.SaldoCapitalHqlFilter;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.CobrosAmortizacion;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * @author amarroqu
 * 
 */
public class CobrosTest extends AbstractDependencyInjectionSpringContextTests {

	private FilterService filterService = (FilterService) getApplicationContext().getBean("filterService");
	private SiafaService siafaManejador = (SiafaService) getApplicationContext().getBean("siafaManejador");

	

	
//	@Test
//	public void tes1tHqlFilter() throws FinanMadridException {
//			HqlFilter filter = new RecibosImpagadosHqlFilter(21427l, new Date());			
//			List<SqlRecibo> recibosPendientes = (List<SqlRecibo>) filterService.findByHqlFilter(filter);
//			recibosPendientes.size();
//	}
//	
//	@Test
//	public void test2HqlFilter() throws FinanMadridException {
//			HqlFilter filter = new ReduccionCuotaMasRecienteHqlFilter(20421l);
//			filter.setUniqueOperation(UniqueOperation.single());
//			Long recibo = (Long) filterService.getUniqueResultByHqlFilter(filter);
//			assertEquals(Long.valueOf(4), recibo);
//	}
	
//	@Test
//	public void test3HqlFilter() throws FinanMadridException {
//			HqlFilter filter = new RecibosPorAdelantarHqlFilter(23550l,Parser.mkDate("30/05/2016", "dd/MM/yyyy"),1);
//			List<SqlRecibo> reciosNoExigibleList = (List<SqlRecibo>) filterService.findByHqlFilter(filter);
//			reciosNoExigibleList.size();
//	}	
	
	
	@Test
	public void test3HqlFilter() throws FinanMadridException {
		
		siafaManejador.findUniqueByProperties(Amortizaciones.class, UniqueOperation.sum("amortizacion + extra"), "id.operaciones.idOper = ? ", 23550l);
		siafaManejador.findUniqueByProperties(CobrosAmortizacion.class, UniqueOperation.sum("amortizacion"), "id.amortizaciones.id.operaciones.idOper = ? ", 23550l);
		
			HqlFilter filter = new SaldoCapitalHqlFilter(23550l);
			filter.setUniqueOperation(UniqueOperation.single());
			filterService.findByHqlFilter(filter);
			
	}	
	
	

	@Override
	protected String[] getConfigLocations() {
		return new String[] {"/applicationContext-business-test.xml" , "/applicationContext-logger.xml", "/applicationContext-business.xml", "/applicationContext-db.xml" };
	}

}
