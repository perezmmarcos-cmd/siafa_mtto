package finanmadrid.persistencia.pojo.reportes;

public class SqlReporteCondonacionMoratorios implements java.io.Serializable {
	private static final long serialVersionUID = 1L;

	private Long   identificador;
	private Long   idOper;
	private Long   numeroRecibo;
	private String numeroContrato;
	private String nombreCompleto;
	private Double demoraCalculada;
	private Double diferencia;
	private String fechaExigibilidad;
	private Double pendienteTotal;
	private Long dias;
	private Double montoCalculadoGuardado;
	private Double montoCalculadoAlVuelo;
	private Double pagoMoratorio;
	private Double diferenciaDos;
	private Double moratorioAsignado;
	private String estatus;
	private String usuarioIndividual;
	private String usuarioMasivo;
	

	public SqlReporteCondonacionMoratorios() {
	
	}


	public SqlReporteCondonacionMoratorios(Long identificador, Long idOper,
			Long numeroRecibo, String numeroContrato, String nombreCompleto,
			Double demoraCalculada, Double diferencia,
			String fechaExigibilidad, Double pendienteTotal, Long dias,
			Double montoCalculadoGuardado, Double montoCalculadoAlVuelo,
			Double pagoMoratorio, Double diferenciaDos,
			Double moratorioAsignado, String estatus) {
		super();
		this.identificador = identificador;
		this.idOper = idOper;
		this.numeroRecibo = numeroRecibo;
		this.numeroContrato = numeroContrato;
		this.nombreCompleto = nombreCompleto;
		this.demoraCalculada = demoraCalculada;
		this.diferencia = diferencia;
		this.fechaExigibilidad = fechaExigibilidad;
		this.pendienteTotal = pendienteTotal;
		this.dias = dias;
		this.montoCalculadoGuardado = montoCalculadoGuardado;
		this.montoCalculadoAlVuelo = montoCalculadoAlVuelo;
		this.pagoMoratorio = pagoMoratorio;
		this.diferenciaDos = diferenciaDos;
		this.moratorioAsignado = moratorioAsignado;
		this.estatus = estatus;
	}

	public String getEstatus() {
		return estatus;
	}


	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}


	public Double getMoratorioAsignado() {
		return moratorioAsignado;
	}




	public void setMoratorioAsignado(Double moratorioAsignado) {
		this.moratorioAsignado = moratorioAsignado;
	}




	public Double getDiferenciaDos() {
		return diferenciaDos;
	}

	public void setDiferenciaDos(Double diferenciaDos) {
		this.diferenciaDos = diferenciaDos;
	}

	public Long getIdentificador() {
		return identificador;
	}

	public void setIdentificador(Long identificador) {
		this.identificador = identificador;
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Long getNumeroRecibo() {
		return numeroRecibo;
	}

	public void setNumeroRecibo(Long numeroRecibo) {
		this.numeroRecibo = numeroRecibo;
	}

	public String getNumeroContrato() {
		return numeroContrato;
	}

	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}

	public String getNombreCompleto() {
		return nombreCompleto;
	}

	public void setNombreCompleto(String nombreCompleto) {
		this.nombreCompleto = nombreCompleto;
	}

		public Double getDemoraCalculada() {
		return demoraCalculada;
	}

	public void setDemoraCalculada(Double demoraCalculada) {
		this.demoraCalculada = demoraCalculada;
	}

	public Double getDiferencia() {
		return diferencia;
	}

	public void setDiferencia(Double diferencia) {
		this.diferencia = diferencia;
	}

	public String getFechaExigibilidad() {
		return fechaExigibilidad;
	}

	public void setFechaExigibilidad(String fechaExigibilidad) {
		this.fechaExigibilidad = fechaExigibilidad;
	}

	public Double getPendienteTotal() {
		return pendienteTotal;
	}

	public void setPendienteTotal(Double pendienteTotal) {
		this.pendienteTotal = pendienteTotal;
	}

	public Long getDias() {
		return dias;
	}

	public void setDias(Long dias) {
		this.dias = dias;
	}

	public Double getMontoCalculadoGuardado() {
		return montoCalculadoGuardado;
	}

	public void setMontoCalculadoGuardado(Double montoCalculadoGuardado) {
		this.montoCalculadoGuardado = montoCalculadoGuardado;
	}

	public Double getMontoCalculadoAlVuelo() {
		return montoCalculadoAlVuelo;
	}

	public void setMontoCalculadoAlVuelo(Double montoCalculadoAlVuelo) {
		this.montoCalculadoAlVuelo = montoCalculadoAlVuelo;
	}

	public Double getPagoMoratorio() {
		return pagoMoratorio;
	}

	public void setPagoMoratorio(Double pagoMoratorio) {
		this.pagoMoratorio = pagoMoratorio;
	}


	public String getUsuarioIndividual() {
		return usuarioIndividual;
	}


	public void setUsuarioIndividual(String usuarioIndividual) {
		this.usuarioIndividual = usuarioIndividual;
	}


	public String getUsuarioMasivo() {
		return usuarioMasivo;
	}


	public void setUsuarioMasivo(String usuarioMasivo) {
		this.usuarioMasivo = usuarioMasivo;
	}
		
	
}