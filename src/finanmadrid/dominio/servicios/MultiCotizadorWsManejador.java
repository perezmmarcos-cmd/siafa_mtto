package finanmadrid.dominio.servicios;

import java.io.StringReader;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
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

import finanmadrid.beans.solicitud.MultiCotizacionBean;
import finanmadrid.beans.solicitud.ReciboCotizaLorantBean;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.apertura.cotizador.MultiCotizadorService;
import finanmadrid.dominio.operacionesFinanmadrid.VehiculosService;
import finanmadrid.dominio.seguros.ConstantesSeguros.TipoBroker;
import finanmadrid.dominio.serverClients.ws.ServerClientLocator;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.ProveedorServicio;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.Servicios;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.TipoServicio;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.WSActions;
import finanmadrid.dominio.serverClients.ws.schema.lorantms.CotizaXML;
import finanmadrid.dominio.serverClients.ws.schema.lorantms.CotizaXMLResponse;
import finanmadrid.dominio.solicitud.DatosUnidadService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.FmatFTCatModeloBroker;
import finanmadrid.persistencia.pojo.FmatFTCatUsosBroker;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.Vehiculos;

public class MultiCotizadorWsManejador extends SiafaManejador implements MultiCotizadorWsService{
	
	private Log log = LogFactory.getInstance(MultiCotizadorWsManejador.class);
	
