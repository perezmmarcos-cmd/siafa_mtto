package finanmadrid.persistencia.pojo.reportes.eprc;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

import org.fmm.archivos.batch.ObjetoLoteable;
import org.hibernate.annotations.Immutable;

@SuppressWarnings("serial")
@Entity
@Immutable
public class SqlEPRCConsumo2017 implements Serializable, ObjetoLoteable {

	private	Long	idReporte;
	private	Long	idOper;
	private	String	idPropietario;
	private	Date	fechaEntrega;
	private	Long	consecutivo;
	private	Date	fechaReg;
	private Date	fechaAct;
	private	Date	fechaVto;
	private	String	numContrato;
	private	String	nombreCte;
	private	String	numCte;
	private String  estatusCartera;
//	private Double  montoReserva1;
//	private Double  montoReserva2;
//	private Double  montoReserva3;
//	private Double 	importeReserva;
	private String  plan;
	private String	genero;
	private Float	factor;
	private Float 	piFinal;
	private	String	tipoCredito;
	private	Double	saldoCapital;
	private	Double	interesesDev;
	private	Float	reserva;
	private	Double	importeFinanciado;
	private	Long	vigencia;
	private	Date	fechaPago;
	private	Date	fechaVtoPago;
	private Date	fechaVtoActual;
	private	Float	tasaAnual;
	private	Double	mensualidad;
	private	Integer	diasAtraso;
	private	Long	atr;
	private	Double	exigibleT3;
	private	Double	exigibleSpT3;
	private	Double	pagoT3;
	private	Double	exigibleT2;
	private	Double	exigibleSpT2;
	private	Double	pagoT2;
	private	Double	exigibleT1;
	private	Double	exigibleSpT1;
	private	Double	pagoT1;
	private	Double	exigibleT0;
	private	Double	exigibleSpT0;
	private	Double	pagoT0;
	private	Double	porcPago;
	
	private	Double	ingresos;
	private	Integer	mesesSics;
	private	Integer	antiguedadSics;
	private	Double	montoPagarSics;
	private	Integer	alto;
	private	Integer	medio;
	private	Integer	bajo;
	private	Float	z;
	private	Integer	meses;
	
	private	Float	pi;
	private	Double	vbf;
	
	private String folioRug;
	private	Float	sp;
	private	Float	spCubierto;
	private	Float	spExpuesto;
	private	Long	idPeriodo;
	private	Double	ei;
	private	Double	eiCubierto;
	private	Double	eiExpuesto;
	private	String	idTipoCartera;
	private String  estatus;
	private	Double	carteraTotal;
	private	Float	porcentajeCubierto;
	private	Float	porcentajeExpuesto;
	
	private	Double	montoReserva;
	private	Double	reservaCubierta;
	private	Double	reservaExpuesta;
	
	private String calificacionCartera; 
	private Double insolutoA1;
	private Double insolutoA2; 
	private Double insolutoB1;
	private Double insolutoB2; 
	private Double insolutoB3; 
	private Double insolutoC1; 
	private Double insolutoC2; 
	private Double insolutoD; 
	private Double insolutoE; 
	private Double reservaA1; 
	private Double reservaA2; 
	private Double reservaB1; 
	private Double reservaB2; 
	private Double reservaB3; 
	private Double reservaC1; 
	private Double reservaC2; 
	private Double reservaD; 
	private Double reservaE; 
	private	String actividad;
	private	String cveCiudad;
	private	String localidad;
	private	String codigoPostal;
	private	String ciudad;
	private	String estado;
	private String claveBanxico;
	
	private Integer etapaActual;
	private Integer etapaAnterior;
	
	private Date fechaCreacion;
	private String informacionSic;
	
	
	public SqlEPRCConsumo2017() {
		super();
	}

	@Column(name="ID_REPORTE")
	public Long getIdReporte() {
		return idReporte;
	}
	
	public void setIdReporte(Long idReporte) {
		this.idReporte = idReporte;
	}
	
	@Id
	@Column(name="ID_OPER")
	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	@Column(name="ID_PROPIETARIO")
	public String getIdPropietario() {
		return idPropietario;
	}

	public void setIdPropietario(String idPropietario) {
		this.idPropietario = idPropietario;
	}

