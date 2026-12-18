package finanmadrid.beans.apertura.panelSolar;

import java.util.Date;

public class DatosEconomicosMoralesPanelBean implements java.io.Serializable {	
	private static final long serialVersionUID = -8601434484642101064L;
	
	private String representanteLegal;
	private String rfcRepresentanteLegal;
	private String escrituraPublica;
	private Date   fechaEscrituraPublica;
	private String numNotario;
	private String nombreNotario;
	private String folioMercantil;
	private String escrituraPoderes;
	private Date   fechaEscrituraPoderes;
	private String numNotarioPoderes;
	private String nombreNotarioPoderes;
	private String folioPoderes;
	private String razonSocialCorta;
	
	private Long   numEmpleados;
	private Double activo;
	private Double pasivo;
	private Double deudores;
	private Double acredores;
	private Double capitalSocial;
	private Double capitalContable;
	private Double facturacionUltimoMes;
	private Double facturacionUltimoEjercicio;
	private Double utilidadUltimoEjercicio;
	private Double otrosPasivos;
	private Double proveedores;
	private Double pasivoCortoPlazo;
	private Double pasivoLargoPlazo;
	private Double activoFijo;
	private Double activoCirculante;
	private Long   idOrigenRecursos;
	private String descripcionOrigenRecursos;
	private String detalleOrigenOtros;
	private Double utilidadOperativaActual;
	private Double utilidadOperativaAnterior;
	private Double ebitda;
	private Double bancosCortoPlazo;
	private Double filialesCortoPlazo;
	private Double bancosLargoPlazo;
	private Double filialesLargoPlazo;
	private Double valorCapacidadPago;
	
