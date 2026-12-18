package finanmadrid.util.xml;

import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.util.Iterator;
import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Text;
import org.xml.sax.InputSource;

import finanmadrid.util.Tool;
import finanmadrid.util.xml.nodes.AutoXml;
import finanmadrid.util.xml.nodes.PerfilXml;
import finanmadrid.util.xml.nodes.PoliticaNoRevolvingXml;
import finanmadrid.util.xml.nodes.PropuestaXml;

@SuppressWarnings("unchecked")
public class BuildXml 
{
	private Document doc;
	
	public BuildXml() 
	{	
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance(); //get an instance of factory
		try 
		{
			DocumentBuilder db = dbf.newDocumentBuilder(); //get an instance of builder
			doc = db.newDocument(); //create an instance of DOM
		}catch(ParserConfigurationException pce) {
			//dump it
			//System.out.println("Error while trying to instantiate DocumentBuilder " + pce);
			//System.exit(1);
		}
	}
	
	private Element mkAuto(AutoXml auto)
	{
		Element autoEle = doc.createElement("Autos");
		Element childEle = null;
		Text text = null;
		if(Tool.isCade(auto.getProcedencia()))
		{
			Element pEle = doc.createElement("Procedencia");
			Text pText = doc.createTextNode(auto.getProcedencia());
			pEle.appendChild(pText);
			autoEle.appendChild(pEle);

		}
		if(Tool.isCade(auto.getDestino()))
		{
			Element dEle = doc.createElement("Destino");
			Text dText = doc.createTextNode(auto.getDestino());
			dEle.appendChild(dText);
			autoEle.appendChild(dEle);
		}
		if(Tool.isCade(auto.getEstadoDestinoPrestamo()))
		{
			Element edEle = doc.createElement("EstadoDestinoPrestamo");
			Text edText = doc.createTextNode(auto.getEstadoDestinoPrestamo());
			edEle.appendChild(edText);
			autoEle.appendChild(edEle);
		}
		if(Tool.isCade(auto.getAntiguedadVehiculoFinPlazo()))
		{		
			Element avEle = doc.createElement("AntiguedadVehiculoFinPlazo");
			Text avText = doc.createTextNode(auto.getAntiguedadVehiculoFinPlazo());
			avEle.appendChild(avText);
			autoEle.appendChild(avEle);
		}
		if(Tool.isCade(auto.getImporteBienFinanciar()))
		{
			Element ibEle = doc.createElement("ImporteBienFinanciar");
			Text ibText = doc.createTextNode(auto.getImporteBienFinanciar());
			ibEle.appendChild(ibText);
			autoEle.appendChild(ibEle);
		}
		if(Tool.isCade(auto.getImportePrestamo()))
		{
			Element ipEle = doc.createElement("ImportePrestamo");
			Text ipText = doc.createTextNode(auto.getImportePrestamo());
			ipEle.appendChild(ipText);
			autoEle.appendChild(ipEle);

		}
		if(Tool.isCade(auto.getPlazo()))
		{
			Element plazoEle = doc.createElement("Plazo");
			Text plazoText = doc.createTextNode(auto.getPlazo());
			plazoEle.appendChild(plazoText);
			autoEle.appendChild(plazoEle);

		}
		if(Tool.isCade(auto.getCuota()))
		{
			Element cEle = doc.createElement("Cuota");
			Text cText = doc.createTextNode(auto.getCuota());
			cEle.appendChild(cText);
			autoEle.appendChild(cEle);

		}
		if(Tool.isCade(auto.getTipoInteres()))
		{
			Element tiEle = doc.createElement("TipoInteres");
			Text tiText = doc.createTextNode(auto.getTipoInteres());
			tiEle.appendChild(tiText);
			autoEle.appendChild(tiEle);

		}
		if(Tool.isCade(auto.getTipoPrescriptor()))
		{
			Element tpEle = doc.createElement("TipoPrescriptor");
			Text tpText = doc.createTextNode(auto.getTipoPrescriptor());
			tpEle.appendChild(tpText);
			autoEle.appendChild(tpEle);

		}
		childEle = doc.createElement("DictamenBuroCredito");
		if(Tool.isCade(auto.getDictamenBuroCredito()))
		{
			text = doc.createTextNode(auto.getDictamenBuroCredito());
		}else{
			text = doc.createTextNode("");
		}

		childEle.appendChild(text);
		autoEle.appendChild(childEle);
		
		return autoEle;
	}
	private Element mkPropose(PropuestaXml prop, AutoXml auto)
	{
		Element proposeEle = doc.createElement("Propuesta");
		if(Tool.isCade(prop.getTipo()))
		{
			proposeEle.setAttribute("Tipo", prop.getTipo());
		}
		proposeEle.appendChild(mkAuto(auto));
		
		return proposeEle;
	}
	
