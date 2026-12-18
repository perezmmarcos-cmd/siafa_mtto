package finanmadrid.forms.autorizaciones.detalleSolicitud;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.forms.autorizaciones.AutorizacionBaseForm;
import finanmadrid.persistencia.pojo.SqlSolicitantes;
import finanmadrid.persistencia.pojo.SqlSolicitudAsignada;

/**
 * 
 * @author amarroqu
 */
public class DetalleSolicitudForm extends AutorizacionBaseForm {
	private static final long serialVersionUID = 1L;
	
	private String prescriptor;
	private String oficina;
	private String asesor;
	
	private Double importeInsolutoOperacionesVigentes; // Saldo Insoluto de Operaciones Vigentes
	private Double importeImpagadosTitular; // Impagados Titular
	private Double importeSolicitudesAprobadas; // Saldo de Solicitudes Aprobadas
	private Double importeImpagadosAvales; // Impagados Avales
	
	private SqlSolicitantes cliente;
	private SqlSolicitudAsignada solicitud;
	
	
	private Double brutosTxt;
	private Double netoTxt;
	private Double variableTxt;
	private Double otrosIngresosTxt;
	
	private String ingresoOtroConceptoTxt;
	private String ingresoBienRaizOtroConceptoTxt;
	
	private String mensajeEnvioCalidadDatos;
	
	private List<ClaveDescripcion> listaDocumentos;
	private Long comboDocumentos;
	private String numeroIdentificacionF;
	private boolean banderaColorCoincidenciasIdenti;
	
	private Long diasParametro;
	private String fechaInicioreporteRiesgo;
	private String fechaFinreporteRiesgo;
	private String mostrarReporteOperacion;
	private String visibleEstudioSocioeconomico;
	private String ejecutivoCI;
	private String sucursalCI;
	private String regionalCI;
	
	private String visibleReestructura;
	private String botonAnalisis;
	private String visibleResultadoComercial;
	private String aprobacionEstatusReestructura;
	private String mensajeDetermina;
	private Boolean botonListasNegrasVisible;
	private String mensajeListasNegras;
	
	public String getAprobacionEstatusReestructura() {
		return aprobacionEstatusReestructura;
	}

	public void setAprobacionEstatusReestructura(
			String aprobacionEstatusReestructura) {
		this.aprobacionEstatusReestructura = aprobacionEstatusReestructura;
	}

	public String getVisibleEstudioSocioeconomico() {
		return visibleEstudioSocioeconomico;
	}

	public void setVisibleEstudioSocioeconomico(String visibleEstudioSocioeconomico) {
		this.visibleEstudioSocioeconomico = visibleEstudioSocioeconomico;
	}

	public String getVisibleResultadoComercial() {
		return visibleResultadoComercial;
	}

	public void setVisibleResultadoComercial(String visibleResultadoComercial) {
		this.visibleResultadoComercial = visibleResultadoComercial;
	}

	public String getBotonAnalisis() {
		return botonAnalisis;
	}

	public void setBotonAnalisis(String botonAnalisis) {
		this.botonAnalisis = botonAnalisis;
	}

	public String getVisibleReestructura() {
		return visibleReestructura;
	}

	public void setVisibleReestructura(String visibleReestructura) {
		this.visibleReestructura = visibleReestructura;
	}

	public String getEjecutivoCI() {
		return ejecutivoCI;
	}

	public void setEjecutivoCI(String ejecutivoCI) {
		this.ejecutivoCI = ejecutivoCI;
	}

	public String getSucursalCI() {
		return sucursalCI;
	}

	public void setSucursalCI(String sucursalCI) {
		this.sucursalCI = sucursalCI;
	}

	public String getRegionalCI() {
		return regionalCI;
	}

	public void setRegionalCI(String regionalCI) {
		this.regionalCI = regionalCI;
	}

	public String getMostrarReporteOperacion() {
		return mostrarReporteOperacion;
	}

	public void setMostrarReporteOperacion(String mostrarReporteOperacion) {
		this.mostrarReporteOperacion = mostrarReporteOperacion;
	}

	public String getFechaInicioreporteRiesgo() {
		return fechaInicioreporteRiesgo;
	}

	public void setFechaInicioreporteRiesgo(String fechaInicioreporteRiesgo) {
		this.fechaInicioreporteRiesgo = fechaInicioreporteRiesgo;
	}

	public String getFechaFinreporteRiesgo() {
		return fechaFinreporteRiesgo;
	}

	public void setFechaFinreporteRiesgo(String fechaFinreporteRiesgo) {
		this.fechaFinreporteRiesgo = fechaFinreporteRiesgo;
	}

	public Long getDiasParametro() {
		return diasParametro;
	}

	public void setDiasParametro(Long diasParametro) {
		this.diasParametro = diasParametro;
	}

	public List<ClaveDescripcion> getListaDocumentos() {
		return listaDocumentos;
	}

	public void setListaDocumentos(List<ClaveDescripcion> listaDocumentos) {
		if(listaDocumentos == null){
			listaDocumentos = new ArrayList<ClaveDescripcion>();
		}
		this.listaDocumentos = listaDocumentos;
	}

	public Long getComboDocumentos() {
		return comboDocumentos;
	}

	public void setComboDocumentos(Long comboDocumentos) {
		this.comboDocumentos = comboDocumentos;
	}

	public String getNumeroIdentificacionF() {
		return numeroIdentificacionF;
	}

	public void setNumeroIdentificacionF(String numeroIdentificacionF) {
		this.numeroIdentificacionF = numeroIdentificacionF;
	}

