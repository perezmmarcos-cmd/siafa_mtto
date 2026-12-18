package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

public class ConsultaTotalApertura implements Serializable {

	private static final long serialVersionUID = 1L;

	private Long idProsOper;
	private String tipo_solicitante;
	private String oficina;
	private String asesor;
	private String nombre;
	private String paterno;
	private String materno;
	private String genero;
	private Date fechaNacimiento;
	private Long edad;
	private String nacionalidad;
	private String estado_nacimiento;
	private String curp;
	private String rfc;
	private String estado_civil;
	private String documento;
	private String numero_identificacion;
	private Date fecha_identificacion_expirada;
	private String num_ident_fiscal;
	private String pais_que_asigna;
	private String num_pasaporte;
	private Date fecha_vencimi_pasap;
	private String residencia_en_pais;
	private String tipo_residencia;
	private Long anios_residencia;
	private String documento_migratorio;
	private String numero_docum_migratorio;
	private Date fecha_vencimi_forma_mig;
	private String tipo_calle;
	private String calle;
	private String numero_ext;
	private String numero_int;
	private String colonia;
	private String ciudad;
	private String estado;
	private String tipo_domicilio;
	private Long meses_residencia;
	private String TITULAR_CASA;
	private String correo;
	private String tipo_calle_ante;
	private String calle_ante;
	private String numero_ext_ante;
	private String numero_int_ante;
	private String colonia_ante;
	private String ciudad_ante;
	private String estado_ante;
	private String tipo_domicilio_ante;
	private Long meses_residencia_ante;
	private String empleado_finan;
	private String sector;
	private String tipo_contrato;
	private String actividad;
	private String puesto;
	private String giro;
	private Long meses_laborados;
	private String nombre_jefe_inmediato;
	private String tipo_calle_empl;
	private String calle_empl;
	private String numero_ext_empl;
	private String numero_int_empl;
	private String colonia_empl;
	private String ciudad_empl;
	private String estado_empl;
	private String tipo_domicilio_empl;
	private Long meses_residencia_empl;
	private String empleado_finan_ante;
	private String sector_ante;
	private String tipo_contrato_ante;
	private String actividad_ante;
	private String puesto_ante;
	private String giro_ante;
	private Long meses_laborados_ante;
	private String nombre_jefe_inmediato_ante;
	private String tipo_calle_ante_emple;
	private String calle_ante_emple;
	private String numero_ext_ante_emple;
	private String numero_int_ante_emple;
	private String colonia_ante_emple;
	private String ciudad_ante_emple;
	private String estado_ante_emple;
	private String tipo_domicilio_ante_emple;
	private Long meses_residencia_ante_emple;
	private String nombre_proveedor;
	private String modelo;
	private String marca;
	private Long anio;
	private String usado;
	private String vendedor;
	private Double valor_vehiculo;
	private Double enganche;
	private Double monto;
	
	private String cp;
	private String cp_ante;
	private String cp_empl;
	private String cp_ante_emple;
	

	private String telefono_titular;
	private String telefono_titular_casa;
	private String telefono_titular_oficina;
	private String telefono_titular_celular;
	private String telefono_aval;
	private String telefono_aval_casa;
	private String telefono_aval_oficina;
	private String telefono_aval_celular;
	
	private Long plazo;
	
	private Double egreso_bien_raiz;
	private Double egreso_fijo;
	private Double ingreso_fijo;
	private Double ingreso_bien_raiz;
	private Double otro_ingreso;
	private Double patrimonio;
	private Double ingreso_bruto;
	
	private String banco;
	private String tipo_banco;
	private String cuenta_banco;
	
	private String entidad;
	
	private String p_exp_titular_si_no;
	private String cliente_politi_expuesto;
	private String p_exp_socio_si_no;
	private String razon_tercero;
	private String prop_clientes_terceros;
	private String origen_recursos;
	
	private String p_exp_aval_si_no;
	private String cargo_asocia_expuesto_aval;
	private String p_exp_socio_aval_si_no;
	
	private String pais_asignado;
	private String telefono_empleo_tit;
	private String email_empleo;
	private String efirma;
	private Date   fecha_entrada;
	private String num_control_bc;
	private Date fecha_autenticacion;
	
	private Long anios_laborados;
	private String tarifa;
	
	private String tipo_empleo;
	private String empresa;
	private String patrimonio_concepto;
	private String empresa_anterior; 
	private Long anios_residencia_extran;
	private Long idCotizacion; 
	
