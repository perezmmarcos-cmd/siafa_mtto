package finanmadrid.persistencia.pojo;

/**
 * 
 */
public class FmatfTCatComisionLocalizador implements java.io.Serializable {

	// Fields

	/**
	 * 
	 */
	private static final long serialVersionUID = 7078178776256465760L;
	/**
	 * 
	 */
	private Float id_plazo_localizador;
	private Float comision;
	
	
	public FmatfTCatComisionLocalizador(Float id_plazo_localizador,
			Float comision) {
		super();
		this.id_plazo_localizador = id_plazo_localizador;
		this.comision = comision;
	}
	
	public FmatfTCatComisionLocalizador() {
	
	}

	public Float getId_plazo_localizador() {
		return id_plazo_localizador;
	}
	public void setId_plazo_localizador(Float id_plazo_localizador) {
		this.id_plazo_localizador = id_plazo_localizador;
	}
	public Float getComision() {
		return comision;
	}
	public void setComision(Float comision) {
		this.comision = comision;
	}


	
}