package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * @author MCHAVEZ
 * @since 21/06/2016
 */
@SuppressWarnings("serial")
public class SeguimientoComercialDiarioCuadroDiario implements Serializable {

	private String oficina;
	private Long solicitudesDiario;
	private Long contratoPagadosDiario;
	private Long solicitudesSemanal;
	private Long contratoPagadosSemanal;
	private Long solicitudesMensual;
	private Long contratoPagadosMensual;
	private Double montoPagadoMensual;
	private Long metaSugerida;
	private Float cumpPor;
	private Long metaEsperadaMes;
	private Long metaEsperada;
	private Float oficinaPor;
	private Long diasTotalesDelMes;
	private Long diasTranscurridos;
	
	
	public SeguimientoComercialDiarioCuadroDiario() {
		super();
	}

	public SeguimientoComercialDiarioCuadroDiario(String oficina,
			Long solicitudesDiario, Long contratoPagadosDiario,
			Long solicitudesSemanal, Long contratoPagadosSemanal,
			Long solicitudesMensual, Long contratoPagadosMensual,
			Double montoPagadoMensual, Long metaSugerida, Float cumpPor,
			Long metaEsperadaMes, Long metaEsperada, Float oficinaPor, Long diasTotalesDelMes,
			Long diasTranscurridos) {
		super();
		this.oficina = oficina;
		this.solicitudesDiario = solicitudesDiario;
		this.contratoPagadosDiario = contratoPagadosDiario;
		this.solicitudesSemanal = solicitudesSemanal;
		this.contratoPagadosSemanal = contratoPagadosSemanal;
		this.solicitudesMensual = solicitudesMensual;
		this.contratoPagadosMensual = contratoPagadosMensual;
		this.montoPagadoMensual = montoPagadoMensual;
		this.metaSugerida = metaSugerida;
		this.cumpPor = cumpPor;
		this.metaEsperadaMes = metaEsperadaMes;
		this.metaEsperada = metaEsperada;
		this.oficinaPor = oficinaPor;
		this.diasTotalesDelMes = diasTotalesDelMes;
		this.diasTranscurridos = diasTranscurridos;
	}

	public String getOficina() {
		return oficina;
	}

	public void setOficina(String oficina) {
		this.oficina = oficina;
	}

	public Long getSolicitudesDiario() {
		return solicitudesDiario;
	}

	public void setSolicitudesDiario(Long solicitudesDiario) {
		this.solicitudesDiario = solicitudesDiario;
	}

	public Long getContratoPagadosDiario() {
		return contratoPagadosDiario;
	}

	public void setContratoPagadosDiario(Long contratoPagadosDiario) {
		this.contratoPagadosDiario = contratoPagadosDiario;
	}

	public Long getSolicitudesSemanal() {
		return solicitudesSemanal;
	}

	public void setSolicitudesSemanal(Long solicitudesSemanal) {
		this.solicitudesSemanal = solicitudesSemanal;
	}

	public Long getContratoPagadosSemanal() {
		return contratoPagadosSemanal;
	}

	public void setContratoPagadosSemanal(Long contratoPagadosSemanal) {
		this.contratoPagadosSemanal = contratoPagadosSemanal;
	}

	public Long getSolicitudesMensual() {
		return solicitudesMensual;
	}

	public void setSolicitudesMensual(Long solicitudesMensual) {
		this.solicitudesMensual = solicitudesMensual;
	}

	public Long getContratoPagadosMensual() {
		return contratoPagadosMensual;
	}

	public void setContratoPagadosMensual(Long contratoPagadosMensual) {
		this.contratoPagadosMensual = contratoPagadosMensual;
	}

	public Double getMontoPagadoMensual() {
		return montoPagadoMensual;
	}

	public void setMontoPagadoMensual(Double montoPagadoMensual) {
		this.montoPagadoMensual = montoPagadoMensual;
	}

	public Long getMetaSugerida() {
		return metaSugerida;
	}

	public void setMetaSugerida(Long metaSugerida) {
		this.metaSugerida = metaSugerida;
	}

	public Long getMetaEsperadaMes() {
		return metaEsperadaMes;
	}

	public void setMetaEsperadaMes(Long metaEsperadaMes) {
		this.metaEsperadaMes = metaEsperadaMes;
	}

	public Long getMetaEsperada() {
		return metaEsperada;
	}

	public void setMetaEsperada(Long metaEsperada) {
		this.metaEsperada = metaEsperada;
	}

	public Float getCumpPor() {
		return cumpPor;
	}

	public void setCumpPor(Float cumpPor) {
		this.cumpPor = cumpPor;
	}

	public Float getOficinaPor() {
		return oficinaPor;
	}

	public void setOficinaPor(Float oficinaPor) {
		this.oficinaPor = oficinaPor;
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
