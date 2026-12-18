package finanmadrid.persistencia.pojo;

@SuppressWarnings("serial")
public class FmatftBaremoGarantiaEst implements java.io.Serializable {

	private Long   idGarantiaEst;
	private Double asesores;
	private Double coordinadores;
	private Long   periodo;
	private String activo;
	
	public FmatftBaremoGarantiaEst() {
	}

	public FmatftBaremoGarantiaEst(Long idGarantiaEst, Double asesores,
			Double coordinadores, Long periodo, String activo) {
		super();
		this.idGarantiaEst = idGarantiaEst;
		this.asesores = asesores;
		this.coordinadores = coordinadores;
		this.periodo = periodo;
		this.activo = activo;
	}

	public Long getIdGarantiaEst() {
		return idGarantiaEst;
	}

	public void setIdGarantiaEst(Long idGarantiaEst) {
		this.idGarantiaEst = idGarantiaEst;
	}

	public Double getAsesores() {
		return asesores;
	}

	public void setAsesores(Double asesores) {
		this.asesores = asesores;
	}

	public Double getCoordinadores() {
		return coordinadores;
	}

	public void setCoordinadores(Double coordinadores) {
		this.coordinadores = coordinadores;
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