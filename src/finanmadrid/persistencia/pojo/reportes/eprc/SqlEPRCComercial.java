package finanmadrid.persistencia.pojo.reportes.eprc;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

import org.hibernate.annotations.Immutable;

@SuppressWarnings("serial")
@Entity
@Immutable
public class SqlEPRCComercial implements Serializable {

	private Long idOper;
	private String contrato;	
	private Date fechaVto;
	private String nombreCliente;
	private String numeroCliente;
	private String estatusCartera;
	private Double saldoCapital;
	private Double saldoInteres;
	private Double saldoCartera;
	private Double montoReserva;
	private Float reserva;
//	private Double importeReserva;
//	private Double montoReserva1;
//	private Double montoReserva2;
//	private Double montoReserva3;
	private String plan;
	private Integer scian;
	private String financierosAuditados;
	private String clasificacion;
	private Integer recibosImpagados;
	private String atrasos;
	private Integer plazo;
	private String revocable;
	private Double sp;
	private Double spInicial;
	private Double spAjustada;
	private Double spCubierta;
	private Double spExpuesta;
	private Double recuperacion;
	private Float cobertura;
	private Double montoCubierto;
	private Double montoExpuesto;
	private Double valorGarantia;
	private Double importeFinanciado;
	private Double ei;
	private Float pi;
	private Integer puntajeTotal;
	private Integer puntajeCuantitativo;
	private Integer puntajeCualitativo;
	private Integer menorCol1;
	private Integer menorCol2;
	private Integer menorCol3;
	private Integer menorCol4;
	private Integer menorCol5;
	private Integer menorCol6;
	private Integer menorCol7;
	private Integer menorCol8;
	private Integer menorCol9;
	private Integer menorCol10;
	private Integer menorCol11;
	private Integer menorCol12;
	private Integer menorCol13;
	private Integer menorCol14;
	private Integer menorCol15;
	private Integer menorCol16;
	private Integer menorCol17;
	private Integer menorCol18;
	private Integer mayorCol1;
	private Integer mayorCol2;
	private Integer mayorCol3;
	private Integer mayorCol4;
	private Integer mayorCol5;
	private Integer mayorCol6;
	private Integer mayorCol7;
	private Integer mayorCol8;
	private Integer mayorCol9;
	private Integer mayorCol10;
	private Integer mayorCol11;
	private Integer mayorCol12;
	private Integer mayorCol13;
	private Integer mayorCol14;
	private Integer mayorCol15;
	private Integer mayorCol16;
	private Integer mayorCol17;
	private Integer mayorCol18;
	private Integer mayorCol19;
	private Integer mayorCol20;
	private Integer mayorCol21;
	private Double bk12Clean;
	private Double bk12NumCred;
	private Double bk12NumTcAct;
	private Double nbk12NumCred;
	private Double bk12NumExpPaidontime;
	private Double bk12PctPromt;
	private Double nbk12PctPromt;
	private Double bk12PctSat;
	private Double nbk12PctSat;
	private Double bk24Pct60plus;
	private Double nbk24Pct60plus;
	private Double nbk12CommPctPlus;
	private Double bk12Pct90plus;
	private Double bk12DpdProm;
	private Double bk12IndQcra;
	private Double K12MaxCreditAmt;
	private Double monthsOnFileBanking;
	private Double monthsSinceLastOpenBanking;
	private Double bkIndPmor;
	private Double bk24IndExp;
	private Double bk12Inst;
	private Double bkDeudaTot;
	private Double bkDeudaCp;
	private Double nbkDeudaTot;
	private Double nbkDeudaCp;
	private Double deudaTot;
	private Double deudaTotCp;
	private Date fechaEdoFinan;
	private String auditados;
	private Double ventasAnuales;
	private Double utilidadOperativa;
	private Double GastosFinancieros;
	private Double utilidadNeta;
	private Double activoTotal;
	private Double activoCirculante;
	private Double pasivoTotal;
	private Double pasivoCirculante;
	private Double capitalContable;
	
	private Double ctasDocsPorCobrar;
	private Double efectivo;
	private Double gastosPorIntereses;
	private Double inversionesCorto;
	private Double propiedadPlantaEquipo;
	private Double proveedores;
	private Double prestamosCorto;
	private Double costoDeVentas;
	private Double utilidadBruta;
	
	private String agenciasCalif;
	private String estabEconomica;
	private String caractCompeten;
	private String concentrClientes;
	private String concentrProveedor;
	private String independConsejoAdmn;
	private String estructuraOrga;
	private String compAccionaria;
	private Double udi;
	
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

