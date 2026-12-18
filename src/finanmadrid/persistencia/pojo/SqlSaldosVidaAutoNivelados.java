package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlSaldosVidaAutoNivelados implements Serializable {
	
	private Long   idOper;
	private Double seguroAuto;
	private Double seguroVida;
	
	public SqlSaldosVidaAutoNivelados() {
		super();
	}
	
	public SqlSaldosVidaAutoNivelados(Long idOper) {
		super();
		this.idOper = idOper;
	}
	
	public SqlSaldosVidaAutoNivelados(Long idOper, Double seguroAuto, Double seguroVida) {
		super();
		this.idOper = idOper;
		this.seguroAuto = seguroAuto;
		this.seguroVida = seguroVida;
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Double getSeguroAuto() {
		return seguroAuto;
	}

	public void setSeguroAuto(Double seguroAuto) {
		this.seguroAuto = seguroAuto;
	}

	public Double getSeguroVida() {
		return seguroVida;
	}

	public void setSeguroVida(Double seguroVida) {
		this.seguroVida = seguroVida;
	}

	
	
}
