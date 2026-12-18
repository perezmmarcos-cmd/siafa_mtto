package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

public class SqlReporteRiesgosOperacion implements Serializable {
	
	private static final long serialVersionUID = -1413231419071279224L;
	
	private Long idProsOper;	
	private Long idPersona;
	private String numero_contrato ;
	private String oficina ;
	private String asesor ;
	private String estatus ;
	private Date fecha_entrada ;
	private Date fecha_aprobacion ;
	private Date fecha_activacion ;
	private String personalidad_juridica ;
	private String nombre_titular ;
	private String rfc ;
	private String genero ;
	private String estado_civil ;
	private Long edad ;
	private String tipo_identificacion ;
	private String tipo_calle ;
	private String calle ;
	private String numero_ext ;
	private String numero_int ;
	private String colonia ;
	private String ciudad ;
	private String estado ;
	private String tipo_domicilio ;
	private Long meses_residencia ;
	private Long anios_residencia ;
	private String telefono_titular ;
	private String telefono_titular_casa ;
	private String telefono_titular_oficina ;
	private String telefono_titular_celular ;
	private String numero_identificacion ;
	private Date fecha_identificacion_expirada ;
	private Long plazo ;
	private String tarifa ;
	private String nombre_proveedor ;
	private String modelo ;
	private String marca ;
	private Long anio ;
	private String usado ;
	private String vendedor ;
	private Double valor_vehiculo ;
	private Double enganche ;
	private Double monto ;
	private String proveedor ;
	private Double mensualidad ;
	private String numm_cuenta ;
	private String titular_casa ;
	private String correo ;
	private String cp ;
	private String empleado_finan ;
	private String sector ;
	private String tipo_contrato ;
	private String actividad ;
	private String puesto ;
	private String giro ;
	private Long   meses_laborados ;
	private String nombre_jefe_inmediato ;
	private String empresa ;
	private String tipo_empleo ;
	private String emmail_empleo ;
	private String pagina_web ;
	private Long   anios_laborados ;
	private String tipo_calle_empl ;
	private String calle_empl ;
	private String numero_ext_empl ;
	private String numero_int_empl ;
	private String colonia_empl ;
	private String ciudad_empl ;
	private String estado_empl ;
	private String tipo_domicilio_empl ;
	private Long   meses_residencia_empl ;
	private String cp_empl ;
	private Double egreso_bien_raiz ;
	private Double egreso_fijo ;
	private Double ingreso_fijo ;
	private Double ingreso_bien_raiz ;
	private Double otro_ingreso ;
	private Double patrimonio ;
	private Double ingreso_bruto ;
	private String patrimonio_concepto ;
	private Double auto ;
	private Double seguro_vida ;
	private Double seguro_auto ;
	private Double comision_apertura ;
	private Double localizador ;
	private Double garantia_extendida ;
	private Double accesorios ;
	private Double otros_gastos ;
	private Double asistencia_integgral ;
	private Double garantia_estetica ;
	private Double plus_key ;
	private Double total_financiado;
	private Double tasa_base;
	private String seguro_finan_si_no;
	private Double total_ingresos;
	private String enganche_porcentaje;
	private String comision_apertura_porcentaje;