	@Column(name="FECHA_ENTREGA")
	public Date getFechaEntrega() {
		return fechaEntrega;
	}

	public void setFechaEntrega(Date fechaEntrega) {
		this.fechaEntrega = fechaEntrega;
	}

	@Column(name="CONSECUTIVO")
	public Long getConsecutivo() {
		return consecutivo;
	}

	public void setConsecutivo(Long consecutivo) {
		this.consecutivo = consecutivo;
	}

	@Column(name="FECHA_REG")
	public Date getFechaReg() {
		return fechaReg;
	}

	public void setFechaReg(Date fechaReg) {
		this.fechaReg = fechaReg;
	}

	@Column(name="FECHA_ACT")
	public Date getFechaAct() {
		return fechaAct;
	}

	public void setFechaAct(Date fechaAct) {
		this.fechaAct = fechaAct;
	}

	@Column(name="FECHA_VTO")
	public Date getFechaVto() {
		return fechaVto;
	}

	public void setFechaVto(Date fechaVto) {
		this.fechaVto = fechaVto;
	}

	@Column(name="NUM_CONTRATO")
	public String getNumContrato() {
		return numContrato;
	}

	public void setNumContrato(String numContrato) {
		this.numContrato = numContrato;
	}
	
	@Column(name="NOMBRE_CTE")
	public String getNombreCte() {
		return nombreCte;
	}

	public void setNombreCte(String nombreCte) {
		this.nombreCte = nombreCte;
	}

	@Column(name="NUM_CTE")
	public String getNumCte() {
		return numCte;
	}

	public void setNumCte(String numCte) {
		this.numCte = numCte;
	}

	@Column(name="TIPO_CREDITO")
	public String getTipoCredito() {
		return tipoCredito;
	}

	public void setTipoCredito(String tipoCredito) {
		this.tipoCredito = tipoCredito;
	}

	@Column(name="SALDO_CAPITAL")
	public Double getSaldoCapital() {
		return saldoCapital;
	}

	public void setSaldoCapital(Double saldoCapital) {
		this.saldoCapital = saldoCapital;
	}

	@Column(name="INTERESES_DEV")
	public Double getInteresesDev() {
		return interesesDev;
	}

	public void setInteresesDev(Double interesesDev) {
		this.interesesDev = interesesDev;
	}

	@Column(name="reserva")
	public Float getReserva() {
		return reserva;
	}

	public void setReserva(Float reserva) {
		this.reserva = reserva;
	}

	@Column(name="IMPORTE_FINANCIADO")
	public Double getImporteFinanciado() {
		return importeFinanciado;
	}

	public void setImporteFinanciado(Double importeFinanciado) {
		this.importeFinanciado = importeFinanciado;
	}

	@Column(name="VIGENCIA")
	public Long getVigencia() {
		return vigencia;
	}

	public void setVigencia(Long vigencia) {
		this.vigencia = vigencia;
	}

	@Column(name="FECHA_PAGO")
	public Date getFechaPago() {
		return fechaPago;
	}

	public void setFechaPago(Date fechaPago) {
		this.fechaPago = fechaPago;
	}

	@Column(name="RIA")
	public Date getFechaVtoPago() {
		return fechaVtoPago;
	}

	public void setFechaVtoPago(Date fechaVtoPago) {
		this.fechaVtoPago = fechaVtoPago;
	}
	
	@Column(name="FECHA_VTO_ACTUAL")
		public Date getFechaVtoActual() {
		return fechaVtoActual;
	}

	public void setFechaVtoActual(Date fechaVtoActual) {
		this.fechaVtoActual = fechaVtoActual;
	}

	@Column(name="DIAS_ATRASO")
	public Integer getDiasAtraso() {
		return diasAtraso;
	}

	public void setDiasAtraso(Integer diasAtraso) {
		this.diasAtraso = diasAtraso;
	}

	@Column(name="ATR")
	public Long getAtr() {
		return atr;
	}

	public void setAtr(Long atr) {
		this.atr = atr;
	}

	@Column(name="EXIGIBLE_T3")
	public Double getExigibleT3() {
		return exigibleT3;
	}

	public void setExigibleT3(Double exigibleT3) {
		this.exigibleT3 = exigibleT3;
	}

