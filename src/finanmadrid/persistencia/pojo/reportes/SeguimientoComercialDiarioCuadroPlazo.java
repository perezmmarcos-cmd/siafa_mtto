package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * @author MCHAVEZ
 * @since 21/06/2016
 */
@SuppressWarnings("serial")
public class SeguimientoComercialDiarioCuadroPlazo implements Serializable {

	private Long plazo;
	private Long noContratos;
	private Double montoColocacion;
	private Float cantPor;
	private Float montoPor;
	
	public SeguimientoComercialDiarioCuadroPlazo() {
		super();
	}

	public SeguimientoComercialDiarioCuadroPlazo(Long plazo, Long noContratos,
			Double montoColocacion, Float cantPor, Float montoPor) {
		super();
		this.plazo = plazo;
		this.noContratos = noContratos;
		this.montoColocacion = montoColocacion;
		this.cantPor = cantPor;
		this.montoPor = montoPor;
	}

	public Long getPlazo() {
		return plazo;
	}

	public void setPlazo(Long plazo) {
		this.plazo = plazo;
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
