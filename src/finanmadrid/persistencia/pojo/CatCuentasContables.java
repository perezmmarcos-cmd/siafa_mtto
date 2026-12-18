package finanmadrid.persistencia.pojo;

import java.util.HashSet;
import java.util.Set;

/**
 * CatCuentasContables entity.
 * 
 * @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class CatCuentasContables implements java.io.Serializable {

	// Fields

	private Long idCuenta;
	private CatBancos catBancos;
	private String descripcion;
	private Set<CatGuias> catGuiases = new HashSet<CatGuias>(0);
	private Set<AsientosContables> asientosContableses = new HashSet<AsientosContables>(0);

	
	private FmatfTCatEstatusCartera fmatfTCatEstatusCartera;
	private FmatfTCatTiposCartera fmatfTCatTiposCartera;

	
	// Constructors

	/** default constructor */
	public CatCuentasContables() {
	}

	/** minimal constructor */
	public CatCuentasContables(Long idCuenta) {
		this.idCuenta = idCuenta;
	}

	/** full constructor */
	public CatCuentasContables(Long idCuenta, CatBancos catBancos,
			String descripcion, Set<CatGuias>  catGuiases, Set<AsientosContables> asientosContableses) {
		this.idCuenta = idCuenta;
		this.catBancos = catBancos;
		this.descripcion = descripcion;
		this.catGuiases = catGuiases;
		this.asientosContableses = asientosContableses;
	}

	// Property accessors

	public Long getIdCuenta() {
		return this.idCuenta;
	}

	public void setIdCuenta(Long idCuenta) {
		this.idCuenta = idCuenta;
	}

	public CatBancos getCatBancos() {
		return this.catBancos;
	}

	public void setCatBancos(CatBancos catBancos) {
		this.catBancos = catBancos;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Set<CatGuias>  getCatGuiases() {
		return this.catGuiases;
	}

	public void setCatGuiases(Set<CatGuias>  catGuiases) {
		this.catGuiases = catGuiases;
	}

	public Set<AsientosContables>  getAsientosContableses() {
		return this.asientosContableses;
	}

	public void setAsientosContableses(Set<AsientosContables> asientosContableses) {
		this.asientosContableses = asientosContableses;
	}

	public FmatfTCatEstatusCartera getFmatfTCatEstatusCartera() {
		return fmatfTCatEstatusCartera;
	}

	public void setFmatfTCatEstatusCartera(
			FmatfTCatEstatusCartera fmatfTCatEstatusCartera) {
		this.fmatfTCatEstatusCartera = fmatfTCatEstatusCartera;
	}

	public FmatfTCatTiposCartera getFmatfTCatTiposCartera() {
		return fmatfTCatTiposCartera;
	}

	public void setFmatfTCatTiposCartera(FmatfTCatTiposCartera fmatfTCatTiposCartera) {
		this.fmatfTCatTiposCartera = fmatfTCatTiposCartera;
	}
	
	
}