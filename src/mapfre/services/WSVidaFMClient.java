
package mapfre.services;

import java.net.MalformedURLException;
import java.util.Collection;
import java.util.HashMap;

import javax.xml.namespace.QName;

import org.apache.xerces.dom.ElementNSImpl;
import org.codehaus.xfire.XFireRuntimeException;
import org.codehaus.xfire.aegis.AegisBindingProvider;
import org.codehaus.xfire.annotations.AnnotationServiceFactory;
import org.codehaus.xfire.annotations.jsr181.Jsr181WebAnnotations;
import org.codehaus.xfire.client.XFireProxyFactory;
import org.codehaus.xfire.jaxb2.JaxbTypeRegistry;
import org.codehaus.xfire.service.Endpoint;
import org.codehaus.xfire.service.Service;
import org.codehaus.xfire.soap.AbstractSoapBinding;
import org.codehaus.xfire.transport.TransportManager;
import org.tempuri.wslistasvalortw.wsvidafm.WMEmisionVidaTW;
import org.tempuri.wslistasvalortw.wsvidafm.WMEmisionVidaTWResponse;

import finanmadrid.comun.dominio.DataHard;
import finanmadrid.comun.dominio.servicios.ParserXml;
import finanmadrid.dominio.servicios.CotizacionSeguroVidaVO;

public class WSVidaFMClient {

    private static XFireProxyFactory proxyFactory = new XFireProxyFactory();
    private HashMap endpoints = new HashMap();
    private Service service1;

    public WSVidaFMClient() {
        create1();
        Endpoint WSVidaFMSoapLocalEndpointEP = service1 .addEndpoint(new QName("http://tempuri.org/WsListasValorTW/WSVidaFM", "WSVidaFMSoapLocalEndpoint"), new QName("http://tempuri.org/WsListasValorTW/WSVidaFM", "WSVidaFMSoapLocalBinding"), "xfire.local://WSVidaFM");
        endpoints.put(new QName("http://tempuri.org/WsListasValorTW/WSVidaFM", "WSVidaFMSoapLocalEndpoint"), WSVidaFMSoapLocalEndpointEP);
        Endpoint WSVidaFMSoapEP = service1 .addEndpoint(new QName("http://tempuri.org/WsListasValorTW/WSVidaFM", "WSVidaFMSoap"), new QName("http://tempuri.org/WsListasValorTW/WSVidaFM", "WSVidaFMSoap"), DataHard.ADDWS_SEG_VIDA);
        endpoints.put(new QName("http://tempuri.org/WsListasValorTW/WSVidaFM", "WSVidaFMSoap"), WSVidaFMSoapEP);
    }

    public Object getEndpoint(Endpoint endpoint) {
        try {
            return proxyFactory.create((endpoint).getBinding(), (endpoint).getUrl());
        } catch (MalformedURLException e) {
            throw new XFireRuntimeException("Invalid URL", e);
        }
    }

    public Object getEndpoint(QName name) {
        Endpoint endpoint = ((Endpoint) endpoints.get((name)));
        if ((endpoint) == null) {
            throw new IllegalStateException("No such endpoint!");
        }
        return getEndpoint((endpoint));
    }

    public Collection getEndpoints() {
        return endpoints.values();
    }

    private void create1() {
        TransportManager tm = (org.codehaus.xfire.XFireFactory.newInstance().getXFire().getTransportManager());
        HashMap props = new HashMap();
        props.put("annotations.allow.interface", true);
        AnnotationServiceFactory asf = new AnnotationServiceFactory(new Jsr181WebAnnotations(), tm, new AegisBindingProvider(new JaxbTypeRegistry()));
        asf.setBindingCreationEnabled(false);
        service1 = asf.create((mapfre.services.WSVidaFMSoap.class), props);
        {
            AbstractSoapBinding soapBinding = asf.createSoap11Binding(service1, new QName("http://tempuri.org/WsListasValorTW/WSVidaFM", "WSVidaFMSoap"), "http://schemas.xmlsoap.org/soap/http");
        }
        {
            AbstractSoapBinding soapBinding = asf.createSoap11Binding(service1, new QName("http://tempuri.org/WsListasValorTW/WSVidaFM", "WSVidaFMSoapLocalBinding"), "urn:xfire:transport:local");
        }
    }

