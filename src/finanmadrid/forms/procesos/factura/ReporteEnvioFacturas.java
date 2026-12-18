package finanmadrid.forms.procesos.factura;

import java.math.BigDecimal;
import java.util.Date;

public class ReporteEnvioFacturas {

	private BigDecimal idBitFactura;
	private Long idFactura;
	private String nombre;
	private String numeroContrato;
	private Long folioXml;
	private Date fechaEmision;
	private String descripcion;
	/**
	 * @return the idBitFactura
	 */
	public BigDecimal getIdBitFactura() {
		return idBitFactura;
	}
	/**
	 * @param idBitFactura the idBitFactura to set
	 */
	public void setIdBitFactura(BigDecimal idBitFactura) {
		this.idBitFactura = idBitFactura;
	}
	
	/**
	 * @return the idFactura
	 */
	public Long getIdFactura() {
		return idFactura;
	}
	/**
	 * @param idFactura the idFactura to set
	 */
	public void setIdFactura(Long idFactura) {
		this.idFactura = idFactura;
	}
	/**
	 * @return the nombre
	 */
	public String getNombre() {
		return nombre;
	}
	/**
	 * @param nombre the nombre to set
	 */
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	/**
	 * @return the numeroContrato
	 */
	public String getNumeroContrato() {
		return numeroContrato;
	}
	/**
	 * @param numeroContrato the numeroContrato to set
	 */
	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}
	/**
	 * @return the folioXml
	 */
	public Long getFolioXml() {
		return folioXml;
	}
	/**
	 * @param folioXml the folioXml to set
	 */
	public void setFolioXml(Long folioXml) {
		this.folioXml = folioXml;
	}
	/**
	 * @return the fechaEmision
	 */
	public Date getFechaEmision() {
		return fechaEmision;
	}
	/**
	 * @param fechaEmision the fechaEmision to set
	 */
	public void setFechaEmision(Date fechaEmision) {
		this.fechaEmision = fechaEmision;
	}
	/**
	 * @return the descripcion
	 */
	public String getDescripcion() {
		return descripcion;
	}
	/**
	 * @param descripcion the descripcion to set
	 */
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
}
