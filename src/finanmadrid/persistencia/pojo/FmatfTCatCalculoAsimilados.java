package finanmadrid.persistencia.pojo;

@SuppressWarnings("serial")
public class FmatfTCatCalculoAsimilados implements java.io.Serializable {

	private Long idCalculoAsimilados;
	private Double limiteInferior;
	private Double limiteSuperior;
	private Double cuotaFija;
	private Double porcentaje;
	
	
	public FmatfTCatCalculoAsimilados() {
	}
	
	public FmatfTCatCalculoAsimilados(Long idCalculoAsimilados,
			Double limiteInferior, Double limiteSuperior, Double cuotaFija,
			Double porcentaje) {
		super();
		this.idCalculoAsimilados = idCalculoAsimilados;
		this.limiteInferior = limiteInferior;
		this.limiteSuperior = limiteSuperior;
		this.cuotaFija = cuotaFija;
		this.porcentaje = porcentaje;
	}


	public Long getIdCalculoAsimilados() {
		return idCalculoAsimilados;
	}


	public void setIdCalculoAsimilados(Long idCalculoAsimilados) {
		this.idCalculoAsimilados = idCalculoAsimilados;
	}


	public Double getLimiteInferior() {
		return limiteInferior;
	}


	public void setLimiteInferior(Double limiteInferior) {
		this.limiteInferior = limiteInferior;
	}


	public Double getLimiteSuperior() {
		return limiteSuperior;
	}


	public void setLimiteSuperior(Double limiteSuperior) {
		this.limiteSuperior = limiteSuperior;
	}


	public Double getCuotaFija() {
		return cuotaFija;
	}


	public void setCuotaFija(Double cuotaFija) {
		this.cuotaFija = cuotaFija;
	}


	public Double getPorcentaje() {
		return porcentaje;
	}


	public void setPorcentaje(Double porcentaje) {
		this.porcentaje = porcentaje;
	}
	
	
	
	
	
	
}