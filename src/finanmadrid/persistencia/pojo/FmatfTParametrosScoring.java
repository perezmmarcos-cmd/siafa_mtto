package finanmadrid.persistencia.pojo;


/**
 * ScoringPerfil entity. @author MyEclipse Persistence Tools
 * @author mpm
 */
public class FmatfTParametrosScoring implements java.io.Serializable {

	private static final long serialVersionUID = 1L;
	
	// Fields
	private Long   		idParamScore;
	private Float 		capacidadPago;
	private Double		ingresosMinimos;
	private Float		pctNumCuentasRech;
	private Float		pctRiesgoVivoRech;
	private Double 		montoCredCtasPre;
	private Float		PctMinRevolvente;
	private Float		PctMinPagosFijos;
	private Float		PctMinHipotecario;
	private Float 		PctMinAmex;
	
	public FmatfTParametrosScoring() {
		super();
		// TODO Auto-generated constructor stub
	}

	

	public FmatfTParametrosScoring(Long idParamScore, Float capacidadPago,
			Double ingresosMinimos, Float pctNumCuentasRech,
			Float pctRiesgoVivoRech, Double montoCredCtasPre,
			Float pctMinRevolvente, Float pctMinPagosFijos,
			Float pctMinHipotecario, Float pctMinAmex) {
		super();
		this.idParamScore = idParamScore;
		this.capacidadPago = capacidadPago;
		this.ingresosMinimos = ingresosMinimos;
		this.pctNumCuentasRech = pctNumCuentasRech;
		this.pctRiesgoVivoRech = pctRiesgoVivoRech;
		this.montoCredCtasPre = montoCredCtasPre;
		PctMinRevolvente = pctMinRevolvente;
		PctMinPagosFijos = pctMinPagosFijos;
		PctMinHipotecario = pctMinHipotecario;
		PctMinAmex = pctMinAmex;
	}



	public Long getIdParamScore() {
		return idParamScore;
	}

	public void setIdParamScore(Long idParamScore) {
		this.idParamScore = idParamScore;
	}

	public Float getCapacidadPago() {
		return capacidadPago;
	}

	public void setCapacidadPago(Float capacidadPago) {
		this.capacidadPago = capacidadPago;
	}

	public Double getIngresosMinimos() {
		return ingresosMinimos;
	}

	public void setIngresosMinimos(Double ingresosMinimos) {
		this.ingresosMinimos = ingresosMinimos;
	}

	public Float getPctNumCuentasRech() {
		return pctNumCuentasRech;
	}

	public void setPctNumCuentasRech(Float pctNumCuentasRech) {
		this.pctNumCuentasRech = pctNumCuentasRech;
	}

	public Float getPctRiesgoVivoRech() {
		return pctRiesgoVivoRech;
	}

	public void setPctRiesgoVivoRech(Float pctRiesgoVivoRech) {
		this.pctRiesgoVivoRech = pctRiesgoVivoRech;
	}

	public Double getMontoCredCtasPre() {
		return montoCredCtasPre;
	}

	public void setMontoCredCtasPre(Double montoCredCtasPre) {
		this.montoCredCtasPre = montoCredCtasPre;
	}

	public Float getPctMinRevolvente() {
		return PctMinRevolvente;
	}

	public void setPctMinRevolvente(Float pctMinRevolvente) {
		PctMinRevolvente = pctMinRevolvente;
	}

	public Float getPctMinPagosFijos() {
		return PctMinPagosFijos;
	}

	public void setPctMinPagosFijos(Float pctMinPagosFijos) {
		PctMinPagosFijos = pctMinPagosFijos;
	}

	public Float getPctMinHipotecario() {
		return PctMinHipotecario;
	}

	public void setPctMinHipotecario(Float pctMinHipotecario) {
		PctMinHipotecario = pctMinHipotecario;
	}

	public Float getPctMinAmex() {
		return PctMinAmex;
	}

	public void setPctMinAmex(Float pctMinAmex) {
		PctMinAmex = pctMinAmex;
	}
		
	
	
}
