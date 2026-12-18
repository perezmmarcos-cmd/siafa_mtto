package finanmadrid.persistencia.pojo;

@SuppressWarnings("serial")
public class FmatftBaremoLocalizadores implements java.io.Serializable {

	private Long idLocalizadores;
	private Double desde;
	private Double hasta;
	private Double porcentaje;
	private Long   periodo;
	private String activo;
		
	public FmatftBaremoLocalizadores() {
	
	}
	
	public FmatftBaremoLocalizadores(Long idLocalizadores, Double desde,
			Double hasta, Double porcentaje, Long periodo, String activo) {
		super();
		this.idLocalizadores = idLocalizadores;
		this.desde = desde;
		this.hasta = hasta;
		this.porcentaje = porcentaje;
		this.periodo = periodo;
		this.activo = activo;
	}

	public Long getPeriodo() {
		return periodo;
	}

	public void setPeriodo(Long periodo) {
		this.periodo = periodo;
	}

	public Long getIdLocalizadores() {
		return idLocalizadores;
	}

	public void setIdLocalizadores(Long idLocalizadores) {
		this.idLocalizadores = idLocalizadores;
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