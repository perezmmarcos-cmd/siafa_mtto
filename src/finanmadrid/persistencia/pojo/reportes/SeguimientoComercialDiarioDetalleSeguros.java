package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * @author MCHAVEZ
 * @since 20/06/2016
 */
@SuppressWarnings("serial")
public class SeguimientoComercialDiarioDetalleSeguros implements Serializable {

	private Long solicitud;
	private String fechaActivacionContrato;
	private String contrato;
	private String titular;
	private String oficina;
	private String asesorFmm;
	private String aseguradoraAuto;
	private String seguroGratis;
	private String fpago;
	private String seguroEspecial;
	private String origen;
	private String tipoBroker;
	private String tipoPoliza;
	private Double montoSeguroFinanciadoAuto;
	private Double montoSeguroContado;
	private String polizaAuto;
	private String fechaInicioPoliza;
	private String fechaVencimientoPoliza;
	private String polizaVida;
	private Double montoSeguroVida;
	private Double importeFinanciado;
	private Long plazo;
	private String producto;
	private Double valorFactura;
	private String paquete;
	private String fechaFinalContrato;
	private String serie;
	private String origen2;
	private String tipoBroker2;
	
	private Double derechoPoliza;
	private Double primaNeta;
	private Double ivaPrimaNeta;
	

	public SeguimientoComercialDiarioDetalleSeguros() {
		super();
	}




	




	public SeguimientoComercialDiarioDetalleSeguros(Long solicitud,
			String fechaActivacionContrato, String contrato, String titular,
			String oficina, String asesorFmm, String aseguradoraAuto,
			String seguroGratis, String fpago, String seguroEspecial,
			String origen, String tipoBroker, String tipoPoliza,
			Double montoSeguroFinanciadoAuto, Double montoSeguroContado,
			String polizaAuto, String fechaInicioPoliza,
			String fechaVencimientoPoliza, String polizaVida,
			Double montoSeguroVida, Double importeFinanciado, Long plazo,
			String producto, Double valorFactura, String paquete,
			String fechaFinalContrato, String serie, String origen2,
			String tipoBroker2, Double derechoPoliza, Double primaNeta,
			Double ivaPrimaNeta) {
		super();
		this.solicitud = solicitud;
		this.fechaActivacionContrato = fechaActivacionContrato;
		this.contrato = contrato;
		this.titular = titular;
		this.oficina = oficina;
		this.asesorFmm = asesorFmm;
		this.aseguradoraAuto = aseguradoraAuto;
		this.seguroGratis = seguroGratis;
		this.fpago = fpago;
		this.seguroEspecial = seguroEspecial;
		this.origen = origen;
		this.tipoBroker = tipoBroker;
		this.tipoPoliza = tipoPoliza;
		this.montoSeguroFinanciadoAuto = montoSeguroFinanciadoAuto;
		this.montoSeguroContado = montoSeguroContado;
		this.polizaAuto = polizaAuto;
		this.fechaInicioPoliza = fechaInicioPoliza;
		this.fechaVencimientoPoliza = fechaVencimientoPoliza;
		this.polizaVida = polizaVida;
		this.montoSeguroVida = montoSeguroVida;
		this.importeFinanciado = importeFinanciado;
		this.plazo = plazo;
		this.producto = producto;
		this.valorFactura = valorFactura;
		this.paquete = paquete;
		this.fechaFinalContrato = fechaFinalContrato;
		this.serie = serie;
		this.origen2 = origen2;
		this.tipoBroker2 = tipoBroker2;
		this.derechoPoliza = derechoPoliza;
		this.primaNeta = primaNeta;
		this.ivaPrimaNeta = ivaPrimaNeta;
	}









	public String getOrigen2() {
		return origen2;
	}




	public void setOrigen2(String origen2) {
		this.origen2 = origen2;
	}




	public String getTipoBroker2() {
		return tipoBroker2;
	}




	public void setTipoBroker2(String tipoBroker2) {
		this.tipoBroker2 = tipoBroker2;
	}




	public Long getSolicitud() {
		return solicitud;
	}

	public void setSolicitud(Long solicitud) {
		this.solicitud = solicitud;
	}

	public String getFechaActivacionContrato() {
		return fechaActivacionContrato;
	}

	public void setFechaActivacionContrato(String fechaActivacionContrato) {
		this.fechaActivacionContrato = fechaActivacionContrato;
	}

	public String getContrato() {
		return contrato;
	}

	public void setContrato(String contrato) {
		this.contrato = contrato;
	}

	public String getTitular() {
		return titular;
	}

	public void setTitular(String titular) {
		this.titular = titular;
	}

	public String getOficina() {
		return oficina;
	}

