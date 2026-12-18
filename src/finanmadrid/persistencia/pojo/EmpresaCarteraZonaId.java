package finanmadrid.persistencia.pojo;

/**
 * EmpresaCarteraZonaId entity. @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class EmpresaCarteraZonaId implements java.io.Serializable {

	// Fields

	private EmpresasCartera empresasCartera;
	private Cartera cartera;
	private CatEstados catEstados;

	// Constructors

	/** default constructor */
	public EmpresaCarteraZonaId() {
	}
	
	
	public EmpresaCarteraZonaId(EmpresasCartera empresasCartera, Cartera cartera) {
		super();
		this.empresasCartera = empresasCartera;
		this.cartera = cartera;
	}

	/** full constructor */
	public EmpresaCarteraZonaId(EmpresasCartera empresasCartera,
			Cartera cartera, CatEstados catEstados) {
		this.empresasCartera = empresasCartera;
		this.cartera = cartera;
		this.catEstados = catEstados;
	}
	
	/** full constructor */
	public EmpresaCarteraZonaId(Integer idEmpresaCartera, Short idCartera, Long cveEstado) {
		this.empresasCartera = new EmpresasCartera(idEmpresaCartera);
		this.cartera = new Cartera(idCartera);
		this.catEstados = new CatEstados(cveEstado);
	}

	// Property accessors

	public EmpresasCartera getEmpresasCartera() {
		return this.empresasCartera;
	}

	public void setEmpresasCartera(EmpresasCartera empresasCartera) {
		this.empresasCartera = empresasCartera;
	}


	public Cartera getCartera() {
		return cartera;
	}

	public void setCartera(Cartera cartera) {
		this.cartera = cartera;
	}

	public CatEstados getCatEstados() {
		return this.catEstados;
	}

	public void setCatEstados(CatEstados catEstados) {
		this.catEstados = catEstados;
	}

	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof EmpresaCarteraZonaId))
			return false;
		EmpresaCarteraZonaId castOther = (EmpresaCarteraZonaId) other;

		return ((this.getEmpresasCartera() == castOther.getEmpresasCartera()) || (this
				.getEmpresasCartera() != null
				&& castOther.getEmpresasCartera() != null && this
				.getEmpresasCartera().equals(castOther.getEmpresasCartera())))
				&& ((this.getCartera() == castOther.getCartera()) || (this
						.getCartera() != null
						&& castOther.getCartera() != null && this
						.getCartera().equals(castOther.getCartera())))
				&& ((this.getCatEstados() == castOther.getCatEstados()) || (this
						.getCatEstados() != null
						&& castOther.getCatEstados() != null && this
						.getCatEstados().equals(castOther.getCatEstados())));
	}

	public int hashCode() {
		int result = 17;

		result = 37
				* result
				+ (getEmpresasCartera() == null ? 0 : this.getEmpresasCartera()
						.hashCode());
		result = 37 * result
				+ (getCartera() == null ? 0 : this.getCartera().hashCode());
		result = 37
				* result
				+ (getCatEstados() == null ? 0 : this.getCatEstados()
						.hashCode());
		return result;
	}

}