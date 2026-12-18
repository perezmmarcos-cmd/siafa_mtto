package finanmadrid.test.cierre;

import org.junit.Test;
import org.springframework.test.AbstractDependencyInjectionSpringContextTests;

import finanmadrid.constantes.ConstantesContable.DireccionContable;
import finanmadrid.constantes.ConstantesContable.Transaccion;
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
public class ProcesoProvisionInteresesAjusteMontoTest extends AbstractDependencyInjectionSpringContextTests {

	private ContabilidadService contabilidadManejador = (ContabilidadService) getApplicationContext().getBean("contabilidadManejador");
	
	private Double[][] operacionesMatrix = {
//			 { 13328.00 , 43.00, 255.94 , 1599.61 }
			
//			 {	13328.00	,	 44.00,	 16.30	,	 101.87	}
//			,{	13328.00	,	 43.00,	 229.05	,	 1431.55}
//			,{	13328.00	,	 45.00,	 0.45	,	 2.83	}
			
			 {	17723.00	,	 23.00	,	43.07	,	269.16	}

	};
	
	@Test
	public void testAjustePagosProvision() {
		try {
			Contabilidad contabilidad = contabilidadManejador.guardarContabilidad();
			for (int i = 0; i < operacionesMatrix.length; i++) {
				CobrosAmortizacion amortizacion = new CobrosAmortizacion();
				amortizacion.setId(new CobrosAmortizacionId(new DetCobros(operacionesMatrix[i][2].longValue()), new Amortizaciones(new AmortizacionesId(operacionesMatrix[i][1].longValue(), new Operaciones(operacionesMatrix[i][0].longValue())))));		
				
				amortizacion.setIva(operacionesMatrix[i][2]);
				amortizacion.setInteres(operacionesMatrix[i][3]);
				
				System.out.println("Operacion: "+amortizacion.getIdOper());
				contabilidadManejador.ejecutarGeneradorContabilidad(contabilidad, (GuiableOperacion)amortizacion, DireccionContable.ORDINARIO, Transaccion.PROV_INT_COBRO_VIG_EX.getId());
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
