package finanmadrid.test.regulatorios;

import hildebrando.framework.util.FechaUtil;

import java.util.List;

import org.springframework.test.AbstractDependencyInjectionSpringContextTests;

import finanmadrid.dominio.SiafaService;
import finanmadrid.dominio.regulatorios.eprc.consumo.ConsultasEPRCConsumoService;
import finanmadrid.dominio.regulatorios.eprc.consumo.EPRCConsumoService;
import finanmadrid.dominio.regulatorios.eprc.consumo.m2012.CalculoEPRCConsumo;
import finanmadrid.dominio.regulatorios.eprc.consumo.m2012.CalculoEPRCConsumoService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.Filter.SortDirection;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.regulatorios.eprc.BaseEPRCConsumoSqlFilter;
import finanmadrid.persistencia.pojo.VwFechaPeriodoConta;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCBaseConsumo;
import finanmadrid.persistencia.servicios.FilterService;


/**
 * Genracion de detalle de tabla de amortizacion 
 * 
 * 
 * @author AMARROQUIN
 *
 */
public class CalculoEPRCConsumoTest extends AbstractDependencyInjectionSpringContextTests {
	
	private EPRCConsumoService eprcManejador = (EPRCConsumoService) getApplicationContext().getBean("eprcManejador");
	private ConsultasEPRCConsumoService consultasEPRCManejador = (ConsultasEPRCConsumoService) getApplicationContext().getBean("consultasEPRCManejador");
	private CalculoEPRCConsumoService calculoEPRCConsumoManejador = (CalculoEPRCConsumoService) getApplicationContext().getBean("calculoEPRCConsumoManejador");
//	private BatchEPRCConsumoService  batchEPRCManejador  = (BatchEPRCConsumoService) getApplicationContext().getBean("batchEPRCManejador");
//	private BatchEPRCService  batchEPRCManejador  = null;
	
	private SiafaService siafaManejador = (SiafaService) getApplicationContext().getBean("siafaManejador");
	private FilterService filterService = (FilterService) getApplicationContext().getBean("filterService");

	
	public void testCaluclarEPRCConsumo()  throws FinanMadridException, ValidationException {
		
		Long propietario = 1L;
		Long tipoCartera = 1L;
		
		List<SqlEPRCBaseConsumo> infoBaseEprcList =  consultasEPRCManejador.consultarBaseCalculoConsumo(FechaUtil.obtenerFechaPeriodo("201702"), propietario, tipoCartera, 2L);
		for (SqlEPRCBaseConsumo infoBaseEprc : infoBaseEprcList) {
			
			Double veces = infoBaseEprc.getPpa() / infoBaseEprc.getVbf();
			Double volPago = (infoBaseEprc.getT0VolPago() + infoBaseEprc.getT1VolPago() + infoBaseEprc.getT2VolPago() + infoBaseEprc.getT3VolPago()) / 4;
			CalculoEPRCConsumo raserva = calculoEPRCConsumoManejador.calcularReserva(infoBaseEprc.getSaldoCapital(), infoBaseEprc.getInteresDevengado(), infoBaseEprc.getVbf(), infoBaseEprc.getMesesAtrasoRIA(), veces, volPago);
					
			System.out.println("" + infoBaseEprc.getNumeroContrato()+ ": "+ raserva.getReservaTotal());
		}
		
	}
	
	
	public void testGuardarEPRCConsumo()  throws FinanMadridException, ValidationException {
		
		VwFechaPeriodoConta periodo = (VwFechaPeriodoConta) siafaManejador.findById(104L, VwFechaPeriodoConta.class);
		
		SqlFilter filter = new BaseEPRCConsumoSqlFilter(periodo.getFechaInicio(), 28554L);
		filter.setSort(" ope.fecha_activacion, ope.id_oper ", SortDirection.DESCENDENTE);		
		filter.setUniqueOperation(UniqueOperation.single());
		SqlEPRCBaseConsumo infoBaseEprc = (SqlEPRCBaseConsumo) filterService.getUniqueResultBySqlFilter(filter);		
		eprcManejador.guardarEPRCm2012(periodo, 1L, infoBaseEprc);
		
	}
	
	
//	public void testGuardarEPRCConsumoBatch()  throws FinanMadridException, ValidationException {
//		
//		batchEPRCManejador.generarCalculoEPRC(idPeriodo, idUsuario);
//	}

	@Override
	protected String[] getConfigLocations() {
		return new String[] { "/finanmadrid/test/regulatorios/applicationContext-business-regulatorios.xml","/applicationContext-logger.xml","/applicationContext-business.xml", "/applicationContext-db.xml" };
//		return new String[] { "/applicationContext-logger.xml","/applicationContext-business.xml", "/applicationContext-db.xml" };
	}
}

