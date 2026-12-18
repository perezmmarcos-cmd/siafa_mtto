package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

@SuppressWarnings("serial")
public class ReporteEvaluacionCiScore implements Serializable {

	private Long solicitud;
	private String titular;
	private String oficina;
	private String asesorFmm;
	private String fechaAsignacion;
	private Double importeFinanciado;
	private String estatus;
	
	private String fechaCaptura;
	private String prescriptor;
	private String dictamen;
	private String marca;
	private String anio;
	
	private String modelo;
	private String tipoVehiculo;
	private String uso;
	private String tasa;
	private String nombre;
	private String tipoPlan;
	private String pr;
	private String vendedor;
	private String sucursalCi;
	private String regionalCi;
	
	private String tipo_empleo;
	private String tipo_empleo_puntos;
	private String arraigo_laboral;
	private String arraigo_laboral_puntos;
	private String enganche;
	private String enganche_puntos;
	private String capacidad_pago;
	private String capacidad_pago_puntos;
	private String bc_score;
	private String bc_score_puntos;
	private String estado_domicilio;
	private String estado_domicilio_puntos;
	private String dictamen_CiScore_Titular;
	private String puntos_score;
	private String credito_arraigo_vivienda;
	private String credito_arraigo_vivienda_puntos;
	private String credito_arraigo_empleo;
	private String credito_arraigo_empleo_puntos;
	private String credito_edad;
	private String credito_edad_puntos;
	private String credito_comportamiento_bc;
	private String credito_comportamiento_bc_puntos;
	
	
	private String scoring_Variables_Credito_Titular;
	private String dictamen_semaforo_titular;
	private String aval_credito_capacidad_pago;
	private String aval_credito_capacidad_pago_puntos;
	private String aval_credito_arraigo_vivienda;
	private String aval_credito_arraigo_vivienda_puntos;
	private String aval_credito_arraigo_empleo;
	private String aval_credito_arraigo_empleo_puntos;
	private String aval_credito_edad;
	private String aval_credito_edad_puntos;
	private String aval_credito_comportamiento_bc;
	private String aval_credito_comportamiento_bc_puntos;
	private String scoring_Variables_Credito_Aval;

	private String proveedor;
	
	private String malHistorialDeCredito;
	private String documentacionIncongruente;
	private String estudioNegativo;
	private String verificacionDeDatos;
	private String sinCapacidad;
	private String usoDeVehiculo;
	private String arraigoMenor;
	private String fueraDePoliticas;
	private String altoRiesgoExceso;
	private String altoRiesgoAltoporcentaje;
	private String altoRiesgoDiferentesDomicilios;
	private String altoRiesgoMultiplesCuentas;
	private String repetitivo;
	private String buenPerfil;
	
	public ReporteEvaluacionCiScore() {
		super();
	}

	public ReporteEvaluacionCiScore(Long solicitud,
			String titular, String oficina, String asesorFmm,
			String fechaAsignacion, Double importeFinanciado, String estatus) {
		super();
		this.solicitud = solicitud;
		this.titular = titular;
		this.oficina = oficina;
		this.asesorFmm = asesorFmm;
		this.fechaAsignacion = fechaAsignacion;
		this.importeFinanciado = importeFinanciado;
		this.estatus = estatus;
	}
	
	

	public String getProveedor() {
		return proveedor;
	}

	public void setProveedor(String proveedor) {
		this.proveedor = proveedor;
	}

	public String getTipo_empleo() {
		return tipo_empleo;
	}

	public void setTipo_empleo(String tipoEmpleo) {
		tipo_empleo = tipoEmpleo;
	}

	public String getTipo_empleo_puntos() {
		return tipo_empleo_puntos;
	}

	public void setTipo_empleo_puntos(String tipoEmpleoPuntos) {
		tipo_empleo_puntos = tipoEmpleoPuntos;
	}

	public String getArraigo_laboral() {
		return arraigo_laboral;
	}

	public void setArraigo_laboral(String arraigoLaboral) {
		arraigo_laboral = arraigoLaboral;
	}

	public String getArraigo_laboral_puntos() {
		return arraigo_laboral_puntos;
	}

	public void setArraigo_laboral_puntos(String arraigoLaboralPuntos) {
		arraigo_laboral_puntos = arraigoLaboralPuntos;
	}

	public String getEnganche() {
		return enganche;
	}

	public void setEnganche(String enganche) {
		this.enganche = enganche;
	}

	public String getEnganche_puntos() {
		return enganche_puntos;
	}

	public void setEnganche_puntos(String enganchePuntos) {
		enganche_puntos = enganchePuntos;
	}

