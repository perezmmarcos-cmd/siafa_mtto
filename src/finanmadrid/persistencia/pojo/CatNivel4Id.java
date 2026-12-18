package finanmadrid.persistencia.pojo;

/**
 * CatNivel4Id entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class CatNivel4Id implements java.io.Serializable {

	// Fields

	private Long idNivel4;
	private CatNivel3 catNivel3;

	// Constructors

	/** default constructor */
	public CatNivel4Id() {
	}

	/** full constructor */
	public CatNivel4Id(Long idNivel4, CatNivel3 catNivel3) {
		this.idNivel4 = idNivel4;
		this.catNivel3 = catNivel3;
	}

	// Property accessors

	public Long getIdNivel4() {
		return this.idNivel4;
	}

	public void setIdNivel4(Long idNivel4) {
		this.idNivel4 = idNivel4;
	}

	public CatNivel3 getCatNivel3() {
		return this.catNivel3;
	}

	public void setCatNivel3(CatNivel3 catNivel3) {
		this.catNivel3 = catNivel3;
	}

	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof CatNivel4Id))
			return false;
		CatNivel4Id castOther = (CatNivel4Id) other;

		return ((this.getIdNivel4() == castOther.getIdNivel4()) || (this
				.getIdNivel4() != null
				&& castOther.getIdNivel4() != null && this.getIdNivel4()
				.equals(castOther.getIdNivel4())))
				&& ((this.getCatNivel3() == castOther.getCatNivel3()) || (this
						.getCatNivel3() != null
						&& castOther.getCatNivel3() != null && this
						.getCatNivel3().equals(castOther.getCatNivel3())));
	}

	public int hashCode() {
		int result = 17;

		result = 37 * result
				+ (getIdNivel4() == null ? 0 : this.getIdNivel4().hashCode());
		result = 37 * result
				+ (getCatNivel3() == null ? 0 : this.getCatNivel3().hashCode());
		return result;
	}

}