	private Element mkPNR(PoliticaNoRevolvingXml pnr)
	{
		Element pnrEle = doc.createElement("PoliticaNoRevolving");
		Text text = null;
		Element childEle = doc.createElement("FronteraAprobacion");
		
		if(Tool.isCade(pnr.getFronteraAprobacion()))
		{	 
			text = doc.createTextNode(pnr.getFronteraAprobacion());
		}//else{text = doc.createTextNode("16.30");}
		childEle.appendChild(text);
		pnrEle.appendChild(childEle);
		
		childEle = doc.createElement("FronteraDenegacion");
		if(Tool.isCade(pnr.getFronteraDenegacion()))
		{
			text = doc.createTextNode(pnr.getFronteraDenegacion());
		}//else{text = doc.createTextNode("20.00");}
		childEle.appendChild(text);
		pnrEle.appendChild(childEle);
		
		childEle = doc.createElement("AprobacionRatioCobertura");
		if(Tool.isCade(pnr.getAprobacionRatioCobertura()))
		{
			text = doc.createTextNode(pnr.getAprobacionRatioCobertura());
		}//else{text = doc.createTextNode("1.10");}
		childEle.appendChild(text);
		pnrEle.appendChild(childEle);
	
		childEle = doc.createElement("DenegacionRatioCobertura");								
		if(Tool.isCade(pnr.getDenegacionRatioCobertura()))
		{
			text = doc.createTextNode(pnr.getDenegacionRatioCobertura());
		}//else{text = doc.createTextNode("1.00");}
		childEle.appendChild(text);
		pnrEle.appendChild(childEle);
	
		return pnrEle;
	}