    public WSVidaFMSoap getWSVidaFMSoapLocalEndpoint() {
        return ((WSVidaFMSoap)(this).getEndpoint(new QName("http://tempuri.org/WsListasValorTW/WSVidaFM", "WSVidaFMSoapLocalEndpoint")));
    }

    public WSVidaFMSoap getWSVidaFMSoapLocalEndpoint(String url) {
        WSVidaFMSoap var = getWSVidaFMSoapLocalEndpoint();
        org.codehaus.xfire.client.Client.getInstance(var).setUrl(url);
        return var;
    }

    public WSVidaFMSoap getWSVidaFMSoap() {
        return ((WSVidaFMSoap)(this).getEndpoint(new QName("http://tempuri.org/WsListasValorTW/WSVidaFM", "WSVidaFMSoap")));
    }

    public WSVidaFMSoap getWSVidaFMSoap(String url) {
        WSVidaFMSoap var = getWSVidaFMSoap();
        org.codehaus.xfire.client.Client.getInstance(var).setUrl(url);
        return var;
    }

    public static void main(String[] args) {
        
        /*WSVidaFMClient client = new WSVidaFMClient();        	
        WSVidaFMSoap service = client.getWSVidaFMSoap();        		       
        WMCotizacionVidaTW cotiza=new WMCotizacionVidaTW();
        cotiza.setXml("<xml><data><emision><DATOS_POLIZA COD_RAMO='109' COD_AGT='3315' COD_CUADRO_COM='80' NUM_CONTRATO='' FEC_EFEC_POLIZA='23/09/2009' FEC_VCTO_POLIZA='23/09/2010' COD_DOCUM='ROPJ820701ABG' TIP_GESTOR='AG' COD_FRACC_PAGO='1' TIP_DURACION='2' MCA_PRORRATA='N'  /><DATOS_VARIABLES NUM_RIESGO='0' TIP_NIVEL='1'><CAMPO COD_CAMPO='COD_ENVIO' VAL_CAMPO='1' /><CAMPO COD_CAMPO='COD_MODALIDAD' VAL_CAMPO='10010' /><CAMPO COD_CAMPO='COD_ZONA' VAL_CAMPO='99' /><CAMPO COD_CAMPO='COD_RIESGO' VAL_CAMPO='0' /><CAMPO COD_CAMPO='TIP_RIESGO' VAL_CAMPO='0' /><CAMPO COD_CAMPO='VAL_DURACION_SEGURO' VAL_CAMPO='1' /><CAMPO COD_CAMPO='TIP_DEDUCIBLE' VAL_CAMPO='2' /><CAMPO COD_CAMPO='TIP_COMISION' VAL_CAMPO='1' />"+
        		"<CAMPO COD_CAMPO='VAL_FOLIO_SOLICITUD' VAL_CAMPO='79988244999' /><CAMPO COD_CAMPO='MCA_BENEFMEN' VAL_CAMPO='N' /><CAMPO COD_CAMPO='MCA_EMPLEADO' VAL_CAMPO='N' /></DATOS_VARIABLES><DATOS_VARIABLES NUM_RIESGO='1' TIP_NIVEL='2'><CAMPO COD_CAMPO='FEC_NACIMIENTO' VAL_CAMPO='01/07/1982' /><CAMPO COD_CAMPO='MCA_SEXO' VAL_CAMPO='0' /><CAMPO COD_CAMPO='MCA_FUMAR' VAL_CAMPO='0' /></DATOS_VARIABLES><DATOS_VARIABLES NUM_RIESGO='1' TIP_NIVEL='3'><CAMPO COD_CAMPO='DTO_FUMAR' VAL_CAMPO='0' /><CAMPO COD_CAMPO='DTO_SEXO' VAL_CAMPO='0' /><CAMPO COD_CAMPO='DTO_AGENTE_DIR' VAL_CAMPO='0' /></DATOS_VARIABLES><COBERTURAS><COBERTURA COD_COB='1000' SUM_ASEG='350000' /><COBERTURA COD_COB='1002' SUM_ASEG='350000' /></COBERTURAS><DATOS_CONTRATANTE COD_DOCUM='ROPJ820701ABG' NOM_TERCERO='MAPFRE TEPEYAC' APE1_TERCERO='MAPFRE TEPEYAC' APE2_TERCERO='MAPFRE TEPEYAC' NOM_DOMICILIO1='ARTICO' NOM_DOMICILIO2='129' NOM_DOMICILIO3='ATLANTA' COD_POSTAL='54740' COD_ESTADO='9' COD_PROV='9001' COD_PAIS='MEX' TLF_NUMERO='58711248' FEC_NACIMIENTO='01/07/1982' MCA_SEXO='0' COD_EST_CIVIL='S' COD_NACIONALIDAD='MEX' MCA_FISICO='S' EMAIL='hec@mail.com' TIP_BENEF='2' COD_PROFESION='32' COD_OCUPACION='4' OBS_ASEGURADO='1.75,60,25' /><BENEFICIARIOS><BENEFICIARIO MCA_FISICO='N' NOM_TERCERO='FINANMADRID' APE1_TERCERO='NULL' APE2_TERCERO='NULL' COD_OCUPACION='3' PCT_PARTICIPACION='100' TIP_BENEF='6' NUM_SECU='1' /><BENEFICIARIO MCA_FISICO='S' NOM_TERCERO='ALICIA' APE1_TERCERO='BARAJAS' APE2_TERCERO='CERVANTES' COD_OCUPACION='21' PCT_PARTICIPACION='100' TIP_BENEF='15' NUM_SECU='1' /></BENEFICIARIOS></emision></data></xml>");
        WMCotizacionVidaTWResponse wsAcot = service.wM_CotizacionVidaTW(cotiza);
		ParserXml par = new ParserXml();
		
	//	<xml><data><emision><DATOS_POLIZA COD_RAMO='109' COD_AGT='3315' COD_CUADRO_COM='80' NUM_CONTRATO='' FEC_EFEC_POLIZA='23/09/2009' FEC_VCTO_POLIZA='23/09/2010' COD_DOCUM='ROPJ820701ABG' TIP_GESTOR='AG' COD_FRACC_PAGO='1' TIP_DURACION='2' MCA_PRORRATA='N'  /><DATOS_VARIABLES NUM_RIESGO='0' TIP_NIVEL='1'><CAMPO COD_CAMPO='COD_ENVIO' VAL_CAMPO='1' /><CAMPO COD_CAMPO='COD_MODALIDAD' VAL_CAMPO='10010' /><CAMPO COD_CAMPO='COD_ZONA' VAL_CAMPO='99' /><CAMPO COD_CAMPO='COD_RIESGO' VAL_CAMPO='0' /><CAMPO COD_CAMPO='TIP_RIESGO' VAL_CAMPO='0' /><CAMPO COD_CAMPO='VAL_DURACION_SEGURO' VAL_CAMPO='1' /><CAMPO COD_CAMPO='TIP_DEDUCIBLE' VAL_CAMPO='2' /><CAMPO COD_CAMPO='TIP_COMISION' VAL_CAMPO='1' /><CAMPO COD_CAMPO='VAL_FOLIO_SOLICITUD' VAL_CAMPO='00707005008' /><CAMPO COD_CAMPO='MCA_BENEFMEN' VAL_CAMPO='N' /><CAMPO COD_CAMPO='MCA_EMPLEADO' VAL_CAMPO='N' /></DATOS_VARIABLES><DATOS_VARIABLES NUM_RIESGO='1' TIP_NIVEL='2'><CAMPO COD_CAMPO='FEC_NACIMIENTO' VAL_CAMPO='01/07/1982' /><CAMPO COD_CAMPO='MCA_SEXO' VAL_CAMPO='0' /><CAMPO COD_CAMPO='MCA_FUMAR' VAL_CAMPO='0' /></DATOS_VARIABLES><DATOS_VARIABLES NUM_RIESGO='1' TIP_NIVEL='3'><CAMPO COD_CAMPO='DTO_FUMAR' VAL_CAMPO='0' /><CAMPO COD_CAMPO='DTO_SEXO' VAL_CAMPO='0' /><CAMPO COD_CAMPO='DTO_AGENTE_DIR' VAL_CAMPO='0' /></DATOS_VARIABLES><COBERTURAS><COBERTURA COD_COB='1000' SUM_ASEG='350000' /><COBERTURA COD_COB='1002' SUM_ASEG='350000' /></COBERTURAS><DATOS_CONTRATANTE COD_DOCUM='ROPJ820701ABG' NOM_TERCERO='MAPFRE TEPEYAC' APE1_TERCERO='MAPFRE TEPEYAC' APE2_TERCERO='MAPFRE TEPEYAC' NOM_DOMICILIO1='ARTICO' NOM_DOMICILIO2='129' NOM_DOMICILIO3='ATLANTA' COD_POSTAL='54740' COD_ESTADO='9' COD_PROV='9001' COD_PAIS='MEX' TLF_NUMERO='58711248' FEC_NACIMIENTO='01/07/1982' MCA_SEXO='0' COD_EST_CIVIL='S' COD_NACIONALIDAD='MEX' MCA_FISICO='S' EMAIL='hec@mail.com' TIP_BENEF='2' COD_PROFESION='32' COD_OCUPACION='4' OBS_ASEGURADO='1.75,60,25' /><BENEFICIARIOS><BENEFICIARIO MCA_FISICO='N' NOM_TERCERO='FINANMADRID' APE1_TERCERO='NULL' APE2_TERCERO='NULL' COD_OCUPACION='3' PCT_PARTICIPACION='100' TIP_BENEF='6' NUM_SECU='1' /><BENEFICIARIO MCA_FISICO='S' NOM_TERCERO='ALICIA' APE1_TERCERO='BARAJAS' APE2_TERCERO='CERVANTES' COD_OCUPACION='21' PCT_PARTICIPACION='100' TIP_BENEF='15' NUM_SECU='1' /></BENEFICIARIOS></emision></data></xml>
		if (wsAcot.getWMCotizacionVidaTWResult().getContent().size() > 0) 
		{
			ElementNSImpl elem = (ElementNSImpl) wsAcot.getWMCotizacionVidaTWResult().getContent().get(0);
			//cataloga(par.print(elem));
			par.readList(elem, "PRIMA_TOTAL");
		}
		System.out.println("test client completed "+par.getValue());
        		System.exit(0);
    	*/
    	/*WSVidaFMClient client1 = new WSVidaFMClient();        	
        WSVidaFMSoap service1 = client1.getWSVidaFMSoap();        		       
        WMEmisionVidaTW emision1=new WMEmisionVidaTW();*/
    	WSVidaFMClient client1 = new WSVidaFMClient();        	
        WSVidaFMSoap service1 = client1.getWSVidaFMSoap();        		       
        WMEmisionVidaTW emision1=new WMEmisionVidaTW();
        CotizacionSeguroVidaVO cotizador=new CotizacionSeguroVidaVO();
        //llama a el llenado del metodo 
        //
//        String xml=generateXMLCotizaSegVida(contrato);//"<xml><data><emision><DATOS_POLIZA COD_RAMO='109' COD_AGT='3315' COD_CUADRO_COM='80' NUM_CONTRATO='' FEC_EFEC_POLIZA='23/09/2009' FEC_VCTO_POLIZA='23/09/2010' COD_DOCUM='ROPJ820701ABG' TIP_GESTOR='AG' COD_FRACC_PAGO='1' TIP_DURACION='2' MCA_PRORRATA='N'  /><DATOS_VARIABLES NUM_RIESGO='0' TIP_NIVEL='1'><CAMPO COD_CAMPO='COD_ENVIO' VAL_CAMPO='1' /><CAMPO COD_CAMPO='COD_MODALIDAD' VAL_CAMPO='10010' /><CAMPO COD_CAMPO='COD_ZONA' VAL_CAMPO='99' /><CAMPO COD_CAMPO='COD_RIESGO' VAL_CAMPO='0' /><CAMPO COD_CAMPO='TIP_RIESGO' VAL_CAMPO='0' /><CAMPO COD_CAMPO='VAL_DURACION_SEGURO' VAL_CAMPO='1' /><CAMPO COD_CAMPO='TIP_DEDUCIBLE' VAL_CAMPO='2' /><CAMPO COD_CAMPO='TIP_COMISION' VAL_CAMPO='1' /><CAMPO COD_CAMPO='VAL_FOLIO_SOLICITUD' VAL_CAMPO='00708206999' /><CAMPO COD_CAMPO='MCA_BENEFMEN' VAL_CAMPO='N' /><CAMPO COD_CAMPO='MCA_EMPLEADO' VAL_CAMPO='N' /></DATOS_VARIABLES><DATOS_VARIABLES NUM_RIESGO='1' TIP_NIVEL='2'><CAMPO COD_CAMPO='FEC_NACIMIENTO' VAL_CAMPO='01/07/1982' /><CAMPO COD_CAMPO='MCA_SEXO' VAL_CAMPO='0' /><CAMPO COD_CAMPO='MCA_FUMAR' VAL_CAMPO='0' /></DATOS_VARIABLES><DATOS_VARIABLES NUM_RIESGO='1' TIP_NIVEL='3'><CAMPO COD_CAMPO='DTO_FUMAR' VAL_CAMPO='0' /><CAMPO COD_CAMPO='DTO_SEXO' VAL_CAMPO='0' /><CAMPO COD_CAMPO='DTO_AGENTE_DIR' VAL_CAMPO='0' /></DATOS_VARIABLES><COBERTURAS><COBERTURA COD_COB='1000' SUM_ASEG='350000' /><COBERTURA COD_COB='1002' SUM_ASEG='350000' /></COBERTURAS><DATOS_CONTRATANTE COD_DOCUM='ROPJ820701ABG' NOM_TERCERO='MAPFRE TEPEYAC' APE1_TERCERO='MAPFRE TEPEYAC' APE2_TERCERO='MAPFRE TEPEYAC' NOM_DOMICILIO1='ARTICO' NOM_DOMICILIO2='129' NOM_DOMICILIO3='ATLANTA' COD_POSTAL='54740' COD_ESTADO='9' COD_PROV='9001' COD_PAIS='MEX' TLF_NUMERO='58711248' FEC_NACIMIENTO='01/07/1982' MCA_SEXO='0' COD_EST_CIVIL='S' COD_NACIONALIDAD='MEX' MCA_FISICO='S' EMAIL='hec@mail.com' TIP_BENEF='2' COD_PROFESION='32' COD_OCUPACION='4' OBS_ASEGURADO='1.75,60,25' /><BENEFICIARIOS><BENEFICIARIO MCA_FISICO='N' NOM_TERCERO='FINANMADRID' APE1_TERCERO='NULL' APE2_TERCERO='NULL' COD_OCUPACION='3' PCT_PARTICIPACION='100' TIP_BENEF='6' NUM_SECU='1' /><BENEFICIARIO MCA_FISICO='S' NOM_TERCERO='ALICIA' APE1_TERCERO='BARAJAS' APE2_TERCERO='CERVANTES' COD_OCUPACION='21' PCT_PARTICIPACION='100' TIP_BENEF='15' NUM_SECU='1' /></BENEFICIARIOS></emision></data></xml>";
        String xml="<xml><data><emision><DATOS_POLIZA COD_RAMO='109' COD_AGT='3315' COD_CUADRO_COM='80' NUM_CONTRATO='' FEC_EFEC_POLIZA='23/09/2009' FEC_VCTO_POLIZA='23/09/2010' COD_DOCUM='ROPJ820701ABG' TIP_GESTOR='AG' COD_FRACC_PAGO='1' TIP_DURACION='2' MCA_PRORRATA='N'  /><DATOS_VARIABLES NUM_RIESGO='0' TIP_NIVEL='1'><CAMPO COD_CAMPO='COD_ENVIO' VAL_CAMPO='1' /><CAMPO COD_CAMPO='COD_MODALIDAD' VAL_CAMPO='10010' /><CAMPO COD_CAMPO='COD_ZONA' VAL_CAMPO='99' /><CAMPO COD_CAMPO='COD_RIESGO' VAL_CAMPO='0' /><CAMPO COD_CAMPO='TIP_RIESGO' VAL_CAMPO='0' /><CAMPO COD_CAMPO='VAL_DURACION_SEGURO' VAL_CAMPO='1' /><CAMPO COD_CAMPO='TIP_DEDUCIBLE' VAL_CAMPO='2' /><CAMPO COD_CAMPO='TIP_COMISION' VAL_CAMPO='1' />"+
        "<CAMPO COD_CAMPO='VAL_FOLIO_SOLICITUD' VAL_CAMPO='00707005011' /><CAMPO COD_CAMPO='MCA_BENEFMEN' VAL_CAMPO='N' /><CAMPO COD_CAMPO='MCA_EMPLEADO' VAL_CAMPO='N' /></DATOS_VARIABLES><DATOS_VARIABLES NUM_RIESGO='1' TIP_NIVEL='2'><CAMPO COD_CAMPO='FEC_NACIMIENTO' VAL_CAMPO='01/07/1982' /><CAMPO COD_CAMPO='MCA_SEXO' VAL_CAMPO='0' /><CAMPO COD_CAMPO='MCA_FUMAR' VAL_CAMPO='0' /></DATOS_VARIABLES><DATOS_VARIABLES NUM_RIESGO='1' TIP_NIVEL='3'><CAMPO COD_CAMPO='DTO_FUMAR' VAL_CAMPO='0' /><CAMPO COD_CAMPO='DTO_SEXO' VAL_CAMPO='0' /><CAMPO COD_CAMPO='DTO_AGENTE_DIR' VAL_CAMPO='0' /></DATOS_VARIABLES><COBERTURAS><COBERTURA COD_COB='1000' SUM_ASEG='350000' /><COBERTURA COD_COB='1002' SUM_ASEG='350000' /></COBERTURAS><DATOS_CONTRATANTE COD_DOCUM='ROPJ820701ABG' NOM_TERCERO='MAPFRE TEPEYAC' APE1_TERCERO='MAPFRE TEPEYAC' APE2_TERCERO='MAPFRE TEPEYAC' NOM_DOMICILIO1='ARTICO' NOM_DOMICILIO2='129' NOM_DOMICILIO3='ATLANTA' COD_POSTAL='54740' COD_ESTADO='9' COD_PROV='9001' COD_PAIS='MEX' TLF_NUMERO='58711248' FEC_NACIMIENTO='01/07/1982' MCA_SEXO='0' COD_EST_CIVIL='S' COD_NACIONALIDAD='MEX' MCA_FISICO='S' EMAIL='hec@mail.com' TIP_BENEF='2' COD_PROFESION='32' COD_OCUPACION='4' OBS_ASEGURADO='1.75,60,25' /><BENEFICIARIOS><BENEFICIARIO MCA_FISICO='N' NOM_TERCERO='FINANMADRID' APE1_TERCERO='NULL' APE2_TERCERO='NULL' COD_OCUPACION='3' PCT_PARTICIPACION='100' TIP_BENEF='6' NUM_SECU='1' /><BENEFICIARIO MCA_FISICO='S' NOM_TERCERO='ALICIA' APE1_TERCERO='BARAJAS' APE2_TERCERO='CERVANTES' COD_OCUPACION='21' PCT_PARTICIPACION='100' TIP_BENEF='15' NUM_SECU='1' /></BENEFICIARIOS></emision></data></xml>";
        emision1.setXml(xml);
        WMEmisionVidaTWResponse wsAcot1 = service1.wM_EmisionVidaTW(emision1);        
        ParserXml par1 = new ParserXml();
        System.out.println("el xml es "+xml);
		if (wsAcot1.getWMEmisionVidaTWResult().getContent().size() > 0) {
			ElementNSImpl elem=(ElementNSImpl) wsAcot1.getWMEmisionVidaTWResult().getContent().get(0);
			//par1.readList(elem,"emision ");
			par1.readList(elem, "emision", "NUM_POLIZA");
			System.out.println("el valor es "+par1.getValue());
		}
		
    }

}
