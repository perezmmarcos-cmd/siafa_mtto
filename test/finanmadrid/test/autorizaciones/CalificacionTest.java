package finanmadrid.test.autorizaciones;

import org.junit.Test;
import org.springframework.test.AbstractDependencyInjectionSpringContextTests;

import finanmadrid.constantes.AutorizacionesConstantes;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.dominio.autorizaciones.detalleSolicitud.CalificarIndicePerfil;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;

/**
 * 
 * @author amarroqu
 */
public class CalificacionTest extends AbstractDependencyInjectionSpringContextTests {
	
//	private CatalogosManejador catalogosManejador = new CatalogosManejador();
	
//	@Test
//	public void testCatalogos() throws FinanMadridException {
//		List<ClaveDescripcion> catalogoList = catalogosManejador.getCatalogoComoClaveDescripcion(CatCausasCancelacion.class, CatCausasCancelacionExt.ID, CatCausasCancelacionExt.DESCRIPCION);
//		catalogoList.size();
//		
//		List<NombreValor> catalogoNList = catalogosManejador.getCatalogoComoNombreValor(CatCausasCancelacion.class, CatCausasCancelacionExt.ID, CatCausasCancelacionExt.DESCRIPCION,Order.asc(CatCausasCancelacionExt.DESCRIPCION));
//		catalogoNList.size();
//	}
	
	@Test
	public void testValidacionCambioEstatusPorPerfil() throws FinanMadridException,ValidationException {
//		ClaveDescIndex descripcionIndice = SingleCatParametros.getInstance().getDatos("COORD_COMERCIAL");
//		SingleCatParametros.getInstance().getDatosCoordComercial();
//;		
		EstatusOperacion estatusActual = EstatusOperacion.INGRESADA;
		EstatusOperacion estatusObjetivo = EstatusOperacion.APROBADO;
		
//		if (AutorizacionesConstantes.MATRIZ_ESTATUS_PERFIL[descripcionIndice.getIndex()][estatusActual.getIndexValidacion()][estatusObjetivo.getIndexValidacion()]){
//			System.out.println("Un "+descripcionIndice.getDescripcion()+" SI puede cambiar una solicitud "+estatusActual.name()+" a "+estatusObjetivo.name()+"");
//		} else {
//			System.out.println("Un "+descripcionIndice.getDescripcion()+" NO puede cambiar una solicitud "+estatusActual.name()+" a "+estatusObjetivo.name()+"");
//		}

		Long cvePerfil_coord_comercial = 113L;
		if (AutorizacionesConstantes.MATRIZ_ESTATUS_PERFIL[CalificarIndicePerfil.obtieneIndice(cvePerfil_coord_comercial)][estatusActual.getIndexValidacion()][estatusObjetivo.getIndexValidacion()]){
			System.out.println("Un "+"COORDINADOR_COMERCIAL"+" SI puede cambiar una solicitud "+estatusActual.name()+" a "+estatusObjetivo.name()+"");
		} else {
			System.out.println("Un "+"COORDINADOR_COMERCIAL"+" NO puede cambiar una solicitud "+estatusActual.name()+" a "+estatusObjetivo.name()+"");
		}

	}
	
	@Override
	protected String[] getConfigLocations() {
//		return null;
		return new String[] { "/applicationContext-parametros.xml", "/applicationContext-logger.xml","/applicationContext-business.xml", "/applicationContext-db.xml" };
	}
}
