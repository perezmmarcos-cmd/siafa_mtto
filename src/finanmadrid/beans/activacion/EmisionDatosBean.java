package finanmadrid.beans.activacion;

import finanmadrid.bo.VO.ValueObject;

public class EmisionDatosBean implements ValueObject{
	private static final long serialVersionUID = 1L;
	
	private String polizaAuto;
	private String polizaVida;
	private String urlPolizaAuto;
	private String urlPolizaVida;
	private Long solicitud;
	
	public Long getSolicitud() {
		return solicitud;
	}
	public void setSolicitud(Long solicitud) {
		this.solicitud = solicitud;
	}
	public String getPolizaAuto() {
		return polizaAuto;
	}
	public void setPolizaAuto(String polizaAuto) {
		this.polizaAuto = polizaAuto;
	}
	public String getPolizaVida() {
		return polizaVida;
	}
	public void setPolizaVida(String polizaVida) {
		this.polizaVida = polizaVida;
	}
	public String getUrlPolizaAuto() {
		return urlPolizaAuto;
	}
	public void setUrlPolizaAuto(String urlPolizaAuto) {
		this.urlPolizaAuto = urlPolizaAuto;
	}
	public String getUrlPolizaVida() {
		return urlPolizaVida;
	}
	public void setUrlPolizaVida(String urlPolizaVida) {
		this.urlPolizaVida = urlPolizaVida;
	}
	
}