	public String getRepresentanteLegal() {
		return representanteLegal;
	}
	public void setRepresentanteLegal(String representanteLegal) {
		this.representanteLegal = representanteLegal;
	}
	public String getRfcRepresentanteLegal() {
		return rfcRepresentanteLegal;
	}
	public void setRfcRepresentanteLegal(String rfcRepresentanteLegal) {
		this.rfcRepresentanteLegal = rfcRepresentanteLegal;
	}
	public String getEscrituraPublica() {
		return escrituraPublica;
	}
	public void setEscrituraPublica(String escrituraPublica) {
		this.escrituraPublica = escrituraPublica;
	}
	public Date getFechaEscrituraPublica() {
		return fechaEscrituraPublica;
	}
	public void setFechaEscrituraPublica(Date fechaEscrituraPublica) {
		this.fechaEscrituraPublica = fechaEscrituraPublica;
	}
	public String getNumNotario() {
		return numNotario;
	}
	public void setNumNotario(String numNotario) {
		this.numNotario = numNotario;
	}
	public String getNombreNotario() {
		return nombreNotario;
	}
	public void setNombreNotario(String nombreNotario) {
		this.nombreNotario = nombreNotario;
	}
	public String getFolioMercantil() {
		return folioMercantil;
	}
	public void setFolioMercantil(String folioMercantil) {
		this.folioMercantil = folioMercantil;
	}
	public String getEscrituraPoderes() {
		return escrituraPoderes;
	}
	public void setEscrituraPoderes(String escrituraPoderes) {
		this.escrituraPoderes = escrituraPoderes;
	}
	public Date getFechaEscrituraPoderes() {
		return fechaEscrituraPoderes;
	}
	public void setFechaEscrituraPoderes(Date fechaEscrituraPoderes) {
		this.fechaEscrituraPoderes = fechaEscrituraPoderes;
	}
	public String getNumNotarioPoderes() {
		return numNotarioPoderes;
	}
	public void setNumNotarioPoderes(String numNotarioPoderes) {
		this.numNotarioPoderes = numNotarioPoderes;
	}
	public String getNombreNotarioPoderes() {
		return nombreNotarioPoderes;
	}
	public void setNombreNotarioPoderes(String nombreNotarioPoderes) {
		this.nombreNotarioPoderes = nombreNotarioPoderes;
	}
	public String getFolioPoderes() {
		return folioPoderes;
	}
	public void setFolioPoderes(String folioPoderes) {
		this.folioPoderes = folioPoderes;
	}
	public String getRazonSocialCorta() {
		return razonSocialCorta;
	}
	public void setRazonSocialCorta(String razonSocialCorta) {
		this.razonSocialCorta = razonSocialCorta;
	}
	public Long getNumEmpleados() {
		return numEmpleados;
	}
	public void setNumEmpleados(Long numEmpleados) {
		this.numEmpleados = numEmpleados;
	}
	public Double getActivo() {
		return activo;
	}
	public void setActivo(Double activo) {
		this.activo = activo;
	}
	public Double getPasivo() {
		return pasivo;
	}
	public void setPasivo(Double pasivo) {
		this.pasivo = pasivo;
	}
	public Double getDeudores() {
		return deudores;
	}
	public void setDeudores(Double deudores) {
		this.deudores = deudores;
	}
	public Double getAcredores() {
		return acredores;
	}
	public void setAcredores(Double acredores) {
		this.acredores = acredores;
	}
	public Double getCapitalSocial() {
		return capitalSocial;
	}
	public void setCapitalSocial(Double capitalSocial) {
		this.capitalSocial = capitalSocial;
	}
	public Double getCapitalContable() {
		return capitalContable;
	}
	public void setCapitalContable(Double capitalContable) {
		this.capitalContable = capitalContable;
	}
	public Double getFacturacionUltimoMes() {
		return facturacionUltimoMes;
	}
	public void setFacturacionUltimoMes(Double facturacionUltimoMes) {
		this.facturacionUltimoMes = facturacionUltimoMes;
	}
	public Double getFacturacionUltimoEjercicio() {
		return facturacionUltimoEjercicio;
	}
	public void setFacturacionUltimoEjercicio(Double facturacionUltimoEjercicio) {
		this.facturacionUltimoEjercicio = facturacionUltimoEjercicio;
	}
	public Double getUtilidadUltimoEjercicio() {
		return utilidadUltimoEjercicio;
	}
	public void setUtilidadUltimoEjercicio(Double utilidadUltimoEjercicio) {
		this.utilidadUltimoEjercicio = utilidadUltimoEjercicio;
	}
	public Double getOtrosPasivos() {
		return otrosPasivos;
	}
	public void setOtrosPasivos(Double otrosPasivos) {
		this.otrosPasivos = otrosPasivos;
	}
	public Double getProveedores() {
		return proveedores;
	}
	public void setProveedores(Double proveedores) {
		this.proveedores = proveedores;
	}
	public Double getPasivoCortoPlazo() {
		return pasivoCortoPlazo;
	}
	public void setPasivoCortoPlazo(Double pasivoCortoPlazo) {
		this.pasivoCortoPlazo = pasivoCortoPlazo;
	}
	public Double getPasivoLargoPlazo() {
		return pasivoLargoPlazo;
	}
	public void setPasivoLargoPlazo(Double pasivoLargoPlazo) {
		this.pasivoLargoPlazo = pasivoLargoPlazo;
	}
	public Double getActivoFijo() {
		return activoFijo;
	}
	public void setActivoFijo(Double activoFijo) {
		this.activoFijo = activoFijo;
	}
	public Double getActivoCirculante() {
		return activoCirculante;
	}
	public void setActivoCirculante(Double activoCirculante) {
		this.activoCirculante = activoCirculante;
	}
	public Long getIdOrigenRecursos() {
		return idOrigenRecursos;
	}
	public void setIdOrigenRecursos(Long idOrigenRecursos) {
		this.idOrigenRecursos = idOrigenRecursos;
	}
	public String getDescripcionOrigenRecursos() {
		return descripcionOrigenRecursos;
	}
	public void setDescripcionOrigenRecursos(String descripcionOrigenRecursos) {
		this.descripcionOrigenRecursos = descripcionOrigenRecursos;
	}
	public String getDetalleOrigenOtros() {
		return detalleOrigenOtros;
	}
	public void setDetalleOrigenOtros(String detalleOrigenOtros) {
		this.detalleOrigenOtros = detalleOrigenOtros;
	}
	public Double getUtilidadOperativaActual() {
		return utilidadOperativaActual;
	}
	public void setUtilidadOperativaActual(Double utilidadOperativaActual) {
		this.utilidadOperativaActual = utilidadOperativaActual;
	}
	public Double getUtilidadOperativaAnterior() {
		return utilidadOperativaAnterior;
	}
	public void setUtilidadOperativaAnterior(Double utilidadOperativaAnterior) {
		this.utilidadOperativaAnterior = utilidadOperativaAnterior;
	}
	public Double getEbitda() {
		return ebitda;
	}
	public void setEbitda(Double ebitda) {
		this.ebitda = ebitda;
	}
	public Double getBancosCortoPlazo() {
		return bancosCortoPlazo;
	}
	public void setBancosCortoPlazo(Double bancosCortoPlazo) {
		this.bancosCortoPlazo = bancosCortoPlazo;
	}
	public Double getFilialesCortoPlazo() {
		return filialesCortoPlazo;
	}
	public void setFilialesCortoPlazo(Double filialesCortoPlazo) {
		this.filialesCortoPlazo = filialesCortoPlazo;
	}
	public Double getBancosLargoPlazo() {
		return bancosLargoPlazo;
	}
	public void setBancosLargoPlazo(Double bancosLargoPlazo) {
		this.bancosLargoPlazo = bancosLargoPlazo;
	}
	public Double getFilialesLargoPlazo() {
		return filialesLargoPlazo;
	}
	public void setFilialesLargoPlazo(Double filialesLargoPlazo) {
		this.filialesLargoPlazo = filialesLargoPlazo;
	}
	public Double getValorCapacidadPago() {
		return valorCapacidadPago;
	}
	public void setValorCapacidadPago(Double valorCapacidadPago) {
		this.valorCapacidadPago = valorCapacidadPago;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	
	
	
	
}
