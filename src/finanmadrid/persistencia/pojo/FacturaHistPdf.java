package finanmadrid.persistencia.pojo;

public class FacturaHistPdf {
	
	private Long idFactura;
	private String xml;
	private String xmlFactura;
	
	public String getXmlFactura() {
		return xmlFactura;
	}
	public void setXmlFactura(String xmlFactura) {
		this.xmlFactura = xmlFactura;
	}
	
	public Long getIdFactura() {
		return idFactura;
	}
	public void setIdFactura(Long idFactura) {
		this.idFactura = idFactura;
	}
	public String getXml() {
		return xml;
	}
	public void setXml(String xml) {
		this.xml = xml;
	}
}
