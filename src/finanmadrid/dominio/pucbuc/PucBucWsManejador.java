package finanmadrid.dominio.pucbuc;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.net.ssl.SSLHandshakeException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.sc.ServerClientException;
import org.fmm.sc.Servicio;
import org.fmm.sc.ws.WebServiceSClient;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoPersonaSolicitud;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.pld.WSPldService;
import finanmadrid.dominio.serverClients.ws.ServerClientLocator;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.ProveedorServicio;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.Servicios;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.TipoServicio;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.WSActions;
import finanmadrid.dominio.telefonos.TelefonosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.apertura.ConsultaPucBucSqlFilter;
import finanmadrid.persistencia.filters.solicitud.solicitantes.SolicitantesFisicosSqlFilter;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatPersonas;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatfTBitPld;
import finanmadrid.persistencia.pojo.FmatfTcatClasificacionRies;
import finanmadrid.persistencia.pojo.FmatfTpldValidacion;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.SqlDatosPucBuc;
import finanmadrid.persistencia.pojo.VwSolicitanteFisico;
import finanmadrid.persistencia.pojo.pucBuc.Correo;
import finanmadrid.persistencia.pojo.pucBuc.CorreoTerc;
import finanmadrid.persistencia.pojo.pucBuc.DatosClienteAltaPUCReq;
import finanmadrid.persistencia.pojo.pucBuc.DatosClienteAltaPucResp;
import finanmadrid.persistencia.pojo.pucBuc.DatosClientePucResp;
import finanmadrid.persistencia.pojo.pucBuc.DatosContenidoDocPucResp;
import finanmadrid.persistencia.pojo.pucBuc.DatosDocumentoPucResp;
import finanmadrid.persistencia.pojo.pucBuc.DatosPersonaPucResp;
import finanmadrid.persistencia.pojo.pucBuc.DomiPersona;
import finanmadrid.persistencia.pojo.pucBuc.Domicilio;
import finanmadrid.persistencia.pojo.pucBuc.DomicilioPUC;
import finanmadrid.persistencia.pojo.pucBuc.DomicilioTerc;
import finanmadrid.persistencia.pojo.pucBuc.Empleo;
import finanmadrid.persistencia.pojo.pucBuc.ErrorPuc;
import finanmadrid.persistencia.pojo.pucBuc.PaginaWeb;
import finanmadrid.persistencia.pojo.pucBuc.Pep;
import finanmadrid.persistencia.pojo.pucBuc.RelacioneWeb;
import finanmadrid.persistencia.pojo.pucBuc.ResultDatosCliente;
import finanmadrid.persistencia.pojo.pucBuc.Telefono;
import finanmadrid.persistencia.pojo.pucBuc.TelefonoTerc;
import finanmadrid.persistencia.pojo.pucBuc.Tercero;
import finanmadrid.persistencia.pojo.pucBuc.TerceroPers;
import finanmadrid.persistencia.pojo.pucBuc.TokenPucRes;
import finanmadrid.persistencia.pojo.pucBuc.creditos.Credito;
import finanmadrid.persistencia.pojo.pucBuc.creditos.Identificacion;
import finanmadrid.persistencia.pojo.pucBuc.creditos.InformacionCredito;
import finanmadrid.persistencia.pojo.pucBuc.creditos.Origen;
import finanmadrid.persistencia.pojo.pucBuc.creditos.Procedencia;
import finanmadrid.persistencia.servicios.FilterService;
import hildebrando.framework.security.CadenaB64;

public class PucBucWsManejador extends SiafaManejador implements PucBucWsService {
	private static Log log = LogFactory.getLog(PucBucWsManejador.class);
	private ServerClientLocator serverClientLocator;
	
	private FilterService filterService;
	private ConsultasPucBucManejador consultasPucBucManejador;
	private TelefonosService telefonosManejador;
	private WSPldService wsPldManejador;
	
