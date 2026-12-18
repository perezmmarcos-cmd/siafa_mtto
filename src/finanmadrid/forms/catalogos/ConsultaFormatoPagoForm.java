package finanmadrid.forms.catalogos;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.forms.procesos.ProcesosSiafaForm;
import finanmadrid.persistencia.pojo.CatNivel1;
import finanmadrid.persistencia.pojo.FmatfTBitacoraFormatopago;
import finanmadrid.persistencia.pojo.FmatfTCatRechazos;
import finanmadrid.persistencia.pojo.SqlFormatoPago;
import finanmadrid.persistencia.pojo.wfSeguimiento.SQLBitacoraSeguimiento;

@SuppressWarnings("serial")
public class ConsultaFormatoPagoForm extends ProcesosSiafaForm {
	
	private String contrato;
	private String cliente;
	private boolean pagado;
	
	private String 	pathReporte;
	private String  nombreArchivoRepo;
	private boolean generaArchivo;
	private Long  	idProsOper;
	private String	verPerfil;
	
	private List<SqlFormatoPago> lstConsultaUsuarios = new ArrayList<SqlFormatoPago>();
	
	private List<CatNivel1> lstOficina = new ArrayList<CatNivel1>();
	
	private Long cboOficina;
	private String observacion;
	private List<FmatfTCatRechazos> lstRechazos = new ArrayList<FmatfTCatRechazos>();
	private List<FmatfTBitacoraFormatopago> lstRechazosObs = new ArrayList<FmatfTBitacoraFormatopago>();
	
	private Long cboRechazo;
	private String mensaje;
	private String motivo;
	private String observacionMotivo;
	private boolean	mostrarBotonSeg;
	private String mensajePr;
	
	private Long[] solicitudesArray;
	
	private String mensajeExitoProceso;
	private boolean enFormalizacion;
	private String txtRespuesta;
	private String mensajePuc;
	private String mostrarRepetitivos;
	private String mostrarAsesor;
	
	public String getMensajePuc() {
		return mensajePuc;
	}

	public void setMensajePuc(String mensajePuc) {
		this.mensajePuc = mensajePuc;
	}
	
	public String getTxtRespuesta() {
		return txtRespuesta;
	}

	public void setTxtRespuesta(String txtRespuesta) {
		this.txtRespuesta = txtRespuesta;
	}

	public boolean isEnFormalizacion() {
		return enFormalizacion;
	}

	public void setEnFormalizacion(boolean enFormalizacion) {
		this.enFormalizacion = enFormalizacion;
	}

	public String getMensajeExitoProceso() {
		return mensajeExitoProceso;
	}

	public void setMensajeExitoProceso(String mensajeExitoProceso) {
		this.mensajeExitoProceso = mensajeExitoProceso;
	}

	public String getMensajePr() {
		return mensajePr;
	}

	public void setMensajePr(String mensajePr) {
		this.mensajePr = mensajePr;
	}

	public String getContrato() {
		return contrato;
	}

	public void setContrato(String contrato) {
		this.contrato = contrato;
	}

	/*nueva seccion*/
	private List <SQLBitacoraSeguimiento> lstSeguimiento = new ArrayList<SQLBitacoraSeguimiento>();
	/*nueva seccion*/
	
	
	public String getVerPerfil() {
		return verPerfil;
	}

	public void setVerPerfil(String verPerfil) {
		this.verPerfil = verPerfil;
	}

	public boolean isGeneraArchivo() {
		return generaArchivo;
	}

	public void setGeneraArchivo(boolean generaArchivo) {
		this.generaArchivo = generaArchivo;
	}

	public String getPathReporte() {
		return pathReporte;
	}

	public void setPathReporte(String pathReporte) {
		this.pathReporte = pathReporte;
	}

	public String getNombreArchivoRepo() {
		return nombreArchivoRepo;
	}

	public void setNombreArchivoRepo(String nombreArchivoRepo) {
		this.nombreArchivoRepo = nombreArchivoRepo;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public List<SqlFormatoPago> getLstConsultaUsuarios() {
		return lstConsultaUsuarios;
	}

	public void setLstConsultaUsuarios(List<SqlFormatoPago> lstConsultaUsuarios) {
		this.lstConsultaUsuarios = lstConsultaUsuarios;
	}

	public List<CatNivel1> getLstOficina() {
		return lstOficina;
	}

	public void setLstOficina(List<CatNivel1> lstOficina) {
		this.lstOficina = lstOficina;
	}

	public Long getCboOficina() {
		return cboOficina;
	}

	public void setCboOficina(Long cboOficina) {
		this.cboOficina = cboOficina;
	}

	public String getObservacion() {
		return observacion;
	}

	public void setObservacion(String observacion) {
		this.observacion = observacion;
	}

	public List<FmatfTCatRechazos> getLstRechazos() {
		return lstRechazos;
	}

	public void setLstRechazos(List<FmatfTCatRechazos> lstRechazos) {
		this.lstRechazos = lstRechazos;
	}

	public Long getCboRechazo() {
		return cboRechazo;
	}

	public void setCboRechazo(Long cboRechazo) {
		this.cboRechazo = cboRechazo;
	}

	public String getMensaje() {
		return mensaje;
	}

	public void setMensaje(String mensaje) {
		this.mensaje = mensaje;
	}

	public String getMotivo() {
		return motivo;
	}

	public void setMotivo(String motivo) {
		this.motivo = motivo;
	}

	public String getObservacionMotivo() {
		return observacionMotivo;
	}

	public void setObservacionMotivo(String observacionMotivo) {
		this.observacionMotivo = observacionMotivo;
	}

	public List<FmatfTBitacoraFormatopago> getLstRechazosObs() {
		return lstRechazosObs;
	}

	public void setLstRechazosObs(List<FmatfTBitacoraFormatopago> lstRechazosObs) {
		this.lstRechazosObs = lstRechazosObs;
	}

	public List<SQLBitacoraSeguimiento> getLstSeguimiento() {
		return lstSeguimiento;
	}

	public void setLstSeguimiento(List<SQLBitacoraSeguimiento> lstSeguimiento) {
		this.lstSeguimiento = lstSeguimiento;
	}

	public boolean isMostrarBotonSeg() {
		return mostrarBotonSeg;
	}

	public void setMostrarBotonSeg(boolean mostrarBotonSeg) {
		this.mostrarBotonSeg = mostrarBotonSeg;
	}

	public String getCliente() {
		return cliente;
	}

	public void setCliente(String cliente) {
		this.cliente = cliente;
	}

	public boolean isPagado() {
		return pagado;
	}

	public void setPagado(boolean pagado) {
		this.pagado = pagado;
	}

	public Long[] getSolicitudesArray() {
		return solicitudesArray;
	}

	public void setSolicitudesArray(Long[] solicitudesArray) {
		this.solicitudesArray = solicitudesArray;
	}

	public String getMostrarRepetitivos() {
		return mostrarRepetitivos;
	}

	public void setMostrarRepetitivos(String mostrarRepetitivos) {
		this.mostrarRepetitivos = mostrarRepetitivos;
	}

	public String getMostrarAsesor() {
		return mostrarAsesor;
	}

	public void setMostrarAsesor(String mostrarAsesor) {
		this.mostrarAsesor = mostrarAsesor;
	}

	
}
