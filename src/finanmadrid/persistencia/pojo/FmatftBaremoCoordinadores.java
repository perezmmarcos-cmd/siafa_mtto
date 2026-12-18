package finanmadrid.persistencia.pojo;

@SuppressWarnings("serial")
public class FmatftBaremoCoordinadores implements java.io.Serializable {

	private Long   idBaremoCoordinadores;
	private Double porcentajePenetracion;
	private Double incentivoTrimestral;
	private Double gasolinaMes;
	private Long   periodo;
	private String activo;
	private Double porcentajePenetracion2;
	
	
	public FmatftBaremoCoordinadores() {

	}

	public FmatftBaremoCoordinadores(Long idBaremoCoordinadores,
			Double porcentajePenetracion, Double incentivoTrimestral,
			Double gasolinaMes, Long periodo, String activo,
			Double porcentajePenetracion2) {
		super();
		this.idBaremoCoordinadores = idBaremoCoordinadores;
		this.porcentajePenetracion = porcentajePenetracion;
		this.incentivoTrimestral = incentivoTrimestral;
		this.gasolinaMes = gasolinaMes;
		this.periodo = periodo;
		this.activo = activo;
		this.porcentajePenetracion2 = porcentajePenetracion2;
	}






	public Double getPorcentajePenetracion2() {
		return porcentajePenetracion2;
	}

	public void setPorcentajePenetracion2(Double porcentajePenetracion2) {
		this.porcentajePenetracion2 = porcentajePenetracion2;
	}

	public Long getIdBaremoCoordinadores() {
		return idBaremoCoordinadores;
	}

	public void setIdBaremoCoordinadores(Long idBaremoCoordinadores) {
		this.idBaremoCoordinadores = idBaremoCoordinadores;
	}

	public Double getPorcentajePenetracion() {
		return porcentajePenetracion;
	}

	public void setPorcentajePenetracion(Double porcentajePenetracion) {
		this.porcentajePenetracion = porcentajePenetracion;
	}

	public Double getIncentivoTrimestral() {
		return incentivoTrimestral;
	}

	public void setIncentivoTrimestral(Double incentivoTrimestral) {
		this.incentivoTrimestral = incentivoTrimestral;
	}

	public Double getGasolinaMes() {
		return gasolinaMes;
	}

	public void setGasolinaMes(Double gasolinaMes) {
		this.gasolinaMes = gasolinaMes;
	}

	public Long getPeriodo() {
		return periodo;
	}

	public void setPeriodo(Long periodo) {
		this.periodo = periodo;
	}

	public String getActivo() {
		return activo;
	}

	public void setActivo(String activo) {
		this.activo = activo;
	}

	
	
	

}