	public void setOficina(String oficina) {
		this.oficina = oficina;
	}

	public String getAsesorFmm() {
		return asesorFmm;
	}

	public void setAsesorFmm(String asesorFmm) {
		this.asesorFmm = asesorFmm;
	}

	public String getAseguradoraAuto() {
		return aseguradoraAuto;
	}

	public void setAseguradoraAuto(String aseguradoraAuto) {
		this.aseguradoraAuto = aseguradoraAuto;
	}

	public String getSeguroGratis() {
		return seguroGratis;
	}

	public void setSeguroGratis(String seguroGratis) {
		this.seguroGratis = seguroGratis;
	}

	public String getFpago() {
		return fpago;
	}

	public void setFpago(String fpago) {
		this.fpago = fpago;
	}

	public String getSeguroEspecial() {
		return seguroEspecial;
	}

	public void setSeguroEspecial(String seguroEspecial) {
		this.seguroEspecial = seguroEspecial;
	}

	public String getOrigen() {
		return origen;
	}

	public void setOrigen(String origen) {
		this.origen = origen;
	}

	public String getTipoBroker() {
		return tipoBroker;
	}

	public void setTipoBroker(String tipoBroker) {
		this.tipoBroker = tipoBroker;
	}

	public String getTipoPoliza() {
		return tipoPoliza;
	}

	public void setTipoPoliza(String tipoPoliza) {
		this.tipoPoliza = tipoPoliza;
	}

	public Double getMontoSeguroFinanciadoAuto() {
		return montoSeguroFinanciadoAuto;
	}

	public void setMontoSeguroFinanciadoAuto(Double montoSeguroFinanciadoAuto) {
		this.montoSeguroFinanciadoAuto = montoSeguroFinanciadoAuto;
	}

	public Double getMontoSeguroContado() {
		return montoSeguroContado;
	}

	public void setMontoSeguroContado(Double montoSeguroContado) {
		this.montoSeguroContado = montoSeguroContado;
	}

	public String getPolizaAuto() {
		return polizaAuto;
	}

	public void setPolizaAuto(String polizaAuto) {
		this.polizaAuto = polizaAuto;
	}

	public String getFechaInicioPoliza() {
		return fechaInicioPoliza;
	}

	public void setFechaInicioPoliza(String fechaInicioPoliza) {
		this.fechaInicioPoliza = fechaInicioPoliza;
	}

	public String getFechaVencimientoPoliza() {
		return fechaVencimientoPoliza;
	}

	public void setFechaVencimientoPoliza(String fechaVencimientoPoliza) {
		this.fechaVencimientoPoliza = fechaVencimientoPoliza;
	}

	public String getPolizaVida() {
		return polizaVida;
	}

	public void setPolizaVida(String polizaVida) {
		this.polizaVida = polizaVida;
	}

	public Double getMontoSeguroVida() {
		return montoSeguroVida;
	}

	public void setMontoSeguroVida(Double montoSeguroVida) {
		this.montoSeguroVida = montoSeguroVida;
	}

	public Double getImporteFinanciado() {
		return importeFinanciado;
	}

	public void setImporteFinanciado(Double importeFinanciado) {
		this.importeFinanciado = importeFinanciado;
	}

	public Long getPlazo() {
		return plazo;
	}

	public void setPlazo(Long plazo) {
		this.plazo = plazo;
	}

	public String getProducto() {
		return producto;
	}

	public void setProducto(String producto) {
		this.producto = producto;
	}

	public Double getValorFactura() {
		return valorFactura;
	}

	public void setValorFactura(Double valorFactura) {
		this.valorFactura = valorFactura;
	}

	public String getPaquete() {
		return paquete;
	}

	public void setPaquete(String paquete) {
		this.paquete = paquete;
	}

	public String getFechaFinalContrato() {
		return fechaFinalContrato;
	}

	public void setFechaFinalContrato(String fechaFinalContrato) {
		this.fechaFinalContrato = fechaFinalContrato;
	}

	public String getSerie() {
		return serie;
	}

	public void setSerie(String serie) {
		this.serie = serie;
	}


	public Double getDerechoPoliza() {
		return derechoPoliza;
	}
	public void setDerechoPoliza(Double derechoPoliza) {
		this.derechoPoliza = derechoPoliza;
	}

	public Double getPrimaNeta() {
		return primaNeta;
	}
	public void setPrimaNeta(Double primaNeta) {
		this.primaNeta = primaNeta;
	}

	public Double getIvaPrimaNeta() {
		return ivaPrimaNeta;
	}
	public void setIvaPrimaNeta(Double ivaPrimaNeta) {
		this.ivaPrimaNeta = ivaPrimaNeta;
	}
	
}
