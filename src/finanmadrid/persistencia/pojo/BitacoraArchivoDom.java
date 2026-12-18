package finanmadrid.persistencia.pojo;

import java.util.Date;

/**
 * BitacoraArchivoDom entity.
 * 
 * @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class BitacoraArchivoDom implements java.io.Serializable {

	// Fields

	private Long idBitacoraArchivoDom;
	private CatBancos catBancos;
	private String archivo;
	private String ruta;
	private Date fechaCreacion;
	private Long audUsuario;

	// Constructors

	/** default constructor */
	public BitacoraArchivoDom() {
	}

	/** minimal constructor */
	public BitacoraArchivoDom(Long idBitacoraArchivoDom) {
		this.idBitacoraArchivoDom = idBitacoraArchivoDom;
	}

	/** full constructor */
	public BitacoraArchivoDom(Long idBitacoraArchivoDom, CatBancos catBancos,
			String archivo, String ruta, Date fechaCreacion, Long audUsuario) {
		this.idBitacoraArchivoDom = idBitacoraArchivoDom;
		this.catBancos = catBancos;
		this.archivo = archivo;
		this.ruta = ruta;
		this.fechaCreacion = fechaCreacion;
		this.audUsuario = audUsuario;
	}

	// Property accessors

	public Long getIdBitacoraArchivoDom() {
		return this.idBitacoraArchivoDom;
	}

	public void setIdBitacoraArchivoDom(Long idBitacoraArchivoDom) {
		this.idBitacoraArchivoDom = idBitacoraArchivoDom;
	}

	public CatBancos getCatBancos() {
		return this.catBancos;
	}

	public void setCatBancos(CatBancos catBancos) {
		this.catBancos = catBancos;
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

	public Date getFechaCreacion() {
		return this.fechaCreacion;
	}

	public void setFechaCreacion(Date fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	public Long getAudUsuario() {
		return this.audUsuario;
	}

	public void setAudUsuario(Long audUsuario) {
		this.audUsuario = audUsuario;
	}

}