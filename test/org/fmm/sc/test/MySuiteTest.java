package org.fmm.sc.test;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.sc.ServerClientException;
import org.fmm.sc.ws.WebServiceSClient;
import org.junit.Test;
import org.springframework.test.AbstractDependencyInjectionSpringContextTests;

import finanmadrid.dominio.serverClients.ws.ServerClientLocator;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.ProveedorServicio;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.Servicios;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.TipoServicio;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.WSActions;
import finanmadrid.dominio.serverClients.ws.schema.mySuite.RequestTransaction;
import finanmadrid.dominio.serverClients.ws.schema.mySuite.RequestTransactionResponse;
import finanmadrid.dominio.serverClients.ws.schema.mySuite.TransactionTag;
import finanmadrid.exceptions.FinanMadridException;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class MySuiteTest extends AbstractDependencyInjectionSpringContextTests {

	private static Log log = LogFactory.getLog(MySuiteTest.class);
	
	private ServerClientLocator serverClientLocator = (ServerClientLocator) getApplicationContext().getBean("serverClientLocator");
	
	@Test
	public void testXmlPlano() {
		log.info("Testing WS String param...");
		
		try {
//			WebServiceSClient webServiceClient = (WebServiceSClient) serverClientLocator.getService(Clientes.WS_MYSUITE);
//			webServiceClient.invocarServicio(SoapActions.MST_REQ_TRANSACTION.getSoapAction(), xmlEntrada_soap12(), RequestTransactionResponse.class);
			
			WebServiceSClient webServiceClient = (WebServiceSClient)  serverClientLocator.getService(Servicios.FACTURACION, TipoServicio.WEB_SERVICE, ProveedorServicio.MYSUITE);
			RequestTransactionResponse response = (RequestTransactionResponse) webServiceClient.invocarServicio(WSActions.MST_REQ_TRANSACTION.getSoapAction(), xmlEntrada_soap12(), RequestTransactionResponse.class);

			TransactionTag tag = response.getRequestTransactionResult();
			
			System.out.println("CODIGO DE RESPUESTA: "+tag.getResponse().getCode());
			System.out.println("Description : " + tag.getResponse().getDescription());
			System.out.println("Data1 : " + response.getRequestTransactionResult().getResponseData().getResponseData1());
			System.out.println("Data2: " + response.getRequestTransactionResult().getResponseData().getResponseData2());
			System.out.println("Data3 : " + response.getRequestTransactionResult().getResponseData().getResponseData3());
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
	@Test
	public void testObjectJaxB() throws ServerClientException,FinanMadridException {
		log.info("Testing WS Object param...");
		
		RequestTransaction requestTransaction = new RequestTransaction();
		requestTransaction.setRequestor("d47fdfe6-6035-409e-ac8a-492a472f42a6");
		requestTransaction.setTransaction("GET_DOCUMENT");
		requestTransaction.setCountry("MX");
		requestTransaction.setEntity("FME050125MS0");		
		requestTransaction.setUser("d47fdfe6-6035-409e-ac8a-492a472f42a6");
		requestTransaction.setUserName("MX.FME050125MS0.FINANMADRID");
		requestTransaction.setData1("B");
		requestTransaction.setData2("65613");
		requestTransaction.setData3("XML,PDF");

		WebServiceSClient webServiceClient = (WebServiceSClient)  serverClientLocator.getService(Servicios.FACTURACION, TipoServicio.WEB_SERVICE, ProveedorServicio.MYSUITE);
		RequestTransactionResponse response = (RequestTransactionResponse) webServiceClient.invocarServicio(WSActions.MST_REQ_TRANSACTION.getSoapAction(), requestTransaction, RequestTransactionResponse.class);
		
		TransactionTag tag = response.getRequestTransactionResult();
		
		System.out.println("CODIGO DE RESPUESTA: "+tag.getResponse().getCode());
		System.out.println("Description : " + tag.getResponse().getDescription());
		System.out.println("Data1 : " + response.getRequestTransactionResult().getResponseData().getResponseData1());
		System.out.println("Data2: " + response.getRequestTransactionResult().getResponseData().getResponseData2());
		System.out.println("Data3 : " + response.getRequestTransactionResult().getResponseData().getResponseData3());

	}
		
	
	private String xmlEntrada_soap12() {
		
		StringBuilder stringXml = new StringBuilder(); 
			
		stringXml.append("<RequestTransaction xmlns=\"http://www.fact.com.mx/schema/ws\">");
		stringXml.append("<Requestor>bf0d1842-809d-438b-b4d2-e4c7e971d28b</Requestor>");
		stringXml.append("<Transaction>GET_DOCUMENT</Transaction>");
		stringXml.append("<Country>MX</Country>");
		stringXml.append("<Entity>FME050125MS0</Entity>");
		stringXml.append("<User>bf0d1842-809d-438b-b4d2-e4c7e971d28b</User>");
		stringXml.append("<UserName>MX.FME050125MS0.user_finanmadrid</UserName>");
		stringXml.append("<Data1>B</Data1>");
		stringXml.append("<Data2>65613</Data2>");
		stringXml.append("<Data3>XML,PDF</Data3>");
		stringXml.append("</RequestTransaction>");
		
		return stringXml.toString();
	}
	
	@Override
	protected String[] getConfigLocations() {
		return new String[] { "/applicationContext-ws.xml","/applicationContext-db.xml"  };
	}
}
