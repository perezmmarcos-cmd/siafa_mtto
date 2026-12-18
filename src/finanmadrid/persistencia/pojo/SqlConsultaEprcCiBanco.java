package finanmadrid.persistencia.pojo;


@SuppressWarnings("serial")
public class SqlConsultaEprcCiBanco implements java.io.Serializable {

	private Long indicador;
	private String nombreCompleto;
	private String subEstatus;
	private String subEstatusAnterior;
	private String tipoCartera;
	private String periodo;
	private Double montoReserva;
	private Long idPeriodo;
	private String nombre;
	private String paterno;
	private String materno;
	private String numeroContrato;
	private Long etapaActual;
		
	public SqlConsultaEprcCiBanco() {
		super();
	}


	public String getNombreCompleto() {
		return nombreCompleto;
	}

	public void setNombreCompleto(String nombreCompleto) {
		this.nombreCompleto = nombreCompleto;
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

	public String getNumeroContrato() {
		return numeroContrato;
	}

	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}

	public Long getEtapaActual() {
		return etapaActual;
	}

	public void setEtapaActual(Long etapaActual) {
		this.etapaActual = etapaActual;
	}

	public Long getIdPeriodo() {
		return idPeriodo;
	}

	public void setIdPeriodo(Long idPeriodo) {
		this.idPeriodo = idPeriodo;
	}

	public Long getIndicador() {
		return indicador;
	}

	public void setIndicador(Long indicador) {
		this.indicador = indicador;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getSubEstatus() {
		return subEstatus;
	}

	public void setSubEstatus(String subEstatus) {
		this.subEstatus = subEstatus;
	}

	public String getSubEstatusAnterior() {
		return subEstatusAnterior;
	}

	public void setSubEstatusAnterior(String subEstatusAnterior) {
		this.subEstatusAnterior = subEstatusAnterior;
	}

	public String getTipoCartera() {
		return tipoCartera;
	}

	public void setTipoCartera(String tipoCartera) {
		this.tipoCartera = tipoCartera;
	}

	public String getPeriodo() {
		return periodo;
	}

	public void setPeriodo(String periodo) {
		this.periodo = periodo;
	}

	public Double getMontoReserva() {
		return montoReserva;
	}

	public void setMontoReserva(Double montoReserva) {
		this.montoReserva = montoReserva;
	}
	
}