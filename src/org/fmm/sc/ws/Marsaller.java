package org.fmm.sc.ws;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.StringReader;
import java.io.StringWriter;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;
import javax.xml.transform.stream.StreamSource;

import org.fmm.sc.ServerClientException;
import org.springframework.xml.transform.StringResult;
import org.tempuri.murguia.ArrayOfString;
import org.tempuri.murguia.AutosCotizaSeguro;
import org.tempuri.murguia.AutosEmisionSeguro;
import org.tempuri.murguia.AutosEmisionSeguroResponse;
import org.tempuri.murguia.CotizacionRespuesta;
import org.tempuri.murguia.Poliza;
import org.tempuri.murguia.ReciboDesglose;

import java.util.ArrayList;
import java.util.List;
import java.nio.charset.StandardCharsets;

import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.XMLStreamConstants;
import javax.xml.stream.XMLStreamReader;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class Marsaller {

	/**
	 * Convierte de objeto JAVA definido en JAXB a XML  
	 * 
	 * @param object
	 * @return
	 * @throws ServerClientException
	 */
	public static StreamSource marshall(Object object, String urlSchema) throws ServerClientException {
		try {
			StringResult result = new StringResult();
			JAXBContext context = JAXBContext.newInstance(object.getClass());
	        Marshaller m = context.createMarshaller();
	        m.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
	        m.setProperty(Marshaller.JAXB_SCHEMA_LOCATION, urlSchema);
	        m.marshal(object, result);
	        
	        return convertirResultToSource(result);
		} catch (Exception e) {
			e.printStackTrace();
			throw new ServerClientException(e);
		}
	}
	
	public static StreamSource marshall(Object object) throws ServerClientException {
		try {
			StringResult result = new StringResult();
			JAXBContext context = JAXBContext.newInstance(object.getClass());
	        Marshaller m = context.createMarshaller();
	        m.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
	        m.setProperty(Marshaller.JAXB_ENCODING, "ISO-8859-1");
//	        m.setProperty(Marshaller.JAXB_SCHEMA_LOCATION, urlSchema);
	        m.marshal(object, result);
	        
	        return convertirResultToSource(result);
		} catch (Exception e) {
			e.printStackTrace();
			throw new ServerClientException(e);
		}
	}
	
	/**
	 * Convierte de XML a objeto JAVA definido en JAXB 
	 * 
	 * @param object
	 * @return
	 * @throws ServerClientException
	 */
	public static Object unmarshall(Class<?> clase, StringResult result) throws ServerClientException {
		try {
			JAXBContext jc = JAXBContext.newInstance(clase);
            Unmarshaller u = jc.createUnmarshaller();
            StreamSource source = convertirResultToSource(result);
            return u.unmarshal(source);
		} catch (Exception e) {
			e.printStackTrace();
			throw new ServerClientException(e);
		}
	}
	public static Object unmarshall2(Class<?> clase, String  result) throws ServerClientException {
		try {
			JAXBContext jc = JAXBContext.newInstance(clase);
            Unmarshaller u = jc.createUnmarshaller();
            StreamSource source = new StreamSource(new StringReader(result));//convertirResultToSource(result);
            return u.unmarshal(source);
		} catch (Exception e) {
			e.printStackTrace();
			throw new ServerClientException(e);
		}
	}
	
	/**
	 * 
	 * @param result
	 * @return
	 */
	private static StreamSource convertirResultToSource(StringResult result) {
		
		StringWriter sw = (StringWriter) result.getWriter(); 
		StringBuffer sb = sw.getBuffer(); 
		String finalString = sb.toString();System.out.println("Salida WS :" + finalString.toString());
		return new StreamSource(new StringReader(finalString));
	}
	private static String convertirResultToString(StringResult result) {
		
		StringWriter sw = (StringWriter) result.getWriter(); 
		StringBuffer sb = sw.getBuffer(); 
		String finalString = sb.toString();System.out.println("Salida WS murguia:" + finalString.toString());
		return finalString;
	}

	public static String marshallString(AutosCotizaSeguro parametros) {
		String soapRequest = "<soap:Envelope xmlns:soap=\"http://www.w3.org/2003/05/soap-envelope\" xmlns:tem=\"http://tempuri.org/\"><soap:Header/><soap:Body><tem:AutosCotizaSeguro><tem:usuario>"+parametros.getUsuario()+"</tem:usuario><tem:clave>"+parametros.getClave()+"</tem:clave><tem:claveVehiculo>"+parametros.getClaveVehiculo()+"</tem:claveVehiculo><tem:codigoPostal>"+parametros.getCodigoPostal()+"</tem:codigoPostal><tem:danoMaterial>"+parametros.getDanoMaterial()+"</tem:danoMaterial><tem:roboTotal>"+parametros.getRoboTotal()+"</tem:roboTotal><tem:formaPago>"+parametros.getFormaPago()+"</tem:formaPago><tem:plazoPago>"+parametros.getPlazoPago()+"</tem:plazoPago><tem:tipoSumaAsegurada>"+parametros.getTipoSumaAsegurada()+"</tem:tipoSumaAsegurada><tem:valorFactura>"+parametros.getValorFactura()+"</tem:valorFactura><tem:ramo>"+parametros.getRamo()+"</tem:ramo><tem:tipoVehiculo>"+parametros.getTipoVehiculo()+"</tem:tipoVehiculo><tem:uso>"+parametros.getUso()+"</tem:uso><tem:estatusVehiculo>"+parametros.getEstatusVehiculo()+"</tem:estatusVehiculo><tem:numeroSolicitud>"+parametros.getNumeroSolicitud()+"</tem:numeroSolicitud></tem:AutosCotizaSeguro></soap:Body></soap:Envelope>";
        return soapRequest;
	}
	/*
	public static String marshallString2(Object object) throws ServerClientException {
		try {
//			ObjectMapper mapper = new ObjectMapper();
//	        XmlMapper xmlMapper = new XmlMapper();
	        
	        
//	        mapper.canDeserialize();
	        
//			String xmlString = xmlMapper.writeValueAsString(object);

	        // write to the console
//	        System.out.println(xmlString);
	        
//			ObjectMapper objectMapper = new XmlMapper();
//		      Order order = objectMapper.readValue(value.getBody(), Order.class);
	        
			StringResult result = new StringResult();
			JAXBContext context = JAXBContext.newInstance(object.getClass());
	        Marshaller m = context.createMarshaller();
	        m.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
	        m.setProperty(Marshaller.JAXB_ENCODING, "UTF-8");
	        m.setProperty(Marshaller.JAXB_SCHEMA_LOCATION, "http://schemas.xmlsoap.org/soap/envelope/");
	        
	        m.marshal(object, result);
	        String salida =convertirResultToString(result);
//	        return xmlString;
	        return salida;
		} catch (Exception e) {
			e.printStackTrace();
			throw new ServerClientException(e);
		}
	}*/
	public static List <CotizacionRespuesta> convertirXMLtoSeguroResult(String soapResponse )throws Exception {
        InputStream inputStream = new ByteArrayInputStream(soapResponse.getBytes(StandardCharsets.UTF_8));
        XMLStreamReader parser = null;
        int eventCode;
        String tag;

//        AutosCotizaSeguroResult resultado = new AutosCotizaSeguroResult();
        List <CotizacionRespuesta> listaCotizacionRespuesta = new ArrayList<CotizacionRespuesta> ();
        CotizacionRespuesta cotizacionRespuesta = new CotizacionRespuesta();
        ReciboDesglose primerRecibo = new ReciboDesglose();
        ReciboDesglose reciboSubsecuente = new ReciboDesglose();
        try {
//            parser = XMLInputFactory.newInstance().createXMLStreamReader(httpUrlConnection.getInputStream());
            parser = XMLInputFactory.newInstance().createXMLStreamReader(inputStream);
            while (parser.hasNext()) {
                eventCode = parser.next();
                if (eventCode == XMLStreamConstants.START_ELEMENT) {
                    tag = parser.getLocalName();
                    //System.out.println("tag:" + tag);
                    if ("CotizacionRespuesta".equals(tag)) {
                        //System.out.println("Entro a aseguradora");
                        cotizacionRespuesta = new CotizacionRespuesta();
                    } else if ("numeroSolicitud".equals(tag)) {
                        cotizacionRespuesta.setNumeroSolicitud(new String(parser.getElementText()));
                        //System.out.println("Entro a numeroSolicitud:" + cotizacionRespuesta.getNumeroSolicitud());
                    } else if ("CotizacionID".equals(tag)) {
                        cotizacionRespuesta.setCotizacionID(new Integer(parser.getElementText()).intValue());
                        //System.out.println("Entro a CotizacionID:" +cotizacionRespuesta.getCotizacionID() );
                    } else if ("CompaniaID".equals(tag)) {
                        cotizacionRespuesta.setCompaniaID(new String(parser.getElementText()));
                        //System.out.println("Entro a CompaniaID:" + cotizacionRespuesta.getCompaniaID());
                    } else if ("CompaniaNombre".equals(tag)) {
                        cotizacionRespuesta.setCompaniaNombre(new String(parser.getElementText()));
                        //System.out.println("Entro a CompaniaNombre:" + cotizacionRespuesta.getCompaniaNombre());
                    } else if ("Plan".equals(tag)) {
                        cotizacionRespuesta.setPlan(new String(parser.getElementText()));
                        //System.out.println("Entro a Plan:" + cotizacionRespuesta.getPlan());
                    } else if ("PrimaNeta".equals(tag)) {
                        cotizacionRespuesta.setPrimaNeta(Double.parseDouble(parser.getElementText()));
                        //System.out.println("Entro a PrimaNeta:" + cotizacionRespuesta.getPrimaNeta());
                    } else if ("DerechoPoliza".equals(tag)) {
                        cotizacionRespuesta.setDerechoPoliza(Double.parseDouble(parser.getElementText()));
                        //System.out.println("Entro a DerechoPoliza:" + cotizacionRespuesta.getDerechoPoliza());
                    } else if ("IVA".equals(tag)) {
                        cotizacionRespuesta.setIVA(Double.parseDouble(parser.getElementText()));
                        //System.out.println("Entro a IVA:" + cotizacionRespuesta.getIVA());
                    } else if ("Recargos".equals(tag)) {
                        cotizacionRespuesta.setRecargos(Double.parseDouble(parser.getElementText()));
                        //System.out.println("Entro a Recargos:" + cotizacionRespuesta.getRecargos());
                    } else if ("PrimaTotal".equals(tag)) {
                        cotizacionRespuesta.setPrimaTotal(Double.parseDouble(parser.getElementText()));
                        //System.out.println("Entro a PrimaTotal:" + cotizacionRespuesta.getPrimaTotal());
                    } else if ("PrimerRecibo".equals(tag)) {//ReciboDesglose
                        //System.out.println("\tEntro a PrimerRecibo:");
                        primerRecibo = new ReciboDesglose();
                        eventCode = parser.next();
                        tag = parser.getLocalName();
                        if (eventCode == XMLStreamConstants.START_ELEMENT && "PrimaNeta".equals(tag)) {
                            primerRecibo.setPrimaNeta(Double.parseDouble(parser.getElementText()));
                            //System.out.println("\t\tEntro a PrimaNeta:" + primerRecibo.getPrimaNeta());
                        }
                        eventCode = parser.next();
                        tag = parser.getLocalName();
                        if (eventCode == XMLStreamConstants.START_ELEMENT && "DerechoPoliza".equals(tag)) {
                            primerRecibo.setDerechoPoliza(Double.parseDouble(parser.getElementText()));
                            //System.out.println("\t\tEntro a DerechoPoliza:" + primerRecibo.getDerechoPoliza());
                        }
                        eventCode = parser.next();
                        tag = parser.getLocalName();
                        if (eventCode == XMLStreamConstants.START_ELEMENT && "IVA".equals(tag)) {
                            primerRecibo.setIVA(Double.parseDouble(parser.getElementText()));
                            //System.out.println("\t\tEntro a IVA:" + primerRecibo.getIVA());
                        }
                        eventCode = parser.next();
                        tag = parser.getLocalName();
                        if (eventCode == XMLStreamConstants.START_ELEMENT && "Recargos".equals(tag)) {
                            primerRecibo.setRecargos(Double.parseDouble(parser.getElementText()));
                            //System.out.println("\t\tEntro a Recargos:" + primerRecibo.getRecargos());
                        }
                        eventCode = parser.next();
                        tag = parser.getLocalName();
                        if (eventCode == XMLStreamConstants.START_ELEMENT && "PrimaTotal".equals(tag)) {
                            primerRecibo.setPrimaTotal(Double.parseDouble(parser.getElementText()));
                            //System.out.println("\t\tEntro a PrimaTotal:" + primerRecibo.getPrimaTotal());
                            cotizacionRespuesta.setPrimerRecibo(primerRecibo);
                        }
                        
                    } else if ("RecibosSubsecuentes".equals(tag)) {//ReciboDesglose
                        //System.out.println("\tEntro a RecibosSubsecuentes:");
                        reciboSubsecuente = new ReciboDesglose();
                        eventCode = parser.next();
                        tag = parser.getLocalName();
                        if (eventCode == XMLStreamConstants.START_ELEMENT && "PrimaNeta".equals(tag)) {
                            tag = parser.getLocalName();
                            reciboSubsecuente.setPrimaNeta(Double.parseDouble(parser.getElementText()));
                            //System.out.println("\t\tEntro a PrimaNeta:" + reciboSubsecuente.getPrimaNeta());
                        }
                        eventCode = parser.next();
                        tag = parser.getLocalName();
                        if (eventCode == XMLStreamConstants.START_ELEMENT && "DerechoPoliza".equals(tag)) {
                            reciboSubsecuente.setDerechoPoliza(Double.parseDouble(parser.getElementText()));
                            //System.out.println("\t\tEntro a DerechoPoliza:" + reciboSubsecuente.getDerechoPoliza());
                        }
                        eventCode = parser.next();
                        tag = parser.getLocalName();
                        if (eventCode == XMLStreamConstants.START_ELEMENT && "IVA".equals(tag)) {
                            reciboSubsecuente.setIVA(Double.parseDouble(parser.getElementText()));
                            //System.out.println("\t\tEntro a IVA:" + reciboSubsecuente.getIVA());
                        }
                        eventCode = parser.next();
                        tag = parser.getLocalName();
                        if (eventCode == XMLStreamConstants.START_ELEMENT && "Recargos".equals(tag)) {
                            reciboSubsecuente.setRecargos(Double.parseDouble(parser.getElementText()));
                            //System.out.println("\t\tEntro a Recargos:" + reciboSubsecuente.getRecargos());
                        }
                        eventCode = parser.next();
                        tag = parser.getLocalName();
                        if (eventCode == XMLStreamConstants.START_ELEMENT && "PrimaTotal".equals(tag)) {
                            reciboSubsecuente.setPrimaTotal(Double.parseDouble(parser.getElementText()));
                            //System.out.println("\t\tEntro a PrimaTotal:" + reciboSubsecuente.getPrimaTotal());
                            cotizacionRespuesta.setRecibosSubsecuentes(reciboSubsecuente);
                        }
                    } else if ("NumeroRecibos".equals(tag)) {
                        cotizacionRespuesta.setNumeroRecibos(Integer.parseInt(parser.getElementText()));
                        //System.out.println("\t\tEntro a NumeroRecibos:" + cotizacionRespuesta.getNumeroRecibos());
                    } else if ("NumeroRecibosSubsecuentes".equals(tag)) {
                        cotizacionRespuesta.setNumeroRecibosSubsecuentes(Integer.parseInt(parser.getElementText()));
                        //System.out.println("\t\tEntro a NumeroRecibosSubsecuentes:" + cotizacionRespuesta.getNumeroRecibosSubsecuentes());
                    } else if ("ExceptionMessage".equals(tag)) {
                        cotizacionRespuesta.setExceptionMessage(parser.getElementText());
                        //System.out.println("\t\tEntro a ExceptionMessage:" + cotizacionRespuesta.getExceptionMessage());
                    } else if ("Guid".equals(tag)) {
                        cotizacionRespuesta.setGuid(parser.getElementText());
                        //System.out.println("\t\tEntro a Guid:" + cotizacionRespuesta.getGuid());
                        //Guarda en pojo
                        listaCotizacionRespuesta.add(cotizacionRespuesta);
                    }
                }
            }

        //System.out.println("TErmina parseo: " );
        } catch (Exception ex) {
            // Para este tutorial no hacemos nada más que imprimir la excepción
            //System.out.println(ex);
        } finally {
            try {
                parser.close();
            } catch (Exception ex) {
            }
            return listaCotizacionRespuesta;
        }
    }
	public static String marshallEmiString(AutosEmisionSeguro emision) {
			String soapRequest ="<soap:Envelope xmlns:soap=\"http://www.w3.org/2003/05/soap-envelope\" xmlns:tem=\"http://tempuri.org/\">"+
			   "<soap:Header/>"+
			   "<soap:Body>"+
			      "<tem:AutosEmisionSeguro>"+
			         "<!--Optional:-->"+
			         "<tem:usuario>"+emision.getUsuario()+"</tem:usuario>"+
			         "<!--Optional:-->"+
			         "<tem:clave>"+emision.getClave()+"</tem:clave>"+
			         "<tem:cotizacionID>"+emision.getCotizacionID()+"</tem:cotizacionID>"+
			         "<!--Optional:-->"+
			         "<tem:paterno>"+emision.getPaterno()+"</tem:paterno>"+
			         "<!--Optional:-->"+
			         "<tem:materno>"+emision.getMaterno()+"</tem:materno>"+
			         "<!--Optional:-->"+
			         "<tem:primerNombre>"+emision.getPrimerNombre()+"</tem:primerNombre>"+
			         "<!--Optional:-->"+
			         "<tem:segundoNombre>"+emision.getSegundoNombre()+"</tem:segundoNombre>"+
			         "<!--Optional:-->"+
			         "<tem:RFC>"+emision.getRFC()+"</tem:RFC>"+
			         "<!--Optional:-->"+
			         "<tem:Homoclave>"+emision.getHomoclave()+"</tem:Homoclave>"+
			         "<!--Optional:-->"+
			         "<tem:tipoDireccion>"+emision.getTipoDireccion()+"</tem:tipoDireccion>"+
			         "<!--Optional:-->"+
			         "<tem:estado>"+emision.getEstado()+"</tem:estado>"+
			         "<!--Optional:-->"+
			         "<tem:cp>"+emision.getCp()+"</tem:cp>"+
			         "<!--Optional:-->"+
			         "<tem:poblacion>"+emision.getPoblacion()+"</tem:poblacion>"+
			         "<!--Optional:-->"+
			         "<tem:colonia>"+emision.getColonia()+"</tem:colonia>"+
			         "<!--Optional:-->"+
			         "<tem:calle>"+emision.getCalle()+"</tem:calle>"+
			         "<!--Optional:-->"+
			         "<tem:noExt>"+emision.getNoExt()+"</tem:noExt>"+
			         "<!--Optional:-->"+
			         "<tem:noInt>"+emision.getNoInt()+"</tem:noInt>"+
			         "<!--Optional:-->"+
			         "<tem:telefono>"+emision.getTelefono()+"</tem:telefono>"+
			         "<!--Optional:-->"+
			         "<tem:genero>"+emision.getGenero()+"</tem:genero>"+
			         "<!--Optional:-->"+
			         "<tem:celular>"+emision.getCelular()+"</tem:celular>"+
			         "<!--Optional:-->"+
			         "<tem:eMail>"+emision.getEMail()+"</tem:eMail>"+
			         "<!--Optional:-->"+
			         "<tem:numeroMotor>"+emision.getNumeroMotor()+"</tem:numeroMotor>"+
			         "<!--Optional:-->"+
			         "<tem:numeroSerie>"+emision.getNumeroSerie()+"</tem:numeroSerie>"+
			         "<!--Optional:-->"+
			         "<tem:placas>"+emision.getPlacas()+"</tem:placas>"+
			         "<!--Optional:-->"+
			         "<tem:numeroSolicitud>"+emision.getNumeroSolicitud()+"</tem:numeroSolicitud>"+
			         "<tem:tipoPersona>"+emision.getTipoPersona()+"</tem:tipoPersona>"+
			         "<!--Optional:-->"+
			         "<tem:fechaNacimiento>"+emision.getFechaNacimiento()+"</tem:fechaNacimiento>"+
			         "<!--Optional:-->"+
			         "<tem:curp>"+emision.getCurp()+"</tem:curp>"+
			         "<tem:nacionalidad>"+emision.getNacionalidad()+"</tem:nacionalidad>"+
			         "<tem:PaisNacimiento>"+emision.getPaisNacimiento()+"</tem:PaisNacimiento>"+
			         "<tem:profesion>"+emision.getProfesion()+"</tem:profesion>"+
			         "<tem:giro>"+emision.getGiro()+"</tem:giro>"+
			         "<tem:ocupacion>"+emision.getOcupacion()+"</tem:ocupacion>"+
			         "<!--Optional:-->"+
			         "<tem:segundoeMail>"+emision.getSegundoeMail()+"</tem:segundoeMail>"+
			         "<tem:RegimenFiscal>"+emision.getRegimenFiscal()+"</tem:RegimenFiscal>"+
			         "<tem:RegimenCapital>"+emision.getRegimenCapital()+"</tem:RegimenCapital>"+
			         "<tem:TipoIdentificacion>"+emision.getTipoIdentificacion()+"</tem:TipoIdentificacion>"+
			         "<!--Optional:-->"+
			         "<tem:NumeroIdentificacion>"+emision.getNumeroIdentificacion()+"</tem:NumeroIdentificacion>"+
			         "<tem:TipoDomicilioExtranjero>"+emision.getTipoDomicilioExtrangero()+"</tem:TipoDomicilioExtranjero>"+
			         "<!--Optional:-->"+
			         "<tem:DomicilioExtranjero>"+emision.getDomicilioExtranjero()+"</tem:DomicilioExtranjero>"+
			         "<tem:TrabajoGobiernoAsegurado>"+emision.isTrabajoGobiernoAsegurado()+"</tem:TrabajoGobiernoAsegurado>"+
			         "<!--Optional:-->"+
			         "<tem:DescripcionCargoGobiernoAsegurado>"+emision.getDescripcionCargoGobiernoAsegurado()+"</tem:DescripcionCargoGobiernoAsegurado>"+
			         "<!--Optional:-->"+
			         "<tem:ActoObjetoSocial>"+emision.getActoObjetoSocial()+"</tem:ActoObjetoSocial>"+
			         "<!--Optional:-->"+
			         "<tem:apoderadoLegal>"+emision.getApoderadoLegal()+"</tem:apoderadoLegal>"+
			         "<!--Optional:-->"+
			         "<tem:apoderadoLegalRFC>"+emision.getApoderadoLegalRFC()+"</tem:apoderadoLegalRFC>"+
			         "<tem:nacionalidadAdministrador>"+emision.getNacionalidadAdministrador()+"</tem:nacionalidadAdministrador>"+
			         "<tem:PaisNacimientoAdministrador>"+emision.getPaisNacimientoAdministrador()+"</tem:PaisNacimientoAdministrador>"+
			         "<!--Optional:-->"+
			         "<tem:fechaNacimientoApoderado>"+emision.getFechaNacimientoApoderado()+"</tem:fechaNacimientoApoderado>"+
			         "<tem:tipoResidencia>"+emision.getTipoResidencia()+"</tem:tipoResidencia>"+
			         "<!--Optional:-->"+
			         "<tem:folioMercantil>"+emision.getFolioMercantil()+"</tem:folioMercantil>"+
			         "<!--Optional:-->"+
			         "<tem:RazonSocialCorta>"+emision.getRazonSocialCorta()+"</tem:RazonSocialCorta>"+
			         "<tem:UsoCFDI>"+emision.getUsoCFDI()+"</tem:UsoCFDI>"+
			      "</tem:AutosEmisionSeguro>"+
			   "</soap:Body>"+
			"</soap:Envelope>";
			
			System.out.println(soapRequest);
			return soapRequest;
		}
	public static AutosEmisionSeguroResponse convertirXMLtoSeguroResultEmi(String soapResponse )throws Exception {
        InputStream inputStream = new ByteArrayInputStream(soapResponse.getBytes(StandardCharsets.UTF_8));
        XMLStreamReader parser = null;
        int eventCode;
        String tag;

        AutosEmisionSeguroResponse emiteXMLResponse =new  AutosEmisionSeguroResponse();
        Poliza poliza =new Poliza();
        try {
//            parser = XMLInputFactory.newInstance().createXMLStreamReader(httpUrlConnection.getInputStream());
            parser = XMLInputFactory.newInstance().createXMLStreamReader(inputStream);
            while (parser.hasNext()) {
                eventCode = parser.next();
                if (eventCode == XMLStreamConstants.START_ELEMENT) {
                    tag = parser.getLocalName();
                    System.out.println("tag:" + tag);
                    if ("AutosEmisionSeguroResult".equals(tag)) {
                        System.out.println("Entro a resultado");
                        poliza = new Poliza();
                        
                    } else if ("ExceptionMessage".equals(tag)) {
                    	poliza.setExceptionMessage(new String(parser.getElementText()));
                        //System.out.println("Entro a numeroSolicitud:" + cotizacionRespuesta.getNumeroSolicitud());
                    } else if ("listaDocumentos".equals(tag)) {
                    	eventCode = parser.next();
                    	tag = parser.getLocalName();
                        System.out.println("tag:" + tag);
                    	 if ("string".equals(tag)) {
                    		 poliza.setListaDocumentos(new ArrayOfString());;
                         	String dato= new String(parser.getElementText());
                         	poliza.getListaDocumentos().getString().add(dato);	 
                    	 }
                    	
                        //System.out.println("Entro a CotizacionID:" +cotizacionRespuesta.getCotizacionID() );
                    } else if ("Documento".equals(tag)) {
                    	poliza.setDocumento(new String(parser.getElementText()));
                        //System.out.println("Entro a CompaniaID:" + cotizacionRespuesta.getCompaniaID());
                    }
                }
            }
            
            emiteXMLResponse.setAutosEmisionSeguroResult(poliza);
        System.out.println("TErmina parseo: " );
        } catch (Exception ex) {
            // Para este tutorial no hacemos nada más que imprimir la excepción
            System.out.println(ex);
        } finally {
            try {
                parser.close();
            } catch (Exception ex) {
            }
            return emiteXMLResponse;
        }
    }
}
