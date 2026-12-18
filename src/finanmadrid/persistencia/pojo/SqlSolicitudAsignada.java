package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

/**
 * 
 * @author amarroqu
 */
public class SqlSolicitudAsignada implements Serializable{
	private static final long serialVersionUID = -3198257558028355127L;
	
	private Long idProsOper;
	private Date fechaEntrada;
	private VwClientesProspecto cliente;
	private DatosPerNiveles oficina;
	private DatosPerNiveles asesor;
	private Double monto;
	private AsignaSolPrescriptor solicitudAsignada;
	private Date fechaCaptura;
	private String dictamenFinal;
	private String vendedor;
	private String sucursalCi;
	private String regionalCi;
	private String marcaReestructura;
	
	private String dictamenScoring;

	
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
	private String tipoRevision;
	private String incompleto;
	
	public String getIncompleto() {
		return incompleto;
	}

	public void setIncompleto(String incompleto) {
		this.incompleto = incompleto;
	}

	public String getDictamenScoring() {
		return dictamenScoring;
	}

	public void setDictamenScoring(String dictamenScoring) {
		this.dictamenScoring = dictamenScoring;
	}

	public String getMarcaReestructura() {
		return marcaReestructura;
	}

	public void setMarcaReestructura(String marcaReestructura) {
		this.marcaReestructura = marcaReestructura;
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

	private boolean seleccionada; //Elemeto usado en la vista
	
	public SqlSolicitudAsignada() {
		super();
	}

	public VwClientesProspecto getCliente() {
		if (cliente == null){
			cliente = new VwClientesProspecto();
		}
		return cliente;
	}

	public void setCliente(VwClientesProspecto cliente) {
		this.cliente = cliente;
	}

	public Double getMonto() {
		return monto;
	}

	public void setMonto(Double monto) {
		this.monto = monto;
	}

	public boolean isSeleccionada() {
		return seleccionada;
	}

	public void setSeleccionada(boolean seleccionada) {
		this.seleccionada = seleccionada;
	}

	public DatosPerNiveles getOficina() {
		return oficina;
	}

	public void setOficina(DatosPerNiveles oficina) {
		this.oficina = oficina;
	}

	public DatosPerNiveles getAsesor() {
		return asesor;
	}

	public void setAsesor(DatosPerNiveles asesor) {
		this.asesor = asesor;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public AsignaSolPrescriptor getSolicitudAsignada() {
		return solicitudAsignada;
	}

	public void setSolicitudAsignada(AsignaSolPrescriptor solicitudAsignada) {
		this.solicitudAsignada = solicitudAsignada;
	}

	public Date getFechaEntrada() {
		return fechaEntrada;
	}

	public void setFechaEntrada(Date fechaEntrada) {
		this.fechaEntrada = fechaEntrada;
	}

	public Date getFechaCaptura() {
		return fechaCaptura;
	}

	public void setFechaCaptura(Date fechaCaptura) {
		this.fechaCaptura = fechaCaptura;
	}

	public String getDictamenFinal() {
		return dictamenFinal;
	}

	public void setDictamenFinal(String dictamenFinal) {
		this.dictamenFinal = dictamenFinal;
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

	public String getTipoRevision() {
		return tipoRevision;
	}

	public void setTipoRevision(String tipoRevision) {
		this.tipoRevision = tipoRevision;
	}
	
	
}