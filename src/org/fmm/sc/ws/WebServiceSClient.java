package org.fmm.sc.ws;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.io.StringWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.InvalidKeyException;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SignatureException;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.List;
import java.util.Map;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.soap.SOAPException;
import javax.xml.transform.stream.StreamSource;

import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.lang.StringUtils;
import org.fmm.sc.ServerClient;
import org.fmm.sc.ServerClientException;
import org.fmm.sc.Servicio;
import org.springframework.ws.client.core.WebServiceTemplate;
import org.springframework.ws.soap.axiom.AxiomSoapMessageFactory;
import org.springframework.ws.soap.client.core.SoapActionCallback;
import org.springframework.ws.transport.http.CommonsHttpMessageSender;
import org.springframework.xml.transform.StringResult;
import org.tempuri.murguia.AutosCotizaSeguro;
import org.tempuri.murguia.AutosEmisionSeguro;
import org.tempuri.murguia.AutosEmisionSeguroResponse;
import org.tempuri.murguia.CotizacionRespuesta;
import org.w3c.dom.Document;
import org.xml.sax.InputSource;
/**
 * 
 * 
 * 
 * @author AMARROQUIN
 *
 */
public class WebServiceSClient extends ServerClient {
	
	
	private List<SoapAction> soapActionList;
	
	/**
	 * 
	 * @param accesoServidor
	 */
	public WebServiceSClient(Servicio accesoServidor) {
		super(accesoServidor);
	}
	
	public WebServiceSClient(Servicio accesoServidor,List<SoapAction> soapActionList) {
		super(accesoServidor);
		this.soapActionList = soapActionList;
	}
	
	/**
	 * 
	 * @param soapActionKey
	 * @param paramXml
	 * @param claseRespuesta
	 * @return
	 * @throws ServerClientException
	 */
	public Object invocarServicio(String soapAction, Object paramXml, Class<?> claseRespuesta) throws ServerClientException {
		try {
			
			StreamSource source = null;
			
			if (paramXml instanceof String) {
				String stringXml = (String) paramXml;
				source = new StreamSource(new StringReader(stringXml));
			} else {
				source = Marsaller.marshall(paramXml);
			}
			
			StringResult result = new StringResult();
			
			if (StringUtils.isNotBlank(servicio.getKeyStorePath())) {
				System.setProperty("javax.net.ssl.trustStore",servicio.getKeyStorePath());
		        System.setProperty("javax.net.ssl.trustStorePassword","finankeystore");
			}
			
			WebServiceTemplate webServiceTemplate = new WebServiceTemplate();
			
			AxiomSoapMessageFactory messageFactory = new AxiomSoapMessageFactory();
				messageFactory.setPayloadCaching(true);
			webServiceTemplate.setMessageFactory(messageFactory);
			
			webServiceTemplate.setDefaultUri(servicio.getUri());
			
		    
			HttpClient client = new HttpClient();
			
			if (servicio.getTimeoutConexion() != null) {
				client.getParams().setConnectionManagerTimeout(servicio.getTimeoutConexion());
				client.getParams().setSoTimeout(servicio.getTimeoutConexion());
			}
//			if (soapAction.getTimeoutTransaccion() != null) {
//				client.getParams().setSoTimeout(soapAction.getTimeoutTransaccion());
//			}
		    
		    CommonsHttpMessageSender messageSender = new CommonsHttpMessageSender(client);
		    webServiceTemplate.setMessageSender(messageSender);
		    
			webServiceTemplate.sendSourceAndReceiveToResult(source, new SoapActionCallback(soapAction),result);
			
			return Marsaller.unmarshall(claseRespuesta, result);
			
		} catch (Exception e) {
			throw new ServerClientException("Servicio "+servicio.getDescripcion()+" NO disponible ",e);
		}
		
	}
	
