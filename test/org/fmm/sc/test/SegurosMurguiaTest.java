package org.fmm.sc.test;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.sc.ServerClientException;
import org.fmm.sc.ws.WebServiceSClient;
import org.junit.Test;
import org.springframework.test.AbstractDependencyInjectionSpringContextTests;

import finanmadrid.beans.solicitud.MultiCotizacionMurguiaBean;
import finanmadrid.dominio.serverClients.ws.ServerClientLocator;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.ProveedorServicio;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.Servicios;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.TipoServicio;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.WSActions;
import finanmadrid.dominio.serverClients.ws.schema.murguia.AutosCotizaSeguro;
import finanmadrid.dominio.serverClients.ws.schema.murguia.AutosCotizaSeguroResponse;
import finanmadrid.dominio.serverClients.ws.schema.murguia.CotizacionRespuesta;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class SegurosMurguiaTest extends AbstractDependencyInjectionSpringContextTests {

	private static Log log = LogFactory.getLog(SegurosMurguiaTest.class);
	
	
	private ServerClientLocator serverClientLocator = (ServerClientLocator) getApplicationContext().getBean("serverClientLocator");
	
	
	@Test
	public void testObjectJaxB() throws ServerClientException {
		log.info("Testing WS String param...");
		
		try {

			AutosCotizaSeguro cotiza = new AutosCotizaSeguro();
			cotiza.setUsuario("CISE00001");
			cotiza.setClave("ciseguros01");
			cotiza.setValorFactura(800000);
			cotiza.setClaveVehiculo("198933");
			cotiza.setCodigoPostal("01090");
			cotiza.setDanoMaterial(5);
			cotiza.setEstatusVehiculo(465);
			cotiza.setFormaPago("Anual");
			cotiza.setPlazoPago(24);
			cotiza.setRamo(401);
			cotiza.setRoboTotal(10);
			cotiza.setTipoSumaAsegurada("ValorFactura");
			cotiza.setTipoVehiculo(1);
			cotiza.setUso(1);
			cotiza.setNumeroSolicitud("1000");
			
			
			WebServiceSClient webServiceClient = (WebServiceSClient) serverClientLocator.getService( Servicios.SEGUROS, TipoServicio.WEB_SERVICE, ProveedorServicio.MURGUIA);
			AutosCotizaSeguroResponse cotizaXMLResponse = (AutosCotizaSeguroResponse) webServiceClient.invocarServicio(WSActions.MURGUIA_COTIZA_SEGURO.getSoapAction(), cotiza, AutosCotizaSeguroResponse.class);
//			Document doc = webServiceClient.invocarServicio(WSActions.MURGUIA_COTIZA_SEGURO.getSoapAction(), cotiza);

			List<MultiCotizacionMurguiaBean> list = new ArrayList<MultiCotizacionMurguiaBean>();
			
			for (CotizacionRespuesta element : cotizaXMLResponse.getAutosCotizaSeguroResult().getCotizacionRespuesta()) {
				MultiCotizacionMurguiaBean bean = new MultiCotizacionMurguiaBean ();
				bean.setExceptionMessage(element.getExceptionMessage());
				bean.setPlan(element.getPlan());
				bean.setPrimaTotal(element.getPrimaTotal());
				bean.setCompaniaId(element.getCompaniaID());
				bean.setCompaniaNombre(element.getCompaniaNombre());
				bean.setNumeroSolicitud(element.getNumeroSolicitud());
				list.add(bean);
			}
			//log.info(cotizaXMLResponse.toString());
			log.info("fin....");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	
	
	
	@Override
	protected String[] getConfigLocations() {
		return new String[] { "/applicationContext-ws.xml","/applicationContext-db.xml" };
	}
}
