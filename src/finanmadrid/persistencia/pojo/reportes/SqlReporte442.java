package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * 
 * @author mpm
 *
 */
@SuppressWarnings("serial")
public class SqlReporte442 implements Serializable {
/*
Long	Long	String	String	String	String	Long	Long	Long	Long	Long	Long	Long	Long	Long	Long	Long	Long	Long	String	Long	Long	String	Long	Long	Long	Long	Long	Long	Long	Long	Long	Long	Long	Long	Long	Long	Long	Long
CLAVE_FORMULARIO	NUMERO_SECUENCIA	IDENTIFICADOR_ACREDITADO	RFC	NOMBRE_ACREDITADO	GPO_RIESGO_COMUN_PERTENECE	TIPO_ACREDITADO_RELACIONADO	PER_JURIDICA_ACREDITADO	SECTOR_ECONOMICO_ACREDITADO	ACTIVIDAD_ECONOMICA	NUM_EMPLEADOS_ACREDITADO	INGRESOS_BRUTOS_ACREDITADO	LOCALIDAD	NUM_CONSULTA_BURO	TIPO_ALTA_CREDITO	CARAC_DISPO_CREDITO	IDENT_CREDITO	IDENT_CREDITO_CNBV	IDENT_AGRUP_ASIGNADO	DESTINO_CREDITO	MONTO_CREDITO	DENO_CREDITO	FECHA_VTO_CREDITO	PER_PAGOS_CAP	PER_PAGOS_INT	TASA_REFERENCIA	AJUSTE_TASA_REF	FREC_REV_TASA	MONTO_APOYO	INST_BANCA_DESA	MONTO_COM_GRABADAS	POR_TOT_CUBIERTO_CRED	POR_CUBIERTO_C_GARANTIA_FONDOS	FONDO_FOMENTO	POR_CUBIERTO_POR_AVAL	TIPO_GARANTIA	CIUDAD	ESTADO	PERIODO

*/
	private	Long	claveFormulario;
	private	Long	numeroSecuencia;
	private	String	identificadorAcreditado;
	private	String	rfc;
	private	String	nombreAcreditado;
	private	String	gpoRiesgoComunPertenece;
	private	Long	tipoAcreditadoRelacionado;
	private	Long	perJuridicaAcreditado;
	private	Long	sectorEconomicoAcreditado;
	private	Long	actividadEconomica;
	private	Long	numEmpleadosAcreditado;
	private	Long	ingresosBrutosAcreditado;
	private	Long	localidad;
	private	Long	numConsultaBuro;
	private	Long	tipoAltaCredito;
	private	Long	caracDispoCredito;
	private	Long	identCredito;
	private	String	identCreditoCnbv;
	private	Long	identAgrupAsignado;
	private	String	destinoCredito;
	private	Long	montoCredito;
	private	Long	denoCredito;
	private	String	fechaVtoCredito;
	private	Long	perPagosCap;
	private	Long	perPagosInt;
	private	Long	tasaReferencia;
	private	Long	ajusteTasaRef;
	private	Long	frecRevTasa;
	private	Long	montoApoyo;
	private	Long	instBancaDesa;
	private	Long	montoComGrabadas;
	private	Long	porTotCubiertoCred;
	private	Long	porCubiertoCGarantiaFondos;
	private	Long	fondoFomento;
	private	Long	porCubiertoPorAval;
	private	Long	tipoGarantia;
	private	String	ciudad;
	private	Long	estado;
	private	Long	periodo;
	
	public Long getClaveFormulario() {
		return claveFormulario;
	}

	public void setClaveFormulario(Long claveFormulario) {
		this.claveFormulario = claveFormulario;
	}

	public Long getNumeroSecuencia() {
		return numeroSecuencia;
	}

	public void setNumeroSecuencia(Long numeroSecuencia) {
		this.numeroSecuencia = numeroSecuencia;
	}

	public String getIdentificadorAcreditado() {
		return identificadorAcreditado;
	}

	public void setIdentificadorAcreditado(String identificadorAcreditado) {
		this.identificadorAcreditado = identificadorAcreditado;
	}

	public String getRfc() {
		return rfc;
	}

	public void setRfc(String rfc) {
		this.rfc = rfc;
	}

	public String getNombreAcreditado() {
		return nombreAcreditado;
	}

	public void setNombreAcreditado(String nombreAcreditado) {
		this.nombreAcreditado = nombreAcreditado;
	}

	public String getGpoRiesgoComunPertenece() {
		return gpoRiesgoComunPertenece;
	}

	public void setGpoRiesgoComunPertenece(String gpoRiesgoComunPertenece) {
		this.gpoRiesgoComunPertenece = gpoRiesgoComunPertenece;
	}

	public Long getTipoAcreditadoRelacionado() {
		return tipoAcreditadoRelacionado;
	}

	public void setTipoAcreditadoRelacionado(Long tipoAcreditadoRelacionado) {
		this.tipoAcreditadoRelacionado = tipoAcreditadoRelacionado;
	}

