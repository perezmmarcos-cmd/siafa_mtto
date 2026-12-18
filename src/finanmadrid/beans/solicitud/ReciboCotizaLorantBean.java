package finanmadrid.beans.solicitud;

import finanmadrid.bo.VO.ValueObject;

public class ReciboCotizaLorantBean implements ValueObject {
	private static final long serialVersionUID = 1L;
	
	private Long     	idCotizacionAseguradoraBean;
	private Integer		numeroRecibo;
	private Double   	recargoReciboBean;
	private Double   	derechoReciboBean;
	private Double   	ivaReciboBean;
	private Double   	primaNetaReciboBean;
	private Double   	primaTotalReciboBean;
	public Long getIdCotizacionAseguradoraBean() {
		return idCotizacionAseguradoraBean;
	}
	public void setIdCotizacionAseguradoraBean(Long idCotizacionAseguradoraBean) {
		this.idCotizacionAseguradoraBean = idCotizacionAseguradoraBean;
	}
	public Integer getNumeroRecibo() {
		return numeroRecibo;
	}
	public void setNumeroRecibo(Integer numeroRecibo) {
		this.numeroRecibo = numeroRecibo;
	}
	public Double getRecargoReciboBean() {
		if(recargoReciboBean== null)
			recargoReciboBean = 0.0;
		
		return recargoReciboBean;
	}
	public void setRecargoReciboBean(Double recargoReciboBean) {
		this.recargoReciboBean = recargoReciboBean;
	}

	public Double getDerechoReciboBean() {
		if(derechoReciboBean== null)
			derechoReciboBean=0.0;
		
		return derechoReciboBean;
	}
	public void setDerechoReciboBean(Double derechoReciboBean) {
		this.derechoReciboBean = derechoReciboBean;
	}
	public Double getIvaReciboBean() {
		if(ivaReciboBean== null)
			ivaReciboBean = 0.0;
		return ivaReciboBean;
	}
	public void setIvaReciboBean(Double ivaReciboBean) {
		this.ivaReciboBean = ivaReciboBean;
	}
	public Double getPrimaNetaReciboBean() {
		if(primaNetaReciboBean== null)
			primaNetaReciboBean = 0.0;
		return primaNetaReciboBean;
	}
	public void setPrimaNetaReciboBean(Double primaNetaReciboBean) {
		this.primaNetaReciboBean = primaNetaReciboBean;
	}
	public Double getPrimaTotalReciboBean() {
		if(primaTotalReciboBean== null)
			primaTotalReciboBean = 0.0;
		return primaTotalReciboBean;
	}
	public void setPrimaTotalReciboBean(Double primaTotalReciboBean) {
		this.primaTotalReciboBean = primaTotalReciboBean;
	}

}
