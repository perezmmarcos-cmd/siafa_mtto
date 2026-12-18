package finanmadrid.persistencia.pojo.reportes;


public class RptProvisionIntereses {
	private RptProvisionInteresesId id;
	
	private Double interesAmortiza;
	private Double interesAcumulado;
	private Double ivaAmortiza;
	private Double ivaAcumulado;
	private Double interesRpt;
	private Double ivaRpt;
	private Double cobroInteres;
	private Double cobroIva; 
	private String descripcion;
	private String cartera;

	public String getCartera() {
		return cartera;
	}
	public void setCartera(String cartera) {
		this.cartera = cartera;
	}
	public Double getInteresAmortiza() {
		return interesAmortiza;
	}
	public void setInteresAmortiza(Double interesAmortiza) {
		this.interesAmortiza = interesAmortiza;
	}
	public Double getInteresAcumulado() {
		return interesAcumulado;
	}
	public void setInteresAcumulado(Double interesAcumulado) {
		this.interesAcumulado = interesAcumulado;
	}
	public Double getIvaAmortiza() {
		return ivaAmortiza;
	}
	public void setIvaAmortiza(Double ivaAmortiza) {
		this.ivaAmortiza = ivaAmortiza;
	}
	public Double getIvaAcumulado() {
		return ivaAcumulado;
	}
	public void setIvaAcumulado(Double ivaAcumulado) {
		this.ivaAcumulado = ivaAcumulado;
	}
	public Double getInteresRpt() {
		return interesRpt;
	}
	public void setInteresRpt(Double interesRpt) {
		this.interesRpt = interesRpt;
	}
	public Double getIvaRpt() {
		return ivaRpt;
	}
	public void setIvaRpt(Double ivaRpt) {
		this.ivaRpt = ivaRpt;
	}
	public Double getCobroInteres() {
		return cobroInteres;
	}
	public void setCobroInteres(Double cobroInteres) {
		this.cobroInteres = cobroInteres;
	}
	public Double getCobroIva() {
		return cobroIva;
	}
	public void setCobroIva(Double cobroIva) {
		this.cobroIva = cobroIva;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public RptProvisionInteresesId getId() {
		return id;
	}
	public void setId(RptProvisionInteresesId id) {
		this.id = id;
	}
}
