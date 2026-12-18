package finanmadrid.persistencia.pojo.tarifas;

/**
 * RelTarifaCanal entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class RelTarifaCanal implements java.io.Serializable {

	// Fields

	private RelTarifaCanalId id;

	// Constructors

	/** default constructor */
	public RelTarifaCanal() {
	}

	public RelTarifaCanal(Long cveTarifa, Long cveCanal) {
		this.id = new RelTarifaCanalId(cveTarifa, cveCanal);
	}
	/** full constructor */
	public RelTarifaCanal(RelTarifaCanalId id) {
		this.id = id;
	}

	// Property accessors

	public RelTarifaCanalId getId() {
		return this.id;
	}

	public void setId(RelTarifaCanalId id) {
		this.id = id;
	}

}