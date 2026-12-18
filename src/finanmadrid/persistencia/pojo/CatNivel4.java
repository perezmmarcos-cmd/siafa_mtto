package finanmadrid.persistencia.pojo;

import java.util.HashSet;
import java.util.Set;

/**
 * CatNivel4 entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class CatNivel4 implements java.io.Serializable {

	// Fields

	private CatNivel4Id id;
	private String descripcion;
	private String cveNivel4;
	private String visible;
	private Set<CatNivel5> catNivel5s = new HashSet<CatNivel5>(0);
	private Set<DatosPerNiveles> datosPerNiveleses = new HashSet<DatosPerNiveles>(0);

	// Constructors

	/** default constructor */
	public CatNivel4() {
	}

	/** minimal constructor */
	public CatNivel4(CatNivel4Id id, String descripcion) {
		this.id = id;
		this.descripcion = descripcion;
	}

	/** full constructor */
	public CatNivel4(CatNivel4Id id, String descripcion, String cveNivel4,
			Set<CatNivel5> catNivel5s, Set<DatosPerNiveles> datosPerNiveleses) {
		this.id = id;
		this.descripcion = descripcion;
		this.cveNivel4 = cveNivel4;
		this.catNivel5s = catNivel5s;
		this.datosPerNiveleses = datosPerNiveleses;
	}

	// Property accessors

	public CatNivel4Id getId() {
		return this.id;
	}

	public void setId(CatNivel4Id id) {
		this.id = id;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getCveNivel4() {
		return this.cveNivel4;
	}

	public void setCveNivel4(String cveNivel4) {
		this.cveNivel4 = cveNivel4;
	}

	public Set<CatNivel5> getCatNivel5s() {
		return this.catNivel5s;
	}

	public void setCatNivel5s(Set<CatNivel5> catNivel5s) {
		this.catNivel5s = catNivel5s;
	}

	public Set<DatosPerNiveles> getDatosPerNiveleses() {
		return this.datosPerNiveleses;
	}

	public void setDatosPerNiveleses(Set<DatosPerNiveles> datosPerNiveleses) {
		this.datosPerNiveleses = datosPerNiveleses;
	}

	public String getVisible() {
		return visible;
	}

	public void setVisible(String visible) {
		this.visible = visible;
	}

	public CatNivel4(CatNivel4Id id, String descripcion, String cveNivel4,
			String visible, Set<CatNivel5> catNivel5s, Set<DatosPerNiveles> datosPerNiveleses) {
		super();
		this.id = id;
		this.descripcion = descripcion;
		this.cveNivel4 = cveNivel4;
		this.visible = visible;
		this.catNivel5s = catNivel5s;
		this.datosPerNiveleses = datosPerNiveleses;
	}

}