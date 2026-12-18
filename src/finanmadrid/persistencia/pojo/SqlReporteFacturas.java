package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlReporteFacturas implements Serializable {

	private static final long serialVersionUID = 1124610382209189368L;
	
	// Campos
	private Long	idFactura;
	private String 	contrato;
	private String 	propietario;
	private Double	importeFactura;
	private Double 	ivaFactura;
	private String	emitida;
	private String	observaciones;
	
	public Long getIdFactura() {
		return idFactura;
	}
	public void setIdFactura(Long idFactura) {
		this.idFactura = idFactura;
	}
	public String getContrato() {
		return contrato;
	}
	public void setContrato(String contrato) {
		this.contrato = contrato;
	}
	public String getPropietario() {
		return propietario;
	}
	public void setPropietario(String propietario) {
		this.propietario = propietario;
	}
	public Double getImporteFactura() {
		return importeFactura;
	}
	public void setImporteFactura(Double importeFactura) {
		this.importeFactura = importeFactura;
	}
	public Double getIvaFactura() {
		return ivaFactura;
	}
	public void setIvaFactura(Double ivaFactura) {
		this.ivaFactura = ivaFactura;
	}
	public String getEmitida() {
		return emitida;
	}
	public void setEmitida(String emitida) {
		this.emitida = emitida;
	}
	public String getObservaciones() {
		return observaciones;
	}
	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}

}
