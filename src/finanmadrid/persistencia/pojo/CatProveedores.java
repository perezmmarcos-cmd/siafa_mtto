package finanmadrid.persistencia.pojo;

import java.util.HashSet;
import java.util.Set;

/**
 * CatProveedores entity.
 * 
 * @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class CatProveedores implements java.io.Serializable {

	private Long idProveedor;
	private String nombre;
	private String contacto;
	private String provRfc;
	private String email;
	private String activo;
	private CatBancos catBancos;
	private Long      cveTipocuenta;
	private String    numCuenta;
	private Set<RelPagoProveedor> relPagoProveedors = new HashSet<RelPagoProveedor>(0);
	private Set<RelProveedorDomicilios> relProveedorDomicilioses = new HashSet<RelProveedorDomicilios>(0);
	private Set<RelProveedorTelefonos> relProveedorTelefonoses = new HashSet<RelProveedorTelefonos>(0);
	private Set<RelAccFinanProv> relAccFinanProvs = new HashSet<RelAccFinanProv>(0);
	private Set<CatPagosLocalizador> catPagosLocalizadors = new HashSet<CatPagosLocalizador>(0);

	public CatProveedores() {
	}

	public CatProveedores(Long idProveedor) {
		this.idProveedor = idProveedor;
	}

	public CatProveedores(Long idProveedor, String nombre, String provRfc) {
		this.idProveedor = idProveedor;
		this.nombre = nombre;
		this.provRfc = provRfc;
	}
	
	public CatProveedores(Long idProveedor, String nombre, String contacto,
			String provRfc, String email, String activo, CatBancos catBancos,
			Long cveTipocuenta, String numCuenta,
			Set<RelPagoProveedor> relPagoProveedors,
			Set<RelProveedorDomicilios> relProveedorDomicilioses,
			Set<RelProveedorTelefonos> relProveedorTelefonoses,
			Set<RelAccFinanProv> relAccFinanProvs,
			Set<CatPagosLocalizador> catPagosLocalizadors) {
		super();
		this.idProveedor = idProveedor;
		this.nombre = nombre;
		this.contacto = contacto;
		this.provRfc = provRfc;
		this.email = email;
		this.activo = activo;
		this.catBancos = catBancos;
		this.cveTipocuenta = cveTipocuenta;
		this.numCuenta = numCuenta;
		this.relPagoProveedors = relPagoProveedors;
		this.relProveedorDomicilioses = relProveedorDomicilioses;
		this.relProveedorTelefonoses = relProveedorTelefonoses;
		this.relAccFinanProvs = relAccFinanProvs;
		this.catPagosLocalizadors = catPagosLocalizadors;
	}

	public Long getIdProveedor() {
		return this.idProveedor;
	}

	public void setIdProveedor(Long idProveedor) {
		this.idProveedor = idProveedor;
	}

	public String getNombre() {
		return this.nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getContacto() {
		return this.contacto;
	}

	public void setContacto(String contacto) {
		this.contacto = contacto;
	}

	public String getProvRfc() {
		return this.provRfc;
	}

	public void setProvRfc(String provRfc) {
		this.provRfc = provRfc;
	}

	public String getEmail() {
		return this.email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getActivo() {
		return activo;
	}

	public void setActivo(String activo) {
		this.activo = activo;
	}

	public Set<RelPagoProveedor> getRelPagoProveedors() {
		return relPagoProveedors;
	}

	public void setRelPagoProveedors(Set<RelPagoProveedor> relPagoProveedors) {
		this.relPagoProveedors = relPagoProveedors;
	}

	public Set<RelProveedorDomicilios> getRelProveedorDomicilioses() {
		return relProveedorDomicilioses;
	}

	public void setRelProveedorDomicilioses(
			Set<RelProveedorDomicilios> relProveedorDomicilioses) {
		this.relProveedorDomicilioses = relProveedorDomicilioses;
	}

	public Set<RelProveedorTelefonos> getRelProveedorTelefonoses() {
		return relProveedorTelefonoses;
	}

	public void setRelProveedorTelefonoses(
			Set<RelProveedorTelefonos> relProveedorTelefonoses) {
		this.relProveedorTelefonoses = relProveedorTelefonoses;
	}

	public Set<RelAccFinanProv> getRelAccFinanProvs() {
		return relAccFinanProvs;
	}

	public void setRelAccFinanProvs(Set<RelAccFinanProv> relAccFinanProvs) {
		this.relAccFinanProvs = relAccFinanProvs;
	}

	public Set<CatPagosLocalizador> getCatPagosLocalizadors() {
		return catPagosLocalizadors;
	}

	public void setCatPagosLocalizadors(
			Set<CatPagosLocalizador> catPagosLocalizadors) {
		this.catPagosLocalizadors = catPagosLocalizadors;
	}

	public CatBancos getCatBancos() {
		return catBancos;
	}

	public void setCatBancos(CatBancos catBancos) {
		this.catBancos = catBancos;
	}

	public Long getCveTipocuenta() {
		return cveTipocuenta;
	}

	public void setCveTipocuenta(Long cveTipocuenta) {
		this.cveTipocuenta = cveTipocuenta;
	}

	public String getNumCuenta() {
		return numCuenta;
	}

	public void setNumCuenta(String numCuenta) {
		this.numCuenta = numCuenta;
	}

	
}