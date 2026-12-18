package finanmadrid.persistencia.pojo;

@SuppressWarnings("serial")
public class FmatftBaremoOperaciones implements java.io.Serializable {

	private Long   idOperaciones;
	private Double desde;
	private Double hasta;
	private Double porcentaje;
	private Long   periodo;
	private String activo;
	
	public FmatftBaremoOperaciones(Long idOperaciones, Double desde,
			Double hasta, Double porcentaje, Long periodo, String activo) {
		super();
		this.idOperaciones = idOperaciones;
		this.desde = desde;
		this.hasta = hasta;
		this.porcentaje = porcentaje;
		this.periodo = periodo;
		this.activo = activo;
	}

	public FmatftBaremoOperaciones() {

	}
	
	public Long getPeriodo() {
		return periodo;
	}

	public void setPeriodo(Long periodo) {
		this.periodo = periodo;
	}

	public Long getIdOperaciones() {
		return idOperaciones;
	}

	public void setIdOperaciones(Long idOperaciones) {
		this.idOperaciones = idOperaciones;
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