package finanmadrid.persistencia.pojo;

/**
 * EmpresaCarteraZona entity. @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class EmpresaCarteraZona implements java.io.Serializable {

	// Fields

	private EmpresaCarteraZonaId id;

	// Constructors

	/** default constructor */
	public EmpresaCarteraZona() {
	}

	/** full constructor */
	public EmpresaCarteraZona(EmpresaCarteraZonaId id) {
		this.id = id;
	}
	
	public EmpresaCarteraZona(EmpresasCartera empresaCartera, Cartera cartera, CatEstados estado) {
		this.id = new EmpresaCarteraZonaId(empresaCartera, cartera, estado);
	}
	
	public EmpresaCarteraZona(Integer idEmpresaCartera, Short idCartera, Long cveEstado) {
		this.id = new EmpresaCarteraZonaId(idEmpresaCartera, idCartera, cveEstado);
	}

	// Property accessors

	public EmpresaCarteraZonaId getId() {
		return this.id;
	}

	public void setId(EmpresaCarteraZonaId id) {
		this.id = id;
	}

}