	private String tipo_persona;
	private String mensualidad;	
	private String num_cuenta;	
	
	private Long cve_nacionalidad; 
	private Long cve_estado_nacimi; 
	private Long cve_tipo_calle; 
	private Long cve_ciudad; 
	private Long cve_estado; 
	private Long id_tipos_domicilios; 
	private Long id_documento;
	private String pagina_web;
	private String proveedor;
	private Long tipo_documento;
	private Long puesto_pep;
	
	private String asociPolitiExpuestoAval;




	public ConsultaTotalApertura(Long idProsOper, String tipoSolicitante,
			String oficina, String asesor, String nombre, String paterno,
			String materno, String genero, Date fechaNacimiento, Long edad,
			String nacionalidad, String estadoNacimiento, String curp,
			String rfc, String estadoCivil, String documento,
			String numeroIdentificacion, Date fechaIdentificacionExpirada,
			String numIdentFiscal, String paisQueAsigna, String numPasaporte,
			Date fechaVencimiPasap, String residenciaEnPais,
			String tipoResidencia, Long aniosResidencia,
			String documentoMigratorio, String numeroDocumMigratorio,
			Date fechaVencimiFormaMig, String tipoCalle, String calle,
			String numeroExt, String numeroInt, String colonia, String ciudad,
			String estado, String tipoDomicilio, Long mesesResidencia,
			String tITULARCASA, String correo, String tipoCalleAnte,
			String calleAnte, String numeroExtAnte, String numeroIntAnte,
			String coloniaAnte, String ciudadAnte, String estadoAnte,
			String tipoDomicilioAnte, Long mesesResidenciaAnte,
			String empleadoFinan, String sector, String tipoContrato,
			String actividad, String puesto, String giro, Long mesesLaborados,
			String nombreJefeInmediato, String tipoCalleEmpl, String calleEmpl,
			String numeroExtEmpl, String numeroIntEmpl, String coloniaEmpl,
			String ciudadEmpl, String estadoEmpl, String tipoDomicilioEmpl,
			Long mesesResidenciaEmpl, String empleadoFinanAnte,
			String sectorAnte, String tipoContratoAnte, String actividadAnte,
			String puestoAnte, String giroAnte, Long mesesLaboradosAnte,
			String nombreJefeInmediatoAnte, String tipoCalleAnteEmple,
			String calleAnteEmple, String numeroExtAnteEmple,
			String numeroIntAnteEmple, String coloniaAnteEmple,
			String ciudadAnteEmple, String estadoAnteEmple,
			String tipoDomicilioAnteEmple, Long mesesResidenciaAnteEmple,
			String nombreProveedor, String modelo, String marca, Long anio,
			String usado, String vendedor, Double valorVehiculo,
			Double enganche, Double monto, String cp, String cpAnte,
			String cpEmpl, String cpAnteEmple, String telefonoTitular,
			String telefonoTitularCasa, String telefonoTitularOficina,
			String telefonoTitularCelular, String telefonoAval,
			String telefonoAvalCasa, String telefonoAvalOficina,
			String telefonoAvalCelular, Long plazo, Double egresoBienRaiz,
			Double egresoFijo, Double ingresoFijo, Double ingresoBienRaiz,
			Double otroIngreso, Double patrimonio, Double ingresoBruto,
			String banco, String tipoBanco, String cuentaBanco, String entidad,
			String pExpTitularSiNo, String clientePolitiExpuesto,
			String pExpSocioSiNo, String razonTercero,
			String propClientesTerceros, String origenRecursos,
			String pExpAvalSiNo, String cargoAsociaExpuestoAval,
			String pExpSocioAvalSiNo, String paisAsignado,
			String telefonoEmpleoTit, String emailEmpleo, String efirma,
			Date fechaEntrada, String numControlBc, Date fechaAutenticacion,
			Long aniosLaborados, String tarifa, String tipoEmpleo,
			String empresa, String patrimonioConcepto, String empresaAnterior,
			Long aniosResidenciaExtran, Long idCotizacion, String tipoPersona,
			String mensualidad, String numCuenta, Long cveNacionalidad,
			Long cveEstadoNacimi, Long cveTipoCalle, Long cveCiudad,
			Long cveEstado, Long idTiposDomicilios, Long idDocumento,
			String paginaWeb, String proveedor, Long tipoDocumento,
			Long puestoPep, String asociPolitiExpuestoAval) {
		super();
		this.idProsOper = idProsOper;
		tipo_solicitante = tipoSolicitante;
		this.oficina = oficina;
		this.asesor = asesor;
		this.nombre = nombre;
		this.paterno = paterno;
		this.materno = materno;
		this.genero = genero;
		this.fechaNacimiento = fechaNacimiento;
		this.edad = edad;
		this.nacionalidad = nacionalidad;
		estado_nacimiento = estadoNacimiento;
		this.curp = curp;
		this.rfc = rfc;
		estado_civil = estadoCivil;
		this.documento = documento;
		numero_identificacion = numeroIdentificacion;
		fecha_identificacion_expirada = fechaIdentificacionExpirada;
		num_ident_fiscal = numIdentFiscal;
		pais_que_asigna = paisQueAsigna;
		num_pasaporte = numPasaporte;
		fecha_vencimi_pasap = fechaVencimiPasap;
		residencia_en_pais = residenciaEnPais;
		tipo_residencia = tipoResidencia;
		anios_residencia = aniosResidencia;
		documento_migratorio = documentoMigratorio;
		numero_docum_migratorio = numeroDocumMigratorio;
		fecha_vencimi_forma_mig = fechaVencimiFormaMig;
		tipo_calle = tipoCalle;
		this.calle = calle;
		numero_ext = numeroExt;
		numero_int = numeroInt;
		this.colonia = colonia;
		this.ciudad = ciudad;
		this.estado = estado;
		tipo_domicilio = tipoDomicilio;
		meses_residencia = mesesResidencia;
		TITULAR_CASA = tITULARCASA;
		this.correo = correo;
		tipo_calle_ante = tipoCalleAnte;
		calle_ante = calleAnte;
		numero_ext_ante = numeroExtAnte;
		numero_int_ante = numeroIntAnte;
		colonia_ante = coloniaAnte;
		ciudad_ante = ciudadAnte;
		estado_ante = estadoAnte;
		tipo_domicilio_ante = tipoDomicilioAnte;
		meses_residencia_ante = mesesResidenciaAnte;
		empleado_finan = empleadoFinan;
		this.sector = sector;
		tipo_contrato = tipoContrato;
		this.actividad = actividad;
		this.puesto = puesto;
		this.giro = giro;
		meses_laborados = mesesLaborados;
		nombre_jefe_inmediato = nombreJefeInmediato;
		tipo_calle_empl = tipoCalleEmpl;
		calle_empl = calleEmpl;
		numero_ext_empl = numeroExtEmpl;
		numero_int_empl = numeroIntEmpl;
		colonia_empl = coloniaEmpl;
		ciudad_empl = ciudadEmpl;
		estado_empl = estadoEmpl;
		tipo_domicilio_empl = tipoDomicilioEmpl;
		meses_residencia_empl = mesesResidenciaEmpl;
		empleado_finan_ante = empleadoFinanAnte;
		sector_ante = sectorAnte;
		tipo_contrato_ante = tipoContratoAnte;
		actividad_ante = actividadAnte;
		puesto_ante = puestoAnte;
		giro_ante = giroAnte;
		meses_laborados_ante = mesesLaboradosAnte;
		nombre_jefe_inmediato_ante = nombreJefeInmediatoAnte;
		tipo_calle_ante_emple = tipoCalleAnteEmple;
		calle_ante_emple = calleAnteEmple;
		numero_ext_ante_emple = numeroExtAnteEmple;
		numero_int_ante_emple = numeroIntAnteEmple;
		colonia_ante_emple = coloniaAnteEmple;
		ciudad_ante_emple = ciudadAnteEmple;
		estado_ante_emple = estadoAnteEmple;
		tipo_domicilio_ante_emple = tipoDomicilioAnteEmple;
		meses_residencia_ante_emple = mesesResidenciaAnteEmple;
		nombre_proveedor = nombreProveedor;
		this.modelo = modelo;
		this.marca = marca;
		this.anio = anio;
		this.usado = usado;
		this.vendedor = vendedor;
		valor_vehiculo = valorVehiculo;
		this.enganche = enganche;
		this.monto = monto;
		this.cp = cp;
		cp_ante = cpAnte;
		cp_empl = cpEmpl;
		cp_ante_emple = cpAnteEmple;
		telefono_titular = telefonoTitular;
		telefono_titular_casa = telefonoTitularCasa;
		telefono_titular_oficina = telefonoTitularOficina;
		telefono_titular_celular = telefonoTitularCelular;
		telefono_aval = telefonoAval;
		telefono_aval_casa = telefonoAvalCasa;
		telefono_aval_oficina = telefonoAvalOficina;
		telefono_aval_celular = telefonoAvalCelular;
		this.plazo = plazo;
		egreso_bien_raiz = egresoBienRaiz;
		egreso_fijo = egresoFijo;
		ingreso_fijo = ingresoFijo;
		ingreso_bien_raiz = ingresoBienRaiz;
		otro_ingreso = otroIngreso;
		this.patrimonio = patrimonio;
		ingreso_bruto = ingresoBruto;
		this.banco = banco;
		tipo_banco = tipoBanco;
		cuenta_banco = cuentaBanco;
		this.entidad = entidad;
		p_exp_titular_si_no = pExpTitularSiNo;
		cliente_politi_expuesto = clientePolitiExpuesto;
		p_exp_socio_si_no = pExpSocioSiNo;
		razon_tercero = razonTercero;
		prop_clientes_terceros = propClientesTerceros;
		origen_recursos = origenRecursos;
		p_exp_aval_si_no = pExpAvalSiNo;
		cargo_asocia_expuesto_aval = cargoAsociaExpuestoAval;
		p_exp_socio_aval_si_no = pExpSocioAvalSiNo;
		pais_asignado = paisAsignado;
		telefono_empleo_tit = telefonoEmpleoTit;
		email_empleo = emailEmpleo;
		this.efirma = efirma;
		fecha_entrada = fechaEntrada;
		num_control_bc = numControlBc;
		fecha_autenticacion = fechaAutenticacion;
		anios_laborados = aniosLaborados;
		this.tarifa = tarifa;
		tipo_empleo = tipoEmpleo;
		this.empresa = empresa;
		patrimonio_concepto = patrimonioConcepto;
		empresa_anterior = empresaAnterior;
		anios_residencia_extran = aniosResidenciaExtran;
		this.idCotizacion = idCotizacion;
		tipo_persona = tipoPersona;
		this.mensualidad = mensualidad;
		num_cuenta = numCuenta;
		cve_nacionalidad = cveNacionalidad;
		cve_estado_nacimi = cveEstadoNacimi;
		cve_tipo_calle = cveTipoCalle;
		cve_ciudad = cveCiudad;
		cve_estado = cveEstado;
		id_tipos_domicilios = idTiposDomicilios;
		id_documento = idDocumento;
		pagina_web = paginaWeb;
		this.proveedor = proveedor;
		tipo_documento = tipoDocumento;
		puesto_pep = puestoPep;
		this.asociPolitiExpuestoAval = asociPolitiExpuestoAval;
	}

