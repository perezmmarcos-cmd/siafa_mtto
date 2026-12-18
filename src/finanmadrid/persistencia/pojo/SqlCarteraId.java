package finanmadrid.persistencia.pojo;

/**
 * EmpresaCarteraSubzonaId entity. @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class SqlCarteraId implements java.io.Serializable {

	private EmpresasCartera empresasCartera;
	private Cartera cartera;
	
	public EmpresasCartera getEmpresasCartera() {
		if (empresasCartera == null){
			empresasCartera =  new EmpresasCartera();
		}
		return empresasCartera;
	}

	public void setEmpresasCartera(EmpresasCartera empresasCartera) {
		this.empresasCartera = empresasCartera;
	}

	public Cartera getCartera() {
		if (cartera == null){
			cartera =  new Cartera();
		}
		return cartera;
	}

	public void setCartera(Cartera cartera) {
		this.cartera = cartera;
	}
	
	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof SqlCarteraId))
			return false;
		SqlCarteraId castOther = (SqlCarteraId) other;

		return ((this.getEmpresasCartera() == castOther
				.getEmpresasCartera()) || (this.getEmpresasCartera() != null
				&& castOther.getEmpresasCartera() != null && this
				.getEmpresasCartera().equals(
						castOther.getEmpresasCartera())))
				&& ((this.getCartera() == castOther.getCartera()) || (this
						.getCartera() != null
						&& castOther.getCartera() != null && this
						.getCartera().equals(castOther.getCartera())));
	}

	public int hashCode() {
		int result = 17;

		result = 37
				* result
				+ (getEmpresasCartera() == null ? 0 : this
						.getEmpresasCartera().hashCode());
		result = 37
				* result
				+ (getCartera() == null ? 0 : this.getCartera()
						.hashCode());
		return result;
	}

}