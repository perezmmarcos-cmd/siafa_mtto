package finanmadrid.test.cierre;

import org.junit.Test;
import org.springframework.test.AbstractDependencyInjectionSpringContextTests;

import finanmadrid.constantes.ConstantesContable.DireccionContable;
import finanmadrid.dominio.SiafaService;
import finanmadrid.dominio.contabilidad.ContabilidadService;
import finanmadrid.dominio.procesos.contables.GuiableOperacion;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.AmortizacionesId;
import finanmadrid.persistencia.pojo.Contabilidad;
import finanmadrid.persistencia.pojo.Operaciones;

/**
 * 
 * @author amarroqu
 * 
 */
public class ProcesoDia6AjusteTest extends AbstractDependencyInjectionSpringContextTests {

	private SiafaService siafaManejador = (SiafaService) getApplicationContext().getBean("siafaManejador");
	private ContabilidadService contabilidadManejador = (ContabilidadService) getApplicationContext().getBean("contabilidadManejador");
	
	private Integer[][] operacionesMatrix = {
			  { 20000, 4,120,1 } //exigible			  
			  ,{ 20000, 5,120,1 } //exigible
			  ,{ 20000, 6,120,1 } //exigible
 

			  
	};
	
	@Test
	public void testAjustePagosProvision() {
		try {
			Contabilidad contabilidad = contabilidadManejador.guardarContabilidad();
			System.out.println("contabilidad: " + contabilidad.getIdContabilidad());
			for (int i = 0; i < operacionesMatrix.length; i++) {
				Amortizaciones amortizacion = (Amortizaciones) siafaManejador.findById(new AmortizacionesId(operacionesMatrix[i][1].longValue(), new Operaciones(operacionesMatrix[i][0].longValue())),Amortizaciones.class);				
				amortizacion.setAmortizacion(amortizacion.getAmortizacion() + amortizacion.getExtra());
				
				System.out.println("Operacion: \t"+amortizacion.getIdOper()+"\t,\t"+amortizacion.getNumeroRecibo()+"\t,\t"+amortizacion.getAmortizacion());
								
				contabilidadManejador.ejecutarGeneradorContabilidad(contabilidad, (GuiableOperacion)amortizacion, DireccionContable.findDireccion(operacionesMatrix[i][3].longValue()), operacionesMatrix[i][2].longValue());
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
