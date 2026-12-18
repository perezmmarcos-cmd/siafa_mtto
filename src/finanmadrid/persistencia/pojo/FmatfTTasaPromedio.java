package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class FmatfTTasaPromedio implements Serializable {

	private Long idTp;
	private String mes;
	private Long anio;
	private Double tasa;
	private Double catPromedio;
	private CatPeriodosContables catPeriodosContables;
	
	public FmatfTTasaPromedio(){
	}
	
	public FmatfTTasaPromedio(Long idTp){
		super();
		this.idTp = idTp;
	}
	
	public FmatfTTasaPromedio(Long idTp, String mes, Long anio, Double tasa){
		super();
		this.idTp = idTp;
		this.mes = mes;
		this.anio = anio;
		this.tasa = tasa;
	}

	public Long getIdTp() {
		return idTp;
	}

	public void setIdTp(Long idTp) {
		this.idTp = idTp;
	}

	public String getMes() {
		return mes;
	}

	public void setMes(String mes) {
		this.mes = mes;
	}

	public Long getAnio() {
		return anio;
	}

	public void setAnio(Long anio) {
		this.anio = anio;
	}

	public Double getTasa() {
		return tasa;
	}

	public void setTasa(Double tasa) {
		this.tasa = tasa;
	}

	public Double getCatPromedio() {
		return catPromedio;
	}

	public void setCatPromedio(Double catPromedio) {
		this.catPromedio = catPromedio;
	}

	public CatPeriodosContables getCatPeriodosContables() {
		return catPeriodosContables;
	}

	public void setCatPeriodosContables(CatPeriodosContables catPeriodosContables) {
		this.catPeriodosContables = catPeriodosContables;
	}
	
}
