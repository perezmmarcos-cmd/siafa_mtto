package finanmadrid.persistencia.pojo;

public class FmatfTCatSeguroVidaPlazo implements java.io.Serializable {
	private static final long serialVersionUID = 8278759979606790539L;
	
	private Long idPlazo;
	private Float primaTotal;
	private Float primaTotal70mas;
	
	public FmatfTCatSeguroVidaPlazo(){
		
	}
	
	public FmatfTCatSeguroVidaPlazo(Long idPlazo, Float primaTotal) {
		super();
		this.idPlazo = idPlazo;
		this.primaTotal = primaTotal;
	}
	
	public FmatfTCatSeguroVidaPlazo(Long idPlazo, Float primaTotal, Float primaTotal70mas) {
		super();
		this.idPlazo = idPlazo;
		this.primaTotal = primaTotal;
		this.primaTotal70mas = primaTotal70mas;
	}

	public Long getIdPlazo() {
		return idPlazo;
	}
	public void setIdPlazo(Long idPlazo) {
		this.idPlazo = idPlazo;
	}

	public Float getPrimaTotal() {
		return primaTotal;
	}

	public void setPrimaTotal(Float primaTotal) {
		this.primaTotal = primaTotal;
	}

	public Float getPrimaTotal70mas() {
		return primaTotal70mas;
	}

	public void setPrimaTotal70mas(Float primaTotal70mas) {
		this.primaTotal70mas = primaTotal70mas;
	}
	
	
}