	private Element mkPerfil(PerfilXml perfil)
	{
		Element perfilEle = doc.createElement("Perfil");
		if(Tool.isCade(perfil.getId()))
		{
			perfilEle.setAttribute("ID", perfil.getId());
		}
		if(Tool.isCade(perfil.getIdName()))
		{
			perfilEle.setAttribute("IDName", perfil.getIdName());
		}
		
		Text text = null;
		Element childEle = null;
		
		if(Tool.isCade(perfil.getTipoTitular()))
		{
			Element ttEle = doc.createElement("TipoTitular");
			Text ttText = doc.createTextNode(perfil.getTipoTitular());
			ttEle.appendChild(ttText);
			perfilEle.appendChild(ttEle);
		}
		
		if(Tool.isCade(perfil.getRelacionTitular()))
		{
			Element rtEle = doc.createElement("RelacionTitular");
			Text rtText = doc.createTextNode(perfil.getRelacionTitular());
			rtEle.appendChild(rtText);
			perfilEle.appendChild(rtEle);

		}
		if(Tool.isCade(perfil.getNacionalidad()))
		{
			Element nEle = doc.createElement("Nacionalidad");
			Text nText = doc.createTextNode(perfil.getNacionalidad());
			nEle.appendChild(nText);
			perfilEle.appendChild(nEle);

		}
		if(Tool.isCade(perfil.getSexo()))
		{
			Element sEle = doc.createElement("Sexo");
			Text sText = doc.createTextNode(perfil.getSexo());
			sEle.appendChild(sText);
			perfilEle.appendChild(sEle);

		}
		if(Tool.isCade(perfil.getEdad()))
		{
			Element eEle = doc.createElement("Edad");
			Text eText = doc.createTextNode(perfil.getEdad());
			eEle.appendChild(eText);
			perfilEle.appendChild(eEle);

		}
		if(Tool.isCade(perfil.getEstadoCivil()))
		{
			Element ecEle = doc.createElement("EstadoCivil");
			Text ecText = doc.createTextNode(perfil.getEstadoCivil());
			ecEle.appendChild(ecText);
			perfilEle.appendChild(ecEle);

		}
		if(Tool.isCade(perfil.getComponentesUnidadFamiliar()))
		{
			Element cufEle = doc.createElement("ComponentesUnidadFamiliar");
			Text cufText = doc.createTextNode(perfil.getComponentesUnidadFamiliar());
			cufEle.appendChild(cufText);
			perfilEle.appendChild(cufEle);

		}
		if(Tool.isCade(perfil.getSituacionViviendaHabitual()))
		{
			Element svEle = doc.createElement("SituacionViviendaHabitual");
			Text svText = doc.createTextNode(perfil.getSituacionViviendaHabitual());
			svEle.appendChild(svText);
			perfilEle.appendChild(svEle);

		}
		if(Tool.isCade(perfil.getAntiguedadResidencia()))
		{
			Element arEle = doc.createElement("AntiguedadResidencia");
			Text arText = doc.createTextNode(perfil.getAntiguedadResidencia());
			arEle.appendChild(arText);
			perfilEle.appendChild(arEle);

		}
		if(Tool.isCade(perfil.getCodigoPostal()))
		{
			Element cpEle = doc.createElement("CodigoPostal");
			Text cpText = doc.createTextNode(perfil.getCodigoPostal());
			cpEle.appendChild(cpText);
			perfilEle.appendChild(cpEle);

		}
		if(Tool.isCade(perfil.getSituacionLaboral()))
		{
			Element slEle = doc.createElement("SituacionLaboral");
			Text slText = doc.createTextNode(perfil.getSituacionLaboral());
			slEle.appendChild(slText);
			perfilEle.appendChild(slEle);

		}
		if(Tool.isCade(perfil.getAntiguedadEmpleo()))
		{
			Element aeEle = doc.createElement("AntiguedadEmpleo");
			Text aeText = doc.createTextNode(perfil.getAntiguedadEmpleo());
			aeEle.appendChild(aeText);
			perfilEle.appendChild(aeEle);

		}
		if(Tool.isCade(perfil.getProfesion()))
		{
			Element pEle = doc.createElement("Profesion");
			Text pText = doc.createTextNode(perfil.getProfesion());
			pEle.appendChild(pText);
			perfilEle.appendChild(pEle);
		}

		if(Tool.isCade(perfil.getActividadEconomica()))
		{
			Element aecEle = doc.createElement("ActividadEconomica");
			Text aecText = doc.createTextNode(perfil.getActividadEconomica());
			aecEle.appendChild(aecText);
			perfilEle.appendChild(aecEle);

		}
		if(Tool.isCade(perfil.getIngresosFijos()))
		{
			Element ifEle = doc.createElement("IngresosFijos");
			Text ifText = doc.createTextNode(perfil.getIngresosFijos());
			ifEle.appendChild(ifText);
			perfilEle.appendChild(ifEle);
			
		}
		if(Tool.isCade(perfil.getIngresosFijosConyuge()))
		{
			Element ifcEle = doc.createElement("IngresosFijosConyuge");
			Text ifcText = doc.createTextNode(perfil.getIngresosFijosConyuge());
			ifcEle.appendChild(ifcText);
			perfilEle.appendChild(ifcEle);
		}
		
		if(Tool.isCade(perfil.getIngresosVariables()))
		{
			Element ivEle = doc.createElement("IngresosVariables");
			Text ivText = doc.createTextNode(perfil.getIngresosVariables());
			ivEle.appendChild(ivText);
			perfilEle.appendChild(ivEle);
		}
		
		if(Tool.isCade(perfil.getIngresosNoJustificables()))
		{
			Element injEle = doc.createElement("IngresosNoJustificables");
			Text injText = doc.createTextNode(perfil.getIngresosNoJustificables());
			injEle.appendChild(injText);
			perfilEle.appendChild(injEle);

		}
		if(Tool.isCade(perfil.getGastosFijos()))
		{
			Element gfEle = doc.createElement("GastosFijos");
			Text gfText = doc.createTextNode(perfil.getGastosFijos());
			gfEle.appendChild(gfText);
			perfilEle.appendChild(gfEle);
		}
		
		if(Tool.isCade(perfil.getGastosAlquiler()))
		{
			Element gaEle = doc.createElement("GastosAlquiler");
			Text gaText = doc.createTextNode(perfil.getGastosAlquiler());
			gaEle.appendChild(gaText);
			perfilEle.appendChild(gaEle);
		}
		
		if(Tool.isCade(perfil.getExperienciaOperacionesAnteriores()))
		{
			Element eoaEle = doc.createElement("ExperienciaOperacionesAnteriores");
			Text eoaText = doc.createTextNode(perfil.getExperienciaOperacionesAnteriores());
			eoaEle.appendChild(eoaText);
			perfilEle.appendChild(eoaEle);
		}
		
		childEle = doc.createElement("DictamenBuroCredito");
		if(Tool.isCade(perfil.getDictamenBuroCredito()))
		{
			text = doc.createTextNode(perfil.getDictamenBuroCredito());
		} else {
			text = doc.createTextNode("");
		}
		childEle.appendChild(text);
		perfilEle.appendChild(childEle);
		
		return perfilEle;
	}