	public String getCapacidad_pago() {
		return capacidad_pago;
	}

	public void setCapacidad_pago(String capacidadPago) {
		capacidad_pago = capacidadPago;
	}

	public String getCapacidad_pago_puntos() {
		return capacidad_pago_puntos;
	}

	public void setCapacidad_pago_puntos(String capacidadPagoPuntos) {
		capacidad_pago_puntos = capacidadPagoPuntos;
	}

	public String getBc_score() {
		return bc_score;
	}

	public void setBc_score(String bcScore) {
		bc_score = bcScore;
	}

	public String getBc_score_puntos() {
		return bc_score_puntos;
	}

	public void setBc_score_puntos(String bcScorePuntos) {
		bc_score_puntos = bcScorePuntos;
	}

	public String getEstado_domicilio() {
		return estado_domicilio;
	}

	public void setEstado_domicilio(String estadoDomicilio) {
		estado_domicilio = estadoDomicilio;
	}

	public String getEstado_domicilio_puntos() {
		return estado_domicilio_puntos;
	}

	public void setEstado_domicilio_puntos(String estadoDomicilioPuntos) {
		estado_domicilio_puntos = estadoDomicilioPuntos;
	}

	public String getDictamen_CiScore_Titular() {
		return dictamen_CiScore_Titular;
	}

	public void setDictamen_CiScore_Titular(String dictamenCiScoreTitular) {
		dictamen_CiScore_Titular = dictamenCiScoreTitular;
	}

	public String getPuntos_score() {
		return puntos_score;
	}

	public void setPuntos_score(String puntosScore) {
		puntos_score = puntosScore;
	}

	public String getCredito_arraigo_vivienda() {
		return credito_arraigo_vivienda;
	}

	public void setCredito_arraigo_vivienda(String creditoArraigoVivienda) {
		credito_arraigo_vivienda = creditoArraigoVivienda;
	}

	public String getCredito_arraigo_vivienda_puntos() {
		return credito_arraigo_vivienda_puntos;
	}

	public void setCredito_arraigo_vivienda_puntos(
			String creditoArraigoViviendaPuntos) {
		credito_arraigo_vivienda_puntos = creditoArraigoViviendaPuntos;
	}

	public String getCredito_arraigo_empleo() {
		return credito_arraigo_empleo;
	}

	public void setCredito_arraigo_empleo(String creditoArraigoEmpleo) {
		credito_arraigo_empleo = creditoArraigoEmpleo;
	}

	public String getCredito_arraigo_empleo_puntos() {
		return credito_arraigo_empleo_puntos;
	}

	public void setCredito_arraigo_empleo_puntos(String creditoArraigoEmpleoPuntos) {
		credito_arraigo_empleo_puntos = creditoArraigoEmpleoPuntos;
	}

	public String getCredito_edad() {
		return credito_edad;
	}

	public void setCredito_edad(String creditoEdad) {
		credito_edad = creditoEdad;
	}

	public String getCredito_edad_puntos() {
		return credito_edad_puntos;
	}

	public void setCredito_edad_puntos(String creditoEdadPuntos) {
		credito_edad_puntos = creditoEdadPuntos;
	}

	public String getCredito_comportamiento_bc() {
		return credito_comportamiento_bc;
	}

	public void setCredito_comportamiento_bc(String creditoComportamientoBc) {
		credito_comportamiento_bc = creditoComportamientoBc;
	}

	public String getCredito_comportamiento_bc_puntos() {
		return credito_comportamiento_bc_puntos;
	}

	public void setCredito_comportamiento_bc_puntos(
			String creditoComportamientoBcPuntos) {
		credito_comportamiento_bc_puntos = creditoComportamientoBcPuntos;
	}

	public String getScoring_Variables_Credito_Titular() {
		return scoring_Variables_Credito_Titular;
	}

	public void setScoring_Variables_Credito_Titular(
			String scoringVariablesCreditoTitular) {
		scoring_Variables_Credito_Titular = scoringVariablesCreditoTitular;
	}

	public String getDictamen_semaforo_titular() {
		return dictamen_semaforo_titular;
	}

	public void setDictamen_semaforo_titular(String dictamenSemaforoTitular) {
		dictamen_semaforo_titular = dictamenSemaforoTitular;
	}

	public String getAval_credito_capacidad_pago() {
		return aval_credito_capacidad_pago;
	}

	public void setAval_credito_capacidad_pago(String avalCreditoCapacidadPago) {
		aval_credito_capacidad_pago = avalCreditoCapacidadPago;
	}

