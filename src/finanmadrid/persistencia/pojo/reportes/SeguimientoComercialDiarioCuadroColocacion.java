package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * @author MCHAVEZ
 * @since 21/06/2016
 */
@SuppressWarnings("serial")
public class SeguimientoComercialDiarioCuadroColocacion implements Serializable {

	private String fechaPago;
	private Long noCreditosDiario;
	private Double montoDiarioColocacion;
	private Double promedioDiarioDeColocacion;
	
	public SeguimientoComercialDiarioCuadroColocacion() {
		super();
	}

	public SeguimientoComercialDiarioCuadroColocacion(String fechaPago,
			Long noCreditosDiario, Double montoDiarioColocacion,
			Double promedioDiarioDeColocacion) {
		super();
		this.fechaPago = fechaPago;
		this.noCreditosDiario = noCreditosDiario;
		this.montoDiarioColocacion = montoDiarioColocacion;
		this.promedioDiarioDeColocacion = promedioDiarioDeColocacion;
	}

	public String getFechaPago() {
		return fechaPago;
	}

	public void setFechaPago(String fechaPago) {
		this.fechaPago = fechaPago;
	}

	public Long getNoCreditosDiario() {
		return noCreditosDiario;
	}

	public void setNoCreditosDiario(Long noCreditosDiario) {
		this.noCreditosDiario = noCreditosDiario;
	}

	public Double getMontoDiarioColocacion() {
		return montoDiarioColocacion;
	}

	public void setMontoDiarioColocacion(Double montoDiarioColocacion) {
		this.montoDiarioColocacion = montoDiarioColocacion;
	}

	public Double getPromedioDiarioDeColocacion() {
		return promedioDiarioDeColocacion;
	}

	public void setPromedioDiarioDeColocacion(Double promedioDiarioDeColocacion) {
		this.promedioDiarioDeColocacion = promedioDiarioDeColocacion;
	}

}
