package finanmadrid.test.cierre;

import org.junit.Test;
import org.springframework.test.AbstractDependencyInjectionSpringContextTests;

import finanmadrid.constantes.ConstantesContable.DireccionContable;
import finanmadrid.constantes.ConstantesContable.Transaccion;
import finanmadrid.dominio.SiafaService;
import finanmadrid.dominio.contabilidad.ContabilidadService;
import finanmadrid.dominio.procesos.contables.GuiableOperacion;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.AmortizacionesId;
import finanmadrid.persistencia.pojo.CobrosAmortizacion;
import finanmadrid.persistencia.pojo.CobrosAmortizacionId;
import finanmadrid.persistencia.pojo.Contabilidad;
import finanmadrid.persistencia.pojo.DetCobros;
import finanmadrid.persistencia.pojo.Operaciones;

/**
 * 
 * @author amarroqu
 * 
 */
public class ProcesoProvisionInteresesAjusteReciboTest extends AbstractDependencyInjectionSpringContextTests {

	private ContabilidadService contabilidadManejador = (ContabilidadService) getApplicationContext().getBean("contabilidadManejador");
	private SiafaService siafaManejador = (SiafaService) getApplicationContext().getBean("siafaManejador");
	
	private Double[][] operacionesMatrix = {
			   { 20000.00, 4.00 } // NO Exigible
			  ,{ 20000.00, 5.00 }
			  ,{ 20000.00, 6.00 }
		};
	
	@Test
	public void testAjustePagosProvision() {
		try {
			Contabilidad contabilidad = contabilidadManejador.guardarContabilidad();
			for (int i = 0; i < operacionesMatrix.length; i++) {
				
				System.out.println("Operacion: "+operacionesMatrix[i][0].longValue());
				Amortizaciones amortizaciones = (Amortizaciones) siafaManejador.findById(new AmortizacionesId(operacionesMatrix[i][1].longValue(), new Operaciones(operacionesMatrix[i][0].longValue())), Amortizaciones.class);
				CobrosAmortizacion cobrosAmortizacio = new CobrosAmortizacion(new CobrosAmortizacionId(new DetCobros(), amortizaciones));
				
				cobrosAmortizacio.setInteres(amortizaciones.getInteres());
				cobrosAmortizacio.setIva(amortizaciones.getIva());
				System.out.println("Operacion: "+cobrosAmortizacio.getIdOper());
				contabilidadManejador.ejecutarGeneradorContabilidad(contabilidad, (GuiableOperacion)cobrosAmortizacio, DireccionContable.ORDINARIO, Transaccion.PROV_INT_COBRO_VIG_NOEX.getId());
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	protected String[] getConfigLocations() {
		return new String[] { "/applicationContext-business-test.xml", "/applicationContext-business.xml", "/applicationContext-db.xml" };
	}

}
