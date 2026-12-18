package hildebrando.framework.util.xml;

public class PictureNode {
/*<pictureNode>" +
	"<jpegURL>" + ctxPath + dash.getDash().getImage() + "</jpegURL>" +
	"<linkURL>" + ctxPath + dash.getDash().getLink() + "</linkURL>" +
	"<windowtarget>" + dash.getDash().getTarget() + "</windowtarget>" +
	"<description>" + dash.getDash().getDescripcion() + "</description>" +
	"<texto>" + dash.getObject().getDescripcion() + "</texto>" +
"</pictureNode*/
	private String jpegURL;
	private String linkURL;
	private String windowtarget;
	private String description;
	private String texto;
	
	public String getJpegURL() {
		return jpegURL;
	}
	public void setJpegURL(String jpegURL) {
		this.jpegURL = jpegURL;
	}
	public String getLinkURL() {
		return linkURL;
	}
	public void setLinkURL(String linkURL) {
		this.linkURL = linkURL;
	}
	public String getWindowtarget() {
		return windowtarget;
	}
	public void setWindowtarget(String windowtarget) {
		this.windowtarget = windowtarget;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getTexto() {
		return texto;
	}
	public void setTexto(String texto) {
		this.texto = texto;
	} 
	
}
