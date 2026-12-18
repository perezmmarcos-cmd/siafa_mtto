package finanmadrid.test.regulatorios;

import org.springframework.test.AbstractDependencyInjectionSpringContextTests;

import finanmadrid.dominio.SiafaService;
import finanmadrid.dominio.regulatorios.eprc.consumo.ConsultasEPRCConsumoService;
import finanmadrid.dominio.regulatorios.eprc.consumo.EPRCConsumoService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.VwFechaPeriodoConta;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCm2017BaseConsumo;




/**
 * Genracion de detalle de tabla de amortizacion 
 * 
 * 
 * @author AMARROQUIN
 *
 */
public class CalculoEPRCm2017ConsumoTest extends AbstractDependencyInjectionSpringContextTests {
	
	private EPRCConsumoService eprcConsumoManejador = (EPRCConsumoService) getApplicationContext().getBean("eprcConsumoManejador");
	private ConsultasEPRCConsumoService consultasEPRCConsumoManejador = (ConsultasEPRCConsumoService) getApplicationContext().getBean("consultasEPRCConsumoManejador");
//	private CalculoEPRCConsumoService calculoEPRCConsumoManejador = (CalculoEPRCConsumoService) getApplicationContext().getBean("calculoEPRCConsumoManejador");
//	private BatchEPRCConsumoService  batchEPRCConsumoManejador  = (BatchEPRCConsumoService) getApplicationContext().getBean("batchEPRCConsumoManejador");
	
	private SiafaService siafaManejador = (SiafaService) getApplicationContext().getBean("siafaManejador");

	
//	public void testCaluclarEPRCConsumoLote()  throws FinanMadridException, ValidationException {
//		
//		List<SqlEPRCm2017BaseConsumo> infoBaseEprcList =  consultasEPRCConsumoManejador.consultarBaseCalculom2017(109L);
//		for (SqlEPRCm2017BaseConsumo infoBaseEprc : infoBaseEprcList) {
//			Double volPago = (infoBaseEprc.getT0VolPago() + infoBaseEprc.getT1VolPago() + infoBaseEprc.getT2VolPago() + infoBaseEprc.getT3VolPago()) / 4;
//			CalculoEPRCConsumo raserva = calculoEPRCConsumoManejador.calcularReserva
//					(infoBaseEprc.getSaldoCredito(), infoBaseEprc.getIdTipoCartera(), infoBaseEprc.getIdEstatusCartera(), infoBaseEprc.getRecibosImpagados(), volPago, infoBaseEprc.getIngresos()
//							, infoBaseEprc.getMontoPagarSICS(), infoBaseEprc.getMesesSICS(), infoBaseEprc.getAntiguedadSICS(), infoBaseEprc.getConsultaSICS(), infoBaseEprc.getVbf(), infoBaseEprc.getFolioRug());
//			
//			System.out.println("" + infoBaseEprc.getNumeroContrato()+ ":"+ raserva.getCoberturaGarantia()+ ":"+ raserva.getEi()+ ":"+ raserva.getEiCubierto()+ ":"+ raserva.getEiExpuesto()+ ":"+ raserva.getPiCalculada()+ ":"+ raserva.getPi() + ":"+ raserva.getSp() + ":"+ raserva.getSpCubierto()+ ":"+ raserva.getSpExpuesto() + ":"+ raserva.getReservaCubierta()+ ":"+ raserva.getReservaExpuesta() + ":"+ raserva.getReservaTotal());
//		}
//		System.out.println("webos");
//	}

	
	public void testCaluclarEPRCConsumo()  throws FinanMadridException, ValidationException {
		
		SqlEPRCm2017BaseConsumo infoBaseEprc =  consultasEPRCConsumoManejador.consultarBaseCalculom2017(115L,	31624L);
		VwFechaPeriodoConta fechaPeriodoConta = (VwFechaPeriodoConta) siafaManejador.findById(115L, VwFechaPeriodoConta.class);
		
//		Double volPago = (infoBaseEprc.getT0VolPago() + infoBaseEprc.getT1VolPago() + infoBaseEprc.getT2VolPago() + infoBaseEprc.getT3VolPago()) / 4;
//		CalculoEPRCConsumo raserva = calculoEPRCConsumoManejador.calcularReserva
//				(infoBaseEprc.getSaldoCredito(), infoBaseEprc.getIdTipoCartera(), infoBaseEprc.getIdEstatusCartera(), infoBaseEprc.getRecibosImpagados(), volPago, infoBaseEprc.getIngresos()
//						, infoBaseEprc.getMontoPagarSICS(), infoBaseEprc.getMesesSICS(), infoBaseEprc.getAntiguedadSICS(), infoBaseEprc.getConsultaSICS(), infoBaseEprc.getVbf(), infoBaseEprc.getFolioRug());
		
		eprcConsumoManejador.guardarEPRCm2017(fechaPeriodoConta, infoBaseEprc, 2686L);
//		System.out.println("" + infoBaseEprc.getNumeroContrato()+ ":"+ raserva.getCoberturaGarantia()+ ":"+ raserva.getEi()+ ":"+ raserva.getEiCubierto()+ ":"+ raserva.getEiExpuesto()+ ":"+ raserva.getPiCalculada()+ ":"+ raserva.getPi() + ":"+ raserva.getSp() + ":"+ raserva.getSpCubierto()+ ":"+ raserva.getSpExpuesto() + ":"+ raserva.getReservaCubierta()+ ":"+ raserva.getReservaExpuesta() + ":"+ raserva.getReservaTotal());
		System.out.println("webos");
	}

	
//	public void testGuardarEPRCConsumo()  throws FinanMadridException, ValidationException {
//		
//		VwFechaPeriodoConta periodo = (VwFechaPeriodoConta) siafaManejador.findById(108L, VwFechaPeriodoConta.class);
//		SqlEPRCm2017BaseConsumo infoBaseEprc =  consultasEPRCManejador.consultarBaseCalculom2017(108L, 29637L);
//		eprcManejador.guardarEPRCm2017(periodo, infoBaseEprc, 2686L);
//		
//	}
//	
//	
//	public void testGuardarEPRCConsumoBatch()  throws FinanMadridException, ValidationException {
//		batchEPRCManejador.generarCalculoEPRC(108L, 2686L);
//	}

	@Override
	protected String[] getConfigLocations() {
		return new String[] { "/finanmadrid/test/regulatorios/applicationContext-business-regulatorios.xml","/applicationContext-logger.xml","/applicationContext-business.xml", "/applicationContext-db.xml" };
//		return new String[] { "/applicationContext-logger.xml","/applicationContext-business.xml", "/applicationContext-db.xml" };
	}
}

