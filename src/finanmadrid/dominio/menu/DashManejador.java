package finanmadrid.dominio.menu;

import hildebrando.framework.util.xml.PictureNode;

import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.w3c.dom.Document;
import org.w3c.dom.Element;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.persistencia.pojo.SqlMenus;

public class DashManejador extends SiafaManejador implements DashService {
//	private transient CatOpcionesDashDAO dashDAO = new CatOpcionesDashDAO();

	
	public String construirDashMenuXml(List<SqlMenus> lstDash, Long param, String ctxPath) {
		Document doc;
		// get ab instance of factory
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();

		try {
			// get an instance of builder
			DocumentBuilder db = dbf.newDocumentBuilder();
			doc = db.newDocument(); // create an instance of DOM
			Element dashEle = doc.createElement("Pictures");
			dashEle.appendChild(DashUtileria.mkParams(param, doc));
			
			List<PictureNode> nodosList = DashUtileria.mkNodos(lstDash, ctxPath);
			for (PictureNode pic : nodosList) {
				dashEle.appendChild(DashUtileria.mkPictureNode(pic, doc));
			}
			doc.appendChild(dashEle);
			return DashUtileria.print(doc);
		} catch (ParserConfigurationException pce) {
			pce.printStackTrace();
		}
		return "";
	}
	
	
	
	
	
//	public List<DashBean> mkOptsDash(String idScr, List<CatPerfiles> perfilesList) {
//
//		List<CatObjetos> lstObUsr = mkObsUsr(idScr, perfilesList);
//		List<DashBean> dashList = new ArrayList<DashBean>();
//		for (CatObjetos vo : lstObUsr) {
//			DashBean dash = new DashBean();
//			dash.setObject(vo);
//			dash.setDash(dashDAO.findById(dash.getObject().getId().getCveObjeto()));
//			if (!dashList.contains(dash)) {
//				dashList.add(dash);
//			}
//		}
//		return dashList;
//	}
//
//	public List<PictureNode> mkNodes(List<DashBean> lstDash, String ctxPath) {
//		List<PictureNode> nodes = new ArrayList<PictureNode>();
//		for (DashBean dash : lstDash) {
//			PictureNode pic = new PictureNode();
//			pic.setJpegURL(ctxPath + dash.getDash().getImage());
//			pic.setLinkURL(ctxPath + dash.getDash().getLink());
//			pic.setWindowtarget(dash.getDash().getTarget());
//			pic.setDescription(dash.getDash().getDescripcion());
//			pic.setTexto(dash.getObject().getDescripcion());
//			nodes.add(pic);
//		}
//		return nodes;
//	}
//	
//	
//
//
//	private Element mkParams(Long param, Document doc) {
//		
//		Element node = doc.createElement("Parameters");
//		Element child = doc.createElement("tilt");
//		Text text = doc.createTextNode("-60");
//		child.appendChild(text);
//		node.appendChild(child);
//		child = doc.createElement("radius");
//		text = doc.createTextNode("280");
//		child.appendChild(text);
//		node.appendChild(child);
//		child = doc.createElement("startx1");
//		text = doc.createTextNode("400");
//		child.appendChild(text);
//		node.appendChild(child);
//		child = doc.createElement("picturesalpha");
//		text = doc.createTextNode("100");
//		child.appendChild(text);
//		node.appendChild(child);
//		child = doc.createElement("picturescale");
//		text = doc.createTextNode("60");
//		child.appendChild(text);
//		node.appendChild(child);
//		child = doc.createElement("picturesborder");
//		text = doc.createTextNode("0x325087");
//		child.appendChild(text);
//		node.appendChild(child);
//		child = doc.createElement("background");
//		text = doc.createTextNode("media/images/ImgHome.jpg");
//		child.appendChild(text);
//		node.appendChild(child);
//		child = doc.createElement("backgroundscale");
//		text = doc.createTextNode("true");
//		child.appendChild(text);
//		node.appendChild(child);
//		child = doc.createElement("backgroundalpha");
//		text = doc.createTextNode("10");
//		child.appendChild(text);
//		node.appendChild(child);
//		child = doc.createElement("backgroundcolor");
//		text = doc.createTextNode("0xFFFFFF");
//		child.appendChild(text);
//		node.appendChild(child);
//		child = doc.createElement("descriptionfont");
//		text = doc.createTextNode("Arial");
//		child.appendChild(text);
//		node.appendChild(child);
//		child = doc.createElement("descriptionfontbold");
//		text = doc.createTextNode("true");
//		child.appendChild(text);
//		node.appendChild(child);
//		child = doc.createElement("descriptionfontcolor");
//		text = doc.createTextNode("0x000000");
//		child.appendChild(text);
//		node.appendChild(child);
//
//		String cade[] = { "200", "19000", "15", "320" };
//		
//		if (param == null || param == 1) {
//			cade[0] = "430";
//			cade[1] = "7000";
//			cade[2] = "10";
//			cade[3] = "180";
//		}
//
//		child = doc.createElement("starty");
//		text = doc.createTextNode(cade[0]);
//		child.appendChild(text);
//		node.appendChild(child);
//		child = doc.createElement("perspective");
//		text = doc.createTextNode(cade[1]);
//		child.appendChild(text);
//		node.appendChild(child);
//		child = doc.createElement("descriptionfontsize");
//		text = doc.createTextNode(cade[2]);
//		child.appendChild(text);
//		node.appendChild(child);
//		child = doc.createElement("descriptionvoffset");
//		text = doc.createTextNode(cade[3]);
//		child.appendChild(text);
//		node.appendChild(child);
//
//		return node;
//	}
//
//	private Element mkPictureNode(PictureNode pic, Document doc) {
//		Element node = doc.createElement("pictureNode");
//
//		Element child = doc.createElement("jpegURL");
//		Text text = doc.createTextNode(pic.getJpegURL());
//		child.appendChild(text);
//		node.appendChild(child);
//		child = doc.createElement("linkURL");
//		text = doc.createTextNode(pic.getLinkURL());
//		child.appendChild(text);
//		node.appendChild(child);
//		child = doc.createElement("windowtarget");
//		text = doc.createTextNode(pic.getWindowtarget());
//		child.appendChild(text);
//		node.appendChild(child);
//		child = doc.createElement("description");
//		text = doc.createTextNode(pic.getDescription());
//		child.appendChild(text);
//		node.appendChild(child);
//		child = doc.createElement("texto");
//		text = doc.createTextNode(pic.getTexto());
//		child.appendChild(text);
//		node.appendChild(child);
//
//		return node;
//	}
//
//	
//	public String mkXml(List<PictureNode> lstDash, Long param) {
//		Document doc;
//		// get ab instance of factory
//		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
//
//		try {
//			// get an instance of builder
//			DocumentBuilder db = dbf.newDocumentBuilder();
//			doc = db.newDocument(); // create an instance of DOM
//			Element dashEle = doc.createElement("Pictures");
//			dashEle.appendChild(mkParams(param, doc));
//			
//			for (PictureNode pic : lstDash) {
//				dashEle.appendChild(mkPictureNode(pic, doc));
//			}
//			doc.appendChild(dashEle);
//			return print(doc);
//		} catch (ParserConfigurationException pce) {
//			pce.printStackTrace();
//		}
//		return "";
//	}
//	
//
//
//	public String print(Document doc) {
//		try {
//			Transformer transformer = TransformerFactory.newInstance().newTransformer();
//			DOMSource source = new DOMSource(doc);
//			StringWriter sw = new StringWriter();
//			StreamResult result = new StreamResult(sw);
//			transformer.transform(source, result);
//			String xmlString = sw.toString();
//			return xmlString;
//
//		} catch (Exception e) {
//			return "";
//		}
//	}

}
