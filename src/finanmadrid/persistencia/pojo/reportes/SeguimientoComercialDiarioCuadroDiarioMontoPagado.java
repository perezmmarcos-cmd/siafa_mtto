package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * @author MCHAVEZ
 * @since 05/10/2018
 */
@SuppressWarnings("serial")
public class SeguimientoComercialDiarioCuadroDiarioMontoPagado implements Serializable {

	private String oficina;
	private Double montoPagadoMensual;

	
	public SeguimientoComercialDiarioCuadroDiarioMontoPagado() {
		super();
	}

	public SeguimientoComercialDiarioCuadroDiarioMontoPagado(String oficina,
			Double montoPagadoMensual) {
		super();
		this.oficina = oficina;
		this.montoPagadoMensual = montoPagadoMensual;
	}

	public String getOficina() {
		return oficina;
	}

	public void setOficina(String oficina) {
		this.oficina = oficina;
	}

	public Double getMontoPagadoMensual() {
		return montoPagadoMensual;
	}

	public void setMontoPagadoMensual(Double montoPagadoMensual) {
		this.montoPagadoMensual = montoPagadoMensual;
	}

}