	@Column(name="EXIGIBLE_SP_T3")
	public Double getExigibleSpT3() {
		return exigibleSpT3;
	}

	public void setExigibleSpT3(Double exigibleSpT3) {
		this.exigibleSpT3 = exigibleSpT3;
	}

	@Column(name="PAGO_T3")
	public Double getPagoT3() {
		return pagoT3;
	}

	public void setPagoT3(Double pagoT3) {
		this.pagoT3 = pagoT3;
	}

	@Column(name="EXIGIBLE_T2")
	public Double getExigibleT2() {
		return exigibleT2;
	}

	public void setExigibleT2(Double exigibleT2) {
		this.exigibleT2 = exigibleT2;
	}

	@Column(name="EXIGIBLE_SP_T2")
	public Double getExigibleSpT2() {
		return exigibleSpT2;
	}

	public void setExigibleSpT2(Double exigibleSpT2) {
		this.exigibleSpT2 = exigibleSpT2;
	}

	@Column(name="PAGO_T2")
	public Double getPagoT2() {
		return pagoT2;
	}

	public void setPagoT2(Double pagoT2) {
		this.pagoT2 = pagoT2;
	}

	@Column(name="EXIGIBLE_T1")
	public Double getExigibleT1() {
		return exigibleT1;
	}

	public void setExigibleT1(Double exigibleT1) {
		this.exigibleT1 = exigibleT1;
	}

	@Column(name="EXIGIBLE_SP_T1")
	public Double getExigibleSpT1() {
		return exigibleSpT1;
	}

	public void setExigibleSpT1(Double exigibleSpT1) {
		this.exigibleSpT1 = exigibleSpT1;
	}

	@Column(name="PAGO_T1")
	public Double getPagoT1() {
		return pagoT1;
	}

	public void setPagoT1(Double pagoT1) {
		this.pagoT1 = pagoT1;
	}

	@Column(name="EXIGIBLE_T0")
	public Double getExigibleT0() {
		return exigibleT0;
	}

	public void setExigibleT0(Double exigibleT0) {
		this.exigibleT0 = exigibleT0;
	}

	@Column(name="EXIGIBLE_SP_T0")
	public Double getExigibleSpT0() {
		return exigibleSpT0;
	}

	public void setExigibleSpT0(Double exigibleSpT0) {
		this.exigibleSpT0 = exigibleSpT0;
	}

	@Column(name="PAGO_T0")
	public Double getPagoT0() {
		return pagoT0;
	}

	public void setPagoT0(Double pagoT0) {
		this.pagoT0 = pagoT0;
	}

	@Column(name="PORC_PAGO")
	public Double getPorcPago() {
		return porcPago;
	}

	public void setPorcPago(Double porcPago) {
		this.porcPago = porcPago;
	}


	@Column(name="PI")
	public Float getPi() {
		return pi;
	}

	public void setPi(Float pi) {
		this.pi = pi;
	}

	@Column(name="VBF")
	public Double getVbf() {
		return vbf;
	}

	public void setVbf(Double vbf) {
		this.vbf = vbf;
	}

	@Column(name="EI_CUBIERTO")
	public Double getEiCubierto() {
		return eiCubierto;
	}

	public void setEiCubierto(Double eiCubierto) {
		this.eiCubierto = eiCubierto;
	}

	@Column(name="RESERVA_FINAL")
	public Double getMontoReserva() {
		return montoReserva;
	}

	public void setMontoReserva(Double montoReserva) {
		this.montoReserva = montoReserva;
	}

	@Column(name="SP")
	public Float getSp() {
		return sp;
	}

	public void setSp(Float sp) {
		this.sp = sp;
	}

	@Column(name="ID_PERIODO")
	public Long getIdPeriodo() {
		return idPeriodo;
	}

	public void setIdPeriodo(Long idPeriodo) {
		this.idPeriodo = idPeriodo;
	}

	@Column(name="EI_EXPUESTO")
	public Double getEiExpuesto() {
		return eiExpuesto;
	}

	public void setEiExpuesto(Double eiExpuesto) {
		this.eiExpuesto = eiExpuesto;
	}

	@Column(name="ID_TIPO_CARTERA")
	public String getIdTipoCartera() {
		return idTipoCartera;
	}

