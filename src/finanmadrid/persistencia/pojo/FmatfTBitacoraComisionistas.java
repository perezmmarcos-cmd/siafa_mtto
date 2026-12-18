package finanmadrid.persistencia.pojo;

import java.util.Date;

/**
 * FmatfTBitacoraComisionistas entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class FmatfTBitacoraComisionistas implements java.io.Serializable 
{
	/**
	 * 
	 */
	private static final long serialVersionUID = -4238780146070735642L;
	// Fields

	private Long idBitacoraComisionista;
	private CatUsuarios catUsuarios;
	private String descripcion;
	private Date fecha;

	private Long   idComisionista;
	private CatPersonas catPersonas;
	private CatBancos catBancos;
	private CatTiposCuenta catTiposCuenta;
	private String numCuenta;
	private FmatfTCatTipoComisionista  fmatfTCatTipoComisionista;
	private String cp;
	
	// Constructors
	
	public FmatfTBitacoraComisionistas() {
		super();
	}

	public FmatfTBitacoraComisionistas(Long idBitacoraComisionista,
			CatUsuarios catUsuarios, String descripcion, Date fecha) {
		super();
		this.idBitacoraComisionista = idBitacoraComisionista;
		this.catUsuarios = catUsuarios;
		this.descripcion = descripcion;
		this.fecha = fecha;
	}
	// Property accessors

	public Long getIdBitacoraComisionista() {
		return idBitacoraComisionista;
	}

	public void setIdBitacoraComisionista(Long idBitacoraComisionista) {
		this.idBitacoraComisionista = idBitacoraComisionista;
	}

	public CatUsuarios getCatUsuarios() {
		return catUsuarios;
	}

	public void setCatUsuarios(CatUsuarios catUsuarios) {
		this.catUsuarios = catUsuarios;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	public CatPersonas getCatPersonas() {
		return catPersonas;
	}

	public void setCatPersonas(CatPersonas catPersonas) {
		this.catPersonas = catPersonas;
	}

	public CatBancos getCatBancos() {
		return catBancos;
	}

	public void setCatBancos(CatBancos catBancos) {
		this.catBancos = catBancos;
	}

	public CatTiposCuenta getCatTiposCuenta() {
		return catTiposCuenta;
	}

	public void setCatTiposCuenta(CatTiposCuenta catTiposCuenta) {
		this.catTiposCuenta = catTiposCuenta;
	}

	public String getNumCuenta() {
		return numCuenta;
	}

	public void setNumCuenta(String numCuenta) {
		this.numCuenta = numCuenta;
	}

	public FmatfTCatTipoComisionista getFmatfTCatTipoComisionista() {
		return fmatfTCatTipoComisionista;
	}

	public void setFmatfTCatTipoComisionista(FmatfTCatTipoComisionista fmatfTCatTipoComisionista) {
		this.fmatfTCatTipoComisionista = fmatfTCatTipoComisionista;
	}

	public String getCp() {
		return cp;
	}

	public void setCp(String cp) {
		this.cp = cp;
	}

	public Long getIdComisionista() {
		return idComisionista;
	}

	public void setIdComisionista(Long idComisionista) {
		this.idComisionista = idComisionista;
	}

}