package finanmadrid.persistencia.pojo;

import java.util.HashSet;
import java.util.Set;

/**
 * CatTiposPenalizacion entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class CatTiposPenalizacion implements java.io.Serializable {

	// Fields

	private Long idTipoPenalizacion;
	private String descripcion;
	private Set<Penalizaciones> penalizacioneses = new HashSet<Penalizaciones>(0);

	// Constructors

	/** default constructor */
	public CatTiposPenalizacion() {
	}
	
	public CatTiposPenalizacion(Long idTipoPenalizacion) {
		super();
		this.idTipoPenalizacion = idTipoPenalizacion;
	}



	/** minimal constructor */
	public CatTiposPenalizacion(Long idTipoPenalizacion, String descripcion) {
		this.idTipoPenalizacion = idTipoPenalizacion;
		this.descripcion = descripcion;
	}

	/** full constructor */
	public CatTiposPenalizacion(Long idTipoPenalizacion, String descripcion,
			Set<Penalizaciones> penalizacioneses) {
		this.idTipoPenalizacion = idTipoPenalizacion;
		this.descripcion = descripcion;
		this.penalizacioneses = penalizacioneses;
	}

	// Property accessors

	public Long getIdTipoPenalizacion() {
		return this.idTipoPenalizacion;
	}

	public void setIdTipoPenalizacion(Long idTipoPenalizacion) {
		this.idTipoPenalizacion = idTipoPenalizacion;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Set<Penalizaciones> getPenalizacioneses() {
		return this.penalizacioneses;
	}

	public void setPenalizacioneses(Set<Penalizaciones> penalizacioneses) {
		this.penalizacioneses = penalizacioneses;
	}

}