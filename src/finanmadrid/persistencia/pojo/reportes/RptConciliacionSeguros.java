package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * @author MCHAVEZ
 * @since 11/09/2017
 */

public class RptConciliacionSeguros implements Serializable {

	private static final long serialVersionUID = 8923813824540784175L;
	
	private Long solicitud;
	private String contrato;
	private String fechaDisposicion;
	private String titular;
	private String oficina;
	private String asesorFmm;
	private String aseguradoraAuto;
	private String seguroGratis;
	private String fpago;
	private String seguroEspecial;
	private String origen;
	private String tipoBroker;
	private String origen2;
	private String tipoBroker2;
	private String tipoPoliza;
	private Double seguroAutoMonto;
	private Double montoSeguroContado;
	private Double seguroAutoSinIva;
	private Double seguroAutoIva;
	private Double derechoPolizaAuto;
	private Double importePrimaNeta;
	private Double udiAuto;
	private String polizaAuto;
	private String fechaInicioPoliza;
	private String fechaVencimientoPoliza;
	private String polizaVida;
	private Double seguroVidaMonto;
	private Double comisionPorcentajeVida;
	private Double seguroVidaSinIva;
	private Double segurovidaIva;
	private Double comisionNetaVida;
	private Double importeFinanciado;
	private Long plazo;
	private String producto;
	private Double valorFactura;
	private String paquete;
	private String fechaFinalContrato;
	private String serie;
	private Double saldoTotal;
	private Double mensualidad;
	
	private Double montoBeneficia;
	private Double ivaMontoBeneficia;
	private Double importeSinIvaBeneficia;
	private Double comisionNetaBeneficia;
	
	private Double  esteticaPrimaTotal;
	private Double  esteticaImporteNeto;
	private Double  esteticaComisionNeta;
	private Double  esteticaIvaComision;
	private String rfc;
	private String telefonoCasa;
	private String telefonoCelular;
	private String correo;
	private String estado;
	private String municipio;
	private String cp;
	
	private Double keyPrimaTotal;
	private Double keyPrimaNeta;
	private Double keyIva;
	private Double keyComision;
	
	private Double importeCeroDeducible	;
	private Double importeSinIVACeroDeducible;
	private Double ivaCeroDeducible;
	private Double comisionNetaCeroDeducible;
	
	private Double importeLocalizador	;
	private Double importeSinIVALocalizador;
	private Double ivaLocalizador;
	private Double comisionNetaLocalizador;
	
	private Double montoLlantaRin;
	private Double montoSinIvaLlantaRin;
	private Double ivaLlantaRin;
	private Double comisionNetaLlantaRin;
	
	private Double montoAsistenciaFuneraria;
	private Double montoSinIvaAsistenciaFuneraria;
	private Double ivaAsistenciaFuneraria;
	private Double comisionNetaAsistenciaFuneraria;	
	
	private Double montoCarCover;
	private Double montoSinIvaCarCover;
	private Double ivaCarCover;
	private Double comisionNetaCarCover;	
	
	private String tipoPolizaNivelada;
	private String modoRenovacionVida;
	private String modoRenovacionAuto;
	private Long anualidadesAdelantadasVida;
	private Long anualidadesAdelantadasAuto;
	
	public RptConciliacionSeguros() {
		super();
	}






	public Long getSolicitud() {
		return solicitud;
	}






	public void setSolicitud(Long solicitud) {
		this.solicitud = solicitud;
	}






	public Double getKeyPrimaTotal() {
		return keyPrimaTotal;
	}






	public void setKeyPrimaTotal(Double keyPrimaTotal) {
		this.keyPrimaTotal = keyPrimaTotal;
	}






	public Double getKeyPrimaNeta() {
		return keyPrimaNeta;
	}






	public void setKeyPrimaNeta(Double keyPrimaNeta) {
		this.keyPrimaNeta = keyPrimaNeta;
	}






