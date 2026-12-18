package finanmadrid.dominio.documentos;

import java.io.IOException;
import java.net.MalformedURLException;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.sc.ServerClientException;
import org.fmm.sc.ws.WebServiceSClient;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.serverClients.ws.ServerClientLocator;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.ProveedorServicio;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.Servicios;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.TipoServicio;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.WSActions;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.documentos.cibanco.DocumentoAltaCIBReq;
import finanmadrid.persistencia.pojo.documentos.cibanco.DocumentoAltaCIBResp;
import finanmadrid.persistencia.pojo.documentos.cibanco.ListaDocumentosCIBResp;
import finanmadrid.persistencia.pojo.documentos.cibanco.ParametrosListaDocsCIBReq;
import finanmadrid.persistencia.pojo.documentos.cibanco.ParametrosRecuperaDocCIBReq;
import finanmadrid.persistencia.pojo.documentos.cibanco.RecuperaDocCIBResp;
import finanmadrid.persistencia.pojo.pucBuc.DatosClienteAltaPUCReq;
import finanmadrid.persistencia.servicios.FilterService;
import hildebrando.framework.security.CadenaB64;

public class DocumentosWsManejador extends SiafaManejador implements DocumentosWsService {
	private static Log log = LogFactory.getLog(DocumentosWsManejador.class);
	private ServerClientLocator serverClientLocator;
	private FilterService filterService;
	
	String ALIAS_CERT ="pucbuc";

	public DocumentoAltaCIBResp subirDocumento(DocumentoAltaCIBReq datosAlta) throws FinanMadridException, ServerClientException {
		log.debug("Consultando expedientes...");

		DocumentoAltaCIBResp resultado=new DocumentoAltaCIBResp();

		WebServiceSClient webServiceClient = (WebServiceSClient) serverClientLocator.getService(Servicios.DOCUMENTOS_CIBANCO,TipoServicio.WEB_SERVICE, ProveedorServicio.CIBANCO);

		ObjectMapper mapper = new ObjectMapper();
		String request=null;
		try {
			request= mapper.writeValueAsString(datosAlta);
			//				request = mapper.writeValueAsString(parametrosMap);
		} catch (JsonProcessingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}


		String metodo = WSActions.CIB_GUARDA_DOC.getPostMethod();
		String respuesta="";
		try {

					respuesta = webServiceClient.invocarServicioPuc(metodo,null,"application/json",request,null,"POST");

					ObjectMapper objectMapper = new ObjectMapper();
					objectMapper.configure(  DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

					resultado = objectMapper.readValue(respuesta, DocumentoAltaCIBResp.class);
					Map<String, Object> map = objectMapper.readValue(respuesta, Map.class);
					System.out.println("");
					//				if(resultado.getError()!=null&&resultado.getError().intValue()!=200){
					//					
					//					throw new FinanMadridException("Error en consulta de cliente:"+
					//							 resultado.getMsg());
					//				}
					//				if(resultado.getDatos()!=null){
					//						System.out.println(resultado.toString());
					//				}
		} catch (MalformedURLException e) {
			System.out.println("Excepcion(MUE) en llamado a WS:\n"
					+ e.getMessage());
			e.printStackTrace();

		} catch (IOException e) {
			System.out.println("Excepcion(IOE) en llamado a WS:\n"
					+ e.getMessage());

		} catch (Exception e) {
			System.out.println("Excepcion(Exc) en llamado a WS:"
					+ e.getMessage());
			e.printStackTrace();
		} 
		return resultado;

	}
	public ListaDocumentosCIBResp consultarDocumentos(ParametrosListaDocsCIBReq parametros) throws FinanMadridException, ServerClientException {
		log.debug("Consultando expedientes...");
		
			ListaDocumentosCIBResp resultado=new ListaDocumentosCIBResp();
			DatosClienteAltaPUCReq  info =new DatosClienteAltaPUCReq();
			
			WebServiceSClient webServiceClient = (WebServiceSClient) serverClientLocator.getService(Servicios.DOCUMENTOS_CIBANCO,TipoServicio.WEB_SERVICE, ProveedorServicio.CIBANCO);
			
			ObjectMapper mapper = new ObjectMapper();
			String request=null;
			try {
				request = mapper.writeValueAsString(parametros);
			} catch (JsonProcessingException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

				
			String metodo = WSActions.CIB_LISTA_X_SOLICITUD.getPostMethod();
			String respuesta="";
			try {
				
				respuesta = webServiceClient.invocarServicioPuc(metodo,null,"application/json",request,null,"POST");
				
				ObjectMapper objectMapper = new ObjectMapper();
//				objectMapper.configure(  DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
				
				
				resultado = objectMapper.readValue(respuesta, ListaDocumentosCIBResp.class);
				Map<String, Object> map = objectMapper.readValue(respuesta, Map.class);
				
//				if(resultado.getError()!=null&&resultado.getError().intValue()!=200){
//					
//					throw new FinanMadridException("Error en consulta de cliente:"+
//							 resultado.getMsg());
//				}
//				if(resultado.getDatos()!=null){
//						System.out.println(resultado.toString());
//				}
			} catch (MalformedURLException e) {
				System.out.println("Excepcion(MUE) en llamado a WS:\n"
						+ e.getMessage());
				e.printStackTrace();

			} catch (IOException e) {
				System.out.println("Excepcion(IOE) en llamado a WS:\n"
						+ e.getMessage());
				
			} catch (Exception e) {
				System.out.println("Excepcion(Exc) en llamado a WS:"
						+ e.getMessage());
				e.printStackTrace();
			} 
			return resultado;

	}
	public RecuperaDocCIBResp recuperarDocumento(ParametrosRecuperaDocCIBReq parametros) throws FinanMadridException, ServerClientException {
		log.debug("recuperando documento...");
		
		RecuperaDocCIBResp resultado=new RecuperaDocCIBResp();
			
		WebServiceSClient webServiceClient = (WebServiceSClient) serverClientLocator.getService(Servicios.DOCUMENTOS_CIBANCO,TipoServicio.WEB_SERVICE, ProveedorServicio.CIBANCO);
		
		ObjectMapper mapper = new ObjectMapper();
		String request=null;
		try {
			request = mapper.writeValueAsString(parametros);
		} catch (JsonProcessingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

			
		String metodo = WSActions.CIB_RECUPERA_DOC.getPostMethod();
		String respuesta="";
		try {
			
			 respuesta = webServiceClient.invocarServicioPuc(metodo,null,"application/json",request,null,"POST");
			
			ObjectMapper objectMapper = new ObjectMapper();
//			objectMapper.configure(  DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
			
			
			resultado = objectMapper.readValue(respuesta, RecuperaDocCIBResp.class);
			Map<String, Object> map = objectMapper.readValue(respuesta, Map.class);
			
			} catch (MalformedURLException e) {
				System.out.println("Excepcion(MUE) en llamado a WS:\n"
						+ e.getMessage());
				e.printStackTrace();

			} catch (IOException e) {
				System.out.println("Excepcion(IOE) en llamado a WS:\n"
						+ e.getMessage());
				
			} catch (Exception e) {
				System.out.println("Excepcion(Exc) en llamado a WS:"
						+ e.getMessage());
				e.printStackTrace();
			} 
 			return resultado;

	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	
	public void setServerClientLocator(ServerClientLocator serverClientLocator) {
		this.serverClientLocator = serverClientLocator;
	}
}