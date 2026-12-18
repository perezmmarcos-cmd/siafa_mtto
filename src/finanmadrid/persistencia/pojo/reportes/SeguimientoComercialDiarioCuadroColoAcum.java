package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * @author MCHAVEZ
 * @since 21/06/2016
 */
@SuppressWarnings("serial")
public class SeguimientoComercialDiarioCuadroColoAcum implements Serializable {

	private String fecha;
	private Long noCreditosDiariosAcum;
	private Double montoDiarioColocacionAcum;
	private Long noCreditosMeta;
	private Double saldoMeta;
	private Long metaEsperadaCreditos;
	private Double saldoEsperado;
	private Long diasTotalesDelMes;
	private Long diasTranscurridos;
	
	public SeguimientoComercialDiarioCuadroColoAcum() {
		super();
	}

	public SeguimientoComercialDiarioCuadroColoAcum(String fecha,
			Long noCreditosDiariosAcum, Double montoDiarioColocacionAcum,
			Long noCreditosMeta, Double saldoMeta, Long metaEsperadaCreditos,
			Double saldoEsperado, Long diasTotalesDelMes, Long diasTranscurridos) {
		super();
		this.fecha = fecha;
		this.noCreditosDiariosAcum = noCreditosDiariosAcum;
		this.montoDiarioColocacionAcum = montoDiarioColocacionAcum;
		this.noCreditosMeta = noCreditosMeta;
		this.saldoMeta = saldoMeta;
		this.metaEsperadaCreditos = metaEsperadaCreditos;
		this.saldoEsperado = saldoEsperado;
		this.diasTotalesDelMes = diasTotalesDelMes;
		this.diasTranscurridos = diasTranscurridos;
	}

	public String getFecha() {
		return fecha;
	}

	public void setFecha(String fecha) {
		this.fecha = fecha;
	}

	public Long getNoCreditosDiariosAcum() {
		return noCreditosDiariosAcum;
	}

	public void setNoCreditosDiariosAcum(Long noCreditosDiariosAcum) {
		this.noCreditosDiariosAcum = noCreditosDiariosAcum;
	}

	public Double getMontoDiarioColocacionAcum() {
		return montoDiarioColocacionAcum;
	}

	public void setMontoDiarioColocacionAcum(Double montoDiarioColocacionAcum) {
		this.montoDiarioColocacionAcum = montoDiarioColocacionAcum;
	}

	public Long getNoCreditosMeta() {
		return noCreditosMeta;
	}

	public void setNoCreditosMeta(Long noCreditosMeta) {
		this.noCreditosMeta = noCreditosMeta;
	}

	public Double getSaldoMeta() {
		return saldoMeta;
	}

	public void setSaldoMeta(Double saldoMeta) {
		this.saldoMeta = saldoMeta;
	}

	public Long getMetaEsperadaCreditos() {
		return metaEsperadaCreditos;
	}

	public void setMetaEsperadaCreditos(Long metaEsperadaCreditos) {
		this.metaEsperadaCreditos = metaEsperadaCreditos;
	}

	public Double getSaldoEsperado() {
		return saldoEsperado;
	}

	public void setSaldoEsperado(Double saldoEsperado) {
		this.saldoEsperado = saldoEsperado;
	}

	public Long getDiasTotalesDelMes() {
		return diasTotalesDelMes;
	}

	public void setDiasTotalesDelMes(Long diasTotalesDelMes) {
		this.diasTotalesDelMes = diasTotalesDelMes;
	}

	public Long getDiasTranscurridos() {
		return diasTranscurridos;
	}

	public void setDiasTranscurridos(Long diasTranscurridos) {
		this.diasTranscurridos = diasTranscurridos;
	}

}
