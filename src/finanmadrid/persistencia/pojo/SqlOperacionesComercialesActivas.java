package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class SqlOperacionesComercialesActivas implements Serializable{

	private Double porcentaje;
	private Long   periodo;
	private String letrero;
	private Double desde;
	private Double hasta;
	private Long serie;
	
	public SqlOperacionesComercialesActivas() {

	}
	
	public SqlOperacionesComercialesActivas(Double porcentaje, Long periodo,
			String letrero, Double desde, Double hasta, Long serie) {
		super();
		this.porcentaje = porcentaje;
		this.periodo = periodo;
		this.letrero = letrero;
		this.desde = desde;
		this.hasta = hasta;
		this.serie = serie;
	}

	public Long getSerie() {
		return serie;
	}

	public void setSerie(Long serie) {
		this.serie = serie;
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
	public String getLetrero() {
		return letrero;
	}
	public void setLetrero(String letrero) {
		this.letrero = letrero;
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

	
	

}

