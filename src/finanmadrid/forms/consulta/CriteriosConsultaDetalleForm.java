package finanmadrid.forms.consulta;

import java.util.Date;
import java.util.List;

import finanmadrid.beans.apertura.cotizador.SqlAccesorioFinanciadoGenerico;
import finanmadrid.beans.consulta.ConsultaDetalleBean;
import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacion;

@SuppressWarnings("serial")
public class CriteriosConsultaDetalleForm extends BaseForm {
	
	//IDS
	private Long idProsOper;
	private Long idOper;
	private Long tp;

	//CONTRATO
	private String txtContrato;
	private Date fechaFirma;
	private Date fechaActivacion;
	private String txtStatus;

	//SEGUROS
	private String poliza;
	private String aseguradora;
	private Date fechaVencimientoPoliza;
	private String formaLiquidacion;
	private Double importeSeguro;
	private String brokerExterno;
	private String origenExtrerno;
	private String aseguradoraExterno;
	
	
	private String seguroContado;
	private String seguroGratis;
	
	
	private String propietario;
	
	//CLIENTE
	private String txtNombre;
	private String txtRFC;
	private String cp;
	private String txtDireccion;
	private String txtTel1;
	private String txtReferencia = "";
	private String mail;
	private String exento;
	private String tipoCartera;
	private String clabeSTP;
	private String contratoLD;
	
	// VEHICULO
	private String txtPrescriptor;
	private String txtProveedor;
	private String txtPvehiculo;
	private String txtMarca;
	private String txtModelo;
	private String txtYear;
	
	private Double auto;
	private Double seguroVida;
	private Double seguroAuto;
	private Double comisionApertura;
	private Double localizador;
	private Double garantiaExtendida;
	private Double accesorios;
	private Double otrosGastos;	
	private Double asistenciaIntegral;
	private Double garantiaEstetica;
	private Double plusKey;
	private Double ceroDeducible;
	private Double llantaRin;
	private Double AsistenciaFuneraria;
	private Double carCover;
	
	private String reestructuraEstatus;
	private String contratoAntiguoReestructurado;
	private List<SqlAccesorioFinanciadoGenerico> accesoriosFinanciados;
	
	//DATOS OPERACION
		//Financiado
		private List<ResidenciaMovtosCotizacion> lstResidenciaMovtosCotizacion;
		
		//Variable
		private Long plazo;
		private Long plazoActual;
		private Double mensualidadInicial;
		private Double mensualidadActual;
		private Date vencimientoContrato;
		private Date vencimientoContratoActual;
			
		//Formato pago
		private String txtFormapago;
		private String factura;	
		private String txtBanco;
		private String txtCuenta;	
		
		//Condiciones
		private Double tasa;
		private Double iva;
		private String nombreTarifa;
		private Double cat;
		private Double catOrigen;
		private String plan;	
		private Double pfinanciado;
		private Double comisionCedida;
		
		//Financiamiento
		private Double totalfinancear;
		private Double pagosrealizados;
		private Double noDevengado;
		private Double vencido;
		private Double pendienteCapital;
		private Double pendienteInteres;
		private Double pendienteIva;
		private Double pendienteTotalMora;
		private Double pendienteTotal;
	
		//Cobranza
		private Integer numeroCobros;
		private Integer incidencias;
		private String peorCartera;
		private Integer numeroImpagos;
		private Double importeImpagado;
		private Date fechaImpagado;
		private String txtMinicial;
		
		//Comision Interes COVID
		private Double pendienteComisionInteres;
		private Double pendienteComisionIva;
		private Double cobradoComisionInteres;
		private Double cobradoComisionIva;
		private Double origenComisionInteres;
		private Double origenComisionIva;
		private Double liquidarTotalConCovid;
		
		private String etapaActual;
		private String historicoFallidoManual;
		private ConsultaDetalleBean detail;
		private boolean muestraBotonRegresar = false;
		private String fisicoAe;
		
		
	public String getHistoricoFallidoManual() {
		return historicoFallidoManual;
	}
	public void setHistoricoFallidoManual(String historicoFallidoManual) {
		this.historicoFallidoManual = historicoFallidoManual;
	}
	public String getEtapaActual() {
		return etapaActual;
	}
	public void setEtapaActual(String etapaActual) {
		this.etapaActual = etapaActual;
	}
	public String getBrokerExterno() {
		return brokerExterno;
	}
	public void setBrokerExterno(String brokerExterno) {
		this.brokerExterno = brokerExterno;
	}
	public String getOrigenExtrerno() {
		return origenExtrerno;
	}
	public void setOrigenExtrerno(String origenExtrerno) {
		this.origenExtrerno = origenExtrerno;
	}
	public String getAseguradoraExterno() {
		return aseguradoraExterno;
	}
	public void setAseguradoraExterno(String aseguradoraExterno) {
		this.aseguradoraExterno = aseguradoraExterno;
	}

