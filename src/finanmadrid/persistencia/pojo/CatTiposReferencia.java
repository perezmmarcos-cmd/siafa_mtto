package finanmadrid.persistencia.pojo;

import java.util.HashSet;
import java.util.Set;

/**
 * CatTiposReferencia entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class CatTiposReferencia implements java.io.Serializable {

	// Fields

	private Long idTipoReferencia;
	private String descripcion;
	private Set<AsientosContables> asientosContableses = new HashSet<AsientosContables>(0);

	// Constructors

	/** default constructor */
	public CatTiposReferencia() {
	}

	/** minimal constructor */
	public CatTiposReferencia(Long idTipoReferencia) {
		this.idTipoReferencia = idTipoReferencia;
	}

	/** full constructor */
	public CatTiposReferencia(Long idTipoReferencia, String descripcion,
			Set<AsientosContables> asientosContableses) {
		this.idTipoReferencia = idTipoReferencia;
		this.descripcion = descripcion;
		this.asientosContableses = asientosContableses;
	}

	// Property accessors

	public Long getIdTipoReferencia() {
		return this.idTipoReferencia;
	}

	public void setIdTipoReferencia(Long idTipoReferencia) {
		this.idTipoReferencia = idTipoReferencia;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Set<AsientosContables> getAsientosContableses() {
		return this.asientosContableses;
	}

	public void setAsientosContableses(Set<AsientosContables> asientosContableses) {
		this.asientosContableses = asientosContableses;
	}

}