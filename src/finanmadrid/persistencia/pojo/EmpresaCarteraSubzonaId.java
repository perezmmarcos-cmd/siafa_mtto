package finanmadrid.persistencia.pojo;

/**
 * EmpresaCarteraSubzonaId entity. @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class EmpresaCarteraSubzonaId implements java.io.Serializable {

	// Fields

	private EmpresaCarteraZona empresaCarteraZona;
	private CatCiudades catCiudades;

	// Constructors

	/** default constructor */
	public EmpresaCarteraSubzonaId() {
	}

	public EmpresaCarteraSubzonaId(EmpresaCarteraZona empresaCarteraZona) {
		super();
		this.empresaCarteraZona = empresaCarteraZona;
	}


	/** full constructor */
	public EmpresaCarteraSubzonaId(EmpresaCarteraZona empresaCarteraZona,
			CatCiudades catCiudades) {
		this.empresaCarteraZona = empresaCarteraZona;
		this.catCiudades = catCiudades;
	}
	
	public EmpresaCarteraSubzonaId(Integer idEmpresaCartera, Short idCartera, Long cveEstado, Long cveCiudad) {
		this.empresaCarteraZona = new EmpresaCarteraZona(idEmpresaCartera, idCartera, cveEstado);
		this.catCiudades = new CatCiudades(cveCiudad);
	}

	// Property accessors

	public EmpresaCarteraZona getEmpresaCarteraZona() {
		return this.empresaCarteraZona;
	}

	public void setEmpresaCarteraZona(EmpresaCarteraZona empresaCarteraZona) {
		this.empresaCarteraZona = empresaCarteraZona;
	}

	public CatCiudades getCatCiudades() {
		return this.catCiudades;
	}

	public void setCatCiudades(CatCiudades catCiudades) {
		this.catCiudades = catCiudades;
	}

	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof EmpresaCarteraSubzonaId))
			return false;
		EmpresaCarteraSubzonaId castOther = (EmpresaCarteraSubzonaId) other;

		return ((this.getEmpresaCarteraZona() == castOther
				.getEmpresaCarteraZona()) || (this.getEmpresaCarteraZona() != null
				&& castOther.getEmpresaCarteraZona() != null && this
				.getEmpresaCarteraZona().equals(
						castOther.getEmpresaCarteraZona())))
				&& ((this.getCatCiudades() == castOther.getCatCiudades()) || (this
						.getCatCiudades() != null
						&& castOther.getCatCiudades() != null && this
						.getCatCiudades().equals(castOther.getCatCiudades())));
	}

	public int hashCode() {
		int result = 17;

		result = 37
				* result
				+ (getEmpresaCarteraZona() == null ? 0 : this
						.getEmpresaCarteraZona().hashCode());
		result = 37
				* result
				+ (getCatCiudades() == null ? 0 : this.getCatCiudades()
						.hashCode());
		return result;
	}

}