	public Long getPerJuridicaAcreditado() {
		return perJuridicaAcreditado;
	}

	public void setPerJuridicaAcreditado(Long perJuridicaAcreditado) {
		this.perJuridicaAcreditado = perJuridicaAcreditado;
	}

	public Long getSectorEconomicoAcreditado() {
		return sectorEconomicoAcreditado;
	}

	public void setSectorEconomicoAcreditado(Long sectorEconomicoAcreditado) {
		this.sectorEconomicoAcreditado = sectorEconomicoAcreditado;
	}

	public Long getActividadEconomica() {
		return actividadEconomica;
	}

	public void setActividadEconomica(Long actividadEconomica) {
		this.actividadEconomica = actividadEconomica;
	}

	public Long getNumEmpleadosAcreditado() {
		return numEmpleadosAcreditado;
	}

	public void setNumEmpleadosAcreditado(Long numEmpleadosAcreditado) {
		this.numEmpleadosAcreditado = numEmpleadosAcreditado;
	}

	public Long getIngresosBrutosAcreditado() {
		return ingresosBrutosAcreditado;
	}

	public void setIngresosBrutosAcreditado(Long ingresosBrutosAcreditado) {
		this.ingresosBrutosAcreditado = ingresosBrutosAcreditado;
	}

	public Long getLocalidad() {
		return localidad;
	}

	public void setLocalidad(Long localidad) {
		this.localidad = localidad;
	}

	public Long getNumConsultaBuro() {
		return numConsultaBuro;
	}

	public void setNumConsultaBuro(Long numConsultaBuro) {
		this.numConsultaBuro = numConsultaBuro;
	}

	public Long getTipoAltaCredito() {
		return tipoAltaCredito;
	}

	public void setTipoAltaCredito(Long tipoAltaCredito) {
		this.tipoAltaCredito = tipoAltaCredito;
	}

	public Long getCaracDispoCredito() {
		return caracDispoCredito;
	}

	public void setCaracDispoCredito(Long caracDispoCredito) {
		this.caracDispoCredito = caracDispoCredito;
	}

	public Long getIdentCredito() {
		return identCredito;
	}

	public void setIdentCredito(Long identCredito) {
		this.identCredito = identCredito;
	}

	public String getIdentCreditoCnbv() {
		return identCreditoCnbv;
	}

	public void setIdentCreditoCnbv(String identCreditoCnbv) {
		this.identCreditoCnbv = identCreditoCnbv;
	}

	public Long getIdentAgrupAsignado() {
		return identAgrupAsignado;
	}

	public void setIdentAgrupAsignado(Long identAgrupAsignado) {
		this.identAgrupAsignado = identAgrupAsignado;
	}

	public String getDestinoCredito() {
		return destinoCredito;
	}

	public void setDestinoCredito(String destinoCredito) {
		this.destinoCredito = destinoCredito;
	}

	public Long getMontoCredito() {
		return montoCredito;
	}

	public void setMontoCredito(Long montoCredito) {
		this.montoCredito = montoCredito;
	}

	public Long getDenoCredito() {
		return denoCredito;
	}

	public void setDenoCredito(Long denoCredito) {
		this.denoCredito = denoCredito;
	}

	public String getFechaVtoCredito() {
		return fechaVtoCredito;
	}

	public void setFechaVtoCredito(String fechaVtoCredito) {
		this.fechaVtoCredito = fechaVtoCredito;
	}

	public Long getPerPagosCap() {
		return perPagosCap;
	}

	public void setPerPagosCap(Long perPagosCap) {
		this.perPagosCap = perPagosCap;
	}

	public Long getPerPagosInt() {
		return perPagosInt;
	}

	public void setPerPagosInt(Long perPagosInt) {
		this.perPagosInt = perPagosInt;
	}

	public Long getTasaReferencia() {
		return tasaReferencia;
	}

	public void setTasaReferencia(Long tasaReferencia) {
		this.tasaReferencia = tasaReferencia;
	}

	public Long getAjusteTasaRef() {
		return ajusteTasaRef;
	}

	public void setAjusteTasaRef(Long ajusteTasaRef) {
		this.ajusteTasaRef = ajusteTasaRef;
	}

	public Long getFrecRevTasa() {
		return frecRevTasa;
	}

	public void setFrecRevTasa(Long frecRevTasa) {
		this.frecRevTasa = frecRevTasa;
	}

	public Long getMontoApoyo() {
		return montoApoyo;
	}

	public void setMontoApoyo(Long montoApoyo) {
		this.montoApoyo = montoApoyo;
	}

	public Long getInstBancaDesa() {
		return instBancaDesa;
	}

	public void setInstBancaDesa(Long instBancaDesa) {
		this.instBancaDesa = instBancaDesa;
	}

	public Long getMontoComGrabadas() {
		return montoComGrabadas;
	}

