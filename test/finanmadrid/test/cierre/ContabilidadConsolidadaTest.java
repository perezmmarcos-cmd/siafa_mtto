package finanmadrid.test.cierre;

import org.junit.Test;
import org.springframework.test.AbstractDependencyInjectionSpringContextTests;

import finanmadrid.constantes.ConstantesContable.ProcesosContables;
import finanmadrid.dominio.SiafaService;
import finanmadrid.dominio.contabilidad.AsientosTxtService;
import finanmadrid.dominio.contabilidad.ExtraccionContableService;
import finanmadrid.persistencia.pojo.CatProcesos;

/**
 * 
 * @author amarroqu
 * 
 */
public class ContabilidadConsolidadaTest extends AbstractDependencyInjectionSpringContextTests {

	private SiafaService siafaManejador = (SiafaService) getApplicationContext().getBean("siafaManejador");
	private AsientosTxtService asientosTxtManejador = (AsientosTxtService) getApplicationContext().getBean("asientosTxtManejador");
	private ExtraccionContableService extraccionContableManejador = (ExtraccionContableService) getApplicationContext().getBean("extraccionContableManejador");
	
	
	
	/**
	 * 
	 */
	@SuppressWarnings("unchecked")
	@Test
	public void testAjustePagosProvision() {
		
		try {
			
			CatProcesos proceso = (CatProcesos)siafaManejador.findById(ProcesosContables.PAGO_DE_COMISIONES.getId(), CatProcesos.class);
			String usuario = "SOPORTEPRO";
//			List<VwLayoutContables> actividadesList = (List<VwLayoutContables>)siafaManejador.findByProperties(VwLayoutContables.class,"idContable = ?",8911526L);
	
//			ContableRptBean contableRptBean = new ContableRptBean(forma.getCboTransaccion(), forma.getTxtContrato(), forma.getCboTipoProceso(), forma.getCboBanco(), forma.getCboTipoCobro(), Parser.mkDate(forma.getTxtFechaInicio()), Parser.mkDate(forma.getTxtFechaFin()), forma.getCboPeriodo());
//			List<VwLayoutContables> actividadesList = extraccionContableManejador.queryLayoutContable(TipoCarteras.CIBANCO.getIdCartera(), bean, tipoPersona, relacionAsientosConSci, datosXcliente, tipoCartera);
//			asientosTxtManejador.guardarAsientosEnTxt(actividadesList, proceso, usuario);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	@Override
	protected String[] getConfigLocations() {
		return new String[] { "/applicationContext-business-test.xml", "/contabilidad/applicationContext-business-contabilidad.xml", "/applicationContext-business.xml", "/applicationContext-db.xml" };
	}

}