	public Document invocarServicio(String soapAction, Object paramXml) throws ServerClientException {
		try {
			
			StreamSource source = null;
			
			if (paramXml instanceof String) {
				String stringXml = (String) paramXml;
				source = new StreamSource(new StringReader(stringXml));
			} else {
				source = Marsaller.marshall(paramXml);
			}
			
			StringResult result = new StringResult();
			
			if (StringUtils.isNotBlank(servicio.getKeyStorePath())) {
				System.setProperty("javax.net.ssl.trustStore",servicio.getKeyStorePath());
		        System.setProperty("javax.net.ssl.trustStorePassword","finankeystore");
			}
			
			WebServiceTemplate webServiceTemplate = new WebServiceTemplate();			
			
			AxiomSoapMessageFactory messageFactory = new AxiomSoapMessageFactory();
			messageFactory.setPayloadCaching(true);
			webServiceTemplate.setMessageFactory(messageFactory);
			
			webServiceTemplate.setDefaultUri(servicio.getUri());
			
		    
			HttpClient client = new HttpClient();
			
			if (servicio.getTimeoutConexion() != null) {
				client.getParams().setConnectionManagerTimeout(servicio.getTimeoutConexion());
				client.getParams().setSoTimeout(servicio.getTimeoutConexion());
			}
//			if (soapAction.getTimeoutTransaccion() != null) {
//				client.getParams().setSoTimeout(soapAction.getTimeoutTransaccion());
//			}
		    
			    CommonsHttpMessageSender messageSender = new CommonsHttpMessageSender(client);
			    webServiceTemplate.setMessageSender(messageSender);
		    
			webServiceTemplate.sendSourceAndReceiveToResult(source, new SoapActionCallback(soapAction),result);
			
			DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
	        dbf.setNamespaceAware(true);
	        DocumentBuilder db = dbf.newDocumentBuilder();
	        StringWriter sw = (StringWriter) result.getWriter(); 
			StringBuffer sb = sw.getBuffer(); 
			InputSource is = new InputSource();
		    is.setCharacterStream(new StringReader(sb.toString()));
			
	        Document doc = db.parse(is);
			return doc;
		} catch (ServerClientException e) {	
			throw e;
		} catch (Exception e) {
			throw new ServerClientException("Servicio "+servicio.getDescripcion()+" NO disponible",e);
		}
		
	}
	
	public void invocarServicio(Long idSoapAction, Object paramXml, Class<?> claseRespuesta) throws ServerClientException {
		invocarServicio(obtenerSoapAction(idSoapAction).getAction(), paramXml, claseRespuesta);
	}
	
