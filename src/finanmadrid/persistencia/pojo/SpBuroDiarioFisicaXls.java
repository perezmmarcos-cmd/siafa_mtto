package finanmadrid.persistencia.pojo;

import java.io.Serializable;


public class SpBuroDiarioFisicaXls implements Serializable {
	
	
	private static final long serialVersionUID = 1L;
	
	
	private Long num;
	private Long id_oper;
	private Long idPropietario;
	private String cartera;
	private String id_periodo;	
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
	private String fechaDefuncion;	
	private String defuncion;	
	private String dependientes;	
	private String direccion1;
	private String direccion2;	
	private String colonia;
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
	private String saldoVencido;	
	private String recibosPendientes;	
	private String mop; 
	private String saldoPendienteBuro;
	private String saldoVencidoBuro;	
	private String recibosPendientesBuro;	
	private String mopBuro;
	private String status;	
	private String claveObservacion;

	
	public Long getNum() {
		return this.num;
	}
	
	public void setNum(Long num) {
		this.num = num;
	}
	
	public Long getId_oper() {
		return this.id_oper;
	}
	
	public void setId_oper(Long id_oper) {
		this.id_oper = id_oper;
	}

	public String getId_periodo() {
		return this.id_periodo;
	}
	
	public void setId_periodo(String id_periodo) {
		this.id_periodo = id_periodo;
	}																	

	public String getPaterno() {
		return this.paterno;
	}
	
	public void setPaterno(String paterno) {
		this.paterno = paterno;
	}

	public String getMaterno() {
		return this.materno;
	}
	
	public void setMaterno(String materno) {
		this.materno = materno;
	}

	public String getNombre1() {
		return this.nombre1;
	}
	
	public void setNombre1(String nombre1) {
		this.nombre1 = nombre1;
	}

	public String getNombre2() {
		return this.nombre2;
	}
	
	public void setNombre2(String nombre2) {
		this.nombre2 = nombre2;
	}

	public String getFechaNacimiento() {
		return this.fechaNacimiento;
	}
	
	public void setFechaNacimiento(String fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}

	public String getRfc() {
		return this.rfc;
	}
	
	public void setRfc(String rfc) {
		this.rfc = rfc;
	}

	public String getNacionalidad() {
		return this.nacionalidad;
	}
	
	public void setNacionalidad(String nacionalidad) {
		this.nacionalidad = nacionalidad;
	}

	public String getCveVivienda() {
		return this.cveVivienda;
	}
	
	public void setCveVivienda(String cveVivienda) {
		this.cveVivienda = cveVivienda;
	}

	public String getCveEdoCivil() {
		return this.cveEdoCivil;
	}
	
	public void setCveEdoCivil(String cveEdoCivil) {
		this.cveEdoCivil = cveEdoCivil;
	}

	public String getSexo() {
		return this.sexo;
	}
	
	public void setSexo(String sexo) {
		this.sexo = sexo;
	}

	public String getFechaDefuncion() {
		return this.fechaDefuncion;
	}
	
	public void setFechaDefuncion(String fechaDefuncion) {
		this.fechaDefuncion = fechaDefuncion;
	}

	public String getDefuncion() {
		return this.defuncion;
	}
	
	public void setDefuncion(String defuncion) {
		this.defuncion = defuncion;
	}

	public String getDependientes() {
		return this.dependientes;
	}
	
	public void setDependientes(String dependientes) {
		this.dependientes = dependientes;
	}

	public String getDireccion1() {
		return this.direccion1;
	}
	
	public void setDireccion1(String direccion1) {
		this.direccion1 = direccion1;
	}

	public String getDireccion2() {
		return this.direccion2;
	}
	
	public void setDireccion2(String direccion2) {
		this.direccion2 = direccion2;
	}

	public String getColonia() {
		return this.colonia;
	}
	
	public void setColonia(String colonia) {
		this.colonia = colonia;
	}

	public String getCiudad() {
		return this.ciudad;
	}
	
	public void setCiudad(String ciudad) {
		this.ciudad = ciudad;
	}

	public String getEstado() {
		return this.estado;
	}
	
	public void setEstado(String estado) {
		this.estado = estado;
	}

	public String getCp() {
		return this.cp;
	}
	
	public void setCp(String cp) {
		this.cp = cp;
	}

	public String getEmpleo() {
		return this.empleo;
	}
	
	public void setEmpleo(String empleo) {
		this.empleo = empleo;
	}

	public String getPuesto() {
		return this.puesto;
	}
	
	public void setPuesto(String puesto) {
		this.puesto = puesto;
	}

	public String getFechaContratoActual() {
		return this.fechaContratoActual;
	}
	
	public void setFechaContratoActual(String fechaContratoActual) {
		this.fechaContratoActual = fechaContratoActual;
	}

	public String getIngresoFijo() {
		return this.ingresoFijo;
	}
	
	public void setIngresoFijo(String ingresoFijo) {
		this.ingresoFijo = ingresoFijo;
	}