	String ALIAS_CERT ="pucbuc";
	public void consultarPucBuc1(Long idProsOper) throws FinanMadridException {
		log.debug("consultarPucBuc1 "+idProsOper+"...");
		try {
			
			System.out.println("En construccion...");
			consultasPucBucManejador.consultarGenero(9984L);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultarPucBuc1");
		}
	}
		
	
	public DatosClientePucResp consultarCliente(Map<String,String> parametrosMap, String token) throws FinanMadridException, ServerClientException {
		log.debug("Consultando expedientes...");
		DatosClientePucResp resultado=new DatosClientePucResp();
		try {	
			WebServiceSClient webServiceClient = (WebServiceSClient) serverClientLocator.getService(Servicios.PUC, TipoServicio.WEB_SERVICE, ProveedorServicio.CIBANCO);
			
			SolicitantesFisicosSqlFilter solicitantesSqlFilter = new SolicitantesFisicosSqlFilter(new Long(parametrosMap.get("IdProsOper")),Rol.TITULAR.getIdLong());
			
			List<VwSolicitanteFisico> solicitantesList = (List<VwSolicitanteFisico>) filterService.findBySqlFilter(solicitantesSqlFilter);
			String idPuc =null;
			if(solicitantesList.size()>0){
				parametrosMap.put("apellPaterno", solicitantesList.get(0).getId().getFisica().getPaterno());
				parametrosMap.put("apellMaterno", solicitantesList.get(0).getId().getFisica().getMaterno());
				parametrosMap.put("nombre", solicitantesList.get(0).getId().getFisica().getNombre());
				parametrosMap.put("rfc", solicitantesList.get(0).getId().getFisica().getRfc());
			}
			String sToken=null;
			String postMethod= WSActions.GENERAR_TOKEN.getPostMethod();
			
			for (Map.Entry<String, String> item : parametrosMap.entrySet()) {
				String key = URLEncoder.encode(item.getKey(), "UTF-8");
				String value = URLEncoder.encode(item.getValue(), "UTF-8");

				if ("token".equals(item.getKey())) {
					sToken = String.valueOf(item.getValue());
				} else {
					if (!postMethod.contains("?")) {
						postMethod += "?" + key + "=" + value;
					} else {
						postMethod += "&" + key + "=" + value;
					}
				}
			}
			
			String respuesta = webServiceClient.invocarServicioPuc(postMethod,ALIAS_CERT,"application/x-www-form-urlencoded",null,sToken,"GET");
			
			ObjectMapper objectMapper = new ObjectMapper();
			resultado = objectMapper.readValue(respuesta, DatosClientePucResp.class);
//			resultado=invocarServicioPBConsultarCte(WSActions.CONSULTAR_CLIENTE.getPostMethod(), parametrosMap, webServiceClient.getAccesoServidor() );
			if(resultado.getError()!=null&&resultado.getError().getCode().intValue()!=0){
				
				throw new FinanMadridException("Error en consulta de cliente:"+
						 resultado.getError().getMessage());
			}
			if(resultado.getResult()!=null){
				for (ResultDatosCliente elemento:resultado.getResult()){
					System.out.println(elemento.toString());
					
				}
			}
		} catch (MalformedURLException e) {
			System.out.println("Excepcion(MUE) en llamado a WS:\n"
					+ e.getMessage());
			e.printStackTrace();

		}catch (IOException e) {
			System.out.println("Excepcion(IOE) en llamado a WS:\n"
					+ e.getMessage());
			
		} catch (Exception e) {
			System.out.println("Excepcion(Exc) en llamado a WS:"
					+ e.getMessage());
			e.printStackTrace();
		} finally {
			
			return resultado;
		} 

	}
	public DatosDocumentoPucResp consultarDocumentos(String token,String solicitud, Long idUsuario) throws FinanMadridException, ServerClientException {
		log.debug("Consultando expedientes...");
		
			DatosDocumentoPucResp resultado=new DatosDocumentoPucResp();
			//DatosClienteAltaPUCReq  info =new DatosClienteAltaPUCReq();;
			
			WebServiceSClient webServiceClient = (WebServiceSClient) serverClientLocator.getService(Servicios.PUC, TipoServicio.WEB_SERVICE, ProveedorServicio.CIBANCO);
			
			SolicitantesFisicosSqlFilter solicitantesSqlFilter = new SolicitantesFisicosSqlFilter(new Long(solicitud),Rol.TITULAR.getIdLong());
			
			List<VwSolicitanteFisico> solicitantesList = (List<VwSolicitanteFisico>) filterService.findBySqlFilter(solicitantesSqlFilter);
			String idPuc =null;
			if(solicitantesList.size()>0){
				if(solicitantesList.get(0).getId().getFisica()!=null){
					if(solicitantesList.get(0).getId().getFisica().getIdPuc() != null){
						idPuc = solicitantesList.get(0).getId().getFisica().getIdPuc().toString();
					}
				}
				else{
					return null;
				}
			}
				
			String metodo = WSActions.CONSULTAR_DOCS.getPostMethod()+"/170430/1464";
			
			if(idPuc!=null && !"".equals(idPuc))
				metodo = WSActions.CONSULTAR_DOCS.getPostMethod()+"/" +idPuc+"/" + idUsuario;
			try {
			
				String respuesta = webServiceClient.invocarServicioPuc(metodo,ALIAS_CERT,"application/x-www-form-urlencoded",null,token,"GET");
				
				ObjectMapper objectMapper = new ObjectMapper();
				resultado = objectMapper.readValue(respuesta, DatosDocumentoPucResp.class);
				
				
	//			resultado=invocarServicioPBConsultarDocumentos(
	//					metodo, 
	//					token, webServiceClient.getAccesoServidor());
				if(resultado.getError()!=null&&resultado.getError().getCode().intValue()!=0){
					
	//				throw new FinanMadridException("Error en consulta de cliente:"+
	//						 resultado.getError().getMessage());
				}
				if(resultado.getResult()!=null){
						System.out.println(resultado.toString());
				}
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
				//e.printStackTrace();
			} 
			return resultado;

	}
	public DatosContenidoDocPucResp recuperarDocumento(String token,String idPUC, String idDoc,String idUsuario) throws FinanMadridException, ServerClientException {
		log.debug("recuperando documento...");
		
		DatosContenidoDocPucResp resultado=new DatosContenidoDocPucResp();
			
			WebServiceSClient webServiceClient = (WebServiceSClient) serverClientLocator.getService(Servicios.PUC, TipoServicio.WEB_SERVICE, ProveedorServicio.CIBANCO);
			
			String metodo = WSActions.RECUPERA_DOC.getPostMethod()+"/"+idPUC+"/"+idDoc+"/"+idUsuario;
			try{
				String respuesta = webServiceClient.invocarServicioPuc(metodo,ALIAS_CERT,"application/x-www-form-urlencoded",null,token,"GET");
				
				ObjectMapper objectMapper = new ObjectMapper();
				resultado = objectMapper.readValue(respuesta, DatosContenidoDocPucResp.class);
				
				resultado=invocarServicioPBrecuperaDocumento(metodo, token, webServiceClient.getAccesoServidor());
				
				if(resultado.getError()!=null&&resultado.getError().getCode().intValue()!=0){
					
	//				throw new FinanMadridException("Error en consulta de cliente:"+
	//						 resultado.getError().getMessage());
				}
				if(resultado.getResult()!=null){
						System.out.println(resultado.toString());
				}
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
	public DatosPersonaPucResp consultarPersona(String token,String solicitud) throws FinanMadridException, ServerClientException {
		log.debug("Consultando expedientes...");
		DatosPersonaPucResp resultado=new DatosPersonaPucResp();
			DatosClienteAltaPUCReq  info =new DatosClienteAltaPUCReq();
			
			WebServiceSClient webServiceClient = (WebServiceSClient) serverClientLocator.getService(Servicios.PUC, TipoServicio.WEB_SERVICE, ProveedorServicio.CIBANCO);
			
			SolicitantesFisicosSqlFilter solicitantesSqlFilter = new SolicitantesFisicosSqlFilter(new Long(solicitud),Rol.TITULAR.getIdLong());
			
			List<VwSolicitanteFisico> solicitantesList = (List<VwSolicitanteFisico>) filterService.findBySqlFilter(solicitantesSqlFilter);
			String idPuc =null;
			if(solicitantesList.size()>0){
				if(solicitantesList.get(0).getId().getFisica()!=null){
					if(solicitantesList.get(0).getId().getFisica().getIdPuc() != null){
						idPuc = solicitantesList.get(0).getId().getFisica().getIdPuc().toString();
					}
				}
				else{
					return null;
				}
			}
				
			
			CatParametros catParametrosB = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.USUARIO_PUC_BUC_ASESOR);
//			info.setIdUsuario(fmatfTCredencialesPucBuc.getUsuario());
			
			try {
			
				String metodo ="13577/2/false/"+catParametrosB.getValor();//85986
				
				if(idPuc!=null && !"".equals(idPuc))
					metodo = idPuc+"/2/false/"+catParametrosB.getValor();//85986
				
				String basicAuth="" ;
				if(token!=null &&!"".equals(token))
					basicAuth ="" + new String(token);
	
				String respuesta = webServiceClient.invocarServicioPuc(metodo,ALIAS_CERT,"application/x-www-form-urlencoded",null,basicAuth,"GET");
				
				ObjectMapper objectMapper = new ObjectMapper();
				resultado = objectMapper.readValue(respuesta, DatosPersonaPucResp.class);
				
	//			resultado=invocarServicioPBConsultarPersona(metodo,token, webServiceClient.getAccesoServidor());
				if(resultado.getError()!=null &&resultado.getError().getCode()!=null ){
					System.out.println("Datos salida consulta cliente :\n" +"codigo :" + resultado.getError().getCode()  );
					if(resultado.getError()!=null &&resultado.getError().getMessage()!=null ){
						System.out.println("Datos salida consulta cliente :\n" +"mensaje :" + resultado.getError().getMessage()  );
					}
						
					if(resultado.getError().getCode().intValue()!=0){
						throw new ServerClientException("Error en consulta de cliente:"+resultado.getError().getMessage() );
					}
					
					System.out.println("DATOS DE PERSONA:"+ resultado.getResult().toString());
					
					if(resultado.getResult().getDomicilios().size()!=0){
						for(DomiPersona dom :resultado.getResult().getDomicilios()){
							System.out.println("DATOS DE DOMICLIOS:"+ dom.toString());
						}
					}
					if(resultado.getResult().getEmpleo()!=null){
						System.out.println("DATOS DE EMPLEO:"+ resultado.getResult().getEmpleo().toString());
					}
					if(resultado.getResult().getCorreos().size()!=0){
						for(Correo correo :resultado.getResult().getCorreos()){
							System.out.println("DATOS DE CORREOS:"+ correo.toString());
						}
					}
					if(resultado.getResult().getTelefonos().size()!=0){
						for(Telefono tel :resultado.getResult().getTelefonos()){
							System.out.println("DATOS DE TELEFONO:"+ tel.toString());
						}
					}
					
					if(resultado.getResult().getPaginasWeb()!= null&&resultado.getResult().getPaginasWeb().size()!=0){
						for(PaginaWeb pagina :resultado.getResult().getPaginasWeb()){
							System.out.println("DATOS DE PAGINAS WEB:"+ pagina.toString());
						}
					}
					if(resultado.getResult().getPep()!=null){
						System.out.println("DATOS DE EMPLEO:"+ resultado.getResult().getPep().toString());
					}
					
					if(resultado.getResult().getRelsWeb().size()!=0){
						for(RelacioneWeb relacion :resultado.getResult().getRelsWeb()){
							System.out.println("DATOS DE RELACIONES WEB:"+ relacion.toString());
						}
					} 
					if(resultado.getResult().getTerceros().size()!=0){
						for(TerceroPers tercero :resultado.getResult().getTerceros()){
							System.out.println("DATOS DE RELACIONES WEB:"+ tercero.toString());
							if(tercero.getDomicilios().size()!=0){
								for(DomiPersona dom :resultado.getResult().getDomicilios()){
									System.out.println("DATOS DE DOMICLIOS TERCS:"+ dom.toString());
								}
							}
							if(tercero.getTelefonos().size()!=0){
								for(TelefonoTerc tel :tercero.getTelefonos()){
									System.out.println("DATOS DE DOMICLIOS TERCS:"+ tel.toString());
								}
							}	
							if(tercero.getCorreos().size()!=0){
								for(CorreoTerc correoTerc :tercero.getCorreos()){
									System.out.println("DATOS DE TELEFONOS TERCS:"+ correoTerc.toString());
								}
							}
						
						
						}
					}
					
				}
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
	
	public TokenPucRes generarToken() throws FinanMadridException, ServerClientException{
		String contentType= "application/x-www-form-urlencoded";
		
		StringBuilder postData = new StringBuilder();
		
		Map<String,String> parametrosMap = new HashMap<String,String>();
		TokenPucRes tokenRrespuesta =new TokenPucRes();
		String servicio= "";
		
		try {
			WebServiceSClient webServiceClient = (WebServiceSClient) serverClientLocator.getService(Servicios.PUC,TipoServicio.WEB_SERVICE,ProveedorServicio.CIBANCO);
			
			System.setProperty("javax.net.ssl.trustStore","");
	        System.setProperty("javax.net.ssl.trustStorePassword","");
	        
	        
	        servicio = webServiceClient.getAccesoServidor().getDescripcion();
			
	        parametrosMap.put("user", webServiceClient.getAccesoServidor().getUsername());
	        
			for (Map.Entry<String,String> param : parametrosMap.entrySet()) {
			    if (postData.length() != 0) 
			    	postData.append('&');
			    postData.append(URLEncoder.encode(param.getKey(), "UTF-8"));
			    postData.append('=');
			    postData.append(URLEncoder.encode(String.valueOf(param.getValue()), "UTF-8"));
			}
//        byte[] postDataBytes = postData.toString().getBytes("UTF-8");
			
			String respuesta = webServiceClient.invocarServicioPuc(WSActions.GENERAR_TOKEN.getPostMethod(),ALIAS_CERT,contentType,postData.toString(),null,null);
			
			ObjectMapper objectMapper = new ObjectMapper();
			tokenRrespuesta = objectMapper.readValue(respuesta, TokenPucRes.class);
			
//		 tokenRrespuesta= invocarServicioPBGeneraToken(WSActions.GENERAR_TOKEN.getPostMethod(),webServiceClient.getAccesoServidor());
			
			if(tokenRrespuesta.getCodigo()!=null && tokenRrespuesta.getCodigo().intValue()!=0){
				throw new ServerClientException("Error en consulta de cliente:"+tokenRrespuesta.getMensaje() );
			}
			
			System.out.println("Datos salida planes:\n" +"codigo:"+ tokenRrespuesta.getCodigo());
			System.out.println("Datos salida planes:\n" +"user:"+tokenRrespuesta.getUser()  );
			System.out.println("Datos salida planes:\n" +"token:"+tokenRrespuesta.getToken() );
			System.out.println("Datos salida planes:\n" +"mensaje:"+tokenRrespuesta.getMensaje());
		}
		 catch (SSLHandshakeException ex) {
				throw new ServerClientException("Servicio: "+servicio+" Envia Error:" + ex.getMessage() ,ex);
			}
		catch (IOException e) {
			System.out.println("Excepcion(IOE) en llamado a WS:\n"
					+ e.getMessage());
//			if (httpUrlConnection.getResponseCode() != 200 && httpUrlConnection.getErrorStream() != null) {
//				ObjectMapper mapper2 = null;// new ObjectMapper();
//				mapper2 = new ObjectMapper();
//				Map<String, Object> myMap2 = new HashMap<String, Object>();
//
//				myMap2 = mapper2
//						.readValue(httpUrlConnection.getErrorStream(), HashMap.class);
//				Object listaAmor2 = (Object) myMap2.get("data");
//				String mensaje = (String) listaAmor2;
//				System.out.println("+++Detalle error " + httpUrlConnection.getResponseCode() + "-->"
//						+ mensaje +"<--");
//			}
		} catch (Exception e) {
			System.out.println("Excepcion(Exc) en llamado a WS:"
					+ e.getMessage());
			e.printStackTrace();
		}
//		finally {
//			if (httpUrlConnection != null) {
//				httpUrlConnection.disconnect();
//			}
//		}
		return tokenRrespuesta;
	}
	
	
	@SuppressWarnings("unchecked")
	public DatosClienteAltaPucResp guardarCliente( String token, String solicitud, String TipoBucPuc) throws FinanMadridException {
		log.debug("Guarda Datos Cliente");
		DatosClienteAltaPucResp resultado = new DatosClienteAltaPucResp();
		DatosPersonaPucResp resultadoRecuperaPersona = new DatosPersonaPucResp();
		
		String msgError=null;
		boolean clienteNuevo = true;
		try {
			DatosClienteAltaPUCReq  info =new DatosClienteAltaPUCReq();
			
			WebServiceSClient webServiceClient = (WebServiceSClient) serverClientLocator.getService(Servicios.PUC, TipoServicio.WEB_SERVICE, ProveedorServicio.CIBANCO);
			
			ObjectMapper mapper = new ObjectMapper();


				//busca cliente en BD
				Map<String,String> parametrosMap = new HashMap<String,String>();
				Fisicas titularBD=null;
				Fisicas avalBD=null;
				Domicilios domiTitularBD = new Domicilios();
				Domicilios domiTitularEmplBD = new Domicilios();
				Domicilios domiTerceroBD = new Domicilios();
				//Integer idTerceros=null;
				//Long idPersonaTerc= null;
				//Long idPersona=null;
				//List<Fisicas> clientesList = new ArrayList<Fisicas>();
						
				SolicitantesFisicosSqlFilter solicitantesSqlFilter = 
						new SolicitantesFisicosSqlFilter(new Long(solicitud.trim()), Rol.TITULAR.getIdLong(), Rol.AVAL.getIdLong());
				List<VwSolicitanteFisico> solicitantesList = (List<VwSolicitanteFisico>) filterService.findBySqlFilter(solicitantesSqlFilter);;

				ConsultaPucBucSqlFilter  consultaTitularSqlFilter =null;
				List <SqlDatosPucBuc> listaPaso1 = new ArrayList<SqlDatosPucBuc> ();
				SqlDatosPucBuc resultadoCons = null;
				Long idPersonaTitular = null;
				for (VwSolicitanteFisico solicitanteFisico : solicitantesList) {
					
					if(SiafaConstantes.UNO_LONG.equals(solicitanteFisico.getId().getRol().getIdRol())){
						idPersonaTitular  = solicitanteFisico.getId().getFisica().getIdPersona();
					}
					
					if(solicitanteFisico.getId().getRol() !=null ){
						
						consultaTitularSqlFilter =new ConsultaPucBucSqlFilter(solicitanteFisico.getProspectoOperacion().getIdProsOper(),
							solicitanteFisico.getId().getRol().getIdRol().toString(),
							solicitanteFisico.getId().getFisica().getIdPersona());
							consultaTitularSqlFilter.setUniqueOperation(UniqueOperation.single());
						
							resultadoCons = (SqlDatosPucBuc) filterService.getUniqueResultBySqlFilter(consultaTitularSqlFilter);
							System.out.println(resultadoCons.getId().getIdPersona());
							
						if(solicitanteFisico.getId().getRol().getIdRol().intValue()==1){
							if(solicitanteFisico.getId().getFisica().getIdPuc()!=null){
								clienteNuevo=false;
								System.out.println("IdPuc: " + solicitanteFisico.getId().getFisica().getIdPuc());
							}
						}

						listaPaso1.add(resultadoCons);
					}
				}
				
				info=mapeoDatosCliente(listaPaso1,clienteNuevo,TipoBucPuc);

				CatParametros catParametrosAsesor = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.USUARIO_PUC_BUC_ASESOR);
				CatParametros catParametrosFormalizador = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.USUARIO_PUC_BUC_FORMALIZACION);
				CatParametros catParametrosCalidad = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.USUARIO_PUC_BUC_CALIDAD);

				
				if("PROSPECTO_INSERT".equals(TipoBucPuc)){
					info.setIdUsuario(Long.valueOf(catParametrosCalidad.getValor()));
				}else if("PROSPECTO_UPDATE".equals(TipoBucPuc)){
					info.setIdUsuario(Long.valueOf(catParametrosCalidad.getValor()));
				}else if("CLIENTE".equals(TipoBucPuc)){
					info.setIdUsuario(Long.valueOf(catParametrosFormalizador.getValor()));
				}
				
				info.setUsuariocrea(catParametrosAsesor.getValor());

				String request = mapper.writeValueAsString(info);
				System.out.println(request);
				
				String resultadoWs = webServiceClient.invocarServicioPuc(WSActions.GUARDAR_CLIENTE.getPostMethod(),ALIAS_CERT,"application/json",request,token,null);
				
				resultado = mapper.readValue(resultadoWs, DatosClienteAltaPucResp.class);				
				
//				resultado= invocarServicioPBIngresarCliente(WSActions.GUARDAR_CLIENTE.getPostMethod(),
//						token,info, webServiceClient.getAccesoServidor());
				
				//resultado.getResult().getGradoRiesgo(); resultado.getResult().getRiesgo(); ResultDatosAltaCliente [numPersona=300345, riesgo=false, gradoRiesgo=B, ]
				if(resultado.getError()!=null && "500".equals( resultado.getError().getCode().toString()) ){
					
					if(resultado.getResult()!=null){
						if(resultado.getResult().getGradoRiesgo()!=null){
							Long tipoRiesgo = null;
							if("A".equals(resultado.getResult().getGradoRiesgo())){
								tipoRiesgo = SiafaConstantes.DOS_LONG ;
							}else if("M".equals(resultado.getResult().getGradoRiesgo())){
								tipoRiesgo = SiafaConstantes.CUATRO_LONG;
							}else if("B".equals(resultado.getResult().getGradoRiesgo())){
								tipoRiesgo = SiafaConstantes.UNO_LONG;
							}
							
					    	FmatfTpldValidacion fmatfTpldValidacion = wsPldManejador.consultarPld(new Long(solicitud));
				        	
				    		if(fmatfTpldValidacion != null){
				    			fmatfTpldValidacion.setFecha(new Date());
				    			fmatfTpldValidacion.setDictamen("NA");
				    			if(tipoRiesgo!= null){
				    				fmatfTpldValidacion.setFmatfTcatClasificacionRies(new FmatfTcatClasificacionRies());
				    				fmatfTpldValidacion.getFmatfTcatClasificacionRies().setIdClasificacion(tipoRiesgo);
				    			}
				    			fmatfTpldValidacion.setCatPersonas(new CatPersonas(SiafaConstantes.UNO_LONG));
				    			fmatfTpldValidacion.setUsuario("PUC_BUC");
				    			fmatfTpldValidacion.setFisicas(new Fisicas(idPersonaTitular));
				    			//if(permanente.equals(true)){
				    			//	fmatfTpldValidacion.setBlockP("ACTIVO");
				    			//}else{
				    				fmatfTpldValidacion.setBlockP(null);
				    			//}
				    			wsPldManejador.guardarPld(fmatfTpldValidacion);	
				    		}else{
				    			FmatfTpldValidacion fmatfTpldValidacionNuevo = new FmatfTpldValidacion();
				    			fmatfTpldValidacionNuevo.setFecha(new Date());
				    			fmatfTpldValidacionNuevo.setDictamen("NA");
				    			if(tipoRiesgo!= null){
				    				fmatfTpldValidacionNuevo.setFmatfTcatClasificacionRies(new FmatfTcatClasificacionRies());
				    				fmatfTpldValidacionNuevo.getFmatfTcatClasificacionRies().setIdClasificacion(tipoRiesgo);
				    			}
				    			if(new Long(solicitud) != null){
				    				fmatfTpldValidacionNuevo.setProspectoOperaciones(new ProspectoOperaciones());
				    				fmatfTpldValidacionNuevo.getProspectoOperaciones().setIdProsOper(new Long(solicitud));
				    			}
				    			fmatfTpldValidacionNuevo.setCatPersonas(new CatPersonas(SiafaConstantes.UNO_LONG));
				    			fmatfTpldValidacionNuevo.getCatPersonas().setTipoPersona(TipoPersonaSolicitud.TITULAR.getId());
				    			fmatfTpldValidacionNuevo.setUsuario("PUC_BUC");
				    			fmatfTpldValidacionNuevo.setIdTipoPerPld(TipoPersonaSolicitud.TITULAR.getId());
				    			fmatfTpldValidacionNuevo.setFisicas(new Fisicas(idPersonaTitular));
				      			//if(permanente.equals(true)){
				      			//	fmatfTpldValidacionNuevo.setBlockP("ACTIVO");
				    			//}else{
				    				fmatfTpldValidacionNuevo.setBlockP(null);
				    			//}
				    			wsPldManejador.guardarPld(fmatfTpldValidacionNuevo);	
				    		}
				          
							FmatfTBitPld fmatfTBitPld = new FmatfTBitPld();
							fmatfTBitPld.setCatUsuarios(new CatUsuarios(2686L));
							fmatfTBitPld.setFmatfTcatClasificacionRies(new FmatfTcatClasificacionRies(tipoRiesgo));
							fmatfTBitPld.setProspectoOperaciones(new ProspectoOperaciones(new Long(solicitud)));
							fmatfTBitPld.setFecha(new Date());
							fmatfTBitPld.setDictamen("NA");
							wsPldManejador.guardarBitacoraPld(fmatfTBitPld);	
						}
					}
					
					
							try {
								//guarda el id del ws en tabla de FISICAS
								titularBD = (Fisicas) findById(info.getIdPersona(),Fisicas.class);
								titularBD.setIdPuc(new Integer(resultado.getResult().getNumPersona()));
								guardar(titularBD);
								
								for (Domicilio domititular : info.getDomicilios()) {
									for (DomicilioPUC domi : resultado.getResult().getDomicilios()) {
										if(domi.getNumDireccion().intValue() ==1 && domi.getNumDireccion().intValue() == domititular.getNumDireccion().intValue() ){
											domiTitularBD = (Domicilios) findById(domititular.getIdDomicilio(),Domicilios.class);
											domiTitularBD.setIdPucDomi(domi.getIdDom());
											guardar(domiTitularBD);
										}		
									
										if(domi.getNumDireccion().intValue() ==2 && domi.getNumDireccion().intValue() == domititular.getNumDireccion().intValue() ){
											domiTitularEmplBD = (Domicilios) findById(domititular.getIdDomicilio(),Domicilios.class);
											domiTitularEmplBD.setIdPucDomi(domi.getIdDom());
											guardar(domiTitularEmplBD);
										}
									}
								}
		
//							if(info.getTerceros()!= null){
//									for (Tercero  tercero : info.getTerceros()) {//Datos de salida para terceros
//										for (TerceroPUC terceroPuc : resultado.getResult().getTerceros()) {//Resultado del guardado
//		//							if(terceroPuc.getSecuencia().intValue() ==tercero.getSecuencial().intValue()){//si estamos hablando del mismo aval
//											if(tercero != null){
//												if(tercero.getApellMaterno() != null){
//											if(terceroPuc.getApeMaterno().equals(tercero.getApellMaterno())
//													&& terceroPuc.getApeMaterno().equals(tercero.getApellMaterno())
//															&&terceroPuc.getNombre().equals(tercero.getNombre())
//															){
//												avalBD=(Fisicas) findById(tercero.getIdPersona(),Fisicas.class);
//												avalBD.setIdPuc(terceroPuc.getIdTercero());
//												guardar(avalBD);	
//												
//												for (DomicilioTerc  domiTerceros : tercero.getDomicilios()) {//busca los domicilios del tercero enviado
//													for (DomicilioPUC  domiTercerosPUC : terceroPuc.getDomicilios()) {//busca los domicilios del tercero guardado
//														if(domiTerceros.getNumDireccion().intValue()==domiTercerosPUC.getNumDireccion()){
//															domiTerceroBD = (Domicilios) findById(domiTerceros.getIdDomicilio(),Domicilios.class);
//															domiTerceroBD.setIdPucDomi( new Integer (/*"999"+*/domiTercerosPUC.getIdDom()+""+domiTercerosPUC.getNumDireccion())  );
//															guardar(domiTerceroBD);
//														}
//													}
//												}
//											}
//											
//											}
//											}
//										}
//									}
//							}
							//guardarPldRiesgoBajo(idPersona, idProsOper, calificacion, comentario);
							} catch (Exception e) {
								//guarda el id del ws en tabla de FISICAS
								titularBD = (Fisicas) findById(info.getIdPersona(),Fisicas.class);
								titularBD.setIdPuc(new Integer(resultado.getResult().getNumPersona()));
								guardar(titularBD);
								e.printStackTrace();
							}
					
				}else if(resultado.getError()!=null &&  new Integer(101).equals(resultado.getError().getCode())){
					
							parametrosMap.put("IdProsOper",solicitud.trim());
							parametrosMap.put("token", token);
							parametrosMap.put("idUsuario", catParametrosAsesor.getValor());//85986
							parametrosMap.put("banderaProp", "false");
							
							DatosClientePucResp respuesta = consultarCliente(parametrosMap, token);
					
							if(respuesta != null){
								if(respuesta.getError() != null){
									if(!"Consulta correcta".equals(respuesta.getError().getMessage())){
										throw new FinanMadridException("Error en consulta de cliente:"+respuesta.getError().getMessage());
									}
								}
							}
							
							if(!respuesta.getResult().isEmpty()){
								for (ResultDatosCliente element : respuesta.getResult()) {
									Fisicas fisicas = (Fisicas) findUniqueByProperties(Fisicas.class, "rfc = ? ", element.getRfc().trim());
									if(fisicas!=null){
										if(fisicas.getIdPuc()==null){
											fisicas.setIdPuc(new Integer(element.getIdPUC()));
											guardar(fisicas);
										}		
									}	
								}
							}
							
							resultadoRecuperaPersona=consultarPersona(token ,solicitud.trim());
							//resultadoRecuperaPersona.getResult().getDomicilios().get(0).getId();
							if(resultado==null){
								throw new FinanMadridException("Error en consulta de cliente: No existe solicitante");
							}
							if(resultado!=null && resultado.getError()!=null&&resultado.getError().getCode().intValue()!=0){
								if(new Integer(404).equals(resultado.getError().getCode()) || new Integer(403).equals(resultado.getError().getCode()) || new Integer(200).equals(resultado.getError().getCode()) ){
									throw new FinanMadridException("Error en consulta de cliente:"+ resultado.getError().getMessage());	
								}
							}
							try {
								
								for (Domicilio domititular : info.getDomicilios()) {
									if(resultadoRecuperaPersona.getResult()!= null){
									if(resultadoRecuperaPersona.getResult().getDomicilios()!= null){
										for (DomiPersona domi : resultadoRecuperaPersona.getResult().getDomicilios()) {
											if(domi.getNumDireccion().intValue() ==1 && domi.getNumDireccion().intValue() == domititular.getNumDireccion().intValue() ){
												domiTitularBD = (Domicilios) findById(domititular.getIdDomicilio(),Domicilios.class);
												domiTitularBD.setIdPucDomi(domi.getId());
												guardar(domiTitularBD);
											}		
										
											if(domi.getNumDireccion().intValue() ==2 && domi.getNumDireccion().intValue() == domititular.getNumDireccion().intValue() ){
												domiTitularEmplBD = (Domicilios) findById(domititular.getIdDomicilio(),Domicilios.class);
												domiTitularEmplBD.setIdPucDomi(domi.getId());
												guardar(domiTitularEmplBD);
											}
										}
									}
								}
								}
		
//							if(info.getTerceros()!= null){
//								for (Tercero  tercero : info.getTerceros()) {//Datos de salida para terceros
//									if(resultadoRecuperaPersona.getResult()!=null){
//										if(resultadoRecuperaPersona.getResult().getTerceros() !=null){
//									for (TerceroPers terceroPuc :  resultadoRecuperaPersona.getResult().getTerceros()) {//Resultado del guardado
//										if(terceroPuc.getApellMaterno().equals(tercero.getApellMaterno())
//												&& terceroPuc.getApellMaterno().equals(tercero.getApellMaterno())
//														&&terceroPuc.getNombre().equals(tercero.getNombre())
//														){
//											avalBD=(Fisicas) findById(tercero.getIdPersona(),Fisicas.class);
//											avalBD.setIdPuc(terceroPuc.getId());
//											guardar(avalBD);	
//											
//											for (DomicilioTerc  domiTerceros : tercero.getDomicilios()) {//busca los domicilios del tercero enviado
//												for (DomiPersona  domiTercerosPUC : terceroPuc.getDomicilios()) {//busca los domicilios del tercero guardado
//													if(domiTerceros.getNumDireccion().intValue()==domiTercerosPUC.getNumDireccion()){
//														domiTerceroBD = (Domicilios) findById(domiTerceros.getIdDomicilio(),Domicilios.class);
//														domiTerceroBD.setIdPucDomi( new Integer (/*"999"+*/terceroPuc.getId()+""+domiTercerosPUC.getNumDireccion())    );
//														guardar(domiTerceroBD);
//													}
//												}
//											}
//										}
//									}
//									}
//									}
//								}								
//							}

							//guardarPldRiesgoBajo(idPersona, idProsOper, calificacion, comentario);
							} catch (Exception e) {
								e.printStackTrace();
							}
				
				}else if(resultado.getError()!=null &&  new Integer(406).equals(resultado.getError().getCode())){
					System.out.print("Error controlado por validacion de cliente activo"+resultado.getError().getMessage());
					
				}else if(resultado.getError()!=null &&  new Integer(407).equals(resultado.getError().getCode())){
					System.out.print("Error controlado por validacion de cliente activo"+resultado.getError().getMessage());
					
				}else if(resultado.getError()!=null &&  new Integer(153).equals(resultado.getError().getCode())){
					System.out.print("Error controlado por validacion de cliente activo"+resultado.getError().getMessage());
					
				}else if(resultado.getError()!=null &&  new Integer(203).equals(resultado.getError().getCode())){
					System.out.print("Error controlado por validacion de cliente activo"+resultado.getError().getMessage());
					
				}else if(resultado.getError()!=null &&  new Integer(151).equals(resultado.getError().getCode())){
					System.out.print("Error controlado por validacion de cliente activo"+resultado.getError().getMessage());
					
				}else if(resultado.getError()!=null &&  new Integer(100).equals(resultado.getError().getCode())){
					System.out.print("Error controlado por validacion de cliente activo"+resultado.getError().getMessage());
					
				}else if(resultado.getError()!=null &&  new Integer(501).equals(resultado.getError().getCode())){
					System.out.print("Error controlado por validacion de cliente activo"+resultado.getError().getMessage());
					
				}else if(resultado.getError()!=null &&  new Integer(301).equals(resultado.getError().getCode())){
					System.out.print("Error controlado por validacion de cliente activo: "+resultado.getError().getMessage() );
				
				}else if(resultado.getError()!=null &&  new Integer(404).equals(resultado.getError().getCode())){
						System.out.print("Error controlado por validacion de cliente activo: "+resultado.getError().getMessage() );
			
				}else if(resultado.getError()!=null &&  new Integer(0).equals(resultado.getError().getCode())){
					System.out.print("Error controlado por validacion de cliente activo");
					
					
					try {
						
						
						
						if(resultado.getResult()!=null){
							if(resultado.getResult().getGradoRiesgo()!=null){
								Long tipoRiesgo = null;
								if("A".equals(resultado.getResult().getGradoRiesgo())){
									tipoRiesgo = SiafaConstantes.DOS_LONG ;
								}else if("M".equals(resultado.getResult().getGradoRiesgo())){
									tipoRiesgo = SiafaConstantes.CUATRO_LONG;
								}else if("B".equals(resultado.getResult().getGradoRiesgo())){
									tipoRiesgo = SiafaConstantes.UNO_LONG;
								}
								
						    	FmatfTpldValidacion fmatfTpldValidacion = wsPldManejador.consultarPld(new Long(solicitud));
					        	
					    		if(fmatfTpldValidacion != null){
					    			fmatfTpldValidacion.setFecha(new Date());
					    			fmatfTpldValidacion.setDictamen("NA");
					    			if(tipoRiesgo!= null){
					    				fmatfTpldValidacion.setFmatfTcatClasificacionRies(new FmatfTcatClasificacionRies());
					    				fmatfTpldValidacion.getFmatfTcatClasificacionRies().setIdClasificacion(tipoRiesgo);
					    			}
					    			fmatfTpldValidacion.setCatPersonas(new CatPersonas(SiafaConstantes.UNO_LONG));
					    			fmatfTpldValidacion.setUsuario("PUC_BUC");
					    			fmatfTpldValidacion.setFisicas(new Fisicas(idPersonaTitular));
					    			//if(permanente.equals(true)){
					    			//	fmatfTpldValidacion.setBlockP("ACTIVO");
					    			//}else{
					    				fmatfTpldValidacion.setBlockP(null);
					    			//}
					    			wsPldManejador.guardarPld(fmatfTpldValidacion);	
					    		}else{
					    			FmatfTpldValidacion fmatfTpldValidacionNuevo = new FmatfTpldValidacion();
					    			fmatfTpldValidacionNuevo.setFecha(new Date());
					    			fmatfTpldValidacionNuevo.setDictamen("NA");
					    			if(tipoRiesgo!= null){
					    				fmatfTpldValidacionNuevo.setFmatfTcatClasificacionRies(new FmatfTcatClasificacionRies());
					    				fmatfTpldValidacionNuevo.getFmatfTcatClasificacionRies().setIdClasificacion(tipoRiesgo);
					    			}
					    			if(new Long(solicitud) != null){
					    				fmatfTpldValidacionNuevo.setProspectoOperaciones(new ProspectoOperaciones());
					    				fmatfTpldValidacionNuevo.getProspectoOperaciones().setIdProsOper(new Long(solicitud));
					    			}
					    			fmatfTpldValidacionNuevo.setCatPersonas(new CatPersonas(SiafaConstantes.UNO_LONG));
					    			fmatfTpldValidacionNuevo.getCatPersonas().setTipoPersona(TipoPersonaSolicitud.TITULAR.getId());
					    			fmatfTpldValidacionNuevo.setUsuario("PUC_BUC");
					    			fmatfTpldValidacionNuevo.setIdTipoPerPld(TipoPersonaSolicitud.TITULAR.getId());
					    			fmatfTpldValidacionNuevo.setFisicas(new Fisicas(idPersonaTitular));
					      			//if(permanente.equals(true)){
					      			//	fmatfTpldValidacionNuevo.setBlockP("ACTIVO");
					    			//}else{
					    				fmatfTpldValidacionNuevo.setBlockP(null);
					    			//}
					    			wsPldManejador.guardarPld(fmatfTpldValidacionNuevo);	
					    		}
					          
								FmatfTBitPld fmatfTBitPld = new FmatfTBitPld();
								fmatfTBitPld.setCatUsuarios(new CatUsuarios(2686L));
								fmatfTBitPld.setFmatfTcatClasificacionRies(new FmatfTcatClasificacionRies(tipoRiesgo));
								fmatfTBitPld.setProspectoOperaciones(new ProspectoOperaciones(new Long(solicitud)));
								fmatfTBitPld.setFecha(new Date());
								fmatfTBitPld.setDictamen("NA");
								wsPldManejador.guardarBitacoraPld(fmatfTBitPld);	
							}
						}
						
						
						//guarda el id del ws en tabla de FISICAS
						titularBD = (Fisicas) findById(info.getIdPersona(),Fisicas.class);
						titularBD.setIdPuc(new Integer(resultado.getResult().getNumPersona()));
						guardar(titularBD);
						
						for (Domicilio domititular : info.getDomicilios()) {
							if(resultado.getResult().getDomicilios() != null){
								for (DomicilioPUC domi : resultado.getResult().getDomicilios()) {
									if(domi.getNumDireccion().intValue() ==1 && domi.getNumDireccion().intValue() == domititular.getNumDireccion().intValue() ){
										domiTitularBD = (Domicilios) findById(domititular.getIdDomicilio(),Domicilios.class);
										domiTitularBD.setIdPucDomi(domi.getIdDom());
										guardar(domiTitularBD);
									}		
								
									if(domi.getNumDireccion().intValue() ==2 && domi.getNumDireccion().intValue() == domititular.getNumDireccion().intValue() ){
										domiTitularEmplBD = (Domicilios) findById(domititular.getIdDomicilio(),Domicilios.class);
										domiTitularEmplBD.setIdPucDomi(domi.getIdDom());
										guardar(domiTitularEmplBD);
									}
								}
							}	
						}

//					if(info.getTerceros()!= null){
//							for (Tercero  tercero : info.getTerceros()) {
//								
//								if(resultado.getResult() != null){
//								if(resultado.getResult().getTerceros() != null){
//								//Datos de salida para terceros
//								for (TerceroPUC terceroPuc : resultado.getResult().getTerceros()) {
//									if(resultado.getResult().getTerceros() != null){
//									
//									//Resultado del guardado
////							if(terceroPuc.getSecuencia().intValue() ==tercero.getSecuencial().intValue()){//si estamos hablando del mismo aval
//									if(terceroPuc.getApeMaterno().equals(tercero.getApellMaterno())
//											&& terceroPuc.getApeMaterno().equals(tercero.getApellMaterno())
//													&&terceroPuc.getNombre().equals(tercero.getNombre())
//													){
//										avalBD=(Fisicas) findById(tercero.getIdPersona(),Fisicas.class);
//										avalBD.setIdPuc(terceroPuc.getIdTercero());
//										guardar(avalBD);	
//										
//										for (DomicilioTerc  domiTerceros : tercero.getDomicilios()) {//busca los domicilios del tercero enviado
//											for (DomicilioPUC  domiTercerosPUC : terceroPuc.getDomicilios()) {//busca los domicilios del tercero guardado
//												if(domiTerceros.getNumDireccion().intValue()==domiTercerosPUC.getNumDireccion()){
//													domiTerceroBD = (Domicilios) findById(domiTerceros.getIdDomicilio(),Domicilios.class);
//													domiTerceroBD.setIdPucDomi( new Integer (/*"999"+*/domiTercerosPUC.getIdDom()+""+domiTercerosPUC.getNumDireccion()) );
//													guardar(domiTerceroBD);
//												}
//											}
//										}
//									}
//									
//									}
//								}
//								
//									
//								}
//								
//								}
//								
//								
//								
//							}
//					}
					
					//guardarPldRiesgoBajo(idPersona, idProsOper, calificacion, comentario);
					} catch (Exception e) {
						//guarda el id del ws en tabla de FISICAS
						titularBD = (Fisicas) findById(info.getIdPersona(),Fisicas.class);
						titularBD.setIdPuc(new Integer(resultado.getResult().getNumPersona()));
						guardar(titularBD);
						e.printStackTrace();
					}
					
					
					
				}else{
					
					if(resultado.getError()!=null && !"200".equals( resultado.getError().getCode().toString()) ){
						System.out.println(resultado.getError().getMessage());
						if(resultado.getError().getCode().intValue()!=0){
							msgError =resultado.getError().getMessage();
									throw new FinanMadridException("Error en alta de cliente:"+(String) resultado.getError().getMessage());	
						}else{
							
							
							
							if(resultado.getResult()!=null){
								if(resultado.getResult().getGradoRiesgo()!=null){
									Long tipoRiesgo = null;
									if("A".equals(resultado.getResult().getGradoRiesgo())){
										tipoRiesgo = SiafaConstantes.DOS_LONG ;
									}else if("M".equals(resultado.getResult().getGradoRiesgo())){
										tipoRiesgo = SiafaConstantes.CUATRO_LONG;
									}else if("B".equals(resultado.getResult().getGradoRiesgo())){
										tipoRiesgo = SiafaConstantes.UNO_LONG;
									}
									
							    	FmatfTpldValidacion fmatfTpldValidacion = wsPldManejador.consultarPld(new Long(solicitud));
						        	
						    		if(fmatfTpldValidacion != null){
						    			fmatfTpldValidacion.setFecha(new Date());
						    			fmatfTpldValidacion.setDictamen("NA");
						    			if(tipoRiesgo!= null){
						    				fmatfTpldValidacion.setFmatfTcatClasificacionRies(new FmatfTcatClasificacionRies());
						    				fmatfTpldValidacion.getFmatfTcatClasificacionRies().setIdClasificacion(tipoRiesgo);
						    			}
						    			fmatfTpldValidacion.setCatPersonas(new CatPersonas(SiafaConstantes.UNO_LONG));
						    			fmatfTpldValidacion.setUsuario("PUC_BUC");
						    			fmatfTpldValidacion.setFisicas(new Fisicas(idPersonaTitular));
						    			//if(permanente.equals(true)){
						    			//	fmatfTpldValidacion.setBlockP("ACTIVO");
						    			//}else{
						    				fmatfTpldValidacion.setBlockP(null);
						    			//}
						    			wsPldManejador.guardarPld(fmatfTpldValidacion);	
						    		}else{
						    			FmatfTpldValidacion fmatfTpldValidacionNuevo = new FmatfTpldValidacion();
						    			fmatfTpldValidacionNuevo.setFecha(new Date());
						    			fmatfTpldValidacionNuevo.setDictamen("NA");
						    			if(tipoRiesgo!= null){
						    				fmatfTpldValidacionNuevo.setFmatfTcatClasificacionRies(new FmatfTcatClasificacionRies());
						    				fmatfTpldValidacionNuevo.getFmatfTcatClasificacionRies().setIdClasificacion(tipoRiesgo);
						    			}
						    			if(new Long(solicitud) != null){
						    				fmatfTpldValidacionNuevo.setProspectoOperaciones(new ProspectoOperaciones());
						    				fmatfTpldValidacionNuevo.getProspectoOperaciones().setIdProsOper(new Long(solicitud));
						    			}
						    			fmatfTpldValidacionNuevo.setCatPersonas(new CatPersonas(SiafaConstantes.UNO_LONG));
						    			fmatfTpldValidacionNuevo.getCatPersonas().setTipoPersona(TipoPersonaSolicitud.TITULAR.getId());
						    			fmatfTpldValidacionNuevo.setUsuario("PUC_BUC");
						    			fmatfTpldValidacionNuevo.setIdTipoPerPld(TipoPersonaSolicitud.TITULAR.getId());
						    			fmatfTpldValidacionNuevo.setFisicas(new Fisicas(idPersonaTitular));
						      			//if(permanente.equals(true)){
						      			//	fmatfTpldValidacionNuevo.setBlockP("ACTIVO");
						    			//}else{
						    				fmatfTpldValidacionNuevo.setBlockP(null);
						    			//}
						    			wsPldManejador.guardarPld(fmatfTpldValidacionNuevo);	
						    		}
						          
									FmatfTBitPld fmatfTBitPld = new FmatfTBitPld();
									fmatfTBitPld.setCatUsuarios(new CatUsuarios(2686L));
									fmatfTBitPld.setFmatfTcatClasificacionRies(new FmatfTcatClasificacionRies(tipoRiesgo));
									fmatfTBitPld.setProspectoOperaciones(new ProspectoOperaciones(new Long(solicitud)));
									fmatfTBitPld.setFecha(new Date());
									fmatfTBitPld.setDictamen("NA");
									wsPldManejador.guardarBitacoraPld(fmatfTBitPld);	
								}
							}
							
							
							try {
								//guarda el id del ws en tabla de FISICAS
								titularBD = (Fisicas) findById(info.getIdPersona(),Fisicas.class);
								titularBD.setIdPuc(new Integer(resultado.getResult().getNumPersona()));
								guardar(titularBD);
								
								for (Domicilio domititular : info.getDomicilios()) {
									if(!resultado.getResult().getDomicilios().isEmpty()){
										for (DomicilioPUC domi : resultado.getResult().getDomicilios()) {
											if(domi.getNumDireccion().intValue() ==1 && domi.getNumDireccion().intValue() == domititular.getNumDireccion().intValue() ){
												domiTitularBD = (Domicilios) findById(domititular.getIdDomicilio(),Domicilios.class);
												domiTitularBD.setIdPucDomi(domi.getIdDom());
												guardar(domiTitularBD);
											}		
										
											if(domi.getNumDireccion().intValue() ==2 && domi.getNumDireccion().intValue() == domititular.getNumDireccion().intValue() ){
												domiTitularEmplBD = (Domicilios) findById(domititular.getIdDomicilio(),Domicilios.class);
												domiTitularEmplBD.setIdPucDomi(domi.getIdDom());
												guardar(domiTitularEmplBD);
											}
										}
									}
								}

//							if(info.getTerceros()!= null){
//								for (Tercero  tercero : info.getTerceros()) {//Datos de salida para terceros
//									for (TerceroPUC terceroPuc : resultado.getResult().getTerceros()) {//Resultado del guardado
////								if(terceroPuc.getSecuencia().intValue() ==tercero.getSecuencial().intValue()){//si estamos hablando del mismo aval
//										if(terceroPuc.getApeMaterno().equals(tercero.getApellMaterno())
//												&& terceroPuc.getApeMaterno().equals(tercero.getApellMaterno())
//														&&terceroPuc.getNombre().equals(tercero.getNombre())
//														){
//											avalBD=(Fisicas) findById(tercero.getIdPersona(),Fisicas.class);
//											avalBD.setIdPuc(terceroPuc.getIdTercero());
//											guardar(avalBD);	
//											
//											for (DomicilioTerc  domiTerceros : tercero.getDomicilios()) {//busca los domicilios del tercero enviado
//												for (DomicilioPUC  domiTercerosPUC : terceroPuc.getDomicilios()) {//busca los domicilios del tercero guardado
//													if(domiTerceros.getNumDireccion().intValue()==domiTercerosPUC.getNumDireccion()){
//														domiTerceroBD = (Domicilios) findById(domiTerceros.getIdDomicilio(),Domicilios.class);
//														domiTerceroBD.setIdPucDomi( new Integer (/*"999"+*/domiTercerosPUC.getIdDom()+""+domiTercerosPUC.getNumDireccion())   );
//														guardar(domiTerceroBD);
//													}
//												}
//											}
//										}
//									}
//								}								
//							}

							
								//guardarPldRiesgoBajo(idPersona, idProsOper, calificacion, comentario);
							} catch (Exception e) {
								
								//guarda el id del ws en tabla de FISICAS
								titularBD = (Fisicas) findById(info.getIdPersona(),Fisicas.class);
								titularBD.setIdPuc(new Integer(resultado.getResult().getNumPersona()));
								guardar(titularBD);
								//e.printStackTrace();
							}
							
							
							
							
							
							
							
							
							
							
							
						}
					}
					
					
					
				}
				

				
				
				
				
				
//			}
			return resultado;
			
		}
		catch (Exception e) {
			if(msgError!=null)
				throw new FinanMadridException(e,"error.general",msgError);
			else
				throw new FinanMadridException(e,"error.general","Al datos inconsistentes para consultar desde siafa a la puc buc");
		}

	}

	
	public DatosClienteAltaPUCReq mapeoDatosCliente(List<SqlDatosPucBuc> resultado, boolean nuevo, String TipoBucPuc  ) throws FinanMadridException{
		DatosClienteAltaPUCReq datos = new DatosClienteAltaPUCReq();
		int secuenciaTercero=1;
		String    tipoPucDato ="";
		Integer   operacionRegistroDato = null;
		if("PROSPECTO_INSERT".equals(TipoBucPuc)){
			tipoPucDato ="2";
			operacionRegistroDato = 1;
		}if("PROSPECTO_UPDATE".equals(TipoBucPuc)){
			tipoPucDato ="2";
			operacionRegistroDato = 2;
		}else if("CLIENTE".equals(TipoBucPuc)){
			tipoPucDato ="1"; 
			operacionRegistroDato = 3;
		}
		for (SqlDatosPucBuc resConsulta : resultado) {
			
			
			if(resConsulta.getNombre()!=null){//es titular
				
				datos.setIdEnAplicativo(resConsulta.getIdEnAplicativo());
				
				datos.setIdPersona(resConsulta.getId().getIdPersona());
				
				if(nuevo){
					datos.setOperacionRegistro(operacionRegistroDato);
					datos.setBucPuc(tipoPucDato);
					datos.setIdPUC("0");//ok13573
				}else{
					datos.setOperacionRegistro(operacionRegistroDato);
					datos.setBucPuc(tipoPucDato);
					datos.setIdPUC(resConsulta.getIdPUC().toString());//ok13573
				}
		
				datos.setTipoComprobanteDomicilioTitular(resConsulta.getTIPO_COMPROBANTE_DOMICILIO_TITULAR());
				datos.setTipoIdentificacionDocumentoTitular(resConsulta.getTIPO_IDENTIFICACION_DOCUMENTO_TITULAR());
				
				datos.setIdAplicativo(resConsulta.getIdAplicativo()); 
				
				datos.setClasificacionCte(resConsulta.getClasificacionCte());
		
		//		datos.setIdUsuario(resConsulta.getIdUsuario());
		//		datos.setIdUsuario("85986");
				datos.setApellPaterno(resConsulta.getPaterno());
				datos.setApellMaterno(resConsulta.getMaterno());
				datos.setNombre(resConsulta.getNombre());
				datos.setFchNac(resConsulta.getFchNac());
				datos.setSexo(resConsulta.getSexo());
				datos.setCurp(resConsulta.getCurp());
				datos.setEdoCivil(resConsulta.getEdoCivil());
				datos.setRfc(resConsulta.getRfc());
				datos.setFiel((resConsulta.getFiel()==null?"NA":resConsulta.getFiel()));
				datos.setRegimen(resConsulta.getRegimen());
				if(resConsulta.getCveOcupacion()!=null)
					datos.setCveOcupacion(resConsulta.getCveOcupacion());//null
//				else
//					datos.setCveOcupacion(new Integer("1"));
				datos.setCvePais(resConsulta.getCvePais());
				datos.setCveEstado(resConsulta.getCveEstado());
				datos.setPaisnald(resConsulta.getPaisnald());
				datos.setEstadonald(resConsulta.getEstadonald());
				datos.setEstadoextr((resConsulta.getEstadoextr()==null?"":resConsulta.getEstadoextr()));
				datos.setTiempoResid(resConsulta.getTiempoResid());
		//		datos.setUsuariocrea(resConsulta.getUsuariocrea() !=null?resConsulta.getUsuariocrea().longValue():0L);
		//		datos.setUsuariocrea(85986L);
				datos.setFchcreacion(resConsulta.getFchcreacion());;
				datos.setCodRegionS(resConsulta.getCodRegionS());
				datos.setIdActividadAdicional(null);
				datos.setNacDocumentos(null);
				datos.setIdContrato(resConsulta.getId().getIdProsOper().toString());
				
				datos.setDomicilios(new ArrayList<Domicilio>());
				Domicilio domicilioPrinc  =new Domicilio();
				
				domicilioPrinc.setIdDomicilio((resConsulta.getIdDomicilioTitularNormal()==null?0:resConsulta.getIdDomicilioTitularNormal().longValue()));
				
				domicilioPrinc.setNumDireccion(1);
				domicilioPrinc.setNacional(resConsulta.getNacional());
				domicilioPrinc.setTipoDireccion(resConsulta.getTipoDireccion());
				domicilioPrinc.setSwDefault(resConsulta.getSwDefault());
				domicilioPrinc.setEstado(new Integer(resConsulta.getEstadoNormal()));//ajuste
				if(resConsulta.getNumeroInterior()!= null &&resConsulta.getNumeroInterior().length()>20 )
					domicilioPrinc.setNumInterior(resConsulta.getNumeroInterior().substring(0,20));	
				else
					domicilioPrinc.setNumInterior(resConsulta.getNumeroInterior());
				
				if(resConsulta.getNumeroExterior()!= null &&resConsulta.getNumeroExterior().length()>20 )
					domicilioPrinc.setNumExterior(resConsulta.getNumeroExterior().substring(0,20));	
				else
					domicilioPrinc.setNumExterior(resConsulta.getNumeroExterior());
				domicilioPrinc.setCvePais(resConsulta.getCvePais());
				domicilioPrinc.setArraigo(resConsulta.getArraigo());
				domicilioPrinc.setArraigomeses(resConsulta.getArraigomeses());
				domicilioPrinc.setVisitado((resConsulta.getVisitado()==null?1:resConsulta.getVisitado()));
				domicilioPrinc.setEstadostr(resConsulta.getEstadostr());
				domicilioPrinc.setTipoinmueble(resConsulta.getTipoinmueble());
				domicilioPrinc.setId(resConsulta.getIdDomi());
				domicilioPrinc.setCalle(resConsulta.getCalle());
				domicilioPrinc.setCodigoPostal(resConsulta.getCodigoPostal());
				domicilioPrinc.setColonia(resConsulta.getColonia());
				domicilioPrinc.setCiudadPoblacion(resConsulta.getCiudadPoblacion());
				domicilioPrinc.setDelegMunicipio(resConsulta.getDelegMunicipio()==null?null:resConsulta.getDelegMunicipio().toString());
				
				datos.getDomicilios().add(domicilioPrinc);
				
				Domicilio domicilioSec  =new Domicilio();
				//fallo
				domicilioSec.setIdDomicilio((resConsulta.getIdDomicilioTitularEmpleo()==null?null:resConsulta.getIdDomicilioTitularEmpleo().longValue()));
				
				domicilioSec.setNumDireccion(2);//No existe en filter
				domicilioSec.setNacional(resConsulta.getNacional_empl());
				domicilioSec.setTipoDireccion(resConsulta.getTipoDireccion_empl());
				domicilioSec.setSwDefault(resConsulta.getSwDefaultEmpl());
				//fallo
				domicilioSec.setEstado((resConsulta.getEstado_empl() ==null?null:new Integer(resConsulta.getEstado_empl()) ) );//
				
				if(resConsulta.getNumeroInt_empl()!= null &&resConsulta.getNumeroInt_empl().length()>20 ){
					domicilioSec.setNumInterior(resConsulta.getNumeroInt_empl().substring(0,20));	
				}else{
					domicilioSec.setNumInterior(resConsulta.getNumeroInt_empl());
				}
				
				if(resConsulta.getNumeroExt_empl()!= null &&resConsulta.getNumeroExt_empl().length()>20 ){
					domicilioSec.setNumExterior(resConsulta.getNumeroExt_empl().substring(0,20));	
				}else{
					domicilioSec.setNumExterior(resConsulta.getNumeroExt_empl());
				}
				
				domicilioSec.setCvePais(resConsulta.getCvePaisDomicilio_empl());
				domicilioSec.setArraigo(resConsulta.getAnios_residencia_empl());
				domicilioSec.setArraigomeses(resConsulta.getMeses_residencia_empl());
				domicilioSec.setVisitado((resConsulta.getVisitado_empl()==null?1:resConsulta.getVisitado_empl()));
				domicilioSec.setEstadostr(resConsulta.getEstadostr_empl());		
				domicilioSec.setTipoinmueble(resConsulta.getTipoinmueble_empl());
				domicilioSec.setId(resConsulta.getIdDomi_empl());
				domicilioSec.setCalle(resConsulta.getCalle_empl());
				domicilioSec.setCodigoPostal(resConsulta.getCp_empl());
				domicilioSec.setColonia(resConsulta.getColonia_empl());
				domicilioSec.setCiudadPoblacion(resConsulta.getCiudadPoblacion_empl());//ok
				domicilioSec.setDelegMunicipio(resConsulta.getCiudad_empl()==null?null: resConsulta.getCiudad_empl().toString());
				
				datos.getDomicilios().add(domicilioSec);
				
				Empleo empleo = new Empleo();
				empleo.setEmpresa(resConsulta.getEmpresa());
				empleo.setEncigrupo(resConsulta.getEncigrupo());
				empleo.setPuesto(resConsulta.getPuesto());
				empleo.setAntiguedad(resConsulta.getAntiguedad());
				empleo.setAntmeses(resConsulta.getAntmeses());
				empleo.setIdactvcnbv(resConsulta.getIdactvcnbv());//deberian aceptar nulos
				empleo.setIdsector(resConsulta.getIdsector());
				empleo.setIdindustria(resConsulta.getIdindustria());
				datos.setEmpleo(empleo);
				
				datos.setCorreos(new ArrayList<Correo>());
				Correo correo =new Correo();
		//		if(resConsulta.getEmail()!=null){
					correo.setNumcontacto(resConsulta.getNumcontactoCorreoTitular());
					correo.setEmail(resConsulta.getEmail());
					correo.setTipoemail(resConsulta.getTipo_email());	
					datos.getCorreos().add(correo);
		//		}else{
		//			correo.setNumcontacto(1);
		//			correo.setEmail("correo@gmail.com");
		//			correo.setTipoemail(1);	
		//			datos.getCorreos().add(correo);
		//		}
				
				//los telefonos se asignan despues
				Telefono telefono = extraeTelefonoTitular(resConsulta.getNumContactoTelefonoTitular(), resConsulta.getTelefono());
				
				telefono.setTipotelefono(resConsulta.getTipo_telefono().intValue());
				
//				telefono.setExtension(resConsulta.getExtension()==null?"000":resConsulta.getExtension());
				telefono.setExtension("000");
				ArrayList<Telefono> listaTels = new ArrayList<Telefono>();
				listaTels.add(telefono);
				datos.setTelefonos(listaTels);
				
				datos.setPagsWeb(new ArrayList<PaginaWeb>());
				PaginaWeb pagina =new PaginaWeb();
				if(resConsulta.getPagina_web()!=null){
					pagina.setNumcontacto(resConsulta.getNumContactoPaginaTitular());
					pagina.setPaginaweb(resConsulta.getPagina_web());	
					datos.getPagsWeb().add(pagina);
				}
				
				Pep pep =new Pep();
				if(resConsulta.getEspep()!=null && resConsulta.getEspep().intValue()==1){
					pep.setEspep(resConsulta.getEspep());
					pep.setIdcargopep(resConsulta.getIdcargopep());
					pep.setEspepextr(resConsulta.getEspepextr());
					pep.setIdcargopepextr(resConsulta.getIdcargopepextr());
					pep.setIdcargopepextr(resConsulta.getIdcargopepextr()==null?0:resConsulta.getIdcargopepextr());
					pep.setTienenrelpep(resConsulta.getTienenrelpep());
					datos.setPep(pep);		
				}else{
					pep.setEspep(0);
					datos.setPep(pep);	
				}
				
				if(resConsulta.getNombrerelrelsWeb()!=null){
					RelacioneWeb rel = new RelacioneWeb();
//					rel.setApaternorel("FERRIZ");
//					rel.setApmaternorel("ROMO");
//					rel.setEspepextr(0);
//					rel.setFchconslnegra("01/05/2021");
//					rel.setIdcargopepextr(2);
//					rel.setIdcargorelpep(14);
//					rel.setListanegra("|RODRIGUEZ JUAREZ|LUIS|");
//					rel.setNombrerel("PEDRO");
//					rel.setOrigenlnegra("SIAFA");
//					rel.setRelacion("2");
//					rel.setRelacionextr("3");
					
					rel.setSecuencial(1);
					
					rel.setSecuencial(resConsulta.getSecuencialrelsWeb());
					rel.setNombrerel(resConsulta.getNombrerelrelsWeb());
					rel.setApaternorel(resConsulta.getApaternorelrelsWeb());
					rel.setApmaternorel(resConsulta.getApmaternorelrelsWeb());
					rel.setIdcargorelpep(resConsulta.getIdcargorelpeprelsWeb());
					rel.setRelacion(resConsulta.getRelacionrelsWeb().toString());
					rel.setEspepextr(resConsulta.getEspepextrrelsWeb());
					rel.setIdcargopepextr(resConsulta.getIdcargopepextrrelsWeb());
					rel.setRelacionextr(resConsulta.getRelacionextrrelsWeb());
					rel.setListanegra(resConsulta.getListanegrarelsWeb());
					rel.setFchconslnegra(resConsulta.getFchconslnegrarelsWeb());
					rel.setOrigenlnegra(resConsulta.getOrigenlnegrarelsWeb());
					datos.setRelsWeb(new ArrayList<RelacioneWeb>());
					datos.getRelsWeb().add(rel);			
				}
		
		//			"credito":{"informacionCreditos":[{"codigoCredito":0,"montoSolicitado":0,"origen":{"procedencia":[{"codigoPais":null}],"codigos":[""]},"plazo":0}]}}
			
				//MX
				Procedencia procedencia = new Procedencia();
				procedencia.setCodigoPais("MX");
				List <Procedencia> listaProcedencia= new ArrayList<Procedencia>();
				listaProcedencia.add(procedencia);
				
				String codigo ="PROPIOS";
				List <String> listaCodigos= new ArrayList<String>();
				listaCodigos.add(codigo);
				

				Origen origen = new Origen();
				origen.setCodigos(listaCodigos);
				origen.setProcedencia(listaProcedencia);
				
				InformacionCredito informacionCredito = new InformacionCredito();
				informacionCredito.setCodigoCredito("FINMAD");
				informacionCredito.setMontoSolicitado(resConsulta.getMontoperfilTrnsac().toString());
				informacionCredito.setOrigen(origen);
				informacionCredito.setPlazo(resConsulta.getPlazo());
				
				List <InformacionCredito>  listaInfoCreditos = new ArrayList<InformacionCredito>();
				listaInfoCreditos.add(informacionCredito);
				
				Credito credito = new Credito();
				credito.setInformacionCreditos(listaInfoCreditos);
				
				datos.setCredito(credito);

				Identificacion identificacion = new Identificacion();
				identificacion.setTipoDocumento(resConsulta.getTipoDocumento());
				identificacion.setNumIdenttipoificacion(resConsulta.getNumeroIdentificacion());
				identificacion.setFechVigencia(resConsulta.getFechaIdentificacionExpirada());
				datos.setIdentificacion(identificacion);
			}else{
				if(resConsulta.getNombreTerceros()!=null){
					Tercero tercero = new Tercero();
					
					tercero.setIdPersona(resConsulta.getId().getIdPersona());
					
					tercero.setTipoasociado(resConsulta.getTipoasociadoTerceros());
					tercero.setActuaxctapropia(resConsulta.getActuaxctapropiaTerceros());
					tercero.setSecuencial(secuenciaTercero);
					tercero.setApellPaterno(resConsulta.getApellPaternoTerceros());
					tercero.setApellMaterno(resConsulta.getApellMaternoTerceros());
					tercero.setNombre(resConsulta.getNombreTerceros());
					tercero.setIdgenero(resConsulta.getIdgeneroTerceros());
					tercero.setFchnac(resConsulta.getFchnacTerceros());
					tercero.setIdpais(resConsulta.getIdpaisTerceros());
					tercero.setIdpaisnacionalidad(resConsulta.getIdpaisnacionalidadTerceros());
					tercero.setIdestado(resConsulta.getIdestadoTerceros());
					tercero.setRfc(resConsulta.getRfcTerceros());
					
					tercero.setTipoComprobanteDomicilioAval(resConsulta.getTIPO_COMPROBANTE_DOMICILIO_AVAL());
					tercero.setTipoIdentificacionDocumentoAval(resConsulta.getTIPO_IDENTIFICACION_DOCUMENTO_AVAL());
		
					if(resConsulta.getNumidentiffiscalTerceros()!=null)
						tercero.setNumidentiffiscal(resConsulta.getNumidentiffiscalTerceros());
					else
						tercero.setNumidentiffiscal("99999");
						
					tercero.setCurp(resConsulta.getCurpTerceros());
					tercero.setFiel((resConsulta.getFielTerceros()==null?"":resConsulta.getFielTerceros()));
					tercero.setNumpasaporte(resConsulta.getNumpasaporteTerceros());
					tercero.setNumdocmigratorio(resConsulta.getNumdocmigratorioTerceros());
					tercero.setResidenciaenelpais(resConsulta.getResidenciaenelpaisTerceros());
					tercero.setResidenciapermtemporal(resConsulta.getResidenciapermtemporalTerceros());
					tercero.setAniosresidenpais(resConsulta.getAniosresidenpaisTerceros());
					tercero.setIdocupacion(resConsulta.getIdocupacionTerceros());
					tercero.setCveActividadCnbv(resConsulta.getCveActividadCnbvTerceros());
					
					if(resConsulta.getListanegraTerceros()!=null){
						tercero.setListanegra(resConsulta.getListanegraTerceros());
						tercero.setFchconslnegra(resConsulta.getFchconslnegraTerceros());
						tercero.setOrigenlnegra(resConsulta.getOrigenlnegraTerceros());
					}
//					else{
//						tercero.setListanegra("|ANDRES MANUEL|MANUEL OBRADOR|");//cambiar cuando sea opcional
//						tercero.setFchconslnegra("01/01/2021");
//						tercero.setOrigenlnegra("OMNI");				
//					}
					tercero.setIdNacExt(resConsulta.getIdNacExtTerceros());
					tercero.setIdparentesco(resConsulta.getIdparentescoTerceros());
					tercero.setEstadoextr((resConsulta.getEstadoextrTerceros()==null?"":resConsulta.getEstadoextrTerceros()));
					tercero.setPorcentaje(new Integer(resConsulta.getPorcentajeTerceros()!=null?resConsulta.getPorcentajeTerceros():"0"));
					tercero.setTipopersona(resConsulta.getTipopersonaTerceros());
					tercero.setTiposociedad(resConsulta.getTiposociedadTerceros());
					tercero.setConsideraproveedor(resConsulta.getConsideraproveedorTerceros());
					tercero.setId(resConsulta.getIdTerceros());
					
					DomicilioTerc domicilioTercero  =new DomicilioTerc();
					
					domicilioTercero.setIdDomicilio(resConsulta.getIdDomicilioAvalNormal().longValue());
					
					domicilioTercero.setNumDireccion(resConsulta.getNumDireccionTerceros());
					domicilioTercero.setNacional(resConsulta.getNacionalTerceros());
					domicilioTercero.setTipoDireccion(new Integer(resConsulta.getTipoDireccionTerceros()));
					domicilioTercero.setSwDefault(resConsulta.getSwDefaultTerceros());
					domicilioTercero.setEstado(new Integer(resConsulta.getEstadoTerceros()));
					domicilioTercero.setCvePais(resConsulta.getCvePaisTerceros());
					domicilioTercero.setArraigo(resConsulta.getArraigoTerceros());
					domicilioTercero.setArraigomeses(resConsulta.getArraigomesesTerceros());
					domicilioTercero.setVisitado(resConsulta.getVisitadoTerceros());
					domicilioTercero.setEstadostr(resConsulta.getEstadostrTerceros());
					domicilioTercero.setTipoinmueble(resConsulta.getTipoinmuebleTerceros());
					domicilioTercero.setId(resConsulta.getIdTercerosDomi());
					domicilioTercero.setNumInterior(resConsulta.getNumeroInteriorTerceros());
					domicilioTercero.setNumExterior(resConsulta.getNumeroExteriorTerceros());
					domicilioTercero.setCalle(resConsulta.getCalleTerceros());
					domicilioTercero.setCodigoPostal(resConsulta.getCodigoPostalTerceros());
					domicilioTercero.setColonia(resConsulta.getColoniaTerceros());
					domicilioTercero.setCiudadPoblacion(resConsulta.getCiudadPoblacionTerceros());
					domicilioTercero.setDelegMunicipio(resConsulta.getDelegMunicipioTerceros());
					
					tercero.setDomicilios(new ArrayList<DomicilioTerc>());
					tercero.getDomicilios().add(domicilioTercero);
		
					TelefonoTerc telefonoTercero = extraeTelefono(resConsulta.getNumcontactoTelefonosTerceros(), resConsulta.getTelefonoTerceros());
					
					telefonoTercero.setTipotelefono(resConsulta.getTipotelefonoTerceros());
//					telefonoTercero.setExtension(resConsulta.getExtensionTerceros());
					telefonoTercero.setExtension("000");
					
					tercero.setTelefonos(new ArrayList<TelefonoTerc>());
					tercero.getTelefonos().add(telefonoTercero);
					
					CorreoTerc correoTercero =new CorreoTerc();
					if(resConsulta.getEmailTerceros()!=null){
						correoTercero.setEmail(resConsulta.getEmailTerceros());
						correoTercero.setNumcontacto(1);
						correoTercero.setTipoemail(resConsulta.getTipoemailTerceros());	
					}
//					else{
//						correoTercero.setEmail("mail@gmail.com");
//						correoTercero.setNumcontacto(1);
//						correoTercero.setTipoemail(1);
//					}
					tercero.setCorreos(new ArrayList<CorreoTerc>());;
					tercero.getCorreos().add(correoTercero);

					if(datos.getTerceros()==null)
						datos.setTerceros(new ArrayList<Tercero>());
					
					datos.getTerceros().add(tercero);	
					secuenciaTercero = secuenciaTercero+1;
				}	
			}
			
			datos.setTimeUpdated(new Long(857485854));
		}
		return datos;
	}
	public TelefonoTerc extraeTelefono(Integer numContacto, String telefonoConLadayExt){
		TelefonoTerc telefonoTercero = new TelefonoTerc();
		
		telefonoTercero.setNumcontacto(numContacto);

		String telConLada[] = telefonoConLadayExt==null?"  ".split(" "):telefonoConLadayExt.trim().split(" ");
		String telefono="";
		for(int i=0;i<telConLada.length; i++){
			if(i==0){
				if(!"".equals(telConLada[i].trim()))
					telefono=telConLada[i];
			}else{
				if(!"".equals(telConLada[i].trim()))
					telefono= telefono +telConLada[i];
			}
		}
				
		if(telefono.length() >1){
			telefonoTercero.setLada(telefono.substring(0,2));
			telefonoTercero.setTelefono(telefono.substring(2));	
		}else{
			telefonoTercero.setLada(" ");
			telefonoTercero.setTelefono(" ");	
		}
		return telefonoTercero;
	}
	public Telefono extraeTelefonoTitular(Integer numContacto, String telefonoConLadayExt){
		Telefono telefono = new Telefono();;
		
		telefono.setNumcontacto(new Integer(1));

		String telConLada[] = telefonoConLadayExt==null?"  ".split(" "):telefonoConLadayExt.trim().split(" ");
		String sTelefono="";
		for(int i=0;i<telConLada.length; i++){
			if(i==0){
				if(!"".equals(telConLada[i].trim()))
					sTelefono=telConLada[i];
			}else{
				if(!"".equals(telConLada[i].trim()))
					sTelefono= sTelefono +telConLada[i];
			}
		}
				
		if(sTelefono.length() >1){
			telefono.setLada(sTelefono.substring(0,2));
			telefono.setTelefono(sTelefono.substring(2));	
		}else{
			telefono.setLada(" ");
			telefono.setTelefono(" ");	
		}
		return telefono;
	}
//	@SuppressWarnings("finally")
//	public TokenPucRes invocarServicioPBGeneraToken(String postMethod, Servicio servicio) throws ServerClientException {
//		
//		Map<String,String> parametrosMap = new HashMap<String,String>();
//		TokenPucRes respuesta =new TokenPucRes();
//		
//		URL url;
//		HttpURLConnection conn = null;
//		
//		String strUrl= servicio.getUri() +(servicio.getPort()==null?"":":"+servicio.getPort().toString())
//				+"/"+postMethod;
//		try {
//			StringBuilder postData = new StringBuilder();
//			
//			parametrosMap.put("user", servicio.getUsername());
//			parametrosMap.put("password", servicio.getPassword());
//			
//	        for (Map.Entry<String,String> param : parametrosMap.entrySet()) {
//	            if (postData.length() != 0) 
//	            	postData.append('&');
//	            postData.append(URLEncoder.encode(param.getKey(), "UTF-8"));
//	            postData.append('=');
//	            postData.append(URLEncoder.encode(String.valueOf(param.getValue()), "UTF-8"));
//	        }
//	        byte[] postDataBytes = postData.toString().getBytes("UTF-8");
//			
//			System.out.println("Conectando a:" + strUrl);
//
//			url = new URL(strUrl);
//			conn = (HttpURLConnection) url.openConnection();
//			
//
//			conn.setDoOutput(true);
//			conn.setRequestMethod("POST");
//			conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
//	        conn.setRequestProperty("Content-Length", String.valueOf(postDataBytes.length));
//	        conn.getOutputStream().write(postDataBytes);
//	        
//			// create ObjectMapper instance
//			ObjectMapper objectMapper = new ObjectMapper();
//			
//			 respuesta = objectMapper.readValue(conn.getInputStream(), TokenPucRes.class);
//			
//			if(respuesta.getCodigo()!=null && respuesta.getCodigo().intValue()!=0){
//				throw new ServerClientException("Error en consulta de cliente:"+respuesta.getMensaje() );
//			}
//			
//			System.out.println("Datos salida planes:\n" +"codigo:"+ respuesta.getCodigo());
//			System.out.println("Datos salida planes:\n" +"user:"+respuesta.getUser()  );
//			System.out.println("Datos salida planes:\n" +"token:"+respuesta.getToken() );
//			System.out.println("Datos salida planes:\n" +"mensaje:"+respuesta.getMensaje());
//			
//		} catch (MalformedURLException e) {
//			System.out.println("Excepcion(MUE) en llamado a WS:\n"
//					+ e.getMessage());
//			e.printStackTrace();
//
//		} catch (IOException e) {
//			System.out.println("Excepcion(IOE) en llamado a WS:\n"
//					+ e.getMessage());
//
//			if (conn.getResponseCode() != 200 && conn.getErrorStream() != null) {
//				ObjectMapper mapper2 = null;// new ObjectMapper();
//				mapper2 = new ObjectMapper();
//				Map<String, Object> myMap2 = new HashMap<String, Object>();
//
//				myMap2 = mapper2
//						.readValue(conn.getErrorStream(), HashMap.class);
//				Object listaAmor2 = (Object) myMap2.get("data");
//				String mensaje = (String) listaAmor2;
//				System.out.println("+++Detalle error " + conn.getResponseCode() + "-->"
//						+ mensaje +"<--");
//			}
//		} catch (Exception e) {
//			System.out.println("Excepcion(Exc) en llamado a WS:"
//					+ e.getMessage());
//			e.printStackTrace();
//		} finally {
//			if (conn != null) {
//				conn.disconnect();
//			}
//			return respuesta;
//		}
//	}
//}
//@SuppressWarnings("finally")

//no se usa
//public Map<String, Object> invocarServicioPucBucPOST(String postMethod, 
//		Map<String,String> paramMap,String JsonString, Servicio servicio) throws ServerClientException {
//	
//	Map<String, Object> myMap = new HashMap<String, Object>();
//	URL url;
//	HttpURLConnection httpUrlConnection = null;
//	
//	String strUrl= servicio.getUri() +(servicio.getPort()==null?"":":"+servicio.getPort().toString())
//			+"/"+postMethod;
//	try {
//		StringBuilder postData = new StringBuilder();
//		
//		paramMap.put("user", servicio.getUsername()+"sdfs");
//		paramMap.put("password", servicio.getPassword());
//		
//        for (Map.Entry<String,String> param : paramMap.entrySet()) {
//            if (postData.length() != 0) 
//            	postData.append('&');
//            postData.append(URLEncoder.encode(param.getKey(), "UTF-8"));
//            postData.append('=');
//            postData.append(URLEncoder.encode(String.valueOf(param.getValue()), "UTF-8"));
//        }
//        byte[] postDataBytes = postData.toString().getBytes("UTF-8");
//		
//		
//		System.out.println("Conectando a:" + strUrl);
//
//		url = new URL(strUrl);
//		httpUrlConnection = (HttpURLConnection) url.openConnection();
//		
//
//		httpUrlConnection.setDoOutput(true);
//		httpUrlConnection.setRequestMethod("POST");
//		httpUrlConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
//        httpUrlConnection.setRequestProperty("Content-Length", String.valueOf(postDataBytes.length));
//        httpUrlConnection.getOutputStream().write(postDataBytes);
//        
//		// create ObjectMapper instance
//		ObjectMapper objectMapper = new ObjectMapper();
//		
//		TokenPucRes respuesta = objectMapper.readValue(httpUrlConnection.getInputStream(), TokenPucRes.class);
//		myMap = objectMapper.readValue(httpUrlConnection.getInputStream(), HashMap.class);
//		Object mensaje =(Object) myMap.get("mensaje");
//		Integer codigo =(Integer) myMap.get("codigo");;
//		
//		Object token=(Object) myMap.get("token");
//		Object user=(Object) myMap.get("user");
//		
//		if(codigo !=null && codigo.intValue() != 0 ){
//			throw new ServerClientException("Error en consulta de cliente:"+mensaje );
//		}
//		String cadenaJson = null;
//		 // JSON string to Java object
//		
//		
//		System.out.println("Datos salida planes:\n" +"codigo:"+ codigo  );
//		System.out.println("Datos salida planes:\n" +"user:"+user  );
//		System.out.println("Datos salida planes:\n" +"token:"+token );
//		System.out.println("Datos salida planes:\n" +"mensaje:"+mensaje  );
//	} catch (MalformedURLException e) {
//		System.out.println("Excepcion(MUE) en llamado a WS:\n"
//				+ e.getMessage());
//		e.printStackTrace();
//
//	} catch (IOException e) {
//		System.out.println("Excepcion(IOE) en llamado a WS:\n"
//				+ e.getMessage());
//
//		if (httpUrlConnection.getResponseCode() != 200 && httpUrlConnection.getErrorStream() != null) {
//			ObjectMapper mapper2 = null;// new ObjectMapper();
//			mapper2 = new ObjectMapper();
//			Map<String, Object> myMap2 = new HashMap<String, Object>();
//
//			myMap2 = mapper2
//					.readValue(httpUrlConnection.getErrorStream(), HashMap.class);
//			Object listaAmor2 = (Object) myMap2.get("data");
//			String mensaje = (String) listaAmor2;
//			System.out.println("+++Detalle error " + httpUrlConnection.getResponseCode() + "-->"
//					+ mensaje +"<--");
//		}
//	} catch (Exception e) {
//		System.out.println("Excepcion(Exc) en llamado a WS:"
//				+ e.getMessage());
//		e.printStackTrace();
//	} finally {
//		if (httpUrlConnection != null) {
//			httpUrlConnection.disconnect();
//		}
//		return myMap;
//	}
//}
//@SuppressWarnings("finally")
// no se usa
//public Map<String, Object> invocarServicioPucBucGET(String postMethod, 
//		Map<String,String> paramMap, Servicio servicio) throws ServerClientException {
//	
//	Map<String, Object> myMap = new HashMap<String, Object>();
//	URL url;
//	HttpURLConnection httpUrlConnection = null;
//	String sToken=null;
//	String strUrl= servicio.getUri() +(servicio.getPort()==null?"":":"+servicio.getPort().toString())
//			+"/"+postMethod;
//	try {
//            for (Map.Entry < String, String > item: paramMap.entrySet()) {
//             String key = URLEncoder.encode(item.getKey(), "UTF-8");
//             String value = URLEncoder.encode(item.getValue(), "UTF-8");
//             
//             if("token".equals(item.getKey())){
//	            	sToken=String.valueOf(item.getValue());
//	            }else{
//		             if (!strUrl.contains("?")) {
//		            	 strUrl += "?" + key + "=" + value;
//		             } else {
//		            	 strUrl += "&" + key + "=" + value;
//		             }
//	            }
//             
//            }
//		
//		System.out.println("Conectando a:" + strUrl);
//		
//		
//		url = new URL(strUrl);
//		httpUrlConnection = (HttpURLConnection) url.openConnection();
//		if(sToken!=null &&!"".equals(sToken)){
//			
//			String basicAuth ="" + new String(sToken);//new String(Base64.getEncoder().encode(sToken.getBytes()));
//
//			httpUrlConnection.setRequestProperty("Authorization", basicAuth);
//		}
//		httpUrlConnection.setUseCaches(false);
//		httpUrlConnection.setRequestProperty("charset", "utf-8");
//
//		httpUrlConnection.setRequestMethod("GET");
//		
//		httpUrlConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
//
//		// create ObjectMapper instance
//		ObjectMapper objectMapper = new ObjectMapper();;
//		
//
//		myMap = objectMapper.readValue(httpUrlConnection.getInputStream(), HashMap.class);
//		Object error =(Object) myMap.get("error");
//		
//		Integer codigo ;
//		String message  ;
//		if(error!=null){
//			Map<String, Object> errorPeticion =(Map<String, Object>)error;
//			codigo = (Integer) errorPeticion.get("code");
//			message =(String) errorPeticion.get("message");
//			if(codigo.intValue() > 200 && codigo.intValue() <300 ){
//				throw new ServerClientException("Error en consulta de cliente:"+message );
//			}
//			
//		}
//		System.out.println("Datos salida planes:\n" +"mensaje:"  );;
//		
//	} catch (MalformedURLException e) {
//		System.out.println("Excepcion(MUE) en llamado a WS:\n"
//				+ e.getMessage());
//		e.printStackTrace();
//
//	} catch (IOException e) {
//		System.out.println("Excepcion(IOE) en llamado a WS:\n"
//				+ e.getMessage());
//
//		if (httpUrlConnection.getResponseCode() != 200 && httpUrlConnection.getErrorStream() != null) {
//			ObjectMapper mapper2 = null;// new ObjectMapper();
//			mapper2 = new ObjectMapper();
//			Map<String, Object> myMap2 = new HashMap<String, Object>();
//
//			myMap2 = mapper2
//					.readValue(httpUrlConnection.getErrorStream(), HashMap.class);
//			Object listaAmor2 = (Object) myMap2.get("mensaje");
//			String mensaje = (String) listaAmor2;
//			System.out.println("+++Detalle error " + httpUrlConnection.getResponseCode() + "-->"
//					+ mensaje +"<--");
//		}
//	} catch (Exception e) {
//		System.out.println("Excepcion(Exc) en llamado a WS:"
//				+ e.getMessage());
//		e.printStackTrace();
//	} finally {
//		if (httpUrlConnection != null) {
//			httpUrlConnection.disconnect();
//		}
//		return myMap;
//	}
//}