	public String getAsociPolitiExpuestoAval() {
		return asociPolitiExpuestoAval;
	}

	public void setAsociPolitiExpuestoAval(String asociPolitiExpuestoAval) {
		this.asociPolitiExpuestoAval = asociPolitiExpuestoAval;
	}

	public String getEntidad() {
		return entidad;
	}

	public void setEntidad(String entidad) {
		this.entidad = entidad;
	}

	public Long getTipo_documento() {
		return tipo_documento;
	}

	public void setTipo_documento(Long tipoDocumento) {
		tipo_documento = tipoDocumento;
	}

	public String getProveedor() {
		return proveedor;
	}

	public void setProveedor(String proveedor) {
		this.proveedor = proveedor;
	}

	public String getPagina_web() {
		return pagina_web;
	}

	public void setPagina_web(String paginaWeb) {
		pagina_web = paginaWeb;
	}

	public Long getId_documento() {
		return id_documento;
	}

	public void setId_documento(Long idDocumento) {
		id_documento = idDocumento;
	}

	public Long getCve_nacionalidad() {
		return cve_nacionalidad;
	}

	public void setCve_nacionalidad(Long cveNacionalidad) {
		cve_nacionalidad = cveNacionalidad;
	}

	public Long getCve_estado_nacimi() {
		return cve_estado_nacimi;
	}