	private MultiCotizadorService multiCotizadorManejador;
	private DatosUnidadService datosUnidadManejador; 
	private VehiculosService vehiculosManejador;
	private ServerClientLocator serverClientLocator;
//	private MultiCotizadorWsMurguiaService multiCotizadorWsMurguiaManejador;
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.servicios.MultiCotizadorWsService#consultarMultiCotizacion(java.lang.Long, java.lang.Integer, java.lang.Double, java.lang.String, java.lang.Double, java.lang.String)
	 */
	public List<MultiCotizacionBean> consultarMultiCotizacion(Long idProsOper, Integer plazo, Double valorVehiculo, String ivaCotiza, 
			Double saldoInsoluto, String tipoSeguro)throws FinanMadridException, ValidationException{
		try {
			final Integer FORMA_PAGO = 7;
			Integer idAnualMultianual= plazo;
			
			
			Vehiculos vehiculo = datosUnidadManejador.consultaInfVehiculo(idProsOper);
			
			FmatFTCatUsosBroker uso  =vehiculosManejador.consultarUso(vehiculo.getCveUsoVehiculo()
					,vehiculo.getCatModelos().getId().getCatTiposRamo().getCveRamo()		
					,vehiculo.getCatTipoVehiculo().getCveTipoVehiculo()
					,TipoBroker.LORANT.getId()
			);
			
			FmatFTCatModeloBroker modeloBroker = vehiculosManejador.consultarModeloBroker(
													vehiculo.getCatModelos().getId().getCveModelo(), 
													vehiculo.getCatModelos().getId().getAnio());
					
			Long idTipoUnidad 	= uso.getId().getIdTipoUnidad();
			Long idUso 			= uso.getId().getIdUso();
			Long modelo 		= vehiculo.getCatModelos().getId().getAnio();
			String idDescripcion 	= modeloBroker.getIdDescripcion();
			
			Integer usado = 0;
			
			if("S".equals(vehiculo.getUsado())){
				usado = Integer.parseInt(multiCotizadorManejador.obtenerIdClienteSemiNuevo());
			}else if("N".equals(vehiculo.getUsado())){
				usado = Integer.parseInt(multiCotizadorManejador.obtenerIdClienteNuevo());
			}
			
			
			CotizaXML cotiza = new CotizaXML();
			cotiza.setCotizar("<COTIZACION><USUARIO>" +
					""+multiCotizadorManejador.obtenerUsuarioAutenticacion()+"" +
					"</USUARIO><PASSWORD>" +
					""+multiCotizadorManejador.obtenerPasswordAutenticacion()+"" +
					"</PASSWORD><ID_PAQUETE>" +
					""+Integer.parseInt(multiCotizadorManejador.obtenerTipoPaquete())+"" +
					"</ID_PAQUETE><ID_ESTADO>" +
					""+multiCotizadorManejador.obtenerIdEstado(idProsOper)+"" +
					"</ID_ESTADO><ID_NUEVAS>" +
					""+Integer.parseInt(multiCotizadorManejador.obtenerIdNuevas())+"" +
					"</ID_NUEVAS><ID_EMPLEADO>" +
					""+Integer.parseInt(multiCotizadorManejador.obtenerIdEmpleado())+"" +
					"</ID_EMPLEADO><ID_OPERACION>" +
					""+Integer.parseInt(multiCotizadorManejador.obtenerIdOperacion())+"" +
					"</ID_OPERACION><ID_PLAZO>" +
					""+idAnualMultianual+"" +
					"</ID_PLAZO><ID_TIPO_UNIDAD>" + 
					""+idTipoUnidad.intValue()+"" + 
					"</ID_TIPO_UNIDAD><ID_USO>" +
					""+idUso.intValue()+"" +
					"</ID_USO><ID_DESCRIPCION>" +
					""+new Long(0)+"" +
					"</ID_DESCRIPCION><MODELO>" +
					""+modelo.intValue()+"" +
					"</MODELO><NUMERO_AGENCIA>" +
					""+Integer.parseInt(multiCotizadorManejador.obtenerNumeroAgencia())+"" +
					"</NUMERO_AGENCIA><ID_ASEGURADORA>" +
					""+Integer.parseInt(multiCotizadorManejador.obtenerIdAseguradora())+"" +
					"</ID_ASEGURADORA><ID_FORMA_PAGO>" +
					""+FORMA_PAGO +""+
//					""+Integer.parseInt(multiCotizadorManejador.obtenerIdFormaPago(new Long(plazo)))+"" +
					"</ID_FORMA_PAGO><SUMA_ASEGURADA>" +
					""+valorVehiculo+"" +
					"</SUMA_ASEGURADA><SUMA_ACCESORIO>" +
					"0" +
					"</SUMA_ACCESORIO><SUMA_EQUIPO_ESPECIAL>" +
					"0" +
					"</SUMA_EQUIPO_ESPECIAL><ID_TIPO_IVA>" +
					""+multiCotizadorManejador.obtenerIdTipoIva(ivaCotiza)+"" +
					"</ID_TIPO_IVA><ID_CLIENTE>" +
					""+usado+"" +
					"</ID_CLIENTE><PRIMA_TOTAL>" +
					""+new Double(0)+"" +
					"</PRIMA_TOTAL><NUMERO_CREDITO />" +idProsOper.toString()+
					"<SALDO_INSOLUTO>" +
					""+multiCotizadorManejador.obtenerSaldoInsolutoSinSeguros(idProsOper,saldoInsoluto)+"" +
					"</SALDO_INSOLUTO><ID_PLAZO_FINANCIADO>" +
					""+multiCotizadorManejador.obtenerIdPlazoFinanciado(idProsOper)+"" +
					"</ID_PLAZO_FINANCIADO><CODIGO_POSTAL>" +
					""+multiCotizadorManejador.obtenerCp(idProsOper)+"" +
					"</CODIGO_POSTAL><IDENTIFICADOR_CLIENTE>"+
					idDescripcion+
					"</IDENTIFICADOR_CLIENTE><ID_PLAZO_VIDA>"+plazo+"</ID_PLAZO_VIDA></COTIZACION>");
			
//			System.out.println(cotiza.getCotizar());
			
			RegistroTiempos tiempo = new RegistroTiempos("COTIZA_INT_LORANT","WS");
			WebServiceSClient webServiceClient = (WebServiceSClient) serverClientLocator.getService( Servicios.SEGUROS, TipoServicio.WEB_SERVICE, ProveedorServicio.LORANTMS);
			CotizaXMLResponse cotizaResp = (CotizaXMLResponse) webServiceClient.invocarServicio(WSActions.LRN_COTIZACION.getSoapAction(), cotiza, CotizaXMLResponse.class);

			tiempo.imprimirConTiempos();
			
			if(cotizaResp != null) {
				log.info(cotizaResp.getCotizaXMLResult(),ProcesosLog.IMPRIMIR_XML);
//				System.out.println(cotizaResp.getCotizaXMLResult());
			}
			
			List<MultiCotizacionBean> multiCotizacionBeanList = new ArrayList<MultiCotizacionBean>();
			String xmlRecords = cotizaResp.getCotizaXMLResult();
		    DocumentBuilder db = DocumentBuilderFactory.newInstance().newDocumentBuilder();
		    InputSource is = new InputSource();
		    is.setCharacterStream(new StringReader(xmlRecords));

		    Document doc = db.parse(is);
		    
		    NodeList nodesError = doc.getElementsByTagName("ERROR");
		    for (int i = 0; i < nodesError.getLength(); i++) {
			      Element element = (Element) nodesError.item(i);

			      NodeList aseguradoraValida = element.getElementsByTagName("Error");
			      Element line = (Element) aseguradoraValida.item(0);
			      if(!"".equals(getCharacterDataFromElement(line))){
			    	  throw new ValidationException("msg.error","ERROR, COMUNICARSE CON LORANT. "+ getCharacterDataFromElement(line), "");
			      }
		    }
		    
		    NodeList nodesErrorXML = doc.getElementsByTagName("ErrorXML");
		    for (int i = 0; i < nodesErrorXML.getLength(); i++) {
			      Element element = (Element) nodesErrorXML.item(i);

			      NodeList aseguradoraValida = element.getElementsByTagName("Descripcion");
			      Element line = (Element) aseguradoraValida.item(0);
			      if(!"".equals(getCharacterDataFromElement(line))){
			    	  throw new ValidationException("msg.error", getCharacterDataFromElement(line), "");
			      }
		    }
		    
		    
		    
		    NodeList nodes = doc.getElementsByTagName("COTIZACION");
		    
		    for (int i = 0; i < nodes.getLength(); i++) {
		      MultiCotizacionBean bean = new  MultiCotizacionBean();	
		      Element element = (Element) nodes.item(i);
		      
		      NodeList aseguradoraValida = element.getElementsByTagName("ASEGURADORA");
		      Element line = (Element) aseguradoraValida.item(0);
		      if(!"".equals(getCharacterDataFromElement(line))){
		    	  bean.setNombreAseguradoraBean(getCharacterDataFromElement(line));
		      }
		      
		      NodeList paqueteValida = element.getElementsByTagName("PAQUETE");
		      line = (Element) paqueteValida.item(0);
		      if(!"".equals(getCharacterDataFromElement(line))){
		    	  bean.setPaqueteAseguradoraBean(getCharacterDataFromElement(line));
			  }
		      
			  NodeList primaNeta = element.getElementsByTagName("PRIMA_x0020_NETA");
		      line = (Element) primaNeta.item(0);
		      if(!"".equals(getCharacterDataFromElement(line))){
		          bean.setPrimaNetaAseguradoraBean(Double.parseDouble(getCharacterDataFromElement(line)));
		      }
		      
		      NodeList recargo = element.getElementsByTagName("RECARGO");
		      line = (Element) recargo.item(0);
		      if(!"".equals(getCharacterDataFromElement(line))){
		    	  bean.setRecargoAseguradoraBean(Double.parseDouble(getCharacterDataFromElement(line)));
		      }
		      
		      NodeList derecho = element.getElementsByTagName("DERECHO");
		      line = (Element) derecho.item(0);
		      if(!"".equals(getCharacterDataFromElement(line))){
		    	  bean.setDerechoAseguradoraBean(Double.parseDouble(getCharacterDataFromElement(line)));
		      }
		      
		      NodeList iva = element.getElementsByTagName("IVA");
		      line = (Element) iva.item(0);
		      if(!"".equals(getCharacterDataFromElement(line))){
		    	  bean.setIvaAseguradoraBean(Double.parseDouble(getCharacterDataFromElement(line)));
		      }
		      
		      NodeList primaTotal = element.getElementsByTagName("PRIMA_x0020_TOTAL");
		      line = (Element) primaTotal.item(0);
		      if(!"".equals(getCharacterDataFromElement(line))){
		    	  bean.setPrimaTotalAseguradoraBean(Double.parseDouble(getCharacterDataFromElement(line)));
		      }
		      
		      NodeList idCotizacion = element.getElementsByTagName("ID_COTIZACION");
		      line = (Element) idCotizacion.item(0);
		      if(!"".equals(getCharacterDataFromElement(line))){
		    	  bean.setIdCotizacionAseguradoraBean(Long.parseLong(getCharacterDataFromElement(line)));  
		      }
		      
		      NodeList urlCotizacion = element.getElementsByTagName("URL_COTIZACION");
		      line = (Element) urlCotizacion.item(0);
		      if(!"".equals(getCharacterDataFromElement(line))){
		    	  bean.setUrlCotizacionAseguradoraBean(getCharacterDataFromElement(line));
		      }
		      
		      NodeList seguroGap = element.getElementsByTagName("SEGURO_GAP");
		      line = (Element) seguroGap.item(0);
		      if(!"".equals(getCharacterDataFromElement(line))){
		    	  if(!"NO APLICA".equals(getCharacterDataFromElement(line))){
		    		  bean.setSeguroGapAseguradoraBean(Double.parseDouble(getCharacterDataFromElement(line)));
		    	  }
		      }
		      
			  Prospecto ProspectoMoral = (Prospecto) findUniqueByProperties(Prospecto.class, "statusActivo = 'S' and id.catAccesorios.tipoAccesorio = 9 and id.catRoles.idRol = 1 and id.prospectoOperaciones.idProsOper =  ?   ", idProsOper);
		      
		      NodeList seguroVida = element.getElementsByTagName("SEGURO_VIDA");
		      line = (Element) seguroVida.item(0);
		      if(!"".equals(getCharacterDataFromElement(line))){
		    	  if(!"NO APLICA".equals(getCharacterDataFromElement(line))){
				 	  if(ProspectoMoral == null){
							CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.MONTO_SEGURO_VIDA);
							bean.setSeguroVidaAseguradoraBean(Double.parseDouble(catParametros.getValor()));
					  } else {
						  bean.setSeguroVidaAseguradoraBean(0.0);
					  }
		    	  }
		      }
		      
		      NodeList claveVehicular = element.getElementsByTagName("CLAVE_VEHICULAR");
		      line = (Element) claveVehicular.item(0);
		      if(!"".equals(getCharacterDataFromElement(line))){
			      bean.setClaveVehicularAseguradoraBean(Long.parseLong(getCharacterDataFromElement(line)));
		      }
		       
		      multiCotizacionBeanList.add(bean);
		       
		    }
		    if(multiCotizacionBeanList.size() > 0)
		    	asignaMontosRecibo1( xmlRecords, multiCotizacionBeanList);
		    
			return multiCotizacionBeanList;
		} catch (ValidationException e) {
			throw e;
		}  catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en consultarMultiCotizacion.");
		}
	}
	
