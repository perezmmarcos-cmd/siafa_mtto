package finanmadrid.test.archivos;

import org.fmm.archivos.TipoArchivo;
import org.fmm.archivos.excel.ArchivoXlsHoja;
import org.fmm.archivos.excel.ArchivoXlsPlantilla;
import org.junit.Test;
import org.springframework.test.AbstractDependencyInjectionSpringContextTests;

import finanmadrid.dominio.SiafaService;

/**
 * 
 * @author amarroqu
 * 
 */
public class ArchivosTest extends AbstractDependencyInjectionSpringContextTests {

	private SiafaService siafaManejador = (SiafaService) getApplicationContext().getBean("siafaManejador");
	
	
	@Test
	public void testAgregar() {
		try {
			ArchivoXlsHoja hoja = new ArchivoXlsHoja(2L, new TipoArchivo(1L), "asd2", "asd2");
			
			hoja.setArchivoXlsPlantilla(new ArchivoXlsPlantilla(1L));
			hoja.setClase("ffff1");
			hoja.setColumnas((short)4);
			hoja.setContenido("ddd2");
			hoja.setEncabezado("asd2");
			hoja.setNumFilasEncabezado((short)3);
			hoja.setTitulo("fff2");
			
			siafaManejador.guardar(hoja);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	@Test
	public void testEliminar() {
		try {
			
			ArchivoXlsHoja hoja = (ArchivoXlsHoja) siafaManejador.findById(2l, ArchivoXlsHoja.class);
			siafaManejador.eliminar(hoja);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	protected String[] getConfigLocations() {
		return new String[] { "/applicationContext-business-test.xml", "/applicationContext-business.xml", "/applicationContext-db.xml" };
	}

}