	private	Date fechaReg;
	private	Float	tasaAnual;
	private	Double	mensualidad;
	private Date fechaAct;
	
	private Integer etapaActual;
	private Integer etapaAnterior;

	private	Date	fechaVtoPago;
	private Date	fechaVtoActual;
	private Integer diasAtraso;
	
	public SqlEPRCComercial() {
		super();
	}


	@Id
	@Column(name="id_oper")
	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	@Column(name="contrato")
	public String getContrato() {
		return contrato;
	}

	public void setContrato(String contrato) {
		this.contrato = contrato;
	}
	
	@Column(name="fecha_vto")
	public Date getFechaVto() {
		return fechaVto;
	}

	public void setFechaVto(Date fechaVto) {
		this.fechaVto = fechaVto;
	}

	@Column(name="nombre_cliente")
	public String getNombreCliente() {
		return nombreCliente;
	}

	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}

	@Column(name="numero_cliente")
	public String getNumeroCliente() {
		return numeroCliente;
	}

	public void setNumeroCliente(String numeroCliente) {
		this.numeroCliente = numeroCliente;
	}
	
	@Column(name="saldo_capital")
	public Double getSaldoCapital() {
		return saldoCapital;
	}

	public void setSaldoCapital(Double saldoCapital) {
		this.saldoCapital = saldoCapital;
	}

	@Column(name="saldo_interes")
	public Double getSaldoInteres() {
		return saldoInteres;
	}

	public void setSaldoInteres(Double saldoInteres) {
		this.saldoInteres = saldoInteres;
	}

	@Column(name="saldo_cartera")
	public Double getSaldoCartera() {
		return saldoCartera;
	}

	public void setSaldoCartera(Double saldoCartera) {
		this.saldoCartera = saldoCartera;
	}

	@Column(name="reserva_final")
	public Double getMontoReserva() {
		return montoReserva;
	}

	public void setMontoReserva(Double montoReserva) {
		this.montoReserva = montoReserva;
	}

	@Column(name="reserva")
	public Float getReserva() {
		return reserva;
	}

	public void setReserva(Float reserva) {
		this.reserva = reserva;
	}

	@Column(name="clasificacion")
	public String getClasificacion() {
		return clasificacion;
	}

	public void setClasificacion(String clasificacion) {
		this.clasificacion = clasificacion;
	}

	@Column(name="atrasos")
	public String getAtrasos() {
		return atrasos;
	}

	public void setAtrasos(String atrasos) {
		this.atrasos = atrasos;
	}
	
	@Column(name="recibos_impagados")
	public Integer getRecibosImpagados() {
		return recibosImpagados;
	}

	public void setRecibosImpagados(Integer recibosImpagados) {
		this.recibosImpagados = recibosImpagados;
	}


	@Column(name="plazo")
	public Integer getPlazo() {
		return plazo;
	}

	public void setPlazo(Integer plazo) {
		this.plazo = plazo;
	}

	@Column(name="revocable")
	public String getRevocable() {
		return revocable;
	}

	public void setRevocable(String revocable) {
		this.revocable = revocable;
	}

	@Column(name="sp")
	public Double getSp() {
		return sp;
	}

	public void setSp(Double sp) {
		this.sp = sp;
	}

	@Column(name="sp_inicial")
	public Double getSpInicial() {
		return spInicial;
	}

	public void setSpInicial(Double spInicial) {
		this.spInicial = spInicial;
	}

	@Column(name="sp_ajustada")
	public Double getSpAjustada() {
		return spAjustada;
	}

	public void setSpAjustada(Double spAjustada) {
		this.spAjustada = spAjustada;
	}

	@Column(name="sp_cubierta")
	public Double getSpCubierta() {
		return spCubierta;
	}

	public void setSpCubierta(Double spCubierta) {
		this.spCubierta = spCubierta;
	}

	@Column(name="sp_expuesta")
	public Double getSpExpuesta() {
		return spExpuesta;
	}

	public void setSpExpuesta(Double spExpuesta) {
		this.spExpuesta = spExpuesta;
	}

	@Column(name="recuperacion")
	public Double getRecuperacion() {
		return recuperacion;
	}

	public void setRecuperacion(Double recuperacion) {
		this.recuperacion = recuperacion;
	}

	@Column(name="cobertura")
	public Float getCobertura() {
		return cobertura;
	}

	public void setCobertura(Float cobertura) {
		this.cobertura = cobertura;
	}

	@Column(name="monto_cubierto")
	public Double getMontoCubierto() {
		return montoCubierto;
	}

	public void setMontoCubierto(Double montoCubierto) {
		this.montoCubierto = montoCubierto;
	}

	@Column(name="monto_expuesto")
	public Double getMontoExpuesto() {
		return montoExpuesto;
	}

	public void setMontoExpuesto(Double montoExpuesto) {
		this.montoExpuesto = montoExpuesto;
	}

	@Column(name="valor_garantia")
	public Double getValorGarantia() {
		return valorGarantia;
	}

	public void setValorGarantia(Double valorGarantia) {
		this.valorGarantia = valorGarantia;
	}

	@Column(name="importe_financiado")
	public Double getImporteFinanciado() {
		return importeFinanciado;
	}

	public void setImporteFinanciado(Double importeFinanciado) {
		this.importeFinanciado = importeFinanciado;
	}

	@Column(name="ei")
	public Double getEi() {
		return ei;
	}

	public void setEi(Double ei) {
		this.ei = ei;
	}

	@Column(name="PI")
	public Float getPi() {
		return pi;
	}

	public void setPi(Float pi) {
		this.pi = pi;
	}

	@Column(name="PUNTAJE_TOTAL")
	public Integer getPuntajeTotal() {
		return puntajeTotal;
	}

	public void setPuntajeTotal(Integer puntajeTotal) {
		this.puntajeTotal = puntajeTotal;
	}

	@Column(name="PUNTAJE_CUANTITATIVO")
	public Integer getPuntajeCuantitativo() {
		return puntajeCuantitativo;
	}

	public void setPuntajeCuantitativo(Integer puntajeCuantitativo) {
		this.puntajeCuantitativo = puntajeCuantitativo;
	}

	@Column(name="PUNTAJE_CUALITATIVO")
	public Integer getPuntajeCualitativo() {
		return puntajeCualitativo;
	}

	public void setPuntajeCualitativo(Integer puntajeCualitativo) {
		this.puntajeCualitativo = puntajeCualitativo;
	}

	@Column(name="MENOR_COL_1")
	public Integer getMenorCol1() {
		return menorCol1;
	}

	public void setMenorCol1(Integer menorCol1) {
		this.menorCol1 = menorCol1;
	}

	@Column(name="MENOR_COL_2")
	public Integer getMenorCol2() {
		return menorCol2;
	}

	public void setMenorCol2(Integer menorCol2) {
		this.menorCol2 = menorCol2;
	}

	@Column(name="MENOR_COL_3")
	public Integer getMenorCol3() {
		return menorCol3;
	}

	public void setMenorCol3(Integer menorCol3) {
		this.menorCol3 = menorCol3;
	}

	@Column(name="MENOR_COL_4")
	public Integer getMenorCol4() {
		return menorCol4;
	}

	public void setMenorCol4(Integer menorCol4) {
		this.menorCol4 = menorCol4;
	}

	@Column(name="MENOR_COL_5")
	public Integer getMenorCol5() {
		return menorCol5;
	}

	public void setMenorCol5(Integer menorCol5) {
		this.menorCol5 = menorCol5;
	}

	@Column(name="MENOR_COL_6")
	public Integer getMenorCol6() {
		return menorCol6;
	}

	public void setMenorCol6(Integer menorCol6) {
		this.menorCol6 = menorCol6;
	}

	@Column(name="MENOR_COL_7")
	public Integer getMenorCol7() {
		return menorCol7;
	}

	public void setMenorCol7(Integer menorCol7) {
		this.menorCol7 = menorCol7;
	}

	@Column(name="MENOR_COL_8")
	public Integer getMenorCol8() {
		return menorCol8;
	}

	public void setMenorCol8(Integer menorCol8) {
		this.menorCol8 = menorCol8;
	}

	@Column(name="MENOR_COL_9")
	public Integer getMenorCol9() {
		return menorCol9;
	}

	public void setMenorCol9(Integer menorCol9) {
		this.menorCol9 = menorCol9;
	}

	@Column(name="MENOR_COL_10")
	public Integer getMenorCol10() {
		return menorCol10;
	}

	public void setMenorCol10(Integer menorCol10) {
		this.menorCol10 = menorCol10;
	}

	@Column(name="MENOR_COL_11")
	public Integer getMenorCol11() {
		return menorCol11;
	}

	public void setMenorCol11(Integer menorCol11) {
		this.menorCol11 = menorCol11;
	}

	@Column(name="MENOR_COL_12")
	public Integer getMenorCol12() {
		return menorCol12;
	}

	public void setMenorCol12(Integer menorCol12) {
		this.menorCol12 = menorCol12;
	}

	@Column(name="MENOR_COL_13")
	public Integer getMenorCol13() {
		return menorCol13;
	}

	public void setMenorCol13(Integer menorCol13) {
		this.menorCol13 = menorCol13;
	}

	@Column(name="MENOR_COL_14")
	public Integer getMenorCol14() {
		return menorCol14;
	}

	public void setMenorCol14(Integer menorCol14) {
		this.menorCol14 = menorCol14;
	}

	@Column(name="MENOR_COL_15")
	public Integer getMenorCol15() {
		return menorCol15;
	}

	public void setMenorCol15(Integer menorCol15) {
		this.menorCol15 = menorCol15;
	}

	@Column(name="MENOR_COL_16")
	public Integer getMenorCol16() {
		return menorCol16;
	}

	public void setMenorCol16(Integer menorCol16) {
		this.menorCol16 = menorCol16;
	}

	@Column(name="MENOR_COL_17")
	public Integer getMenorCol17() {
		return menorCol17;
	}

	public void setMenorCol17(Integer menorCol17) {
		this.menorCol17 = menorCol17;
	}

	@Column(name="MENOR_COL_18")
	public Integer getMenorCol18() {
		return menorCol18;
	}

	public void setMenorCol18(Integer menorCol18) {
		this.menorCol18 = menorCol18;
	}

	@Column(name="MAYOR_COL_1")
	public Integer getMayorCol1() {
		return mayorCol1;
	}

	public void setMayorCol1(Integer mayorCol1) {
		this.mayorCol1 = mayorCol1;
	}

	@Column(name="MAYOR_COL_2")
	public Integer getMayorCol2() {
		return mayorCol2;
	}

	public void setMayorCol2(Integer mayorCol2) {
		this.mayorCol2 = mayorCol2;
	}

	@Column(name="MAYOR_COL_3")
	public Integer getMayorCol3() {
		return mayorCol3;
	}

	public void setMayorCol3(Integer mayorCol3) {
		this.mayorCol3 = mayorCol3;
	}

	@Column(name="MAYOR_COL_4")
	public Integer getMayorCol4() {
		return mayorCol4;
	}

	public void setMayorCol4(Integer mayorCol4) {
		this.mayorCol4 = mayorCol4;
	}

	@Column(name="MAYOR_COL_5")
	public Integer getMayorCol5() {
		return mayorCol5;
	}

	public void setMayorCol5(Integer mayorCol5) {
		this.mayorCol5 = mayorCol5;
	}

	@Column(name="MAYOR_COL_6")
	public Integer getMayorCol6() {
		return mayorCol6;
	}

	public void setMayorCol6(Integer mayorCol6) {
		this.mayorCol6 = mayorCol6;
	}

	@Column(name="MAYOR_COL_7")
	public Integer getMayorCol7() {
		return mayorCol7;
	}

	public void setMayorCol7(Integer mayorCol7) {
		this.mayorCol7 = mayorCol7;
	}

	@Column(name="MAYOR_COL_8")
	public Integer getMayorCol8() {
		return mayorCol8;
	}

	public void setMayorCol8(Integer mayorCol8) {
		this.mayorCol8 = mayorCol8;
	}

	@Column(name="MAYOR_COL_9")
	public Integer getMayorCol9() {
		return mayorCol9;
	}

	public void setMayorCol9(Integer mayorCol9) {
		this.mayorCol9 = mayorCol9;
	}

	@Column(name="MAYOR_COL_10")
	public Integer getMayorCol10() {
		return mayorCol10;
	}

	public void setMayorCol10(Integer mayorCol10) {
		this.mayorCol10 = mayorCol10;
	}

	@Column(name="MAYOR_COL_11")
	public Integer getMayorCol11() {
		return mayorCol11;
	}

	public void setMayorCol11(Integer mayorCol11) {
		this.mayorCol11 = mayorCol11;
	}

	@Column(name="MAYOR_COL_12")
	public Integer getMayorCol12() {
		return mayorCol12;
	}

	public void setMayorCol12(Integer mayorCol12) {
		this.mayorCol12 = mayorCol12;
	}

	@Column(name="MAYOR_COL_13")
	public Integer getMayorCol13() {
		return mayorCol13;
	}

	public void setMayorCol13(Integer mayorCol13) {
		this.mayorCol13 = mayorCol13;
	}

	@Column(name="MAYOR_COL_14")
	public Integer getMayorCol14() {
		return mayorCol14;
	}

	public void setMayorCol14(Integer mayorCol14) {
		this.mayorCol14 = mayorCol14;
	}

	@Column(name="MAYOR_COL_15")
	public Integer getMayorCol15() {
		return mayorCol15;
	}

	public void setMayorCol15(Integer mayorCol15) {
		this.mayorCol15 = mayorCol15;
	}

	@Column(name="MAYOR_COL_16")
	public Integer getMayorCol16() {
		return mayorCol16;
	}

	public void setMayorCol16(Integer mayorCol16) {
		this.mayorCol16 = mayorCol16;
	}

	@Column(name="MAYOR_COL_17")
	public Integer getMayorCol17() {
		return mayorCol17;
	}

	public void setMayorCol17(Integer mayorCol17) {
		this.mayorCol17 = mayorCol17;
	}

	@Column(name="MAYOR_COL_18")
	public Integer getMayorCol18() {
		return mayorCol18;
	}

	public void setMayorCol18(Integer mayorCol18) {
		this.mayorCol18 = mayorCol18;
	}

	@Column(name="MAYOR_COL_19")
	public Integer getMayorCol19() {
		return mayorCol19;
	}

	public void setMayorCol19(Integer mayorCol19) {
		this.mayorCol19 = mayorCol19;
	}

	@Column(name="MAYOR_COL_20")
	public Integer getMayorCol20() {
		return mayorCol20;
	}

	public void setMayorCol20(Integer mayorCol20) {
		this.mayorCol20 = mayorCol20;
	}

	@Column(name="MAYOR_COL_21")
	public Integer getMayorCol21() {
		return mayorCol21;
	}

	public void setMayorCol21(Integer mayorCol21) {
		this.mayorCol21 = mayorCol21;
	}

	@Column(name="BK12_CLEAN")
	public Double getBk12Clean() {
		return bk12Clean;
	}

	public void setBk12Clean(Double bk12Clean) {
		this.bk12Clean = bk12Clean;
	}

	@Column(name="BK12_NUM_CRED")
	public Double getBk12NumCred() {
		return bk12NumCred;
	}

	public void setBk12NumCred(Double bk12NumCred) {
		this.bk12NumCred = bk12NumCred;
	}

	@Column(name="BK12_NUM_TC_ACT")
	public Double getBk12NumTcAct() {
		return bk12NumTcAct;
	}

	public void setBk12NumTcAct(Double bk12NumTcAct) {
		this.bk12NumTcAct = bk12NumTcAct;
	}

	@Column(name="NBK12_NUM_CRED")
	public Double getNbk12NumCred() {
		return nbk12NumCred;
	}

	public void setNbk12NumCred(Double nbk12NumCred) {
		this.nbk12NumCred = nbk12NumCred;
	}

	@Column(name="BK12_NUM_EXP_PAIDONTIME")
	public Double getBk12NumExpPaidontime() {
		return bk12NumExpPaidontime;
	}

	public void setBk12NumExpPaidontime(Double bk12NumExpPaidontime) {
		this.bk12NumExpPaidontime = bk12NumExpPaidontime;
	}

	@Column(name="BK12_PCT_PROMT")
	public Double getBk12PctPromt() {
		return bk12PctPromt;
	}

	public void setBk12PctPromt(Double bk12PctPromt) {
		this.bk12PctPromt = bk12PctPromt;
	}

	@Column(name="NBK12_PCT_PROMT")
	public Double getNbk12PctPromt() {
		return nbk12PctPromt;
	}

	public void setNbk12PctPromt(Double nbk12PctPromt) {
		this.nbk12PctPromt = nbk12PctPromt;
	}

	@Column(name="BK12_PCT_SAT")
	public Double getBk12PctSat() {
		return bk12PctSat;
	}

	public void setBk12PctSat(Double bk12PctSat) {
		this.bk12PctSat = bk12PctSat;
	}

	@Column(name="NBK12_PCT_SAT")
	public Double getNbk12PctSat() {
		return nbk12PctSat;
	}

	public void setNbk12PctSat(Double nbk12PctSat) {
		this.nbk12PctSat = nbk12PctSat;
	}

	@Column(name="BK24_PCT_60PLUS")
	public Double getBk24Pct60plus() {
		return bk24Pct60plus;
	}

	public void setBk24Pct60plus(Double bk24Pct60plus) {
		this.bk24Pct60plus = bk24Pct60plus;
	}

	@Column(name="NBK24_PCT_60PLUS")
	public Double getNbk24Pct60plus() {
		return nbk24Pct60plus;
	}

	public void setNbk24Pct60plus(Double nbk24Pct60plus) {
		this.nbk24Pct60plus = nbk24Pct60plus;
	}

	@Column(name="NBK12_COMM_PCT_PLUS")
	public Double getNbk12CommPctPlus() {
		return nbk12CommPctPlus;
	}

	public void setNbk12CommPctPlus(Double nbk12CommPctPlus) {
		this.nbk12CommPctPlus = nbk12CommPctPlus;
	}

	@Column(name="BK12_PCT_90PLUS")
	public Double getBk12Pct90plus() {
		return bk12Pct90plus;
	}

	public void setBk12Pct90plus(Double bk12Pct90plus) {
		this.bk12Pct90plus = bk12Pct90plus;
	}

	@Column(name="BK12_DPD_PROM")
	public Double getBk12DpdProm() {
		return bk12DpdProm;
	}

	public void setBk12DpdProm(Double bk12DpdProm) {
		this.bk12DpdProm = bk12DpdProm;
	}

	@Column(name="BK12_IND_QCRA")
	public Double getBk12IndQcra() {
		return bk12IndQcra;
	}

	public void setBk12IndQcra(Double bk12IndQcra) {
		this.bk12IndQcra = bk12IndQcra;
	}

	@Column(name="BK12_MAX_CREDIT_AMT")
	public Double getK12MaxCreditAmt() {
		return K12MaxCreditAmt;
	}

	public void setK12MaxCreditAmt(Double k12MaxCreditAmt) {
		K12MaxCreditAmt = k12MaxCreditAmt;
	}

	@Column(name="MONTHS_ON_FILE_BANKING")
	public Double getMonthsOnFileBanking() {
		return monthsOnFileBanking;
	}

	public void setMonthsOnFileBanking(Double monthsOnFileBanking) {
		this.monthsOnFileBanking = monthsOnFileBanking;
	}

	@Column(name="MONTHS_SINCE_LAST_OPEN_BANKING")
	public Double getMonthsSinceLastOpenBanking() {
		return monthsSinceLastOpenBanking;
	}

	public void setMonthsSinceLastOpenBanking(Double monthsSinceLastOpenBanking) {
		this.monthsSinceLastOpenBanking = monthsSinceLastOpenBanking;
	}

	@Column(name="BK_IND_PMOR")
	public Double getBkIndPmor() {
		return bkIndPmor;
	}

	public void setBkIndPmor(Double bkIndPmor) {
		this.bkIndPmor = bkIndPmor;
	}

	@Column(name="BK24_IND_EXP")
	public Double getBk24IndExp() {
		return bk24IndExp;
	}

	public void setBk24IndExp(Double bk24IndExp) {
		this.bk24IndExp = bk24IndExp;
	}

	@Column(name="BK_12_INST")
	public Double getBk12Inst() {
		return bk12Inst;
	}

	public void setBk12Inst(Double bk12Inst) {
		this.bk12Inst = bk12Inst;
	}

	@Column(name="BK_DEUDA_TOT")
	public Double getBkDeudaTot() {
		return bkDeudaTot;
	}

	public void setBkDeudaTot(Double bkDeudaTot) {
		this.bkDeudaTot = bkDeudaTot;
	}

	@Column(name="BK_DEUDA_CP")
	public Double getBkDeudaCp() {
		return bkDeudaCp;
	}

	public void setBkDeudaCp(Double bkDeudaCp) {
		this.bkDeudaCp = bkDeudaCp;
	}

	@Column(name="NBK_DEUDA_TOT")
	public Double getNbkDeudaTot() {
		return nbkDeudaTot;
	}

	public void setNbkDeudaTot(Double nbkDeudaTot) {
		this.nbkDeudaTot = nbkDeudaTot;
	}

	@Column(name="NBK_DEUDA_CP")
	public Double getNbkDeudaCp() {
		return nbkDeudaCp;
	}

	public void setNbkDeudaCp(Double nbkDeudaCp) {
		this.nbkDeudaCp = nbkDeudaCp;
	}

	@Column(name="DEUDA_TOT")
	public Double getDeudaTot() {
		return deudaTot;
	}

	public void setDeudaTot(Double deudaTot) {
		this.deudaTot = deudaTot;
	}

	@Column(name="DEUDA_TOT_CP")
	public Double getDeudaTotCp() {
		return deudaTotCp;
	}

	public void setDeudaTotCp(Double deudaTotCp) {
		this.deudaTotCp = deudaTotCp;
	}

	@Column(name="FECHA_EDO_FINAN")
	public Date getFechaEdoFinan() {
		return fechaEdoFinan;
	}

	public void setFechaEdoFinan(Date fechaEdoFinan) {
		this.fechaEdoFinan = fechaEdoFinan;
	}

	@Column(name="auditados")
	public String getAuditados() {
		return auditados;
	}

	public void setAuditados(String auditados) {
		this.auditados = auditados;
	}

	@Column(name="VENTAS_ANUALES")
	public Double getVentasAnuales() {
		return ventasAnuales;
	}

	public void setVentasAnuales(Double ventasAnuales) {
		this.ventasAnuales = ventasAnuales;
	}

	@Column(name="UTILIDAD_OPERATIVA")
	public Double getUtilidadOperativa() {
		return utilidadOperativa;
	}

	public void setUtilidadOperativa(Double utilidadOperativa) {
		this.utilidadOperativa = utilidadOperativa;
	}

	@Column(name="GASTOS_FINANCIEROS")
	public Double getGastosFinancieros() {
		return GastosFinancieros;
	}

	public void setGastosFinancieros(Double gastosFinancieros) {
		GastosFinancieros = gastosFinancieros;
	}

	@Column(name="UTILIDAD_NETA")
	public Double getUtilidadNeta() {
		return utilidadNeta;
	}

	public void setUtilidadNeta(Double utilidadNeta) {
		this.utilidadNeta = utilidadNeta;
	}

	@Column(name="ACTIVO_TOTAL")
	public Double getActivoTotal() {
		return activoTotal;
	}

	public void setActivoTotal(Double activoTotal) {
		this.activoTotal = activoTotal;
	}

	@Column(name="ACTIVO_CIRCULANTE")
	public Double getActivoCirculante() {
		return activoCirculante;
	}

	public void setActivoCirculante(Double activoCirculante) {
		this.activoCirculante = activoCirculante;
	}

	@Column(name="PASIVO_TOTAL")
	public Double getPasivoTotal() {
		return pasivoTotal;
	}

	public void setPasivoTotal(Double pasivoTotal) {
		this.pasivoTotal = pasivoTotal;
	}

	@Column(name="PASIVO_CIRCULANTE")
	public Double getPasivoCirculante() {
		return pasivoCirculante;
	}

	public void setPasivoCirculante(Double pasivoCirculante) {
		this.pasivoCirculante = pasivoCirculante;
	}

	@Column(name="CAPITAL_CONTABLE")
	public Double getCapitalContable() {
		return capitalContable;
	}

	public void setCapitalContable(Double capitalContable) {
		this.capitalContable = capitalContable;
	}

	@Column(name="AGENCIAS_CALIF")
	public String getAgenciasCalif() {
		return agenciasCalif;
	}

	public void setAgenciasCalif(String agenciasCalif) {
		this.agenciasCalif = agenciasCalif;
	}

	@Column(name="ESTAB_ECONOMICA")
	public String getEstabEconomica() {
		return estabEconomica;
	}

	public void setEstabEconomica(String estabEconomica) {
		this.estabEconomica = estabEconomica;
	}

	@Column(name="CARACT_COMPETEN")
	public String getCaractCompeten() {
		return caractCompeten;
	}

	public void setCaractCompeten(String caractCompeten) {
		this.caractCompeten = caractCompeten;
	}

	@Column(name="CONCENTR_CLIENTES")
	public String getConcentrClientes() {
		return concentrClientes;
	}

	public void setConcentrClientes(String concentrClientes) {
		this.concentrClientes = concentrClientes;
	}

	@Column(name="CONCENTR_PROVEEDOR")
	public String getConcentrProveedor() {
		return concentrProveedor;
	}

	public void setConcentrProveedor(String concentrProveedor) {
		this.concentrProveedor = concentrProveedor;
	}

	@Column(name="INDEPEND_CONSEJO_ADMN")
	public String getIndependConsejoAdmn() {
		return independConsejoAdmn;
	}

	public void setIndependConsejoAdmn(String independConsejoAdmn) {
		this.independConsejoAdmn = independConsejoAdmn;
	}

	@Column(name="ESTRUCTURA_ORGA")
	public String getEstructuraOrga() {
		return estructuraOrga;
	}

	public void setEstructuraOrga(String estructuraOrga) {
		this.estructuraOrga = estructuraOrga;
	}

	@Column(name="COMP_ACCIONARIA")
	public String getCompAccionaria() {
		return compAccionaria;
	}

	public void setCompAccionaria(String compAccionaria) {
		this.compAccionaria = compAccionaria;
	}

	public Double getUdi() {
		return udi;
	}

	public void setUdi(Double udi) {
		this.udi = udi;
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

	@Column(name="fecha_registro")
	public Date getFechaReg() {
		return fechaReg;
	}

	public void setFechaReg(Date fechaReg) {
		this.fechaReg = fechaReg;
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

	@Column(name="estatus_cartera")
	public String getEstatusCartera() {
		return estatusCartera;
	}

	public void setEstatusCartera(String estatusCartera) {
		this.estatusCartera = estatusCartera;
	}

	@Column(name="FECHA_ACT")
	public Date getFechaAct() {
		return fechaAct;
	}

	public void setFechaAct(Date fechaAct) {
		this.fechaAct = fechaAct;
	}

//	@Column(name="IMPORTE_RESERVA")
//	public Double getImporteReserva() {
//		return importeReserva;
//	}
//
//
//	public void setImporteReserva(Double importeReserva) {
//		this.importeReserva = importeReserva;
//	}	
	
//	@Column(name="RESERVA_ETAPA_1")
//	public Double getMontoReserva1() {
//		return montoReserva1;
//	}
//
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

	@Column(name="SCIAN")
	public Integer getScian() {
		return scian;
	}


	public void setScian(Integer scian) {
		this.scian = scian;
	}

	@Column(name="FINANCIEROS_AUDITADOS")
	public String getFinancierosAuditados() {
		return financierosAuditados;
	}


	public void setFinancierosAuditados(String financierosAuditados) {
		this.financierosAuditados = financierosAuditados;
	}

	@Column(name="CTAS_Y_DOCS_POR_COBRAR")
	public Double getCtasDocsPorCobrar() {
		return ctasDocsPorCobrar;
	}


	public void setCtasDocsPorCobrar(Double ctasDocsPorCobrar) {
		this.ctasDocsPorCobrar = ctasDocsPorCobrar;
	}

	@Column(name="EFECTIVO")
	public Double getEfectivo() {
		return efectivo;
	}


	public void setEfectivo(Double efectivo) {
		this.efectivo = efectivo;
	}

	@Column(name="GASTOS_POR_INTERESES")
	public Double getGastosPorIntereses() {
		return gastosPorIntereses;
	}


	public void setGastosPorIntereses(Double gastosPorIntereses) {
		this.gastosPorIntereses = gastosPorIntereses;
	}

	@Column(name="INVERSIONES_A_CORTO")
	public Double getInversionesCorto() {
		return inversionesCorto;
	}


	public void setInversionesCorto(Double inversionesCorto) {
		this.inversionesCorto = inversionesCorto;
	}

	@Column(name="PROPIEDAD_PLANTA_EQUIPO")
	public Double getPropiedadPlantaEquipo() {
		return propiedadPlantaEquipo;
	}


	public void setPropiedadPlantaEquipo(Double propiedadPlantaEquipo) {
		this.propiedadPlantaEquipo = propiedadPlantaEquipo;
	}

	@Column(name="PROVEEDORES")
	public Double getProveedores() {
		return proveedores;
	}


	public void setProveedores(Double proveedores) {
		this.proveedores = proveedores;
	}

	@Column(name="PRESTAMOS_A_CORTO")
	public Double getPrestamosCorto() {
		return prestamosCorto;
	}


	public void setPrestamosCorto(Double prestamosCorto) {
		this.prestamosCorto = prestamosCorto;
	}

	@Column(name="COSTO_DE_VENTAS")
	public Double getCostoDeVentas() {
		return costoDeVentas;
	}


	public void setCostoDeVentas(Double costoDeVentas) {
		this.costoDeVentas = costoDeVentas;
	}

	@Column(name="UTILIDAD_BRUTA")
	public Double getUtilidadBruta() {
		return utilidadBruta;
	}


	public void setUtilidadBruta(Double utilidadBruta) {
		this.utilidadBruta = utilidadBruta;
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

	@Column(name="RIA")
	public Date getFechaVtoPago() {
		return fechaVtoPago;
	}


	public void setFechaVtoPago(Date fechaVtoPago) {
		this.fechaVtoPago = fechaVtoPago;
	}

	@Column(name="VTO_ACTUAL")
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
	
	
	
}