	public Double getKeyIva() {
		return keyIva;
	}






	public void setKeyIva(Double keyIva) {
		this.keyIva = keyIva;
	}






	public String getContrato() {
		return contrato;
	}






	public void setContrato(String contrato) {
		this.contrato = contrato;
	}






	public String getFechaDisposicion() {
		return fechaDisposicion;
	}






	public void setFechaDisposicion(String fechaDisposicion) {
		this.fechaDisposicion = fechaDisposicion;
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






	public Double getSeguroAutoMonto() {
		return seguroAutoMonto;
	}






	public void setSeguroAutoMonto(Double seguroAutoMonto) {
		this.seguroAutoMonto = seguroAutoMonto;
	}






	public Double getMontoSeguroContado() {
		return montoSeguroContado;
	}






	public void setMontoSeguroContado(Double montoSeguroContado) {
		this.montoSeguroContado = montoSeguroContado;
	}






	public Double getSeguroAutoSinIva() {
		return seguroAutoSinIva;
	}






	public void setSeguroAutoSinIva(Double seguroAutoSinIva) {
		this.seguroAutoSinIva = seguroAutoSinIva;
	}






	public Double getSeguroAutoIva() {
		return seguroAutoIva;
	}






	public void setSeguroAutoIva(Double seguroAutoIva) {
		this.seguroAutoIva = seguroAutoIva;
	}






	public Double getDerechoPolizaAuto() {
		return derechoPolizaAuto;
	}






	public void setDerechoPolizaAuto(Double derechoPolizaAuto) {
		this.derechoPolizaAuto = derechoPolizaAuto;
	}






	public Double getImportePrimaNeta() {
		return importePrimaNeta;
	}






	public void setImportePrimaNeta(Double importePrimaNeta) {
		this.importePrimaNeta = importePrimaNeta;
	}






	public Double getUdiAuto() {
		return udiAuto;
	}






	public void setUdiAuto(Double udiAuto) {
		this.udiAuto = udiAuto;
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






	public Double getSeguroVidaMonto() {
		return seguroVidaMonto;
	}






	public void setSeguroVidaMonto(Double seguroVidaMonto) {
		this.seguroVidaMonto = seguroVidaMonto;
	}






	public Double getComisionPorcentajeVida() {
		return comisionPorcentajeVida;
	}






	public void setComisionPorcentajeVida(Double comisionPorcentajeVida) {
		this.comisionPorcentajeVida = comisionPorcentajeVida;
	}






	public Double getSeguroVidaSinIva() {
		return seguroVidaSinIva;
	}






	public void setSeguroVidaSinIva(Double seguroVidaSinIva) {
		this.seguroVidaSinIva = seguroVidaSinIva;
	}






	public Double getSegurovidaIva() {
		return segurovidaIva;
	}






	public void setSegurovidaIva(Double segurovidaIva) {
		this.segurovidaIva = segurovidaIva;
	}






	public Double getComisionNetaVida() {
		return comisionNetaVida;
	}






	public void setComisionNetaVida(Double comisionNetaVida) {
		this.comisionNetaVida = comisionNetaVida;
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






	public Double getSaldoTotal() {
		return saldoTotal;
	}






	public void setSaldoTotal(Double saldoTotal) {
		this.saldoTotal = saldoTotal;
	}






	public Double getMensualidad() {
		return mensualidad;
	}






	public void setMensualidad(Double mensualidad) {
		this.mensualidad = mensualidad;
	}






	public Double getMontoBeneficia() {
		return montoBeneficia;
	}






	public void setMontoBeneficia(Double montoBeneficia) {
		this.montoBeneficia = montoBeneficia;
	}






	public Double getIvaMontoBeneficia() {
		return ivaMontoBeneficia;
	}






	public void setIvaMontoBeneficia(Double ivaMontoBeneficia) {
		this.ivaMontoBeneficia = ivaMontoBeneficia;
	}






	public Double getImporteSinIvaBeneficia() {
		return importeSinIvaBeneficia;
	}






	public void setImporteSinIvaBeneficia(Double importeSinIvaBeneficia) {
		this.importeSinIvaBeneficia = importeSinIvaBeneficia;
	}






	public Double getComisionNetaBeneficia() {
		return comisionNetaBeneficia;
	}






	public void setComisionNetaBeneficia(Double comisionNetaBeneficia) {
		this.comisionNetaBeneficia = comisionNetaBeneficia;
	}






	public Double getEsteticaPrimaTotal() {
		return esteticaPrimaTotal;
	}






	public void setEsteticaPrimaTotal(Double esteticaPrimaTotal) {
		this.esteticaPrimaTotal = esteticaPrimaTotal;
	}






	public Double getEsteticaImporteNeto() {
		return esteticaImporteNeto;
	}






	public void setEsteticaImporteNeto(Double esteticaImporteNeto) {
		this.esteticaImporteNeto = esteticaImporteNeto;
	}






	public Double getEsteticaComisionNeta() {
		return esteticaComisionNeta;
	}






	public void setEsteticaComisionNeta(Double esteticaComisionNeta) {
		this.esteticaComisionNeta = esteticaComisionNeta;
	}






	public Double getEsteticaIvaComision() {
		return esteticaIvaComision;
	}






	public void setEsteticaIvaComision(Double esteticaIvaComision) {
		this.esteticaIvaComision = esteticaIvaComision;
	}






	public String getRfc() {
		return rfc;
	}






	public void setRfc(String rfc) {
		this.rfc = rfc;
	}






	public String getTelefonoCasa() {
		return telefonoCasa;
	}






	public void setTelefonoCasa(String telefonoCasa) {
		this.telefonoCasa = telefonoCasa;
	}






	public String getTelefonoCelular() {
		return telefonoCelular;
	}






	public void setTelefonoCelular(String telefonoCelular) {
		this.telefonoCelular = telefonoCelular;
	}






	public String getCorreo() {
		return correo;
	}






	public void setCorreo(String correo) {
		this.correo = correo;
	}






	public String getEstado() {
		return estado;
	}






	public void setEstado(String estado) {
		this.estado = estado;
	}






	public String getMunicipio() {
		return municipio;
	}






	public void setMunicipio(String municipio) {
		this.municipio = municipio;
	}






	public String getCp() {
		return cp;
	}






	public void setCp(String cp) {
		this.cp = cp;
	}






	public Double getKeyComision() {
		return keyComision;
	}






	public void setKeyComision(Double keyComision) {
		this.keyComision = keyComision;
	}






	public Double getImporteCeroDeducible() {
		return importeCeroDeducible;
	}






	public void setImporteCeroDeducible(Double importeCeroDeducible) {
		this.importeCeroDeducible = importeCeroDeducible;
	}






	public Double getImporteSinIVACeroDeducible() {
		return importeSinIVACeroDeducible;
	}






	public void setImporteSinIVACeroDeducible(Double importeSinIVACeroDeducible) {
		this.importeSinIVACeroDeducible = importeSinIVACeroDeducible;
	}






	public Double getIvaCeroDeducible() {
		return ivaCeroDeducible;
	}






	public void setIvaCeroDeducible(Double ivaCeroDeducible) {
		this.ivaCeroDeducible = ivaCeroDeducible;
	}






	public Double getComisionNetaCeroDeducible() {
		return comisionNetaCeroDeducible;
	}






	public void setComisionNetaCeroDeducible(Double comisionNetaCeroDeducible) {
		this.comisionNetaCeroDeducible = comisionNetaCeroDeducible;
	}






	public Double getImporteLocalizador() {
		return importeLocalizador;
	}






	public void setImporteLocalizador(Double importeLocalizador) {
		this.importeLocalizador = importeLocalizador;
	}






	public Double getImporteSinIVALocalizador() {
		return importeSinIVALocalizador;
	}






	public void setImporteSinIVALocalizador(Double importeSinIVALocalizador) {
		this.importeSinIVALocalizador = importeSinIVALocalizador;
	}






	public Double getIvaLocalizador() {
		return ivaLocalizador;
	}






	public void setIvaLocalizador(Double ivaLocalizador) {
		this.ivaLocalizador = ivaLocalizador;
	}






	public Double getComisionNetaLocalizador() {
		return comisionNetaLocalizador;
	}






	public void setComisionNetaLocalizador(Double comisionNetaLocalizador) {
		this.comisionNetaLocalizador = comisionNetaLocalizador;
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






	public Double getMontoLlantaRin() {
		return montoLlantaRin;
	}






	public void setMontoLlantaRin(Double montoLlantaRin) {
		this.montoLlantaRin = montoLlantaRin;
	}






	public Double getMontoSinIvaLlantaRin() {
		return montoSinIvaLlantaRin;
	}






	public void setMontoSinIvaLlantaRin(Double montoSinIvaLlantaRin) {
		this.montoSinIvaLlantaRin = montoSinIvaLlantaRin;
	}






	public Double getIvaLlantaRin() {
		return ivaLlantaRin;
	}






	public void setIvaLlantaRin(Double ivaLlantaRin) {
		this.ivaLlantaRin = ivaLlantaRin;
	}






	public Double getComisionNetaLlantaRin() {
		return comisionNetaLlantaRin;
	}






	public void setComisionNetaLlantaRin(Double comisionNetaLlantaRin) {
		this.comisionNetaLlantaRin = comisionNetaLlantaRin;
	}






	public Double getMontoAsistenciaFuneraria() {
		return montoAsistenciaFuneraria;
	}






	public void setMontoAsistenciaFuneraria(Double montoAsistenciaFuneraria) {
		this.montoAsistenciaFuneraria = montoAsistenciaFuneraria;
	}






	public Double getMontoSinIvaAsistenciaFuneraria() {
		return montoSinIvaAsistenciaFuneraria;
	}






	public void setMontoSinIvaAsistenciaFuneraria(Double montoSinIvaAsistenciaFuneraria) {
		this.montoSinIvaAsistenciaFuneraria = montoSinIvaAsistenciaFuneraria;
	}






	public Double getIvaAsistenciaFuneraria() {
		return ivaAsistenciaFuneraria;
	}






	public void setIvaAsistenciaFuneraria(Double ivaAsistenciaFuneraria) {
		this.ivaAsistenciaFuneraria = ivaAsistenciaFuneraria;
	}






	public Double getComisionNetaAsistenciaFuneraria() {
		return comisionNetaAsistenciaFuneraria;
	}






	public void setComisionNetaAsistenciaFuneraria(Double comisionNetaAsistenciaFuneraria) {
		this.comisionNetaAsistenciaFuneraria = comisionNetaAsistenciaFuneraria;
	}


	



	public Double getMontoCarCover() {
		return montoCarCover;
	}






	public void setMontoCarCover(Double montoCarCover) {
		this.montoCarCover = montoCarCover;
	}






	public Double getMontoSinIvaCarCover() {
		return montoSinIvaCarCover;
	}






	public void setMontoSinIvaCarCover(Double montoSinIvaCarCover) {
		this.montoSinIvaCarCover = montoSinIvaCarCover;
	}






	public Double getIvaCarCover() {
		return ivaCarCover;
	}






	public void setIvaCarCover(Double ivaCarCover) {
		this.ivaCarCover = ivaCarCover;
	}






	public Double getComisionNetaCarCover() {
		return comisionNetaCarCover;
	}






	public void setComisionNetaCarCover(Double comisionNetaCarCover) {
		this.comisionNetaCarCover = comisionNetaCarCover;
	}






	public String getTipoPolizaNivelada() {
		return tipoPolizaNivelada;
	}






	public void setTipoPolizaNivelada(String tipoPolizaNivelada) {
		this.tipoPolizaNivelada = tipoPolizaNivelada;
	}






	public String getModoRenovacionVida() {
		return modoRenovacionVida;
	}






	public void setModoRenovacionVida(String modoRenovacionVida) {
		this.modoRenovacionVida = modoRenovacionVida;
	}






	public String getModoRenovacionAuto() {
		return modoRenovacionAuto;
	}






	public void setModoRenovacionAuto(String modoRenovacionAuto) {
		this.modoRenovacionAuto = modoRenovacionAuto;
	}


	



	public Long getAnualidadesAdelantadasVida() {
		return anualidadesAdelantadasVida;
	}






	public void setAnualidadesAdelantadasVida(Long anualidadesAdelantadasVida) {
		this.anualidadesAdelantadasVida = anualidadesAdelantadasVida;
	}






	public Long getAnualidadesAdelantadasAuto() {
		return anualidadesAdelantadasAuto;
	}






	public void setAnualidadesAdelantadasAuto(Long anualidadesAdelantadasAuto) {
		this.anualidadesAdelantadasAuto = anualidadesAdelantadasAuto;
	}






	public RptConciliacionSeguros(Long solicitud, String contrato,
			String fechaDisposicion, String titular, String oficina,
			String asesorFmm, String aseguradoraAuto, String seguroGratis,
			String fpago, String seguroEspecial, String origen,
			String tipoBroker, String origen2, String tipoBroker2,
			String tipoPoliza, Double seguroAutoMonto,
			Double montoSeguroContado, Double seguroAutoSinIva,
			Double seguroAutoIva, Double derechoPolizaAuto,
			Double importePrimaNeta, Double udiAuto, String polizaAuto,
			String fechaInicioPoliza, String fechaVencimientoPoliza,
			String polizaVida, Double seguroVidaMonto,
			Double comisionPorcentajeVida, Double seguroVidaSinIva,
			Double segurovidaIva, Double comisionNetaVida,
			Double importeFinanciado, Long plazo, String producto,
			Double valorFactura, String paquete, String fechaFinalContrato,
			String serie, Double saldoTotal, Double mensualidad,
			Double montoBeneficia, Double ivaMontoBeneficia,
			Double importeSinIvaBeneficia, Double comisionNetaBeneficia,
			Double esteticaPrimaTotal, Double esteticaImporteNeto,
			Double esteticaComisionNeta, Double esteticaIvaComision,
			String rfc, String telefonoCasa, String telefonoCelular,
			String correo, String estado, String municipio, String cp,
			Double keyPrimaTotal, Double keyPrimaNeta, Double keyIva,
			Double keyComision, Double importeCeroDeducible,
			Double importeSinIVACeroDeducible, Double ivaCeroDeducible,
			Double comisionNetaCeroDeducible, Double importeLocalizador,
			Double importeSinIVALocalizador, Double ivaLocalizador,
			Double comisionNetaLocalizador, Double montoLlantaRin,
			Double montoSinIvaLlantaRin, Double ivaLlantaRin,
			Double comisionNetaLlantaRin,  Double montoAsistenciaFuneraria,
			Double montoSinIvaAsistenciaFuneraria, Double ivaAsistenciaFuneraria,
			Double comisionNetaAsistenciaFuneraria, Double montoCarCover,
			Double montoSinIvaCarCover, Double ivaCarCover,
			Double comisionNetaCarCover) {
		super();
		this.solicitud = solicitud;
		this.contrato = contrato;
		this.fechaDisposicion = fechaDisposicion;
		this.titular = titular;
		this.oficina = oficina;
		this.asesorFmm = asesorFmm;
		this.aseguradoraAuto = aseguradoraAuto;
		this.seguroGratis = seguroGratis;
		this.fpago = fpago;
		this.seguroEspecial = seguroEspecial;
		this.origen = origen;
		this.tipoBroker = tipoBroker;
		this.origen2 = origen2;
		this.tipoBroker2 = tipoBroker2;
		this.tipoPoliza = tipoPoliza;
		this.seguroAutoMonto = seguroAutoMonto;
		this.montoSeguroContado = montoSeguroContado;
		this.seguroAutoSinIva = seguroAutoSinIva;
		this.seguroAutoIva = seguroAutoIva;
		this.derechoPolizaAuto = derechoPolizaAuto;
		this.importePrimaNeta = importePrimaNeta;
		this.udiAuto = udiAuto;
		this.polizaAuto = polizaAuto;
		this.fechaInicioPoliza = fechaInicioPoliza;
		this.fechaVencimientoPoliza = fechaVencimientoPoliza;
		this.polizaVida = polizaVida;
		this.seguroVidaMonto = seguroVidaMonto;
		this.comisionPorcentajeVida = comisionPorcentajeVida;
		this.seguroVidaSinIva = seguroVidaSinIva;
		this.segurovidaIva = segurovidaIva;
		this.comisionNetaVida = comisionNetaVida;
		this.importeFinanciado = importeFinanciado;
		this.plazo = plazo;
		this.producto = producto;
		this.valorFactura = valorFactura;
		this.paquete = paquete;
		this.fechaFinalContrato = fechaFinalContrato;
		this.serie = serie;
		this.saldoTotal = saldoTotal;
		this.mensualidad = mensualidad;
		this.montoBeneficia = montoBeneficia;
		this.ivaMontoBeneficia = ivaMontoBeneficia;
		this.importeSinIvaBeneficia = importeSinIvaBeneficia;
		this.comisionNetaBeneficia = comisionNetaBeneficia;
		this.esteticaPrimaTotal = esteticaPrimaTotal;
		this.esteticaImporteNeto = esteticaImporteNeto;
		this.esteticaComisionNeta = esteticaComisionNeta;
		this.esteticaIvaComision = esteticaIvaComision;
		this.rfc = rfc;
		this.telefonoCasa = telefonoCasa;
		this.telefonoCelular = telefonoCelular;
		this.correo = correo;
		this.estado = estado;
		this.municipio = municipio;
		this.cp = cp;
		this.keyPrimaTotal = keyPrimaTotal;
		this.keyPrimaNeta = keyPrimaNeta;
		this.keyIva = keyIva;
		this.keyComision = keyComision;
		this.importeCeroDeducible = importeCeroDeducible;
		this.importeSinIVACeroDeducible = importeSinIVACeroDeducible;
		this.ivaCeroDeducible = ivaCeroDeducible;
		this.comisionNetaCeroDeducible = comisionNetaCeroDeducible;
		this.importeLocalizador = importeLocalizador;
		this.importeSinIVALocalizador = importeSinIVALocalizador;
		this.ivaLocalizador = ivaLocalizador;
		this.comisionNetaLocalizador = comisionNetaLocalizador;
		this.montoLlantaRin = montoLlantaRin;
		this.montoSinIvaLlantaRin = montoSinIvaLlantaRin;
		this.ivaLlantaRin = ivaLlantaRin;
		this.comisionNetaLlantaRin = comisionNetaLlantaRin;		
		this.montoAsistenciaFuneraria = montoAsistenciaFuneraria;
		this.montoSinIvaAsistenciaFuneraria = montoSinIvaAsistenciaFuneraria;
		this.ivaAsistenciaFuneraria = ivaAsistenciaFuneraria;
		this.comisionNetaAsistenciaFuneraria = comisionNetaAsistenciaFuneraria;
		this.montoCarCover = montoCarCover;
		this.montoSinIvaCarCover = montoSinIvaCarCover;
		this.ivaCarCover = ivaCarCover;
		this.comisionNetaCarCover = comisionNetaCarCover;
	}





	
	

}
