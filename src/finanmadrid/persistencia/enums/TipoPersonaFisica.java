package finanmadrid.persistencia.enums;

/**
 * 
 * @author AMARROQUIN
 *
 */
public enum TipoPersonaFisica {
	PFAE(1), PF(2);
	
	private final Integer id;

	private TipoPersonaFisica(Integer id) {
		this.id = id;
	}

	public Integer getId() {
		return id;
	}
	
}
