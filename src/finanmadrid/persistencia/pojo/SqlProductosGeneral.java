package finanmadrid.persistencia.pojo;

import java.io.Serializable;

/**
 * 
 * @author MCHAVEZ
 * @since 22/Ene/2018
 * @version 1.0  
 *
 */

public class SqlProductosGeneral implements Serializable {

	private static final long serialVersionUID = 6557322496254574210L;
	
	private Integer idProd;
	private String cveInstitucion;
	private String tipoInstrumento;
	private String idProducto;
	private String nombreComercial;
	private Integer registraComisiones;
	private Integer moneda;
	private String fechaInicioOferta;
	private String fechaFinOferta;	
	private String fechaVencimiento;
	
	public Integer getIdProd() {
		return idProd;
	}
	public void setIdProd(Integer idProd) {
		this.idProd = idProd;
	}
	public String getCveInstitucion() {
		return cveInstitucion;
	}
	public void setCveInstitucion(String cveInstitucion) {
		this.cveInstitucion = cveInstitucion;
	}
	public String getTipoInstrumento() {
		return tipoInstrumento;
	}
	public void setTipoInstrumento(String tipoInstrumento) {
		this.tipoInstrumento = tipoInstrumento;
	}
	public String getIdProducto() {
		return idProducto;
	}
	public void setIdProducto(String idProducto) {
		this.idProducto = idProducto;
	}
	public String getNombreComercial() {
		return nombreComercial;
	}
	public void setNombreComercial(String nombreComercial) {
		this.nombreComercial = nombreComercial;
	}
	public Integer getRegistraComisiones() {
		return registraComisiones;
	}
	public void setRegistraComisiones(Integer registraComisiones) {
		this.registraComisiones = registraComisiones;
	}
	public Integer getMoneda() {
		return moneda;
	}
	public void setMoneda(Integer moneda) {
		this.moneda = moneda;
	}
	public String getFechaInicioOferta() {
		return fechaInicioOferta;
	}
	public void setFechaInicioOferta(String fechaInicioOferta) {
		this.fechaInicioOferta = fechaInicioOferta;
	}
	public String getFechaFinOferta() {
		return fechaFinOferta;
	}
	public void setFechaFinOferta(String fechaFinOferta) {
		this.fechaFinOferta = fechaFinOferta;
	}
	public String getFechaVencimiento() {
		return fechaVencimiento;
	}
	public void setFechaVencimiento(String fechaVencimiento) {
		this.fechaVencimiento = fechaVencimiento;
	}   
	
}