	public void setCve_estado_nacimi(Long cveEstadoNacimi) {
		cve_estado_nacimi = cveEstadoNacimi;
	}

	public Long getCve_tipo_calle() {
		return cve_tipo_calle;
	}

	public void setCve_tipo_calle(Long cveTipoCalle) {
		cve_tipo_calle = cveTipoCalle;
	}

	public Long getCve_ciudad() {
		return cve_ciudad;
	}

	public void setCve_ciudad(Long cveCiudad) {
		cve_ciudad = cveCiudad;
	}

	public Long getCve_estado() {
		return cve_estado;
	}

	public void setCve_estado(Long cveEstado) {
		cve_estado = cveEstado;
	}

	public Long getId_tipos_domicilios() {
		return id_tipos_domicilios;
	}

	public void setId_tipos_domicilios(Long idTiposDomicilios) {
		id_tipos_domicilios = idTiposDomicilios;
	}

	public void setTipo_persona(String tipoPersona) {
		tipo_persona = tipoPersona;
	}

	public String getMensualidad() {
		return mensualidad;
	}

	public void setMensualidad(String mensualidad) {
		this.mensualidad = mensualidad;
	}

	public String getNum_cuenta() {
		return num_cuenta;
	}

	public void setNum_cuenta(String numCuenta) {
		num_cuenta = numCuenta;
	}
	
