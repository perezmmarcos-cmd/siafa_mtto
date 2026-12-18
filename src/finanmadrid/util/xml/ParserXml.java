package finanmadrid.util.xml;

import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class ParserXml 
{
	private Node target;
	
	public String readAtt(String att)
	{
		if(target == null)
			return "";
		for(int i=0; i<target.getAttributes().getLength(); i++)
		{
			Node nod = target.getAttributes().item(i);
			if(nod.getLocalName().equals(att))
			{
				return nod.getNodeValue();
			}	
		}
		return "";
	}
	
	public void readAtt(Node node, String att, String value, String attVal)
	{
		if(node == null)
			return;
		for(int in=0; in<node.getChildNodes().getLength(); in++)
		{
			Node na = node.getChildNodes().item(in);
			if(!na.getNodeName().equals(value))
				continue;
			for(int ia=0; ia<na.getAttributes().getLength(); ia++)
			{
				Node nod = na.getAttributes().item(ia);
				if(nod.getNodeName().equals(att) && nod.getNodeValue().equals(attVal))
				{
					target = na;
					return;
				}	
			}	
		}
		return;
	}
	
	public String readNod()
	{
		if(target == null || target.getFirstChild() == null)
			return "";
		return target.getFirstChild().getNodeValue();
	}
	
	public void readNod(Node nod, String find)
    {
    	if(find.equals(nod.getNodeName()))
    	{
    		target = nod;
    		return;
    	}
    	for(int i=0; nod.getChildNodes() != null && i<nod.getChildNodes().getLength(); i++)
    	{
    		readNod(nod.getChildNodes().item(i), find);
        }
    }
	
    private void readList(NodeList lisNod, String nod)
    {
    	for(int i=0; i<lisNod.getLength(); i++)
    	{
    		readNod(lisNod.item(i), nod);
    		if(lisNod.item(i).getChildNodes().getLength() > 0)
    			readList(lisNod.item(i).getChildNodes(), nod);
        }
    }
    public Node findNode(Node node, String value)
    {
    	reset();
        readNod(node, value);
        return target;
    }
    
    public String findValue(Node node, String value)
    {
    	reset();
        readNod(node, value);
        return readNod();
    }

    public Node findValueAtt(Node node, String att, String value, String attVal)
    {
    	reset();
        readAtt(node, att, value, attVal);
        return target;
    }

    public Node findTarget(Document doc, String value)
    {
    	findTree(doc, value);
        return target;
    }
    public void findTree(Document doc, String nod)
    {
    	target = null;
    	if(doc == null)
    		return;
    	readList(doc.getChildNodes(), nod);
    }

	public Node getTarget() {
		return target;
	}
	
	public void reset() {
		target = null;
	}
}
