package finanmadrid.comun.dominio.servicios;

import java.io.StringWriter;

import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.apache.xerces.dom.ElementNSImpl;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class ParserXml 
{
	String value = "0";
	
	public void readNod(Node nod, String find, boolean found)
    {
    	if(found)
    	{
    		value = nod.getNodeValue();
    		return;
    	}
    	if(find.equals(nod.getNodeName()))
    	{
    		found = true;
    	}		
		if(nod.getFirstChild() != null)
			readNod(nod.getFirstChild(), find, found);
    }
	
	public void readNod(Node nod, String find, String att)
    {
    	if(find.equals(nod.getNodeName()))
    	{
    		for(int i=0; i<nod.getAttributes().getLength(); i++)
    		{
    			Node attNod = nod.getAttributes().item(i);
    			if(attNod.getLocalName().equals(att))
    			{
    				value = attNod.getNodeValue();
    				return;
    			}	
    		}
    	}
		if(nod.getFirstChild() != null)
			readNod(nod.getFirstChild(), find, att);
    }
	
	public void readNod(Node nod)
    {
		if(nod.getFirstChild() != null)
			readNod(nod.getFirstChild());
    }
    public void readList(NodeList lisNod, String find)
    {
    	for(int i=0; i<lisNod.getLength(); i++)
    	{
    		readNod(lisNod.item(i), find, false);
    		if(lisNod.item(i).getChildNodes().getLength() > 0)
    			readList(lisNod.item(i).getChildNodes(), find);
        }
    }
    public void readList(NodeList lisNod, String nod, String att)
    {
    	for(int i=0; i<lisNod.getLength(); i++)
    	{
    		readNod(lisNod.item(i), nod, att);
    		if(lisNod.item(i).getChildNodes().getLength() > 0)
    			readList(lisNod.item(i).getChildNodes(), nod, att);
        }
    }
    public void readList(NodeList lisNod)
    {
    	for(int i=0; i<lisNod.getLength(); i++)
    	{
    		readNod(lisNod.item(i));
    		if(lisNod.item(i).getChildNodes().getLength() > 0)
    			readList(lisNod.item(i).getChildNodes());
        }
    }
    
	public String getValue() {
		return value;
	}

	public String print(ElementNSImpl elem)
	{
		try 
		{
			Document doc = elem.getOwnerDocument();
			
	        Transformer transformer = TransformerFactory.newInstance().newTransformer(); 
	        DOMSource source = new DOMSource(doc); 
	        StringWriter sw=new StringWriter(); 
	        StreamResult result = new StreamResult(sw); 
	        transformer.transform(source, result); 
	        String xmlString=sw.toString(); 
	        System.out.println("WS auto emision return  : "+sw.toString());
	        return xmlString;
	        
		}catch(Exception e){
			return "";
		}
	}

}
