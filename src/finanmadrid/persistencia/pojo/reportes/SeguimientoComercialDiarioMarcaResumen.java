package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * @author MCHAVEZ
 * @since 20/06/2016
 */
@SuppressWarnings("serial")
public class SeguimientoComercialDiarioMarcaResumen implements Serializable {

	private String marca;
	private Long numero;
	private Double valorFactura;
	private Double importeFinanciado;
	private Double enganche;
	private Float enganchePor;
	private Float cantPor;
	private Float montoPor;
	
	public SeguimientoComercialDiarioMarcaResumen() {
		super();
	}

	public SeguimientoComercialDiarioMarcaResumen(String marca, String subTipo,
			Long numero, Double valorFactura, Double importeFinanciado,
			Double enganche, Float enganchePor, Float cantPor, Float montoPor) {
		super();
		this.marca = marca;
		this.numero = numero;
		this.valorFactura = valorFactura;
		this.importeFinanciado = importeFinanciado;
		this.enganche = enganche;
		this.enganchePor = enganchePor;
		this.cantPor = cantPor;
		this.montoPor = montoPor;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public Long getNumero() {
		return numero;
	}

	public void setNumero(Long numero) {
		this.numero = numero;
	}

	public Double getValorFactura() {
		return valorFactura;
	}

	public void setValorFactura(Double valorFactura) {
		this.valorFactura = valorFactura;
	}

	public Double getImporteFinanciado() {
		return importeFinanciado;
	}

	public void setImporteFinanciado(Double importeFinanciado) {
		this.importeFinanciado = importeFinanciado;
	}

	public Double getEnganche() {
		return enganche;
	}

	public void setEnganche(Double enganche) {
		this.enganche = enganche;
	}

	public Float getEnganchePor() {
		return enganchePor;
	}

	public void setEnganchePor(Float enganchePor) {
		this.enganchePor = enganchePor;
	}

	public Float getCantPor() {
		return cantPor;
	}

	public void setCantPor(Float cantPor) {
		this.cantPor = cantPor;
	}

	public Float getMontoPor() {
		return montoPor;
	}

	public void setMontoPor(Float montoPor) {
		this.montoPor = montoPor;
	}

}
