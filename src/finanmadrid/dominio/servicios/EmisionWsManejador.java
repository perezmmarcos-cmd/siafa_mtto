package finanmadrid.dominio.servicios;

import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.fmm.logger.RegistroTiempos;
import org.fmm.logger.impl.Log;
import org.fmm.logger.impl.LogFactory;
import org.fmm.logger.impl.ProcesosLog;
import org.fmm.sc.ws.WebServiceSClient;
import org.w3c.dom.CharacterData;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

import finanmadrid.beans.activacion.EmisionDatosBean;
import finanmadrid.beans.solicitud.MultiEmisionBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.apertura.cotizador.EmisionCotizadorService;
import finanmadrid.dominio.apertura.cotizador.MultiCotizadorService;
import finanmadrid.dominio.serverClients.ws.ServerClientLocator;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.ProveedorServicio;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.Servicios;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.TipoServicio;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.WSActions;
import finanmadrid.dominio.serverClients.ws.schema.lorantms.CancelacionXML;
import finanmadrid.dominio.serverClients.ws.schema.lorantms.CancelacionXMLResponse;
import finanmadrid.dominio.serverClients.ws.schema.lorantms.EmiteXML;
import finanmadrid.dominio.serverClients.ws.schema.lorantms.EmiteXMLResponse;
import finanmadrid.dominio.serverClients.ws.schema.lorantms.ReimpresionXML;
import finanmadrid.dominio.serverClients.ws.schema.lorantms.ReimpresionXMLResponse;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.CatEstados;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.SqlDatosOperacionDomicilio;
import finanmadrid.persistencia.pojo.Telefonos;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwConsultaAvales;

public class EmisionWsManejador extends SiafaManejador implements EmisionWsService{
	private MultiCotizadorService   multiCotizadorManejador;
	private EmisionCotizadorService emisionCotizadorManejador; 
	private ServerClientLocator 	serverClientLocator;
	private Log log = LogFactory.getInstance(EmisionWsManejador.class);
	
	/*
	 * 
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.servicios.EmisionWsService#consultarReImpresion(java.lang.Long, java.lang.String)
	 */
	public EmisionDatosBean consultarReImpresion(Long idProsOper, String serie)throws FinanMadridException, ValidationException{
		try {
		    String polizaAuto = "";
		    String polizaVida = "";
		    String urlPolizaAuto = "";
		    String urlPolizaVida = "";
		    String ramoPoliza = "";
		    
		    EmisionDatosBean emisionDatosBean = new EmisionDatosBean();

			CatParametros catPath = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.PATH_KEY_STORE);
			CatParametros catPropiedades = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.PROPIEDADES_KEY_STORE);
			if("ACTIVO".equals(catPropiedades.getValor())){
				System.setProperty("javax.net.ssl.trustStore",catPath.getValor());
				System.setProperty("javax.net.ssl.trustStorePassword","finankeystore");
			}
			
			ReimpresionXML reimpresion = new ReimpresionXML();
			reimpresion.setReimprime(("<REIMPRESION><POLIZA>" +
					""+""+"" +
					"</POLIZA><SERIE>" +
					""+multiCotizadorManejador.obtenerDatosVehiculo(idProsOper).getSerie()+"" +
					"</SERIE><OPERACION>" +
					""+""+"" +
					"</OPERACION><ID_RAMO>" +
					""+""+"" +
					"</ID_RAMO>"+
					"</REIMPRESION>"));
			
			RegistroTiempos tiempo = new RegistroTiempos("RE-IMPRESION_LORANT","WS");
			
			WebServiceSClient webServiceClient = (WebServiceSClient) serverClientLocator.getService( Servicios.SEGUROS, TipoServicio.WEB_SERVICE, ProveedorServicio.LORANTMS);
			ReimpresionXMLResponse reimpresionResp = (ReimpresionXMLResponse) webServiceClient.invocarServicio(WSActions.LRN_REIMPRESION.getSoapAction(), reimpresion, ReimpresionXMLResponse.class);
			
			
//			System.out.println("RE-IMPRESION "+reimpresion.getReimprime());
			log.info("RE-IMPRESION "+reimpresion.getReimprime(),ProcesosLog.IMPRIMIR_XML);
			tiempo.imprimirConTiempos();
			