	public void setIdTipoCartera(String idTipoCartera) {
		this.idTipoCartera = idTipoCartera;
	}

	@Column(name="ESTATUS")
	public String getEstatus() {
		return estatus;
	}

	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}

	@Column(name="CARTERA_TOTAL")
	public Double getCarteraTotal() {
		return carteraTotal;
	}

	public void setCarteraTotal(Double carteraTotal) {
		this.carteraTotal = carteraTotal;
	}

	@Column(name="PORCENTAJE_CUBIERTO")
	public Float getPorcentajeCubierto() {
		return porcentajeCubierto;
	}

	public void setPorcentajeCubierto(Float porcentajeCubierto) {
		this.porcentajeCubierto = porcentajeCubierto;
	}

	@Column(name="PORCENTAJE_EXPUESTO")
	public Float getPorcentajeExpuesto() {
		return porcentajeExpuesto;
	}

	public void setPorcentajeExpuesto(Float porcentajeExpuesto) {
		this.porcentajeExpuesto = porcentajeExpuesto;
	}

	@Column(name="MONTO_RESERVA_CUBIERTA")
	public Double getReservaCubierta() {
		return reservaCubierta;
	}

	public void setReservaCubierta(Double reservaCubierta) {
		this.reservaCubierta = reservaCubierta;
	}

	@Column(name="MONTO_RESERVA_EXPUESTA")
	public Double getReservaExpuesta() {
		return reservaExpuesta;
	}

	public void setReservaExpuesta(Double reservaExpuesta) {
		this.reservaExpuesta = reservaExpuesta;
	}

	@Column(name="calificacion_cartera")
	public String getCalificacionCartera() {
		return calificacionCartera;
	}

	public void setCalificacionCartera(String calificacionCartera) {
		this.calificacionCartera = calificacionCartera;
	}

	@Column(name="INSOLUTO_A_1")
	public Double getInsolutoA1() {
		return insolutoA1;
	}

	public void setInsolutoA1(Double insolutoA1) {
		this.insolutoA1 = insolutoA1;
	}

	@Column(name="INSOLUTO_A_2")
	public Double getInsolutoA2() {
		return insolutoA2;
	}

	public void setInsolutoA2(Double insolutoA2) {
		this.insolutoA2 = insolutoA2;
	}

	@Column(name="INSOLUTO_B_1")
	public Double getInsolutoB1() {
		return insolutoB1;
	}

	public void setInsolutoB1(Double insolutoB1) {
		this.insolutoB1 = insolutoB1;
	}

	@Column(name="INSOLUTO_B_2")
	public Double getInsolutoB2() {
		return insolutoB2;
	}

	public void setInsolutoB2(Double insolutoB2) {
		this.insolutoB2 = insolutoB2;
	}

	@Column(name="INSOLUTO_B_3")
	public Double getInsolutoB3() {
		return insolutoB3;
	}

	public void setInsolutoB3(Double insolutoB3) {
		this.insolutoB3 = insolutoB3;
	}

	@Column(name="INSOLUTO_C_1")
	public Double getInsolutoC1() {
		return insolutoC1;
	}

	public void setInsolutoC1(Double insolutoC1) {
		this.insolutoC1 = insolutoC1;
	}

	@Column(name="INSOLUTO_C_2")
	public Double getInsolutoC2() {
		return insolutoC2;
	}

	public void setInsolutoC2(Double insolutoC2) {
		this.insolutoC2 = insolutoC2;
	}

	@Column(name="INSOLUTO_D")
	public Double getInsolutoD() {
		return insolutoD;
	}

	public void setInsolutoD(Double insolutoD) {
		this.insolutoD = insolutoD;
	}

	@Column(name="INSOLUTO_E")
	public Double getInsolutoE() {
		return insolutoE;
	}

	public void setInsolutoE(Double insolutoE) {
		this.insolutoE = insolutoE;
	}

	@Column(name="RESERVA_A_1")
	public Double getReservaA1() {
		return reservaA1;
	}

	public void setReservaA1(Double reservaA1) {
		this.reservaA1 = reservaA1;
	}

	@Column(name="RESERVA_A_2")
	public Double getReservaA2() {
		return reservaA2;
	}

	public void setReservaA2(Double reservaA2) {
		this.reservaA2 = reservaA2;
	}

	@Column(name="RESERVA_B_1")
	public Double getReservaB1() {
		return reservaB1;
	}

	public void setReservaB1(Double reservaB1) {
		this.reservaB1 = reservaB1;
	}
	
	@Column(name="RESERVA_B_2")
	public Double getReservaB2() {
		return reservaB2;
	}

	public void setReservaB2(Double reservaB2) {
		this.reservaB2 = reservaB2;
	}

	@Column(name="RESERVA_B_3")
	public Double getReservaB3() {
		return reservaB3;
	}

	public void setReservaB3(Double reservaB3) {
		this.reservaB3 = reservaB3;
	}

	@Column(name="RESERVA_C_1")
	public Double getReservaC1() {
		return reservaC1;
	}

	public void setReservaC1(Double reservaC1) {
		this.reservaC1 = reservaC1;
	}

	@Column(name="RESERVA_C_2")
	public Double getReservaC2() {
		return reservaC2;
	}

	public void setReservaC2(Double reservaC2) {
		this.reservaC2 = reservaC2;
	}

	@Column(name="RESERVA_D")
	public Double getReservaD() {
		return reservaD;
	}

	public void setReservaD(Double reservaD) {
		this.reservaD = reservaD;
	}

	@Column(name="RESERVA_E")
	public Double getReservaE() {
		return reservaE;
	}

	public void setReservaE(Double reservaE) {
		this.reservaE = reservaE;
	}

	@Column(name="ACTIVIDAD")
	public String getActividad() {
		return actividad;
	}

	public void setActividad(String actividad) {
		this.actividad = actividad;
	}

	@Column(name="CVE_CIUDAD")
	public String getCveCiudad() {
		return cveCiudad;
	}

	public void setCveCiudad(String cveCiudad) {
		this.cveCiudad = cveCiudad;
	}

	@Column(name="LOCALIDAD")
	public String getLocalidad() {
		return localidad;
	}

	public void setLocalidad(String localidad) {
		this.localidad = localidad;
	}

	@Column(name="CODIGO_POSTAL")
	public String getCodigoPostal() {
		return codigoPostal;
	}

	public void setCodigoPostal(String codigoPostal) {
		this.codigoPostal = codigoPostal;
	}

	@Column(name="CIUDAD")
	public String getCiudad() {
		return ciudad;
	}

	public void setCiudad(String ciudad) {
		this.ciudad = ciudad;
	}

	@Column(name="ESTADO")
	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	@Column(name="CLAVE_BANXICO")
	public String getClaveBanxico() {
		return claveBanxico;
	}

	public void setClaveBanxico(String claveBanxico) {
		this.claveBanxico = claveBanxico;
	}

	
	@Column(name="ingresos")
	public Double getIngresos() {
		return ingresos;
	}

	public void setIngresos(Double ingresos) {
		this.ingresos = ingresos;
	}

	@Column(name="meses_sics")
	public Integer getMesesSics() {
		return mesesSics;
	}

	public void setMesesSics(Integer mesesSics) {
		this.mesesSics = mesesSics;
	}

	@Column(name="antiguedad_sics")
	public Integer getAntiguedadSics() {
		return antiguedadSics;
	}

	public void setAntiguedadSics(Integer antiguedadSics) {
		this.antiguedadSics = antiguedadSics;
	}
	@Column(name="monto_pagar_sics")
	public Double getMontoPagarSics() {
		return montoPagarSics;
	}

	public void setMontoPagarSics(Double montoPagarSics) {
		this.montoPagarSics = montoPagarSics;
	}
	@Column(name="alto")
	public Integer getAlto() {
		return alto;
	}

	public void setAlto(Integer alto) {
		this.alto = alto;
	}
	@Column(name="medio")
	public Integer getMedio() {
		return medio;
	}

	public void setMedio(Integer medio) {
		this.medio = medio;
	}
	@Column(name="bajo")
	public Integer getBajo() {
		return bajo;
	}

	public void setBajo(Integer bajo) {
		this.bajo = bajo;
	}
	@Column(name="z")
	public Float getZ() {
		return z;
	}

	public void setZ(Float z) {
		this.z = z;
	}
	@Column(name="meses")
	public Integer getMeses() {
		return meses;
	}

	public void setMeses(Integer meses) {
		this.meses = meses;
	}

	@Column(name="folio_rug")
	public String getFolioRug() {
		return folioRug;
	}

	public void setFolioRug(String folioRug) {
		this.folioRug = folioRug;
	}

	@Column(name="sp_cubierto")
	public Float getSpCubierto() {
		return spCubierto;
	}

	public void setSpCubierto(Float spCubierto) {
		this.spCubierto = spCubierto;
	}

	@Column(name="sp_expuesto")
	public Float getSpExpuesto() {
		return spExpuesto;
	}

	public void setSpExpuesto(Float spExpuesto) {
		this.spExpuesto = spExpuesto;
	}

	@Column(name="ei")
	public Double getEi() {
		return ei;
	}

	public void setEi(Double ei) {
		this.ei = ei;
	}

	@Column(name="estatus_cartera")
	public String getEstatusCartera() {
		return estatusCartera;
	}

	public void setEstatusCartera(String estatusCartera) {
		this.estatusCartera = estatusCartera;
	}

	@Column(name="tasa_anual")
	public Float getTasaAnual() {
		return tasaAnual;
	}

	public void setTasaAnual(Float tasaAnual) {
		this.tasaAnual = tasaAnual;
	}

	@Column(name="mensualidad")
	public Double getMensualidad() {
		return mensualidad;
	}

	public void setMensualidad(Double mensualidad) {
		this.mensualidad = mensualidad;
	}
	

