package finanmadrid.webservices.services;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.StringReader;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.List;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

import finanmadrid.comun.dominio.DataHard;
import finanmadrid.exceptions.ValidationException;



public class Call_WS_FinanMadrid_ {

	private final String wsdlWsemisiontw   = DataHard.ADDWS + "/"; //"http://ws.mapfretepeyac.com/wsemisiontw/emisiontw.asmx/";
	private final String wsdlDisimpws      = DataHard.ADDWS_IMPRE + "/";
	private final String wsdlFactura      =  DataHard.ADDWS_FACTURA + "";
	
	//descriptor = wsemisiontw o disimpws
	//service = ws_tw_acotiza,cls_polizageneral, etc. but in lowercase
	//inputs = Type of params list
	//outputs = Type of result from response
	//params = input parameters to feed service
	//values = values of parameters to feed service
	//method = Method to Call Service GET or POST
	
	/**
	 * 
	 */
	public org.w3c.dom.Document WS_AccessServices(String descriptor, String service,
		List<String> inputs, String outputs,
		List<String> params, List<String> values, 
		String method) throws Exception {
		org.w3c.dom.Document XMLDoc = null;
		StringBuffer sb = new StringBuffer("");
		try {
			if (!CheckProxyDisabled(false)){
				return XMLDoc;
			}
			sb.append(GetDescriptorsServices(descriptor, service));
			if (sb.length() <= 0){
				return XMLDoc;			
			}
			if (method.equals("GET")){
				sb.append(EncodeParams(inputs,params,values,method));
			}
			//System.out.println("URL"+sb.toString());
			URL url = new URL(sb.toString());
            URLConnection conn = url.openConnection();
            //To leave open connection
            conn.setDoOutput(true);
            //Request Message
            BufferedWriter out =
                new BufferedWriter(new OutputStreamWriter(conn.getOutputStream()));
            if (method.equals("POST")){
            	out.write(EncodeParams(inputs,params,values,method));
            }
            //out.write(EncodeParams(inputs,params,values,method));
            out.flush();
            out.close();
            //Response Message
            BufferedReader in =
                new BufferedReader(new InputStreamReader(conn.getInputStream(),"UTF-8"));
            StringBuffer responsebuf = new StringBuffer();
            String response;
            while ((response = in.readLine()) != null) {
            	responsebuf.append(response);
            
            }
            in.close();
            XMLDoc =
            	javax.xml.parsers.DocumentBuilderFactory.newInstance().newDocumentBuilder()
            	.parse(new org.xml.sax.InputSource(new StringReader(responsebuf.toString())));			
		} catch ( MalformedURLException ex ) {
			ex.printStackTrace(); 
			throw new ValidationException("msg.error.arg",ex.getMessage() +" webService "+descriptor  );
			} 
		   catch ( IOException ex ) {
			ex.printStackTrace();
			throw new ValidationException("msg.error.arg",ex.getMessage() +" webService "+descriptor );
		    }
	//	System.out.println("el valor es "+XMLDoc.getNodeValue());
	//	System.out.println("el xmls "+XMLDoc.getFirstChild().getNodeValue());
		return XMLDoc;
	}

	/**
	 * 
	 * @param descriptor
	 * @param service
	 * @return
	 */
	private String GetDescriptorsServices (String descriptor, String service) {
		StringBuffer sb = new StringBuffer("");
		try {
			if (descriptor.equals("wsemisiontw")) sb.append(wsdlWsemisiontw);
			else if (descriptor.equals("disimpws")) sb.append(wsdlDisimpws);
			else sb.append("");	
			if (descriptor.equals("RequestTransaction")){
				sb.append(wsdlFactura);
			}
			if (service.equals("ws_tw_acotiza")) sb.append("WS_TW_ACotiza");
			else if (service.equals("cls_polizageneral")) sb.append("CLS_PolizaGeneral");
			if (service.equals("RequestTransaction")){
				sb.append("/RequestTransaction");
			}
			
			else sb.append("");
		} catch (Exception e) {  }
		System.out.println(sb.toString());
		return sb.toString();
	}
	
	/**
	 * 
	 * @param inputs
	 * @param params
	 * @param values
	 * @param method
	 * @return
	 */
	private String EncodeParams(List<String> inputs, List<String> params, List<String> values, String method) {
		StringBuffer encodedbuffer = new StringBuffer("");
		try {
			int a = inputs.size();
			int b = params.size();
			int c = values.size();
			if ( a == b && b == c) {
				for (int i = 0; i < a; i++) {
					//String input = (String)inputs.get(i);
					String param = (String)params.get(i);
					String value = (String)values.get(i);
					if (i==0 && method.equals("GET")) encodedbuffer.append("?");
					encodedbuffer.append(param).append("=");
					encodedbuffer.append(URLEncoder.encode(value,"UTF-8"));
					encodedbuffer.append("&"); int j = i;
					if ((j+1) == a) encodedbuffer.append("\r\n");
				}
			}
		} catch ( IOException ex ) {  }
		System.out.println(encodedbuffer.toString());
        return encodedbuffer.toString();
	}

	/**
	 * 
	 * @param print
	 * @return
	 */
	
	private boolean CheckProxyDisabled(boolean print) {
		try {
			String p1 = System.getProperties().getProperty("proxySet") != null ? 
				System.getProperties().getProperty("proxySet") : "";
			String p2 = System.getProperties().getProperty("proxyHost") != null ? 
				System.getProperties().getProperty("proxyHost") : "";
			String p3 = System.getProperties().getProperty("proxyPort") != null ? 
				System.getProperties().getProperty("proxyPort") : "";
			String p4 = System.getProperties().getProperty("http.proxyHost") != null ? 
				System.getProperties().getProperty("http.proxyHost") : "";
			String p5 = System.getProperties().getProperty("http.proxyPort") != null ? 
				System.getProperties().getProperty("http.proxyPort") : "";
			if (p1.length() > 0 && p2.length() > 0 && p3.length() > 0 && p4.length() > 0 && p5.length() > 0 ) {
				print = true;
				if (print) {				
				}		
				return false;
			}						
		}
		catch (Exception e) {
			e.printStackTrace(); 
			}
		return true;
	}
	


	/**
	 * 
	 * @param docString
	 * @return
	 * @throws ParserConfigurationException
	 * @throws SAXException
	 * @throws IOException
	 */
	public static  org.w3c.dom.Document  convertDocument(String docString) throws ParserConfigurationException, SAXException, IOException{
	     DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setIgnoringElementContentWhitespace(true);        
        factory.setIgnoringComments(true);
       return  	javax.xml.parsers.DocumentBuilderFactory.newInstance().newDocumentBuilder()
        	.parse(new InputSource(new StringReader(docString)));					
		}

}