	public void setMontoComGrabadas(Long montoComGrabadas) {
		this.montoComGrabadas = montoComGrabadas;
	}

	public Long getPorTotCubiertoCred() {
		return porTotCubiertoCred;
	}

	public void setPorTotCubiertoCred(Long porTotCubiertoCred) {
		this.porTotCubiertoCred = porTotCubiertoCred;
	}

	public Long getPorCubiertoCGarantiaFondos() {
		return porCubiertoCGarantiaFondos;
	}

	public void setPorCubiertoCGarantiaFondos(Long porCubiertoCGarantiaFondos) {
		this.porCubiertoCGarantiaFondos = porCubiertoCGarantiaFondos;
	}

	public Long getFondoFomento() {
		return fondoFomento;
	}

	public void setFondoFomento(Long fondoFomento) {
		this.fondoFomento = fondoFomento;
	}

	public Long getPorCubiertoPorAval() {
		return porCubiertoPorAval;
	}

	public void setPorCubiertoPorAval(Long porCubiertoPorAval) {
		this.porCubiertoPorAval = porCubiertoPorAval;
	}

	public Long getTipoGarantia() {
		return tipoGarantia;
	}

	public void setTipoGarantia(Long tipoGarantia) {
		this.tipoGarantia = tipoGarantia;
	}

	public String getCiudad() {
		return ciudad;
	}

	public void setCiudad(String ciudad) {
		this.ciudad = ciudad;
	}

	public Long getEstado() {
		return estado;
	}

	public void setEstado(Long estado) {
		this.estado = estado;
	}

	public Long getPeriodo() {
		return periodo;
	}

	public void setPeriodo(Long periodo) {
		this.periodo = periodo;
	}

	public SqlReporte442() {
		super();
	}

	public SqlReporte442(Long claveFormulario,Long numeroSecuencia,String identificadorAcreditado,String rfc,String nombreAcreditado,String gpoRiesgoComunPertenece,Long tipoAcreditadoRelacionado,Long perJuridicaAcreditado,Long sectorEconomicoAcreditado,Long actividadEconomica,Long numEmpleadosAcreditado,Long ingresosBrutosAcreditado,Long localidad,Long numConsultaBuro,Long tipoAltaCredito,Long caracDispoCredito,Long identCredito,String identCreditoCnbv,Long identAgrupAsignado,String destinoCredito,Long montoCredito,Long denoCredito,String fechaVtoCredito,Long perPagosCap,Long perPagosInt,Long tasaReferencia,Long ajusteTasaRef,Long frecRevTasa,Long montoApoyo,Long instBancaDesa,Long montoComGrabadas,Long porTotCubiertoCred,Long porCubiertoCGarantiaFondos,Long fondoFomento,Long porCubiertoPorAval,Long tipoGarantia,String ciudad,Long estado,Long periodo) {
		super();
		this.claveFormulario=claveFormulario;
		this.numeroSecuencia=numeroSecuencia;
		this.identificadorAcreditado=identificadorAcreditado;
		this.rfc=rfc;
		this.nombreAcreditado=nombreAcreditado;
		this.gpoRiesgoComunPertenece=gpoRiesgoComunPertenece;
		this.tipoAcreditadoRelacionado=tipoAcreditadoRelacionado;
		this.perJuridicaAcreditado=perJuridicaAcreditado;
		this.sectorEconomicoAcreditado=sectorEconomicoAcreditado;
		this.actividadEconomica=actividadEconomica;
		this.numEmpleadosAcreditado=numEmpleadosAcreditado;
		this.ingresosBrutosAcreditado=ingresosBrutosAcreditado;
		this.localidad=localidad;
		this.numConsultaBuro=numConsultaBuro;
		this.tipoAltaCredito=tipoAltaCredito;
		this.caracDispoCredito=caracDispoCredito;
		this.identCredito=identCredito;
		this.identCreditoCnbv=identCreditoCnbv;
		this.identAgrupAsignado=identAgrupAsignado;
		this.destinoCredito=destinoCredito;
		this.montoCredito=montoCredito;
		this.denoCredito=denoCredito;
		this.fechaVtoCredito=fechaVtoCredito;
		this.perPagosCap=perPagosCap;
		this.perPagosInt=perPagosInt;
		this.tasaReferencia=tasaReferencia;
		this.ajusteTasaRef=ajusteTasaRef;
		this.frecRevTasa=frecRevTasa;
		this.montoApoyo=montoApoyo;
		this.instBancaDesa=instBancaDesa;
		this.montoComGrabadas=montoComGrabadas;
		this.porTotCubiertoCred=porTotCubiertoCred;
		this.porCubiertoCGarantiaFondos=porCubiertoCGarantiaFondos;
		this.fondoFomento=fondoFomento;
		this.porCubiertoPorAval=porCubiertoPorAval;
		this.tipoGarantia=tipoGarantia;
		this.ciudad=ciudad;
		this.estado=estado;
		this.periodo=periodo;
	}

}
