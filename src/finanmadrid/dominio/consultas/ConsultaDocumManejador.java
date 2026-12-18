package finanmadrid.dominio.consultas;

import finanmadrid.comun.dominio.Manejador;

public class ConsultaDocumManejador extends Manejador {
//	private String MensajeError = "";
//	private String MensajeOk = "";
//	private static String URL_DOCUMENTUM = "";

//	public void setContext(Long idProsOper, DocumBean docum) {
//		if (idProsOper == null)
//			return;
//		OperacionesExtDAO odao = new OperacionesExtDAO();
//		docum.setOpera(odao.findByIdProsOper(idProsOper));
////		if (docum.getOpera() == null)
////			return;
//		VwClientesProspectoExtDAO cpdao = new VwClientesProspectoExtDAO();
//		docum.setClient(cpdao.findById(idProsOper));
//
////		docum.setDocumOpera(docum.getOpera().getNumeroContrato());
////		while (docum.getDocumOpera().substring(0, 1).equals("0")) {
////			docum.setDocumOpera(docum.getDocumOpera().substring(1, docum.getDocumOpera().length()));
////		}
//	}

//	public void procDocumentum(Object obj, /* String vrfc, String vcontrato, */MessageResources msgScr,String categoria,String documentumSolicitudActivo) throws IOException {
//
//		ConsultaDocumForm forma = (ConsultaDocumForm) obj; 
//		// Process the FormFile
//		if (forma.getOp() != null) {
//			// Cargamos el Archivo al servidor FTP
//			if (CargaArchivoFTP(forma.getFileArchivo(), msgScr)) {
//				// Ejecutamos el Web Service de Importar
//				if (!importarDocumentoWS(FormatearCadenaHttpRequest(forma.getFileArchivo().getFileName()), forma.getDocum().getDocumOpera(), forma.getDocum().getClient().getRfc(), categoria, msgScr,forma.getIdProsOper(),documentumSolicitudActivo))
//					forma.setMessage(MensajeError);
//				else
//					forma.setOkMessage(MensajeOk);
//			} else
//				forma.setMessage(MensajeError);
//		}
//		// Fin APR
//	}

//	public List<DocumentumBean> getListaDocumentum(DocumBean docum, String documentumSolicitudActivo) throws Exception {
//
//		String cadena = "";
//		CatParametrosDAO catPar = new CatParametrosDAO();
//		CatParametros varParam = new CatParametros();
//		varParam = catPar.findById(18L);
//		URL_DOCUMENTUM = varParam.getValor();
//		URL url = null;
//		if("S".equals(documentumSolicitudActivo)){
//			url = new URL(URL_DOCUMENTUM + "RFC=" + docum.getClient().getRfc().trim() + "&CONTRATO=" + docum.getClient().getIdProsOper());	
//		}else if("N".equals(documentumSolicitudActivo)){
//			url = new URL(URL_DOCUMENTUM + "RFC=" + docum.getClient().getRfc().trim() + "&CONTRATO=" + docum.getDocumOpera().trim());
//		}
//		
//
//		TrustManager[] certificados = new TrustManager[] { new X509TrustManager() {
//			public java.security.cert.X509Certificate[] getAcceptedIssuers() {
//				return null;
//			}
//
//			public void checkClientTrusted(java.security.cert.X509Certificate[] certs, String authType) {
//			}
//
//			public void checkServerTrusted(java.security.cert.X509Certificate[] certs, String authType) {
//			}
//		} };
//
//		try {
//			SSLContext sc = SSLContext.getInstance("SSL");
//			sc.init(null, certificados, new java.security.SecureRandom());
//			HttpsURLConnection.setDefaultSSLSocketFactory(sc.getSocketFactory());
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw e;
//		}
//
//		HostnameVerifier hv = new HostnameVerifier() {
//			public boolean verify(String urlHostName, SSLSession session) {
//				return true;
//			}
//		};
//		HttpsURLConnection.setDefaultHostnameVerifier(hv);
//
//		URLConnection urlCon = url.openConnection();
//		BufferedReader bufferEntrada = new BufferedReader(new InputStreamReader(urlCon.getInputStream()));
//		String lineaEntrada;
//		while ((lineaEntrada = bufferEntrada.readLine()) != null)
//			cadena = cadena + lineaEntrada;
//		bufferEntrada.close();
//		Document docXML = null;
//		try {
//			docXML = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new org.xml.sax.InputSource(new StringReader(cadena)));
//		} catch (ParserConfigurationException e) {
//			e.printStackTrace();
//			throw e;
//		} catch (SAXException e) {
//			e.printStackTrace();
//			throw e;
//		}
//
//		// Crea una lista de nodos de los documentos almacenados
//		NodeList nodos = docXML.getElementsByTagName("document");
//
//		// Crea la lista que se va a guardar en ambiente compartido para la
//		// presentación en el JSP
//		List<DocumentumBean> lista = new ArrayList<DocumentumBean>();
//
//		// Si no existen nodos regresa valores para el caso de una lista vacia
//		if (nodos.getLength() > 0) {
//			// Procesa el Documento XML
//			// Por cada Documento Extrae los atributos enviados por el WS
//			for (int i = 0; i < nodos.getLength(); i++) {
//
//				Element elemento = (Element) nodos.item(i);
//				DocumentumBean miBean = new DocumentumBean();
//				miBean.setId(elemento.getAttribute("id"));
//				NodeList nombreList = elemento.getElementsByTagName("nombre");
//				Element nomArch = (Element) nombreList.item(0);
//				miBean.setNombre(obtieneDatoDeElemento(nomArch));
//
//				NodeList categoriaList = elemento.getElementsByTagName("categoria");
//				Element categoria = (Element) categoriaList.item(0);
//				miBean.setCategoria(obtieneDatoDeElemento(categoria));
//				obtenerDocumentoParaOrden(obtieneDatoDeElemento(categoria), miBean);
//				
//				NodeList contratoList = elemento.getElementsByTagName("contrato");
//				Element contrato = (Element) contratoList.item(0);
//				miBean.setContrato(obtieneDatoDeElemento(contrato));
//
//				NodeList rfcList = elemento.getElementsByTagName("rfc");
//				Element rfc = (Element) rfcList.item(0);
//				miBean.setRfc(obtieneDatoDeElemento(rfc));
//
//				NodeList fechaCreacionList = elemento.getElementsByTagName("creation_date");
//				Element fechaCreacion = (Element) fechaCreacionList.item(0);
//				miBean.setCreation_date(obtieneDatoDeElemento(fechaCreacion));
//
//				lista.add(miBean);
//			}
//		}
//		Collections.sort(lista);
//		return lista;
//	} // method


