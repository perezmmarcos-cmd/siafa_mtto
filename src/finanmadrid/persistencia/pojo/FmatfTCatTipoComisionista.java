package finanmadrid.persistencia.pojo;

import java.util.HashSet;
import java.util.Set;

/**
 * FmatfTCatTipoComisionista entity. @author MyEclipse Persistence Tools
 */

public class FmatfTCatTipoComisionista implements java.io.Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	// Fields

	private Long idTipoComisionista;
	private String descripcion;
	private Set<CatComisionistas> catComisionistases = new HashSet<CatComisionistas>(0);
	private Long idTipoPersona;
	private String abrevTipoCom;
	// Constructors

	/** default constructor */
	public FmatfTCatTipoComisionista() {
	}

	/** minimal constructor */
	public FmatfTCatTipoComisionista(Long idTipoComisionista) {
		super();
		this.idTipoComisionista = idTipoComisionista;
	}
	
	public FmatfTCatTipoComisionista(Long idTipoComisionista, String descripcion) {
		this.idTipoComisionista = idTipoComisionista;
		this.descripcion = descripcion;
	}



	public FmatfTCatTipoComisionista(Long idTipoComisionista, String descripcion,
			Set<CatComisionistas> catComisionistases, Long idTipoPersona) {
		super();
		this.idTipoComisionista = idTipoComisionista;
		this.descripcion = descripcion;
		this.catComisionistases = catComisionistases;
		this.idTipoPersona = idTipoPersona;
	}

	// Property accessors

	public Long getIdTipoComisionista() {
		return this.idTipoComisionista;
	}

	public void setIdTipoComisionista(Long idTipoComisionista) {
		this.idTipoComisionista = idTipoComisionista;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Set<CatComisionistas> getCatComisionistases() {
		return this.catComisionistases;
	}

	public void setCatComisionistases(Set<CatComisionistas> catComisionistases) {
		this.catComisionistases = catComisionistases;
	}

	public Long getIdTipoPersona() {
		return idTipoPersona;
	}

	public void setIdTipoPersona(Long idTipoPersona) {
		this.idTipoPersona = idTipoPersona;
	}

	public String getAbrevTipoCom() {
		return abrevTipoCom;
	}

	public void setAbrevTipoCom(String abrevTipoCom) {
		this.abrevTipoCom = abrevTipoCom;
	}

}