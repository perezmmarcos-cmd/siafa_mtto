package org.fmm.sc.test;


import org.fmm.logger.RegistroTiempos;
import org.fmm.logger.impl.Log;
import org.fmm.logger.impl.LogFactory;
import org.fmm.sc.ServerClientException;
import org.fmm.sc.ws.WebServiceSClient;
import org.junit.Test;
import org.springframework.test.AbstractDependencyInjectionSpringContextTests;
import org.w3c.dom.Document;

import finanmadrid.dominio.serverClients.ws.ServerClientLocator;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.ProveedorServicio;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.Servicios;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.TipoServicio;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.WSActions;
import finanmadrid.dominio.serverClients.ws.schema.diebold.DocViewer;
import finanmadrid.dominio.serverClients.ws.schema.diebold.DocViewerResponse;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class DieboldTest extends AbstractDependencyInjectionSpringContextTests {

	private static Log log = LogFactory.getInstance(DieboldTest.class);
	
	
	private ServerClientLocator wsClientLocator = (ServerClientLocator) getApplicationContext().getBean("serverClientLocator");
	
	
//	@Test
//	public void testDeleteDcoumentos() throws ServerClientException {
//		log.info("Testing WS String param...");
//		DeleteDocumentID deleteDocument = new DeleteDocumentID();
//		deleteDocument.setDocId("59962");
//		try {
//			WebServiceSClient webServiceClient = (WebServiceSClient) wsClientLocator.getService(Servicios.DOCUMENTOS, TipoServicio.WEB_SERVICE, ProveedorServicio.DIEBOLD);
//			DeleteDocumentIDResponse deleteDocumentResponse = (DeleteDocumentIDResponse) webServiceClient.invocarServicio(WSActions.DBL_DELETE_DOCUMENT_ID.getSoapAction(), deleteDocument, DeleteDocumentIDResponse.class);
//			log.info(deleteDocumentResponse.getDeleteDocumentIDResult());
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}
	

//	@Test
//	public void testGetDocumentListDcoumentosSoap() throws ServerClientException {
//		log.info("Testing WS String param...");
//		GetDocumentList getDocumentList = new GetDocumentList();
//		getDocumentList.setCONTRATO("84688");
//		getDocumentList.setRFC("GOAR810313UZA");
//		
//		try {
//			WebServiceSClient webServiceClient = (WebServiceSClient) wsClientLocator.getService(Servicios.DOCUMENTOS, TipoServicio.WEB_SERVICE, ProveedorServicio.DIEBOLD);
////			GetDocumentListResponse getDocumentListResponse = (GetDocumentListResponse) webServiceClient.invocarServicio(WSActions.DBL_GET_DOCUMENT_LIST.getSoapAction(), getDocumentList, GetDocumentListResponse.class);
//			Document doc = webServiceClient.invocarServicio(WSActions.DBL_GET_DOCUMENT_LIST.getSoapAction(), getDocumentList);
//			
//			NodeList nodesError = doc.getElementsByTagName("NewDataSet");
//			NodeList nodos = doc.getElementsByTagName("document");
////			log.info(getDocumentListResponse.getGetDocumentListResult());
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}
	
	
	@Test
	public void testDocViewerDcoumentosSoap() throws ServerClientException {
		
		log.info("Testing WS String param...");
		DocViewer docViewer = new DocViewer();
		docViewer.setIdDoc("165483");
		
		try {
			for (int i = 0; i < 10; i++) {
				RegistroTiempos reg = new RegistroTiempos("Documento transmitido", "WSC");
				
					WebServiceSClient webServiceClient = (WebServiceSClient) wsClientLocator.getService(Servicios.DOCUMENTOS, TipoServicio.WEB_SERVICE, ProveedorServicio.DIEBOLD);
					DocViewerResponse docViewerResponse = (DocViewerResponse) webServiceClient.invocarServicio(WSActions.DBL_DOC_VIEWER.getSoapAction(), docViewer, DocViewerResponse.class);
					Document doc = webServiceClient.invocarServicio(WSActions.DBL_DOC_VIEWER.getSoapAction(), docViewer);
				reg.imprimir();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
//	@Test
//	public void testDocViewerDcoumentosPost() throws ServerClientException {
//		log.info("Testing WS String param...");
//		try {
//			Map<String,String> parametrosMap = new HashMap<String,String>();
//			
//			parametrosMap.put("idDoc", "165483");
//		
//			WebServiceSClient webServiceClient = (WebServiceSClient) wsClientLocator.getService(Servicios.DOCUMENTOS, TipoServicio.WEB_SERVICE, ProveedorServicio.DIEBOLD);
//			Document docXML = webServiceClient.invocarServicioPost(WSActions.DBL_DOC_VIEWER.getPostMethod(), parametrosMap);
//			
//			NodeList nodos = docXML.getElementsByTagName("FILE");
//			
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}
	
//	@Test
//	public void testImportDcoumentosSoap() throws ServerClientException {
//		log.info("Testing WS String param...");
//		ImportDocument importDocument = new ImportDocument();
//		importDocument.setSFileName("");
//		importDocument.setXmlAtt("");
//		
//		try {
//			WebServiceSClient webServiceClient = (WebServiceSClient) wsClientLocator.getService(Servicios.DOCUMENTOS, TipoServicio.WEB_SERVICE, ProveedorServicio.DIEBOLD);
//			ImportDocumentResponse importDocumentResponse = (ImportDocumentResponse) webServiceClient.invocarServicio(WSActions.DBL_IMPORT_DOCUMENT.getSoapAction(), importDocument, ImportDocumentResponse.class);
//			log.info(importDocumentResponse.getImportDocumentResult());
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}
//	
//	
//	@Test
//	public void testImportDcoumentosPost() throws ServerClientException {
//		log.info("Testing WS String param...");
//		try {
//			Map<String,String> parametrosMap = new HashMap<String,String>();
//			
//			parametrosMap.put("sFileName", "");
//			parametrosMap.put("xmlAtt", String.format("<Datos><cod_docum>%s</cod_docum><rfc>%s</rfc><tipo_doc>%s</tipo_doc></Datos>", "", "", ""));
//		
//			WebServiceSClient webServiceClient = (WebServiceSClient) wsClientLocator.getService(Servicios.DOCUMENTOS, TipoServicio.WEB_SERVICE, ProveedorServicio.DIEBOLD);
//			Document doc = webServiceClient.invocarServicioPost(WSActions.DBL_GET_DOCUMENT_LIST.getSoapAction(), parametrosMap);
//			
//			NodeList nodesError = doc.getElementsByTagName("NewDataSet");
//			NodeList nodos = doc.getElementsByTagName("document");
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}
	
	@Override
	protected String[] getConfigLocations() {
		return new String[] { "/applicationContext-ws.xml","/applicationContext-business.xml","/applicationContext-db.xml" };
	}
}
