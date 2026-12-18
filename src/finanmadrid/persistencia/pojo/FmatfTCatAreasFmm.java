package finanmadrid.persistencia.pojo;

import java.util.HashSet;
import java.util.Set;

/**
 * FmatfTCatAreasFmm entity. @author MyEclipse Persistence Tools
 */

public class FmatfTCatAreasFmm implements java.io.Serializable {

	// Fields

	private Short idArea;
	private String descripcion;
	private Set fmatfTCatRechazoses = new HashSet(0);

	// Constructors

	/** default constructor */
	public FmatfTCatAreasFmm() {
	}

	/** full constructor */
	public FmatfTCatAreasFmm(String descripcion, Set fmatfTCatRechazoses) {
		this.descripcion = descripcion;
		this.fmatfTCatRechazoses = fmatfTCatRechazoses;
	}

	// Property accessors

	public Short getIdArea() {
		return this.idArea;
	}

	public void setIdArea(Short idArea) {
		this.idArea = idArea;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Set getFmatfTCatRechazoses() {
		return this.fmatfTCatRechazoses;
	}

	public void setFmatfTCatRechazoses(Set fmatfTCatRechazoses) {
		this.fmatfTCatRechazoses = fmatfTCatRechazoses;
	}

}