package finanmadrid.persistencia.pojo;

@SuppressWarnings("serial")
public class FmatftBaremoDirectores implements java.io.Serializable {

	private Long   idBaremoDirectores;
	private Double porcentajePenetracion;
	private Double incentivoTrimestral;
	private Double gasolinaMes;
	private Long   periodo;
	private String activo;
	private Double porcentajePenetracion2;
	
	
	public FmatftBaremoDirectores() {

	}
	
	public FmatftBaremoDirectores(Long idBaremoDirectores,
			Double porcentajePenetracion, Double incentivoTrimestral,
			Double gasolinaMes, Long periodo, String activo,
			Double porcentajePenetracion2) {
		super();
		this.idBaremoDirectores = idBaremoDirectores;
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

	public Long getIdBaremoDirectores() {
		return idBaremoDirectores;
	}

	public void setIdBaremoDirectores(Long idBaremoDirectores) {
		this.idBaremoDirectores = idBaremoDirectores;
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