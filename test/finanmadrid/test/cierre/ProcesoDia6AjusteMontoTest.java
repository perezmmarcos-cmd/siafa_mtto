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
public class ProcesoDia6AjusteMontoTest extends AbstractDependencyInjectionSpringContextTests {

	private SiafaService siafaManejador = (SiafaService) getApplicationContext().getBean("siafaManejador");
	private ContabilidadService contabilidadManejador = (ContabilidadService) getApplicationContext().getBean("contabilidadManejador");
	
	private Double[][] operacionesMatrix = {
		
			//Reversos
			
			//CIBANCO
//			{ 9287.00, 55.00,120.00,2.00,216.44,0.00}		  			
			
			
			//Finanmadrid
//			,{ 18641.00, 2.00,120.00,2.00,620.58,0.00}
//			{ 18752.00, 1.00,120.00,2.00,4530.06,7184.13}
//			,{ 18229.00, 5.00,120.00,2.00,2448.05,4040.95}
//			,{ 18444.00, 3.00,120.00,2.00,5303.08,6907.42}
			
			
			{ 20700.00, 3.00,120.00,1.00,140.01,673.99 }

			  
	};
	
	@Test
	public void testAjustePagosProvision() {
		try {
			Contabilidad contabilidad = contabilidadManejador.guardarContabilidad();
			System.out.println("contabilidad: " + contabilidad.getIdContabilidad());
			for (int i = 0; i < operacionesMatrix.length; i++) {
				Amortizaciones amortizacion = new Amortizaciones(new AmortizacionesId(operacionesMatrix[i][1].longValue(), new Operaciones(operacionesMatrix[i][0].longValue())));				
				amortizacion.setAmortizacion(0.00);
				amortizacion.setInteres(operacionesMatrix[i][4]);
				amortizacion.setIva(operacionesMatrix[i][5]);
				
				System.out.println("Operacion: \t"+amortizacion.getIdOper()+"\t,\t"+amortizacion.getNumeroRecibo()+"\t,\t"+amortizacion.getInteres());
								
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
