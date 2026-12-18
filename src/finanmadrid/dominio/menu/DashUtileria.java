package finanmadrid.dominio.menu;

import finanmadrid.persistencia.pojo.SqlMenus;
import hildebrando.framework.util.xml.PictureNode;

import java.io.StringWriter;
import java.util.ArrayList;
import java.util.List;

import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Text;

public class DashUtileria {

	public static List<PictureNode> mkNodos(List<SqlMenus> menuList, String ctxPath) {
		List<PictureNode> nodes = new ArrayList<PictureNode>();
		
		for (SqlMenus elemento : menuList) {
			PictureNode pic = new PictureNode();
			pic.setJpegURL(ctxPath + elemento.getImage());
			pic.setLinkURL(ctxPath + elemento.getLink());
			pic.setWindowtarget(elemento.getTarget());
			pic.setDescription(elemento.getDescripcion());
			pic.setTexto(elemento.getDescripcion());
			nodes.add(pic);
		}
		return nodes;
	}
	
	
	
	public static String print(Document doc) {
		try {
			Transformer transformer = TransformerFactory.newInstance().newTransformer();
			DOMSource source = new DOMSource(doc);
			StringWriter sw = new StringWriter();
			StreamResult result = new StreamResult(sw);
			transformer.transform(source, result);
			String xmlString = sw.toString();
			return xmlString;

		} catch (Exception e) {
			return "";
		}
	}
	
	public static Element mkParams(Long param, Document doc) {
		
		Element node = doc.createElement("Parameters");
		Element child = doc.createElement("tilt");
		Text text = doc.createTextNode("-60");
		child.appendChild(text);
		node.appendChild(child);
		child = doc.createElement("radius");
		text = doc.createTextNode("280");
		child.appendChild(text);
		node.appendChild(child);
		child = doc.createElement("startx1");
		text = doc.createTextNode("400");
		child.appendChild(text);
		node.appendChild(child);
		child = doc.createElement("picturesalpha");
		text = doc.createTextNode("100");
		child.appendChild(text);
		node.appendChild(child);
		child = doc.createElement("picturescale");
		text = doc.createTextNode("60");
		child.appendChild(text);
		node.appendChild(child);
		child = doc.createElement("picturesborder");
		text = doc.createTextNode("0x325087");
		child.appendChild(text);
		node.appendChild(child);
		child = doc.createElement("background");
		text = doc.createTextNode("media/images/ImgHome.jpg");
		child.appendChild(text);
		node.appendChild(child);
		child = doc.createElement("backgroundscale");
		text = doc.createTextNode("true");
		child.appendChild(text);
		node.appendChild(child);
		child = doc.createElement("backgroundalpha");
		text = doc.createTextNode("10");
		child.appendChild(text);
		node.appendChild(child);
		child = doc.createElement("backgroundcolor");
		text = doc.createTextNode("0xFFFFFF");
		child.appendChild(text);
		node.appendChild(child);
		child = doc.createElement("descriptionfont");
		text = doc.createTextNode("Arial");
		child.appendChild(text);
		node.appendChild(child);
		child = doc.createElement("descriptionfontbold");
		text = doc.createTextNode("true");
		child.appendChild(text);
		node.appendChild(child);
		child = doc.createElement("descriptionfontcolor");
		text = doc.createTextNode("0x000000");
		child.appendChild(text);
		node.appendChild(child);

		String cade[] = { "200", "19000", "15", "320" };
		
		if (param == null || param == 1) {
			cade[0] = "430";
			cade[1] = "7000";
			cade[2] = "10";
			cade[3] = "180";
		}

		child = doc.createElement("starty");
		text = doc.createTextNode(cade[0]);
		child.appendChild(text);
		node.appendChild(child);
		child = doc.createElement("perspective");
		text = doc.createTextNode(cade[1]);
		child.appendChild(text);
		node.appendChild(child);
		child = doc.createElement("descriptionfontsize");
		text = doc.createTextNode(cade[2]);
		child.appendChild(text);
		node.appendChild(child);
		child = doc.createElement("descriptionvoffset");
		text = doc.createTextNode(cade[3]);
		child.appendChild(text);
		node.appendChild(child);

		return node;
	}

	public static Element mkPictureNode(PictureNode pic, Document doc) {
		Element node = doc.createElement("pictureNode");

		Element child = doc.createElement("jpegURL");
		Text text = doc.createTextNode(pic.getJpegURL());
		child.appendChild(text);
		node.appendChild(child);
		child = doc.createElement("linkURL");
		text = doc.createTextNode(pic.getLinkURL());
		child.appendChild(text);
		node.appendChild(child);
		child = doc.createElement("windowtarget");
		text = doc.createTextNode(pic.getWindowtarget());
		child.appendChild(text);
		node.appendChild(child);
		child = doc.createElement("description");
		text = doc.createTextNode(pic.getDescription());
		child.appendChild(text);
		node.appendChild(child);
		child = doc.createElement("texto");
		text = doc.createTextNode(pic.getTexto());
		child.appendChild(text);
		node.appendChild(child);

		return node;
	}
}
