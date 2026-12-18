package finanmadrid.persistencia.pojo;

public class FmatftBaremoImporteFinan implements java.io.Serializable {

	private static final long serialVersionUID = 1;
	
	private Long   idImporteFinan;
	private Double desde;
	private Double hasta;
	private Double porcentaje;
	private Double sueldoFijoA;
	private Double sueldoFijoB;
	private Double complemento;
	private Double gasolina;
	private Long   periodo;
	private String activo;

	public FmatftBaremoImporteFinan(Long idImporteFinan, Double desde,
			Double hasta, Double porcentaje, Double sueldoFijoA,
			Double sueldoFijoB, Double complemento, Double gasolina,
			Long periodo, String activo) {
		super();
		this.idImporteFinan = idImporteFinan;
		this.desde = desde;
		this.hasta = hasta;
		this.porcentaje = porcentaje;
		this.sueldoFijoA = sueldoFijoA;
		this.sueldoFijoB = sueldoFijoB;
		this.complemento = complemento;
		this.gasolina = gasolina;
		this.periodo = periodo;
		this.activo = activo;
	}

	public FmatftBaremoImporteFinan() {
	}
	
	public Long getPeriodo() {
		return periodo;
	}

	public void setPeriodo(Long periodo) {
		this.periodo = periodo;
	}

	public Double getSueldoFijoA() {
		return sueldoFijoA;
	}

	public void setSueldoFijoA(Double sueldoFijoA) {
		this.sueldoFijoA = sueldoFijoA;
	}

	public Double getSueldoFijoB() {
		return sueldoFijoB;
	}

	public void setSueldoFijoB(Double sueldoFijoB) {
		this.sueldoFijoB = sueldoFijoB;
	}

	public Double getComplemento() {
		return complemento;
	}

	public void setComplemento(Double complemento) {
		this.complemento = complemento;
	}

	public Double getGasolina() {
		return gasolina;
	}

	public void setGasolina(Double gasolina) {
		this.gasolina = gasolina;
	}

	public Long getIdImporteFinan() {
		return idImporteFinan;
	}

	public void setIdImporteFinan(Long idImporteFinan) {
		this.idImporteFinan = idImporteFinan;
	}

	public Double getDesde() {
		return desde;
	}

	public void setDesde(Double desde) {
		this.desde = desde;
	}

	public Double getHasta() {
		return hasta;
	}

	public void setHasta(Double hasta) {
		this.hasta = hasta;
	}

	public Double getPorcentaje() {
		return porcentaje;
	}

	public void setPorcentaje(Double porcentaje) {
		this.porcentaje = porcentaje;
	}

	public String getActivo() {
		return activo;
	}

	public void setActivo(String activo) {
		this.activo = activo;
	}

}