package finanmadrid.beans.solicitud;

import finanmadrid.bo.VO.ValueObject;

public class MultiCotizacionBean implements ValueObject {
	private static final long serialVersionUID = 1L;
	
	private String   nombreAseguradoraBean;
	private String   paqueteAseguradoraBean;
	private Double   recargoAseguradoraBean;
	private Double   derechoAseguradoraBean;
	private Double   ivaAseguradoraBean;
	private Double   primaNetaAseguradoraBean;
	private Double   primaTotalAseguradoraBean;
	private Long     idCotizacionAseguradoraBean;
	private String   urlCotizacionAseguradoraBean;
	private Double   seguroGapAseguradoraBean;
	private Double   seguroVidaAseguradoraBean;
	private Long     claveVehicularAseguradoraBean;

	public String getNombreAseguradoraBean() {
		return nombreAseguradoraBean;
	}
	public void setNombreAseguradoraBean(String nombreAseguradoraBean) {
		this.nombreAseguradoraBean = nombreAseguradoraBean;
	}
	public String getPaqueteAseguradoraBean() {
		return paqueteAseguradoraBean;
	}
	public void setPaqueteAseguradoraBean(String paqueteAseguradoraBean) {
		this.paqueteAseguradoraBean = paqueteAseguradoraBean;
	}
	public Double getRecargoAseguradoraBean() {
		return recargoAseguradoraBean;
	}
	public void setRecargoAseguradoraBean(Double recargoAseguradoraBean) {
		this.recargoAseguradoraBean = recargoAseguradoraBean;
	}
	public Double getDerechoAseguradoraBean() {
		return derechoAseguradoraBean;
	}
	public void setDerechoAseguradoraBean(Double derechoAseguradoraBean) {
		this.derechoAseguradoraBean = derechoAseguradoraBean;
	}
	public Double getIvaAseguradoraBean() {
		return ivaAseguradoraBean;
	}
	public void setIvaAseguradoraBean(Double ivaAseguradoraBean) {
		this.ivaAseguradoraBean = ivaAseguradoraBean;
	}
	public Double getPrimaNetaAseguradoraBean() {
		return primaNetaAseguradoraBean;
	}
	public void setPrimaNetaAseguradoraBean(Double primaNetaAseguradoraBean) {
		this.primaNetaAseguradoraBean = primaNetaAseguradoraBean;
	}
	public Double getPrimaTotalAseguradoraBean() {
		if(primaTotalAseguradoraBean== null){
			primaTotalAseguradoraBean = 0.0;
		}
		return primaTotalAseguradoraBean;
	}
	public void setPrimaTotalAseguradoraBean(Double primaTotalAseguradoraBean) {
		this.primaTotalAseguradoraBean = primaTotalAseguradoraBean;
	}
	public Long getIdCotizacionAseguradoraBean() {
		return idCotizacionAseguradoraBean;
	}
	public void setIdCotizacionAseguradoraBean(Long idCotizacionAseguradoraBean) {
		this.idCotizacionAseguradoraBean = idCotizacionAseguradoraBean;
	}
	public String getUrlCotizacionAseguradoraBean() {
		if(urlCotizacionAseguradoraBean==null){
			urlCotizacionAseguradoraBean = "";
		}
		return urlCotizacionAseguradoraBean;
	}
	public void setUrlCotizacionAseguradoraBean(String urlCotizacionAseguradoraBean) {
		this.urlCotizacionAseguradoraBean = urlCotizacionAseguradoraBean;
	}
	public Double getSeguroGapAseguradoraBean() {
		return seguroGapAseguradoraBean;
	}
	public void setSeguroGapAseguradoraBean(Double seguroGapAseguradoraBean) {
		this.seguroGapAseguradoraBean = seguroGapAseguradoraBean;
	}
	public Double getSeguroVidaAseguradoraBean() {
		if(seguroVidaAseguradoraBean ==null){
			seguroVidaAseguradoraBean = 0.0;
		}
		return seguroVidaAseguradoraBean;
	}
	public void setSeguroVidaAseguradoraBean(Double seguroVidaAseguradoraBean) {
		this.seguroVidaAseguradoraBean = seguroVidaAseguradoraBean;
	}
	public Long getClaveVehicularAseguradoraBean() {
		return claveVehicularAseguradoraBean;
	}
	public void setClaveVehicularAseguradoraBean(Long claveVehicularAseguradoraBean) {
		this.claveVehicularAseguradoraBean = claveVehicularAseguradoraBean;
	}

}