	public boolean isBanderaColorCoincidenciasIdenti() {
		return banderaColorCoincidenciasIdenti;
	}

	public void setBanderaColorCoincidenciasIdenti(
			boolean banderaColorCoincidenciasIdenti) {
		this.banderaColorCoincidenciasIdenti = banderaColorCoincidenciasIdenti;
	}

	public String getMensajeEnvioCalidadDatos() {
		return mensajeEnvioCalidadDatos;
	}

	public void setMensajeEnvioCalidadDatos(String mensajeEnvioCalidadDatos) {
		this.mensajeEnvioCalidadDatos = mensajeEnvioCalidadDatos;
	}


	public void reset(){		
		prescriptor = "";
		oficina = "";
		asesor = "";
		importeInsolutoOperacionesVigentes = 0.0;
		importeImpagadosTitular = 0.0;
		importeSolicitudesAprobadas = 0.0;
		importeImpagadosAvales = 0.0;
	}
	
	
	
	
	
	
	public String getIngresoOtroConceptoTxt() {
		return ingresoOtroConceptoTxt;
	}






	public void setIngresoOtroConceptoTxt(String ingresoOtroConceptoTxt) {
		this.ingresoOtroConceptoTxt = ingresoOtroConceptoTxt;
	}






	public String getIngresoBienRaizOtroConceptoTxt() {
		return ingresoBienRaizOtroConceptoTxt;
	}






	public void setIngresoBienRaizOtroConceptoTxt(
			String ingresoBienRaizOtroConceptoTxt) {
		this.ingresoBienRaizOtroConceptoTxt = ingresoBienRaizOtroConceptoTxt;
	}



	


	

	public Double getBrutosTxt() {
		return brutosTxt;
	}






	public void setBrutosTxt(Double brutosTxt) {
		this.brutosTxt = brutosTxt;
	}






	public Double getNetoTxt() {
		return netoTxt;
	}






	public void setNetoTxt(Double netoTxt) {
		this.netoTxt = netoTxt;
	}






	public Double getVariableTxt() {
		return variableTxt;
	}






	public void setVariableTxt(Double variableTxt) {
		this.variableTxt = variableTxt;
	}






	public Double getOtrosIngresosTxt() {
		return otrosIngresosTxt;
	}






	public void setOtrosIngresosTxt(Double otrosIngresosTxt) {
		this.otrosIngresosTxt = otrosIngresosTxt;
	}






	public Double getImporteInsolutoOperacionesVigentes() {
		return importeInsolutoOperacionesVigentes;
	}
	public void setImporteInsolutoOperacionesVigentes(Double importe) {
		this.importeInsolutoOperacionesVigentes = importe;
	}
	
	public Double getImporteImpagadosTitular() {
		return importeImpagadosTitular;
	}
	public void setImporteImpagadosTitular(Double importe) {
		this.importeImpagadosTitular = importe;
	}
	
	public Double getImporteSolicitudesAprobadas() {
		return importeSolicitudesAprobadas;
	}
	public void setImporteSolicitudesAprobadas(Double importe) {
		this.importeSolicitudesAprobadas = importe;
	}
	
	public Double getImporteImpagadosAvales() {
		return importeImpagadosAvales;
	}
	public void setImporteImpagadosAvales(Double importe) {
		this.importeImpagadosAvales = importe;
	}

	public String getPrescriptor() {
		return prescriptor;
	}

	public void setPrescriptor(String prescriptor) {
		this.prescriptor = prescriptor;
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

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public SqlSolicitantes getCliente() {
		if (cliente == null){
			cliente = new SqlSolicitantes();
		}
		return cliente;
	}

	public void setCliente(SqlSolicitantes cliente) {
		this.cliente = cliente;
	}


	public SqlSolicitudAsignada getSolicitud() {
		if (solicitud == null){
			solicitud = new SqlSolicitudAsignada();
		}
		return solicitud;
	}

	public void setSolicitud(SqlSolicitudAsignada solicitud) {
		this.solicitud = solicitud;
	}
	
	public String getMensajeDetermina() {
		return mensajeDetermina;
	}

	public void setMensajeDetermina(String mensajeDetermina) {
		this.mensajeDetermina = mensajeDetermina;
	}
	
	
	public Boolean getBotonListasNegrasVisible() {
		return botonListasNegrasVisible;
	}

	public void setBotonListasNegrasVisible(Boolean botonListasNegrasVisible) {
		this.botonListasNegrasVisible = botonListasNegrasVisible;
	}

	
	
	public String getMensajeListasNegras() {
		return mensajeListasNegras;
	}

	public void setMensajeListasNegras(String mensajeListasNegras) {
		this.mensajeListasNegras = mensajeListasNegras;
	}

	public boolean getMostrarCalificar() {
		long estatusSolicitud = this.solicitud.getCliente().getProspectoOperaciones().getCatStatusOperacion().getCveStatus();
		return (estatusSolicitud == EstatusOperacion.INGRESADA.getClave() || estatusSolicitud == EstatusOperacion.APROBADO.getClave() || estatusSolicitud == EstatusOperacion.RECHAZADO.getClave() || estatusSolicitud == EstatusOperacion.RECONCIDERAR.getClave() || estatusSolicitud == EstatusOperacion.CONDICIONADA.getClave() || estatusSolicitud == EstatusOperacion.IMPRESO.getClave() || estatusSolicitud == EstatusOperacion.PRE_APROBADA.getClave());			
	}

}
