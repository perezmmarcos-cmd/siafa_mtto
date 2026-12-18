package finanmadrid.beans.procesos.cobros;

import java.math.BigDecimal;

import finanmadrid.comun.dominio.Mensajes;

public class CobrosBean 
{
	//keys
	private String idDetCobro;
	private String idOper;
	private String idProsOper;
	//costumer data
	private String contrato;
	private String referencia;
	private String nombreC;
	private String paternoC;
	private String maternoC;
	private String cveBanco;
	private String banco;
	private String cveCausa;

	private String cboTipoAplicacion;

	private String impPagoF;
	private String impMesualidadF;
	//view
	private String registroPar;
	private String tipoA;
	private String aplicar;
	private String modifico;
	private String status;
	private String validar;
	private String liquidaAplica = "";
	private String detalleCobros = "";
	private String fechaPago="";
	private String cadenaArchivo="";

	private String impagadosVer;
	private String amortizacionVer;
	
	//business
	private Integer impagados;
	private Double montoImpagado;
	private Double impPago;
	private Double impMesualidad;
	private Double impPendiente;
	private Double impPagoEfectivo;
	private Long idTipoAplicacion;
	
	private boolean cobrado;
	//Tipo de Pago
	private String tipoDePago;
	
	private Double comisionMensual;
	
	public CobrosBean() {
		super();
	}
	
	

	public CobrosBean(String idDetCobro
			, String referencia
			, String tipoA
			, String aplicar
			, String impPagoF
			, Double impPago
			, Long idTipoAplicacion
			, String fechaPago
			, String status
			, String contrato
			, String idOper
			, String idProsOper
			, String impMesualidadF
			, BigDecimal impagados
			, BigDecimal montoImpagado
			) {
		super();
		this.idDetCobro = idDetCobro;
		this.idOper = idOper;
		this.idProsOper = idProsOper;
		this.contrato = contrato;
		this.referencia = referencia;
		this.impPagoF = impPagoF;
		this.impPago = impPago;
		this.impMesualidadF = impMesualidadF;
		this.tipoA = tipoA;
		this.aplicar = aplicar;
		this.status = status;
		this.fechaPago = fechaPago;
		this.idTipoAplicacion = idTipoAplicacion;
		if (impagados != null){
			this.impagados = impagados.intValue();
		}
		if (montoImpagado != null){
			this.montoImpagado = montoImpagado.doubleValue();
		}
		if (idOper != null) {
			this.detalleCobros = "detalle";
		} 
	}
	
	
	public CobrosBean(String idDetCobro
			, String referencia
			, String tipoA
			, String aplicar
			, String impPagoF
			, Double impPago
			, Long idTipoAplicacion
			, String fechaPago
			, String status
			, String contrato
			, String idOper
			, String idProsOper
			, String impMesualidadF
			, Integer impagados
			, Double montoImpagado
			) {
		super();
		this.idDetCobro = idDetCobro;
		this.idOper = idOper;
		this.idProsOper = idProsOper;
		this.contrato = contrato;
		this.referencia = referencia;
		this.impPagoF = impPagoF;
		this.impPago = impPago;
		this.impMesualidadF = impMesualidadF;
		this.tipoA = tipoA;
		this.aplicar = aplicar;
		this.status = status;
		this.fechaPago = fechaPago;
		this.idTipoAplicacion = idTipoAplicacion;
		if (impagados != null){
			this.impagados = impagados.intValue();
		}
		if (montoImpagado != null){
			this.montoImpagado = montoImpagado.doubleValue();
		}
		if (idOper != null) {
			this.detalleCobros = "detalle";
		}
	}

	public CobrosBean(String idDetCobro
			, String referencia
			, String tipoA
			, String aplicar
			, String impPagoF
			, Double impPago
			, Long idTipoAplicacion
			, String fechaPago
			, String status
			, String contrato
			, String idOper
			, String idProsOper
			, String impMesualidadF
			, Double impagados
			, Double montoImpagado
			) {
		super();
		this.idDetCobro = idDetCobro;
		this.idOper = idOper;
		this.idProsOper = idProsOper;
		this.contrato = contrato;
		this.referencia = referencia;
		this.impPagoF = impPagoF;
		this.impPago = impPago;
		this.impMesualidadF = impMesualidadF;
		this.tipoA = tipoA;
		this.aplicar = aplicar;
		this.status = status;
		this.fechaPago = fechaPago;
		this.idTipoAplicacion = idTipoAplicacion;
		if (impagados != null){
			this.impagados = impagados.intValue();
		}
		if (montoImpagado != null){
			this.montoImpagado = montoImpagado.doubleValue();
		}
		if (idOper != null) {
			this.detalleCobros = "detalle";
		}
	}

	//links
	public String getLnkImpas()
	{
		if(impagados == null ||/* montoImpagado == null ||*/ impagados.intValue() == 0 /*|| montoImpagado.doubleValue() < DataHard.CUOTA_MIN_COBRO*/)
			return "";
		return "<a href=\"javaScript: jsVer('" + idProsOper + "')\">" + 
				Mensajes.messages.getMessage("cargaCobros.ver") + 
			"</a>";
	}
	
	//getters & setters
	public String getValidar() {
		return validar;
	}

