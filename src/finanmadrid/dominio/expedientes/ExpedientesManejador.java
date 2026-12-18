package finanmadrid.dominio.expedientes;

import java.io.ByteArrayInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.sc.ftp.FtpSClient;
import org.fmm.sc.ws.WebServiceSClient;
import org.w3c.dom.CharacterData;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import finanmadrid.beans.consulta.DocumentumBean;
import finanmadrid.beans.consulta.DocumentumFormateadoBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.TiposDocumentos;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.documentos.DocumentosWsManejador;
import finanmadrid.dominio.documentos.DocumentosWsService;
import finanmadrid.dominio.serverClients.ws.ServerClientLocator;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.ProveedorServicio;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.Servicios;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.TipoServicio;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.WSActions;
import finanmadrid.dominio.serverClients.ws.schema.diebold.DeleteDocumentID;
import finanmadrid.dominio.serverClients.ws.schema.diebold.GetDocumentList;
import finanmadrid.dominio.serverClients.ws.schema.diebold.ImportDocument;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatFtExpedienteCibanco;
import finanmadrid.persistencia.pojo.FmatfTBitacoraExpedienteEliminado;
import finanmadrid.persistencia.pojo.FmatfTCatExpedientes;
import finanmadrid.persistencia.pojo.FmatfTexpedienteRevisado;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.RelUsuarioPerfiles;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.documentos.cibanco.DocumentoAltaCIBReq;
import finanmadrid.persistencia.pojo.documentos.cibanco.DocumentoAltaCIBResp;
import finanmadrid.persistencia.pojo.documentos.cibanco.ListaDocumentosCIBResp;
import finanmadrid.persistencia.pojo.documentos.cibanco.ParametrosListaDocsCIBReq;
import finanmadrid.persistencia.pojo.documentos.cibanco.ParametrosRecuperaDocCIBReq;
import finanmadrid.persistencia.pojo.documentos.cibanco.RecuperaDocCIBResp;
import finanmadrid.persistencia.pojo.documentos.cibanco.ResultDatosDocumento;
import hildebrando.framework.security.CadenaB64;
import hildebrando.framework.util.pdf.Decode64;
/**
 * 
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("unchecked")
public class ExpedientesManejador extends SiafaManejador implements ExpedientesService {
	private static Log log = LogFactory.getLog(ExpedientesManejador.class);

	
	private ServerClientLocator serverClientLocator;
	private DocumentosWsService documentosWsManejador;

	
	/* (non-Javadoc)
	 * @see finanmadrid.dominio.expedientes.ExpedientesService#guardarExpediente(java.lang.String, java.io.InputStream)
	 */
	@Override
	public void guardarExpediente(final String contrato, final String rfc, final String nombreExpediente, final InputStream isArchivo, final Long idCatExpedientes, final CatUsuarios usuario, final int tamanioArchivo) throws FinanMadridException, ValidationException {
		log.debug("Guardando expediente "+nombreExpediente+"...");
		try {
			FmatfTCatExpedientes fmatfTCatExpedientes = (FmatfTCatExpedientes) findById(idCatExpedientes, FmatfTCatExpedientes.class);
			
			double tamanio = tamanioArchivo;
			tamanio = tamanio/1048576;
			
			if(fmatfTCatExpedientes.getTamanioArchivo() <= tamanio){
				throw new ValidationException("error.validacion","El archivo que intentas subir es de: "+Parser.round2(tamanio)+" MB por lo tanto excede el tamaño permitido");
			}
			
			if (isArchivo instanceof ByteArrayInputStream){
				isArchivo.reset();
			}
			
			FtpSClient ftpServiceClient = (FtpSClient) serverClientLocator.getService(Servicios.DOCUMENTOS, TipoServicio.FTP, ProveedorServicio.DIEBOLD);
			
			if(ftpServiceClient != null) {
				if(ftpServiceClient.getAccesoServidor() != null) {
					if(ftpServiceClient.getAccesoServidor().getPassword() != null) {
						CadenaB64 cadena = new CadenaB64();
						ftpServiceClient.enviarArchivo("", nombreExpediente, isArchivo,cadena.descifra(ftpServiceClient.getAccesoServidor().getPassword()));
					}
				}
			}
			
			String xmlAtt = String.format("<Datos><cod_docum>%s</cod_docum><rfc>%s</rfc><tipo_doc>%s</tipo_doc></Datos>", contrato, rfc, fmatfTCatExpedientes.getCategoria());
			
			ImportDocument importDocument = new ImportDocument(nombreExpediente, xmlAtt);
			
			WebServiceSClient webServiceClient = (WebServiceSClient) serverClientLocator.getService(Servicios.DOCUMENTOS, TipoServicio.WEB_SERVICE, ProveedorServicio.DIEBOLD);
			
			Document docXML = webServiceClient.invocarServicio(WSActions.DBL_IMPORT_DOCUMENT.getSoapAction(), importDocument);
			
			Element IdDocumento = (Element) docXML.getLastChild();
			if (IdDocumento == null) {
				throw new FinanMadridException("error.general","En la respuesta del Web Service");
			}
			
		} catch (ValidationException e) {
			throw e;
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al guardar expediente "+nombreExpediente+": "+ e.getLocalizedMessage());
		} 
	}

	
	
	@Override
	public void guardarExpedienteCibanco(final String contrato, final String rfc, final String nombreExpediente, final InputStream isArchivo, final Long idCatExpedientes, final CatUsuarios usuario, final int tamanioArchivo) throws FinanMadridException, ValidationException {
		log.debug("Guardando expediente "+nombreExpediente+"...");
		try {
			FmatfTCatExpedientes fmatfTCatExpedientes = (FmatfTCatExpedientes) findById(idCatExpedientes, FmatfTCatExpedientes.class);
			
			double tamanio = tamanioArchivo;
			tamanio = tamanio/1048576;
			
			if(fmatfTCatExpedientes.getTamanioArchivo() <= tamanio){
				throw new ValidationException("error.validacion","El archivo que intentas subir es de: "+Parser.round2(tamanio)+" MB por lo tanto excede el tamaño permitido");
			}
			
			if (isArchivo instanceof ByteArrayInputStream){
				isArchivo.reset();
			}
			///////////////////
			
			DocumentoAltaCIBReq datos= new DocumentoAltaCIBReq();
			try {
				
				byte[] fileArray = new byte[tamanioArchivo];
				isArchivo.read(fileArray);// new FileInputStream(file);
				
				byte[] fileArrayEncoded =Base64.encodeBase64(fileArray);
//				assertTrue(Base64.isArrayByteBase64(fileArrayEncoded));
				datos.setArchivo(new String(fileArrayEncoded));
				System.out.println("Encoded 1" + datos.getArchivo());
				
			} catch (FileNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			VwClientesProspecto vwClientesProspecto =(VwClientesProspecto)findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ?", Parser.mkLong(contrato));

			
			datos.setIdNegocio(AperturaConstantes.APLICACION_SIAFA_EXPEDIENTES_MULTIEMPRESA);
			datos.setIdCliente(vwClientesProspecto.getIdPersona().toString());
			datos.setCveDoc(fmatfTCatExpedientes.getCategoria());
			datos.setIdSolicitud(contrato);
			datos.setObservacion(" ");
//			datos.setFchDocto(" ");
//			datos.setFchVencim(" ");
			datos.setNombreArchivo(nombreExpediente);
			datos.setUsuarioMod(usuario.getIdUsuario().toString());
			String extension = "";
			extension = FilenameUtils.getExtension(nombreExpediente);
			datos.setExtenArchivo(extension);
			
			DocumentoAltaCIBResp respuesta=documentosWsManejador.subirDocumento(datos);	
			if(respuesta.getError()!=null&&respuesta.getError().intValue()!=200){
				
				throw new FinanMadridException("Error en consulta de cliente:"+
						respuesta.getMsg());
			}else {
				//forma.setTxtRespuesta("");	
				if(respuesta.getMsg()!=null) {
					//forma.setMensajeExitoProceso(respuesta.getMsg());
				}
			}
			
		} catch (ValidationException e) {
			throw e;
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al guardar expediente "+nombreExpediente+": "+ e.getLocalizedMessage());
		} 
	}
	
	/* (non-Javadoc)
	 * @see finanmadrid.dominio.expedientes.ExpedientesService#eliminarExpediente(java.lang.String)
	 */
	@Override
	public void eliminarExpediente(final String idDoc, final String nombredocumento, final String categoria, final Long idProsOper, final CatUsuarios usuario) throws FinanMadridException {
		log.debug("Eliminando expediente "+idDoc+"...");
		try {
			
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.FACULTAD_ELIMINAR);
			if(SiafaConstantes.ACTIVO.equals(catParametros.getValor())){

				DeleteDocumentID deleteDocument = new DeleteDocumentID(idDoc);
				WebServiceSClient webServiceClient = (WebServiceSClient) serverClientLocator.getService(Servicios.DOCUMENTOS, TipoServicio.WEB_SERVICE, ProveedorServicio.DIEBOLD);
				
				Document document = webServiceClient.invocarServicio(WSActions.DBL_DELETE_DOCUMENT_ID.getSoapAction(), deleteDocument);
				
				FmatfTBitacoraExpedienteEliminado fmatfTBitacoraExpedienteEliminado = new FmatfTBitacoraExpedienteEliminado();
				fmatfTBitacoraExpedienteEliminado.setCategoria(categoria);
				fmatfTBitacoraExpedienteEliminado.setFecha(new Date());
				fmatfTBitacoraExpedienteEliminado.setIdDoc(new Long(idDoc));
				fmatfTBitacoraExpedienteEliminado.setNombre(nombredocumento);
				fmatfTBitacoraExpedienteEliminado.setProspectoOperaciones(new ProspectoOperaciones());
				fmatfTBitacoraExpedienteEliminado.getProspectoOperaciones().setIdProsOper(idProsOper);
				fmatfTBitacoraExpedienteEliminado.setUsuario(usuario.getUsuario());
				guardar(fmatfTBitacoraExpedienteEliminado);				
		
				if(idDoc != null) {
					FmatfTexpedienteRevisado catExpedientes =(FmatfTexpedienteRevisado)findUniqueByProperties(FmatfTexpedienteRevisado.class, "idDoc = ?", Parser.mkLong(idDoc));
					if(catExpedientes != null) {
						eliminar(catExpedientes);
					}
				}
			
			}
		
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al eliminar expediente "+idDoc);
		}
	}
	
	@Override
	public void eliminarExpedienteCiBanco(final String idDoc, final String nombredocumento, final String categoria, final Long idProsOper, final CatUsuarios usuario) throws FinanMadridException {
		log.debug("Eliminando expediente "+idDoc+"...");
		try {
			
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.FACULTAD_ELIMINAR);
			if(SiafaConstantes.ACTIVO.equals(catParametros.getValor())){

				DeleteDocumentID deleteDocument = new DeleteDocumentID(idDoc);
				WebServiceSClient webServiceClient = (WebServiceSClient) serverClientLocator.getService(Servicios.DOCUMENTOS, TipoServicio.WEB_SERVICE, ProveedorServicio.DIEBOLD);
				
				Document document = webServiceClient.invocarServicio(WSActions.DBL_DELETE_DOCUMENT_ID.getSoapAction(), deleteDocument);
				
				FmatfTBitacoraExpedienteEliminado fmatfTBitacoraExpedienteEliminado = new FmatfTBitacoraExpedienteEliminado();
				fmatfTBitacoraExpedienteEliminado.setCategoria(categoria);
				fmatfTBitacoraExpedienteEliminado.setFecha(new Date());
				fmatfTBitacoraExpedienteEliminado.setIdDoc(new Long(idDoc));
				fmatfTBitacoraExpedienteEliminado.setNombre(nombredocumento);
				fmatfTBitacoraExpedienteEliminado.setProspectoOperaciones(new ProspectoOperaciones());
				fmatfTBitacoraExpedienteEliminado.getProspectoOperaciones().setIdProsOper(idProsOper);
				fmatfTBitacoraExpedienteEliminado.setUsuario(usuario.getUsuario());
				guardar(fmatfTBitacoraExpedienteEliminado);				
		
			}
		
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al eliminar expediente "+idDoc);
		}
	}

	/* (non-Javadoc)
	 * @see finanmadrid.dominio.expedientes.ExpedientesService#descargarExpediente(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String)
	 */
	@Override
	public Expediente descargarExpediente(final String idDoc, final CatUsuarios usuario) throws FinanMadridException, ValidationException {
		log.debug("Descargando expediente "+idDoc+"...");
		try {
			
			WebServiceSClient webServiceClient = (WebServiceSClient) serverClientLocator.getService(Servicios.DOCUMENTOS, TipoServicio.WEB_SERVICE, ProveedorServicio.DIEBOLD);
			
			Map<String,String> parametrosMap = new HashMap<String,String>();
			parametrosMap.put("idDoc", idDoc);
			Document docXML = webServiceClient.invocarServicioPost(WSActions.DBL_DOC_VIEWER.getPostMethod(), parametrosMap);	
			
//			DocViewer docViewer = new DocViewer(idDoc);
//			Document docXML = webServiceClient.invocarServicio(WSActions.DBL_DOC_VIEWER.getSoapAction(), docViewer);

			NodeList nodos = docXML.getElementsByTagName("FILE");
			String ext = "";
			String cadArchivo = "";
			
			// Si no existen nodos regresa valores para el caso de una lista vacia
			if (nodos.getLength() > 0) {
				// Procesa el Documento XML
				// Por cada Documento Extrae los atributos enviados por el WS
				for (int i = 0; i < nodos.getLength(); i++) {
					Element elemento = (Element) nodos.item(i);
					
					NodeList nombreList = elemento.getElementsByTagName("EXTENSION");
					Element nomArch = (Element) nombreList.item(0);
					ext = obtieneDatoDeElemento(nomArch);
					
					NodeList categoriaList = elemento.getElementsByTagName("DATA");
					Element categoria = (Element) categoriaList.item(0);
					cadArchivo = obtieneDatoDeElemento(categoria);
				}
			}
			
			byte[] bytes= Decode64.getFileByte(cadArchivo);

			Expediente expediente = new Expediente();
			expediente.setExtension(ext);
			expediente.setContenido(bytes);
			
			return expediente;
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al descargar expediente "+idDoc);
		}

	}
	
	
	@Override
	public Expediente descargarExpedienteCiBanco(final String idDoc, final CatUsuarios usuario, String nombreArchivo) throws FinanMadridException, ValidationException {
		log.debug("Descargando expediente "+idDoc+"...");
		try {
			
			RecuperaDocCIBResp resultadoDoc= new RecuperaDocCIBResp();
			
			resultadoDoc=documentosWsManejador.recuperarDocumento(new ParametrosRecuperaDocCIBReq(idDoc));
			
			if(resultadoDoc.getError()!=null&&resultadoDoc.getError().intValue()!=200){
				throw new FinanMadridException("Error en consulta de cliente:"+
						resultadoDoc.getError());
			}
			
			byte[] bytes = null;
			if(resultadoDoc.getError().intValue() ==200){
				try {
					bytes = Decode64.getFileByte(resultadoDoc.getArchivo());
//					ServletOutputStream stream = response.getOutputStream();
//					if(nomArchivo.contains(".pdf"))
//						response.setContentType("application/pdf");
//					else if(nomArchivo.contains(".jpg")){
//						response.setContentType("application/jpg");
//					}else{
//						response.setContentType("application/text");
//					}
//					response.setContentLength(bytes.length);
//					response.setHeader("Content-disposition", "attachment; filename=\"" + nomArchivo);
//					response.addHeader("Content-description", "Event Attendees");
//					
//					stream.write(bytes);
//					stream.flush();
//					stream.close(); 
					
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			if(resultadoDoc.getMsg()!=null) {
				//forma.setMensajeExitoProceso(resultadoDoc.getMsg());
				//forma.setTxtRespuesta(resultadoDoc.getMsg());	
			}
			
			
			//byte[] bytes= Decode64.getFileByte(cadArchivo);

			Expediente expediente = new Expediente();
			
			String extension = "";
			extension = FilenameUtils.getExtension(nombreArchivo);
			expediente.setExtension(extension);
			expediente.setContenido(bytes);
			
			return expediente;
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al descargar expediente "+idDoc);
		}

	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.expedientes.ExpedientesService#existeCategoria(java.lang.Long, java.lang.String)
	 */
	@Override
	public boolean existeCategoria(final Long idProsOper, final String rfc, final String categoria) throws FinanMadridException {
		try {
			boolean bandera = false;
			
			List<DocumentumBean> lstDocum = null;
			CatParametros catParametrosExpedientes = (CatParametros)  findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.SWITCH_EXPEDIENTES_CIBANCO);
			if("ACTIVO".equals(catParametrosExpedientes.getValor())){
			
				List<FmatFtExpedienteCibanco> fmatFtExpedienteCibancoLista = (List<FmatFtExpedienteCibanco>) findByProperties(FmatFtExpedienteCibanco.class, "prospectoOperaciones.idProsOper = ? ",idProsOper);
				if(!fmatFtExpedienteCibancoLista.isEmpty()) {
					lstDocum = consultarExpedientesCiBanco(idProsOper.toString(), rfc, null);
				}else{
					lstDocum = consultarExpedientes(idProsOper.toString(), rfc, null);
				}
			
			}else {
				lstDocum = consultarExpedientes(idProsOper.toString(), rfc, null);
				
			}
			
			
			
			for (DocumentumBean elemento : lstDocum) {
				if(categoria.equals(elemento.getCategoria())) {
					bandera = true;
				}
			}
			return bandera;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al consultar expedientes");
		}
		
	}
	
	
	/* (non-Javadoc)
	 * @see finanmadrid.dominio.expedientes.ExpedientesService#consultarExpedientes(java.lang.String, java.lang.String)
	 */
	@Override
	public List<DocumentumBean> consultarExpedientes(final String contrato, final String rfc, final CatUsuarios usuario) throws FinanMadridException {
		log.debug("Consultando expedientes...");
		try {

            String valorRfc = rfc;
			
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.SWITCH_WS_LISTA_DOCUMENTOS_COMPLETO);
			if("ACTIVO".equals(catParametros.getValor())) {
				valorRfc = "";
			}
			
			GetDocumentList getDocumentList = new GetDocumentList(contrato, valorRfc);
			WebServiceSClient webServiceClient = (WebServiceSClient) serverClientLocator.getService(Servicios.DOCUMENTOS, TipoServicio.WEB_SERVICE, ProveedorServicio.DIEBOLD);
			
			Document doc = webServiceClient.invocarServicio(WSActions.DBL_GET_DOCUMENT_LIST.getSoapAction(), getDocumentList);
			
			NodeList nodos = doc.getElementsByTagName("document");
			List<DocumentumBean> documentosList = new ArrayList<DocumentumBean>();

			if (nodos.getLength() > 0) {
				for (int i = 0; i < nodos.getLength(); i++) {

					Element elemento = (Element) nodos.item(i);
					DocumentumBean miBean = new DocumentumBean();
					miBean.setId(elemento.getAttribute("id"));
					NodeList nombreList = elemento.getElementsByTagName("nombre");
					Element nomArch = (Element) nombreList.item(0);
					miBean.setNombre(obtieneDatoDeElemento(nomArch));

					NodeList categoriaList = elemento.getElementsByTagName("categoria");
					Element categoria = (Element) categoriaList.item(0);
					miBean.setCategoria(obtieneDatoDeElemento(categoria));
					obtenerDocumentoParaOrden(obtieneDatoDeElemento(categoria), miBean);
					
					NodeList contratoList = elemento.getElementsByTagName("contrato");
					Element contratoE = (Element) contratoList.item(0);
					miBean.setContrato(obtieneDatoDeElemento(contratoE));

					NodeList rfcList = elemento.getElementsByTagName("rfc");
					Element rfcE = (Element) rfcList.item(0);
					miBean.setRfc(obtieneDatoDeElemento(rfcE));
					
					NodeList fechaCreacionList = elemento.getElementsByTagName("creation_date");
					Element fechaCreacion = (Element) fechaCreacionList.item(0);
					
					
					CatParametros catParametrosAntesActivacion = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.SWITCH_WS_ELIMINA_ANTES_ACTIVACION);
					if("ACTIVO".equals(catParametrosAntesActivacion.getValor())) {
						
						String dd =  "";
						String mm =  "";
						String yyyy =  "";
						
						dd = obtieneDatoDeElemento(fechaCreacion).substring(8, 10);
						mm = obtieneDatoDeElemento(fechaCreacion).substring(5, 7);
						yyyy = obtieneDatoDeElemento(fechaCreacion).substring(0, 4);
						miBean.setCreation_date(dd+"/"+mm+"/"+yyyy);
					}else {
						miBean.setCreation_date(obtieneDatoDeElemento(fechaCreacion));
					}
									
					documentosList.add(miBean);
				}
			}
			Collections.sort(documentosList);
			
			return documentosList;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al consultar expedientes");
		}

	}

	
	public List<Expediente> descargarMultiplesArchivos(final String contrato, final String rfc, final CatUsuarios usuario) throws FinanMadridException {
		log.debug("Consultando expedientes...");
		try {
            String valorRfc = rfc;
			
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.SWITCH_WS_LISTA_DOCUMENTOS_COMPLETO);
			if("ACTIVO".equals(catParametros.getValor())) {
				valorRfc = "";
			}
			CatParametros catParametrosExcluidos = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.CATEGORIAS_EXCLUIDAS_POR_PERFIL);
			CatParametros catParametrosAuditoria = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.PERFILES_VER_EXP_AUDITORIA);

			Long perfilUsuario = 0L;
			List<RelUsuarioPerfiles> consultalist = (List<RelUsuarioPerfiles>) findByProperties(RelUsuarioPerfiles.class, "id.catUsuarios.idUsuario = ? ",usuario.getIdUsuario());
			if(!consultalist.isEmpty()){
				for (RelUsuarioPerfiles element : consultalist) {
					perfilUsuario = element.getId().getCatPerfiles().getCvePerfil();
				}
			}
			
			GetDocumentList getDocumentList = new GetDocumentList(contrato, valorRfc);
			WebServiceSClient webServiceClient = (WebServiceSClient) serverClientLocator.getService(Servicios.DOCUMENTOS, TipoServicio.WEB_SERVICE, ProveedorServicio.DIEBOLD);
			
			Document doc = webServiceClient.invocarServicio(WSActions.DBL_GET_DOCUMENT_LIST.getSoapAction(), getDocumentList);
			
			NodeList nodos = doc.getElementsByTagName("document");
			List<DocumentumBean> documentosList = new ArrayList<DocumentumBean>();

			if (nodos.getLength() > 0) {
				for (int i = 0; i < nodos.getLength(); i++) {

					Element elemento = (Element) nodos.item(i);
					DocumentumBean miBean = new DocumentumBean();
					miBean.setId(elemento.getAttribute("id"));
					NodeList nombreList = elemento.getElementsByTagName("nombre");
					Element nomArch = (Element) nombreList.item(0);
					miBean.setNombre(obtieneDatoDeElemento(nomArch));

					NodeList categoriaList = elemento.getElementsByTagName("categoria");
					Element categoria = (Element) categoriaList.item(0);
					miBean.setCategoria(obtieneDatoDeElemento(categoria));
					obtenerDocumentoParaOrden(obtieneDatoDeElemento(categoria), miBean);
					
					if(Parser.mkLong(catParametrosAuditoria.getValor()).equals(perfilUsuario)) {
						if(catParametrosExcluidos.getValor().contains(miBean.getCategoria())) {
							 continue;	
						}						
					}
					
					NodeList contratoList = elemento.getElementsByTagName("contrato");
					Element contratoE = (Element) contratoList.item(0);
					miBean.setContrato(obtieneDatoDeElemento(contratoE));

					NodeList rfcList = elemento.getElementsByTagName("rfc");
					Element rfcE = (Element) rfcList.item(0);
					miBean.setRfc(obtieneDatoDeElemento(rfcE));
					
					NodeList fechaCreacionList = elemento.getElementsByTagName("creation_date");
					Element fechaCreacion = (Element) fechaCreacionList.item(0);
					
					
					CatParametros catParametrosAntesActivacion = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.SWITCH_WS_ELIMINA_ANTES_ACTIVACION);
					if("ACTIVO".equals(catParametrosAntesActivacion.getValor())) {
						
						String dd =  "";
						String mm =  "";
						String yyyy =  "";
						
						dd = obtieneDatoDeElemento(fechaCreacion).substring(8, 10);
						mm = obtieneDatoDeElemento(fechaCreacion).substring(5, 7);
						yyyy = obtieneDatoDeElemento(fechaCreacion).substring(0, 4);
						miBean.setCreation_date(dd+"/"+mm+"/"+yyyy);
					}else {
						miBean.setCreation_date(obtieneDatoDeElemento(fechaCreacion));
					}
									
					documentosList.add(miBean);
				}
			}
			Collections.sort(documentosList);
			
			List<Expediente> expedienteList = new ArrayList<Expediente>();
			
			
			if(!documentosList.isEmpty()) {
				for (DocumentumBean element : documentosList) {
					WebServiceSClient webServiceClient2 = (WebServiceSClient) serverClientLocator.getService(Servicios.DOCUMENTOS, TipoServicio.WEB_SERVICE, ProveedorServicio.DIEBOLD);
					Map<String,String> parametrosMap = new HashMap<String,String>();
					parametrosMap.put("idDoc", element.getId());
					Document docXML = webServiceClient2.invocarServicioPost(WSActions.DBL_DOC_VIEWER.getPostMethod(), parametrosMap);	
					
					NodeList nodos2 = docXML.getElementsByTagName("FILE");
					String ext = "";
					String cadArchivo = "";
					
					if (nodos2.getLength() > 0) {
						for (int i = 0; i < nodos2.getLength(); i++) {
							Element elemento = (Element) nodos2.item(i);
							
							NodeList nombreList = elemento.getElementsByTagName("EXTENSION");
							Element nomArch = (Element) nombreList.item(0);
							ext = obtieneDatoDeElemento(nomArch);
							
							NodeList categoriaList = elemento.getElementsByTagName("DATA");
							Element categoria = (Element) categoriaList.item(0);
							cadArchivo = obtieneDatoDeElemento(categoria);
						}
					}
					
					byte[] bytes= Decode64.getFileByte(cadArchivo);

					Expediente expediente = new Expediente();
					expediente.setExtension(ext);
					expediente.setContenido(bytes);
					expediente.setNombreArchivo(quitarExtension(element.getNombre()));
					expediente.setCategoria(element.getCategoria());
					expediente.setIdDoc(contrato);
					expedienteList.add(expediente);
				}
			}
			
			return expedienteList;

		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al consultar expedientes");
		}

	}
	
	public static String quitarExtension(String nombreArchivo) {
	    if (nombreArchivo == null) {
	        return null;
	    }
	    return nombreArchivo
	            .replaceAll("(?i)\\.pdf$", "")
	            .replaceAll("(?i)\\.xls$", "")
	            .replaceAll("(?i)\\.doc$", "")
	            .replaceAll("(?i)\\.docx$", "")
	            .replaceAll("(?i)\\.tif$", "")
	            .replaceAll("(?i)\\.xlsx$", "")
	            .replaceAll("(?i)\\.jpg$", "")
	            
	            
	            ;
	}
	
	
	@Override
	public List<DocumentumBean> consultarExpedientesCiBanco(final String contrato, final String rfc, final CatUsuarios usuario) throws FinanMadridException {
		log.debug("Consultando expedientes...");
		try {
			List<DocumentumBean> documentosList = new ArrayList<DocumentumBean>();
			ParametrosListaDocsCIBReq parametros = new ParametrosListaDocsCIBReq(contrato);
			
			ListaDocumentosCIBResp respuesta =documentosWsManejador.consultarDocumentos(parametros);
			if(respuesta.getDatos()!=null) {
				if(respuesta != null) {
					if(!respuesta.getDatos().isEmpty()) {
						for (ResultDatosDocumento element : respuesta.getDatos()) {
							DocumentumBean miBean = new DocumentumBean();
							miBean.setId(element.getIdDocPropio().toString());
							miBean.setNombre(element.getNombreArchivo());
							miBean.setCategoria(element.getCveDoc());
							miBean.setContrato(element.getIdSolicitud());
							miBean.setRfc("RFC");
							miBean.setCreation_date("01/01/2099");
							obtenerDocumentoParaOrden(element.getCveDoc(), miBean);
							documentosList.add(miBean);
						}
						
					}					
				}
			}
			
			return documentosList;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al consultar expedientes");
		}

	}
	
	private String obtieneDatoDeElemento(Element e) {
		Node hijo = e.getFirstChild();
		if (hijo instanceof CharacterData) {
			CharacterData cd = (CharacterData) hijo;
			return cd.getData();
		}
		return "?";
	}
	
	private void obtenerDocumentoParaOrden(String nombre,DocumentumBean miBean)throws FinanMadridException{
		try {
			if(TiposDocumentos.CONTRATO_FACTURAS.getDescripcion().equals(nombre)){
				miBean.setOrdenadorDatos(TiposDocumentos.CONTRATO_FACTURAS.getId().toString());
			}else if(TiposDocumentos.SEGUROS.getDescripcion().equals(nombre)){
				miBean.setOrdenadorDatos(TiposDocumentos.SEGUROS.getId().toString());
			}else if(TiposDocumentos.LOCALIZADORES.getDescripcion().equals(nombre)){
				miBean.setOrdenadorDatos(TiposDocumentos.LOCALIZADORES.getId().toString());
			}else if(TiposDocumentos.IDENTIFICACION_RFC.getDescripcion().equals(nombre)){
				miBean.setOrdenadorDatos(TiposDocumentos.IDENTIFICACION_RFC.getId().toString());
			}else if(TiposDocumentos.DOMICILIO.getDescripcion().equals(nombre)){
				miBean.setOrdenadorDatos(TiposDocumentos.DOMICILIO.getId().toString());
			}else if(TiposDocumentos.INGRESOS.getDescripcion().equals(nombre)){
				miBean.setOrdenadorDatos(TiposDocumentos.INGRESOS.getId().toString());
			}else if(TiposDocumentos.SOLICITUD.getDescripcion().equals(nombre)){
				miBean.setOrdenadorDatos(TiposDocumentos.SOLICITUD.getId().toString());
			}else if(TiposDocumentos.BURO.getDescripcion().equals(nombre)){
				miBean.setOrdenadorDatos(TiposDocumentos.BURO.getId().toString());
			}else if(TiposDocumentos.CARATULA_AUTORIZACION.getDescripcion().equals(nombre)){
				miBean.setOrdenadorDatos(TiposDocumentos.CARATULA_AUTORIZACION.getId().toString());
			}else if(TiposDocumentos.ESTUDIO_SOCIOECONOMICO.getDescripcion().equals(nombre)){
				miBean.setOrdenadorDatos(TiposDocumentos.ESTUDIO_SOCIOECONOMICO.getId().toString());
			}else if(TiposDocumentos.FORMATO_CARS.getDescripcion().equals(nombre)){
				miBean.setOrdenadorDatos(TiposDocumentos.FORMATO_CARS.getId().toString());
			}else if(TiposDocumentos.ACTA.getDescripcion().equals(nombre)){
				miBean.setOrdenadorDatos(TiposDocumentos.ACTA.getId().toString());
			}else if(TiposDocumentos.RFC.getDescripcion().equals(nombre)){
				miBean.setOrdenadorDatos(TiposDocumentos.RFC.getId().toString());
			}else if(TiposDocumentos.ESTADOS_FINANCIEROS.getDescripcion().equals(nombre)){
				miBean.setOrdenadorDatos(TiposDocumentos.ESTADOS_FINANCIEROS.getId().toString());
			}else if(TiposDocumentos.DECLARACIONES.getDescripcion().equals(nombre)){
				miBean.setOrdenadorDatos(TiposDocumentos.DECLARACIONES.getId().toString());
			}else if(TiposDocumentos.DICTAMINADOS.getDescripcion().equals(nombre)){
				miBean.setOrdenadorDatos(TiposDocumentos.DICTAMINADOS.getId().toString());
			}else if(TiposDocumentos.FORMATO_PAGO.getDescripcion().equals(nombre)){
				miBean.setOrdenadorDatos(TiposDocumentos.FORMATO_PAGO.getId().toString());
			}else if(TiposDocumentos.VERIFICACION.getDescripcion().equals(nombre)){
				miBean.setOrdenadorDatos(TiposDocumentos.VERIFICACION.getId().toString());
			}else if(TiposDocumentos.OTRO_DOCUMENTO.getDescripcion().equals(nombre)){
				miBean.setOrdenadorDatos(TiposDocumentos.OTRO_DOCUMENTO.getId().toString());
			}else if(TiposDocumentos.IDENTIFICACION_AVAL.getDescripcion().equals(nombre)){
				miBean.setOrdenadorDatos(TiposDocumentos.IDENTIFICACION_AVAL.getId().toString());
			}else if(TiposDocumentos.COMPROBANTE_DOMI_AVAL.getDescripcion().equals(nombre)){
				miBean.setOrdenadorDatos(TiposDocumentos.COMPROBANTE_DOMI_AVAL.getId().toString());
			}else{
				miBean.setOrdenadorDatos(TiposDocumentos.OTRO_DOCUMENTO.getId().toString());
			}
				
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al obtenerDocumentoParaOrden");
		}
	}

	/**
	 * 
	 * @param lista
	 * @return
	 * @throws FinanMadridException
	 */
	public List<DocumentumFormateadoBean> obtenerListaFormateadaDocumentos(List<DocumentumBean> lista,Long perfilUsuario) throws FinanMadridException {
		try {
			List<DocumentumFormateadoBean> documentosFormatList = new ArrayList<DocumentumFormateadoBean>();
			
			String where = "idCatExpedientes is not null";
			String proyeccion = "model.idCatExpedientes, model.descripcion, model.distincion, model.categoria ";
			
			List<FmatfTCatExpedientes> listaExpedientes = (List<FmatfTCatExpedientes>) consultarConProyeccionYwhere(proyeccion, where, FmatfTCatExpedientes.class);

			CatParametros catParametrosExcluidos = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.CATEGORIAS_EXCLUIDAS_POR_PERFIL);
			CatParametros catParametrosAuditoria = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.PERFILES_VER_EXP_AUDITORIA);

			
			for (FmatfTCatExpedientes expediente : listaExpedientes) {
				for (DocumentumBean element : lista) {
					
					if(Parser.mkLong(catParametrosAuditoria.getValor()).equals(perfilUsuario)) {
						if(catParametrosExcluidos.getValor().contains(element.getCategoria())) {
							 continue;	
						}						
					}
					
					if(expediente.getCategoria().equals(element.getCategoria())) {
						DocumentumFormateadoBean documentumFormateadoBean = new DocumentumFormateadoBean();	

						if(StringUtils.isNotBlank(expediente.getDescripcion())) {
							documentumFormateadoBean.setNombreCategoria(expediente.getDescripcion());
						}
						
						if(StringUtils.isNotBlank(element.getId())) {
							 documentumFormateadoBean.setId(element.getId());
						}
						
						if(StringUtils.isNotBlank(element.getNombre())) {
							 documentumFormateadoBean.setNombredocumento(element.getNombre());
						}
						
						if(StringUtils.isNotBlank(element.getContrato())) {
							 documentumFormateadoBean.setContrato(element.getContrato());
						}
						
						if(StringUtils.isNotBlank(element.getRevisado())) {
							 documentumFormateadoBean.setRevisado(element.getRevisado());
						}
						
						CatParametros catParametrosAntesActivacion = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.SWITCH_WS_ELIMINA_ANTES_ACTIVACION);
						if("ACTIVO".equals(catParametrosAntesActivacion.getValor())) {
							if(StringUtils.isNotBlank(element.getCreation_date())) {
								 documentumFormateadoBean.setFechaCreacion(element.getCreation_date());
							}
						}
						documentosFormatList.add(documentumFormateadoBean);
						continue;
					}
				}
			}
			
			return documentosFormatList;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al formatear lista de documentos");
		}
	}
	
	
	@Override
	public void guardarRevisarDocumento(final String idDoc, final String nombredocumento, final String categoria, final Long idProsOper, final CatUsuarios usuario) throws FinanMadridException {
		log.debug("guardarRevisarDocumento "+idDoc+"...");
		try {
			FmatfTexpedienteRevisado catExpedientes =(FmatfTexpedienteRevisado)findUniqueByProperties(FmatfTexpedienteRevisado.class, "idDoc = ?", Parser.mkLong(idDoc));
			
			if(catExpedientes != null) {
				
				//catExpedientes.setProspectoOperaciones(new ProspectoOperaciones());
				catExpedientes.getProspectoOperaciones().setIdProsOper(idProsOper);
				catExpedientes.setCategoria(categoria);
				catExpedientes.setCatUsuarios(new CatUsuarios());
				catExpedientes.getCatUsuarios().setIdUsuario(usuario.getIdUsuario());
				catExpedientes.setNombreArchivo(nombredocumento);
				catExpedientes.setFecha(new Date());
				
				if(catExpedientes.getRevisado() == null) {
					
				}else if("S".equals(catExpedientes.getRevisado())) {
					catExpedientes.setRevisado("N");
				}else if("N".equals(catExpedientes.getRevisado())) {
					catExpedientes.setRevisado("S");
				}
				catExpedientes.setIdDoc(Parser.mkLong(idDoc));
				guardar(catExpedientes);
			}else {
				
				FmatfTexpedienteRevisado fmatfTBitExpedienteGuardado = new FmatfTexpedienteRevisado();
				fmatfTBitExpedienteGuardado.setProspectoOperaciones(new ProspectoOperaciones());
				fmatfTBitExpedienteGuardado.getProspectoOperaciones().setIdProsOper(idProsOper);
				fmatfTBitExpedienteGuardado.setCategoria(categoria);
				fmatfTBitExpedienteGuardado.setCatUsuarios(new CatUsuarios());
				fmatfTBitExpedienteGuardado.getCatUsuarios().setIdUsuario(usuario.getIdUsuario());
				fmatfTBitExpedienteGuardado.setNombreArchivo(nombredocumento);
				fmatfTBitExpedienteGuardado.setFecha(new Date());
				fmatfTBitExpedienteGuardado.setRevisado("S");
				fmatfTBitExpedienteGuardado.setIdDoc(Parser.mkLong(idDoc));
				guardar(fmatfTBitExpedienteGuardado);
			}
		
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al guardarRevisarDocumento "+idDoc);
		}
	}
	
	public void setServerClientLocator(ServerClientLocator serverClientLocator) {
		this.serverClientLocator = serverClientLocator;
	}

	public void setDocumentosWsManejador(DocumentosWsManejador documentosWsManejador) {
		this.documentosWsManejador = documentosWsManejador;
	}
	
}
