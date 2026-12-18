package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * @author MCHAVEZ
 * @since 20/06/2016
 */
@SuppressWarnings("serial")
public class SeguimientoComercialDiarioSegurosFormaDePago implements Serializable {

	private String formaPago;
	private String aseguradora;
	private Long numeroPolizas;

	
	public SeguimientoComercialDiarioSegurosFormaDePago() {
		super();
	}

	public SeguimientoComercialDiarioSegurosFormaDePago(String formaPago,
			String aseguradora, Long numeroPolizas) {
		super();
		this.formaPago = formaPago;
		this.aseguradora = aseguradora;
		this.numeroPolizas = numeroPolizas;
	}

	public String getFormaPago() {
		return formaPago;
	}

	public void setFormaPago(String formaPago) {
		this.formaPago = formaPago;
	}

	public String getAseguradora() {
		return aseguradora;
	}

	public void setAseguradora(String aseguradora) {
		this.aseguradora = aseguradora;
	}

	public Long getNumeroPolizas() {
		return numeroPolizas;
	}

	public void setNumeroPolizas(Long numeroPolizas) {
		this.numeroPolizas = numeroPolizas;
	}

}
