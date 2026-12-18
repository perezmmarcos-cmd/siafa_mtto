package finanmadrid.persistencia.pojo;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

/**
 * Cobros entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class Cobros implements java.io.Serializable {

	// Fields

	private Long idCobro;
	private CatBancos catBancos;
	private CatTiposCobro catTiposCobro;
	private String archivo;
	private String ruta;
	private Date fechaCobro;
	private Date fechaCarga;
	private Long audUsuario;
	private Date audFecha;
	private Set<DetCobros> detCobroses = new HashSet<DetCobros>(0);

	// Constructors

	/** default constructor */
	public Cobros() {
	}

	/** minimal constructor */
	public Cobros(Long idCobro, CatBancos catBancos, CatTiposCobro catTiposCobro) {
		this.idCobro = idCobro;
		this.catBancos = catBancos;
		this.catTiposCobro = catTiposCobro;
	}

	/** full constructor */
	public Cobros(Long idCobro, CatBancos catBancos,
			CatTiposCobro catTiposCobro, String archivo, String ruta,
			Date fechaCobro, Date fechaCarga, Long audUsuario, Date audFecha,
			Set<DetCobros> detCobroses) {
		this.idCobro = idCobro;
		this.catBancos = catBancos;
		this.catTiposCobro = catTiposCobro;
		this.archivo = archivo;
		this.ruta = ruta;
		this.fechaCobro = fechaCobro;
		this.fechaCarga = fechaCarga;
		this.audUsuario = audUsuario;
		this.audFecha = audFecha;
		this.detCobroses = detCobroses;
	}

	// Property accessors

	public Long getIdCobro() {
		return this.idCobro;
	}

	public void setIdCobro(Long idCobro) {
		this.idCobro = idCobro;
	}

	public CatBancos getCatBancos() {
		return this.catBancos;
	}

	public void setCatBancos(CatBancos catBancos) {
		this.catBancos = catBancos;
	}

	public CatTiposCobro getCatTiposCobro() {
		return this.catTiposCobro;
	}

	public void setCatTiposCobro(CatTiposCobro catTiposCobro) {
		this.catTiposCobro = catTiposCobro;
	}

	public String getArchivo() {
		return this.archivo;
	}

	public void setArchivo(String archivo) {
		this.archivo = archivo;
	}

	public String getRuta() {
		return this.ruta;
	}

	public void setRuta(String ruta) {
		this.ruta = ruta;
	}

	public Date getFechaCobro() {
		return this.fechaCobro;
	}

	public void setFechaCobro(Date fechaCobro) {
		this.fechaCobro = fechaCobro;
	}

	public Date getFechaCarga() {
		return this.fechaCarga;
	}

	public void setFechaCarga(Date fechaCarga) {
		this.fechaCarga = fechaCarga;
	}

	public Long getAudUsuario() {
		return this.audUsuario;
	}

	public void setAudUsuario(Long audUsuario) {
		this.audUsuario = audUsuario;
	}

	public Date getAudFecha() {
		return this.audFecha;
	}

	public void setAudFecha(Date audFecha) {
		this.audFecha = audFecha;
	}

	public Set<DetCobros> getDetCobroses() {
		return this.detCobroses;
	}

	public void setDetCobroses(Set<DetCobros> detCobroses) {
		this.detCobroses = detCobroses;
	}

}