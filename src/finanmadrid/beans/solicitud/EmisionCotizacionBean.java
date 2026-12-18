package finanmadrid.beans.solicitud;

import finanmadrid.bo.VO.ValueObject;

public class EmisionCotizacionBean implements ValueObject {
	private static final long serialVersionUID = 1L;
	
	private String   polizaBean;
	private String   urlEmisionBean;
	private Long     numeroContrato;
	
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
	public Long getNumeroContrato() {
		return numeroContrato;
	}
	public void setNumeroContrato(Long numeroContrato) {
		this.numeroContrato = numeroContrato;
	}

}
