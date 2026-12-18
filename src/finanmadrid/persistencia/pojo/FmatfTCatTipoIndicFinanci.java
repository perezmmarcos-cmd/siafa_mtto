package finanmadrid.persistencia.pojo;

import java.util.HashSet;
import java.util.Set;

/**
 * FmatfTCatTipoIndicFinanci entity. @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class FmatfTCatTipoIndicFinanci implements java.io.Serializable {

	// Fields

	private Short idTipoIndic;
	private String nombre;
	private String descripcion;
	private Set<FmatfTIndicadoresFinanci> fmatfTIndicadoresFinancis = new HashSet<FmatfTIndicadoresFinanci>(0);

	// Constructors

	/** default constructor */
	public FmatfTCatTipoIndicFinanci() {
	}

	/** minimal constructor */
	public FmatfTCatTipoIndicFinanci(Short idTipoIndic) {
		this.idTipoIndic = idTipoIndic;
	}

	/** full constructor */
	public FmatfTCatTipoIndicFinanci(Short idTipoIndic, String nombre, String descripcion, Set<FmatfTIndicadoresFinanci> fmatfTIndicadoresFinancis) {
		this.idTipoIndic = idTipoIndic;
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.fmatfTIndicadoresFinancis = fmatfTIndicadoresFinancis;
	}

	// Property accessors

	public Short getIdTipoIndic() {
		return this.idTipoIndic;
	}

	public void setIdTipoIndic(Short idTipoIndic) {
		this.idTipoIndic = idTipoIndic;
	}

	public String getNombre() {
		return this.nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Set<FmatfTIndicadoresFinanci> getFmatfTIndicadoresFinancis() {
		return this.fmatfTIndicadoresFinancis;
	}

	public void setFmatfTIndicadoresFinancis(Set<FmatfTIndicadoresFinanci> fmatfTIndicadoresFinancis) {
		this.fmatfTIndicadoresFinancis = fmatfTIndicadoresFinancis;
	}

}