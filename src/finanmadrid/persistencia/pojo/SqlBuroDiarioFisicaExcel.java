package finanmadrid.persistencia.pojo;

import java.io.Serializable;


public class SqlBuroDiarioFisicaExcel implements Serializable {
	
	/**
	 *  
	 */
	private static final long serialVersionUID = -6425060935539932032L;
	
	private Long idOper;
	private Long periodo;
	private String paterno;
	private String materno;
	private String nombre1;
	private String nombre2;
	private String fechaNacimiento;
	private String rfc;
	private String nacionalidad;
	private String cveVivienda;
	private String cveEdoCivil;
	private String sexo;
	private String dependientes;
	private String fechaDefuncion;
	private String defuncion;
	private String direccion1;
	private String direccion2;	
	private String colonia;
	private String municipio;
	private String ciudad;
	private String estado;
	private String cp;
	private String empleo;
	private String puesto;
	private String fechaContratoActual;
	private String ingresoFijo;
	private String numeroBuro;
	private String nombreBuro;
	private String numeroContrato;
	private String tipoRespon;
	private String tipoCuenta;
	private String tipoContrato;
	private String unidadMonetaria;
	private String plazo;
	private String frecuenciaPagos;
	private String mensualidadActual;
	private String fechaFirma;
	private String ultimoCobro;
	private String ultimaDisposicion;
	private String fechaCierre;
	private String adeudoTotal;
	private String saldoPendiente;
	private String limiteCredito;
	private String saldoVencido;
	private String recibosPendientes;
	private String saldoPendienteBuro;
	private String saldoVencidoBuro;
	private String recibosPendientesBuro;
	private String mopBuro;
	private String claveObservacion;
	private String fechaIncumplimiento;
	private String saldoInsolutoPrin;
	private String montoUltimoPago;
	private String plazoMeses;
	private String montoCreditoOrigen;
	private String diasAtraso;

	
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public Long getPeriodo() {
		return periodo;
	}
	public void setPeriodo(Long periodo) {
		this.periodo = periodo;
	}
	public String getPaterno() {
		return paterno;
	}
	public void setPaterno(String paterno) {
		this.paterno = paterno;
	}
	public String getMaterno() {
		return materno;
	}
	public void setMaterno(String materno) {
		this.materno = materno;
	}
	public String getNombre1() {
		return nombre1;
	}
	public void setNombre1(String nombre1) {
		this.nombre1 = nombre1;
	}
	public String getNombre2() {
		return nombre2;
	}
	public void setNombre2(String nombre2) {
		this.nombre2 = nombre2;
	}
	public String getFechaNacimiento() {
		return fechaNacimiento;
	}
	public void setFechaNacimiento(String fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}
	public String getRfc() {
		return rfc;
	}
	public void setRfc(String rfc) {
		this.rfc = rfc;
	}
	public String getNacionalidad() {
		return nacionalidad;
	}
	public void setNacionalidad(String nacionalidad) {
		this.nacionalidad = nacionalidad;
	}
	public String getCveVivienda() {
		return cveVivienda;
	}
	public void setCveVivienda(String cveVivienda) {
		this.cveVivienda = cveVivienda;
	}
	public String getCveEdoCivil() {
		return cveEdoCivil;
	}
	public void setCveEdoCivil(String cveEdoCivil) {
		this.cveEdoCivil = cveEdoCivil;
	}
	public String getSexo() {
		return sexo;
	}
	public void setSexo(String sexo) {
		this.sexo = sexo;
	}
	public String getDependientes() {
		return dependientes;
	}
	public void setDependientes(String dependientes) {
		this.dependientes = dependientes;
	}
	public String getFechaDefuncion() {
		return fechaDefuncion;
	}
	public void setFechaDefuncion(String fechaDefuncion) {
		this.fechaDefuncion = fechaDefuncion;
	}
	public String getDefuncion() {
		return defuncion;
	}
	public void setDefuncion(String defuncion) {
		this.defuncion = defuncion;
	}
	public String getDireccion1() {
		return direccion1;
	}
	public void setDireccion1(String direccion1) {
		this.direccion1 = direccion1;
	}
	public String getDireccion2() {
		return direccion2;
	}
	public void setDireccion2(String direccion2) {
		this.direccion2 = direccion2;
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
	public String getMunicipio() {
		return municipio;
	}
	public void setMunicipio(String municipio) {
		this.municipio = municipio;
	}
	public String getEstado() {
		return estado;
	}
	public void setEstado(String estado) {
		this.estado = estado;
	}
	public String getCp() {
		return cp;
	}
	public void setCp(String cp) {
		this.cp = cp;
	}
	public String getEmpleo() {
		return empleo;
	}
	public void setEmpleo(String empleo) {
		this.empleo = empleo;
	}
	public String getPuesto() {
		return puesto;
	}
	public void setPuesto(String puesto) {
		this.puesto = puesto;
	}
	public String getFechaContratoActual() {
		return fechaContratoActual;
	}
	public void setFechaContratoActual(String fechaContratoActual) {
		this.fechaContratoActual = fechaContratoActual;
	}
	public String getIngresoFijo() {
		return ingresoFijo;
	}
	public void setIngresoFijo(String ingresoFijo) {
		this.ingresoFijo = ingresoFijo;
	}
	public String getNumeroBuro() {
		return numeroBuro;
	}
	public void setNumeroBuro(String numeroBuro) {
		this.numeroBuro = numeroBuro;
	}
	public String getNombreBuro() {
		return nombreBuro;
	}
	public void setNombreBuro(String nombreBuro) {
		this.nombreBuro = nombreBuro;
	}
	public String getNumeroContrato() {
		return numeroContrato;
	}
	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}
	public String getTipoRespon() {
		return tipoRespon;
	}
	public void setTipoRespon(String tipoRespon) {
		this.tipoRespon = tipoRespon;
	}
	public String getTipoCuenta() {
		return tipoCuenta;
	}
	public void setTipoCuenta(String tipoCuenta) {
		this.tipoCuenta = tipoCuenta;
	}
	public String getTipoContrato() {
		return tipoContrato;
	}
	public void setTipoContrato(String tipoContrato) {
		this.tipoContrato = tipoContrato;
	}
	public String getUnidadMonetaria() {
		return unidadMonetaria;
	}
	public void setUnidadMonetaria(String unidadMonetaria) {
		this.unidadMonetaria = unidadMonetaria;
	}
	public String getPlazo() {
		return plazo;
	}
	public void setPlazo(String plazo) {
		this.plazo = plazo;
	}
	public String getFrecuenciaPagos() {
		return frecuenciaPagos;
	}
	public void setFrecuenciaPagos(String frecuenciaPagos) {
		this.frecuenciaPagos = frecuenciaPagos;
	}
	public String getMensualidadActual() {
		return mensualidadActual;
	}
	public void setMensualidadActual(String mensualidadActual) {
		this.mensualidadActual = mensualidadActual;
	}
	public String getFechaFirma() {
		return fechaFirma;
	}
	public void setFechaFirma(String fechaFirma) {
		this.fechaFirma = fechaFirma;
	}
	public String getUltimoCobro() {
		return ultimoCobro;
	}
	public void setUltimoCobro(String ultimoCobro) {
		this.ultimoCobro = ultimoCobro;
	}
	public String getUltimaDisposicion() {
		return ultimaDisposicion;
	}
	public void setUltimaDisposicion(String ultimaDisposicion) {
		this.ultimaDisposicion = ultimaDisposicion;
	}
	public String getFechaCierre() {
		return fechaCierre;
	}
	public void setFechaCierre(String fechaCierre) {
		this.fechaCierre = fechaCierre;
	}
	public String getAdeudoTotal() {
		return adeudoTotal;
	}
	public void setAdeudoTotal(String adeudoTotal) {
		this.adeudoTotal = adeudoTotal;
	}
	public String getSaldoPendiente() {
		return saldoPendiente;
	}
	public void setSaldoPendiente(String saldoPendiente) {
		this.saldoPendiente = saldoPendiente;
	}
	public String getLimiteCredito() {
		return limiteCredito;
	}
	public void setLimiteCredito(String limiteCredito) {
		this.limiteCredito = limiteCredito;
	}
	public String getSaldoVencido() {
		return saldoVencido;
	}
	public void setSaldoVencido(String saldoVencido) {
		this.saldoVencido = saldoVencido;
	}
	public String getRecibosPendientes() {
		return recibosPendientes;
	}
	public void setRecibosPendientes(String recibosPendientes) {
		this.recibosPendientes = recibosPendientes;
	}
	public String getSaldoPendienteBuro() {
		return saldoPendienteBuro;
	}
	public void setSaldoPendienteBuro(String saldoPendienteBuro) {
		this.saldoPendienteBuro = saldoPendienteBuro;
	}
	public String getSaldoVencidoBuro() {
		return saldoVencidoBuro;
	}
	public void setSaldoVencidoBuro(String saldoVencidoBuro) {
		this.saldoVencidoBuro = saldoVencidoBuro;
	}
	public String getRecibosPendientesBuro() {
		return recibosPendientesBuro;
	}
	public void setRecibosPendientesBuro(String recibosPendientesBuro) {
		this.recibosPendientesBuro = recibosPendientesBuro;
	}
	public String getMopBuro() {
		return mopBuro;
	}
	public void setMopBuro(String mopBuro) {
		this.mopBuro = mopBuro;
	}
	public String getClaveObservacion() {
		return claveObservacion;
	}
	public void setClaveObservacion(String claveObservacion) {
		this.claveObservacion = claveObservacion;
	}
	public String getFechaIncumplimiento() {
		return fechaIncumplimiento;
	}
	public void setFechaIncumplimiento(String fechaIncumplimiento) {
		this.fechaIncumplimiento = fechaIncumplimiento;
	}
	public String getSaldoInsolutoPrin() {
		return saldoInsolutoPrin;
	}
	public void setSaldoInsolutoPrin(String saldoInsolutoPrin) {
		this.saldoInsolutoPrin = saldoInsolutoPrin;
	}
	public String getMontoUltimoPago() {
		return montoUltimoPago;
	}
	public void setMontoUltimoPago(String montoUltimoPago) {
		this.montoUltimoPago = montoUltimoPago;
	}
	public String getPlazoMeses() {
		return plazoMeses;
	}
	public void setPlazoMeses(String plazoMeses) {
		this.plazoMeses = plazoMeses;
	}
	public String getMontoCreditoOrigen() {
		return montoCreditoOrigen;
	}
	public void setMontoCreditoOrigen(String montoCreditoOrigen) {
		this.montoCreditoOrigen = montoCreditoOrigen;
	}
	public String getDiasAtraso() {
		return diasAtraso;
	}
	public void setDiasAtraso(String diasAtraso) {
		this.diasAtraso = diasAtraso;
	}


}
