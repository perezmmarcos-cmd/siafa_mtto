package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

@SuppressWarnings("serial")
public class RptCobDemografico implements Serializable {

	private String contrato;
	private String titular;
	private String calle;	
	private String colonia;
	private String cp;
	private String ciudad;
	private String estado;
	private String telTitularCasa; 
	private String telTitularOficina;
	private String telTitularCelular;
	private String nombreAval;
	private String telAvalCasa; 
	private String telAvalOficina;
	private String telAvalCelular;
	private String nombreRef1;
	private String parentescoRef1;
	private String telRef1Casa; 
	private String telRef1Oficina;
	private String telRef1Celular;
	private String nombreRef2;
	private String parentescoRef2;
	private String telTef2Casa; 
	private String telRef2Oficina;
	private String telRef2Celular;
	private String nombreRef3;
	private String parentescoRef3;
	private String telRef3Casa; 
	private String telRef3Oficina;
	private String telRef3Celular;
	private String asesor;
	private String agencia;
	private String vendedor;
	private String marca;
	private String modelo;
	private Integer anio;
	private String oficina;
	private Integer plazo;
	private String tarifa;
	private String propietario;
	private String actividadTitular;
	private Double aniosResidencia;
	private Double antiguedadEmpleo; 
	private String visitaInvestiga;
	private Double diasImpago;
	private Double saldoLiquidacion;
	private String fechaInicioCredito;
	private String fechaFinCredito;
	private String fechaUltimoPagado;
	private Double montoUltimoPagado;
	private String estadoCivilTitular;
	private String estadoCivilAval;
	private Double montoFinanciado;
	private Double tasaInteres;
	private String calleAval;	
	private String coloniaAval;
	private String cpAval;
	private String ciudadAval;
	private String estadoAval;
	private String estatusOperacion;
	
    private String exterior;
    private String interior;
    
    
    private Long recibosPagados;
    private Double montoPagados;
    private String genero;
    	