	/**
	 * 
	 * @param postMethod
	 * @param paramXml
	 * @return
	 * @throws ServerClientException
	 */
	public Document invocarServicioPost(String postMethod, Map<String,String> paramMap) throws ServerClientException {
		try {
			
			StringBuilder uriParametros = new StringBuilder();
			
			for (String parametro : paramMap.keySet()) {
				String valor = paramMap.get(parametro);
				if (uriParametros.length() > 0){
					uriParametros.append("&");
				}
				uriParametros.append(parametro+"="+valor);
			}
			
			
			String uri = servicio.getUri() +"/"+postMethod+ "?" +uriParametros.toString();

			// Realiza la importacion del archivo en el FTP al Documentum
			URL url = new URL(uri);
	
			// Crea el administrador de Certificados
			TrustManager[] certificados = new TrustManager[] { new X509TrustManager() {
				public java.security.cert.X509Certificate[] getAcceptedIssuers() {
					return null;
				}
	
				public void checkClientTrusted(java.security.cert.X509Certificate[] certs, String authType) {
				}
	
				public void checkServerTrusted(java.security.cert.X509Certificate[] certs, String authType) {
				}
			} };
	
			// instala los certificados y crea fábrica de conexiones
			SSLContext sc = SSLContext.getInstance("SSL");
			sc.init(null, certificados, new java.security.SecureRandom());
			HttpsURLConnection.setDefaultSSLSocketFactory(sc.getSocketFactory());
			// Verifica la URL
			HostnameVerifier hv = new HostnameVerifier() {
				public boolean verify(String urlHostName, SSLSession session) {
					 System.out.println(String.format("Error de Handshaking entre %s y %s",servicio.getUri(),session.getPeerHost()));
					return true;
				}
			};
			HttpsURLConnection.setDefaultHostnameVerifier(hv);
	
			// Abre la conexión a la URL Https
			BufferedReader bufferEntrada = new BufferedReader(new InputStreamReader(url.openStream()));
			// Llena el buffer de entrada
			String cadena = "";
			String lineaEntrada;
			while ((lineaEntrada = bufferEntrada.readLine()) != null)
				cadena += lineaEntrada;
	
			// Cerramos el buffer y la conexion
			bufferEntrada.close();
	
			// Analiza que la entrada sea un documento XML válido				
			Document docXML = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new org.xml.sax.InputSource(new StringReader(cadena)));
			return docXML;
		} catch (Exception e) {
			throw new ServerClientException("Error al invocar web service para transmitir archivo.",e);
		}
		
	}

	private SoapAction obtenerSoapAction(Long idSoapAction) throws ServerClientException {
		try {
			SoapAction action = null;
			if (soapActionList != null && !soapActionList.isEmpty()) {
				
				for (SoapAction soapAction : soapActionList) {
					if(soapAction.getIdSoapAction().equals(idSoapAction)) {
						action = soapAction;
					}
				}
			} else {
				throw new ServerClientException("No se ha configurado la tabla SoapAction..");
			}	
			return action;
		} catch (ServerClientException e) {
			throw e;
		} catch (Exception e) {
			throw new ServerClientException("Error al obtener Soap Action de la tabla SoapAction..",e);
		}
	}

	public void setSoapActionList(List<SoapAction> soapActionList) {
		this.soapActionList = soapActionList;
	}
	
	public  List<CotizacionRespuesta> invocarServicioMurguiaCot(String soapAction,Object paramXml) throws NoSuchAlgorithmException,
	CertificateException, KeyStoreException, IOException,
	KeyManagementException, UnrecoverableKeyException, SOAPException, ServerClientException {
		
	List<CotizacionRespuesta> resultado = null;
	String soapRequest=null;
		 
		soapRequest = Marsaller.marshallString((AutosCotizaSeguro)paramXml);
		
		String contentType= "application/soap+xml;charset=UTF-8;action=" + soapAction;
		String passCert = "finankeystore";
		String soapResponse =invocarWsSoap(passCert,contentType,soapRequest,"POST") ;
		
		try {
			resultado = Marsaller.convertirXMLtoSeguroResult(soapResponse);
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("cibanco.controlador.SSLTest.run(): "
					+ e.getMessage());
		}
		
		return resultado;
		
	}
	public  AutosEmisionSeguroResponse invocarServicioMurguiaEmi(String soapAction,AutosEmisionSeguro paramEntrada) throws NoSuchAlgorithmException,
	CertificateException, KeyStoreException, IOException,
	KeyManagementException, UnrecoverableKeyException, SOAPException, ServerClientException {
		
	AutosEmisionSeguroResponse resultado = null;
	String soapRequest=null;
	soapRequest = Marsaller.marshallEmiString((AutosEmisionSeguro) paramEntrada);
		String contentType= "application/soap+xml;charset=UTF-8;action=" + soapAction;
		String passCert = "finankeystore";
		String soapResponse =invocarWsSoap(passCert, contentType,soapRequest,"POST") ;
		
		try {
			resultado = Marsaller.convertirXMLtoSeguroResultEmi(soapResponse);
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("cibanco.controlador.SSLTest.run(): "
					+ e.getMessage());
		}
		
		return resultado;
		
	}
	//String certificado= System.getProperty("javax.net.ssl.trustStore");
	//Path to the clients keystore
	//String CLIENT_KEYSTORE_PATH ="C:\\certificadosOCA2.kjs";// servicio.getKeyStorePath();//"C:\\certificadosOCA2.kjs";