	public SqlReporteRiesgosOperacion(Long idProsOper, Long idPersona,
			String numeroContrato, String oficina, String asesor,
			String estatus, Date fechaEntrada, Date fechaAprobacion,
			Date fechaActivacion, String personalidadJuridica,
			String nombreTitular, String rfc, String genero,
			String estadoCivil, Long edad, String tipoIdentificacion,
			String tipoCalle, String calle, String numeroExt, String numeroInt,
			String colonia, String ciudad, String estado, String tipoDomicilio,
			Long mesesResidencia, Long aniosResidencia, String telefonoTitular,
			String telefonoTitularCasa, String telefonoTitularOficina,
			String telefonoTitularCelular, String numeroIdentificacion,
			Date fechaIdentificacionExpirada, Long plazo, String tarifa,
			String nombreProveedor, String modelo, String marca, Long anio,
			String usado, String vendedor, Double valorVehiculo,
			Double enganche, Double monto, String proveedor,
			Double mensualidad, String nummCuenta, String titularCasa,
			String correo, String cp, String empleadoFinan, String sector,
			String tipoContrato, String actividad, String puesto, String giro,
			Long mesesLaborados, String nombreJefeInmediato, String empresa,
			String tipoEmpleo, String emmailEmpleo, String paginaWeb,
			Long aniosLaborados, String tipoCalleEmpl, String calleEmpl,
			String numeroExtEmpl, String numeroIntEmpl, String coloniaEmpl,
			String ciudadEmpl, String estadoEmpl, String tipoDomicilioEmpl,
			Long mesesResidenciaEmpl, String cpEmpl, Double egresoBienRaiz,
			Double egresoFijo, Double ingresoFijo, Double ingresoBienRaiz,
			Double otroIngreso, Double patrimonio, Double ingresoBruto,
			String patrimonioConcepto, Double auto, Double seguroVida,
			Double seguroAuto, Double comisionApertura, Double localizador,
			Double garantiaExtendida, Double plusKey, Double accesorios, Double otrosGastos,
			Double asistenciaInteggral, Double garantiaEstetica,
			Double totalFinanciado, Double tasaBase, String seguroFinanSiNo,
			Double totalIngresos, String enganchePorcentaje,
			String comisionAperturaPorcentaje) {
		super();
		this.idProsOper = idProsOper;
		this.idPersona = idPersona;
		numero_contrato = numeroContrato;
		this.oficina = oficina;
		this.asesor = asesor;
		this.estatus = estatus;
		fecha_entrada = fechaEntrada;
		fecha_aprobacion = fechaAprobacion;
		fecha_activacion = fechaActivacion;
		personalidad_juridica = personalidadJuridica;
		nombre_titular = nombreTitular;
		this.rfc = rfc;
		this.genero = genero;
		estado_civil = estadoCivil;
		this.edad = edad;
		tipo_identificacion = tipoIdentificacion;
		tipo_calle = tipoCalle;
		this.calle = calle;
		numero_ext = numeroExt;
		numero_int = numeroInt;
		this.colonia = colonia;
		this.ciudad = ciudad;
		this.estado = estado;
		tipo_domicilio = tipoDomicilio;
		meses_residencia = mesesResidencia;
		anios_residencia = aniosResidencia;
		telefono_titular = telefonoTitular;
		telefono_titular_casa = telefonoTitularCasa;
		telefono_titular_oficina = telefonoTitularOficina;
		telefono_titular_celular = telefonoTitularCelular;
		numero_identificacion = numeroIdentificacion;
		fecha_identificacion_expirada = fechaIdentificacionExpirada;
		this.plazo = plazo;
		this.tarifa = tarifa;
		nombre_proveedor = nombreProveedor;
		this.modelo = modelo;
		this.marca = marca;
		this.anio = anio;
		this.usado = usado;
		this.vendedor = vendedor;
		valor_vehiculo = valorVehiculo;
		this.enganche = enganche;
		this.monto = monto;
		this.proveedor = proveedor;
		this.mensualidad = mensualidad;
		numm_cuenta = nummCuenta;
		titular_casa = titularCasa;
		this.correo = correo;
		this.cp = cp;
		empleado_finan = empleadoFinan;
		this.sector = sector;
		tipo_contrato = tipoContrato;
		this.actividad = actividad;
		this.puesto = puesto;
		this.giro = giro;
		meses_laborados = mesesLaborados;
		nombre_jefe_inmediato = nombreJefeInmediato;
		this.empresa = empresa;
		tipo_empleo = tipoEmpleo;
		emmail_empleo = emmailEmpleo;
		pagina_web = paginaWeb;
		anios_laborados = aniosLaborados;
		tipo_calle_empl = tipoCalleEmpl;
		calle_empl = calleEmpl;
		numero_ext_empl = numeroExtEmpl;
		numero_int_empl = numeroIntEmpl;
		colonia_empl = coloniaEmpl;
		ciudad_empl = ciudadEmpl;
		estado_empl = estadoEmpl;
		tipo_domicilio_empl = tipoDomicilioEmpl;
		meses_residencia_empl = mesesResidenciaEmpl;
		cp_empl = cpEmpl;
		egreso_bien_raiz = egresoBienRaiz;
		egreso_fijo = egresoFijo;
		ingreso_fijo = ingresoFijo;
		ingreso_bien_raiz = ingresoBienRaiz;
		otro_ingreso = otroIngreso;
		this.patrimonio = patrimonio;
		ingreso_bruto = ingresoBruto;
		patrimonio_concepto = patrimonioConcepto;
		this.auto = auto;
		seguro_vida = seguroVida;
		seguro_auto = seguroAuto;
		comision_apertura = comisionApertura;
		this.localizador = localizador;
		garantia_extendida = garantiaExtendida;
		this.accesorios = accesorios;
		otros_gastos = otrosGastos;
		asistencia_integgral = asistenciaInteggral;
		garantia_estetica = garantiaEstetica;
		plus_key = plusKey;
		total_financiado = totalFinanciado;
		tasa_base = tasaBase;
		seguro_finan_si_no = seguroFinanSiNo;
		total_ingresos = totalIngresos;
		enganche_porcentaje = enganchePorcentaje;
		comision_apertura_porcentaje = comisionAperturaPorcentaje;
	}