	public String getExterior() {
		return exterior;
	}
	public void setExterior(String exterior) {
		this.exterior = exterior;
	}
	public String getInterior() {
		return interior;
	}
	public void setInterior(String interior) {
		this.interior = interior;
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
	public String getCalle() {
		return calle;
	}
	public void setCalle(String calle) {
		this.calle = calle;
	}
	public String getColonia() {
		return colonia;
	}
	public void setColonia(String colonia) {
		this.colonia = colonia;
	}

	public String getCiudad() {
		return ciudad;
	}
	public void setCiudad(String ciudad) {
		this.ciudad = ciudad;
	}
	public String getEstado() {
		return estado;
	}
	public void setEstado(String estado) {
		this.estado = estado;
	}
	public String getTelTitularCasa() {
		return telTitularCasa;
	}
	public void setTelTitularCasa(String telTitularCasa) {
		this.telTitularCasa = telTitularCasa;
	}
	public String getTelTitularOficina() {
		return telTitularOficina;
	}
	public void setTelTitularOficina(String telTitularOficina) {
		this.telTitularOficina = telTitularOficina;
	}
	public String getTelTitularCelular() {
		return telTitularCelular;
	}
	public void setTelTitularCelular(String telTitularCelular) {
		this.telTitularCelular = telTitularCelular;
	}
	public String getTelAvalCasa() {
		return telAvalCasa;
	}
	public void setTelAvalCasa(String telAvalCasa) {
		this.telAvalCasa = telAvalCasa;
	}
	public String getTelAvalOficina() {
		return telAvalOficina;
	}
	public void setTelAvalOficina(String telAvalOficina) {
		this.telAvalOficina = telAvalOficina;
	}
	public String getTelAvalCelular() {
		return telAvalCelular;
	}
	public void setTelAvalCelular(String telAvalCelular) {
		this.telAvalCelular = telAvalCelular;
	}
	public String getNombreRef1() {
		return nombreRef1;
	}
	public void setNombreRef1(String nombreRef1) {
		this.nombreRef1 = nombreRef1;
	}
	public String getParentescoRef1() {
		return parentescoRef1;
	}
	public void setParentescoRef1(String parentescoRef1) {
		this.parentescoRef1 = parentescoRef1;
	}
	public String getTelRef1Casa() {
		return telRef1Casa;
	}
	public void setTelRef1Casa(String telRef1Casa) {
		this.telRef1Casa = telRef1Casa;
	}
	public String getTelRef1Oficina() {
		return telRef1Oficina;
	}
	public void setTelRef1Oficina(String telRef1Oficina) {
		this.telRef1Oficina = telRef1Oficina;
	}
	public String getTelRef1Celular() {
		return telRef1Celular;
	}
	public void setTelRef1Celular(String telRef1Celular) {
		this.telRef1Celular = telRef1Celular;
	}
	public String getNombreRef2() {
		return nombreRef2;
	}
	public void setNombreRef2(String nombreRef2) {
		this.nombreRef2 = nombreRef2;
	}
	public String getParentescoRef2() {
		return parentescoRef2;
	}
	public void setParentescoRef2(String parentescoRef2) {
		this.parentescoRef2 = parentescoRef2;
	}
	public String getTelTef2Casa() {
		return telTef2Casa;
	}
	public void setTelTef2Casa(String telTef2Casa) {
		this.telTef2Casa = telTef2Casa;
	}
	public String getTelRef2Oficina() {
		return telRef2Oficina;
	}
	public void setTelRef2Oficina(String telRef2Oficina) {
		this.telRef2Oficina = telRef2Oficina;
	}
	public String getTelRef2Celular() {
		return telRef2Celular;
	}
	public void setTelRef2Celular(String telRef2Celular) {
		this.telRef2Celular = telRef2Celular;
	}
	public String getNombreRef3() {
		return nombreRef3;
	}
	public void setNombreRef3(String nombreRef3) {
		this.nombreRef3 = nombreRef3;
	}
	public String getParentescoRef3() {
		return parentescoRef3;
	}
	public void setParentescoRef3(String parentescoRef3) {
		this.parentescoRef3 = parentescoRef3;
	}
	public String getTelRef3Casa() {
		return telRef3Casa;
	}
	public void setTelRef3Casa(String telRef3Casa) {
		this.telRef3Casa = telRef3Casa;
	}
	public String getTelRef3Oficina() {
		return telRef3Oficina;
	}
	public void setTelRef3Oficina(String telRef3Oficina) {
		this.telRef3Oficina = telRef3Oficina;
	}
	public String getTelRef3Celular() {
		return telRef3Celular;
	}
	public void setTelRef3Celular(String telRef3Celular) {
		this.telRef3Celular = telRef3Celular;
	}
	public String getAsesor() {
		return asesor;
	}
	public void setAsesor(String asesor) {
		this.asesor = asesor;
	}
	public String getAgencia() {
		return agencia;
	}
	public void setAgencia(String agencia) {
		this.agencia = agencia;
	}
	public String getVendedor() {
		return vendedor;
	}
	public void setVendedor(String vendedor) {
		this.vendedor = vendedor;
	}
	public String getMarca() {
		return marca;
	}
	public void setMarca(String marca) {
		this.marca = marca;
	}
	public String getModelo() {
		return modelo;
	}
	public void setModelo(String modelo) {
		this.modelo = modelo;
	}
	public Integer getAnio() {
		return anio;
	}
	public void setAnio(Integer anio) {
		this.anio = anio;
	}
	public String getOficina() {
		return oficina;
	}
	public void setOficina(String oficina) {
		this.oficina = oficina;
	}
	public Integer getPlazo() {
		return plazo;
	}
	public void setPlazo(Integer plazo) {
		this.plazo = plazo;
	}
	public String getTarifa() {
		return tarifa;
	}
	public void setTarifa(String tarifa) {
		this.tarifa = tarifa;
	}
	public String getPropietario() {
		return propietario;
	}
	public void setPropietario(String propietario) {
		this.propietario = propietario;
	}
	public String getActividadTitular() {
		return actividadTitular;
	}
	public void setActividadTitular(String actividadTitular) {
		this.actividadTitular = actividadTitular;
	}
	public Double getAniosResidencia() {
		return aniosResidencia;
	}
	public void setAniosResidencia(Double aniosResidencia) {
		this.aniosResidencia = aniosResidencia;
	}
	public Double getAntiguedadEmpleo() {
		return antiguedadEmpleo;
	}
	public void setAntiguedadEmpleo(Double antiguedadEmpleo) {
		this.antiguedadEmpleo = antiguedadEmpleo;
	}
	public String getVisitaInvestiga() {
		return visitaInvestiga;
	}
	public void setVisitaInvestiga(String visitaInvestiga) {
		this.visitaInvestiga = visitaInvestiga;
	}
	public Double getDiasImpago() {
		return diasImpago;
	}
	public void setDiasImpago(Double diasImpago) {
		this.diasImpago = diasImpago;
	}
	public Double getSaldoLiquidacion() {
		return saldoLiquidacion;
	}
	public void setSaldoLiquidacion(Double saldoLiquidacion) {
		this.saldoLiquidacion = saldoLiquidacion;
	}
	public String getNombreAval() {
		return nombreAval;
	}
	public void setNombreAval(String nombreAval) {
		this.nombreAval = nombreAval;
	}
	public String getCp() {
		return cp;
	}
	public void setCp(String cp) {
		this.cp = cp;
	}
	public String getFechaInicioCredito() {
		return fechaInicioCredito;
	}
	public void setFechaInicioCredito(String fechaInicioCredito) {
		this.fechaInicioCredito = fechaInicioCredito;
	}
	public String getFechaFinCredito() {
		return fechaFinCredito;
	}
	public void setFechaFinCredito(String fechaFinCredito) {
		this.fechaFinCredito = fechaFinCredito;
	}
	public String getFechaUltimoPagado() {
		return fechaUltimoPagado;
	}
	public void setFechaUltimoPagado(String fechaUltimoPagado) {
		this.fechaUltimoPagado = fechaUltimoPagado;
	}
	public Double getMontoUltimoPagado() {
		return montoUltimoPagado;
	}
	public void setMontoUltimoPagado(Double montoUltimoPagado) {
		this.montoUltimoPagado = montoUltimoPagado;
	}
//	public Double getComisionApertura() {
//		return comisionApertura;
//	}
//	public void setComisionApertura(Double comisionApertura) {
//		this.comisionApertura = comisionApertura;
//	}
//	public Double getComisionPagada() {
//		return comisionPagada;
//	}
//	public void setComisionPagada(Double comisionPagada) {
//		this.comisionPagada = comisionPagada;
//	}
	public String getEstadoCivilTitular() {
		return estadoCivilTitular;
	}
	public void setEstadoCivilTitular(String estadoCivilTitular) {
		this.estadoCivilTitular = estadoCivilTitular;
	}
	public String getEstadoCivilAval() {
		return estadoCivilAval;
	}
	public void setEstadoCivilAval(String estadoCivilAval) {
		this.estadoCivilAval = estadoCivilAval;
	}
	public Double getMontoFinanciado() {
		return montoFinanciado;
	}
	public void setMontoFinanciado(Double montoFinanciado) {
		this.montoFinanciado = montoFinanciado;
	}
	public Double getTasaInteres() {
		return tasaInteres;
	}
	public void setTasaInteres(Double tasaInteres) {
		this.tasaInteres = tasaInteres;
	}
	public String getCalleAval() {
		return calleAval;
	}
	public void setCalleAval(String calleAval) {
		this.calleAval = calleAval;
	}
	public String getColoniaAval() {
		return coloniaAval;
	}
	public void setColoniaAval(String coloniaAval) {
		this.coloniaAval = coloniaAval;
	}
	public String getCpAval() {
		return cpAval;
	}
	public void setCpAval(String cpAval) {
		this.cpAval = cpAval;
	}
	public String getCiudadAval() {
		return ciudadAval;
	}
	public void setCiudadAval(String ciudadAval) {
		this.ciudadAval = ciudadAval;
	}
	public String getEstadoAval() {
		return estadoAval;
	}
	public void setEstadoAval(String estadoAval) {
		this.estadoAval = estadoAval;
	}
	public String getEstatusOperacion() {
		return estatusOperacion;
	}
	public void setEstatusOperacion(String estatusOperacion) {
		this.estatusOperacion = estatusOperacion;
	}
	public Long getRecibosPagados() {
		return recibosPagados;
	}
	public void setRecibosPagados(Long recibosPagados) {
		this.recibosPagados = recibosPagados;
	}
	public Double getMontoPagados() {
		return montoPagados;
	}
	public void setMontoPagados(Double montoPagados) {
		this.montoPagados = montoPagados;
	}
	public String getGenero() {
		return genero;
	}
	public void setGenero(String genero) {
		this.genero = genero;
	}

}