	public String getReestructuraEstatus() {
		return reestructuraEstatus;
	}

	public void setReestructuraEstatus(String reestructuraEstatus) {
		this.reestructuraEstatus = reestructuraEstatus;
	}

	public Double getLiquidarTotalConCovid() {
		return liquidarTotalConCovid;
	}

	public void setLiquidarTotalConCovid(Double liquidarTotalConCovid) {
		this.liquidarTotalConCovid = liquidarTotalConCovid;
	}

	public Double getPendienteComisionInteres() {
		return pendienteComisionInteres;
	}

	public void setPendienteComisionInteres(Double pendienteComisionInteres) {
		this.pendienteComisionInteres = pendienteComisionInteres;
	}

	public Double getPendienteComisionIva() {
		return pendienteComisionIva;
	}

	public void setPendienteComisionIva(Double pendienteComisionIva) {
		this.pendienteComisionIva = pendienteComisionIva;
	}

	public Double getCobradoComisionInteres() {
		return cobradoComisionInteres;
	}

	public void setCobradoComisionInteres(Double cobradoComisionInteres) {
		this.cobradoComisionInteres = cobradoComisionInteres;
	}

	public Double getCobradoComisionIva() {
		return cobradoComisionIva;
	}

	public void setCobradoComisionIva(Double cobradoComisionIva) {
		this.cobradoComisionIva = cobradoComisionIva;
	}

	public Double getOrigenComisionInteres() {
		return origenComisionInteres;
	}

	public void setOrigenComisionInteres(Double origenComisionInteres) {
		this.origenComisionInteres = origenComisionInteres;
	}

	public Double getOrigenComisionIva() {
		return origenComisionIva;
	}

