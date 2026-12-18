package finanmadrid.test.cobros;

import java.util.Date;

import org.junit.Test;
import org.springframework.test.AbstractDependencyInjectionSpringContextTests;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.amortizador.detalle.AmortizacionHistoricaLoteService;
import finanmadrid.dominio.cobros.historico.CobrosDetalleBatchService;
import finanmadrid.dominio.cobros.historico.CobrosDetalleService;
import finanmadrid.exceptions.FinanMadridException;

/**
 * 
 * @author amarroqu
 * 
 */
public class CobrosDetalleHistoricoTest extends AbstractDependencyInjectionSpringContextTests {

	private CobrosDetalleService cobrosDetalleManejador = (CobrosDetalleService) getApplicationContext().getBean("cobrosDetalleManejador");
	private CobrosDetalleBatchService cobrosDetalleBatchManejador = (CobrosDetalleBatchService) getApplicationContext().getBean("cobrosDetalleBatchManejador");
	private AmortizacionHistoricaLoteService amortizacionHistoricaLoteManejador = (AmortizacionHistoricaLoteService) getApplicationContext().getBean("amortizacionHistoricaLoteManejador");
	
	@Test
	public void testGuardarDetalleHistorico() throws FinanMadridException {
		try {
//			Long[] idOperArray = {26221L,24599L ,23849L ,23774L ,23762L ,23650L ,23612L ,23531L ,23463L ,23392L ,22902L ,20426L ,17880L ,12090L ,6660L ,5964L ,3486L ,3317L ,22944L ,19974L ,19912L ,14827L ,8857L ,7200L ,6252L ,4222L ,2916L ,2196L ,22406L ,21521L ,18870L ,17301L ,17022L ,16955L ,15926L ,15925L ,15924L ,15923L ,15920L ,15919L ,15917L ,15915L ,15914L ,15913L ,15912L ,15911L ,15910L ,15909L ,15908L ,15907L ,15901L ,15900L ,15899L ,15898L ,15897L ,15896L ,15895L ,15894L ,15893L ,15892L ,15891L ,15890L ,15889L ,15886L ,15885L ,15884L ,15883L ,15882L ,15881L ,15880L ,15879L ,15878L ,15877L ,15876L ,15875L ,15874L ,15873L ,15872L ,15871L ,15870L ,13903L ,13835L ,12522L ,12226L ,11287L ,10460L ,10363L ,10277L ,9855L ,9829L ,9454L ,9423L ,9415L ,9347L ,9096L ,8931L ,8851L ,8799L ,8717L ,8627L ,8386L ,8178L ,8163L ,8103L ,8085L ,7980L ,7648L ,7546L ,7515L ,7460L ,7300L ,7144L ,7035L ,6950L ,6868L ,6860L ,6854L ,6580L ,6320L ,6214L ,6027L ,5975L ,5974L ,5944L ,5910L ,5688L ,5646L ,5644L ,5621L ,5620L ,5537L ,5237L ,5213L ,5139L ,5098L ,4987L ,4734L ,4475L ,4351L ,4326L ,4316L ,4161L ,4076L ,4063L ,4019L ,3996L ,3932L ,3839L ,3798L ,3759L ,3683L ,3661L ,3638L ,3623L ,3603L ,3538L ,3464L ,3128L ,3106L ,3065L ,2942L ,2901L ,2876L ,2858L ,2734L ,2668L ,2252L ,2211L ,1846L ,1662L ,1322L ,1272L ,1145L ,1143L ,938L ,842L ,831L ,805L ,782L ,781L ,770L ,764L ,709L ,664L ,657L ,656L ,640L ,628L ,613L ,612L ,597L ,588L ,533L ,478L ,468L ,457L ,446L ,418L ,348L ,346L ,279L ,191L ,176L ,163L ,139L ,112L ,82L ,73L ,23L ,22L};
			Long[] idOperArray = {21508L};
			
			
			int i = 1;
			int total = idOperArray.length;
			for (Long idOper : idOperArray) {
				System.out.println(i +" de "+total+": "+ idOper);
				cobrosDetalleManejador.guardarDetalleHistoricoDeCobro(idOper);
				i++;
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void testGuardarDetalleHistoricoPorLote()  {
		try {

			Long[] idPropietarioArray = {1L,2l,3l,4l,5l,6l,7l,8l,9l,10l,11l,80l};
			Long[] idEstatusArray = {7l,8l,19l,20l,23l,25L,58L};
			
			
			amortizacionHistoricaLoteManejador.generarDetalleHistorico(idPropietarioArray, idEstatusArray);
			cobrosDetalleBatchManejador.generarDetalleHistoricoPorLote(idPropietarioArray, idEstatusArray);
			
			Date fechaInicio = Parser.mkDate("01122016", "ddMMyyyy");
//			Date fechaFin = Parser.mkDate("31122016", "ddMMyyyy");
			Date fechaFin = new Date();
			amortizacionHistoricaLoteManejador.generarDetalleHistoricoLiquidados(fechaInicio, fechaFin);
			cobrosDetalleBatchManejador.generarDetalleHistoricoLiquidados(fechaInicio, fechaFin);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	public void testGuardarDetalleLiquidados() {
		try {
			Date fecha = Parser.mkDate("29122016", "ddMMyyyy");
			

	
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	protected String[] getConfigLocations() {
		return new String[] {"/finanmadrid/test/amortizaciones/applicationContext-test-tablas.xml","/cobranza/applicationContext-business-amortizacion.xml","/finanmadrid/test/cobros/applicationContext-test-cobros.xml","/applicationContext-logger.xml", "/applicationContext-business.xml", "/applicationContext-db.xml" };
	}

}
