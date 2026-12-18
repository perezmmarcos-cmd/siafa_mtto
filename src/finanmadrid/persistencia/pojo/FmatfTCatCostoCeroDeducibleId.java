package finanmadrid.persistencia.pojo;

/**
 * 
 */
public class FmatfTCatCostoCeroDeducibleId implements java.io.Serializable {

	// Fields

	/**
	 * 
	 */
	private static final long serialVersionUID = -5111499146689617678L;
	/**
	 * 
	 */
	private Long idPlazo;
	private Long tipoAuto;
	
	public FmatfTCatCostoCeroDeducibleId(){}
	
	public FmatfTCatCostoCeroDeducibleId(Long idPlazo, Long tipoAuto) {
		super();
		this.idPlazo	=idPlazo;
		this.tipoAuto 	=tipoAuto;
	}

	public Long getIdPlazo() {
		return idPlazo;
	}

	public void setIdPlazo(Long idPlazo) {
		this.idPlazo = idPlazo;
	}

	public Long getTipoAuto() {
		return tipoAuto;
	}

	public void setTipoAuto(Long tipoAuto) {
		this.tipoAuto = tipoAuto;
	}
	
	
}