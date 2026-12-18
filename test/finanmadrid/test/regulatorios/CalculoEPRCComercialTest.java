package finanmadrid.test.regulatorios;

import org.springframework.test.AbstractDependencyInjectionSpringContextTests;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.regulatorios.eprc.comercial.m2014.CalculoEPRCComercialService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.regulatorios.eprc.BaseEPRCComercialSqlFilter;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCBaseComercial;
import finanmadrid.persistencia.servicios.FilterService;


/**
 * Genracion de detalle de tabla de amortizacion 
 * 
 * 
 * @author AMARROQUIN
 *
 */
public class CalculoEPRCComercialTest extends AbstractDependencyInjectionSpringContextTests {
	
//	private EPRCService eprcManejador = (EPRCService) getApplicationContext().getBean("eprcManejador");
//	private ConsultasEPRCService consultasEPRCManejador = (ConsultasEPRCService) getApplicationContext().getBean("consultasEPRCManejador");
	private CalculoEPRCComercialService calculoEPRCComercialManejador = (CalculoEPRCComercialService) getApplicationContext().getBean("calculoEPRCComercialManejador");
//	private BatchEPRCService  batchEPRCManejador  = (BatchEPRCService) getApplicationContext().getBean("batchEPRCManejador");
//	private SiafaService siafaManejador = (SiafaService) getApplicationContext().getBean("siafaManejador");
	private FilterService filterService = (FilterService) getApplicationContext().getBean("filterService");
	
	
	public void testCaluclarEPRCComercial()  throws FinanMadridException, ValidationException {
		SqlFilter sqlfilter = new BaseEPRCComercialSqlFilter(132L, 34722L);
		sqlfilter.setUniqueOperation(UniqueOperation.single());
		SqlEPRCBaseComercial baseComercial = (SqlEPRCBaseComercial) filterService.getUniqueResultBySqlFilter(sqlfilter);
		calculoEPRCComercialManejador.guardarReservaComercial(132L, Parser.mkDate("30/06/2019") ,1, baseComercial);
	}
	
//	
//	public void testPuntajeCualitativo()  throws FinanMadridException, ValidationException {
//		
//		SqlFilter sqlfilter = new BaseEPRCComercialSqlFilter(106L, 28914L);
//		sqlfilter.setUniqueOperation(UniqueOperation.single());
//		SqlEPRCBaseComercial baseComercial = (SqlEPRCBaseComercial) filterService.getUniqueResultBySqlFilter(sqlfilter);
//		FmatfTEprcComercialPi eprcComercialPi = new finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcComercialPi();
//		Integer puntajeCualitativo = calculoEPRCComercialManejador.calcularPuntajeCualitativo(baseComercial, eprcComercialPi);
//		System.out.println(puntajeCualitativo);
//		
//	}
//	
//	
//	public void testPuntajeCuantitativo()  throws FinanMadridException, ValidationException {
//		
//		SqlFilter sqlfilter = new BaseEPRCComercialSqlFilter(105L, 26877L);
//		sqlfilter.setUniqueOperation(UniqueOperation.single());
//		SqlEPRCBaseComercial baseComercial = (SqlEPRCBaseComercial) filterService.getUniqueResultBySqlFilter(sqlfilter);
//		
//		Double ventasAnualizadas = calculoEPRCComercialManejador.calcularVentasAnualizadas(baseComercial);
//		Integer idTamanio = calculoEPRCComercialManejador.calcularTamanio(ventasAnualizadas, baseComercial.getUdi());
//		FmatfTEprcComercialPi eprcComercialPi = new finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcComercialPi();
//		Integer puntajeCualitativo = calculoEPRCComercialManejador.calcularPuntajeCuantitativo(idTamanio, ventasAnualizadas, 1,baseComercial, eprcComercialPi);
//		System.out.println(puntajeCualitativo);
//	}

	@Override
	protected String[] getConfigLocations() {
		return new String[] { "/finanmadrid/test/regulatorios/applicationContext-business-regulatorios.xml","/applicationContext-logger.xml","/applicationContext-business.xml", "/applicationContext-db.xml" };
//		return new String[] { "/applicationContext-logger.xml","/applicationContext-business.xml", "/applicationContext-db.xml" };
	}
}