	public String getNumeroBuro() {
		return this.numeroBuro;
	}
	
	public void setNumeroBuro(String numeroBuro) {
		this.numeroBuro = numeroBuro;
	}

	public String getNombreBuro() {
		return this.nombreBuro;
	}
	
	public void setNombreBuro(String nombreBuro) {
		this.nombreBuro = nombreBuro;
	}

	public String getNumeroContrato() {
		return this.numeroContrato;
	}
	
	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}

	public String getTipoRespon() {
		return this.tipoRespon;
	}
	
	public void setTipoRespon(String tipoRespon) {
		this.tipoRespon = tipoRespon;
	}

	public String getTipoCuenta() {
		return this.tipoCuenta;
	}
	
	public void setTipoCuenta(String tipoCuenta) {
		this.tipoCuenta = tipoCuenta;
	}

	public String getTipoContrato() {
		return this.tipoContrato;
	}
	
	public void setTipoContrato(String tipoContrato) {
		this.tipoContrato = tipoContrato;
	}

	public String getUnidadMonetaria() {
		return this.unidadMonetaria;
	}
	
	public void setUnidadMonetaria(String unidadMonetaria) {
		this.unidadMonetaria = unidadMonetaria;
	}

	public String getPlazo() {
		return this.plazo;
	}
	
	public void setPlazo(String plazo) {
		this.plazo = plazo;
	}

	public String getFrecuenciaPagos() {
		return this.frecuenciaPagos;
	}
	
	public void setFrecuenciaPagos(String frecuenciaPagos) {
		this.frecuenciaPagos = frecuenciaPagos;
	}

	public String getMensualidadActual() {
		return this.mensualidadActual;
	}
	
	public void setMensualidadActual(String mensualidadActual) {
		this.mensualidadActual = mensualidadActual;
	}

	public String getFechaFirma() {
		return this.fechaFirma;
	}
	
	public void setFechaFirma(String fechaFirma) {
		this.fechaFirma = fechaFirma;
	}

	public String getUltimoCobro() {
		return this.ultimoCobro;
	}
	
	public void setUltimoCobro(String ultimoCobro) {
		this.ultimoCobro = ultimoCobro;
	}

	public String getUltimaDisposicion() {
		return this.ultimaDisposicion;
	}
	
	public void setUltimaDisposicion(String ultimaDisposicion) {
		this.ultimaDisposicion = ultimaDisposicion;
	}

	public String getFechaCierre() {
		return this.fechaCierre;
	}
	
	public void setFechaCierre(String fechaCierre) {
		this.fechaCierre = fechaCierre;
	}

	public String getAdeudoTotal() {
		return this.adeudoTotal;
	}
	
	public void setAdeudoTotal(String adeudoTotal) {
		this.adeudoTotal = adeudoTotal;
	}

	public String getSaldoPendiente() {
		return this.saldoPendiente;
	}
	
	public void setSaldoPendiente(String saldoPendiente) {
		this.saldoPendiente = saldoPendiente;
	}

	public String getSaldoVencido() {
		return this.saldoVencido;
	}
	
	public void setSaldoVencido(String saldoVencido) {
		this.saldoVencido = saldoVencido;
	}

	public String getRecibosPendientes() {
		return this.recibosPendientes;
	}
	
	public void setRecibosPendientes(String recibosPendientes) {
		this.recibosPendientes = recibosPendientes;
	}

	public String getMop() {
		return this.mop;
	}
	
	public void setMop(String mop) {
		this.mop = mop;
	}
	
	public String getSaldoPendienteBuro() {
		return this.saldoPendienteBuro;
	}
	
	public void setSaldoPendienteBuro(String saldoPendienteBuro) {
		this.saldoPendienteBuro = saldoPendienteBuro;
	}
	
	public String getSaldoVencidoBuro() {
			return this.saldoVencidoBuro;
		}
		
	public void setSaldoVencidoBuro(String saldoVencidoBuro) {
			this.saldoVencidoBuro = saldoVencidoBuro;
	}
	
	public String getRecibosPendientesBuro() {
		return this.recibosPendientesBuro;
	}
	
	public void setRecibosPendientesBuro(String recibosPendientesBuro) {
		this.recibosPendientesBuro = recibosPendientesBuro;
	}
	
	public String getMopBuro() {
		return this.mopBuro;
	}
	
	public void setMopBuro(String mopBuro) {
		this.mopBuro = mopBuro;
	}
		
	public String getStatus() {
		return this.status;
	}
	
	public void setStatus(String status) {
		this.status = status;
	}

	public String getClaveObservacion() {
		return this.claveObservacion;
	}
	
	public void setClaveObservacion(String claveObservacion) {
		this.claveObservacion = claveObservacion;
	}
	
	public Long getIdPropietario() {
		return idPropietario;
	}

	public void setIdPropietario(Long idPropietario) {
		this.idPropietario = idPropietario;
	}

	public String getCartera() {
		return cartera;
	}

	public void setCartera(String cartera) {
		this.cartera = cartera;
	}

	

}