	public void setValidar(String validar) {
		this.validar = validar;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getImpagadosVer() {
		return impagadosVer;
	}

	public void setImpagadosVer(String impagadosVer) {
		this.impagadosVer = impagadosVer;
	}

	public String getAmortizacionVer() {
		return amortizacionVer;
	}

	public void setAmortizacionVer(String amortizacionVer) {
		this.amortizacionVer = amortizacionVer;
	}

	public String getBanco() {
		return banco;
	}

	public void setBanco(String banco) {
		this.banco = banco;
	}

	public String getIdDetCobro() {
		return idDetCobro;
	}

	public void setIdDetCobro(String idDetCobro) {
		this.idDetCobro = idDetCobro;
	}

	public String getReferencia() {
		return referencia;
	}
	
	public void setReferencia(String referencia) {
		this.referencia = referencia;
	}

	public String getContrato() {
		return contrato;
	}

	public void setContrato(String contrato) {
		this.contrato = contrato;
	}

	public String getNombreC() {
		return nombreC;
	}

	public void setNombreC(String nombreC) {
		this.nombreC = nombreC;
	}

	public String getPaternoC() {
		return paternoC;
	}

	public void setPaternoC(String paternoC) {
		this.paternoC = paternoC;
	}

	public String getMaternoC() {
		return maternoC;
	}

	public void setMaternoC(String maternoC) {
		this.maternoC = maternoC;
	}

	public Double getImpPago() {
		return impPago;
	}

	public void setImpPago(Double impPago) {
		this.impPago = impPago;
	}

	public Double getImpMesualidad() {
		return impMesualidad;
	}

	public void setImpMesualidad(Double impMesualidad) {
		this.impMesualidad = impMesualidad;
	}

	public Double getImpPendiente() {
		return impPendiente;
	}

	public void setImpPendiente(Double impPendiente) {
		this.impPendiente = impPendiente;
	}

	public Long getIdTipoAplicacion() {
		return idTipoAplicacion;
	}

	public void setIdTipoAplicacion(Long idTipoAplicacion) {
		this.idTipoAplicacion = idTipoAplicacion;
	}

	public String getFechaPago() {
		return fechaPago;
	}

	public void setFechaPago(String fechaPago) {
		this.fechaPago = fechaPago;
	}

	public String getCadenaArchivo() {
		return cadenaArchivo;
	}

	public void setCadenaArchivo(String cadenaArchivo) {
		this.cadenaArchivo = cadenaArchivo;
	}

	public String getImpPagoF() {
		return impPagoF;
	}

	public void setImpPagoF(String impPagoF) {
		this.impPagoF = impPagoF;
	}

	public String getImpMesualidadF() {
		return impMesualidadF;
	}

	public void setImpMesualidadF(String impMesualidadF) {
		this.impMesualidadF = impMesualidadF;
	}

	public String getTipoA() {
		return tipoA;
	}

	public void setTipoA(String tipoA) {
		this.tipoA = tipoA;
	}

	public String getRegistroPar() {
		return registroPar;
	}

	public void setRegistroPar(String registroPar) {
		this.registroPar = registroPar;
	}

	public String getAplicar() {
		return aplicar;
	}

	public void setAplicar(String aplicar) {
		this.aplicar = aplicar;
	}

	public String getCboTipoAplicacion() {
		return cboTipoAplicacion;
	}

	public void setCboTipoAplicacion(String cboTipoAplicacion) {
		this.cboTipoAplicacion = cboTipoAplicacion;
	}

	public String getModifico() {
		return modifico;
	}

	public void setModifico(String modifico) {
		this.modifico = modifico;
	}

	public String getCveBanco() {
		return cveBanco;
	}

	public void setCveBanco(String cveBanco) {
		this.cveBanco = cveBanco;
	}

	public String getCveCausa() {
		return cveCausa;
	}

	public void setCveCausa(String cveCausa) {
		this.cveCausa = cveCausa;
	}

	public boolean isCobrado() {
		return cobrado;
	}

	public void setCobrado(boolean cobrado) {
		this.cobrado = cobrado;
	}

	public String getIdOper() {
		return idOper;
	}

	public void setIdOper(String idOper) {
		this.idOper = idOper;
	}

	public String getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(String idProsOper) {
		this.idProsOper = idProsOper;
	}

	public String getDetalleCobros() {
		return detalleCobros;
	}

	public void setDetalleCobros(String detalleCobros) {
		this.detalleCobros = detalleCobros;
	}

	public String getLiquidaAplica() {
		return liquidaAplica;
	}

	public void setLiquidaAplica(String liquidaAplica) {
		this.liquidaAplica = liquidaAplica;
	}

	public Integer getImpagados() {
		return impagados;
	}

	public void setImpagados(Integer impagados) {
		this.impagados = impagados;
	}

	public Double getMontoImpagado() {
		return montoImpagado;
	}

	public void setMontoImpagado(Double montoImpagado) {
		this.montoImpagado = montoImpagado;
	}

	public String getTipoDePago() {
		return tipoDePago;
	}

	public void setTipoDePago(String tipoDePago) {
		this.tipoDePago = tipoDePago;
	}



	public Double getComisionMensual() {
		if(comisionMensual!= null){
			return comisionMensual;
		}else{
			return 0.0;
		}
	}



	public void setComisionMensual(Double comisionMensual) {
		this.comisionMensual = comisionMensual;
	}



	public Double getImpPagoEfectivo() {
		return impPagoEfectivo;
	}



	public void setImpPagoEfectivo(Double impPagoEfectivo) {
		this.impPagoEfectivo = impPagoEfectivo;
	}	

	
	
}
