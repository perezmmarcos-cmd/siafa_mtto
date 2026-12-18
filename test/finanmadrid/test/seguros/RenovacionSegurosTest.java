package finanmadrid.test.seguros;

import java.util.Date;
import java.util.List;

import org.junit.Test;
import org.springframework.test.AbstractDependencyInjectionSpringContextTests;

import finanmadrid.beans.procesos.renovacionesSeguros.IncrementoRenovacionesBean;
import finanmadrid.constantes.ConstantesContable.DireccionContable;
import finanmadrid.constantes.ConstantesContable.Transaccion;
import finanmadrid.dominio.amortizador.ConsultasAmortizacionesService;
import finanmadrid.dominio.contabilidad.ContabilidadService;
import finanmadrid.dominio.procesos.contables.GuiableOperacion;
import finanmadrid.persistencia.pojo.amortizacion.SqlRecibo;

/**
 * 
 * @author MCHAVEZ
 * 
 */
public class RenovacionSegurosTest extends AbstractDependencyInjectionSpringContextTests {

	private ContabilidadService contabilidadManejador = (ContabilidadService) getApplicationContext().getBean("contabilidadManejador");
	private ConsultasAmortizacionesService consultasAmortizacionesManejador = (ConsultasAmortizacionesService) getApplicationContext().getBean("consultasAmortizacionesManejador");
	
	
//	@Test
//	public void testConsultarXSolicitud() {
//		try {
//			segurosManejador.consultarSegurosXSolicitud(84901L);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}
	
//	@Test
//	public void testUltimaCotizacoin() {
//		try {
//			segurosManejador.obtenerUltimaCotizacionSeguro(84901L, TipoSeguro.AUTO.getId());
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}
	
	@Test
	public void testIdentificarAseguradora() {
		try {
			IncrementoRenovacionesBean bean = new IncrementoRenovacionesBean();
			bean.setIdOper(20265L);
			bean.setIdPolizaSeguro(226884L);
			bean.setMonto(53130.72);
			List<SqlRecibo> recibosNoExigibleList = consultasAmortizacionesManejador.consultarNoExigibles(20265L, new Date(), 1);
			SqlRecibo reciboPivote = recibosNoExigibleList.get(0);
			bean.setReciboIncremento(reciboPivote.getNumeroRecibo());
			contabilidadManejador.ejecutarGeneradorContabilidad((GuiableOperacion)bean , DireccionContable.ORDINARIO, Transaccion.RENOVACION_VIGENTE.getId());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	@Override
	protected String[] getConfigLocations() {
		return new String[] {"/applicationContext-business-test.xml", "/applicationContext-logger.xml","/applicationContext-business.xml", "/applicationContext-db.xml" };
	 
	}


}