	public String getTipo_persona() {
		return tipo_persona;
	}

	public Long getIdCotizacion() {
		return idCotizacion;
	}

	public void setIdCotizacion(Long idCotizacion) {
		this.idCotizacion = idCotizacion;
	}

	public Long getAnios_residencia_extran() {
		return anios_residencia_extran;
	}

	public void setAnios_residencia_extran(Long aniosResidenciaExtran) {
		anios_residencia_extran = aniosResidenciaExtran;
	}

	public String getEmpresa_anterior() {
		return empresa_anterior;
	}

	public void setEmpresa_anterior(String empresaAnterior) {
		empresa_anterior = empresaAnterior;
	}

	public String getPatrimonio_concepto() {
		return patrimonio_concepto;
	}

	public void setPatrimonio_concepto(String patrimonioConcepto) {
		patrimonio_concepto = patrimonioConcepto;
	}

	public String getTipo_empleo() {
		return tipo_empleo;
	}

	public void setTipo_empleo(String tipoEmpleo) {
		tipo_empleo = tipoEmpleo;
	}

	public String getEmpresa() {
		return empresa;
	}

	public void setEmpresa(String empresa) {
		this.empresa = empresa;
	}

	public String getTarifa() {
		return tarifa;
	}

	public void setTarifa(String tarifa) {
		this.tarifa = tarifa;
	}

	public Long getAnios_laborados() {
		return anios_laborados;
	}

	public void setAnios_laborados(Long aniosLaborados) {
		anios_laborados = aniosLaborados;
	}

	public String getNum_control_bc() {
		return num_control_bc;
	}

	public void setNum_control_bc(String numControlBc) {
		num_control_bc = numControlBc;
	}

	public Date getFecha_autenticacion() {
		return fecha_autenticacion;
	}

	public void setFecha_autenticacion(Date fechaAutenticacion) {
		fecha_autenticacion = fechaAutenticacion;
	}

	public Date getFecha_entrada() {
		return fecha_entrada;
	}

	public void setFecha_entrada(Date fechaEntrada) {
		fecha_entrada = fechaEntrada;
	}

	public String getEfirma() {
		return efirma;
	}

	public void setEfirma(String efirma) {
		this.efirma = efirma;
	}

	public String getEmail_empleo() {
		return email_empleo;
	}

	public void setEmail_empleo(String emailEmpleo) {
		email_empleo = emailEmpleo;
	}

	public String getTelefono_empleo_tit() {
		return telefono_empleo_tit;
	}

	public void setTelefono_empleo_tit(String telefonoEmpleoTit) {
		telefono_empleo_tit = telefonoEmpleoTit;
	}

	public String getPais_asignado() {
		return pais_asignado;
	}

	public void setPais_asignado(String paisAsignado) {
		pais_asignado = paisAsignado;
	}









	public String getP_exp_aval_si_no() {
		return p_exp_aval_si_no;
	}









	public void setP_exp_aval_si_no(String pExpAvalSiNo) {
		p_exp_aval_si_no = pExpAvalSiNo;
	}









	public String getCargo_asocia_expuesto_aval() {
		return cargo_asocia_expuesto_aval;
	}









	public void setCargo_asocia_expuesto_aval(String cargoAsociaExpuestoAval) {
		cargo_asocia_expuesto_aval = cargoAsociaExpuestoAval;
	}









	public String getP_exp_socio_aval_si_no() {
		return p_exp_socio_aval_si_no;
	}









	public void setP_exp_socio_aval_si_no(String pExpSocioAvalSiNo) {
		p_exp_socio_aval_si_no = pExpSocioAvalSiNo;
	}