	public SqlReporteRiesgosOperacion() {
		super();
	}

	public String getEnganche_porcentaje() {
		return enganche_porcentaje;
	}

	public void setEnganche_porcentaje(String enganchePorcentaje) {
		enganche_porcentaje = enganchePorcentaje;
	}

	public String getSeguro_finan_si_no() {
		return seguro_finan_si_no;
	}

	public void setSeguro_finan_si_no(String seguroFinanSiNo) {
		seguro_finan_si_no = seguroFinanSiNo;
	}

	public Double getTasa_base() {
		return tasa_base;
	}

	public void setTasa_base(Double tasaBase) {
		tasa_base = tasaBase;
	}

	public Double getTotal_financiado() {
		return total_financiado;
	}


	public void setTotal_financiado(Double totalFinanciado) {
		total_financiado = totalFinanciado;
	}


	public Long getIdPersona() {
		return idPersona;
	}

	public void setIdPersona(Long idPersona) {
		this.idPersona = idPersona;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public String getNumero_contrato() {
		return numero_contrato;
	}

	public void setNumero_contrato(String numeroContrato) {
		numero_contrato = numeroContrato;
	}

	public String getOficina() {
		return oficina;
	}

	public void setOficina(String oficina) {
		this.oficina = oficina;
	}

	public String getAsesor() {
		return asesor;
	}

	public void setAsesor(String asesor) {
		this.asesor = asesor;
	}

	public String getEstatus() {
		return estatus;
	}

	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}

	public Date getFecha_entrada() {
		return fecha_entrada;
	}

	public void setFecha_entrada(Date fechaEntrada) {
		fecha_entrada = fechaEntrada;
	}

	public Date getFecha_aprobacion() {
		return fecha_aprobacion;
	}

	public void setFecha_aprobacion(Date fechaAprobacion) {
		fecha_aprobacion = fechaAprobacion;
	}

	public Date getFecha_activacion() {
		return fecha_activacion;
	}

	public void setFecha_activacion(Date fechaActivacion) {
		fecha_activacion = fechaActivacion;
	}

	public String getPersonalidad_juridica() {
		return personalidad_juridica;
	}

	public void setPersonalidad_juridica(String personalidadJuridica) {
		personalidad_juridica = personalidadJuridica;
	}

	public String getNombre_titular() {
		return nombre_titular;
	}

	public void setNombre_titular(String nombreTitular) {
		nombre_titular = nombreTitular;
	}

	public String getRfc() {
		return rfc;
	}

	public void setRfc(String rfc) {
		this.rfc = rfc;
	}

	public String getGenero() {
		return genero;
	}

	public void setGenero(String genero) {
		this.genero = genero;
	}

	public String getEstado_civil() {
		return estado_civil;
	}

	public void setEstado_civil(String estadoCivil) {
		estado_civil = estadoCivil;
	}

	public Long getEdad() {
		return edad;
	}

	public void setEdad(Long edad) {
		this.edad = edad;
	}

	public String getTipo_identificacion() {
		return tipo_identificacion;
	}

	public void setTipo_identificacion(String tipoIdentificacion) {
		tipo_identificacion = tipoIdentificacion;
	}

