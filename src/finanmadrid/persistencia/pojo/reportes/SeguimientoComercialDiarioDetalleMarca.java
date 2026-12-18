package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * @author MCHAVEZ
 * @since 20/06/2016
 */
@SuppressWarnings("serial")
public class SeguimientoComercialDiarioDetalleMarca implements Serializable {

	private String marca;
	private String subTipo;
	private Long numero;
	private Double valorFactura;
	private Double importeFinanciado;
	private Double enganche;
	private Float enganchePor;
	private Float cantPor;
	private Float montoPor;
	
	public SeguimientoComercialDiarioDetalleMarca() {
		super();
	}

	public SeguimientoComercialDiarioDetalleMarca(String marca, String subTipo,
			Long numero, Double valorFactura, Double importeFinanciado,
			Double enganche, Float enganchePor, Float cantPor, Float montoPor) {
		super();
		this.marca = marca;
		this.subTipo = subTipo;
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

	public String getSubTipo() {
		return subTipo;
	}

	public void setSubTipo(String subTipo) {
		this.subTipo = subTipo;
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

	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof SeguimientoComercialDiarioDetalleMarca))
			return false;
		SeguimientoComercialDiarioDetalleMarca castOther = (SeguimientoComercialDiarioDetalleMarca) other;

		return ((this.getMarca() == castOther.getMarca()) || (this
				.getMarca() != null
				&& castOther.getMarca() != null && this
				.getMarca().equals(castOther.getMarca())))
				&& ((this.getSubTipo() == castOther.getSubTipo()) || (this
						.getSubTipo() != null
						&& castOther.getSubTipo() != null && this
						.getSubTipo().equals(castOther.getSubTipo())));
	}

	public int hashCode() {
		int result = 17;

		result = 37
				* result
				+ (getMarca() == null ? 0 : this.getMarca()
						.hashCode());
		result = 37
				* result
				+ (getSubTipo() == null ? 0 : this.getSubTipo()
						.hashCode());
		return result;
	}
	
}
