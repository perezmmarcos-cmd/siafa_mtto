package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * @author MCHAVEZ
 * @since 21/06/2016
 */
@SuppressWarnings("serial")
public class SeguimientoComercialDiarioCuadroProducto implements Serializable {

	private String producto;
	private Long noContratos;
	private Double montoColocacion;
	private Float cantPor;
	private Float montoPor;
	
	public SeguimientoComercialDiarioCuadroProducto() {
		super();
	}

	public SeguimientoComercialDiarioCuadroProducto(String producto, Long noContratos,
			Double montoColocacion, Float cantPor, Float montoPor) {
		super();
		this.producto = producto;
		this.noContratos = noContratos;
		this.montoColocacion = montoColocacion;
		this.cantPor = cantPor;
		this.montoPor = montoPor;
	}

	public String getProducto() {
		return producto;
	}

	public void setProducto(String producto) {
		this.producto = producto;
	}

	public Long getNoContratos() {
		return noContratos;
	}

	public void setNoContratos(Long noContratos) {
		this.noContratos = noContratos;
	}

	public Double getMontoColocacion() {
		return montoColocacion;
	}

	public void setMontoColocacion(Double montoColocacion) {
		this.montoColocacion = montoColocacion;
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