//	String CLIENT_KEYSTORE_PATH = servicio.getKeyStorePath();// "C:\\certificadosOCA2.kjs";

	//Password for the clients keystore
	//String CLIENT_KEYSTORE_PASSWORD = "murguiapass";//"finankeystore";//servicio.getPassword();//"murguiapass";
//	String CLIENT_KEYSTORE_PASSWORD = passCert;//"finankeystore";// servicio.getPassword();//"murguiapass";

	// The servers certificate's alias within the clients keystore.
	//String SERVER_CERTIFICATE_ALIAS = "murguiaQA";//alias;//"murguiaqa";// servicio.getUsername();//"murguiaQA";
//	String SERVER_CERTIFICATE_ALIAS = alias;// "murguiaqa";// servicio.getUsername();//"murguiaQA";
	public String invocarWsSoap(
			String passCert,String contenType, String soapRequest,String requestMethod)
					throws NoSuchAlgorithmException, CertificateException, KeyStoreException, IOException,
					SSLHandshakeException, KeyManagementException, UnrecoverableKeyException, SOAPException {

		if(servicio.getKeyStorePath()!=null) {
			cargarCertificado( servicio.getKeyStorePath(), passCert, servicio.getAlias() );	
		}
		
		
		if (null != soapRequest && !"".equals(soapRequest)) {
			System.out.println("REQUEST ws:"+soapRequest);// 11.- //https://wsautosqa.murguia.com/wsmaestro.asmx
		}
		
		URL url = new URL(servicio.getUri());
		System.out.println("URL WS:" +servicio.getUri());
		// abre la conexión
		HttpsURLConnection httpUrlConnection = (HttpsURLConnection) url.openConnection();
		
		// httpUrlConnection.setDoInput(true);// se puede leer
		httpUrlConnection.setDoOutput(true);
		
		if (null == requestMethod || "".equals(requestMethod))
			httpUrlConnection.setRequestMethod("POST");
		else
			httpUrlConnection.setRequestMethod(requestMethod);

		// dumpl all cert info
		//print_https_cert(httpUrlConnection);
		
		httpUrlConnection.setRequestProperty("Connection", "Keep-Alive");
		httpUrlConnection.setRequestProperty("Content-type", contenType);
		// set request header
		if (null != soapRequest && !"".equals(soapRequest)) {
			httpUrlConnection.setRequestProperty("Content-Length", soapRequest.length() + "");
		}

//		print_content(httpUrlConnection);

		//OutputStream os = 
		if (null != soapRequest && !"".equals(soapRequest)) {
			httpUrlConnection.getOutputStream().write(soapRequest.getBytes("UTF-8"));/// aqui abre la conf del certificado
		}
		//os.write();
		//
		StringBuilder sb = new StringBuilder();

		// http status ok
		if (HttpURLConnection.HTTP_OK == httpUrlConnection.getResponseCode()) {
			InputStream is = httpUrlConnection.getInputStream();
			BufferedReader br = new BufferedReader(new InputStreamReader(is, "UTF-8"));

			for (String line = br.readLine(); line != null; line = br.readLine()) {
				sb.append(line);
			}
			is.close();
		} else {
			InputStream is = httpUrlConnection.getErrorStream();
			BufferedReader br = new BufferedReader(new InputStreamReader(is, "UTF-8"));
			for (String line = br.readLine(); line != null; line = br.readLine()) {
				sb.append(line);
			}
			System.out.println(sb.toString());
			is.close();
			// Release resource
			//os.close();
			httpUrlConnection.disconnect();
			//lanza excepcion
		}
		String soapResponse = sb.toString();
		System.out.println("RESPONSE WS"+soapResponse);

		// Release resource
		//os.close();
		httpUrlConnection.disconnect();
		return soapResponse;

	}
	private void cargarCertificado(String clientKeystorePath,String clientKeystorePassword,
					String serverCertificateAlias )
			throws NoSuchAlgorithmException, 
					CertificateException, 
					KeyStoreException, 
					IOException,
					SSLHandshakeException, 
					KeyManagementException, 
					UnrecoverableKeyException, 
					SOAPException {
		if (StringUtils.isNotBlank(clientKeystorePath)) {
			// Load the keystore 1.-
			KeyStore keystore = loadKeystore(clientKeystorePath, clientKeystorePassword.toCharArray());

			// Get the servers trusted certificate. ...2.-
			final Certificate trusted = keystore.getCertificate(serverCertificateAlias);// servicio.getUsername());

			// * Create a trust manager that validates the servers certificate 3.-
			TrustManager[] trustManager = new TrustManager[] { new X509TrustManager() {
				public java.security.cert.X509Certificate[] getAcceptedIssuers() {
					return null;
				}

				public void checkClientTrusted(X509Certificate[] certs, String authType) {
				}

				public void checkServerTrusted(X509Certificate[] certs, String authType) throws CertificateException {
					if (certs == null || certs.length == 0) {
						throw new IllegalArgumentException("null or zero-length certificate chain");
					}
					if (authType == null || authType.length() == 0) {
						throw new IllegalArgumentException("null or zero-length authentication type");
					}
					// check if certificate sent is your CA's
					if (!certs[0].equals(trusted)) {
						// check if its been signed by the CA
						try {
							certs[0].verify(trusted.getPublicKey());
						} catch (InvalidKeyException | NoSuchAlgorithmException | NoSuchProviderException
								| SignatureException e) {
							throw new CertificateException(e);
						}
					}
					certs[0].checkValidity();
				}
			} };
			//4.-
			KeyManagerFactory kmf = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
			kmf.init(keystore, clientKeystorePassword.toCharArray());// 5.-
			// set the trust manager 6.-
			SSLContext sc = SSLContext.getInstance("TLSv1.2");// SSL,TLSv1.2
			sc.init(kmf.getKeyManagers(), trustManager, new java.security.SecureRandom());// 7.-
			HttpsURLConnection.setDefaultSSLSocketFactory(sc.getSocketFactory()); // 8.-
			// create an all-trusting host name verifier
			HostnameVerifier allHostsValid = new HostnameVerifier() {// 9.-
				public boolean verify(String hostname, SSLSession session) {
					return true;
				}
			};
			HttpsURLConnection.setDefaultHostnameVerifier(allHostsValid);// 10.-
		}
		
		
	}
	public  String invocarServicioPuc(String action,
			String alias,
			String contentType,
			String request,
			String authorization,
			String requestMethod
			) throws NoSuchAlgorithmException,
	CertificateException, KeyStoreException, IOException,SSLHandshakeException,
	KeyManagementException, UnrecoverableKeyException, SOAPException, ServerClientException {
		
		String passCert = "finankeystore";

		String response= invocarWsRest( passCert,
				action,//metodo
				contentType,
				 request, //cadena con el request
				 authorization,
				 requestMethod) ;//POST o GET
		return response;
		
	}
	public   String invocarWsRest(String passCert,
			String action,//metodo
			String contenType,
			String request, //cadena con el request
			String authorization,
			String requestMethod) //POST o GET
					throws NoSuchAlgorithmException,
					CertificateException, KeyStoreException, IOException,SSLHandshakeException,
					KeyManagementException, UnrecoverableKeyException, SOAPException {

		if(servicio.getKeyStorePath()!=null) {
			cargarCertificado( servicio.getKeyStorePath(), passCert, servicio.getAlias() );	
		}

		//URL to our SOAP UI service
		String SOAP_URI= servicio.getUri() +(servicio.getPort()==null?"":":"+servicio.getPort().toString())
				+(action==null?"":"/"+action);//https://wsautosqa.murguia.com/wsmaestro.asmx

		if(null!=request && !"".equals(request))
			System.out.println(request);//11.-
		//https://wsautosqa.murguia.com/wsmaestro.asmx
		URL url =new URL(SOAP_URI );
		//URL url =new URL("https://wsinternoqa.murguia.com/wsmaestro.asmx");//SOAP_URI +"/wsmaestro.asmx");
		System.out.println("URL WS:" +servicio.getUri());

		// abre la conexión
		HttpURLConnection httpUrlConnection = (HttpURLConnection) url.openConnection();
		//HttpsURLConnection httpUrlConnection = (HttpsURLConnection) url.openConnection();

		// httpUrlConnection.setDoInput(true);// se puede leer
		httpUrlConnection.setDoOutput(true);
		if(null==requestMethod ||"".equals(requestMethod))
			httpUrlConnection.setRequestMethod("POST");
		else
			httpUrlConnection.setRequestMethod(requestMethod);

		// dumpl all cert info
		//print_https_cert(httpUrlConnection);
		httpUrlConnection.setRequestProperty("Connection", "Keep-Alive");
		httpUrlConnection.setRequestProperty("Content-type",contenType);
		//application/soap+xml;charset=UTF-8;action=http://tempuri.org/AutosCotizaSeguro
		// set request header
		if(null!=request && !"".equals(request))
			httpUrlConnection.setRequestProperty("Content-Length",request.length() + "");
		if(null !=authorization && !"".equals(authorization))
			httpUrlConnection.setRequestProperty("Authorization", authorization);

		//print_content(httpUrlConnection);

		//OutputStream os = 
		if(null!=request && !"".equals(request))
			httpUrlConnection.getOutputStream().write(request.getBytes());///aqui abre la conf del certificado
		//os.write();
		//
		StringBuilder sb = new StringBuilder();

		// http status ok
		if (HttpURLConnection.HTTP_OK == httpUrlConnection.getResponseCode()) {
			InputStream is = httpUrlConnection.getInputStream();
			BufferedReader br =    new BufferedReader(new InputStreamReader(is,"UTF-8"));

			for (String line = br.readLine(); line != null; line = br
					.readLine()) {
				sb.append(line);
			}
			is.close();
		} else {
			InputStream is = httpUrlConnection.getErrorStream();
			BufferedReader br =    new BufferedReader(new InputStreamReader(is,"UTF-8"));
			for (String line = br.readLine(); line != null; line = br.readLine()) {
				sb.append(line);
			}

			is.close();
			// Release resource
			//os.close();
			httpUrlConnection.disconnect();
			//lanza excepcion
		}
		String soapResponse = sb.toString();
		System.out.println("RESPONSE WS"+soapResponse);

		// Release resource
		//os.close();
		httpUrlConnection.disconnect();
		return soapResponse;

	}
	public   String invocarWsHttps(String soapAction,
									String alias,
									String contenType,
									String soapRequest, 
									String authorization,
									String requestMethod) throws NoSuchAlgorithmException,
			CertificateException, KeyStoreException, IOException,SSLHandshakeException,
			KeyManagementException, UnrecoverableKeyException, SOAPException {
//		String certificado= System.getProperty("javax.net.ssl.trustStore");
//		Path to the clients keystore
//	    String CLIENT_KEYSTORE_PATH ="C:\\certificadosOCA2.kjs";// servicio.getKeyStorePath();//"C:\\certificadosOCA2.kjs";
		String CLIENT_KEYSTORE_PATH = servicio.getKeyStorePath();//"C:\\certificadosOCA2.kjs";

	    //Password for the clients keystore
//	    String CLIENT_KEYSTORE_PASSWORD = "murguiapass";//"finankeystore";//servicio.getPassword();//"murguiapass";
		String CLIENT_KEYSTORE_PASSWORD = "finankeystore";//servicio.getPassword();//"murguiapass";

	    // The servers certificate's alias within the clients keystore.
//	    String SERVER_CERTIFICATE_ALIAS = "murguiaQA";//alias;//"murguiaqa";// servicio.getUsername();//"murguiaQA";
		String SERVER_CERTIFICATE_ALIAS = alias;//"murguiaqa";// servicio.getUsername();//"murguiaQA";

	    //URL to our SOAP UI service
	    String SOAP_URI= servicio.getUri() +(servicio.getPort()==null?"":":"+servicio.getPort().toString())
				+(soapAction==null?"":"/"+soapAction);//https://wsautosqa.murguia.com/wsmaestro.asmx
	    
		if (StringUtils.isNotBlank(CLIENT_KEYSTORE_PATH)) {
			// Load the keystore 1.-
			KeyStore keystore = loadKeystore(CLIENT_KEYSTORE_PATH, CLIENT_KEYSTORE_PASSWORD.toCharArray());
			
			// Get the servers trusted certificate. ...2.-
			final Certificate trusted = keystore.getCertificate(SERVER_CERTIFICATE_ALIAS);// servicio.getUsername());	
			
			// * Create a trust manager that validates the servers certificate 3.-
			TrustManager[] trustManager = new TrustManager[] { new X509TrustManager() {
				public java.security.cert.X509Certificate[] getAcceptedIssuers() {
					return null;
				}

				public void checkClientTrusted(X509Certificate[] certs,
						String authType) {
				}

				public void checkServerTrusted(X509Certificate[] certs,
						String authType) throws CertificateException {
					if (certs == null || certs.length == 0) {
						throw new IllegalArgumentException(
								"null or zero-length certificate chain");
					}
					if (authType == null || authType.length() == 0) {
						throw new IllegalArgumentException(
								"null or zero-length authentication type");
					}
					// check if certificate sent is your CA's
					if (!certs[0].equals(trusted)) {
						// check if its been signed by the CA
						try {
							certs[0].verify(trusted.getPublicKey());
						} catch (InvalidKeyException | NoSuchAlgorithmException
								| NoSuchProviderException | SignatureException e) {
							throw new CertificateException(e);
						}
					}
					certs[0].checkValidity();
				}
			} };
			//4.-
			KeyManagerFactory kmf = KeyManagerFactory.getInstance(KeyManagerFactory
					.getDefaultAlgorithm());
			kmf.init(keystore, CLIENT_KEYSTORE_PASSWORD.toCharArray());//5.-
			// set the trust manager 6.-
			SSLContext sc = SSLContext.getInstance("TLSv1.2");// SSL,TLSv1.2
			sc.init(kmf.getKeyManagers(), trustManager,
					new java.security.SecureRandom());//7.-
			HttpsURLConnection.setDefaultSSLSocketFactory(sc.getSocketFactory()); //8.-
			// create an all-trusting host name verifier
			HostnameVerifier allHostsValid = new HostnameVerifier() {//9.-
				public boolean verify(String hostname, SSLSession session) {
					return true;
				}
			};
			HttpsURLConnection.setDefaultHostnameVerifier(allHostsValid);//10.-
		}
		
		
		if(null!=soapRequest && !"".equals(soapRequest))
			System.out.println(soapRequest);//11.-
		//https://wsautosqa.murguia.com/wsmaestro.asmx
		URL url =new URL(SOAP_URI );
//		URL url =new URL("https://wsinternoqa.murguia.com/wsmaestro.asmx");//SOAP_URI +"/wsmaestro.asmx");
		
		// abre la conexión
		HttpURLConnection httpUrlConnection = (HttpURLConnection) url.openConnection();
//		HttpsURLConnection httpUrlConnection = (HttpsURLConnection) url.openConnection();
		// se puede leer
		// httpUrlConnection.setDoInput(true);
		httpUrlConnection.setDoOutput(true);
		if(null==requestMethod ||"".equals(requestMethod))
			httpUrlConnection.setRequestMethod("POST");
		else
			httpUrlConnection.setRequestMethod(requestMethod);
			
		// dumpl all cert info
//		 print_https_cert(httpUrlConnection);
		httpUrlConnection.setRequestProperty("Connection", "Keep-Alive");
		httpUrlConnection.setRequestProperty("Content-type",contenType);
		                                                   //application/soap+xml;charset=UTF-8;action=http://tempuri.org/AutosCotizaSeguro
		// set request header
		if(null!=soapRequest && !"".equals(soapRequest))
			httpUrlConnection.setRequestProperty("Content-Length",soapRequest.length() + "");
		if(null !=authorization && !"".equals(authorization))
			httpUrlConnection.setRequestProperty("Authorization", authorization);
		
//		print_content(httpUrlConnection);
		
//		OutputStream os = 
		if(null!=soapRequest && !"".equals(soapRequest))
			httpUrlConnection.getOutputStream().write(soapRequest.getBytes());///aqui abre la conf del certificado
//		os.write();
		//
		StringBuilder sb = new StringBuilder();

		// http status ok
		if (HttpURLConnection.HTTP_OK == httpUrlConnection.getResponseCode()) {
			InputStream is = httpUrlConnection.getInputStream();
			BufferedReader br =    new BufferedReader(new InputStreamReader(is,"UTF-8"));

			for (String line = br.readLine(); line != null; line = br
					.readLine()) {
				sb.append(line);
			}
			is.close();
		} else {
			InputStream is = httpUrlConnection.getErrorStream();
			BufferedReader br =    new BufferedReader(new InputStreamReader(is,"UTF-8"));
			for (String line = br.readLine(); line != null; line = br
					.readLine()) {
				sb.append(line);
			}
			System.out.println(sb.toString());
			is.close();
			// Release resource
//			os.close();
			httpUrlConnection.disconnect();
			//lanza excepcion
		}
		String soapResponse = sb.toString();
		System.out.println(soapResponse);
		
		// Release resource
//		os.close();
		httpUrlConnection.disconnect();
		return soapResponse;
		
	}
	

	private void print_https_cert(HttpsURLConnection con) {
        if (con != null) {

            try {

                System.out.println("Response Code : " + con.getResponseCode());
                con.getContent().toString();
                System.out.println("Cipher Suite : " + con.getCipherSuite());
                System.out.println("\n");

                Certificate[] certs = con.getServerCertificates();
                for (Certificate cert : certs) {
                    System.out.println("Cert Type : " + cert.getType());
                    System.out.println("Cert Hash Code : " + cert.hashCode());
                    System.out.println("Cert Public Key Algorithm : " + cert.getPublicKey().getAlgorithm());
                    System.out.println("Cert Public Key Format : " + cert.getPublicKey().getFormat());
                    System.out.println("\n");
                }

            } catch (SSLPeerUnverifiedException e) {
                e.printStackTrace();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
	private void print_content(HttpsURLConnection con) {
        if (con != null) {

            try {

                System.out.println("****** Content of the URL ********");

                BufferedReader br
                        = new BufferedReader(
                                new InputStreamReader(con.getInputStream()));

                String input;

                while ((input = br.readLine()) != null) {
                    System.out.println(input);
                }
                br.close();

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
	/**
	 * Loads the KeyStore using the default KeyStore type (JKS) with the given
	 * file path and password.
	 * 
	 * @param filePath
	 *            Path to the KeyStore.
	 * @param password
	 *            The KeyStores password.
	 * @return Returns the KeyStore.
	 * @throws NoSuchAlgorithmException
	 * @see Keystore#load(InputStream, char[])
	 * @throws CertificateException
	 * @see Keystore#load(InputStream, char[])
	 * @throws IOException
	 * @see FileInputStream()
	 * @throws KeyStoreException
	 * @see Keystore#getInstance()
	 */
	private static KeyStore loadKeystore(String filePath, char[] password)
			throws NoSuchAlgorithmException, CertificateException, IOException,
			KeyStoreException {

		FileInputStream is = new FileInputStream(new File(filePath));

		final KeyStore keystore = KeyStore.getInstance(KeyStore
				.getDefaultType());

		keystore.load(is, password);

		return keystore;
	}	
	
}
