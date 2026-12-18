package finanmadrid.beans.solicitud;

import finanmadrid.bo.VO.ValueObject;

public class MultiEmisionBean implements ValueObject {
	private static final long serialVersionUID = 1L;
	
	private String   polizaBean;
	private String   urlEmisionBean;
	private String   polizaVidaBean;
	private String   urlVidaBean;
	
	public String getPolizaBean() {
		return polizaBean;
	}
	public void setPolizaBean(String polizaBean) {
		this.polizaBean = polizaBean;
	}
	public String getUrlEmisionBean() {
		return urlEmisionBean;
	}
	public void setUrlEmisionBean(String urlEmisionBean) {
		this.urlEmisionBean = urlEmisionBean;
	}
	public String getPolizaVidaBean() {
		return polizaVidaBean;
	}
	public void setPolizaVidaBean(String polizaVidaBean) {
		this.polizaVidaBean = polizaVidaBean;
	}
	public String getUrlVidaBean() {
		return urlVidaBean;
	}
	public void setUrlVidaBean(String urlVidaBean) {
		this.urlVidaBean = urlVidaBean;
	}

}