	public ConsultaTotalApertura() {
	}
	








	public String getP_exp_titular_si_no() {
		return p_exp_titular_si_no;
	}









	public void setP_exp_titular_si_no(String pExpTitularSiNo) {
		p_exp_titular_si_no = pExpTitularSiNo;
	}









	public String getCliente_politi_expuesto() {
		return cliente_politi_expuesto;
	}









	public void setCliente_politi_expuesto(String clientePolitiExpuesto) {
		cliente_politi_expuesto = clientePolitiExpuesto;
	}









	public String getP_exp_socio_si_no() {
		return p_exp_socio_si_no;
	}









	public void setP_exp_socio_si_no(String pExpSocioSiNo) {
		p_exp_socio_si_no = pExpSocioSiNo;
	}









	public String getRazon_tercero() {
		return razon_tercero;
	}









	public void setRazon_tercero(String razonTercero) {
		razon_tercero = razonTercero;
	}









	public String getProp_clientes_terceros() {
		return prop_clientes_terceros;
	}









	public void setProp_clientes_terceros(String propClientesTerceros) {
		prop_clientes_terceros = propClientesTerceros;
	}









	public String getOrigen_recursos() {
		return origen_recursos;
	}









	public void setOrigen_recursos(String origenRecursos) {
		origen_recursos = origenRecursos;
	}









	public String getBanco() {
		return banco;
	}





	public void setBanco(String banco) {
		this.banco = banco;
	}





	public String getTipo_banco() {
		return tipo_banco;
	}





	public void setTipo_banco(String tipoBanco) {
		tipo_banco = tipoBanco;
	}





	public String getCuenta_banco() {
		return cuenta_banco;
	}





