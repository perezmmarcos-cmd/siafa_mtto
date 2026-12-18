package finanmadrid.persistencia.pojo;

import java.io.Serializable;

/**
 * 
 * @author MCHAVEZ
 * @since 22/Ene/2018
 * @version 1.0  
 *
 */

public class SqlProductosCreditosNoRevolventes implements Serializable {

	private static final long serialVersionUID = -6397011384192111780L;
	
	private Integer idProdCnr;
	private String fechaInicioOferta;
	private String cveInstitucion;
	private String idProducto;
	private String idSubProducto;
	private Integer productoAccesorio;
	private Integer destino;
	private String numeroReca;
	private Integer compraCartera;	
	private Integer arrendamiento;
	private Integer redisponibilidad;
	private Integer garantia;
	private Integer mediosDisposicion;
	private Integer fiscal;
	private Integer tipoBien;
	private Integer antiguedadBien;
	private String fechaCat;
	private Double cat;
	private Integer tipoTasa;
	private Integer referenciaTasa;
	private Integer formaAplicar;
	private Integer clasificacion;
	
	public Integer getIdProdCnr() {
		return idProdCnr;
	}
	public void setIdProdCnr(Integer idProdCnr) {
		this.idProdCnr = idProdCnr;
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
	public String getIdProducto() {
		return idProducto;
	}
	public void setIdProducto(String idProducto) {
		this.idProducto = idProducto;
	}
	public String getIdSubProducto() {
		return idSubProducto;
	}
	public void setIdSubProducto(String idSubProducto) {
		this.idSubProducto = idSubProducto;
	}
	public Integer getProductoAccesorio() {
		return productoAccesorio;
	}
	public void setProductoAccesorio(Integer productoAccesorio) {
		this.productoAccesorio = productoAccesorio;
	}
	public Integer getDestino() {
		return destino;
	}
	public void setDestino(Integer destino) {
		this.destino = destino;
	}
	public String getNumeroReca() {
		return numeroReca;
	}
	public void setNumeroReca(String numeroReca) {
		this.numeroReca = numeroReca;
	}
	public Integer getCompraCartera() {
		return compraCartera;
	}
	public void setCompraCartera(Integer compraCartera) {
		this.compraCartera = compraCartera;
	}
	public Integer getArrendamiento() {
		return arrendamiento;
	}
	public void setArrendamiento(Integer arrendamiento) {
		this.arrendamiento = arrendamiento;
	}
	public Integer getRedisponibilidad() {
		return redisponibilidad;
	}
	public void setRedisponibilidad(Integer redisponibilidad) {
		this.redisponibilidad = redisponibilidad;
	}
	public Integer getGarantia() {
		return garantia;
	}
	public void setGarantia(Integer garantia) {
		this.garantia = garantia;
	}
	public Integer getMediosDisposicion() {
		return mediosDisposicion;
	}
	public void setMediosDisposicion(Integer mediosDisposicion) {
		this.mediosDisposicion = mediosDisposicion;
	}
	public Integer getFiscal() {
		return fiscal;
	}
	public void setFiscal(Integer fiscal) {
		this.fiscal = fiscal;
	}
	public Integer getTipoBien() {
		return tipoBien;
	}
	public void setTipoBien(Integer tipoBien) {
		this.tipoBien = tipoBien;
	}
	public Integer getAntiguedadBien() {
		return antiguedadBien;
	}
	public void setAntiguedadBien(Integer antiguedadBien) {
		this.antiguedadBien = antiguedadBien;
	}
	public String getFechaCat() {
		return fechaCat;
	}
	public void setFechaCat(String fechaCat) {
		this.fechaCat = fechaCat;
	}
	public Double getCat() {
		return cat;
	}
	public void setCat(Double cat) {
		this.cat = cat;
	}
	public Integer getTipoTasa() {
		return tipoTasa;
	}
	public void setTipoTasa(Integer tipoTasa) {
		this.tipoTasa = tipoTasa;
	}
	public Integer getReferenciaTasa() {
		return referenciaTasa;
	}
	public void setReferenciaTasa(Integer referenciaTasa) {
		this.referenciaTasa = referenciaTasa;
	}
	public Integer getFormaAplicar() {
		return formaAplicar;
	}
	public void setFormaAplicar(Integer formaAplicar) {
		this.formaAplicar = formaAplicar;
	}
	public Integer getClasificacion() {
		return clasificacion;
	}
	public void setClasificacion(Integer clasificacion) {
		this.clasificacion = clasificacion;
	}
	

}