	public String getTipo_calle() {
		return tipo_calle;
	}

	public void setTipo_calle(String tipoCalle) {
		tipo_calle = tipoCalle;
	}

	public String getCalle() {
		return calle;
	}

	public void setCalle(String calle) {
		this.calle = calle;
	}

	public String getNumero_ext() {
		return numero_ext;
	}

	public void setNumero_ext(String numeroExt) {
		numero_ext = numeroExt;
	}

	public String getNumero_int() {
		return numero_int;
	}

	public void setNumero_int(String numeroInt) {
		numero_int = numeroInt;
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

	public String getTipo_domicilio() {
		return tipo_domicilio;
	}

	public void setTipo_domicilio(String tipoDomicilio) {
		tipo_domicilio = tipoDomicilio;
	}

	public Long getMeses_residencia() {
		return meses_residencia;
	}

	public void setMeses_residencia(Long mesesResidencia) {
		meses_residencia = mesesResidencia;
	}

	public Long getAnios_residencia() {
		return anios_residencia;
	}

	public void setAnios_residencia(Long aniosResidencia) {
		anios_residencia = aniosResidencia;
	}

	public String getTelefono_titular() {
		return telefono_titular;
	}

	public void setTelefono_titular(String telefonoTitular) {
		telefono_titular = telefonoTitular;
	}

	public String getTelefono_titular_casa() {
		return telefono_titular_casa;
	}

	public void setTelefono_titular_casa(String telefonoTitularCasa) {
		telefono_titular_casa = telefonoTitularCasa;
	}

	public String getTelefono_titular_oficina() {
		return telefono_titular_oficina;
	}

	public void setTelefono_titular_oficina(String telefonoTitularOficina) {
		telefono_titular_oficina = telefonoTitularOficina;
	}

	public String getTelefono_titular_celular() {
		return telefono_titular_celular;
	}

	public void setTelefono_titular_celular(String telefonoTitularCelular) {
		telefono_titular_celular = telefonoTitularCelular;
	}

	public String getNumero_identificacion() {
		return numero_identificacion;
	}

	public void setNumero_identificacion(String numeroIdentificacion) {
		numero_identificacion = numeroIdentificacion;
	}

	public Date getFecha_identificacion_expirada() {
		return fecha_identificacion_expirada;
	}

	public void setFecha_identificacion_expirada(Date fechaIdentificacionExpirada) {
		fecha_identificacion_expirada = fechaIdentificacionExpirada;
	}

	public Long getPlazo() {
		return plazo;
	}

	public void setPlazo(Long plazo) {
		this.plazo = plazo;
	}

	public String getTarifa() {
		return tarifa;
	}

	public void setTarifa(String tarifa) {
		this.tarifa = tarifa;
	}

	public String getNombre_proveedor() {
		return nombre_proveedor;
	}

	public void setNombre_proveedor(String nombreProveedor) {
		nombre_proveedor = nombreProveedor;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public Long getAnio() {
		return anio;
	}

	public void setAnio(Long anio) {
		this.anio = anio;
	}

	public String getUsado() {
		return usado;
	}

	public void setUsado(String usado) {
		this.usado = usado;
	}

	public String getVendedor() {
		return vendedor;
	}

	public void setVendedor(String vendedor) {
		this.vendedor = vendedor;
	}

	public Double getValor_vehiculo() {
		return valor_vehiculo;
	}

	public void setValor_vehiculo(Double valorVehiculo) {
		valor_vehiculo = valorVehiculo;
	}

	public Double getEnganche() {
		return enganche;
	}

	public void setEnganche(Double enganche) {
		this.enganche = enganche;
	}

	public Double getMonto() {
		return monto;
	}

	public void setMonto(Double monto) {
		this.monto = monto;
	}

	public String getProveedor() {
		return proveedor;
	}

	public void setProveedor(String proveedor) {
		this.proveedor = proveedor;
	}

	public Double getMensualidad() {
		return mensualidad;
	}

	public void setMensualidad(Double mensualidad) {
		this.mensualidad = mensualidad;
	}

	public String getNumm_cuenta() {
		return numm_cuenta;
	}

	public void setNumm_cuenta(String nummCuenta) {
		numm_cuenta = nummCuenta;
	}

	public String getTitular_casa() {
		return titular_casa;
	}

	public void setTitular_casa(String titularCasa) {
		titular_casa = titularCasa;
	}

	public String getCorreo() {
		return correo;
	}

	public void setCorreo(String correo) {
		this.correo = correo;
	}

	public String getCp() {
		return cp;
	}

	public void setCp(String cp) {
		this.cp = cp;
	}

	public String getEmpleado_finan() {
		return empleado_finan;
	}

	public void setEmpleado_finan(String empleadoFinan) {
		empleado_finan = empleadoFinan;
	}

	public String getSector() {
		return sector;
	}

	public void setSector(String sector) {
		this.sector = sector;
	}

	public String getTipo_contrato() {
		return tipo_contrato;
	}

	public void setTipo_contrato(String tipoContrato) {
		tipo_contrato = tipoContrato;
	}

	public String getActividad() {
		return actividad;
	}

	public void setActividad(String actividad) {
		this.actividad = actividad;
	}

	public String getPuesto() {
		return puesto;
	}

	public void setPuesto(String puesto) {
		this.puesto = puesto;
	}

	public String getGiro() {
		return giro;
	}

	public void setGiro(String giro) {
		this.giro = giro;
	}

	public Long getMeses_laborados() {
		return meses_laborados;
	}

	public void setMeses_laborados(Long mesesLaborados) {
		meses_laborados = mesesLaborados;
	}

	public String getNombre_jefe_inmediato() {
		return nombre_jefe_inmediato;
	}

	public void setNombre_jefe_inmediato(String nombreJefeInmediato) {
		nombre_jefe_inmediato = nombreJefeInmediato;
	}

	public String getEmpresa() {
		return empresa;
	}

	public void setEmpresa(String empresa) {
		this.empresa = empresa;
	}

	public String getTipo_empleo() {
		return tipo_empleo;
	}

	public void setTipo_empleo(String tipoEmpleo) {
		tipo_empleo = tipoEmpleo;
	}

	public String getEmmail_empleo() {
		return emmail_empleo;
	}

	public void setEmmail_empleo(String emmailEmpleo) {
		emmail_empleo = emmailEmpleo;
	}

	public String getPagina_web() {
		return pagina_web;
	}

	public void setPagina_web(String paginaWeb) {
		pagina_web = paginaWeb;
	}

	public Long getAnios_laborados() {
		return anios_laborados;
	}

	public void setAnios_laborados(Long aniosLaborados) {
		anios_laborados = aniosLaborados;
	}

	public String getTipo_calle_empl() {
		return tipo_calle_empl;
	}

	public void setTipo_calle_empl(String tipoCalleEmpl) {
		tipo_calle_empl = tipoCalleEmpl;
	}

	public String getCalle_empl() {
		return calle_empl;
	}

	public void setCalle_empl(String calleEmpl) {
		calle_empl = calleEmpl;
	}

	public String getNumero_ext_empl() {
		return numero_ext_empl;
	}

	public void setNumero_ext_empl(String numeroExtEmpl) {
		numero_ext_empl = numeroExtEmpl;
	}

	public String getNumero_int_empl() {
		return numero_int_empl;
	}

	public void setNumero_int_empl(String numeroIntEmpl) {
		numero_int_empl = numeroIntEmpl;
	}

	public String getColonia_empl() {
		return colonia_empl;
	}

	public void setColonia_empl(String coloniaEmpl) {
		colonia_empl = coloniaEmpl;
	}

	public String getCiudad_empl() {
		return ciudad_empl;
	}

	public void setCiudad_empl(String ciudadEmpl) {
		ciudad_empl = ciudadEmpl;
	}

	public String getEstado_empl() {
		return estado_empl;
	}

	public void setEstado_empl(String estadoEmpl) {
		estado_empl = estadoEmpl;
	}

	public String getTipo_domicilio_empl() {
		return tipo_domicilio_empl;
	}

	public void setTipo_domicilio_empl(String tipoDomicilioEmpl) {
		tipo_domicilio_empl = tipoDomicilioEmpl;
	}

	public Long getMeses_residencia_empl() {
		return meses_residencia_empl;
	}

	public void setMeses_residencia_empl(Long mesesResidenciaEmpl) {
		meses_residencia_empl = mesesResidenciaEmpl;
	}

	public String getCp_empl() {
		return cp_empl;
	}

	public void setCp_empl(String cpEmpl) {
		cp_empl = cpEmpl;
	}

	public Double getEgreso_bien_raiz() {
		return egreso_bien_raiz;
	}

	public void setEgreso_bien_raiz(Double egresoBienRaiz) {
		egreso_bien_raiz = egresoBienRaiz;
	}

	public Double getEgreso_fijo() {
		return egreso_fijo;
	}

	public void setEgreso_fijo(Double egresoFijo) {
		egreso_fijo = egresoFijo;
	}

	public Double getIngreso_fijo() {
		return ingreso_fijo;
	}

	public void setIngreso_fijo(Double ingresoFijo) {
		ingreso_fijo = ingresoFijo;
	}

	public Double getIngreso_bien_raiz() {
		return ingreso_bien_raiz;
	}

	public void setIngreso_bien_raiz(Double ingresoBienRaiz) {
		ingreso_bien_raiz = ingresoBienRaiz;
	}

	public Double getOtro_ingreso() {
		return otro_ingreso;
	}

	public void setOtro_ingreso(Double otroIngreso) {
		otro_ingreso = otroIngreso;
	}

	public Double getPatrimonio() {
		return patrimonio;
	}

	public void setPatrimonio(Double patrimonio) {
		this.patrimonio = patrimonio;
	}

	public Double getIngreso_bruto() {
		return ingreso_bruto;
	}

	public void setIngreso_bruto(Double ingresoBruto) {
		ingreso_bruto = ingresoBruto;
	}

	public String getPatrimonio_concepto() {
		return patrimonio_concepto;
	}

	public void setPatrimonio_concepto(String patrimonioConcepto) {
		patrimonio_concepto = patrimonioConcepto;
	}

	public Double getAuto() {
		return auto;
	}

	public void setAuto(Double auto) {
		this.auto = auto;
	}

	public Double getSeguro_vida() {
		return seguro_vida;
	}

	public void setSeguro_vida(Double seguroVida) {
		seguro_vida = seguroVida;
	}

	public Double getSeguro_auto() {
		return seguro_auto;
	}

	public void setSeguro_auto(Double seguroAuto) {
		seguro_auto = seguroAuto;
	}

	public Double getComision_apertura() {
		return comision_apertura;
	}

	public void setComision_apertura(Double comisionApertura) {
		comision_apertura = comisionApertura;
	}

	public Double getLocalizador() {
		return localizador;
	}

	public void setLocalizador(Double localizador) {
		this.localizador = localizador;
	}

	public Double getGarantia_extendida() {
		return garantia_extendida;
	}

	public void setGarantia_extendida(Double garantiaExtendida) {
		garantia_extendida = garantiaExtendida;
	}
	
	public Double getAccesorios() {
		return accesorios;
	}

	public void setAccesorios(Double accesorios) {
		this.accesorios = accesorios;
	}

	public Double getOtros_gastos() {
		return otros_gastos;
	}

	public void setOtros_gastos(Double otrosGastos) {
		otros_gastos = otrosGastos;
	}

	public Double getAsistencia_integgral() {
		return asistencia_integgral;
	}

	public void setAsistencia_integgral(Double asistenciaInteggral) {
		asistencia_integgral = asistenciaInteggral;
	}

	public Double getGarantia_estetica() {
		return garantia_estetica;
	}

	public void setGarantia_estetica(Double garantiaEstetica) {
		garantia_estetica = garantiaEstetica;
	}

	public Double getPlus_key() {
		return plus_key;
	}

	public void setPlus_key(Double plusKey) {
		plus_key = plusKey;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public Double getTotal_ingresos() {
		return total_ingresos;
	}

	public void setTotal_ingresos(Double totalIngresos) {
		total_ingresos = totalIngresos;
	}

	public String getComision_apertura_porcentaje() {
		return comision_apertura_porcentaje;
	}

	public void setComision_apertura_porcentaje(String comisionAperturaPorcentaje) {
		comision_apertura_porcentaje = comisionAperturaPorcentaje;
	}
	
}