			if(reimpresionResp != null){
//				System.out.println(reimpresionResp.getReimpresionXMLResult());
				log.info(reimpresionResp.getReimpresionXMLResult(),ProcesosLog.IMPRIMIR_XML);
			}
			
			String xmlRecords = reimpresionResp.getReimpresionXMLResult();
		    DocumentBuilder db = DocumentBuilderFactory.newInstance().newDocumentBuilder();
		    InputSource is = new InputSource();
		    is.setCharacterStream(new StringReader(xmlRecords));

		    Document doc = db.parse(is);
		    
		    NodeList nodesError = doc.getElementsByTagName("NewDataSet");
		    for (int i = 0; i < nodesError.getLength(); i++) {
		    	  Element element = (Element) nodesError.item(i);
			      NodeList polizaValida = element.getElementsByTagName("Error_XML");
			      Element line = (Element) polizaValida.item(0);
			      if(line != null){
				      if(!"".equals(getCharacterDataFromElement(line))){
				    	  throw new ValidationException("error.validacion","ERROR, COMUNICARSE CON LORANT. " + getCharacterDataFromElement(line), "");
					  }
			      }
			      
			}
		    
		    
		    NodeList nodes = doc.getElementsByTagName("POLIZAS");
		    
		    
		    for (int i = 0; i < nodes.getLength(); i++) {
		    	Element element = (Element) nodes.item(i);
			      
			      NodeList aseguradoraValida = element.getElementsByTagName("ERROR");
			      Element line = (Element) aseguradoraValida.item(0);
			      if(line != null){
				      if(!"".equals(getCharacterDataFromElement(line))){
				    	  throw new ValidationException("error.validacion","ERROR, COMUNICARSE CON LORANT. " + getCharacterDataFromElement(line), "");
				      }
			      }
			      
			      NodeList ramoPolizaN = element.getElementsByTagName("RAMO_POLIZA");
			      line = (Element) ramoPolizaN.item(0);
			      if(line != null){
				      if(!"".equals(getCharacterDataFromElement(line))){
				    	  ramoPoliza = getCharacterDataFromElement(line);
				      }
			      }

			      if("SEGURO AUTOS".equals(ramoPoliza)){
			    	  
				      NodeList polizaAutoN = element.getElementsByTagName("POLIZA");
				      line = (Element) polizaAutoN.item(0);
				      if(line != null){
					      if(!"".equals(getCharacterDataFromElement(line))){
					    	  polizaAuto = getCharacterDataFromElement(line);
					    	  emisionDatosBean.setPolizaAuto(polizaAuto);
								
					      }
				      }
				      
				      NodeList urlPolizaAutoN = element.getElementsByTagName("URL");
				      line = (Element) urlPolizaAutoN.item(0);
				      if(line != null){
					      if(!"".equals(getCharacterDataFromElement(line))){
					    	  urlPolizaAuto = getCharacterDataFromElement(line);
					    	  emisionDatosBean.setUrlPolizaAuto(urlPolizaAuto);
						  }
				       }			    	  
			      }
			      
			      if("SEGURO VIDA".equals(ramoPoliza)){
			    	  
				      NodeList polizaVidaN = element.getElementsByTagName("POLIZA");
				      line = (Element) polizaVidaN.item(0);
				      if(line != null){
					      if(!"".equals(getCharacterDataFromElement(line))){
					    	  polizaVida = getCharacterDataFromElement(line);
					    	  emisionDatosBean.setPolizaVida(polizaVida);
					      }
				      }
				      
				      NodeList urlPolizaVidaN = element.getElementsByTagName("URL");
				      line = (Element) urlPolizaVidaN.item(0);
				      if(line != null){
					      if(!"".equals(getCharacterDataFromElement(line))){
					    	  urlPolizaVida = getCharacterDataFromElement(line);
					    	  emisionDatosBean.setUrlPolizaVida(urlPolizaVida);
						  }
				      }			    	  
			      }
			      
	     }
		    
		    if(!"".equals(polizaAuto)){
		    	emisionDatosBean.setPolizaAuto(polizaAuto);
		    }

		    if(!"".equals(urlPolizaAuto)){
		    	emisionDatosBean.setUrlPolizaAuto(urlPolizaAuto);
		    }

		    if(!"".equals(polizaVida)){
		    	emisionDatosBean.setPolizaVida(polizaVida);
		    }
	    
