package finanmadrid.persistencia.pojo;

@SuppressWarnings("serial")
public class FmatftBaremoPorcentaje implements java.io.Serializable {

	private Long   idOficinasPorcentaje;
	private String oficina;
	private Double porcentaje;
	private Long   periodo;
	private String activo;
	
	public FmatftBaremoPorcentaje(Long idOficinasPorcentaje, String oficina,
			Double porcentaje, Long periodo, String activo) {
		super();
		this.idOficinasPorcentaje = idOficinasPorcentaje;
		this.oficina = oficina;
		this.porcentaje = porcentaje;
		this.periodo = periodo;
		this.activo = activo;
	}

	public FmatftBaremoPorcentaje() {

	}

	public Long getIdOficinasPorcentaje() {
		return idOficinasPorcentaje;
	}

	public void setIdOficinasPorcentaje(Long idOficinasPorcentaje) {
		this.idOficinasPorcentaje = idOficinasPorcentaje;
	}

	public String getOficina() {
		return oficina;
	}

	public void setOficina(String oficina) {
		this.oficina = oficina;
	}

	public Double getPorcentaje() {
		return porcentaje;
	}

	public void setPorcentaje(Double porcentaje) {
		this.porcentaje = porcentaje;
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