package finanmadrid.test.amortizaciones;

import java.util.Date;

import org.junit.Test;
import org.springframework.test.AbstractDependencyInjectionSpringContextTests;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.amortizador.detalle.AmortizacionHistoricaLoteService;
import finanmadrid.dominio.amortizador.detalle.metodologias.AmortizacionHistoricaService;


/**
 * Genracion de detalle de tabla de amortizacion 
 * 
 * 
 * @author AMARROQUIN
 *
 */
public class TablaAmortizacionHistoricoTest extends AbstractDependencyInjectionSpringContextTests {
	
	private AmortizacionHistoricaService amortizacionHistoricaManejador = (AmortizacionHistoricaService) getApplicationContext().getBean("amortizacionHistoricaManejador");
	private AmortizacionHistoricaLoteService amortizacionHistoricaLoteManejador = (AmortizacionHistoricaLoteService) getApplicationContext().getBean("amortizacionHistoricaLoteManejador");	
	
	@Test
	public void testGuardarTabla2()  {
		try {
//			Long[] idOperArray = {28292L,28304L};
			Long[] idOperArray = {21508L};

			int i = 1;
			int total = idOperArray.length;
			for (Long idOper : idOperArray) {
				System.out.println(i +" de "+total+": "+ idOper);
				amortizacionHistoricaManejador.guardarDetalleTablaAmortizacion(idOper);
				i++;
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void testGuardarDetalleHistorico()  {
		try {
			
			Long[] idPropietarioArray = {1L,2l,3l,4l,5l,6l,7l,8l,9l,10l,11l,80l};
//			Long[] idPropietarioArray = {11L};
			Long[] idEstatusArray = {7l,8l,19l,20l,23l,25L,58L};
			
			Date fecha = Parser.mkDate("01122016", "ddMMyyyy");
			Date fechafin = Parser.mkDate("31122016", "ddMMyyyy");
			
			amortizacionHistoricaLoteManejador.generarDetalleHistorico(idPropietarioArray, idEstatusArray);
			amortizacionHistoricaLoteManejador.generarDetalleHistoricoLiquidados(fecha, fechafin);
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	protected String[] getConfigLocations() {
		return new String[] { "/finanmadrid/test/amortizaciones/applicationContext-test-tablas.xml","/cobranza/applicationContext-business-amortizacion.xml","/applicationContext-logger.xml","/applicationContext-business.xml", "/applicationContext-db.xml" };
//		return new String[] { "/cobranza/applicationContext-business-amortizacion.xml","/applicationContext-logger.xml","/applicationContext-business.xml", "/applicationContext-db.xml" };
//		return new String[] {"/applicationContext-logger.xml","/applicationContext-business.xml", "/applicationContext-db.xml" };
//		return null;
	}
}

