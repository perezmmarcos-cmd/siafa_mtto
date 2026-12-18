package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * @author MCHAVEZ
 * @since 20/06/2016
 */
@SuppressWarnings("serial")
public class SeguimientoComercialDiarioSegurosOficina implements Serializable {

	private String oficina;
	private Long totalMensual;
	private Long finanmadridAnual;
	private Long finanmadridMultianual;
	private Long finanmadridContado;
	private Long gratis;
	private Long seguroExternoFinanciado;
	private Long seguroExternoContado;
	private Float penetracionPor;

	public SeguimientoComercialDiarioSegurosOficina() {
		super();
	}

	public SeguimientoComercialDiarioSegurosOficina(String oficina,
			Long totalMensual, Long finanmadridAnual,
			Long finanmadridMultianual, Long finanmadridContado, Long gratis,
			Long seguroExternoFinanciado, Long seguroExternoContado,
			Float penetracionPor) {
		super();
		this.oficina = oficina;
		this.totalMensual = totalMensual;
		this.finanmadridAnual = finanmadridAnual;
		this.finanmadridMultianual = finanmadridMultianual;
		this.finanmadridContado = finanmadridContado;
		this.gratis = gratis;
		this.seguroExternoFinanciado = seguroExternoFinanciado;
		this.seguroExternoContado = seguroExternoContado;
		this.penetracionPor = penetracionPor;
	}

	public String getOficina() {
		return oficina;
	}

	public void setOficina(String oficina) {
		this.oficina = oficina;
	}

	public Long getTotalMensual() {
		return totalMensual;
	}

	public void setTotalMensual(Long totalMensual) {
		this.totalMensual = totalMensual;
	}

	public Long getFinanmadridAnual() {
		return finanmadridAnual;
	}

	public void setFinanmadridAnual(Long finanmadridAnual) {
		this.finanmadridAnual = finanmadridAnual;
	}

	public Long getFinanmadridMultianual() {
		return finanmadridMultianual;
	}

	public void setFinanmadridMultianual(Long finanmadridMultianual) {
		this.finanmadridMultianual = finanmadridMultianual;
	}

	public Long getFinanmadridContado() {
		return finanmadridContado;
	}

	public void setFinanmadridContado(Long finanmadridContado) {
		this.finanmadridContado = finanmadridContado;
	}

	public Long getGratis() {
		return gratis;
	}

	public void setGratis(Long gratis) {
		this.gratis = gratis;
	}

	public Long getSeguroExternoFinanciado() {
		return seguroExternoFinanciado;
	}

	public void setSeguroExternoFinanciado(Long seguroExternoFinanciado) {
		this.seguroExternoFinanciado = seguroExternoFinanciado;
	}

	public Long getSeguroExternoContado() {
		return seguroExternoContado;
	}

	public void setSeguroExternoContado(Long seguroExternoContado) {
		this.seguroExternoContado = seguroExternoContado;
	}

	public Float getPenetracionPor() {
		return penetracionPor;
	}

	public void setPenetracionPor(Float penetracionPor) {
		this.penetracionPor = penetracionPor;
	}

}