	public String getAval_credito_capacidad_pago_puntos() {
		return aval_credito_capacidad_pago_puntos;
	}

	public void setAval_credito_capacidad_pago_puntos(
			String avalCreditoCapacidadPagoPuntos) {
		aval_credito_capacidad_pago_puntos = avalCreditoCapacidadPagoPuntos;
	}

	public String getAval_credito_arraigo_vivienda() {
		return aval_credito_arraigo_vivienda;
	}

	public void setAval_credito_arraigo_vivienda(String avalCreditoArraigoVivienda) {
		aval_credito_arraigo_vivienda = avalCreditoArraigoVivienda;
	}

	public String getAval_credito_arraigo_vivienda_puntos() {
		return aval_credito_arraigo_vivienda_puntos;
	}

	public void setAval_credito_arraigo_vivienda_puntos(
			String avalCreditoArraigoViviendaPuntos) {
		aval_credito_arraigo_vivienda_puntos = avalCreditoArraigoViviendaPuntos;
	}

	public String getAval_credito_arraigo_empleo() {
		return aval_credito_arraigo_empleo;
	}

	public void setAval_credito_arraigo_empleo(String avalCreditoArraigoEmpleo) {
		aval_credito_arraigo_empleo = avalCreditoArraigoEmpleo;
	}

	public String getAval_credito_arraigo_empleo_puntos() {
		return aval_credito_arraigo_empleo_puntos;
	}

	public void setAval_credito_arraigo_empleo_puntos(
			String avalCreditoArraigoEmpleoPuntos) {
		aval_credito_arraigo_empleo_puntos = avalCreditoArraigoEmpleoPuntos;
	}

	public String getAval_credito_edad() {
		return aval_credito_edad;
	}

	public void setAval_credito_edad(String avalCreditoEdad) {
		aval_credito_edad = avalCreditoEdad;
	}

	public String getAval_credito_edad_puntos() {
		return aval_credito_edad_puntos;
	}

	public void setAval_credito_edad_puntos(String avalCreditoEdadPuntos) {
		aval_credito_edad_puntos = avalCreditoEdadPuntos;
	}

	public String getAval_credito_comportamiento_bc() {
		return aval_credito_comportamiento_bc;
	}

	public void setAval_credito_comportamiento_bc(String avalCreditoComportamientoBc) {
		aval_credito_comportamiento_bc = avalCreditoComportamientoBc;
	}

	public String getAval_credito_comportamiento_bc_puntos() {
		return aval_credito_comportamiento_bc_puntos;
	}

	public void setAval_credito_comportamiento_bc_puntos(
			String avalCreditoComportamientoBcPuntos) {
		aval_credito_comportamiento_bc_puntos = avalCreditoComportamientoBcPuntos;
	}

	public String getScoring_Variables_Credito_Aval() {
		return scoring_Variables_Credito_Aval;
	}

	public void setScoring_Variables_Credito_Aval(String scoringVariablesCreditoAval) {
		scoring_Variables_Credito_Aval = scoringVariablesCreditoAval;
	}

	public String getSucursalCi() {
		return sucursalCi;
	}

	public void setSucursalCi(String sucursalCi) {
		this.sucursalCi = sucursalCi;
	}

	public String getRegionalCi() {
		return regionalCi;
	}

	public void setRegionalCi(String regionalCi) {
		this.regionalCi = regionalCi;
	}

	public String getVendedor() {
		return vendedor;
	}

	public void setVendedor(String vendedor) {
		this.vendedor = vendedor;
	}

	public String getPr() {
		return pr;
	}

	public void setPr(String pr) {
		this.pr = pr;
	}

	public String getFechaCaptura() {
		return fechaCaptura;
	}

	public void setFechaCaptura(String fechaCaptura) {
		this.fechaCaptura = fechaCaptura;
	}

	public String getPrescriptor() {
		return prescriptor;
	}

	public void setPrescriptor(String prescriptor) {
		this.prescriptor = prescriptor;
	}

	public String getDictamen() {
		return dictamen;
	}

