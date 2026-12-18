package finanmadrid.persistencia.pojo;

import java.util.HashSet;
import java.util.Set;

/**
 * FmatfTCatEstatusCartera entity. @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class FmatfTCatEstatusCartera implements java.io.Serializable {

	// Fields

	private Long idEstatusCartera;
	private String descripcion;
	private Set<Operaciones> operacioneses = new HashSet<Operaciones>(0);

	// Constructors

	/** default constructor */
	public FmatfTCatEstatusCartera() {
	}

	/** minimal constructor */
	public FmatfTCatEstatusCartera(Long idEstatusCartera) {
		this.idEstatusCartera = idEstatusCartera;
	}

	/** full constructor */
	public FmatfTCatEstatusCartera(Long idEstatusCartera, String descripcion, Set<Operaciones> operacioneses) {
		this.idEstatusCartera = idEstatusCartera;
		this.descripcion = descripcion;
		this.operacioneses = operacioneses;
	}

	// Property accessors

	public Long getIdEstatusCartera() {
		return this.idEstatusCartera;
	}

	public void setIdEstatusCartera(Long idEstatusCartera) {
		this.idEstatusCartera = idEstatusCartera;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Set<Operaciones> getOperacioneses() {
		return this.operacioneses;
	}

	public void setOperacioneses(Set<Operaciones> operacioneses) {
		this.operacioneses = operacioneses;
	}

}