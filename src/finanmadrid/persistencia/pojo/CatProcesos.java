package finanmadrid.persistencia.pojo;

import java.util.HashSet;
import java.util.Set;

/**
 * CatProcesos entity.
 * 
 * @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class CatProcesos implements java.io.Serializable {

	// Fields

	private Long idProceso;
	private String descripcion;
	private String activo;
	private String nomArchivo;
	private Set<CatTransacciones> catTransaccioneses = new HashSet<CatTransacciones>(0);

	// Constructors

	/** default constructor */
	public CatProcesos() {
	}

	public CatProcesos(Long idProceso) {
		this.idProceso = idProceso;
	}
	
	
	/** minimal constructor */
	public CatProcesos(Long idProceso, String descripcion, String activo,
			String nomArchivo) {
		this.idProceso = idProceso;
		this.descripcion = descripcion;
		this.activo = activo;
		this.nomArchivo = nomArchivo;
	}

	/** full constructor */
	public CatProcesos(Long idProceso, String descripcion, String activo,
			String nomArchivo, Set<CatTransacciones> catTransaccioneses) {
		this.idProceso = idProceso;
		this.descripcion = descripcion;
		this.activo = activo;
		this.nomArchivo = nomArchivo;
		this.catTransaccioneses = catTransaccioneses;
	}

	// Property accessors

	public Long getIdProceso() {
		return this.idProceso;
	}

	public void setIdProceso(Long idProceso) {
		this.idProceso = idProceso;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getActivo() {
		return this.activo;
	}

	public void setActivo(String activo) {
		this.activo = activo;
	}

	public String getNomArchivo() {
		return this.nomArchivo;
	}

	public void setNomArchivo(String nomArchivo) {
		this.nomArchivo = nomArchivo;
	}

	public Set<CatTransacciones> getCatTransaccioneses() {
		return this.catTransaccioneses;
	}

	public void setCatTransaccioneses(Set<CatTransacciones> catTransaccioneses) {
		this.catTransaccioneses = catTransaccioneses;
	}

}