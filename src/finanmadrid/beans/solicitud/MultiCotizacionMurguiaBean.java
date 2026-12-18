package finanmadrid.beans.solicitud;

import finanmadrid.bo.VO.ValueObject;

public class MultiCotizacionMurguiaBean implements ValueObject {
	private static final long serialVersionUID = 1L;
	
	private Long     cotizacionId;
	private String   companiaId;
	private String   companiaNombre;
	private String   plan;
	private Double   primaTotal;
	private Double   primaNeta;
	private Double   derechoPoliza;
	private Double   iva;
	private Double   recargos;
	private Double   primerPago;
	private Double   subsecuentes;
	private Long     numeroRecibos;
	private String   exceptionMessage;
	private String   numeroSolicitud;
	private Double   primaTotalSubsecuentes;
	private Double   primaNetaSubsecuentes;
	private Double   derechoPolizaSubsecuentes;
	private Double   ivaSubsecuentes;
	
	
	public Long getCotizacionId() {
		return cotizacionId;
	}
	public MultiCotizacionMurguiaBean() {
		super();
		
		this.primaTotal = 0.0;
		this.primaNeta = 0.0;
		this.derechoPoliza = 0.0;
		this.iva = 0.0;
		this.recargos = 0.0;
		this.primerPago = 0.0;
		this.subsecuentes = 0.0;
	}
	public void setCotizacionId(Long cotizacionId) {
		this.cotizacionId = cotizacionId;
	}
	public String getCompaniaId() {
		return companiaId;
	}
	public void setCompaniaId(String companiaId) {
		this.companiaId = companiaId;
	}
	public String getCompaniaNombre() {
		return companiaNombre;
	}
	public void setCompaniaNombre(String companiaNombre) {
		this.companiaNombre = companiaNombre;
	}
	public String getPlan() {
		return plan;
	}
	public void setPlan(String plan) {
		this.plan = plan;
	}
	public Double getPrimaTotal() {
		return primaTotal;
	}
	public void setPrimaTotal(Double primaTotal) {
		this.primaTotal = primaTotal;
	}
	public Double getPrimerPago() {
		return primerPago;
	}
	public void setPrimerPago(Double primerPago) {
		this.primerPago = primerPago;
	}
	public Double getSubsecuentes() {
		return subsecuentes;
	}
	public void setSubsecuentes(Double subsecuentes) {
		this.subsecuentes = subsecuentes;
	}
	public Long getNumeroRecibos() {
		return numeroRecibos;
	}
	public void setNumeroRecibos(Long numeroRecibos) {
		this.numeroRecibos = numeroRecibos;
	}
	public String getExceptionMessage() {
		return exceptionMessage;
	}
	public void setExceptionMessage(String exceptionMessage) {
		this.exceptionMessage = exceptionMessage;
	}
	public String getNumeroSolicitud() {
		return numeroSolicitud;
	}
	public void setNumeroSolicitud(String numeroSolicitud) {
		this.numeroSolicitud = numeroSolicitud;
	}
	public Double getPrimaNeta() {
		return primaNeta;
	}
	public void setPrimaNeta(Double primaNeta) {
		this.primaNeta = primaNeta;
	}
	public Double getDerechoPoliza() {
		return derechoPoliza;
	}
	public void setDerechoPoliza(Double derechoPoliza) {
		this.derechoPoliza = derechoPoliza;
	}
	public Double getIva() {
		return iva;
	}
	public void setIva(Double iva) {
		this.iva = iva;
	}
	public Double getRecargos() {
		return recargos;
	}
	public void setRecargos(Double recargos) {
		this.recargos = recargos;
	}
	public Double getPrimaTotalSubsecuentes() {
		return primaTotalSubsecuentes;
	}
	public void setPrimaTotalSubsecuentes(Double primaTotalSubsecuentes) {
		this.primaTotalSubsecuentes = primaTotalSubsecuentes;
	}
	public Double getPrimaNetaSubsecuentes() {
		return primaNetaSubsecuentes;
	}
	public void setPrimaNetaSubsecuentes(Double primaNetaSubsecuentes) {
		this.primaNetaSubsecuentes = primaNetaSubsecuentes;
	}
	public Double getDerechoPolizaSubsecuentes() {
		return derechoPolizaSubsecuentes;
	}
	public void setDerechoPolizaSubsecuentes(Double derechoPolizaSubsecuentes) {
		this.derechoPolizaSubsecuentes = derechoPolizaSubsecuentes;
	}
	public Double getIvaSubsecuentes() {
		return ivaSubsecuentes;
	}
	public void setIvaSubsecuentes(Double ivaSubsecuentes) {
		this.ivaSubsecuentes = ivaSubsecuentes;
	}
	
}
