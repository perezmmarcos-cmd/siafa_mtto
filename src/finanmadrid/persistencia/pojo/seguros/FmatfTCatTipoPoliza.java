package finanmadrid.persistencia.pojo.seguros;

import java.util.HashSet;
import java.util.Set;

/**
 * FmatfTCatTipoPoliza entity. @author MyEclipse Persistence Tools
 */

public class FmatfTCatTipoPoliza implements java.io.Serializable {

	// Fields

	private Long idTipoPoliza;
	private String descripcion;
	private Set prospectoOperacioneses = new HashSet(0);

	// Constructors

	/** default constructor */
	public FmatfTCatTipoPoliza() {
	}

	/** minimal constructor */
	public FmatfTCatTipoPoliza(Long idTipoPoliza) {
		this.idTipoPoliza = idTipoPoliza;
	}

	/** full constructor */
	public FmatfTCatTipoPoliza(Long idTipoPoliza, String descripcion,
			Set prospectoOperacioneses) {
		this.idTipoPoliza = idTipoPoliza;
		this.descripcion = descripcion;
		this.prospectoOperacioneses = prospectoOperacioneses;
	}

	// Property accessors

	public Long getIdTipoPoliza() {
		return this.idTipoPoliza;
	}

	public void setIdTipoPoliza(Long idTipoPoliza) {
		this.idTipoPoliza = idTipoPoliza;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Set getProspectoOperacioneses() {
		return this.prospectoOperacioneses;
	}

	public void setProspectoOperacioneses(Set prospectoOperacioneses) {
		this.prospectoOperacioneses = prospectoOperacioneses;
	}

}