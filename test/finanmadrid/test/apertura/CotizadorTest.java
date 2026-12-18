package finanmadrid.test.apertura;

import org.junit.Test;
import org.springframework.test.AbstractDependencyInjectionSpringContextTests;

import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.apertura.DatosGeneralesManejador;

public class CotizadorTest extends AbstractDependencyInjectionSpringContextTests{

	
	@Test
	public void testCorreo() throws Exception {
		DatosGeneralesManejador datosGeneralesManejador = new DatosGeneralesManejador();
		datosGeneralesManejador.tieneCorreo(25442L, 45L, TipoPersona.FISICA);
	}
	
	
	@Override
	protected String[] getConfigLocations() {
		return null;
	}

}