		    if(!"".equals(urlPolizaVida)){
		    	emisionDatosBean.setUrlPolizaVida(urlPolizaVida);
		    }
		    
		    return emisionDatosBean;
		    
		}catch (ValidationException e) {
			throw e;
		}catch (Exception e) {	
			throw new FinanMadridException(e, "error.general", "Error en consultarReImpresion.");
		}
	}	
	
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.servicios.EmisionWsService#consumirCancelacion(java.lang.Long)
	 */
	public void guardarCancelacion(Long idProsOper)throws FinanMadridException, ValidationException{
		try {
			Long folioCancelacionPoliza = 0L;
			
			CatParametros catPath = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.PATH_KEY_STORE);
			CatParametros catPropiedades = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.PROPIEDADES_KEY_STORE);
			if("ACTIVO".equals(catPropiedades.getValor())){
				System.setProperty("javax.net.ssl.trustStore",catPath.getValor());
				System.setProperty("javax.net.ssl.trustStorePassword","finankeystore");
			}
			
			CancelacionXML cancela = new CancelacionXML();
			cancela.setCancela("<Cancelacion><USUARIO>" +
					""+multiCotizadorManejador.obtenerUsuarioAutenticacion()+"" +
					"</USUARIO><PASSWORD>" +
					""+multiCotizadorManejador.obtenerPasswordAutenticacion()+"" +
					"</PASSWORD><POLIZA>" +
					""+multiCotizadorManejador.obtenerPoliza(idProsOper)+"" +
					"</POLIZA><SERIE>" +
					""+multiCotizadorManejador.obtenerDatosVehiculo(idProsOper).getSerie()+"" +
					"</SERIE>"+
					"<TIPO_TRAMITE>"+new Long(24)+
					"</TIPO_TRAMITE></Cancelacion>");
			
			RegistroTiempos tiempo = new RegistroTiempos("CANCELACION_LORANT","WS");
			WebServiceSClient webServiceClient = (WebServiceSClient) serverClientLocator.getService( Servicios.SEGUROS, TipoServicio.WEB_SERVICE, ProveedorServicio.LORANTMS);
			CancelacionXMLResponse cancelacionResp = (CancelacionXMLResponse) webServiceClient.invocarServicio(WSActions.LRN_CANCELACION.getSoapAction(), cancela, CancelacionXMLResponse.class);

			tiempo.imprimirConTiempos();
			
			if(cancelacionResp != null){
//				System.out.println(cancelacionResp.getCancelacionXMLResult());
				log.info(cancelacionResp.getCancelacionXMLResult(),ProcesosLog.IMPRIMIR_XML);
			}
			
			String xmlRecords = cancelacionResp.getCancelacionXMLResult();
		    DocumentBuilder db = DocumentBuilderFactory.newInstance().newDocumentBuilder();
		    InputSource is = new InputSource();
		    is.setCharacterStream(new StringReader(xmlRecords));

		    Document doc = db.parse(is);
		    
		    NodeList nodesError = doc.getElementsByTagName("NewDataSet");
		    for (int i = 0; i < nodesError.getLength(); i++) {
		    	  Element element = (Element) nodesError.item(i);
			      NodeList polizaValida = element.getElementsByTagName("Error_XML");
			      Element line = (Element) polizaValida.item(0);
			      if(line != null){
				      if(!"".equals(getCharacterDataFromElement(line))){
				    	  throw new ValidationException("error.validacion","ERROR, COMUNICARSE CON LORANT. " + getCharacterDataFromElement(line), "");
					  }
			      }
			      
			}
		    
		    
		    NodeList nodes = doc.getElementsByTagName("CANCELACION");
	
		    for (int i = 0; i < nodes.getLength(); i++) {
			      
		    	  Element element = (Element) nodes.item(i);
			      
			      NodeList polizaValida = element.getElementsByTagName("ORDEN_TRABAJO");
			      Element line = (Element) polizaValida.item(0);
			      if(line != null){
				      if(!"".equals(getCharacterDataFromElement(line))){
				    	  folioCancelacionPoliza = Long.parseLong(getCharacterDataFromElement(line));
				      }
			      }
			      
			    }
			
		    if(folioCancelacionPoliza != 0 ){
		    	guardarFolioPolizaCancelacion(idProsOper, folioCancelacionPoliza);
		    }
			
		}catch (ValidationException e) {
			throw e;
		}catch (Exception e) {	
			throw new FinanMadridException(e, "error.general", "Error en guardarCancelacion.");
		}
	}	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.servicios.EmisionWsService#consumirEmision(java.lang.Long, java.lang.String)
	 */
	public EmisionDatosBean consumirEmision(Long idProsOper, String fechaFirma)throws FinanMadridException, ValidationException{
		try {
			EmisionDatosBean emisionDatosBean = new EmisionDatosBean();
			String nacionalidad = "MEXICANA";
			String  domicilio = "";
			String  numeroExterior = "";
			String  numeroInterior = "S/N";
			String  colonia = "";
			String  cp = "";
			Integer estado = 0;
			String  entidad = "";
			String  error103 = "";
			
			emisionDatosBean.setSolicitud(idProsOper);
			
			for (SqlDatosOperacionDomicilio element : multiCotizadorManejador.obtenerDatosProspectoDomicilio(idProsOper)) {
				colonia = element.getColonia();
				cp = element.getCp();
				domicilio = element.getCalle();
				entidad = element.getCiudad();
				CatEstados catEstados = (CatEstados) findUniqueByProperties(CatEstados.class, "descripcion = ? ", element.getEstado());
				if(catEstados!=null){
					estado = catEstados.getCveEstadoLorant().intValue();
				}
				numeroExterior = element.getNumeroExt();
				if(element.getNumeroInt() != null){
					numeroInterior = element.getNumeroInt();
				}
			}
			String telefono = "";
			for (Telefonos element : multiCotizadorManejador.obtenerTelefonoTitularCasaOficina(idProsOper)) {
				telefono = element.getTelefono();
			}
			
			telefono = "55"+telefono;
			
			if(telefono.length() < 8){
				telefono = "55555555";
			}
			
			Integer id_beneficiario_preferente = 1;
			Integer ART140_PREGUNTA1 = 1;
			Integer ART140_PREGUNTA2 = 1;
			Integer ART140_PREGUNTA3 = 1;
		
			String nombreAvalTitular ="";
			String paternoAvalTitular ="";
			String maternoAvalTitular ="";

			String fechaNacimientoAvalTitular = "";
			
			String placas = "S/P"; 
			if(emisionCotizadorManejador.obtenerVehiculo(idProsOper).getPlacas()!= null){
				if("".equals(emisionCotizadorManejador.obtenerVehiculo(idProsOper).getPlacas())){
					placas = emisionCotizadorManejador.obtenerVehiculo(idProsOper).getPlacas();
				}
			}
			
			if(!emisionCotizadorManejador.obtenerCoacreditado(idProsOper).isEmpty()){
				for (VwConsultaAvales element : emisionCotizadorManejador.obtenerCoacreditado(idProsOper)) {
					Fisicas fisicas = (Fisicas) findUniqueByProperties(Fisicas.class, "idPersona = ? ", element.getId().getIdPersona());

					nombreAvalTitular =  fisicas.getNombre();
					paternoAvalTitular = fisicas.getPaterno();
					maternoAvalTitular = fisicas.getMaterno();
					if(SiafaConstantes.UNO_LONG.equals(Parser.mkLong(element.getId().getTipoPersona()))){
						//Fisicas fisicas = (Fisicas) findUniqueByProperties(Fisicas.class, "idPersona = ? ", element.getIdPersona());
						fechaNacimientoAvalTitular = Parser.shDate(fisicas.getFechaNacimiento());
					}
				}
			}else{
				
				for (VwClientesProspecto element : emisionCotizadorManejador.obtenerTitular(idProsOper)) {
					nombreAvalTitular =  element.getNombre();
					paternoAvalTitular = element.getPaterno();
					maternoAvalTitular = element.getMaterno();
					if(new Long(1L).equals(element.getTp())){
						Fisicas fisicas = (Fisicas) findUniqueByProperties(Fisicas.class, "idPersona = ? ", element.getIdPersona());
						fechaNacimientoAvalTitular = Parser.shDate(fisicas.getFechaNacimiento());
					}else if(new Long(2L).equals(element.getTp())){
						fechaNacimientoAvalTitular = Parser.shDate(emisionCotizadorManejador.obtenerFechaNacimiento(idProsOper));
					}
				}
				
			}
			//NUMEROCONTRATO
			Integer solicitud = idProsOper.intValue();

			EmiteXML emite = new EmiteXML();
			emite.setCotizar("<EmiEntrada><EMISION><ID_COTIZACION>"+emisionCotizadorManejador.obtenerIdCotizacion(idProsOper)+"</ID_COTIZACION>"+
					
					"<FECHA_HASTA>"+Parser.shDate(emisionCotizadorManejador.obtenerFechaVigenciaPoliza(idProsOper,fechaFirma))+"</FECHA_HASTA>"+
					
					"<SERIE>"+emisionCotizadorManejador.obtenerVehiculo(idProsOper).getSerie()+"</SERIE>"+
					"<MOTOR>"+emisionCotizadorManejador.obtenerVehiculo(idProsOper).getNumMotor()+"</MOTOR>"+
					"<PLACAS>"+placas+"</PLACAS>"+
					"<ID_PERSONA>"+emisionCotizadorManejador.obtenerDatosPersona(idProsOper).getTp()+"</ID_PERSONA>"+
					"<NOMBRE>"+emisionCotizadorManejador.obtenerDatosPersona(idProsOper).getNombre()+"</NOMBRE>"+
					"<APELLIDO_PATERNO>"+(emisionCotizadorManejador.obtenerDatosPersona(idProsOper).getPaterno()==null?"":emisionCotizadorManejador.obtenerDatosPersona(idProsOper).getPaterno())+"</APELLIDO_PATERNO>"+
					"<APELLIDO_MATERNO>"+(emisionCotizadorManejador.obtenerDatosPersona(idProsOper).getMaterno()==null?"":emisionCotizadorManejador.obtenerDatosPersona(idProsOper).getMaterno())+"</APELLIDO_MATERNO>"+
					"<FECHA_NACIMIENTO_CONSTITUCION>"+Parser.shDate(emisionCotizadorManejador.obtenerFechaNacimiento(idProsOper))+"</FECHA_NACIMIENTO_CONSTITUCION>"+
					"<RFC>"+emisionCotizadorManejador.obtenerRfc(idProsOper)+"</RFC>"+
					"<ID_SEXO>"+emisionCotizadorManejador.obtenerSexoCliente(idProsOper)+"</ID_SEXO>"+
					"<ID_ESTADO_CIVIL>"+emisionCotizadorManejador.obtenerEstadoCivil(idProsOper)+"</ID_ESTADO_CIVIL>"+
					"<PROFESION_GIRO>"+emisionCotizadorManejador.obtenerGiro(idProsOper)+"</PROFESION_GIRO>"+
					"<ACTIVIDAD_OBJETO>"+emisionCotizadorManejador.obtenerActividadPrincipal(idProsOper)+"</ACTIVIDAD_OBJETO>"+
					"<NACIONALIDAD>"+nacionalidad+"</NACIONALIDAD>"+
					"<APODERADO_LEGAL>"+emisionCotizadorManejador.obtenerApoderadoLegal(idProsOper)+""+
					"</APODERADO_LEGAL>"+
					"<DOMICILIO>"+domicilio+"</DOMICILIO>"+
					"<NUMERO_EXTERIOR>"+numeroExterior+"</NUMERO_EXTERIOR>"+
					"<NUMERO_INTERIOR>"+numeroInterior+"</NUMERO_INTERIOR>"+
					"<COLONIA>"+colonia+"</COLONIA>"+
					"<CP>"+cp+"</CP>"+
					"<TELEFONO>"+telefono+"</TELEFONO>"+
					"<ID_ESTADO>"+estado+"</ID_ESTADO>"+
					"<ENTIDAD>"+entidad+"</ENTIDAD>"+
					"<ID_BENEFICIARIO_PREFERENTE>"+id_beneficiario_preferente+"</ID_BENEFICIARIO_PREFERENTE>"+
					"<ART140_PREGUNTA1>"+ART140_PREGUNTA1+"</ART140_PREGUNTA1>"+
					"<ART140_PREGUNTA2>"+ART140_PREGUNTA2+"</ART140_PREGUNTA2>"+
					"<ART140_PREGUNTA3>"+ART140_PREGUNTA3+"</ART140_PREGUNTA3>"+
					"<YO_NOMBRE>"+nombreAvalTitular+"</YO_NOMBRE>"+
					"<YO_PATERNO>"+(paternoAvalTitular==null?"":paternoAvalTitular)+"</YO_PATERNO>"+
					"<YO_MATERNO>"+(maternoAvalTitular==null?"":maternoAvalTitular)+"</YO_MATERNO>"+
					"<YO_FECHA_NAC>"+fechaNacimientoAvalTitular+"</YO_FECHA_NAC>"+
					"<NUMEROCONTRATO>"+solicitud+"</NUMEROCONTRATO>"+
					"<PAGO_TARJETA>0</PAGO_TARJETA>"+
					"<DIAS_MAS>"+new Integer(0)+"</DIAS_MAS>"+
					"<TIPO_EMISION>"+multiCotizadorManejador.obtenerTipoEmision(idProsOper)+"</TIPO_EMISION>"+
					"</EMISION>"+
					"</EmiEntrada>");
			
			RegistroTiempos tiempo = new RegistroTiempos("EMISION_LORANT","WS");

			WebServiceSClient webServiceClient = (WebServiceSClient) serverClientLocator.getService( Servicios.SEGUROS, TipoServicio.WEB_SERVICE, ProveedorServicio.LORANTMS);
			EmiteXMLResponse emiteResp = (EmiteXMLResponse) webServiceClient.invocarServicio(WSActions.LRN_EMISION.getSoapAction(), emite, EmiteXMLResponse.class);


//			System.out.println("EntradaE: "+emite.getCotizar());
			log.info("EntradaE: "+emite.getCotizar(),ProcesosLog.IMPRIMIR_XML);
			tiempo.imprimirConTiempos();
			
			if(emiteResp != null){
//				System.out.println("SalidaS: "+emiteResp.getEmiteXMLResult());
				log.info("SalidaS: "+emiteResp.getEmiteXMLResult(),ProcesosLog.IMPRIMIR_XML);
			}
			
			List<MultiEmisionBean> multiEmisionBeanList = new ArrayList<MultiEmisionBean>();
			String xmlRecords = emiteResp.getEmiteXMLResult();
		    DocumentBuilder db = DocumentBuilderFactory.newInstance().newDocumentBuilder();
		    InputSource is = new InputSource();
		    is.setCharacterStream(new StringReader(xmlRecords));

		    Document doc = db.parse(is);
		    
		    NodeList nodes = doc.getElementsByTagName("EMISION");
			String polizaAutoRegreso  = "";
			String polizaVidaRegreso  = "";
			String urlEmisionPolizaAutoRegreso = "";
			String urlEmisionPolizaVidaRegreso = "";
	
		    for (int i = 0; i < nodes.getLength(); i++) {
			      MultiEmisionBean bean = new  MultiEmisionBean();	
			      
			        
			        Element element = (Element) nodes.item(i);
				    
			        NodeList nodesErrorXML = doc.getElementsByTagName("ErrorXML");
				    for (int j = 0; j < nodesErrorXML.getLength(); j++) {
					      Element elem = (Element) nodesErrorXML.item(j);
					      NodeList error = elem.getElementsByTagName("Descripcion");
					      Element line = (Element) error.item(0);
					      if(line != null){
						      if(!"".equals(getCharacterDataFromElement(line))){
						    	  throw new ValidationException("msg.error", getCharacterDataFromElement(line), "");
						      }
					      }
				    }
			      
				    NodeList nodesError = doc.getElementsByTagName("ERROR");
				    for (int k = 0; k < nodesError.getLength(); k++) {
					      Element ele = (Element) nodesError.item(k);
					      NodeList error = ele.getElementsByTagName("Error");
					      Element line = (Element) error.item(0);
					      if(line != null){
						      if(!"".equals(getCharacterDataFromElement(line))){
						    	  throw new ValidationException("msg.error","ERROR, COMUNICARSE CON LORANT. "+ getCharacterDataFromElement(line), "");
						      }
					      }
				    }
			      
			      
			      
			      
			      NodeList aseguradoraValida = element.getElementsByTagName("ERROR");
			      Element line = (Element) aseguradoraValida.item(0);
			      if(line != null){
			    	  if(!"".equals(getCharacterDataFromElement(line))){
				    	  error103 = "103 LA COTIZACION TIENE EL ESTATUS EMITIDA IMPOSIBLE EMITIR";
				    	  if(error103.equals(getCharacterDataFromElement(line))){
				    		  return emisionDatosBean = consultarReImpresion(idProsOper, emisionCotizadorManejador.obtenerVehiculo(idProsOper).getSerie());
				    	  }else{
				    	  	  throw new ValidationException("error.validacion","ERROR, COMUNICARSE CON LORANT. " + getCharacterDataFromElement(line), "");
				    	  }
				      }
			      }
			      
			      NodeList polizaValida = element.getElementsByTagName("POLIZA");
			      line = (Element) polizaValida.item(0);
			      if(line != null){
				      if(!"".equals(getCharacterDataFromElement(line))){
				    	  bean.setPolizaBean(getCharacterDataFromElement(line));
				    	  polizaAutoRegreso = bean.getPolizaBean();
				    	  emisionDatosBean.setPolizaAuto(polizaAutoRegreso);

				      }
			      }
			      
			      NodeList paqueteValida = element.getElementsByTagName("URL_EMISION");
			      line = (Element) paqueteValida.item(0);
			      if(line != null){
				      if(!"".equals(getCharacterDataFromElement(line))){
				    	  bean.setUrlEmisionBean(getCharacterDataFromElement(line));
				    	  urlEmisionPolizaAutoRegreso = bean.getUrlEmisionBean();
				    	  emisionDatosBean.setUrlPolizaAuto(urlEmisionPolizaAutoRegreso);
						
					  }
			      }
			      
				  NodeList polizaVida = element.getElementsByTagName("POLIZA_VIDA");
			      line = (Element) polizaVida.item(0);
			      if(line != null){
				      if(!"".equals(getCharacterDataFromElement(line))){
				          bean.setPolizaVidaBean(getCharacterDataFromElement(line));
				          polizaVidaRegreso = bean.getPolizaVidaBean();
				          emisionDatosBean.setPolizaVida("0");

				      }
			      }
			      
			      NodeList urlVida = element.getElementsByTagName("URL_VIDA");
			      line = (Element) urlVida.item(0);
			      if(line != null){
				      if(!"".equals(getCharacterDataFromElement(line))){
				    	  bean.setUrlVidaBean(getCharacterDataFromElement(line));
				    	  urlEmisionPolizaVidaRegreso = bean.getUrlVidaBean();
				    	  emisionDatosBean.setUrlPolizaVida("");
				    	  
				      }
			      }
			      multiEmisionBeanList.add(bean);
			       
			    }
		    return emisionDatosBean;
		} catch (ValidationException e) {
			throw e;
		}catch (Exception e) {	
			throw new FinanMadridException(e, "error.general", "Error en consumirEmision.");
		}
	}
  
  
	  /**
	   * getCharacterDataFromElement
	   * @param e
	   * @return
	   */
	  public static String getCharacterDataFromElement(Element e) {
		    Node child = e.getFirstChild();
		    if (child instanceof CharacterData) {
		      CharacterData cd = (CharacterData) child;
		      return cd.getData();
		    }
		    return "";
	  }	
		
		  
		/**
		 * guardar folio para cancelacion de polizas de auto y vida 
		 * @param idProsOper
		 * @param folioCancelacionPoliza
		 * @throws FinanMadridException
		 */
		private void guardarFolioPolizaCancelacion(Long idProsOper, Long folioCancelacionPoliza)throws FinanMadridException{
			try {
			    Operaciones operaciones =(Operaciones)findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ?", idProsOper);
			    operaciones.setFolioCancelacionPoliza(folioCancelacionPoliza);
			    fusionar(operaciones);
			    
			} catch (Exception e) {
				throw new FinanMadridException(e, "error.general", "Error en guardarFolioPolizaCancelacion.");
			}
		}	  
		
		
		public EmisionDatosBean generarEmision(Long idProsOper, String fechaFirma)throws FinanMadridException, ValidationException {
			return null;
		}
	public void setEmisionCotizadorManejador(
				EmisionCotizadorService emisionCotizadorManejador) {
			this.emisionCotizadorManejador = emisionCotizadorManejador;
	}

	public void setMultiCotizadorManejador(
			MultiCotizadorService multiCotizadorManejador) {
		this.multiCotizadorManejador = multiCotizadorManejador;
	}

	public void setServerClientLocator(ServerClientLocator serverClientLocator) {
		this.serverClientLocator = serverClientLocator;
	}
	
}