//	@Column(name="IMPORTE_RESERVA")
//	public Double getImporteReserva() {
//		return importeReserva;
//	}
//
//	public void setImporteReserva(Double importeReserva) {
//		this.importeReserva = importeReserva;
//	}
	
//	@Column(name="RESERVA_ETAPA_1")
//	public Double getMontoReserva1() {
//		return montoReserva1;
//	}
//
//	public void setMontoReserva1(Double montoReserva1) {
//		this.montoReserva1 = montoReserva1;
//	}
//
//	@Column(name="RESERVA_ETAPA_2")
//	public Double getMontoReserva2() {
//		return montoReserva2;
//	}
//
//	public void setMontoReserva2(Double montoReserva2) {
//		this.montoReserva2 = montoReserva2;
//	}
//
//	@Column(name="RESERVA_ETAPA_3")
//	public Double getMontoReserva3() {
//		return montoReserva3;
//	}
//
//	public void setMontoReserva3(Double montoReserva3) {
//		this.montoReserva3 = montoReserva3;
//	}

	@Column(name="PLAN")
	public String getPlan() {
		return plan;
	}

	public void setPlan(String plan) {
		this.plan = plan;
	}

	@Column(name="GENERO")
	public String getGenero() {
		return genero;
	}

	public void setGenero(String genero) {
		this.genero = genero;
	}

	@Column(name="FACTOR")
	public Float getFactor() {
		return factor;
	}

	public void setFactor(Float factor) {
		this.factor = factor;
	}

	@Column(name="PI_FINAL")
	public Float getPiFinal() {
		return piFinal;
	}

	public void setPiFinal(Float piFinal) {
		this.piFinal = piFinal;
	}

	@Column(name="ETAPA_ACTUAL")
	public Integer getEtapaActual() {
		return etapaActual;
	}

	public void setEtapaActual(Integer etapaActual) {
		this.etapaActual = etapaActual;
	}

	@Column(name="ETAPA_ANTERIOR")
	public Integer getEtapaAnterior() {
		return etapaAnterior;
	}

	public void setEtapaAnterior(Integer etapaAnterior) {
		this.etapaAnterior = etapaAnterior;
	}

	@Column(name="FECHA_CREACION")
	public Date getFechaCreacion() {
		return fechaCreacion;
	}

	public void setFechaCreacion(Date fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	@Column(name="INFORMACION_SIC")
	public String getInformacionSic() {
		return informacionSic;
	}

	public void setInformacionSic(String informacionSic) {
		this.informacionSic = informacionSic;
	}

	@Override
	public String identificador() {
		return this.numContrato+"";
	}
}