//	
//	public List<MultiCotizacionBean> obtenerCotizacion(Long idProsOper, Integer plazo, Double valorVehiculo, String ivaCotiza, Double saldoInsoluto, String tipoSeguro)throws FinanMadridException, ValidationException {
//		try {
//			
//			CotizaXML cotizaXML = new CotizaXML();
//			cotizaXML.setCotizar(construirStringXML(idProsOper, plazo, valorVehiculo, ivaCotiza, saldoInsoluto, tipoSeguro));
//			
//			WebServiceSClient webServiceClient = (WebServiceSClient) serverClientLocator.getService( Servicios.SEGUROS, TipoServicio.WEB_SERVICE, ProveedorServicio.LORANTMS);
//			CotizaXMLResponse cotizaXMLResponse = (CotizaXMLResponse) webServiceClient.invocarServicio(WSActions.LRN_COTIZACION.getSoapAction(), cotizaXML, CotizaXMLResponse.class);
//			
//			return convertirRespuesta(idProsOper,cotizaXMLResponse.getCotizaXMLResult());
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw new FinanMadridException(e, "error.general", "Error en consultarMultiCotizacion.");
//		}
//		
//	}
//	
	
//	private List<MultiCotizacionBean> convertirRespuesta(Long idProsOper,String respuesta) throws FinanMadridException {
//		try {
//			List<MultiCotizacionBean> contizacionBeanList = new ArrayList<MultiCotizacionBean>();
//			
//			DocumentBuilder db = DocumentBuilderFactory.newInstance().newDocumentBuilder();
//		    InputSource is = new InputSource();
//		    is.setCharacterStream(new StringReader(respuesta));
//
//		    Document doc = db.parse(is);
//		    
//		    NodeList nodesError = doc.getElementsByTagName("ERROR");
//		    for (int i = 0; i < nodesError.getLength(); i++) {
//			      Element element = (Element) nodesError.item(i);
//
//			      NodeList aseguradoraValida = element.getElementsByTagName("Error");
//			      Element line = (Element) aseguradoraValida.item(0);
//			      if(!"".equals(getCharacterDataFromElement(line))){
//			    	  throw new ValidationException("msg.error","ERROR, COMUNICARSE CON LORANT. "+ getCharacterDataFromElement(line), "");
//			      }
//		    }
//		    
//		    NodeList nodesErrorXML = doc.getElementsByTagName("ErrorXML");
//		    for (int i = 0; i < nodesErrorXML.getLength(); i++) {
//			      Element element = (Element) nodesErrorXML.item(i);
//
//			      NodeList aseguradoraValida = element.getElementsByTagName("Descripcion");
//			      Element line = (Element) aseguradoraValida.item(0);
//			      if(!"".equals(getCharacterDataFromElement(line))){
//			    	  throw new ValidationException("msg.error", getCharacterDataFromElement(line), "");
//			      }
//		    }
//		    
//		    
//		    
//		    NodeList nodes = doc.getElementsByTagName("COTIZACION");
//		    
//		    for (int i = 0; i < nodes.getLength(); i++) {
//		      MultiCotizacionBean bean = new  MultiCotizacionBean();	
//		      Element element = (Element) nodes.item(i);
//		      
//		      NodeList aseguradoraValida = element.getElementsByTagName("ASEGURADORA");
//		      Element line = (Element) aseguradoraValida.item(0);
//		      if(!"".equals(getCharacterDataFromElement(line))){
//		    	  bean.setNombreAseguradoraBean(getCharacterDataFromElement(line));
//		      }
//		      
//		      NodeList paqueteValida = element.getElementsByTagName("PAQUETE");
//		      line = (Element) paqueteValida.item(0);
//		      if(!"".equals(getCharacterDataFromElement(line))){
//		    	  bean.setPaqueteAseguradoraBean(getCharacterDataFromElement(line));
//			  }
//		      
//			  NodeList primaNeta = element.getElementsByTagName("PRIMA_x0020_NETA");
//		      line = (Element) primaNeta.item(0);
//		      if(!"".equals(getCharacterDataFromElement(line))){
//		          bean.setPrimaNetaAseguradoraBean(Double.parseDouble(getCharacterDataFromElement(line)));
//		      }
//		      
//		      NodeList recargo = element.getElementsByTagName("RECARGO");
//		      line = (Element) recargo.item(0);
//		      if(!"".equals(getCharacterDataFromElement(line))){
//		    	  bean.setRecargoAseguradoraBean(Double.parseDouble(getCharacterDataFromElement(line)));
//		      }
//		      
//		      NodeList derecho = element.getElementsByTagName("DERECHO");
//		      line = (Element) derecho.item(0);
//		      if(!"".equals(getCharacterDataFromElement(line))){
//		    	  bean.setDerechoAseguradoraBean(Double.parseDouble(getCharacterDataFromElement(line)));
//		      }
//		      
//		      NodeList iva = element.getElementsByTagName("IVA");
//		      line = (Element) iva.item(0);
//		      if(!"".equals(getCharacterDataFromElement(line))){
//		    	  bean.setIvaAseguradoraBean(Double.parseDouble(getCharacterDataFromElement(line)));
//		      }
//		      
//		      NodeList primaTotal = element.getElementsByTagName("PRIMA_x0020_TOTAL");
//		      line = (Element) primaTotal.item(0);
//		      if(!"".equals(getCharacterDataFromElement(line))){
//		    	  bean.setPrimaTotalAseguradoraBean(Double.parseDouble(getCharacterDataFromElement(line)));
//		      }
//		      
//		      NodeList idCotizacion = element.getElementsByTagName("ID_COTIZACION");
//		      line = (Element) idCotizacion.item(0);
//		      if(!"".equals(getCharacterDataFromElement(line))){
//		    	  bean.setIdCotizacionAseguradoraBean(Long.parseLong(getCharacterDataFromElement(line)));  
//		      }
//		      
//		      NodeList urlCotizacion = element.getElementsByTagName("URL_COTIZACION");
//		      line = (Element) urlCotizacion.item(0);
//		      if(!"".equals(getCharacterDataFromElement(line))){
//		    	  bean.setUrlCotizacionAseguradoraBean(getCharacterDataFromElement(line));
//		      }
//		      
//		      NodeList seguroGap = element.getElementsByTagName("SEGURO_GAP");
//		      line = (Element) seguroGap.item(0);
//		      if(!"".equals(getCharacterDataFromElement(line))){
//		    	  if(!"NO APLICA".equals(getCharacterDataFromElement(line))){
//		    		  bean.setSeguroGapAseguradoraBean(Double.parseDouble(getCharacterDataFromElement(line)));
//		    	  }
//		      }
//		      
//			  Prospecto ProspectoMoral = (Prospecto) findUniqueByProperties(Prospecto.class, "statusActivo = 'S' and id.catAccesorios.tipoAccesorio = 9 and id.catRoles.idRol = 1 and id.prospectoOperaciones.idProsOper =  ?   ", idProsOper);
//		      
//		      NodeList seguroVida = element.getElementsByTagName("SEGURO_VIDA");
//		      line = (Element) seguroVida.item(0);
//		      if(!"".equals(getCharacterDataFromElement(line))){
//		    	  if(!"NO APLICA".equals(getCharacterDataFromElement(line))){
//				 	  if(ProspectoMoral == null){
//						  bean.setSeguroVidaAseguradoraBean(Double.parseDouble(getCharacterDataFromElement(line)));
//					  }else{
//						  bean.setSeguroVidaAseguradoraBean(0.0);
//					  }
//		    	  }
//		      }
//		      
//		      NodeList claveVehicular = element.getElementsByTagName("CLAVE_VEHICULAR");
//		      line = (Element) claveVehicular.item(0);
//		      if(!"".equals(getCharacterDataFromElement(line))){
//			      bean.setClaveVehicularAseguradoraBean(Long.parseLong(getCharacterDataFromElement(line)));
//		      }
//		       
//		      contizacionBeanList.add(bean);
//		    }
//			return contizacionBeanList;
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw new FinanMadridException(e, "error.general", "Error en consultarMultiCotizacion.");
//		}
//	}
//	
	
	
//	private String construirStringXML(Long idProsOper, Integer plazo, Double valorVehiculo, String ivaCotiza, Double saldoInsoluto, String tipoSeguro) throws FinanMadridException {
//		
//		String stringXml = "";
//		Integer idAnualMultianual = 0;
//
//		if ("ANUAL".equals(tipoSeguro)) {
//			idAnualMultianual = 12;
//		} else if ("MULTIANUAL".equals(tipoSeguro)) {
//			idAnualMultianual = plazo;
//		}
//
//		Vehiculos vehiculo = datosUnidadManejador.consultaInfVehiculo(idProsOper);
//
//		FmatFTCatUsosBroker uso = vehiculosManejador.consultarUso(vehiculo.getCveUsoVehiculo(), vehiculo.getCatModelos().getId().getCatTiposRamo().getCveRamo(), vehiculo.getCatTipoVehiculo()
//				.getCveTipoVehiculo(),
//				TipoBroker.LORANT.getId());
//
//		FmatFTCatModeloBroker modeloBroker = vehiculosManejador.consultarModeloBroker(vehiculo.getCatModelos().getId().getCveModelo(), vehiculo.getCatModelos().getId().getAnio());
//
//		Long idTipoUnidad = uso.getId().getIdTipoUnidad();
//		Long idUso = uso.getId().getIdUso();
//		Long modelo = vehiculo.getCatModelos().getId().getAnio();
//		Long idDescripcion = modeloBroker.getIdDescripcion();
//
//		Integer usado = 0;
//
//		if ("S".equals(vehiculo.getUsado())) {
//			usado = Integer.parseInt(multiCotizadorManejador.obtenerIdClienteSemiNuevo());
//		} else if ("N".equals(vehiculo.getUsado())) {
//			usado = Integer.parseInt(multiCotizadorManejador.obtenerIdClienteNuevo());
//		}
//
//		 stringXml = "<COTIZACION><USUARIO>" +
//				""+multiCotizadorManejador.obtenerUsuarioAutenticacion()+"" +
//				"</USUARIO><PASSWORD>" +
//				""+multiCotizadorManejador.obtenerPasswordAutenticacion()+"" +
//				"</PASSWORD><ID_PAQUETE>" +
//				""+Integer.parseInt(multiCotizadorManejador.obtenerTipoPaquete())+"" +
//				"</ID_PAQUETE><ID_ESTADO>" +
//				""+multiCotizadorManejador.obtenerIdEstado(idProsOper)+"" +
//				"</ID_ESTADO><ID_NUEVAS>" +
//				""+Integer.parseInt(multiCotizadorManejador.obtenerIdNuevas())+"" +
//				"</ID_NUEVAS><ID_EMPLEADO>" +
//				""+Integer.parseInt(multiCotizadorManejador.obtenerIdEmpleado())+"" +
//				"</ID_EMPLEADO><ID_OPERACION>" +
//				""+Integer.parseInt(multiCotizadorManejador.obtenerIdOperacion())+"" +
//				"</ID_OPERACION><ID_PLAZO>" +
//				""+idAnualMultianual+"" +
//				"</ID_PLAZO><ID_TIPO_UNIDAD>" + 
//				""+idTipoUnidad.intValue()+"" + 
//				"</ID_TIPO_UNIDAD><ID_USO>" +
//				""+idUso.intValue()+"" +
//				"</ID_USO><ID_DESCRIPCION>" +
//				""+new Long(0)+"" +
//				"</ID_DESCRIPCION><MODELO>" +
//				""+modelo.intValue()+"" +
//				"</MODELO><NUMERO_AGENCIA>" +
//				""+Integer.parseInt(multiCotizadorManejador.obtenerNumeroAgencia())+"" +
//				"</NUMERO_AGENCIA><ID_ASEGURADORA>" +
//				""+Integer.parseInt(multiCotizadorManejador.obtenerIdAseguradora())+"" +
//				"</ID_ASEGURADORA><ID_FORMA_PAGO>" +
//				""+Integer.parseInt(multiCotizadorManejador.obtenerIdFormaPago())+"" +
//				"</ID_FORMA_PAGO><SUMA_ASEGURADA>" +
//				""+valorVehiculo+"" +
//				"</SUMA_ASEGURADA><SUMA_ACCESORIO>" +
//				"0" +
//				"</SUMA_ACCESORIO><SUMA_EQUIPO_ESPECIAL>" +
//				"0" +
//				"</SUMA_EQUIPO_ESPECIAL><ID_TIPO_IVA>" +
//				""+multiCotizadorManejador.obtenerIdTipoIva(ivaCotiza)+"" +
//				"</ID_TIPO_IVA><ID_CLIENTE>" +
//				""+usado+"" +
//				"</ID_CLIENTE><PRIMA_TOTAL>" +
//				""+new Double(0)+"" +
//				"</PRIMA_TOTAL><NUMERO_CREDITO />" +idProsOper.toString()+
//				"<SALDO_INSOLUTO>" +
//				""+multiCotizadorManejador.obtenerSaldoInsolutoSinSeguros(idProsOper,saldoInsoluto)+"" +
//				"</SALDO_INSOLUTO><ID_PLAZO_FINANCIADO>" +
//				""+multiCotizadorManejador.obtenerIdPlazoFinanciado(idProsOper)+"" +
//				"</ID_PLAZO_FINANCIADO><CODIGO_POSTAL>" +
//				""+multiCotizadorManejador.obtenerCp(idProsOper)+"" +
//				"</CODIGO_POSTAL><IDENTIFICADOR_CLIENTE>"+
//				idDescripcion+
//				"</IDENTIFICADOR_CLIENTE><ID_PLAZO_VIDA>"+plazo+"</ID_PLAZO_VIDA></COTIZACION>";
//		
//		return stringXml;
//		
//	}
//	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.servicios.MultiCotizadorWsService#consultarMultiCotizacionExt(java.lang.Integer, java.lang.Double, java.lang.String, java.lang.Double, java.lang.Long, java.lang.Long, java.lang.Long, java.lang.Long, java.lang.Long)
	 */
	public List<MultiCotizacionBean> consultarMultiCotizacionExt(Integer plazo, Double valorVehiculo, 
										String ivaCotiza, Double saldoInsoluto,Long idTipoUnidad, 
										Long idUso,Long modelo,String idDescripcion, Long cveEstado, String CodPost, String isTipoSeguro, String nuevoSeminuevo, Long tpPerson)
										throws FinanMadridException, ValidationException{
		try {
		
			Integer usado = 0;
			final Integer FORMA_PAGO = 7;
			if("S".equals(nuevoSeminuevo)){
				usado = Integer.parseInt(multiCotizadorManejador.obtenerIdClienteSemiNuevo());
			}else if("N".equals(nuevoSeminuevo)){
				usado = Integer.parseInt(multiCotizadorManejador.obtenerIdClienteNuevo());
			}
			
			Integer idAnualMultianual= plazo;
			
			CotizaXML cotiza = new CotizaXML();
			String xmEntrada = 
			"<COTIZACION><USUARIO>" +
					""+multiCotizadorManejador.obtenerUsuarioAutenticacion()+"" +
					"</USUARIO>\n<PASSWORD>" +""+
					""+multiCotizadorManejador.obtenerPasswordAutenticacion()+"" +
					"</PASSWORD>\n<ID_PAQUETE>" +
					""+Integer.parseInt(multiCotizadorManejador.obtenerTipoPaquete())+"" +
					"</ID_PAQUETE>\n<ID_ESTADO>" +
					multiCotizadorManejador.obtenerIdEstadoLorantExt(cveEstado).toString()+
					"</ID_ESTADO>\n<ID_NUEVAS>" +
					""+Integer.parseInt(multiCotizadorManejador.obtenerIdNuevas())+"" +
					"</ID_NUEVAS>\n<ID_EMPLEADO>" +
					""+Integer.parseInt(multiCotizadorManejador.obtenerIdEmpleado())+"" +
					"</ID_EMPLEADO>\n<ID_OPERACION>" +
					""+Integer.parseInt(multiCotizadorManejador.obtenerIdOperacion())+"" +
					"</ID_OPERACION>\n<ID_PLAZO>" +
					""+idAnualMultianual+"" +
					"</ID_PLAZO>\n<ID_TIPO_UNIDAD>" + 
					""+idTipoUnidad.intValue()+"" + 
					"</ID_TIPO_UNIDAD>\n<ID_USO>" +
					""+idUso.intValue()+"" +
					"</ID_USO>\n<ID_DESCRIPCION>" +
					""+new Long(0)+"" +
					"</ID_DESCRIPCION>\n<MODELO>" +
					""+modelo.intValue()+"" +
					"</MODELO>\n<NUMERO_AGENCIA>" +
					""+multiCotizadorManejador.obtenerNumeroAgencia()+"" +
					"</NUMERO_AGENCIA>\n<ID_ASEGURADORA>" +
					""+Integer.parseInt(multiCotizadorManejador.obtenerIdAseguradora())+"" +
					"</ID_ASEGURADORA>\n<ID_FORMA_PAGO>" + ""+FORMA_PAGO+""+
//					""+Integer.parseInt(multiCotizadorManejador.obtenerIdFormaPago(new Long(plazo)))+"" +
					"</ID_FORMA_PAGO>\n<SUMA_ASEGURADA>" +
					""+valorVehiculo+"" +
					"</SUMA_ASEGURADA>\n<SUMA_ACCESORIO>" +
					"0" +
					"</SUMA_ACCESORIO>\n<SUMA_EQUIPO_ESPECIAL>" +
					"0" +
					"</SUMA_EQUIPO_ESPECIAL>\n<ID_TIPO_IVA>" +
					""+multiCotizadorManejador.obtenerIdTipoIva(ivaCotiza)+"" +
					"</ID_TIPO_IVA>\n<ID_CLIENTE>" +
					""+usado+"" +
					"</ID_CLIENTE>\n<PRIMA_TOTAL>" +
					""+new Double(0)+"" +
					"</PRIMA_TOTAL>\n<NUMERO_CREDITO />" +" "+
					"<SALDO_INSOLUTO>" +
					""+saldoInsoluto+"" +
					"</SALDO_INSOLUTO>\n<ID_PLAZO_FINANCIADO>" +
					""+multiCotizadorManejador.obtenerIdPlazoFinanciado(0L)+"" +
					"</ID_PLAZO_FINANCIADO>\n<CODIGO_POSTAL>" +
					CodPost.toString() +
					"</CODIGO_POSTAL>\n<IDENTIFICADOR_CLIENTE>"+
					idDescripcion+
					"</IDENTIFICADOR_CLIENTE><ID_PLAZO_VIDA>"+plazo+"</ID_PLAZO_VIDA>\n</COTIZACION>";
			System.out.println(xmEntrada);
			cotiza.setCotizar(xmEntrada);
			
			RegistroTiempos tiempo = new RegistroTiempos("COTIZA_EXT_LORANT","WS");
			
			WebServiceSClient webServiceClient = (WebServiceSClient) serverClientLocator.getService( Servicios.SEGUROS, TipoServicio.WEB_SERVICE, ProveedorServicio.LORANTMS);
			CotizaXMLResponse cotizaResp = (CotizaXMLResponse) webServiceClient.invocarServicio(WSActions.LRN_COTIZACION.getSoapAction(), cotiza, CotizaXMLResponse.class);
			
			tiempo.imprimirConTiempos();

			if(cotizaResp != null){
				System.out.println(cotizaResp.getCotizaXMLResult());
			}
			
			
			List<MultiCotizacionBean> multiCotizacionBeanList = new ArrayList<MultiCotizacionBean>();
			String xmlRecords = cotizaResp.getCotizaXMLResult();
		    DocumentBuilder db = DocumentBuilderFactory.newInstance().newDocumentBuilder();
		    InputSource is = new InputSource();
		    is.setCharacterStream(new StringReader(xmlRecords));

		    Document doc = db.parse(is);
		    
		    NodeList nodesError = doc.getElementsByTagName("ERROR");
		    for (int i = 0; i < nodesError.getLength(); i++) {
			      Element element = (Element) nodesError.item(i);

			      NodeList aseguradoraValida = element.getElementsByTagName("Error");
			      Element line = (Element) aseguradoraValida.item(0);
			      if(!"".equals(getCharacterDataFromElement(line))){
			    	  throw new ValidationException("msg.error", "ERROR, COMUNICARSE CON LORANT. " +getCharacterDataFromElement(line), "");
			      }
		    }
		    
		    NodeList nodesErrorXML = doc.getElementsByTagName("ErrorXML");
		    for (int i = 0; i < nodesErrorXML.getLength(); i++) {
			      Element element = (Element) nodesErrorXML.item(i);

			      NodeList aseguradoraValida = element.getElementsByTagName("Descripcion");
			      Element line = (Element) aseguradoraValida.item(0);
			      if(!"".equals(getCharacterDataFromElement(line))){
			    	  throw new ValidationException("msg.error", getCharacterDataFromElement(line), "");
			      }
		    }
		    
		    
		    NodeList nodes = doc.getElementsByTagName("COTIZACION");

		    
		    for (int i = 0; i < nodes.getLength(); i++) {
		      MultiCotizacionBean bean = new  MultiCotizacionBean();	
		      Element element = (Element) nodes.item(i);
		      
		      NodeList aseguradoraValida = element.getElementsByTagName("ASEGURADORA");
		      Element line = (Element) aseguradoraValida.item(0);
		      if(!"".equals(getCharacterDataFromElement(line))){
		    	  bean.setNombreAseguradoraBean(getCharacterDataFromElement(line));
		      }
		      
		      NodeList paqueteValida = element.getElementsByTagName("PAQUETE");
		      line = (Element) paqueteValida.item(0);
		      if(!"".equals(getCharacterDataFromElement(line))){
		    	  bean.setPaqueteAseguradoraBean(getCharacterDataFromElement(line));
			  }
		      
			  NodeList primaNeta = element.getElementsByTagName("PRIMA_x0020_NETA");
		      line = (Element) primaNeta.item(0);
		      if(!"".equals(getCharacterDataFromElement(line))){
		          bean.setPrimaNetaAseguradoraBean(Double.parseDouble(getCharacterDataFromElement(line)));
		      }
		      
		      NodeList recargo = element.getElementsByTagName("RECARGO");
		      line = (Element) recargo.item(0);
		      if(!"".equals(getCharacterDataFromElement(line))){
		    	  bean.setRecargoAseguradoraBean(Double.parseDouble(getCharacterDataFromElement(line)));
		      }
		      
		      NodeList derecho = element.getElementsByTagName("DERECHO");
		      line = (Element) derecho.item(0);
		      if(!"".equals(getCharacterDataFromElement(line))){
		    	  bean.setDerechoAseguradoraBean(Double.parseDouble(getCharacterDataFromElement(line)));
		      }
		      
		      NodeList iva = element.getElementsByTagName("IVA");
		      line = (Element) iva.item(0);
		      if(!"".equals(getCharacterDataFromElement(line))){
		    	  bean.setIvaAseguradoraBean(Double.parseDouble(getCharacterDataFromElement(line)));
		      }
		      
		      NodeList primaTotal = element.getElementsByTagName("PRIMA_x0020_TOTAL");
		      line = (Element) primaTotal.item(0);
		      if(!"".equals(getCharacterDataFromElement(line))){
		    	  bean.setPrimaTotalAseguradoraBean(Double.parseDouble(getCharacterDataFromElement(line)));
		      }
		      
		      NodeList idCotizacion = element.getElementsByTagName("ID_COTIZACION");
		      line = (Element) idCotizacion.item(0);
		      if(!"".equals(getCharacterDataFromElement(line))){
		    	  bean.setIdCotizacionAseguradoraBean(Long.parseLong(getCharacterDataFromElement(line)));  
		      }
		      
		      NodeList urlCotizacion = element.getElementsByTagName("URL_COTIZACION");
		      line = (Element) urlCotizacion.item(0);
		      if(!"".equals(getCharacterDataFromElement(line))){
		    	  bean.setUrlCotizacionAseguradoraBean(getCharacterDataFromElement(line));
		      }
		      
		      NodeList seguroGap = element.getElementsByTagName("SEGURO_GAP");
		      line = (Element) seguroGap.item(0);
		      if(!"".equals(getCharacterDataFromElement(line))){
		    	  if(!"NO APLICA".equals(getCharacterDataFromElement(line))){
		    		  bean.setSeguroGapAseguradoraBean(Double.parseDouble(getCharacterDataFromElement(line)));
		    	  }
		      }
		      
		      NodeList seguroVida = element.getElementsByTagName("SEGURO_VIDA");
		      line = (Element) seguroVida.item(0);
		      if(!"".equals(getCharacterDataFromElement(line))){
		    	  if(!"NO APLICA".equals(getCharacterDataFromElement(line))){
				 	  if(new Long(2).equals(tpPerson)){
				 		 bean.setSeguroVidaAseguradoraBean(0.0);
					  }else{
							CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.MONTO_SEGURO_VIDA);
							bean.setSeguroVidaAseguradoraBean(Double.parseDouble(catParametros.getValor()));
					  }
		    	  }
		      }
		      
		      NodeList claveVehicular = element.getElementsByTagName("CLAVE_VEHICULAR");
		      line = (Element) claveVehicular.item(0);
		      if(!"".equals(getCharacterDataFromElement(line))){
			      bean.setClaveVehicularAseguradoraBean(Long.parseLong(getCharacterDataFromElement(line)));
		      }
		       
		      multiCotizacionBeanList.add(bean);
		       
		    }
		    if(multiCotizacionBeanList.size() > 0)
		    	asignaMontosRecibo1( xmlRecords, multiCotizacionBeanList);
		    
		    return multiCotizacionBeanList; 

		}catch (ValidationException e) {
			throw e;
		}  catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en consultarMultiCotizacion.");
		}
	}
	
	private void asignaMontosRecibo1(String xmlRecords, List<MultiCotizacionBean> multiCotizacionBeanList) throws FinanMadridException, ValidationException{
		
		try {
			DocumentBuilder db = DocumentBuilderFactory.newInstance().newDocumentBuilder();
			InputSource is = new InputSource();
			
			is.setCharacterStream(new StringReader(xmlRecords));
			Document docRec = db.parse(is);
			
			NodeList nodesMontos = docRec.getElementsByTagName("RECIBOS");
			
			HashMap<Long , ReciboCotizaLorantBean> mapRecibos =  new HashMap();
			
			
			for (int i = 0; i < nodesMontos.getLength(); i++) {
			  	
			  Element element = (Element) nodesMontos.item(i);
			  ReciboCotizaLorantBean recibo = new ReciboCotizaLorantBean();
			  
			  NodeList num = element.getElementsByTagName("NUMERO");
			  Element line = (Element) num.item(0);
			  if(!"".equals(getCharacterDataFromElement(line))){
				  System.out.println("NUMERO:" +getCharacterDataFromElement(line));
				  recibo.setNumeroRecibo(Integer.parseInt(getCharacterDataFromElement(line)));
				  if(recibo.getNumeroRecibo().intValue() !=1){
			    	  continue;
			      }
			  }
			  
			  
			  
			  NodeList idCotizacion = element.getElementsByTagName("ID_COTIZACION");
			  line = (Element) idCotizacion.item(0);
			  if(!"".equals(getCharacterDataFromElement(line))){
				  System.out.println("ID_COTIZACION:" +getCharacterDataFromElement(line));
				  recibo.setIdCotizacionAseguradoraBean(Long.parseLong(getCharacterDataFromElement(line)));
			  }
			  
			  NodeList primaTotal = element.getElementsByTagName("PRIMA_TOTAL");
			  line = (Element) primaTotal.item(0);
			  if(!"".equals(getCharacterDataFromElement(line))){
				  System.out.println("PRIMA_TOTAL:" +getCharacterDataFromElement(line));
				  recibo.setPrimaTotalReciboBean(Double.parseDouble(truncarDecimales(getCharacterDataFromElement(line))));
			  }
			  
			  NodeList primaNeta = element.getElementsByTagName("PRIMA_NETA");
			  line = (Element) primaNeta.item(0);
			  if(!"".equals(getCharacterDataFromElement(line))){
				  System.out.println("PRIMA_NETA:" +getCharacterDataFromElement(line));
				  recibo.setPrimaNetaReciboBean(Double.parseDouble(truncarDecimales(getCharacterDataFromElement(line))));
			  }
			  
			  NodeList derechos = element.getElementsByTagName("DERECHOS");
			  line = (Element) derechos.item(0);
			  if(!"".equals(getCharacterDataFromElement(line))){
				  System.out.println("DERECHOS:" +getCharacterDataFromElement(line));
				  recibo.setDerechoReciboBean(Double.parseDouble(truncarDecimales(getCharacterDataFromElement(line))));
			  }
			  
			  NodeList iva = element.getElementsByTagName("IVA");
			  line = (Element) iva.item(0);
			  if(!"".equals(getCharacterDataFromElement(line))){
				  System.out.println("IVA:" +getCharacterDataFromElement(line));
				  recibo.setIvaReciboBean(Double.parseDouble(truncarDecimales(getCharacterDataFromElement(line))));
			  }
			  
			  NodeList recargo = element.getElementsByTagName("RECARGO");
			  line = (Element) recargo.item(0);
			  if(!"".equals(getCharacterDataFromElement(line))){
				  System.out.println("RECARGO:" +getCharacterDataFromElement(line));
				  recibo.setRecargoReciboBean(Double.parseDouble(truncarDecimales(getCharacterDataFromElement(line))));
			  }
			  
			  mapRecibos.put(recibo.getIdCotizacionAseguradoraBean(), recibo);
			   
			}
			
			for(MultiCotizacionBean cotizacion: multiCotizacionBeanList){
				ReciboCotizaLorantBean recibo =mapRecibos.get(cotizacion.getIdCotizacionAseguradoraBean());
				if(recibo!=null){
					cotizacion.setDerechoAseguradoraBean(recibo.getDerechoReciboBean());
			    	cotizacion.setIvaAseguradoraBean(recibo.getIvaReciboBean());
			    	cotizacion.setPrimaNetaAseguradoraBean(recibo.getPrimaNetaReciboBean());
			    	cotizacion.setPrimaTotalAseguradoraBean(recibo.getPrimaTotalReciboBean());
			    	cotizacion.setRecargoAseguradoraBean(recibo.getRecargoReciboBean());	
				}else{
					cotizacion.setDerechoAseguradoraBean(0.0);
			    	cotizacion.setIvaAseguradoraBean(0.0);
			    	cotizacion.setPrimaNetaAseguradoraBean(0.0);
			    	cotizacion.setPrimaTotalAseguradoraBean(0.0);
			    	cotizacion.setRecargoAseguradoraBean(0.0);
				}
				
			}
		}   catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en consultarMultiCotizacion.");
		}
	}
	
	String truncarDecimales(String valor){
		 DecimalFormat df = new DecimalFormat("0.00");
		    return df.format(Double.parseDouble(valor));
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
	
	public void setDatosUnidadManejador(DatosUnidadService datosUnidadManejador) {
		this.datosUnidadManejador = datosUnidadManejador;
	}

	public void setVehiculosManejador(VehiculosService vehiculosManejador) {
		this.vehiculosManejador = vehiculosManejador;
	}

	public MultiCotizadorService getMultiCotizadorManejador() {
		return multiCotizadorManejador;
	}

	public void setMultiCotizadorManejador(MultiCotizadorService multiCotizadorManejador) {
		this.multiCotizadorManejador = multiCotizadorManejador;
	}

	public void setServerClientLocator(ServerClientLocator serverClientLocator) {
		this.serverClientLocator = serverClientLocator;
	}


//	public void setMultiCotizadorWsMurguiaManejador(
//			MultiCotizadorWsMurguiaService multiCotizadorWsMurguiaManejador) {
//		this.multiCotizadorWsMurguiaManejador = multiCotizadorWsMurguiaManejador;
//	}
	
	
}