package finanmadrid.persistencia.pojo;

import java.io.Serializable;

/**
 * 
 * @author MCHAVEZ
 * @since 22/Ene/2018
 * @version 1.0  
 *
 */

public class SqlProductosBaseOperativa implements Serializable {

	private static final long serialVersionUID = 958573899908448385L;
	
	private Integer idSubProd;
	private String fechaInicioOferta;
	private String cveInstitucion;
	private String idSubProducto;
	private String identificadorOperativo;
	private String nombreOperativo;
	private Integer periodicidad;
	private String fechaInicioOferta2;
	private String fechaFinOferta;

	public Integer getIdSubProd() {
		return idSubProd;
	}
	public void setIdSubProd(Integer idSubProd) {
		this.idSubProd = idSubProd;
	}
	public String getFechaInicioOferta() {
		return fechaInicioOferta;
	}
	public void setFechaInicioOferta(String fechaInicioOferta) {
		this.fechaInicioOferta = fechaInicioOferta;
	}
	public String getCveInstitucion() {
		return cveInstitucion;
	}
	public void setCveInstitucion(String cveInstitucion) {
		this.cveInstitucion = cveInstitucion;
	}
	public String getIdSubProducto() {
		return idSubProducto;
	}
	public void setIdSubProducto(String idSubProducto) {
		this.idSubProducto = idSubProducto;
	}
	public String getIdentificadorOperativo() {
		return identificadorOperativo;
	}
	public void setIdentificadorOperativo(String identificadorOperativo) {
		this.identificadorOperativo = identificadorOperativo;
	}
	public String getNombreOperativo() {
		return nombreOperativo;
	}
	public void setNombreOperativo(String nombreOperativo) {
		this.nombreOperativo = nombreOperativo;
	}
	public Integer getPeriodicidad() {
		return periodicidad;
	}
	public void setPeriodicidad(Integer periodicidad) {
		this.periodicidad = periodicidad;
	}
	public String getFechaInicioOferta2() {
		return fechaInicioOferta2;
	}
	public void setFechaInicioOferta2(String fechaInicioOferta2) {
		this.fechaInicioOferta2 = fechaInicioOferta2;
	}
	public String getFechaFinOferta() {
		return fechaFinOferta;
	}
	public void setFechaFinOferta(String fechaFinOferta) {
		this.fechaFinOferta = fechaFinOferta;
	}	

}
