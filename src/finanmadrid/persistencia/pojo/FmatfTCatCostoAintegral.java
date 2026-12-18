package finanmadrid.persistencia.pojo;

/**
 * 
 */
@SuppressWarnings("serial")
public class FmatfTCatCostoAintegral implements java.io.Serializable {

	// Fields

	private Long idPlazo;
	private Float costoMensual;
	private Float costoMensualTotal;
	private Float costoPlazo;
	private Float costoTotalPLazo;
	
	public FmatfTCatCostoAintegral(){}
	
	public FmatfTCatCostoAintegral(Long idPlazo, Float costoMensual,
			Float costoMensualTotal, Float costoPlazo, Float costoTotalPLazo) {
		super();
		this.idPlazo = idPlazo;
		this.costoMensual = costoMensual;
		this.costoMensualTotal = costoMensualTotal;
		this.costoPlazo = costoPlazo;
		this.costoTotalPLazo = costoTotalPLazo;
	}
	
	public Long getIdPlazo() {
		return idPlazo;
	}
	public void setIdPlazo(Long idPlazo) {
		this.idPlazo = idPlazo;
	}
	public Float getCostoMensual() {
		return costoMensual;
	}
	public void setCostoMensual(Float costoMensual) {
		this.costoMensual = costoMensual;
	}
	public Float getCostoMensualTotal() {
		return costoMensualTotal;
	}
	public void setCostoMensualTotal(Float costoMensualTotal) {
		this.costoMensualTotal = costoMensualTotal;
	}
	public Float getCostoPlazo() {
		return costoPlazo;
	}
	public void setCostoPlazo(Float costoPlazo) {
		this.costoPlazo = costoPlazo;
	}
	public Float getCostoTotalPLazo() {
		return costoTotalPLazo;
	}
	public void setCostoTotalPLazo(Float costoTotalPLazo) {
		this.costoTotalPLazo = costoTotalPLazo;
	}

}