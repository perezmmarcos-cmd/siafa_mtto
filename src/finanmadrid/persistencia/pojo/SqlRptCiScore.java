package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlRptCiScore implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	private Long solicitud;
	private String numero_contrato;
	private String fecha_firma;
	private String fecha_activacion;
	private String monto_engache;
	private String porcentaje_enganche;
	private Long arraigo_laboral_anios;
	private Long arraigo_laboreal_meses;
	private Double CAPACIDAD_PAGO_OPERACION;
	private Double BC_SCORE_TITULAR;
	private Double BC_SCORE_AVAL;
	private String estado;
	private String oficina;
	private String AVALES;
	private String BUCKET_ACTUAL;
	private String estatus;
	private Double CAPACIDAD_PAGO_AVAL;
	private Double CAPACIDAD_PAGO_TITULAR; 
	private String tipo_empleo;
	private String asesor;
	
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
	

	public SqlRptCiScore() {
		super();
	}


	public SqlRptCiScore(Long solicitud, String numeroContrato,
			String fechaFirma, String fechaActivacion, String montoEngache,
			String porcentajeEnganche, Long arraigoLaboralAnios,
			Long arraigoLaborealMeses, Double cAPACIDADPAGOOPERACION,
			Double bCSCORETITULAR, Double bCSCOREAVAL, String estado,
			String oficina, String aVALES, String bUCKETACTUAL, String estatus,
			Double cAPACIDADPAGOAVAL, Double cAPACIDADPAGOTITULAR,
			String tipoEmpleo, String asesor, String malHistorialDeCredito,
			String documentacionIncongruente, String estudioNegativo,
			String verificacionDeDatos, String sinCapacidad,
			String usoDeVehiculo, String arraigoMenor, String fueraDePoliticas,
			String altoRiesgoExceso, String altoRiesgoAltoporcentaje,
			String altoRiesgoDiferentesDomicilios,
			String altoRiesgoMultiplesCuentas) {
		super();
		this.solicitud = solicitud;
		numero_contrato = numeroContrato;
		fecha_firma = fechaFirma;
		fecha_activacion = fechaActivacion;
		monto_engache = montoEngache;
		porcentaje_enganche = porcentajeEnganche;
		arraigo_laboral_anios = arraigoLaboralAnios;
		arraigo_laboreal_meses = arraigoLaborealMeses;
		CAPACIDAD_PAGO_OPERACION = cAPACIDADPAGOOPERACION;
		BC_SCORE_TITULAR = bCSCORETITULAR;
		BC_SCORE_AVAL = bCSCOREAVAL;
		this.estado = estado;
		this.oficina = oficina;
		AVALES = aVALES;
		BUCKET_ACTUAL = bUCKETACTUAL;
		this.estatus = estatus;
		CAPACIDAD_PAGO_AVAL = cAPACIDADPAGOAVAL;
		CAPACIDAD_PAGO_TITULAR = cAPACIDADPAGOTITULAR;
		tipo_empleo = tipoEmpleo;
		this.asesor = asesor;
		this.malHistorialDeCredito = malHistorialDeCredito;
		this.documentacionIncongruente = documentacionIncongruente;
		this.estudioNegativo = estudioNegativo;
		this.verificacionDeDatos = verificacionDeDatos;
		this.sinCapacidad = sinCapacidad;
		this.usoDeVehiculo = usoDeVehiculo;
		this.arraigoMenor = arraigoMenor;
		this.fueraDePoliticas = fueraDePoliticas;
		this.altoRiesgoExceso = altoRiesgoExceso;
		this.altoRiesgoAltoporcentaje = altoRiesgoAltoporcentaje;
		this.altoRiesgoDiferentesDomicilios = altoRiesgoDiferentesDomicilios;
		this.altoRiesgoMultiplesCuentas = altoRiesgoMultiplesCuentas;
	}


	public Long getSolicitud() {
		return solicitud;
	}


	public void setSolicitud(Long solicitud) {
		this.solicitud = solicitud;
	}


	public String getNumero_contrato() {
		return numero_contrato;
	}


	public void setNumero_contrato(String numeroContrato) {
		numero_contrato = numeroContrato;
	}


	public String getFecha_firma() {
		return fecha_firma;
	}


	public void setFecha_firma(String fechaFirma) {
		fecha_firma = fechaFirma;
	}


	public String getFecha_activacion() {
		return fecha_activacion;
	}


	public void setFecha_activacion(String fechaActivacion) {
		fecha_activacion = fechaActivacion;
	}


	public String getMonto_engache() {
		return monto_engache;
	}


	public void setMonto_engache(String montoEngache) {
		monto_engache = montoEngache;
	}


	public String getPorcentaje_enganche() {
		return porcentaje_enganche;
	}


	public void setPorcentaje_enganche(String porcentajeEnganche) {
		porcentaje_enganche = porcentajeEnganche;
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


	public Double getCAPACIDAD_PAGO_OPERACION() {
		return CAPACIDAD_PAGO_OPERACION;
	}


	public void setCAPACIDAD_PAGO_OPERACION(Double cAPACIDADPAGOOPERACION) {
		CAPACIDAD_PAGO_OPERACION = cAPACIDADPAGOOPERACION;
	}


	public Double getBC_SCORE_TITULAR() {
		return BC_SCORE_TITULAR;
	}


	public void setBC_SCORE_TITULAR(Double bCSCORETITULAR) {
		BC_SCORE_TITULAR = bCSCORETITULAR;
	}


	public Double getBC_SCORE_AVAL() {
		return BC_SCORE_AVAL;
	}


	public void setBC_SCORE_AVAL(Double bCSCOREAVAL) {
		BC_SCORE_AVAL = bCSCOREAVAL;
	}


	public String getEstado() {
		return estado;
	}


	public void setEstado(String estado) {
		this.estado = estado;
	}


	public String getOficina() {
		return oficina;
	}


	public void setOficina(String oficina) {
		this.oficina = oficina;
	}


	public String getAVALES() {
		return AVALES;
	}


	public void setAVALES(String aVALES) {
		AVALES = aVALES;
	}


	public String getBUCKET_ACTUAL() {
		return BUCKET_ACTUAL;
	}


	public void setBUCKET_ACTUAL(String bUCKETACTUAL) {
		BUCKET_ACTUAL = bUCKETACTUAL;
	}


	public String getEstatus() {
		return estatus;
	}


	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}


	public Double getCAPACIDAD_PAGO_AVAL() {
		return CAPACIDAD_PAGO_AVAL;
	}


	public void setCAPACIDAD_PAGO_AVAL(Double cAPACIDADPAGOAVAL) {
		CAPACIDAD_PAGO_AVAL = cAPACIDADPAGOAVAL;
	}


	public Double getCAPACIDAD_PAGO_TITULAR() {
		return CAPACIDAD_PAGO_TITULAR;
	}


	public void setCAPACIDAD_PAGO_TITULAR(Double cAPACIDADPAGOTITULAR) {
		CAPACIDAD_PAGO_TITULAR = cAPACIDADPAGOTITULAR;
	}


	public String getTipo_empleo() {
		return tipo_empleo;
	}


	public void setTipo_empleo(String tipoEmpleo) {
		tipo_empleo = tipoEmpleo;
	}


	public String getAsesor() {
		return asesor;
	}


	public void setAsesor(String asesor) {
		this.asesor = asesor;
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
	
	
	
	
	
}
