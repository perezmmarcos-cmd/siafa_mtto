package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * @author MCHAVEZ
 * @since 21/06/2016
 */
@SuppressWarnings("serial")
public class SeguimientoComercialDiarioCuadroAnual implements Serializable {

	private String mes;
	private Long noCreditos;
	private Double saldoMesualDeColocacion;
	private Double montoPromedioFinanciado;
	private Float tasaPromedio;
	private Float tasaPromedioPonderada;
	private String plazoPromedio;
	private Float comisionCobradaPor;
	private Double comisionCobrada;
	private Float comisionPagadaPor;
	private Double comisionPagada;
	
	public SeguimientoComercialDiarioCuadroAnual() {
		super();
	}

	public SeguimientoComercialDiarioCuadroAnual(String mes, Long noCreditos,
			Double saldoMesualDeColocacion, Double montoPromedioFinanciado,
			Float tasaPromedio, Float tasaPromedioPonderada,
			String plazoPromedio, Float comisionCobradaPor,
			Double comisionCobrada, Float comisionPagadaPor,
			Double comisionPagada) {
		super();
		this.mes = mes;
		this.noCreditos = noCreditos;
		this.saldoMesualDeColocacion = saldoMesualDeColocacion;
		this.montoPromedioFinanciado = montoPromedioFinanciado;
		this.tasaPromedio = tasaPromedio;
		this.tasaPromedioPonderada = tasaPromedioPonderada;
		this.plazoPromedio = plazoPromedio;
		this.comisionCobradaPor = comisionCobradaPor;
		this.comisionCobrada = comisionCobrada;
		this.comisionPagadaPor = comisionPagadaPor;
		this.comisionPagada = comisionPagada;
	}

	public String getMes() {
		return mes;
	}

	public void setMes(String mes) {
		this.mes = mes;
	}

	public Long getNoCreditos() {
		return noCreditos;
	}

	public void setNoCreditos(Long noCreditos) {
		this.noCreditos = noCreditos;
	}

	public Double getSaldoMesualDeColocacion() {
		return saldoMesualDeColocacion;
	}

	public void setSaldoMesualDeColocacion(Double saldoMesualDeColocacion) {
		this.saldoMesualDeColocacion = saldoMesualDeColocacion;
	}

	public Double getMontoPromedioFinanciado() {
		return montoPromedioFinanciado;
	}

	public void setMontoPromedioFinanciado(Double montoPromedioFinanciado) {
		this.montoPromedioFinanciado = montoPromedioFinanciado;
	}

	public String getPlazoPromedio() {
		return plazoPromedio;
	}

	public void setPlazoPromedio(String plazoPromedio) {
		this.plazoPromedio = plazoPromedio;
	}

	public Double getComisionCobrada() {
		return comisionCobrada;
	}

	public void setComisionCobrada(Double comisionCobrada) {
		this.comisionCobrada = comisionCobrada;
	}

	public Float getTasaPromedio() {
		return tasaPromedio;
	}

	public void setTasaPromedio(Float tasaPromedio) {
		this.tasaPromedio = tasaPromedio;
	}

	public Float getTasaPromedioPonderada() {
		return tasaPromedioPonderada;
	}

	public void setTasaPromedioPonderada(Float tasaPromedioPonderada) {
		this.tasaPromedioPonderada = tasaPromedioPonderada;
	}

	public Float getComisionCobradaPor() {
		return comisionCobradaPor;
	}

	public void setComisionCobradaPor(Float comisionCobradaPor) {
		this.comisionCobradaPor = comisionCobradaPor;
	}

	public Float getComisionPagadaPor() {
		return comisionPagadaPor;
	}

	public void setComisionPagadaPor(Float comisionPagadaPor) {
		this.comisionPagadaPor = comisionPagadaPor;
	}

	public Double getComisionPagada() {
		return comisionPagada;
	}

	public void setComisionPagada(Double comisionPagada) {
		this.comisionPagada = comisionPagada;
	}

}