	private Element mkPerfiles(List perfiles)
	{
		Element perfilesEle = doc.createElement("Perfiles");

		Iterator i  = perfiles.iterator();
		while(i.hasNext()) 
		{
			Element perfilEle = mkPerfil((PerfilXml)i.next());
			perfilesEle.appendChild(perfilEle);
		}
		return perfilesEle;
	}
	
	public void createDOMTree(ScoreXml score)
	{
		Element rootEle = doc.createElement("Entrada");
		rootEle.setAttribute("xmlns:xsi", "http://www.w3.org/2001/XMLSchema-instance"); 
		rootEle.setAttribute("xsi:noNamespaceSchemaLocation","C:/xsd/XSD_IN.xsd");
		if(Tool.isCade(score.getNumeroContrato()))
		{
			rootEle.setAttribute("NumeroContrato", score.getNumeroContrato());
		}
		doc.appendChild(rootEle);
		if(score.getPnr() != null)
			rootEle.appendChild(mkPNR(score.getPnr()));
		if(score.getPerfiles() != null)
			rootEle.appendChild(mkPerfiles(score.getPerfiles()));
		if(score.getPropuesta() != null && score.getAuto() != null)
			rootEle.appendChild(mkPropose(score.getPropuesta(),score.getAuto()));
	}
	
	public String print()
	{
		try{
	        Transformer transformer = TransformerFactory.newInstance().newTransformer(); 
	        DOMSource source = new DOMSource(doc); 
	        StringWriter sw=new StringWriter(); 
	        StreamResult result = new StreamResult(sw); 
	        transformer.transform(source, result); 
	        String xmlString=sw.toString(); 
	        return xmlString;
			
		}catch(Exception e){
			return "";
		}
	}

	public Document getDoc() {
		return doc;
	}

	public void setDoc(Document doc) {
		this.doc = doc;
	}
	
	public void mkXML(String xml) 
	{   
        DocumentBuilderFactory dBF = DocumentBuilderFactory.newInstance();   
        dBF.setIgnoringComments(true); // Ignore the comments present in the XML File when reading the xml   
        DocumentBuilder builder = null;   
        try 
        {
            builder = dBF.newDocumentBuilder();   
            Reader reader = new StringReader(xml);      
            InputSource input = new InputSource(reader);
            doc = builder.parse(input);   
        } catch (Exception e) {   
            doc = null;
        }
    }   
	/*	public void parseXmlFile(String xml){
		//get the factory
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		
		try {
			
			//Using factory get an instance of document builder
			DocumentBuilder db = dbf.newDocumentBuilder();
			//parse using builder to get DOM representation of the XML file
			dom = db.parse(xml);
		}catch(ParserConfigurationException pce) {
			pce.printStackTrace();
		}catch(IOException ioe) {
			ioe.printStackTrace();
		}catch(Exception se) {
			se.printStackTrace();
		}
	}*/
}