	//No se usa
//@SuppressWarnings("finally")
//public TokenPucRes invocarServicioPBGeneraToken(String postMethod, Servicio servicio) throws ServerClientException {
//	
//	Map<String,String> parametrosMap = new HashMap<String,String>();
//	TokenPucRes respuesta =new TokenPucRes();
//	
//	URL url;
//	HttpURLConnection httpUrlConnection = null;
//	
//	//if(!"".equals(servicio.getKeyStorePath())){
//        System.setProperty("https.protocols", "TLSv1,TLSv1.1,TLSv1.2");
//	//}
//	
//	if (StringUtils.isNotBlank(servicio.getKeyStorePath())) {
//		System.setProperty("javax.net.ssl.trustStore",servicio.getKeyStorePath());
//        System.setProperty("javax.net.ssl.trustStorePassword","finankeystore");
//	}
//
//        
//        
//	String strUrl= servicio.getUri() +(servicio.getPort()==null?"":":"+servicio.getPort().toString())
//			+"/"+postMethod;
//	try {
//		StringBuilder postData = new StringBuilder();
//		
//		parametrosMap.put("user", servicio.getUsername());
//		parametrosMap.put("password", servicio.getPassword());
//		
//        for (Map.Entry<String,String> param : parametrosMap.entrySet()) {
//            if (postData.length() != 0) 
//            	postData.append('&');
//            postData.append(URLEncoder.encode(param.getKey(), "UTF-8"));
//            postData.append('=');
//            postData.append(URLEncoder.encode(String.valueOf(param.getValue()), "UTF-8"));
//        }
//        byte[] postDataBytes = postData.toString().getBytes("UTF-8");
//		
//		System.out.println("Conectando a:" + strUrl);
//
//		url = new URL(strUrl);
//		httpUrlConnection = (HttpURLConnection) url.openConnection();//SI
//		
//
//		httpUrlConnection.setDoOutput(true);//SI
//		httpUrlConnection.setRequestMethod("POST");//SI
//		httpUrlConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");//SI.
//        httpUrlConnection.setRequestProperty("Content-Length", String.valueOf(postDataBytes.length));//SI
//        httpUrlConnection.getOutputStream().write(postDataBytes);//SI -ojo
//        
//        StringBuilder sb = new StringBuilder();
//        if (HttpURLConnection.HTTP_OK == httpUrlConnection.getResponseCode()) {
//			InputStream is = httpUrlConnection.getInputStream();
//			BufferedReader br =    new BufferedReader(new InputStreamReader(is,"UTF-8"));
//
//			for (String line = br.readLine(); line != null; line = br
//					.readLine()) {
//				sb.append(line);
//			}
//			is.close();
//		}
//        
//		// create ObjectMapper instance
//		ObjectMapper objectMapper = new ObjectMapper();
//		
//		 respuesta = objectMapper.readValue(httpUrlConnection.getInputStream(), TokenPucRes.class);
//		
//		if(respuesta.getCodigo()!=null && respuesta.getCodigo().intValue()!=0){
//			throw new ServerClientException("Error en consulta de cliente:"+respuesta.getMensaje() );
//		}
//		
//		System.out.println("Datos salida planes:\n" +"codigo:"+ respuesta.getCodigo());
//		System.out.println("Datos salida planes:\n" +"user:"+respuesta.getUser()  );
//		System.out.println("Datos salida planes:\n" +"token:"+respuesta.getToken() );
//		System.out.println("Datos salida planes:\n" +"mensaje:"+respuesta.getMensaje());
//		
//	} catch (MalformedURLException e) {
//		System.out.println("Excepcion(MUE) en llamado a WS:\n"
//				+ e.getMessage());
//		e.printStackTrace();
//
//	} catch (IOException e) {
//		System.out.println("Excepcion(IOE) en llamado a WS:\n"
//				+ e.getMessage());
//
//		if (httpUrlConnection.getResponseCode() != 200 && httpUrlConnection.getErrorStream() != null) {
//			ObjectMapper mapper2 = null;// new ObjectMapper();
//			mapper2 = new ObjectMapper();
//			Map<String, Object> myMap2 = new HashMap<String, Object>();
//
//			myMap2 = mapper2
//					.readValue(httpUrlConnection.getErrorStream(), HashMap.class);
//			Object listaAmor2 = (Object) myMap2.get("data");
//			String mensaje = (String) listaAmor2;
//			System.out.println("+++Detalle error " + httpUrlConnection.getResponseCode() + "-->"
//					+ mensaje +"<--");
//		}
//	} catch (Exception e) {
//		System.out.println("Excepcion(Exc) en llamado a WS:"
//				+ e.getMessage());
//		e.printStackTrace();
//	} finally {
//		if (httpUrlConnection != null) {
//			httpUrlConnection.disconnect();
//		}
//		return respuesta;
//	}
//}
@SuppressWarnings({ "finally", "unchecked" })
public DatosClientePucResp invocarServicioPBConsultarCte(String postMethod, 
		Map<String,String> paramMap, Servicio servicio) throws ServerClientException {
	
	@SuppressWarnings("unused")
	Map<String, Object> myMap = new HashMap<String, Object>();
	URL url;
	HttpURLConnection conn = null;
	String sToken=null;
	DatosClientePucResp resultado = null;
	String strUrl= servicio.getUri() +(servicio.getPort()==null?"":":"+servicio.getPort().toString())
			+"/"+postMethod;
	try {
		for (Map.Entry<String, String> item : paramMap.entrySet()) {
			String key = URLEncoder.encode(item.getKey(), "UTF-8");
			String value = URLEncoder.encode(item.getValue(), "UTF-8");

			if ("token".equals(item.getKey())) {
				sToken = String.valueOf(item.getValue());
			} else {
				if (!strUrl.contains("?")) {
					strUrl += "?" + key + "=" + value;
				} else {
					strUrl += "&" + key + "=" + value;
				}
			}
		}
		
		System.out.println("Conectando a:" + strUrl);
		
		url = new URL(strUrl);
		conn = (HttpURLConnection) url.openConnection();
		if(sToken!=null &&!"".equals(sToken)){
			
			String basicAuth ="" + new String(sToken);//new String(Base64.getEncoder().encode(sToken.getBytes()));

			conn.setRequestProperty("Authorization", basicAuth);
		}
		conn.setUseCaches(false);
		conn.setRequestProperty("charset", "utf-8");

		conn.setRequestMethod("GET");
		
		conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");

		// create ObjectMapper instance
		ObjectMapper objectMapper = new ObjectMapper();
		
//		String strResultado =conn.getInputStream().toString();
		BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
		StringBuilder sb = new StringBuilder();
		for (int data = reader.read(); data != -1; data = reader.read()) {
		    sb.append((char)data);
		}

		System.out.println(sb.toString());
		String strResultado =sb.toString();
		
//		strResultado ="{\"error\": {\"code\": 0,\"message\": \"Ok\"},\"result\": [{\"idPUC\": \"1234\",\"bucPuc\": \"2\",\"apellidoPaterno\": \"Cocoletzi\",\"apellidoMaterno\": \"Cuamatzi\",\"nombre\": \"Saul\",\"fechaNacimiento\": \"27/08/1980\",\"sexo\": \"1\",\"rfc\": \"Fapstes8\",\"curp\": \"CURP859685TLCPAD\",\"idNacionalidad\": \"1\",\"eMail\": \"Correo@correo.com\",\"cveSucursal\": \"00100\",\"geoLocalSucursal\": {\"latitud\": \"19.000\",\"longitud\": \"-185965\"},\"idUsuario\": \"6666\"}],\"status\": true,\"timeUpdated\": 0}";
		resultado = objectMapper.readValue(strResultado, DatosClientePucResp.class);
//		JsonNode jsonNode = objectMapper.readTree(strResultado);
//		JsonNode jsonNode2 =  jsonNode.get("error");
//		String dato =jsonNode2.get("code").asText();
		
		if(resultado.getError()!=null &&resultado.getError().getCode()!=null ){
			System.out.println("Datos salida consulta cliente :\n" +"codigo :" + resultado.getError().getCode()  );
			if(resultado.getError()!=null &&resultado.getError().getMessage()!=null ){
				System.out.println("Datos salida consulta cliente :\n" +"mensaje :" + resultado.getError().getMessage()  );
			}
				
			if(resultado.getError().getCode().intValue()!=0){
				throw new ServerClientException("Error en consulta de cliente:"+resultado.getError().getMessage() );
			}
		}
		System.out.println("Datos salida consuta cliente:\n" +"mensaje:"  );
		
	} catch (MalformedURLException e) {
		System.out.println("Excepcion(MUE) en llamado a WS:\n"
				+ e.getMessage());
		e.printStackTrace();

	} catch (IOException e) {
		System.out.println("Excepcion(IOE) en llamado a WS:\n"
				+ e.getMessage());

		if (conn.getResponseCode() != 200 && conn.getErrorStream() != null) {
			Map<String, Object> myMap2 = new HashMap<String, Object>();
			Map<String, Object> respuesta = new HashMap<String,Object>();
			ObjectMapper objectMapper = new ObjectMapper();
			respuesta = objectMapper.readValue(conn.getErrorStream(), HashMap.class);;
			myMap2 =(Map<String, Object>) respuesta.get("error");
			Integer code = (Integer) myMap2.get("code");
			if(code.intValue() !=0){
				String mensaje =(String) myMap2.get("message");
				System.out.println(mensaje);
			}
		}
	} catch (Exception e) {
		System.out.println("Excepcion(Exc) en llamado a WS:"
				+ e.getMessage());
		e.printStackTrace();
	} finally {
		if (conn != null) {
			conn.disconnect();
		}
		return resultado;
	}
}
@SuppressWarnings({ "finally", "unchecked" })
public DatosPersonaPucResp invocarServicioPBConsultarPersona(String postMethod, 
		String token, Servicio servicio
		) throws ServerClientException {
	
	Map<String, Object> myMap = new HashMap<String, Object>();
	URL url;
	HttpURLConnection conn = null;
	String sToken=null;
//	DatosClientePucResp resultado = null;
	DatosPersonaPucResp resultado = new  DatosPersonaPucResp();
	ErrorPuc error;
	
	String strUrl= servicio.getUri() +(servicio.getPort()==null?"":":"+servicio.getPort().toString())
			+"/PBPSWsPuc/api/automotriz/recupera/persona/"+postMethod;
	try {
//		for (Map.Entry<String, String> item : paramMap.entrySet()) {
//			String key = URLEncoder.encode(item.getKey(), "UTF-8");
//			String value = URLEncoder.encode(item.getValue(), "UTF-8");
//
//			if ("token".equals(item.getKey())) {
//				sToken = String.valueOf(item.getValue());
//			} 
//		}
		sToken = token;
		System.out.println("Conectando a:" + strUrl);
		
		url = new URL(strUrl);
		conn = (HttpURLConnection) url.openConnection();
		if(sToken!=null &&!"".equals(sToken)){
			
			String basicAuth ="" + new String(sToken);//new String(Base64.getEncoder().encode(sToken.getBytes()));

			conn.setRequestProperty("Authorization", basicAuth);
		}
		conn.setUseCaches(false);
		conn.setRequestProperty("charset", "utf-8");

		conn.setRequestMethod("GET");
		
		conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");

		// create ObjectMapper instance
		ObjectMapper objectMapper = new ObjectMapper();
		BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
		StringBuilder sb = new StringBuilder();
		for (int data = reader.read(); data != -1; data = reader.read()) {
		    sb.append((char)data);
		}

		System.out.println(sb.toString());
		String strResultado =sb.toString();
		
		resultado =new DatosPersonaPucResp();
		objectMapper.configure(  DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

		resultado =(DatosPersonaPucResp)		objectMapper.readValue(strResultado, DatosPersonaPucResp.class);
		
		if(resultado.getError()!=null &&resultado.getError().getCode()!=null ){
			System.out.println("Datos salida consulta cliente :\n" +"codigo :" + resultado.getError().getCode()  );
			if(resultado.getError()!=null &&resultado.getError().getMessage()!=null ){
				System.out.println("Datos salida consulta cliente :\n" +"mensaje :" + resultado.getError().getMessage()  );
			}
				
			if(resultado.getError().getCode().intValue()!=0){
				throw new ServerClientException("Error en consulta de cliente:"+resultado.getError().getMessage() );
			}
			
			System.out.println("DATOS DE PERSONA:"+ resultado.getResult().toString());
			
			if(resultado.getResult().getDomicilios().size()!=0){
				for(DomiPersona dom :resultado.getResult().getDomicilios()){
					System.out.println("DATOS DE DOMICLIOS:"+ dom.toString());
				}
			}
			if(resultado.getResult().getEmpleo()!=null){
				System.out.println("DATOS DE EMPLEO:"+ resultado.getResult().getEmpleo().toString());
			}
			if(resultado.getResult().getCorreos().size()!=0){
				for(Correo correo :resultado.getResult().getCorreos()){
					System.out.println("DATOS DE CORREOS:"+ correo.toString());
				}
			}
			if(resultado.getResult().getTelefonos().size()!=0){
				for(Telefono tel :resultado.getResult().getTelefonos()){
					System.out.println("DATOS DE TELEFONO:"+ tel.toString());
				}
			}
			
			if(resultado.getResult().getPaginasWeb()!= null&&resultado.getResult().getPaginasWeb().size()!=0){
				for(PaginaWeb pagina :resultado.getResult().getPaginasWeb()){
					System.out.println("DATOS DE PAGINAS WEB:"+ pagina.toString());
				}
			}
			if(resultado.getResult().getPep()!=null){
				System.out.println("DATOS DE EMPLEO:"+ resultado.getResult().getPep().toString());
			}
			
			if(resultado.getResult().getRelsWeb().size()!=0){
				for(RelacioneWeb relacion :resultado.getResult().getRelsWeb()){
					System.out.println("DATOS DE RELACIONES WEB:"+ relacion.toString());
				}
			} 
			if(resultado.getResult().getTerceros().size()!=0){
				for(TerceroPers tercero :resultado.getResult().getTerceros()){
					System.out.println("DATOS DE RELACIONES WEB:"+ tercero.toString());
					if(tercero.getDomicilios().size()!=0){
						for(DomiPersona dom :resultado.getResult().getDomicilios()){
							System.out.println("DATOS DE DOMICLIOS TERCS:"+ dom.toString());
						}
					}
					if(tercero.getTelefonos().size()!=0){
						for(TelefonoTerc tel :tercero.getTelefonos()){
							System.out.println("DATOS DE DOMICLIOS TERCS:"+ tel.toString());
						}
					}	
					if(tercero.getCorreos().size()!=0){
						for(CorreoTerc correoTerc :tercero.getCorreos()){
							System.out.println("DATOS DE TELEFONOS TERCS:"+ correoTerc.toString());
						}
					}
				
				
				}
			}
			
		}
		System.out.println("Datos salida consuta cliente:\n" +"mensaje:"  );
		
	} catch (MalformedURLException e) {
		System.out.println("Excepcion(MUE) en llamado a WS:\n"
				+ e.getMessage());
		e.printStackTrace();

	} catch (IOException e) {
		System.out.println("Excepcion(IOE) en llamado a WS:\n"
				+ e.getMessage());

		if (conn.getResponseCode() != 200 && conn.getErrorStream() != null) {
			Map<String, Object> myMap2 = new HashMap<String, Object>();
			Map<String, Object> respuesta = new HashMap<String,Object>();
			ObjectMapper objectMapper = new ObjectMapper();
			respuesta = objectMapper.readValue(conn.getErrorStream(), HashMap.class);;
			myMap2 =(Map<String, Object>) respuesta.get("error");
			Integer code = (Integer) myMap2.get("respondeCode");
			if(code.intValue() !=0){
				String mensaje =(String) myMap2.get("message");
				System.out.println(mensaje);
			}
		}
	} catch (Exception e) {
		System.out.println("Excepcion(Exc) en llamado a WS:"
				+ e.getMessage());
		e.printStackTrace();
	} finally {
		if (conn != null) {
			conn.disconnect();
		}
		return resultado;
	}
}
@SuppressWarnings("finally")
public DatosClienteAltaPucResp  invocarServicioPBIngresarCliente(String postMethod, String sToken,DatosClienteAltaPUCReq datos, Servicio servicio) throws ServerClientException {
	
	Map<String, Object> respuesta = new HashMap<String,Object>();
	DatosClienteAltaPucResp resp= new DatosClienteAltaPucResp();
	URL url;
	HttpURLConnection conn = null;
	
	String strUrl= servicio.getUri() +(servicio.getPort()==null?"":":"+servicio.getPort().toString())
			+"/"+postMethod;
	try {
		ObjectMapper objectMapperReq = new ObjectMapper();
		
        byte[] postDataBytes = objectMapperReq.writeValueAsBytes(datos);
		
		System.out.println("Conectando a:" + strUrl);

		url = new URL(strUrl);
		conn = (HttpURLConnection) url.openConnection();
		

		conn.setDoOutput(true);
		conn.setRequestMethod("POST");
		if(sToken!=null &&!"".equals(sToken)){
			
			String basicAuth ="" + new String(sToken);//new String(Base64.getEncoder().encode(sToken.getBytes()));

			conn.setRequestProperty("Authorization", basicAuth);
		}
		conn.setRequestProperty("Content-Type", "application/json");
        conn.setRequestProperty("Content-Length", String.valueOf(postDataBytes.length));
        conn.getOutputStream().write(postDataBytes);
        
        BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
		StringBuilder sb = new StringBuilder();
		for (int data = reader.read(); data != -1; data = reader.read()) {
		    sb.append((char)data);
		}

		System.out.println(sb.toString());
		String strResultado =sb.toString();
		
		if (conn.getResponseCode() != 200 && conn.getErrorStream() != null) {
			ObjectMapper mapper2 = null;
			mapper2 = new ObjectMapper();
			Map<String, Object> myMap2 = new HashMap<String, Object>();

			myMap2 = mapper2.readValue(conn.getErrorStream(), HashMap.class);
			
			respuesta = (Map<String, Object>) myMap2.get("error");
			
			String mensaje = (String) respuesta.get("message");
			System.out.println("+++Detalle error " + (Integer) respuesta.get("code") + "-->"
					+ mensaje +"<--");
			
		}else{
			ObjectMapper objectMapper = new ObjectMapper();
			objectMapper.configure(
				    DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

			resp = objectMapper.readValue(strResultado, DatosClienteAltaPucResp.class);
			Map<String, Object> myMap = new HashMap<String, Object>();
			
//			 resp= 
//		objectMapper.readValue(conn.getInputStream(),  DatosClienteAltaPucResp.class);
			
//			myMap =(Map<String, Object>) respuesta.get("error");
//			Integer code = (Integer) myMap.get("code");
//			if(code.intValue() !=0){
//				String mensaje =(String) myMap.get("message");
//				System.out.println(mensaje);
//			}else{
//				
//			}
		}
//		String cad =objectMapper.readValue(conn.getInputStream(), String.class);;
//		if(respuesta.getCodigo()!=null && respuesta.getCodigo().intValue()!=0){
//			throw new ServerClientException("Error en consulta de cliente:"+respuesta.getMensaje() );
//		}
//		
//		System.out.println("Datos salida planes:\n" +"codigo:"+ respuesta.getCodigo());
//		System.out.println("Datos salida planes:\n" +"user:"+respuesta.getUser()  );
//		System.out.println("Datos salida planes:\n" +"token:"+respuesta.getToken() );
//		System.out.println("Datos salida planes:\n" +"mensaje:"+respuesta.getMensaje());
		
	} catch (MalformedURLException e) {
		System.out.println("Excepcion(MUE) en llamado a WS:\n"
				+ e.getMessage());
		e.printStackTrace();

	} catch (IOException e) {
		System.out.println("Excepcion(IOE) en llamado a WS:\n"
				+ e.getMessage());

		if (conn.getResponseCode() != 200 && conn.getErrorStream() != null) {
			ObjectMapper mapper2 = null;// new ObjectMapper();
			mapper2 = new ObjectMapper();
			Map<String, Object> myMap2 = new HashMap<String, Object>();

			myMap2 = mapper2.readValue(conn.getErrorStream(), HashMap.class);;
			resp.setError(new ErrorPuc() );
			
			Map<String, Object> errorMap = (Map<String, Object>) myMap2.get("error");
			resp.getError().setCode((Integer)errorMap.get("code"));
			resp.getError().setMessage((String)errorMap.get("message"));
//			String mensaje = (String) listaAmor2;
			System.out.println("+++Detalle error " + conn.getResponseCode() + "-->"
					 +resp.getError().getMessage()
					
);
			//						+ mensaje +"<--");
		}
	} catch (Exception e) {
		System.out.println("Excepcion(Exc) en llamado a WS:"
				+ e.getMessage());
		e.printStackTrace();
	} finally {
		if (conn != null) {
			conn.disconnect();
		}
		return resp;
	}
}



//	private void guardarPldRiesgoBajo(Long idPersona, Long idProsOper, Long calificacion, String comentario) throws FinanMadridException{
//		
//		FmatfTpldValidacion fmatfTpldValidacion = (FmatfTpldValidacion) findUniqueByProperties(FmatfTpldValidacion.class, "prospectoOperaciones.idProsOper = ? and idTipoPerPld = 1 ", idProsOper);
//
//       //	FmatfTpldValidacion fmatfTpldValidacion = wsPldManejador.consultarPld(solicitante.getId().getIdProsOper());
//    	
//		if(fmatfTpldValidacion != null){
//			fmatfTpldValidacion.setFecha(new Date());
//			fmatfTpldValidacion.setDictamen(comentario);
//			if(calificacion!= null){
//				fmatfTpldValidacion.setFmatfTcatClasificacionRies(new FmatfTcatClasificacionRies());
//				fmatfTpldValidacion.getFmatfTcatClasificacionRies().setIdClasificacion(calificacion);
//			}
//			fmatfTpldValidacion.setCatPersonas(new CatPersonas(SiafaConstantes.UNO_LONG));
//			fmatfTpldValidacion.setUsuario("PUC_BUC");
//			fmatfTpldValidacion.setFisicas(new Fisicas(idPersona));
//			guardar(fmatfTpldValidacion);	
//		}else{
//			FmatfTpldValidacion fmatfTpldValidacionNuevo = new FmatfTpldValidacion();
//			fmatfTpldValidacionNuevo.setFecha(new Date());
//			fmatfTpldValidacionNuevo.setDictamen(comentario);
//			if(calificacion!= null){
//				fmatfTpldValidacionNuevo.setFmatfTcatClasificacionRies(new FmatfTcatClasificacionRies());
//				fmatfTpldValidacionNuevo.getFmatfTcatClasificacionRies().setIdClasificacion(calificacion);
//			}
//			if(idProsOper != null){
//				fmatfTpldValidacionNuevo.setProspectoOperaciones(new ProspectoOperaciones());
//				fmatfTpldValidacionNuevo.getProspectoOperaciones().setIdProsOper(idProsOper);
//			}
//			fmatfTpldValidacionNuevo.setCatPersonas(new CatPersonas(SiafaConstantes.UNO_LONG));
//			fmatfTpldValidacionNuevo.getCatPersonas().setTipoPersona(TipoPersonaSolicitud.TITULAR.getId());
//			fmatfTpldValidacionNuevo.setUsuario("PUC_BUC");
//			fmatfTpldValidacionNuevo.setIdTipoPerPld(TipoPersonaSolicitud.TITULAR.getId());
//			fmatfTpldValidacionNuevo.setFisicas(new Fisicas(idPersona));
//			guardar(fmatfTpldValidacionNuevo);	
//		}
//      
//		FmatfTBitPld fmatfTBitPld = new FmatfTBitPld();
//		fmatfTBitPld.setCatUsuarios(new CatUsuarios(2686L));
//		fmatfTBitPld.setFmatfTcatClasificacionRies(new FmatfTcatClasificacionRies(calificacion));
//		fmatfTBitPld.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
//		fmatfTBitPld.setFecha(new Date());
//		fmatfTBitPld.setDictamen(comentario);
//		guardar(fmatfTBitPld);
//		
//		
//		
//	}
		
	@SuppressWarnings({ "finally", "unchecked" })
	public DatosDocumentoPucResp invocarServicioPBConsultarDocumentos(String postMethod, 
			String token, Servicio servicio
			) throws ServerClientException {
		
		Map<String, Object> myMap = new HashMap<String, Object>();
		URL url;
		HttpURLConnection conn = null;
		String sToken=null;
		DatosDocumentoPucResp resultado = new  DatosDocumentoPucResp();
		ErrorPuc error;
		
		String strUrl= servicio.getUri() +(servicio.getPort()==null?"":":"+servicio.getPort().toString())+ "/"
				+postMethod;
		try {
			sToken = token;
			System.out.println("Conectando a:" + strUrl);
			
			url = new URL(strUrl);
			conn = (HttpURLConnection) url.openConnection();
			if(sToken!=null &&!"".equals(sToken)){
				
				String basicAuth ="" + new String(sToken);//new String(Base64.getEncoder().encode(sToken.getBytes()));

				conn.setRequestProperty("Authorization", basicAuth);
			}
			conn.setUseCaches(false);
			conn.setRequestProperty("charset", "utf-8");

			conn.setRequestMethod("GET");
			
			conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");

			// create ObjectMapper instance
			ObjectMapper objectMapper = new ObjectMapper();
			BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
			StringBuilder sb = new StringBuilder();
			for (int data = reader.read(); data != -1; data = reader.read()) {
			    sb.append((char)data);
			}

			System.out.println(sb.toString());
			String strResultado =sb.toString();
			
			resultado =new DatosDocumentoPucResp();
			objectMapper.configure(  DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

			resultado =(DatosDocumentoPucResp)		objectMapper.readValue(strResultado, DatosDocumentoPucResp.class);

			if(resultado.getError()!=null &&resultado.getError().getCode()!=null ){
				System.out.println("Datos salida consulta cliente :\n" +"codigo :" + resultado.getError().getCode()  );
				if(resultado.getError()!=null &&resultado.getError().getMessage()!=null ){
					System.out.println("Datos salida consulta cliente :\n" +"mensaje :" + resultado.getError().getMessage()  );
				}
					
				if(resultado.getError().getCode().intValue()==200){
					System.out.println("DATOS DE PERSONA:"+ resultado.getResult().toString());
					//throw new ServerClientException("Error en consulta de cliente:"+resultado.getError().getMessage() );
				}
				
			}
			System.out.println("Datos salida consuta cliente:\n" +"mensaje:"  );
			
		} catch (MalformedURLException e) {
			System.out.println("Excepcion(MUE) en llamado a WS:\n"
					+ e.getMessage());
			e.printStackTrace();

		} catch (IOException e) {
			System.out.println("Excepcion(IOE) en llamado a WS:\n"
					+ e.getMessage());

			if (conn.getResponseCode() != 200 && conn.getErrorStream() != null) {
				Map<String, Object> myMap2 = new HashMap<String, Object>();
				Map<String, Object> respuesta = new HashMap<String,Object>();
				ObjectMapper objectMapper = new ObjectMapper();
				respuesta = objectMapper.readValue(conn.getErrorStream(), HashMap.class);;
				myMap2 =(Map<String, Object>) respuesta.get("error");
				Integer code = (Integer) myMap2.get("respondeCode");
				if(code.intValue() !=0){
					String mensaje =(String) myMap2.get("message");
					System.out.println(mensaje);
				}
			}
		} catch (Exception e) {
			System.out.println("Excepcion(Exc) en llamado a WS:"
					+ e.getMessage());
			//e.printStackTrace();
		} finally {
			if (conn != null) {
				conn.disconnect();
			}
			return resultado;
		}
	}
	@SuppressWarnings({ "finally", "unchecked" })
	public DatosContenidoDocPucResp invocarServicioPBrecuperaDocumento(String postMethod, 
			String token, Servicio servicio
			) throws ServerClientException {
		
		Map<String, Object> myMap = new HashMap<String, Object>();
		URL url;
		HttpURLConnection conn = null;
		String sToken=null;
//		DatosClientePucResp resultado = null;
		DatosContenidoDocPucResp resultado = new  DatosContenidoDocPucResp();
		ErrorPuc error;
		
		String strUrl= servicio.getUri() +(servicio.getPort()==null?"":":"+servicio.getPort().toString())+ "/"
				+postMethod;
		try {
			sToken = token;
			System.out.println("Conectando a:" + strUrl);
			
			url = new URL(strUrl);
			conn = (HttpURLConnection) url.openConnection();
			if(sToken!=null &&!"".equals(sToken)){
				
				String basicAuth ="" + new String(sToken);//new String(Base64.getEncoder().encode(sToken.getBytes()));

				conn.setRequestProperty("Authorization", basicAuth);
			}
			conn.setUseCaches(false);
			conn.setRequestProperty("charset", "utf-8");

			conn.setRequestMethod("GET");
			
			conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");

			// create ObjectMapper instance
			ObjectMapper objectMapper = new ObjectMapper();
			BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
			StringBuilder sb = new StringBuilder();
			for (int data = reader.read(); data != -1; data = reader.read()) {
			    sb.append((char)data);
			}

			System.out.println(sb.toString());
			String strResultado =sb.toString();
			
			resultado =new DatosContenidoDocPucResp();
			objectMapper.configure(  DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

			resultado =(DatosContenidoDocPucResp)		objectMapper.readValue(strResultado, DatosContenidoDocPucResp.class);

			if(resultado.getError()!=null &&resultado.getError().getCode()!=null ){
				System.out.println("Datos salida consulta cliente :\n" +"codigo :" + resultado.getError().getCode()  );
				if(resultado.getError()!=null &&resultado.getError().getMessage()!=null ){
					System.out.println("Datos salida consulta cliente :\n" +"mensaje :" + resultado.getError().getMessage()  );
				}
					
				if(resultado.getError().getCode().intValue()!=0){
					throw new ServerClientException("Error en consulta de cliente:"+resultado.getError().getMessage() );
				}
				
				System.out.println("DATOS DE PERSONA:"+ resultado.getResult().toString());
				
			}
			System.out.println("Datos salida consuta cliente:\n" +"mensaje:"  );
			
			
		} catch (MalformedURLException e) {
			System.out.println("Excepcion(MUE) en llamado a WS:\n"
					+ e.getMessage());
			e.printStackTrace();

		} catch (IOException e) {
			System.out.println("Excepcion(IOE) en llamado a WS:\n"
					+ e.getMessage());

			if (conn.getResponseCode() != 200 && conn.getErrorStream() != null) {
				Map<String, Object> myMap2 = new HashMap<String, Object>();
				Map<String, Object> respuesta = new HashMap<String,Object>();
				ObjectMapper objectMapper = new ObjectMapper();
				respuesta = objectMapper.readValue(conn.getErrorStream(), HashMap.class);;
				myMap2 =(Map<String, Object>) respuesta.get("error");
				Integer code = (Integer) myMap2.get("respondeCode");
				if(code.intValue() !=0){
					String mensaje =(String) myMap2.get("message");
					System.out.println(mensaje);
				}
			}
		} catch (Exception e) {
			System.out.println("Excepcion(Exc) en llamado a WS:"
					+ e.getMessage());
			e.printStackTrace();
		} finally {
			if (conn != null) {
				conn.disconnect();
			}
			return resultado;
		}
	}
	public void setConsultasPucBucManejador(
			ConsultasPucBucManejador consultasPucBucManejador) {
		this.consultasPucBucManejador = consultasPucBucManejador;
	}
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	public void setServerClientLocator(ServerClientLocator serverClientLocator) {
		this.serverClientLocator = serverClientLocator;
	}
	public void setTelefonosManejador(TelefonosService telefonosManejador) {
		this.telefonosManejador = telefonosManejador;
	}
	public void setWsPldManejador(WSPldService wsPldManejador) {
		this.wsPldManejador = wsPldManejador;
	}
	
}