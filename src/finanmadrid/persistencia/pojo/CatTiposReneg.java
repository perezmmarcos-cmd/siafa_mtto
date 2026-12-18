package finanmadrid.persistencia.pojo;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

/**
 * CatTiposReneg entity. @author MyEclipse Persistence Tools
 */

public class CatTiposReneg implements java.io.Serializable {

	// Fields

	private Long idTipoReneg;
	private String descripcion;
	private Date fechaAlta;
	private Date fechaBaja;
	private Set operacioneses = new HashSet(0);

	// Constructors

	/** default constructor */
	public CatTiposReneg() {
	}

	/** minimal constructor */
	public CatTiposReneg(Long idTipoReneg) {
		this.idTipoReneg = idTipoReneg;
	}

	/** full constructor */
	public CatTiposReneg(Long idTipoReneg, String descripcion, Date fechaAlta, Date fechaBaja, Set operacioneses) {
		this.idTipoReneg = idTipoReneg;
		this.descripcion = descripcion;
		this.fechaAlta = fechaAlta;
		this.fechaBaja = fechaBaja;
		this.operacioneses = operacioneses;
	}

	// Property accessors

	public Long getIdTipoReneg() {
		return this.idTipoReneg;
	}

	public void setIdTipoReneg(Long idTipoReneg) {
		this.idTipoReneg = idTipoReneg;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Date getFechaAlta() {
		return this.fechaAlta;
	}

	public void setFechaAlta(Date fechaAlta) {
		this.fechaAlta = fechaAlta;
	}

	public Date getFechaBaja() {
		return this.fechaBaja;
	}

	public void setFechaBaja(Date fechaBaja) {
		this.fechaBaja = fechaBaja;
	}

	public Set getOperacioneses() {
		return this.operacioneses;
	}

	public void setOperacioneses(Set operacioneses) {
		this.operacioneses = operacioneses;
	}

}