	public void setOrigenComisionIva(Double origenComisionIva) {
		this.origenComisionIva = origenComisionIva;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Long getTp() {
		return tp;
	}

	public void setTp(Long tp) {
		this.tp = tp;
	}

	public String getTxtContrato() {
		return txtContrato;
	}

	public void setTxtContrato(String txtContrato) {
		this.txtContrato = txtContrato;
	}

	public Date getFechaFirma() {
		return fechaFirma;
	}

	public void setFechaFirma(Date fechaFirma) {
		this.fechaFirma = fechaFirma;
	}

	public Date getFechaActivacion() {
		return fechaActivacion;
	}

	public void setFechaActivacion(Date fechaActivacion) {
		this.fechaActivacion = fechaActivacion;
	}

	public String getTxtStatus() {
		return txtStatus;
	}

	public void setTxtStatus(String txtStatus) {
		this.txtStatus = txtStatus;
	}

	public String getAseguradora() {
		return aseguradora;
	}

	public void setAseguradora(String aseguradora) {
		this.aseguradora = aseguradora;
	}

	public String getFormaLiquidacion() {
		return formaLiquidacion;
	}

	public void setFormaLiquidacion(String formaLiquidacion) {
		this.formaLiquidacion = formaLiquidacion;
	}

	public Double getImporteSeguro() {
		return importeSeguro;
	}

	public void setImporteSeguro(Double importeSeguro) {
		this.importeSeguro = importeSeguro;
	}

	public Date getFechaVencimientoPoliza() {
		return fechaVencimientoPoliza;
	}

	public void setFechaVencimientoPoliza(Date fechaVencimientoPoliza) {
		this.fechaVencimientoPoliza = fechaVencimientoPoliza;
	}

	public String getPoliza() {
		return poliza;
	}

	public void setPoliza(String poliza) {
		this.poliza = poliza;
	}

	public String getSeguroContado() {
		return seguroContado;
	}

	public void setSeguroContado(String seguroContado) {
		this.seguroContado = seguroContado;
	}

	public String getSeguroGratis() {
		return seguroGratis;
	}

	public void setSeguroGratis(String seguroGratis) {
		this.seguroGratis = seguroGratis;
	}

	public String getPropietario() {
		return propietario;
	}

	public void setPropietario(String propietario) {
		this.propietario = propietario;
	}

	public String getTxtNombre() {
		return txtNombre;
	}

	public void setTxtNombre(String txtNombre) {
		this.txtNombre = txtNombre;
	}

	public String getTxtRFC() {
		return txtRFC;
	}

	public void setTxtRFC(String txtRFC) {
		this.txtRFC = txtRFC;
	}

	public String getCp() {
		return cp;
	}

	public void setCp(String cp) {
		this.cp = cp;
	}

	public String getTxtDireccion() {
		return txtDireccion;
	}

	public void setTxtDireccion(String txtDireccion) {
		this.txtDireccion = txtDireccion;
	}

	public String getTxtTel1() {
		return txtTel1;
	}

	public void setTxtTel1(String txtTel1) {
		this.txtTel1 = txtTel1;
	}

	public String getTxtReferencia() {
		return txtReferencia;
	}

	public void setTxtReferencia(String txtReferencia) {
		this.txtReferencia = txtReferencia;
	}

	public String getMail() {
		return mail;
	}

	public void setMail(String mail) {
		this.mail = mail;
	}

	public String getExento() {
		return exento;
	}

	public void setExento(String exento) {
		this.exento = exento;
	}

	public String getTipoCartera() {
		return tipoCartera;
	}

	public void setTipoCartera(String tipoCartera) {
		this.tipoCartera = tipoCartera;
	}

	public String getTxtPrescriptor() {
		return txtPrescriptor;
	}

	public void setTxtPrescriptor(String txtPrescriptor) {
		this.txtPrescriptor = txtPrescriptor;
	}

	public String getTxtProveedor() {
		return txtProveedor;
	}

	public void setTxtProveedor(String txtProveedor) {
		this.txtProveedor = txtProveedor;
	}

	public String getTxtPvehiculo() {
		return txtPvehiculo;
	}

	public void setTxtPvehiculo(String txtPvehiculo) {
		this.txtPvehiculo = txtPvehiculo;
	}

	public String getTxtMarca() {
		return txtMarca;
	}

	public void setTxtMarca(String txtMarca) {
		this.txtMarca = txtMarca;
	}

	public String getTxtModelo() {
		return txtModelo;
	}

	public void setTxtModelo(String txtModelo) {
		this.txtModelo = txtModelo;
	}

	public String getTxtYear() {
		return txtYear;
	}

	public void setTxtYear(String txtYear) {
		this.txtYear = txtYear;
	}

	public List<ResidenciaMovtosCotizacion> getLstResidenciaMovtosCotizacion() {
		return lstResidenciaMovtosCotizacion;
	}

	public void setLstResidenciaMovtosCotizacion(
			List<ResidenciaMovtosCotizacion> lstResidenciaMovtosCotizacion) {
		this.lstResidenciaMovtosCotizacion = lstResidenciaMovtosCotizacion;
	}

	public Long getPlazo() {
		return plazo;
	}

	public void setPlazo(Long plazo) {
		this.plazo = plazo;
	}

	public Long getPlazoActual() {
		return plazoActual;
	}

	public void setPlazoActual(Long plazoActual) {
		this.plazoActual = plazoActual;
	}

	public Double getMensualidadInicial() {
		return mensualidadInicial;
	}

	public void setMensualidadInicial(Double mensualidadInicial) {
		this.mensualidadInicial = mensualidadInicial;
	}

	public Double getMensualidadActual() {
		return mensualidadActual;
	}

	public void setMensualidadActual(Double mensualidadActual) {
		this.mensualidadActual = mensualidadActual;
	}

	public Date getVencimientoContrato() {
		return vencimientoContrato;
	}

	public void setVencimientoContrato(Date vencimientoContrato) {
		this.vencimientoContrato = vencimientoContrato;
	}

	public Date getVencimientoContratoActual() {
		return vencimientoContratoActual;
	}

	public void setVencimientoContratoActual(Date vencimientoContratoActual) {
		this.vencimientoContratoActual = vencimientoContratoActual;
	}

	public String getTxtFormapago() {
		return txtFormapago;
	}

	public void setTxtFormapago(String txtFormapago) {
		this.txtFormapago = txtFormapago;
	}

	public String getFactura() {
		return factura;
	}

	public void setFactura(String factura) {
		this.factura = factura;
	}

	public String getTxtBanco() {
		return txtBanco;
	}

	public void setTxtBanco(String txtBanco) {
		this.txtBanco = txtBanco;
	}

	public String getTxtCuenta() {
		return txtCuenta;
	}

	public void setTxtCuenta(String txtCuenta) {
		this.txtCuenta = txtCuenta;
	}

	public Double getTasa() {
		return tasa;
	}

	public void setTasa(Double tasa) {
		this.tasa = tasa;
	}

	public Double getIva() {
		return iva;
	}

	public void setIva(Double iva) {
		this.iva = iva;
	}

	public String getNombreTarifa() {
		return nombreTarifa;
	}

	public void setNombreTarifa(String nombreTarifa) {
		this.nombreTarifa = nombreTarifa;
	}

	public Double getCat() {
		return cat;
	}

	public void setCat(Double cat) {
		this.cat = cat;
	}

	public Double getCatOrigen() {
		return catOrigen;
	}

	public void setCatOrigen(Double catOrigen) {
		this.catOrigen = catOrigen;
	}

	public String getPlan() {
		return plan;
	}

	public void setPlan(String plan) {
		this.plan = plan;
	}

	public Double getPfinanciado() {
		return pfinanciado;
	}

	public void setPfinanciado(Double pfinanciado) {
		this.pfinanciado = pfinanciado;
	}

	public Double getComisionCedida() {
		return comisionCedida;
	}

	public void setComisionCedida(Double comisionCedida) {
		this.comisionCedida = comisionCedida;
	}

	public Double getTotalfinancear() {
		return totalfinancear;
	}

	public void setTotalfinancear(Double totalfinancear) {
		this.totalfinancear = totalfinancear;
	}

	public Double getPagosrealizados() {
		return pagosrealizados;
	}

	public void setPagosrealizados(Double pagosrealizados) {
		this.pagosrealizados = pagosrealizados;
	}

	public Double getNoDevengado() {
		return noDevengado;
	}

	public void setNoDevengado(Double noDevengado) {
		this.noDevengado = noDevengado;
	}

	public Double getVencido() {
		return vencido;
	}

	public void setVencido(Double vencido) {
		this.vencido = vencido;
	}

	public Double getPendienteCapital() {
		return pendienteCapital;
	}

	public void setPendienteCapital(Double pendienteCapital) {
		this.pendienteCapital = pendienteCapital;
	}

	public Double getPendienteInteres() {
		return pendienteInteres;
	}

	public void setPendienteInteres(Double pendienteInteres) {
		this.pendienteInteres = pendienteInteres;
	}

	public Double getPendienteIva() {
		return pendienteIva;
	}

	public void setPendienteIva(Double pendienteIva) {
		this.pendienteIva = pendienteIva;
	}

	public Double getPendienteTotalMora() {
		return pendienteTotalMora;
	}

	public void setPendienteTotalMora(Double pendienteTotalMora) {
		this.pendienteTotalMora = pendienteTotalMora;
	}

	public Double getPendienteTotal() {
		return pendienteTotal;
	}

	public void setPendienteTotal(Double pendienteTotal) {
		this.pendienteTotal = pendienteTotal;
	}

	public Integer getNumeroCobros() {
		return numeroCobros;
	}

	public void setNumeroCobros(Integer numeroCobros) {
		this.numeroCobros = numeroCobros;
	}

	public Integer getIncidencias() {
		return incidencias;
	}

	public void setIncidencias(Integer incidencias) {
		this.incidencias = incidencias;
	}

	public String getPeorCartera() {
		return peorCartera;
	}

	public void setPeorCartera(String peorCartera) {
		this.peorCartera = peorCartera;
	}

	public Integer getNumeroImpagos() {
		return numeroImpagos;
	}

	public void setNumeroImpagos(Integer numeroImpagos) {
		this.numeroImpagos = numeroImpagos;
	}

	public Double getImporteImpagado() {
		return importeImpagado;
	}

	public void setImporteImpagado(Double importeImpagado) {
		this.importeImpagado = importeImpagado;
	}

	public Date getFechaImpagado() {
		return fechaImpagado;
	}

	public void setFechaImpagado(Date fechaImpagado) {
		this.fechaImpagado = fechaImpagado;
	}

	public String getTxtMinicial() {
		return txtMinicial;
	}

	public void setTxtMinicial(String txtMinicial) {
		this.txtMinicial = txtMinicial;
	}

	public ConsultaDetalleBean getDetail() {
		return detail;
	}

	public void setDetail(ConsultaDetalleBean detail) {
		this.detail = detail;
	}

	public boolean isMuestraBotonRegresar() {
		return muestraBotonRegresar;
	}

	public void setMuestraBotonRegresar(boolean muestraBotonRegresar) {
		this.muestraBotonRegresar = muestraBotonRegresar;
	}

	public Double getAuto() {
		return auto;
	}

	public void setAuto(Double auto) {
		this.auto = auto;
	}

	public Double getSeguroVida() {
		return seguroVida;
	}

	public void setSeguroVida(Double seguroVida) {
		this.seguroVida = seguroVida;
	}

	public Double getSeguroAuto() {
		return seguroAuto;
	}

	public void setSeguroAuto(Double seguroAuto) {
		this.seguroAuto = seguroAuto;
	}

	public Double getComisionApertura() {
		return comisionApertura;
	}

	public void setComisionApertura(Double comisionApertura) {
		this.comisionApertura = comisionApertura;
	}

	public Double getLocalizador() {
		return localizador;
	}

	public void setLocalizador(Double localizador) {
		this.localizador = localizador;
	}

	public Double getGarantiaExtendida() {
		return garantiaExtendida;
	}

	public void setGarantiaExtendida(Double garantiaExtendida) {
		this.garantiaExtendida = garantiaExtendida;
	}

	public Double getAccesorios() {
		return accesorios;
	}

	public void setAccesorios(Double accesorios) {
		this.accesorios = accesorios;
	}

	public Double getOtrosGastos() {
		return otrosGastos;
	}

	public void setOtrosGastos(Double otrosGastos) {
		this.otrosGastos = otrosGastos;
	}

	public Double getAsistenciaIntegral() {
		return asistenciaIntegral;
	}

	public void setAsistenciaIntegral(Double asistenciaIntegral) {
		this.asistenciaIntegral = asistenciaIntegral;
	}

	public Double getGarantiaEstetica() {
		return garantiaEstetica;
	}

	public void setGarantiaEstetica(Double garantiaEstetica) {
		this.garantiaEstetica = garantiaEstetica;
	}

	public Double getPlusKey() {
		return plusKey;
	}

	public void setPlusKey(Double plusKey) {
		this.plusKey = plusKey;
	}

	public Double getCeroDeducible() {
		return ceroDeducible;
	}

	public void setCeroDeducible(Double ceroDeducible) {
		this.ceroDeducible = ceroDeducible;
	}
	public String getContratoAntiguoReestructurado() {
		return contratoAntiguoReestructurado;
	}
	public void setContratoAntiguoReestructurado(
			String contratoAntiguoReestructurado) {
		this.contratoAntiguoReestructurado = contratoAntiguoReestructurado;
	}
	public Double getLlantaRin() {
		return llantaRin;
	}
	public void setLlantaRin(Double llantaRin) {
		this.llantaRin = llantaRin;
	}
	public Double getAsistenciaFuneraria() {
		return AsistenciaFuneraria;
	}
	public void setAsistenciaFuneraria(Double asistenciaFuneraria) {
		AsistenciaFuneraria = asistenciaFuneraria;
	}
	public List<SqlAccesorioFinanciadoGenerico> getAccesoriosFinanciados() {
		return accesoriosFinanciados;
	}
	public void setAccesoriosFinanciados(List<SqlAccesorioFinanciadoGenerico> accesoriosFinanciados) {
		this.accesoriosFinanciados = accesoriosFinanciados;
	}
	public Double getCarCover() {
		return carCover;
	}
	public void setCarCover(Double carCover) {
		this.carCover = carCover;
	}
	public String getFisicoAe() {
		return fisicoAe;
	}
	public void setFisicoAe(String fisicoAe) {
		this.fisicoAe = fisicoAe;
	}
	public String getClabeSTP() {
		return clabeSTP;
	}
	public void setClabeSTP(String clabeSTP) {
		this.clabeSTP = clabeSTP;
	}
	public String getContratoLD() {
		return contratoLD;
	}
	public void setContratoLD(String contratoLD) {
		this.contratoLD = contratoLD;
	}
	
}
