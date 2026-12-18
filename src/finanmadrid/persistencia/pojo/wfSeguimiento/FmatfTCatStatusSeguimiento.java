package finanmadrid.persistencia.pojo.wfSeguimiento;

import java.util.HashSet;
import java.util.Set;

/**
 * FmatfTCatStatusSeguimiento entity. @author MyEclipse Persistence Tools
 */

public class FmatfTCatStatusSeguimiento implements java.io.Serializable {

	// Fields

	/**
	 * 
	 */
	private static final long serialVersionUID = 2029137605347928125L;
	private Short idStatusSeguimiento;
	private String descripcion;
	private Set fmatfTBitacoraSeguimOpers = new HashSet(0);

	// Constructors

	/** default constructor */
	public FmatfTCatStatusSeguimiento() {
	}

	/** minimal constructor */
	public FmatfTCatStatusSeguimiento(Short idStatusSeguimiento) {
		this.idStatusSeguimiento = idStatusSeguimiento;
	}

	/** full constructor */
	public FmatfTCatStatusSeguimiento(Short idStatusSeguimiento,
			String descripcion, Set fmatfTBitacoraSeguimOpers) {
		this.idStatusSeguimiento = idStatusSeguimiento;
		this.descripcion = descripcion;
		this.fmatfTBitacoraSeguimOpers = fmatfTBitacoraSeguimOpers;
	}

	// Property accessors

	public Short getIdStatusSeguimiento() {
		return this.idStatusSeguimiento;
	}

	public void setIdStatusSeguimiento(Short idStatusSeguimiento) {
		this.idStatusSeguimiento = idStatusSeguimiento;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Set getFmatfTBitacoraSeguimOpers() {
		return this.fmatfTBitacoraSeguimOpers;
	}

	public void setFmatfTBitacoraSeguimOpers(Set fmatfTBitacoraSeguimOpers) {
		this.fmatfTBitacoraSeguimOpers = fmatfTBitacoraSeguimOpers;
	}

}