	public void setDictamen(String dictamen) {
		this.dictamen = dictamen;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getAnio() {
		return anio;
	}

	public void setAnio(String anio) {
		this.anio = anio;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public String getTipoVehiculo() {
		return tipoVehiculo;
	}

	public void setTipoVehiculo(String tipoVehiculo) {
		this.tipoVehiculo = tipoVehiculo;
	}

	public String getUso() {
		return uso;
	}

	public void setUso(String uso) {
		this.uso = uso;
	}

	public String getTasa() {
		return tasa;
	}

	public void setTasa(String tasa) {
		this.tasa = tasa;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getTipoPlan() {
		return tipoPlan;
	}

	public void setTipoPlan(String tipoPlan) {
		this.tipoPlan = tipoPlan;
	}

	public Long getSolicitud() {
		return solicitud;
	}

	public void setSolicitud(Long solicitud) {
		this.solicitud = solicitud;
	}

	public String getTitular() {
		return titular;
	}

	public void setTitular(String titular) {
		this.titular = titular;
	}

	public String getOficina() {
		return oficina;
	}

	public void setOficina(String oficina) {
		this.oficina = oficina;
	}

	public String getAsesorFmm() {
		return asesorFmm;
	}

	public void setAsesorFmm(String asesorFmm) {
		this.asesorFmm = asesorFmm;
	}

	public String getFechaAsignacion() {
		return fechaAsignacion;
	}

	public void setFechaAsignacion(String fechaAsignacion) {
		this.fechaAsignacion = fechaAsignacion;
	}

	public Double getImporteFinanciado() {
		return importeFinanciado;
	}

	public void setImporteFinanciado(Double importeFinanciado) {
		this.importeFinanciado = importeFinanciado;
	}

	public String getEstatus() {
		return estatus;
	}

	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}

	public String getMalHistorialDeCredito() {
		return malHistorialDeCredito;
	}

	public void setMalHistorialDeCredito(String malHistorialDeCredito) {
		this.malHistorialDeCredito = malHistorialDeCredito;
	}

	public String getDocumentacionIncongruente() {
		return documentacionIncongruente;
	}

	public void setDocumentacionIncongruente(String documentacionIncongruente) {
		this.documentacionIncongruente = documentacionIncongruente;
	}

	public String getEstudioNegativo() {
		return estudioNegativo;
	}

	public void setEstudioNegativo(String estudioNegativo) {
		this.estudioNegativo = estudioNegativo;
	}

	public String getVerificacionDeDatos() {
		return verificacionDeDatos;
	}

	public void setVerificacionDeDatos(String verificacionDeDatos) {
		this.verificacionDeDatos = verificacionDeDatos;
	}

	public String getSinCapacidad() {
		return sinCapacidad;
	}

	public void setSinCapacidad(String sinCapacidad) {
		this.sinCapacidad = sinCapacidad;
	}

	public String getUsoDeVehiculo() {
		return usoDeVehiculo;
	}

	public void setUsoDeVehiculo(String usoDeVehiculo) {
		this.usoDeVehiculo = usoDeVehiculo;
	}

	public String getArraigoMenor() {
		return arraigoMenor;
	}

	public void setArraigoMenor(String arraigoMenor) {
		this.arraigoMenor = arraigoMenor;
	}

	public String getFueraDePoliticas() {
		return fueraDePoliticas;
	}

	public void setFueraDePoliticas(String fueraDePoliticas) {
		this.fueraDePoliticas = fueraDePoliticas;
	}

	public String getAltoRiesgoExceso() {
		return altoRiesgoExceso;
	}

	public void setAltoRiesgoExceso(String altoRiesgoExceso) {
		this.altoRiesgoExceso = altoRiesgoExceso;
	}

	public String getAltoRiesgoAltoporcentaje() {
		return altoRiesgoAltoporcentaje;
	}

	public void setAltoRiesgoAltoporcentaje(String altoRiesgoAltoporcentaje) {
		this.altoRiesgoAltoporcentaje = altoRiesgoAltoporcentaje;
	}

	public String getAltoRiesgoDiferentesDomicilios() {
		return altoRiesgoDiferentesDomicilios;
	}

	public void setAltoRiesgoDiferentesDomicilios(
			String altoRiesgoDiferentesDomicilios) {
		this.altoRiesgoDiferentesDomicilios = altoRiesgoDiferentesDomicilios;
	}

	public String getAltoRiesgoMultiplesCuentas() {
		return altoRiesgoMultiplesCuentas;
	}

	public void setAltoRiesgoMultiplesCuentas(String altoRiesgoMultiplesCuentas) {
		this.altoRiesgoMultiplesCuentas = altoRiesgoMultiplesCuentas;
	}

	public String getRepetitivo() {
		return repetitivo;
	}

	public void setRepetitivo(String repetitivo) {
		this.repetitivo = repetitivo;
	}

	public String getBuenPerfil() {
		return buenPerfil;
	}

	public void setBuenPerfil(String buenPerfil) {
		this.buenPerfil = buenPerfil;
	}
	
	
	
	
	
}
