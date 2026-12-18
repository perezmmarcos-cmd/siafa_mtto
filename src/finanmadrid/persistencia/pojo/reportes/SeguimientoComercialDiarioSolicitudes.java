package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * @author MCHAVEZ
 * @since 21/06/2016
 */
@SuppressWarnings("serial")
public class SeguimientoComercialDiarioSolicitudes implements Serializable {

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
	
	private String plazo;
	private String porcEnganche;
	private String niveladoTradicional;
	private String modoRenovacionVida;
	private String modoRenovacionAuto;
	private String tipoAprobacion;
	
	public SeguimientoComercialDiarioSolicitudes() {
		super();
	}

	public SeguimientoComercialDiarioSolicitudes(Long solicitud,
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

	public String getPlazo() {
		return plazo;
	}

	public void setPlazo(String plazo) {
		this.plazo = plazo;
	}

	public String getPorcEnganche() {
		return porcEnganche;
	}

	public void setPorcEnganche(String porcEnganche) {
		this.porcEnganche = porcEnganche;
	}

	public String getNiveladoTradicional() {
		return niveladoTradicional;
	}

	public void setNiveladoTradicional(String niveladoTradicional) {
		this.niveladoTradicional = niveladoTradicional;
	}

	public String getModoRenovacionVida() {
		return modoRenovacionVida;
	}

	public void setModoRenovacionVida(String modoRenovacionVida) {
		this.modoRenovacionVida = modoRenovacionVida;
	}

	public String getModoRenovacionAuto() {
		return modoRenovacionAuto;
	}

	public void setModoRenovacionAuto(String modoRenovacionAuto) {
		this.modoRenovacionAuto = modoRenovacionAuto;
	}

	public String getTipoAprobacion() {
		return tipoAprobacion;
	}

	public void setTipoAprobacion(String tipoAprobacion) {
		this.tipoAprobacion = tipoAprobacion;
	}
	
}
