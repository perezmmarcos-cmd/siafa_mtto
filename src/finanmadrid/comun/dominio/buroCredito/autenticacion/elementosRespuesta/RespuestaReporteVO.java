package finanmadrid.comun.dominio.buroCredito.autenticacion.elementosRespuesta;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class RespuestaReporteVO implements Serializable{
	private static final long serialVersionUID = 5067377135799593474L;
	
	private String numeroControlBuro;
	private Date fechaConsultaBuro;
	private NombreVO nombre;
	private String numeroControlReporte;
	private List<DomicilioVO> direcciones;
	private List<EmpleoVO> empleos;
	private List<CuentasVO> cuentas;
	private List<ConsultasEfectuadasVO> consultas;
	private List<HawkAlertHIVO> hawkAlerHI;
	private List<HawkAlertHRVO> hawkAlertHR;
	private List<ResumendelExpedienteVO> resumenes;
	private DeclaracionesdelConsumidorVO declaracion;
	private List<ScoreVO> scores;
	private List<ResumenCuentasVO> resumenCuentasPesos;
	private List<ResumenCuentasVO> resumenCuentasDolares;
	private List<ResumenCuentasVO> resumenCuentasUnidadesInversion;

	public List<ResumenCuentasVO> getResumenCuentasPesos() {
		return resumenCuentasPesos;
	}

	public void setResumenCuentasPesos(List<ResumenCuentasVO> resumenCuentasPesos) {
		this.resumenCuentasPesos = resumenCuentasPesos;
	}

	public List<ResumenCuentasVO> getResumenCuentasDolares() {
		return resumenCuentasDolares;
	}

	public void setResumenCuentasDolares(
			List<ResumenCuentasVO> resumenCuentasDolares) {
		this.resumenCuentasDolares = resumenCuentasDolares;
	}

	public List<ResumenCuentasVO> getResumenCuentasUnidadesInversion() {
		return resumenCuentasUnidadesInversion;
	}

	public void setResumenCuentasUnidadesInversion(
			List<ResumenCuentasVO> resumenCuentasUnidadesInversion) {
		this.resumenCuentasUnidadesInversion = resumenCuentasUnidadesInversion;
	}

	public RespuestaReporteVO() {
		super();
		 direcciones = new ArrayList<DomicilioVO>();
		 empleos = new ArrayList<EmpleoVO>();
		 cuentas = new ArrayList<CuentasVO>();
		 consultas = new ArrayList<ConsultasEfectuadasVO>();
		 hawkAlerHI = new ArrayList<HawkAlertHIVO>();
		 hawkAlertHR = new ArrayList<HawkAlertHRVO>();
		 resumenes = new ArrayList<ResumendelExpedienteVO>();
		 scores = new ArrayList<ScoreVO>();   
		 resumenCuentasPesos = new ArrayList<ResumenCuentasVO>();
		 resumenCuentasDolares = new ArrayList<ResumenCuentasVO>();
		 resumenCuentasUnidadesInversion = new ArrayList<ResumenCuentasVO>();
		 
	}

	public NombreVO getNombre() {
		return nombre;
	}

	public void setNombre(NombreVO nombre) {
		this.nombre = nombre;
	}

	public String getNumeroControlReporte() {
		return numeroControlReporte;
	}

	public void setNumeroControlReporte(String numeroControlReporte) {
		this.numeroControlReporte = numeroControlReporte;
	}

	public List<DomicilioVO> getDirecciones() {
		return direcciones;
	}

	public void setDirecciones(List<DomicilioVO> direcciones) {
		this.direcciones = direcciones;
	}

	public List<EmpleoVO> getEmpleos() {
		return empleos;
	}

	public void setEmpleos(List<EmpleoVO> empleos) {
		this.empleos = empleos;
	}

	public List<CuentasVO> getCuentas() {
		return cuentas;
	}

	public void setCuentas(List<CuentasVO> cuentas) {
		this.cuentas = cuentas;
	}

	public List<ConsultasEfectuadasVO> getConsultas() {
		return consultas;
	}

	public void setConsultas(List<ConsultasEfectuadasVO> consultas) {
		this.consultas = consultas;
	}

	public List<HawkAlertHIVO> getHawkAlerHI() {
		return hawkAlerHI;
	}

	public void setHawkAlerHI(List<HawkAlertHIVO> hawkAlerHI) {
		this.hawkAlerHI = hawkAlerHI;
	}

	public List<HawkAlertHRVO> getHawkAlertHR() {
		return hawkAlertHR;
	}

	public void setHawkAlertHR(List<HawkAlertHRVO> hawkAlertHR) {
		this.hawkAlertHR = hawkAlertHR;
	}

	public List<ResumendelExpedienteVO> getResumenes() {
		return resumenes;
	}

	public void setResumenes(List<ResumendelExpedienteVO> resumenes) {
		this.resumenes = resumenes;
	}

	public DeclaracionesdelConsumidorVO getDeclaracion() {
		return declaracion;
	}

	public void setDeclaracion(DeclaracionesdelConsumidorVO declaracion) {
		this.declaracion = declaracion;
	}

	public List<ScoreVO> getScores() {
		return scores;
	}

	public void setScores(List<ScoreVO> scores) {
		this.scores = scores;
	}

	/**
	 * @return the numeroControlBuro
	 */
	public String getNumeroControlBuro() {
		return numeroControlBuro;
	}

	/**
	 * @param numeroControlBuro the numeroControlBuro to set
	 */
	public void setNumeroControlBuro(String numeroControlBuro) {
		this.numeroControlBuro = numeroControlBuro;
	}

	/**
	 * @return the fechaConsultaBuro
	 */
	public Date getFechaConsultaBuro() {
		return fechaConsultaBuro;
	}

	/**
	 * @param fechaConsultaBuro the fechaConsultaBuro to set
	 */
	public void setFechaConsultaBuro(Date fechaConsultaBuro) {
		this.fechaConsultaBuro = fechaConsultaBuro;
	}
}
