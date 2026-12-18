package finanmadrid.persistencia.pojo;

@SuppressWarnings("serial")
public class FmatftBaremoBeneficia implements java.io.Serializable {

	private Long   idBeneficia;
	private Double asesores;
	private Double coordinadores;
	private Long   periodo;
	private String activo;
	
	public FmatftBaremoBeneficia() {

	}

	public FmatftBaremoBeneficia(Long idBeneficia, Double asesores,
			Double coordinadores, Long periodo, String activo) {
		super();
		this.idBeneficia = idBeneficia;
		this.asesores = asesores;
		this.coordinadores = coordinadores;
		this.periodo = periodo;
		this.activo = activo;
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

	public Long getIdBeneficia() {
		return idBeneficia;
	}

	public void setIdBeneficia(Long idBeneficia) {
		this.idBeneficia = idBeneficia;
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