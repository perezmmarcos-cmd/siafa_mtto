package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class SqlOperaComerMensualesCoordinacion implements Serializable{

	private String oficina;
	private Long   conteoGarantiaEstetica;
	private Double montoFinanciadoReal;
	
	private Double presupuesto;
	private Double penetracion;
	private Double esteticaPorcentaje;
	private Double gasolina;
	
	
	public SqlOperaComerMensualesCoordinacion( ) {
	
	}
		

	public SqlOperaComerMensualesCoordinacion(String oficina,
			Long conteoGarantiaEstetica, Double montoFinanciadoReal,
			Double presupuesto, Double penetracion, Double esteticaPorcentaje,
			Double gasolina) {
		super();
		this.oficina = oficina;
		this.conteoGarantiaEstetica = conteoGarantiaEstetica;
		this.montoFinanciadoReal = montoFinanciadoReal;
		this.presupuesto = presupuesto;
		this.penetracion = penetracion;
		this.esteticaPorcentaje = esteticaPorcentaje;
		this.gasolina = gasolina;
	}


	public Double getPresupuesto() {
		return presupuesto;
	}

	public void setPresupuesto(Double presupuesto) {
		this.presupuesto = presupuesto;
	}

	public Double getPenetracion() {
		return penetracion;
	}

	public void setPenetracion(Double penetracion) {
		this.penetracion = penetracion;
	}

	public Double getEsteticaPorcentaje() {
		return esteticaPorcentaje;
	}

	public void setEsteticaPorcentaje(Double esteticaPorcentaje) {
		this.esteticaPorcentaje = esteticaPorcentaje;
	}

	public Double getGasolina() {
		return gasolina;
	}

	public void setGasolina(Double gasolina) {
		this.gasolina = gasolina;
	}

	public String getOficina() {
		return oficina;
	}

	public void setOficina(String oficina) {
		this.oficina = oficina;
	}

	public Long getConteoGarantiaEstetica() {
		return conteoGarantiaEstetica;
	}

	public void setConteoGarantiaEstetica(Long conteoGarantiaEstetica) {
		this.conteoGarantiaEstetica = conteoGarantiaEstetica;
	}

	public Double getMontoFinanciadoReal() {
		return montoFinanciadoReal;
	}

	public void setMontoFinanciadoReal(Double montoFinanciadoReal) {
		this.montoFinanciadoReal = montoFinanciadoReal;
	}
	
}