	// Método que extrae los valores de cada elemento del documento XML
//	private String obtieneDatoDeElemento(Element e) {
//		Node hijo = e.getFirstChild();
//		if (hijo instanceof CharacterData) {
//			CharacterData cd = (CharacterData) hijo;
//			return cd.getData();
//		}
//		return "?";
//	}

//	public Double obtenerTamanioArchivoUp(){
//			return tamanioArchivo; 
//	}
	
//	Double tamanioArchivo = 0.0;
//	public boolean CargaArchivoFTP(FormFile Archivo, MessageResources msgScr) {
//		boolean error = false;
//		String server = "", username = "", password = "", remoto = "";
//		int respuesta = 0;
//		MensajeError = "";
//		try {
//			CatParametrosDAO catPar = new CatParametrosDAO();
//			// DOCUMENTUM FTP SERVER
//			server = catPar.findById(Long.parseLong(msgScr.getMessage("tablaDoc.FTP_SERVER_DBNDX"))).getValor();
//			// DOCUMENTUM FTP SERVER USR
//			username = catPar.findById(Long.parseLong(msgScr.getMessage("tablaDoc.FTP_USR_DBNDX"))).getValor();
//			// DOCUMENTUM FTP SERVER PWD
//			password = catPar.findById(Long.parseLong(msgScr.getMessage("tablaDoc.FTP_PWD_DBNDX"))).getValor();
//			// DOCUMENTUM FTP SERVER FOLDER
//			if(catPar.findById(Long.parseLong(msgScr.getMessage("tablaDoc.FTP_FOLDER_DBNDX"))).getValor() != null){
//				remoto = catPar.findById(Long.parseLong(msgScr.getMessage("tablaDoc.FTP_FOLDER_DBNDX"))).getValor() + Archivo.getFileName();
//			}else{
//				remoto = ""+ Archivo.getFileName();
//			}
//			
//			tamanioArchivo = Double.valueOf(Archivo.getFileSize()+"");
//			
//		} catch (RuntimeException e) {
//			e.printStackTrace();
//			error = true;
//			MensajeError += e.getMessage() + "\n";
//		}
//
//		if (!error) {
//			FTPClient ftp = new FTPClient();
//			ftp.addProtocolCommandListener(new PrintCommandListener(new PrintWriter(System.out)));
//			try {
//				ftp.connect(server);
//
//				// Al finalizar la conexion, verificar la respuesta para validar
//				// el exito.
//				respuesta = ftp.getReplyCode();
//
//				if (!FTPReply.isPositiveCompletion(respuesta)) {
//					ftp.disconnect();
//					error = true;
//					MensajeError += "La comunicación con el servidor FTP no puede ser completada" + "\n";
//				}
//			} catch (IOException e) {
//				error = true;
//				MensajeError += e.getMessage() + "\n";
//				if (ftp.isConnected()) {
//					try {
//						ftp.disconnect();
//					} catch (IOException f) {
//						f.printStackTrace();
//						MensajeError += f.getMessage() + "\n";
//					}
//				}
//				e.printStackTrace();
//			}
//
//			if (!error) {
//				try {
//					if (!ftp.login(username, password)) {
//						ftp.logout();
//						error = true;
//						MensajeError += "Error de acceso al servidor FTP" + "\n";
//					}
//					if (!error) {
//						ftp.setFileType(com.oroinc.net.ftp.FTP.BINARY_FILE_TYPE);
//						InputStream input = Archivo.getInputStream();
//
//						if (!ftp.storeFile(remoto, input)) {
//							error = true;
//							MensajeError += "Almacenamiento incompleto del archivo en el servidor FTP" + "\n";
//						}
//						input.close();
//						ftp.logout();
//					}
//				} catch (FTPConnectionClosedException e) {
//					error = true;
//					e.printStackTrace();
//					MensajeError += e.getMessage() + "\n";
//				} catch (IOException e) {
//					error = true;
//					e.printStackTrace();
//					MensajeError += e.getMessage() + "\n";
//				} finally {
//					if (ftp.isConnected()) {
//						try {
//							ftp.disconnect();
//						} catch (IOException f) {
//							error = true;
//							MensajeError += f.getMessage() + "\n";
//						}
//					}
//				}
//			}
//		}
//		return !error;
//	}

//	public boolean importarDocumentoWS(String Archivo, String CodigoDocumento, String RFC, String TipoDocumento, MessageResources msgScr, String idProsOper,String documentumSolicitudActivo) throws IOException {
//		boolean error = false;
//		CatParametrosDAO catPar = new CatParametrosDAO();
//		String XMLAtrib = "";
//		
//		if("S".equals(documentumSolicitudActivo)){
//			XMLAtrib = String.format("<Datos><cod_docum>%s</cod_docum><rfc>%s</rfc><tipo_doc>%s</tipo_doc></Datos>", idProsOper, RFC, TipoDocumento);	
//		}else if("N".equals(documentumSolicitudActivo)){
//			XMLAtrib = String.format("<Datos><cod_docum>%s</cod_docum><rfc>%s</rfc><tipo_doc>%s</tipo_doc></Datos>", CodigoDocumento, RFC, TipoDocumento);
//		}
//		
//		URL_DOCUMENTUM = String.format(catPar.findById(Long.parseLong(msgScr.getMessage("tablaDoc.URL_IMPORT_DBNDX"))).getValor() + "sFileName=%s&xmlAtt=%s", Archivo, XMLAtrib);
//		// Realiza la importacion del archivo en el FTP al Documentum
//		MensajeError = "";
//		URL url = new URL(URL_DOCUMENTUM);
//
//		// Crea el administrador de Certificados
//		TrustManager[] certificados = new TrustManager[] { new X509TrustManager() {
//			public java.security.cert.X509Certificate[] getAcceptedIssuers() {
//				return null;
//			}
//
//			public void checkClientTrusted(java.security.cert.X509Certificate[] certs, String authType) {
//			}
//
//			public void checkServerTrusted(java.security.cert.X509Certificate[] certs, String authType) {
//			}
//		} };
//
//		// instala los certificados y crea fábrica de conexiones
//		try {
//			SSLContext sc = SSLContext.getInstance("SSL");
//			sc.init(null, certificados, new java.security.SecureRandom());
//			HttpsURLConnection.setDefaultSSLSocketFactory(sc.getSocketFactory());
//		} catch (Exception e) {
//			e.printStackTrace();
//			error = true;
//			MensajeError += e.getMessage();
//		}
//
//		if (!error) {
//			// Verifica la URL
//			HostnameVerifier hv = new HostnameVerifier() {
//				public boolean verify(String urlHostName, SSLSession session) {
//					// System.out.println(String.format("Error de Handshaking entre %s y %s",
//					// URL_DOCUMENTUM,session.getPeerHost()));
//					return true;
//				}
//			};
//			HttpsURLConnection.setDefaultHostnameVerifier(hv);
//
//			// Abre la conexión a la URL Https
//			BufferedReader bufferEntrada = null;
//			try {
//				bufferEntrada = new BufferedReader(new InputStreamReader(url.openStream()));
//			} catch (IOException e) {
//				error = true;
//				MensajeError += e.getMessage();
//			}
//			if (!error) {
//				// Llena el buffer de entrada
//				String cadena = "";
//				String lineaEntrada;
//				while ((lineaEntrada = bufferEntrada.readLine()) != null)
//					cadena += lineaEntrada;
//
//				// Cerramos el buffer y la conexion
//				bufferEntrada.close();
//
//				// Analiza que la entrada sea un documento XML válido
//				Document docXML = null;
//				try {
//					docXML = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new org.xml.sax.InputSource(new StringReader(cadena)));
//				} catch (ParserConfigurationException e) {
//					e.printStackTrace();
//					error = true;
//					MensajeError += e.getMessage();
//				} catch (SAXException e) {
//					e.printStackTrace();
//					error = true;
//					MensajeError += e.getMessage();
//				}
//				if (!error) {
//					Element IdDocumento = (Element) docXML.getLastChild();
//					if (IdDocumento != null) {
//						ConsultaDocumManejador docDAO = new ConsultaDocumManejador();
//						MensajeOk = String.format(docDAO.obtieneDatoDeElemento(IdDocumento));
//					} else {
//						error = true;
//						MensajeError += "Error en la respuesta del Web Service ";
//					}
//				}
//			}
//		}
//		return !error;
//	}
	
//	private String FormatearCadenaHttpRequest(String texto) {
//		return texto.replace(" ", "%20");
//	}
	
	
//	public void obtenerDocumentoParaOrden(String nombre,DocumentumBean miBean)throws FinanMadridException{
//		try {
//			if(TiposDocumentos.CONTRATO_FACTURAS.getDescripcion().equals(nombre)){
//				miBean.setOrdenadorDatos(TiposDocumentos.CONTRATO_FACTURAS.getId().toString());
//			}else if(TiposDocumentos.SEGUROS.getDescripcion().equals(nombre)){
//				miBean.setOrdenadorDatos(TiposDocumentos.SEGUROS.getId().toString());
//			}else if(TiposDocumentos.LOCALIZADORES.getDescripcion().equals(nombre)){
//				miBean.setOrdenadorDatos(TiposDocumentos.LOCALIZADORES.getId().toString());
//			}else if(TiposDocumentos.IDENTIFICACION_RFC.getDescripcion().equals(nombre)){
//				miBean.setOrdenadorDatos(TiposDocumentos.IDENTIFICACION_RFC.getId().toString());
//			}else if(TiposDocumentos.DOMICILIO.getDescripcion().equals(nombre)){
//				miBean.setOrdenadorDatos(TiposDocumentos.DOMICILIO.getId().toString());
//			}else if(TiposDocumentos.INGRESOS.getDescripcion().equals(nombre)){
//				miBean.setOrdenadorDatos(TiposDocumentos.INGRESOS.getId().toString());
//			}else if(TiposDocumentos.SOLICITUD.getDescripcion().equals(nombre)){
//				miBean.setOrdenadorDatos(TiposDocumentos.SOLICITUD.getId().toString());
//			}else if(TiposDocumentos.BURO.getDescripcion().equals(nombre)){
//				miBean.setOrdenadorDatos(TiposDocumentos.BURO.getId().toString());
//			}else if(TiposDocumentos.CARATULA_AUTORIZACION.getDescripcion().equals(nombre)){
//				miBean.setOrdenadorDatos(TiposDocumentos.CARATULA_AUTORIZACION.getId().toString());
//			}else if(TiposDocumentos.ESTUDIO_SOCIOECONOMICO.getDescripcion().equals(nombre)){
//				miBean.setOrdenadorDatos(TiposDocumentos.ESTUDIO_SOCIOECONOMICO.getId().toString());
//			}else if(TiposDocumentos.FORMATO_CARS.getDescripcion().equals(nombre)){
//				miBean.setOrdenadorDatos(TiposDocumentos.FORMATO_CARS.getId().toString());
//			}else if(TiposDocumentos.ACTA.getDescripcion().equals(nombre)){
//				miBean.setOrdenadorDatos(TiposDocumentos.ACTA.getId().toString());
//			}else if(TiposDocumentos.RFC.getDescripcion().equals(nombre)){
//				miBean.setOrdenadorDatos(TiposDocumentos.RFC.getId().toString());
//			}else if(TiposDocumentos.ESTADOS_FINANCIEROS.getDescripcion().equals(nombre)){
//				miBean.setOrdenadorDatos(TiposDocumentos.ESTADOS_FINANCIEROS.getId().toString());
//			}else if(TiposDocumentos.DECLARACIONES.getDescripcion().equals(nombre)){
//				miBean.setOrdenadorDatos(TiposDocumentos.DECLARACIONES.getId().toString());
//			}else if(TiposDocumentos.DICTAMINADOS.getDescripcion().equals(nombre)){
//				miBean.setOrdenadorDatos(TiposDocumentos.DICTAMINADOS.getId().toString());
//			}else if(TiposDocumentos.FORMATO_PAGO.getDescripcion().equals(nombre)){
//				miBean.setOrdenadorDatos(TiposDocumentos.FORMATO_PAGO.getId().toString());
//			}else if(TiposDocumentos.VERIFICACION.getDescripcion().equals(nombre)){
//				miBean.setOrdenadorDatos(TiposDocumentos.VERIFICACION.getId().toString());
//			}else if(TiposDocumentos.OTRO_DOCUMENTO.getDescripcion().equals(nombre)){
//				miBean.setOrdenadorDatos(TiposDocumentos.OTRO_DOCUMENTO.getId().toString());
//			}else{
//				miBean.setOrdenadorDatos(TiposDocumentos.OTRO_DOCUMENTO.getId().toString());
//			}
//				
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw new FinanMadridException("Error en obtenerDocumentoParaOrden");
//		}
//	}
	

	
	
}