package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlRptAnalisisCartera implements Serializable {
	
	private String oficina;
	private String asesor ;
	private String estatus;
	private Long   solicitud;
	private String fecha_captura;
	private String fecha_activacion;
	private String PERSONALIDAD_JURIDICA ;
	private String nombre_titular;
	private String rfc;
	private String genero;
	private String estado_civil;
	private Long edad;
	private String RFC_AVAL;
	private String identificacion_titular;
	private String identificacion_aval;
	private String tipo_domicilio;
	private Long arraigo_anios;
	private Long arraigo_meses;
	private String ciudad;
	private String estado;
	private Long arraigo_laboral_anios;
	private Long arraigo_laboreal_meses;
	private String puesto_titular;
	private String tipo_contrato;
	private String nombre_empresa;
	private Long arraigo_empleo_anios_aval;
	private Long arraigo_empleo_meses_aval;
	private String estado_aval;
	private String ciudad_aval;
	private Double ingreso_fijo;
	private Double ingreso_bien_raiz;
	
	
	private Double otro_ingreso;
	private Double patrimonio;
	private Double ingreso_bruto;
	
	private Double total_ingresos;
	private Double CAPACIDAD_PAGO_TITULAR;
	private String puesto_aval;
	private Double ingreso_fijo_aval;
	private Double ingreso_bien_raiz_aval;
	
	private Double otro_ingreso_aval;
	private Double patrimonio_aval;
	private Double ingreso_bruto_aval;
	
	
	private Double total_ingresos_aval;
	private Double CAPACIDAD_PAGO_AVAL;
	private Double ingresos_mancomunados;
	private String marca;
	private String modelo;
	private String usado;
	private String nombre_proveedor;
	private Double valor_vehiculo;
	private Double monto;
	private String porcentaje_enganche;
	private Double mensualidad;
	private String tarifa;
	private Double TASA_BASE;
	private Long plazo;
	private String localizador;
	private String Uso_de_la_Unidad;
	private String BC_Score_menor_612;
	private String Cap_de_Pago_menor_2_5;
	private String Ant_Empleo_menor_1_ANIO;
	private String Ant_Domicilio_menor_1_ANIO;
	private String Accesorios_menor_20;
	private String Historial_Crediticio;
	private String dictamen_titular_inicial;
	private String dictamen_aval_inicial;
	private String dictamen_titular_final;
	private String dictamen_aval_final;
	private String dictamen_operacion;
	private String numero_contrato;
	private String estatus_credito;
	private String cartera_actual;
	private String usuario;
	private String firma_facultada;
	private String nombre_funcionario;


	
	public SqlRptAnalisisCartera(String oficina, String asesor, String estatus,
			Long solicitud, String fechaCaptura, String fechaActivacion,
			String pERSONALIDADJURIDICA, String nombreTitular, String rfc,
			String genero, String estadoCivil, Long edad, String rFCAVAL,
			String identificacionTitular, String identificacionAval,
			String tipoDomicilio, Long arraigoAnios, Long arraigoMeses,
			String ciudad, String estado, Long arraigoLaboralAnios,
			Long arraigoLaborealMeses, String puestoTitular,
			String tipoContrato, String nombreEmpresa,
			Long arraigoEmpleoAniosAval, Long arraigoEmpleoMesesAval,
			String estadoAval, String ciudadAval, Double ingresoFijo,
			Double ingresoBienRaiz, Double otroIngreso, Double patrimonio,
			Double ingresoBruto, Double totalIngresos,
			Double cAPACIDADPAGOTITULAR, String puestoAval,
			Double ingresoFijoAval, Double ingresoBienRaizAval,
			Double otroIngresoAval, Double patrimonioAval,
			Double ingresoBrutoAval, Double totalIngresosAval,
			Double cAPACIDADPAGOAVAL, Double ingresosMancomunados,
			String marca, String modelo, String usado, String nombreProveedor,
			Double valorVehiculo, Double monto, String porcentajeEnganche,
			Double mensualidad, String tarifa, Double tASABASE, Long plazo,
			String localizador, String usoDeLaUnidad, String bCScoreMenor_612,
			String capDePagoMenor_2_5, String antEmpleoMenor_1ANIO,
			String antDomicilioMenor_1ANIO, String accesoriosMenor_20,
			String historialCrediticio, String dictamenTitularInicial,
			String dictamenAvalInicial, String dictamenTitularFinal,
			String dictamenAvalFinal, String dictamenOperacion,
			String numeroContrato, String estatusCredito, String carteraActual,
			String usuario, String firmaFacultada, String nombreFuncionario) {
		super();
		this.oficina = oficina;
		this.asesor = asesor;
		this.estatus = estatus;
		this.solicitud = solicitud;
		fecha_captura = fechaCaptura;
		fecha_activacion = fechaActivacion;
		PERSONALIDAD_JURIDICA = pERSONALIDADJURIDICA;
		nombre_titular = nombreTitular;
		this.rfc = rfc;
		this.genero = genero;
		estado_civil = estadoCivil;
		this.edad = edad;
		RFC_AVAL = rFCAVAL;
		identificacion_titular = identificacionTitular;
		identificacion_aval = identificacionAval;
		tipo_domicilio = tipoDomicilio;
		arraigo_anios = arraigoAnios;
		arraigo_meses = arraigoMeses;
		this.ciudad = ciudad;
		this.estado = estado;
		arraigo_laboral_anios = arraigoLaboralAnios;
		arraigo_laboreal_meses = arraigoLaborealMeses;
		puesto_titular = puestoTitular;
		tipo_contrato = tipoContrato;
		nombre_empresa = nombreEmpresa;
		arraigo_empleo_anios_aval = arraigoEmpleoAniosAval;
		arraigo_empleo_meses_aval = arraigoEmpleoMesesAval;
		estado_aval = estadoAval;
		ciudad_aval = ciudadAval;
		ingreso_fijo = ingresoFijo;
		ingreso_bien_raiz = ingresoBienRaiz;
		otro_ingreso = otroIngreso;
		this.patrimonio = patrimonio;
		ingreso_bruto = ingresoBruto;
		total_ingresos = totalIngresos;
		CAPACIDAD_PAGO_TITULAR = cAPACIDADPAGOTITULAR;
		puesto_aval = puestoAval;
		ingreso_fijo_aval = ingresoFijoAval;
		ingreso_bien_raiz_aval = ingresoBienRaizAval;
		otro_ingreso_aval = otroIngresoAval;
		patrimonio_aval = patrimonioAval;
		ingreso_bruto_aval = ingresoBrutoAval;
		total_ingresos_aval = totalIngresosAval;
		CAPACIDAD_PAGO_AVAL = cAPACIDADPAGOAVAL;
		ingresos_mancomunados = ingresosMancomunados;
		this.marca = marca;
		this.modelo = modelo;
		this.usado = usado;
		nombre_proveedor = nombreProveedor;
		valor_vehiculo = valorVehiculo;
		this.monto = monto;
		porcentaje_enganche = porcentajeEnganche;
		this.mensualidad = mensualidad;
		this.tarifa = tarifa;
		TASA_BASE = tASABASE;
		this.plazo = plazo;
		this.localizador = localizador;
		Uso_de_la_Unidad = usoDeLaUnidad;
		BC_Score_menor_612 = bCScoreMenor_612;
		Cap_de_Pago_menor_2_5 = capDePagoMenor_2_5;
		Ant_Empleo_menor_1_ANIO = antEmpleoMenor_1ANIO;
		Ant_Domicilio_menor_1_ANIO = antDomicilioMenor_1ANIO;
		Accesorios_menor_20 = accesoriosMenor_20;
		Historial_Crediticio = historialCrediticio;
		dictamen_titular_inicial = dictamenTitularInicial;
		dictamen_aval_inicial = dictamenAvalInicial;
		dictamen_titular_final = dictamenTitularFinal;
		dictamen_aval_final = dictamenAvalFinal;
		dictamen_operacion = dictamenOperacion;
		numero_contrato = numeroContrato;
		estatus_credito = estatusCredito;
		cartera_actual = carteraActual;
		this.usuario = usuario;
		firma_facultada = firmaFacultada;
		nombre_funcionario = nombreFuncionario;
	}

	public SqlRptAnalisisCartera() {
		super();
		// TODO Auto-generated constructor stub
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
	public Long getSolicitud() {
		return solicitud;
	}
	public void setSolicitud(Long solicitud) {
		this.solicitud = solicitud;
	}
	public String getFecha_captura() {
		return fecha_captura;
	}
	public void setFecha_captura(String fechaCaptura) {
		fecha_captura = fechaCaptura;
	}
	public String getFecha_activacion() {
		return fecha_activacion;
	}
	public void setFecha_activacion(String fechaActivacion) {
		fecha_activacion = fechaActivacion;
	}
	public String getPERSONALIDAD_JURIDICA() {
		return PERSONALIDAD_JURIDICA;
	}
	public void setPERSONALIDAD_JURIDICA(String pERSONALIDADJURIDICA) {
		PERSONALIDAD_JURIDICA = pERSONALIDADJURIDICA;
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
	public String getRFC_AVAL() {
		return RFC_AVAL;
	}
	public void setRFC_AVAL(String rFCAVAL) {
		RFC_AVAL = rFCAVAL;
	}
	public String getIdentificacion_titular() {
		return identificacion_titular;
	}
	public void setIdentificacion_titular(String identificacionTitular) {
		identificacion_titular = identificacionTitular;
	}
	public String getIdentificacion_aval() {
		return identificacion_aval;
	}
	public void setIdentificacion_aval(String identificacionAval) {
		identificacion_aval = identificacionAval;
	}
	public String getTipo_domicilio() {
		return tipo_domicilio;
	}
	public void setTipo_domicilio(String tipoDomicilio) {
		tipo_domicilio = tipoDomicilio;
	}
	

	public Long getArraigo_anios() {
		return arraigo_anios;
	}

	public void setArraigo_anios(Long arraigoAnios) {
		arraigo_anios = arraigoAnios;
	}

	public Long getArraigo_meses() {
		return arraigo_meses;
	}

	public void setArraigo_meses(Long arraigoMeses) {
		arraigo_meses = arraigoMeses;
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
	public Long getArraigo_laboral_anios() {
		return arraigo_laboral_anios;
	}
	public void setArraigo_laboral_anios(Long arraigoLaboralAnios) {
		arraigo_laboral_anios = arraigoLaboralAnios;
	}
	public Long getArraigo_laboreal_meses() {
		return arraigo_laboreal_meses;
	}
	public void setArraigo_laboreal_meses(Long arraigoLaborealMeses) {
		arraigo_laboreal_meses = arraigoLaborealMeses;
	}
	public String getPuesto_titular() {
		return puesto_titular;
	}
	public void setPuesto_titular(String puestoTitular) {
		puesto_titular = puestoTitular;
	}
	public String getTipo_contrato() {
		return tipo_contrato;
	}
	public void setTipo_contrato(String tipoContrato) {
		tipo_contrato = tipoContrato;
	}
	public String getNombre_empresa() {
		return nombre_empresa;
	}
	public void setNombre_empresa(String nombreEmpresa) {
		nombre_empresa = nombreEmpresa;
	}
	public Long getArraigo_empleo_anios_aval() {
		return arraigo_empleo_anios_aval;
	}
	public void setArraigo_empleo_anios_aval(Long arraigoEmpleoAniosAval) {
		arraigo_empleo_anios_aval = arraigoEmpleoAniosAval;
	}
	public Long getArraigo_empleo_meses_aval() {
		return arraigo_empleo_meses_aval;
	}
	public void setArraigo_empleo_meses_aval(Long arraigoEmpleoMesesAval) {
		arraigo_empleo_meses_aval = arraigoEmpleoMesesAval;
	}
	public String getEstado_aval() {
		return estado_aval;
	}
	public void setEstado_aval(String estadoAval) {
		estado_aval = estadoAval;
	}
	public String getCiudad_aval() {
		return ciudad_aval;
	}
	public void setCiudad_aval(String ciudadAval) {
		ciudad_aval = ciudadAval;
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
	
	public Double getTotal_ingresos() {
		return total_ingresos;
	}
	public void setTotal_ingresos(Double totalIngresos) {
		total_ingresos = totalIngresos;
	}
	public Double getCAPACIDAD_PAGO_TITULAR() {
		return CAPACIDAD_PAGO_TITULAR;
	}
	public void setCAPACIDAD_PAGO_TITULAR(Double cAPACIDADPAGOTITULAR) {
		CAPACIDAD_PAGO_TITULAR = cAPACIDADPAGOTITULAR;
	}
	public String getPuesto_aval() {
		return puesto_aval;
	}
	public void setPuesto_aval(String puestoAval) {
		puesto_aval = puestoAval;
	}
	public Double getIngreso_fijo_aval() {
		return ingreso_fijo_aval;
	}
	public void setIngreso_fijo_aval(Double ingresoFijoAval) {
		ingreso_fijo_aval = ingresoFijoAval;
	}
	public Double getIngreso_bien_raiz_aval() {
		return ingreso_bien_raiz_aval;
	}
	public void setIngreso_bien_raiz_aval(Double ingresoBienRaizAval) {
		ingreso_bien_raiz_aval = ingresoBienRaizAval;
	}

	public Double getTotal_ingresos_aval() {
		return total_ingresos_aval;
	}
	public void setTotal_ingresos_aval(Double totalIngresosAval) {
		total_ingresos_aval = totalIngresosAval;
	}
	public Double getCAPACIDAD_PAGO_AVAL() {
		return CAPACIDAD_PAGO_AVAL;
	}
	public void setCAPACIDAD_PAGO_AVAL(Double cAPACIDADPAGOAVAL) {
		CAPACIDAD_PAGO_AVAL = cAPACIDADPAGOAVAL;
	}
	public Double getIngresos_mancomunados() {
		return ingresos_mancomunados;
	}
	public void setIngresos_mancomunados(Double ingresosMancomunados) {
		ingresos_mancomunados = ingresosMancomunados;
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
	public String getUsado() {
		return usado;
	}
	public void setUsado(String usado) {
		this.usado = usado;
	}
	public String getNombre_proveedor() {
		return nombre_proveedor;
	}
	public void setNombre_proveedor(String nombreProveedor) {
		nombre_proveedor = nombreProveedor;
	}
	public Double getValor_vehiculo() {
		return valor_vehiculo;
	}
	public void setValor_vehiculo(Double valorVehiculo) {
		valor_vehiculo = valorVehiculo;
	}
	public Double getMonto() {
		return monto;
	}
	public void setMonto(Double monto) {
		this.monto = monto;
	}
	public String getPorcentaje_enganche() {
		return porcentaje_enganche;
	}
	public void setPorcentaje_enganche(String porcentajeEnganche) {
		porcentaje_enganche = porcentajeEnganche;
	}
	public Double getMensualidad() {
		return mensualidad;
	}
	public void setMensualidad(Double mensualidad) {
		this.mensualidad = mensualidad;
	}
	public String getTarifa() {
		return tarifa;
	}
	public void setTarifa(String tarifa) {
		this.tarifa = tarifa;
	}
	public Double getTASA_BASE() {
		return TASA_BASE;
	}
	public void setTASA_BASE(Double tASABASE) {
		TASA_BASE = tASABASE;
	}
	public Long getPlazo() {
		return plazo;
	}
	public void setPlazo(Long plazo) {
		this.plazo = plazo;
	}
	public String getLocalizador() {
		return localizador;
	}
	public void setLocalizador(String localizador) {
		this.localizador = localizador;
	}
	public String getUso_de_la_Unidad() {
		return Uso_de_la_Unidad;
	}
	public void setUso_de_la_Unidad(String usoDeLaUnidad) {
		Uso_de_la_Unidad = usoDeLaUnidad;
	}
	public String getBC_Score_menor_612() {
		return BC_Score_menor_612;
	}
	public void setBC_Score_menor_612(String bCScoreMenor_612) {
		BC_Score_menor_612 = bCScoreMenor_612;
	}
	public String getCap_de_Pago_menor_2_5() {
		return Cap_de_Pago_menor_2_5;
	}
	public void setCap_de_Pago_menor_2_5(String capDePagoMenor_2_5) {
		Cap_de_Pago_menor_2_5 = capDePagoMenor_2_5;
	}
	
	
	public String getAnt_Empleo_menor_1_ANIO() {
		return Ant_Empleo_menor_1_ANIO;
	}

	public void setAnt_Empleo_menor_1_ANIO(String antEmpleoMenor_1ANIO) {
		Ant_Empleo_menor_1_ANIO = antEmpleoMenor_1ANIO;
	}

	public String getAnt_Domicilio_menor_1_ANIO() {
		return Ant_Domicilio_menor_1_ANIO;
	}

	public void setAnt_Domicilio_menor_1_ANIO(String antDomicilioMenor_1ANIO) {
		Ant_Domicilio_menor_1_ANIO = antDomicilioMenor_1ANIO;
	}

	public String getAccesorios_menor_20() {
		return Accesorios_menor_20;
	}
	public void setAccesorios_menor_20(String accesoriosMenor_20) {
		Accesorios_menor_20 = accesoriosMenor_20;
	}
	public String getHistorial_Crediticio() {
		return Historial_Crediticio;
	}
	public void setHistorial_Crediticio(String historialCrediticio) {
		Historial_Crediticio = historialCrediticio;
	}
	public String getDictamen_titular_inicial() {
		return dictamen_titular_inicial;
	}
	public void setDictamen_titular_inicial(String dictamenTitularInicial) {
		dictamen_titular_inicial = dictamenTitularInicial;
	}
	public String getDictamen_aval_inicial() {
		return dictamen_aval_inicial;
	}
	public void setDictamen_aval_inicial(String dictamenAvalInicial) {
		dictamen_aval_inicial = dictamenAvalInicial;
	}
	public String getDictamen_titular_final() {
		return dictamen_titular_final;
	}
	public void setDictamen_titular_final(String dictamenTitularFinal) {
		dictamen_titular_final = dictamenTitularFinal;
	}
	public String getDictamen_aval_final() {
		return dictamen_aval_final;
	}
	public void setDictamen_aval_final(String dictamenAvalFinal) {
		dictamen_aval_final = dictamenAvalFinal;
	}
	public String getDictamen_operacion() {
		return dictamen_operacion;
	}
	public void setDictamen_operacion(String dictamenOperacion) {
		dictamen_operacion = dictamenOperacion;
	}
	public String getNumero_contrato() {
		return numero_contrato;
	}
	public void setNumero_contrato(String numeroContrato) {
		numero_contrato = numeroContrato;
	}
	public String getEstatus_credito() {
		return estatus_credito;
	}
	public void setEstatus_credito(String estatusCredito) {
		estatus_credito = estatusCredito;
	}
	public String getCartera_actual() {
		return cartera_actual;
	}
	public void setCartera_actual(String carteraActual) {
		cartera_actual = carteraActual;
	}
	public String getUsuario() {
		return usuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	public String getFirma_facultada() {
		return firma_facultada;
	}
	public void setFirma_facultada(String firmaFacultada) {
		firma_facultada = firmaFacultada;
	}
	public String getNombre_funcionario() {
		return nombre_funcionario;
	}
	public void setNombre_funcionario(String nombreFuncionario) {
		nombre_funcionario = nombreFuncionario;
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

	public Double getOtro_ingreso_aval() {
		return otro_ingreso_aval;
	}

	public void setOtro_ingreso_aval(Double otroIngresoAval) {
		otro_ingreso_aval = otroIngresoAval;
	}

	public Double getPatrimonio_aval() {
		return patrimonio_aval;
	}

	public void setPatrimonio_aval(Double patrimonioAval) {
		patrimonio_aval = patrimonioAval;
	}

	public Double getIngreso_bruto_aval() {
		return ingreso_bruto_aval;
	}

	public void setIngreso_bruto_aval(Double ingresoBrutoAval) {
		ingreso_bruto_aval = ingresoBrutoAval;
	}

	
	
	
	
	
}
