package org.fmm.sc.test;

import java.util.ArrayList;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.sc.ServerClientException;
import org.fmm.sc.ws.WebServiceSClient;
import org.junit.Test;
import org.springframework.test.AbstractDependencyInjectionSpringContextTests;

import finanmadrid.beans.activacion.EmisionDatosBean;
import finanmadrid.dominio.serverClients.ws.ServerClientLocator;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.ProveedorServicio;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.Servicios;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.TipoServicio;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.WSActions;
import finanmadrid.dominio.serverClients.ws.schema.murguia.AutosEmisionSeguro;
import finanmadrid.dominio.serverClients.ws.schema.murguia.AutosEmisionSeguroResponse;
/**
 * 
 * @author AMARROQUIN
 *
 */
public class SegurosLorantmsTest extends AbstractDependencyInjectionSpringContextTests {

	private static Log log = LogFactory.getLog(SegurosLorantmsTest.class);
	
	
	private ServerClientLocator serverClientLocator = (ServerClientLocator) getApplicationContext().getBean("serverClientLocator");
	
	
	@Test
	public void testObjectJaxB() throws ServerClientException {
		try {

			AutosEmisionSeguro emite = new AutosEmisionSeguro();
			emite.setCalle("CANOA");
			emite.setCelular("5555555555");
			emite.setColonia("TIZAPAN");
			emite.setClave("ciseguros01");
			
			emite.setCotizacionID(175386);
			emite.setNumeroSerie("PIRIA499999910000");
					
			emite.setCp("01090");
			emite.setEMail("dhernandez@finanmadrid.com.mx");
			emite.setEstado("MEXICO");
			emite.setGenero("M");
			
			emite.setHomoclave(" ");
			
			emite.setMaterno("MARTINEZ");
			emite.setNoExt("521");
			emite.setNoInt("701"/*numeroInterior*/);
			emite.setNumeroMotor("HECHO EN CHINA");
			emite.setPaterno("PEREZ");
			emite.setPlacas("NA");
			emite.setPoblacion("MEXICO");
			emite.setPrimerNombre("MARCOS");
			emite.setRFC("PEMM750426");
			
			emite.setSegundoNombre(" ");
			
			emite.setTelefono("5555555555");
			emite.setTipoDireccion("Envio");
			emite.setUsuario("CISE00001");
			emite.setNumeroSolicitud("100");
			WebServiceSClient webServiceClient = (WebServiceSClient) serverClientLocator.getService( Servicios.SEGUROS, TipoServicio.WEB_SERVICE, ProveedorServicio.MURGUIA);
			AutosEmisionSeguroResponse emiteXMLResponse = (AutosEmisionSeguroResponse) webServiceClient.invocarServicio(WSActions.MURGUIA_EMISION_SEGURO.getSoapAction(), emite, AutosEmisionSeguroResponse.class);
			
			String poliza = emiteXMLResponse.getAutosEmisionSeguroResult().getDocumento();
			
			ArrayList<String> listaUrl = (ArrayList<String>)emiteXMLResponse.getAutosEmisionSeguroResult().getListaDocumentos().getString();
				
			EmisionDatosBean bean = new EmisionDatosBean();
			bean.setPolizaAuto(poliza);
			for (String string : listaUrl) {
				bean.setUrlPolizaAuto(string);
			}
			
			
			
			  String polizaAuto = "";
			    String urlPolizaAuto = "";
			    
			    EmisionDatosBean emisionDatosBean = new EmisionDatosBean();

//				CatParametros catPath = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.PATH_KEY_STORE);
//				CatParametros catPropiedades = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.PROPIEDADES_KEY_STORE);
//				if("ACTIVO".equals(catPropiedades.getValor())){
//					System.setProperty("javax.net.ssl.trustStore",catPath.getValor());
//					System.setProperty("javax.net.ssl.trustStorePassword","finankeystore");
//				}
				
//			AutosConsultaPoliza reimpresion = new AutosConsultaPoliza();
//			reimpresion.setPClave("ciseguros01");
//			reimpresion.setPNumeroPoliza("2660502099");
//			reimpresion.setPUsuario("CISE00001");
//				
//			WebServiceSClient webServiceClient = (WebServiceSClient) serverClientLocator.getService( Servicios.SEGUROS, TipoServicio.WEB_SERVICE, ProveedorServicio.MURGUIA);
//			AutosConsultaPolizaResponse consultaResponse = (AutosConsultaPolizaResponse) webServiceClient.invocarServicio(WSActions.MURGUIA_CONSULTA_POLIZA.getSoapAction(), reimpresion, AutosConsultaPolizaResponse.class);
//			Document doc = webServiceClient.invocarServicio(WSActions.MURGUIA_COTIZA_SEGURO.getSoapAction(), cotiza);

			

			log.info("fin....");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
//	@Ignore
//	public void testXmlPlano() throws ServerClientException {		
//		log.info("Testing WS String param...");
//		lorantmsWSClient.cotizacion(xmlEntrada_soap12());
//	}
	
	
//	public void testEstresXmlPlano() throws ServerClientException {		
//		log.info("Testing WS String param...");
//		int count = 0;
//		int fail = 0;
//		CotizaXMLResponse cotizaXMLResponse;
//		while(count <= 0) {
//			try {
//				
//				cotizaXMLResponse = lorantmsWSClient.cotizacion(xmlEntrada_soap12());
////				cotizaXMLResponse = lorantmsWSClient.cotizacion(xmlEntrada_soap12_2());
////				cotizaXMLResponse.getCotizaXMLResult();
////				count++;
////				cotizaXMLResponse = lorantmsWSClient.cotizacion(xmlEntrada_soap12_3());
////				count++;
//			} catch (Exception e) {
//				fail++;
//				log.error(e);
//			} finally {
//				count++;
//			}
//		}
//		
//		log.info("Numero de Cotizaciones: "+count);
//		log.info("Fallas: "+ fail);
//		
//	}
	
		
	
	private String xmlEntrada_soap12(){
		
		StringBuilder stringXml = new StringBuilder(); 
//		stringXml.append("<?xml version='1.0' encoding='UTF-8'?>");	
//		stringXml.append("<ns1:Cotiza_XML xmlns:ns1=\"http://tempuri.org/lmscover_serv1/Service1\">");
//			stringXml.append("<ns1:cotizar>");
				stringXml.append("<COTIZACION><USUARIO>ADMINFIN</USUARIO><PASSWORD>ADMINFIN</PASSWORD><ID_PAQUETE>0</ID_PAQUETE><ID_ESTADO>11</ID_ESTADO><ID_NUEVAS>1</ID_NUEVAS><ID_EMPLEADO>1</ID_EMPLEADO><ID_OPERACION>1</ID_OPERACION><ID_PLAZO>12</ID_PLAZO><ID_TIPO_UNIDAD>1</ID_TIPO_UNIDAD><ID_USO>1</ID_USO><ID_DESCRIPCION>0</ID_DESCRIPCION><MODELO>2016</MODELO><NUMERO_AGENCIA>15559</NUMERO_AGENCIA><ID_ASEGURADORA>0</ID_ASEGURADORA><ID_FORMA_PAGO>1</ID_FORMA_PAGO><SUMA_ASEGURADA>350000.0</SUMA_ASEGURADA><SUMA_ACCESORIO>0</SUMA_ACCESORIO><SUMA_EQUIPO_ESPECIAL>0</SUMA_EQUIPO_ESPECIAL><ID_TIPO_IVA>2</ID_TIPO_IVA><ID_CLIENTE>465</ID_CLIENTE><PRIMA_TOTAL>0.0</PRIMA_TOTAL><NUMERO_CREDITO />82855<SALDO_INSOLUTO>180582.5</SALDO_INSOLUTO><ID_PLAZO_FINANCIADO>0</ID_PLAZO_FINANCIADO><CODIGO_POSTAL>54870</CODIGO_POSTAL><IDENTIFICADOR_CLIENTE>10373</IDENTIFICADOR_CLIENTE><ID_PLAZO_VIDA>60</ID_PLAZO_VIDA></COTIZACION>");
//			stringXml.append("</ns1:cotizar>");
//		stringXml.append("</ns1:Cotiza_XML>");
		return stringXml.toString();
	}
	
	private String xmlEntrada_soap12_2(){
		
		StringBuilder stringXml = new StringBuilder(); 
		stringXml.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
		stringXml.append("<Cotiza_XML xmlns=\"http://tempuri.org/lmscover_serv1/Service1\">");
			stringXml.append(" <COTIZACION><USUARIO>ADMINFIN</USUARIO> ");
				stringXml.append(" <PASSWORD>ADMINFIN</PASSWORD> ");
				stringXml.append(" <ID_PAQUETE>0</ID_PAQUETE> ");
				stringXml.append(" <ID_ESTADO>15</ID_ESTADO> ");
				stringXml.append(" <ID_NUEVAS>1</ID_NUEVAS> ");
				stringXml.append(" <ID_EMPLEADO>1</ID_EMPLEADO> ");
				stringXml.append(" <ID_OPERACION>1</ID_OPERACION> ");
				stringXml.append(" <ID_PLAZO>12</ID_PLAZO> ");
				stringXml.append(" <ID_TIPO_UNIDAD>1</ID_TIPO_UNIDAD> ");
				stringXml.append(" <ID_USO>1</ID_USO> ");
				stringXml.append(" <ID_DESCRIPCION>0</ID_DESCRIPCION> ");
				stringXml.append(" <MODELO>2016</MODELO> ");
				stringXml.append(" <NUMERO_AGENCIA>15559</NUMERO_AGENCIA> ");
				stringXml.append(" <ID_ASEGURADORA>0</ID_ASEGURADORA> ");
				stringXml.append(" <ID_FORMA_PAGO>1</ID_FORMA_PAGO> ");
				stringXml.append(" <SUMA_ASEGURADA>137500.0</SUMA_ASEGURADA> ");
				stringXml.append(" <SUMA_ACCESORIO>0</SUMA_ACCESORIO> ");
				stringXml.append(" <SUMA_EQUIPO_ESPECIAL>0</SUMA_EQUIPO_ESPECIAL> ");
				stringXml.append(" <ID_TIPO_IVA>2</ID_TIPO_IVA> ");
				stringXml.append(" <ID_CLIENTE>465</ID_CLIENTE> ");
				stringXml.append(" <PRIMA_TOTAL>0.0</PRIMA_TOTAL> ");
				stringXml.append(" <NUMERO_CREDITO /> <SALDO_INSOLUTO>113828.0</SALDO_INSOLUTO> ");
				stringXml.append(" <ID_PLAZO_FINANCIADO>0</ID_PLAZO_FINANCIADO> ");
				stringXml.append(" <CODIGO_POSTAL>44100</CODIGO_POSTAL> ");
				stringXml.append(" <IDENTIFICADOR_CLIENTE>5387</IDENTIFICADOR_CLIENTE><ID_PLAZO_VIDA>48</ID_PLAZO_VIDA> ");
			stringXml.append(" </COTIZACION> ");
		stringXml.append("</Cotiza_XML>");
		return stringXml.toString();
	}
	
	
private String xmlEntrada_soap12_3(){
		
		StringBuilder stringXml = new StringBuilder(); 
			
		stringXml.append("<Cotiza_XML xmlns=\"http://tempuri.org/lmscover_serv1/Service1\">");
			stringXml.append(" <COTIZACION><USUARIO>ADMINFIN</USUARIO> ");
				stringXml.append(" <PASSWORD>ADMINFIN</PASSWORD> ");
				stringXml.append(" <ID_PAQUETE>0</ID_PAQUETE> ");
				stringXml.append(" <ID_ESTADO>9</ID_ESTADO> ");
				stringXml.append(" <ID_NUEVAS>1</ID_NUEVAS> ");
				stringXml.append(" <ID_EMPLEADO>1</ID_EMPLEADO> ");
				stringXml.append(" <ID_OPERACION>1</ID_OPERACION> ");
				stringXml.append(" <ID_PLAZO>60</ID_PLAZO> ");
				stringXml.append(" <ID_TIPO_UNIDAD>1</ID_TIPO_UNIDAD> ");
				stringXml.append(" <ID_USO>1</ID_USO> ");
				stringXml.append(" <ID_DESCRIPCION>0</ID_DESCRIPCION> ");
				stringXml.append(" <MODELO>2016</MODELO> ");
				stringXml.append(" <NUMERO_AGENCIA>15559</NUMERO_AGENCIA> ");
				stringXml.append(" <ID_ASEGURADORA>0</ID_ASEGURADORA> ");
				stringXml.append(" <ID_FORMA_PAGO>1</ID_FORMA_PAGO> ");
				stringXml.append(" <SUMA_ASEGURADA>428900.0</SUMA_ASEGURADA> ");
				stringXml.append(" <SUMA_ACCESORIO>0</SUMA_ACCESORIO> ");
				stringXml.append(" <SUMA_EQUIPO_ESPECIAL>0</SUMA_EQUIPO_ESPECIAL> ");
				stringXml.append(" <ID_TIPO_IVA>2</ID_TIPO_IVA> ");
				stringXml.append(" <ID_CLIENTE>465</ID_CLIENTE> ");
				stringXml.append(" <PRIMA_TOTAL>0.0</PRIMA_TOTAL> ");
				stringXml.append(" <NUMERO_CREDITO /> <SALDO_INSOLUTO>355060.58</SALDO_INSOLUTO> ");
				stringXml.append(" <ID_PLAZO_FINANCIADO>0</ID_PLAZO_FINANCIADO> ");
				stringXml.append(" <CODIGO_POSTAL>01209</CODIGO_POSTAL> ");
				stringXml.append(" <IDENTIFICADOR_CLIENTE>11090</IDENTIFICADOR_CLIENTE><ID_PLAZO_VIDA>60</ID_PLAZO_VIDA> ");
			stringXml.append(" </COTIZACION> ");
		stringXml.append("</Cotiza_XML>");
		return stringXml.toString();
	}
	
	
	
	
	@Override
	protected String[] getConfigLocations() {
		return new String[] { "/applicationContext-ws.xml","/applicationContext-db.xml" };
	}
}