	public void setCuenta_banco(String cuentaBanco) {
		cuenta_banco = cuentaBanco;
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

	public String getNumero_ext_ante() {
		return numero_ext_ante;
	}

	public void setNumero_ext_ante(String numeroExtAnte) {
		numero_ext_ante = numeroExtAnte;
	}

	public String getNumero_int_ante() {
		return numero_int_ante;
	}

	public void setNumero_int_ante(String numeroIntAnte) {
		numero_int_ante = numeroIntAnte;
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








	public String getNumero_ext_ante_emple() {
		return numero_ext_ante_emple;
	}








	public void setNumero_ext_ante_emple(String numeroExtAnteEmple) {
		numero_ext_ante_emple = numeroExtAnteEmple;
	}








	public String getNumero_int_ante_emple() {
		return numero_int_ante_emple;
	}








	public void setNumero_int_ante_emple(String numeroIntAnteEmple) {
		numero_int_ante_emple = numeroIntAnteEmple;
	}






	public Double getValor_vehiculo() {
		return valor_vehiculo;
	}

	public void setValor_vehiculo(Double valorVehiculo) {
		valor_vehiculo = valorVehiculo;
	}


	public Date getFechaNacimiento() {
		return fechaNacimiento;
	}

	public void setFechaNacimiento(Date fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}

	public Long getPlazo() {
		return plazo;
	}
	public void setPlazo(Long plazo) {
		this.plazo = plazo;
	}
	public String getTipo_solicitante() {
		return tipo_solicitante;
	}
	public void setTipo_solicitante(String tipoSolicitante) {
		tipo_solicitante = tipoSolicitante;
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
	public String getTelefono_aval() {
		return telefono_aval;
	}
	public void setTelefono_aval(String telefonoAval) {
		telefono_aval = telefonoAval;
	}
	public String getTelefono_aval_casa() {
		return telefono_aval_casa;
	}
	public void setTelefono_aval_casa(String telefonoAvalCasa) {
		telefono_aval_casa = telefonoAvalCasa;
	}
	public String getTelefono_aval_oficina() {
		return telefono_aval_oficina;
	}
	public void setTelefono_aval_oficina(String telefonoAvalOficina) {
		telefono_aval_oficina = telefonoAvalOficina;
	}
	public String getTelefono_aval_celular() {
		return telefono_aval_celular;
	}
	public void setTelefono_aval_celular(String telefonoAvalCelular) {
		telefono_aval_celular = telefonoAvalCelular;
	}
	public String getCp() {
		return cp;
	}
	public void setCp(String cp) {
		this.cp = cp;
	}
	public String getCp_ante() {
		return cp_ante;
	}
	public void setCp_ante(String cpAnte) {
		cp_ante = cpAnte;
	}
	public String getCp_empl() {
		return cp_empl;
	}
	public void setCp_empl(String cpEmpl) {
		cp_empl = cpEmpl;
	}
	public String getCp_ante_emple() {
		return cp_ante_emple;
	}
	public void setCp_ante_emple(String cpAnteEmple) {
		cp_ante_emple = cpAnteEmple;
	}
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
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
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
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
	public String getGenero() {
		return genero;
	}
	public void setGenero(String genero) {
		this.genero = genero;
	}
	public Long getEdad() {
		return edad;
	}
	public void setEdad(Long edad) {
		this.edad = edad;
	}
	public String getNacionalidad() {
		return nacionalidad;
	}
	public void setNacionalidad(String nacionalidad) {
		this.nacionalidad = nacionalidad;
	}
	public String getEstado_nacimiento() {
		return estado_nacimiento;
	}
	public void setEstado_nacimiento(String estadoNacimiento) {
		estado_nacimiento = estadoNacimiento;
	}
	public String getCurp() {
		return curp;
	}
	public void setCurp(String curp) {
		this.curp = curp;
	}
	public String getRfc() {
		return rfc;
	}
	public void setRfc(String rfc) {
		this.rfc = rfc;
	}
	public String getEstado_civil() {
		return estado_civil;
	}
	public void setEstado_civil(String estadoCivil) {
		estado_civil = estadoCivil;
	}
	public String getDocumento() {
		return documento;
	}
	public void setDocumento(String documento) {
		this.documento = documento;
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
	public String getNum_ident_fiscal() {
		return num_ident_fiscal;
	}
	public void setNum_ident_fiscal(String numIdentFiscal) {
		num_ident_fiscal = numIdentFiscal;
	}
	public String getPais_que_asigna() {
		return pais_que_asigna;
	}
	public void setPais_que_asigna(String paisQueAsigna) {
		pais_que_asigna = paisQueAsigna;
	}
	public String getNum_pasaporte() {
		return num_pasaporte;
	}
	public void setNum_pasaporte(String numPasaporte) {
		num_pasaporte = numPasaporte;
	}
	public Date getFecha_vencimi_pasap() {
		return fecha_vencimi_pasap;
	}
	public void setFecha_vencimi_pasap(Date fechaVencimiPasap) {
		fecha_vencimi_pasap = fechaVencimiPasap;
	}
	public String getResidencia_en_pais() {
		return residencia_en_pais;
	}
	public void setResidencia_en_pais(String residenciaEnPais) {
		residencia_en_pais = residenciaEnPais;
	}
	public String getTipo_residencia() {
		return tipo_residencia;
	}
	public void setTipo_residencia(String tipoResidencia) {
		tipo_residencia = tipoResidencia;
	}
	public Long getAnios_residencia() {
		return anios_residencia;
	}
	public void setAnios_residencia(Long aniosResidencia) {
		anios_residencia = aniosResidencia;
	}
	public String getDocumento_migratorio() {
		return documento_migratorio;
	}
	public void setDocumento_migratorio(String documentoMigratorio) {
		documento_migratorio = documentoMigratorio;
	}
	public String getNumero_docum_migratorio() {
		return numero_docum_migratorio;
	}
	public void setNumero_docum_migratorio(String numeroDocumMigratorio) {
		numero_docum_migratorio = numeroDocumMigratorio;
	}
	public Date getFecha_vencimi_forma_mig() {
		return fecha_vencimi_forma_mig;
	}
	public void setFecha_vencimi_forma_mig(Date fechaVencimiFormaMig) {
		fecha_vencimi_forma_mig = fechaVencimiFormaMig;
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
	public String getTITULAR_CASA() {
		return TITULAR_CASA;
	}
	public void setTITULAR_CASA(String tITULARCASA) {
		TITULAR_CASA = tITULARCASA;
	}
	public String getCorreo() {
		return correo;
	}
	public void setCorreo(String correo) {
		this.correo = correo;
	}
	public String getTipo_calle_ante() {
		return tipo_calle_ante;
	}
	public void setTipo_calle_ante(String tipoCalleAnte) {
		tipo_calle_ante = tipoCalleAnte;
	}
	public String getCalle_ante() {
		return calle_ante;
	}
	public void setCalle_ante(String calleAnte) {
		calle_ante = calleAnte;
	}

	public String getColonia_ante() {
		return colonia_ante;
	}
	public void setColonia_ante(String coloniaAnte) {
		colonia_ante = coloniaAnte;
	}
	public String getCiudad_ante() {
		return ciudad_ante;
	}
	public void setCiudad_ante(String ciudadAnte) {
		ciudad_ante = ciudadAnte;
	}
	public String getEstado_ante() {
		return estado_ante;
	}
	public void setEstado_ante(String estadoAnte) {
		estado_ante = estadoAnte;
	}
	public String getTipo_domicilio_ante() {
		return tipo_domicilio_ante;
	}
	public void setTipo_domicilio_ante(String tipoDomicilioAnte) {
		tipo_domicilio_ante = tipoDomicilioAnte;
	}
	public Long getMeses_residencia_ante() {
		return meses_residencia_ante;
	}
	public void setMeses_residencia_ante(Long mesesResidenciaAnte) {
		meses_residencia_ante = mesesResidenciaAnte;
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
	public String getEmpleado_finan_ante() {
		return empleado_finan_ante;
	}
	public void setEmpleado_finan_ante(String empleadoFinanAnte) {
		empleado_finan_ante = empleadoFinanAnte;
	}
	public String getSector_ante() {
		return sector_ante;
	}
	public void setSector_ante(String sectorAnte) {
		sector_ante = sectorAnte;
	}
	public String getTipo_contrato_ante() {
		return tipo_contrato_ante;
	}
	public void setTipo_contrato_ante(String tipoContratoAnte) {
		tipo_contrato_ante = tipoContratoAnte;
	}
	public String getActividad_ante() {
		return actividad_ante;
	}
	public void setActividad_ante(String actividadAnte) {
		actividad_ante = actividadAnte;
	}
	public String getPuesto_ante() {
		return puesto_ante;
	}
	public void setPuesto_ante(String puestoAnte) {
		puesto_ante = puestoAnte;
	}
	public String getGiro_ante() {
		return giro_ante;
	}
	public void setGiro_ante(String giroAnte) {
		giro_ante = giroAnte;
	}
	public Long getMeses_laborados_ante() {
		return meses_laborados_ante;
	}
	public void setMeses_laborados_ante(Long mesesLaboradosAnte) {
		meses_laborados_ante = mesesLaboradosAnte;
	}
	public String getNombre_jefe_inmediato_ante() {
		return nombre_jefe_inmediato_ante;
	}
	public void setNombre_jefe_inmediato_ante(String nombreJefeInmediatoAnte) {
		nombre_jefe_inmediato_ante = nombreJefeInmediatoAnte;
	}
	public String getTipo_calle_ante_emple() {
		return tipo_calle_ante_emple;
	}
	public void setTipo_calle_ante_emple(String tipoCalleAnteEmple) {
		tipo_calle_ante_emple = tipoCalleAnteEmple;
	}
	public String getCalle_ante_emple() {
		return calle_ante_emple;
	}
	public void setCalle_ante_emple(String calleAnteEmple) {
		calle_ante_emple = calleAnteEmple;
	}
	public String getColonia_ante_emple() {
		return colonia_ante_emple;
	}
	public void setColonia_ante_emple(String coloniaAnteEmple) {
		colonia_ante_emple = coloniaAnteEmple;
	}
	public String getCiudad_ante_emple() {
		return ciudad_ante_emple;
	}
	public void setCiudad_ante_emple(String ciudadAnteEmple) {
		ciudad_ante_emple = ciudadAnteEmple;
	}
	public String getEstado_ante_emple() {
		return estado_ante_emple;
	}
	public void setEstado_ante_emple(String estadoAnteEmple) {
		estado_ante_emple = estadoAnteEmple;
	}
	public String getTipo_domicilio_ante_emple() {
		return tipo_domicilio_ante_emple;
	}
	public void setTipo_domicilio_ante_emple(String tipoDomicilioAnteEmple) {
		tipo_domicilio_ante_emple = tipoDomicilioAnteEmple;
	}
	public Long getMeses_residencia_ante_emple() {
		return meses_residencia_ante_emple;
	}
	public void setMeses_residencia_ante_emple(Long mesesResidenciaAnteEmple) {
		meses_residencia_ante_emple = mesesResidenciaAnteEmple;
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

	public Long getPuesto_pep() {
		return puesto_pep;
	}

	public void setPuesto_pep(Long puestoPep) {
		puesto_pep = puestoPep;
	}

	public Long getAnio() {
		return anio;
	}



	public void setAnio(Long anio) {
		this.anio = anio;
	}

	
	
	

	
	

	
}
