package finanmadrid.forms.consulta;

import java.util.ArrayList;
import java.util.List;

import org.apache.struts.upload.FormFile;

import finanmadrid.beans.consulta.DocumentumFormateadoBean;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.FmatfTCatExpedientes;
import finanmadrid.persistencia.pojo.VwClientesProspecto;

public class ConsultaDocumForm extends BaseForm implements ValueObject {
	
	private static final long serialVersionUID = -4088327704588950729L;
	
	private Long idUsuario;
	private String idProsOper;
	
	private VwClientesProspecto cliente;
	private FormFile fileArchivo;
	private String cboTipoDocumento;
	private String message = "";
	private String okMessage = "";
	private String mensajeBloqueoExpediente = "";	
	private String numeroContrato;
	private String controlValidaExpedientes;
	private String mensajeExpedienteValido;
	
	private String controlCambioEstatus;
	private boolean enFormalizacion;
	
	private String mensajeCambioEstatus;
	private String mensajeValidacionPld;	
	private String idDoc;
	private String nombreArchivo;
	
	private boolean muestraBotonRegresar;
	private String mensajeGuardadoArchivo;
	private String nombre;
	private String categoria;
	private String fechaCreacion;
	
	private String mensajeEstudioSocioeconomico;

	private List<DocumentumFormateadoBean> listFormateado = new ArrayList<DocumentumFormateadoBean>();
	private List<FmatfTCatExpedientes> listTipoDocumento = new ArrayList<FmatfTCatExpedientes>();
	
	private String mensajeExitoProceso;
	private String txtRespuesta;
	
	private String mensajePuc;
	private String controlProspectoPuc;
	private String mensajeServidorExpedientes;
	private String cuentaCompletaAuto;
	private Boolean mostrarAgencia;
	private Boolean mostrarMecanismoDocumentos;
	private String  idSolicitudes;
	private Boolean mostrarMasivoZip;
	
	public Boolean getMostrarMasivoZip() {
		return mostrarMasivoZip;
	}

	public void setMostrarMasivoZip(Boolean mostrarMasivoZip) {
		this.mostrarMasivoZip = mostrarMasivoZip;
	}

	public String getIdSolicitudes() {
		return idSolicitudes;
	}

	public void setIdSolicitudes(String idSolicitudes) {
		this.idSolicitudes = idSolicitudes;
	}

	public String getMensajeServidorExpedientes() {
		return mensajeServidorExpedientes;
	}

	public void setMensajeServidorExpedientes(String mensajeServidorExpedientes) {
		this.mensajeServidorExpedientes = mensajeServidorExpedientes;
	}

	public String getControlProspectoPuc() {
		return controlProspectoPuc;
	}

	public void setControlProspectoPuc(String controlProspectoPuc) {
		this.controlProspectoPuc = controlProspectoPuc;
	}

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
	
	
	public String getMensajeExitoProceso() {
		return mensajeExitoProceso;
	}

	public void setMensajeExitoProceso(String mensajeExitoProceso) {
		this.mensajeExitoProceso = mensajeExitoProceso;
	}

	public void setIdUsuario(Long idUsuario) {
		this.idUsuario = idUsuario;
	}

	public void setIdProsOper(String idProsOper) {
		this.idProsOper = idProsOper;
	}
	
	public String getIdProsOper() {
		return idProsOper;
	}

	public Long getIdUsuario() {
		return idUsuario;
	}

	public VwClientesProspecto getCliente() {
		return cliente;
	}

	public void setCliente(VwClientesProspecto cliente) {
		this.cliente = cliente;
	}

	public FormFile getFileArchivo() {
		return fileArchivo;
	}

	public void setFileArchivo(FormFile fileArchivo) {
		this.fileArchivo = fileArchivo;
	}

	public String getCboTipoDocumento() {
		return cboTipoDocumento;
	}

	public void setCboTipoDocumento(String cboTipoDocumento) {
		this.cboTipoDocumento = cboTipoDocumento;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getOkMessage() {
		return okMessage;
	}

	public void setOkMessage(String okMessage) {
		this.okMessage = okMessage;
	}

	public List<DocumentumFormateadoBean> getListFormateado() {
		return listFormateado;
	}

	public void setListFormateado(List<DocumentumFormateadoBean> listFormateado) {
		this.listFormateado = listFormateado;
	}

	public String getMensajeBloqueoExpediente() {
		return mensajeBloqueoExpediente;
	}

	public void setMensajeBloqueoExpediente(String mensajeBloqueoExpediente) {
		this.mensajeBloqueoExpediente = mensajeBloqueoExpediente;
	}

	public List<FmatfTCatExpedientes> getListTipoDocumento() {
		return listTipoDocumento;
	}

	public void setListTipoDocumento(List<FmatfTCatExpedientes> listTipoDocumento) {
		this.listTipoDocumento = listTipoDocumento;
	}

	public String getNumeroContrato() {
		return numeroContrato;
	}

	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}

	public String getControlValidaExpedientes() {
		return controlValidaExpedientes;
	}

	public void setControlValidaExpedientes(String controlValidaExpedientes) {
		this.controlValidaExpedientes = controlValidaExpedientes;
	}

	public String getMensajeExpedienteValido() {
		return mensajeExpedienteValido;
	}

	public void setMensajeExpedienteValido(String mensajeExpedienteValido) {
		this.mensajeExpedienteValido = mensajeExpedienteValido;
	}

	public String getControlCambioEstatus() {
		return controlCambioEstatus;
	}

	public void setControlCambioEstatus(String controlCambioEstatus) {
		this.controlCambioEstatus = controlCambioEstatus;
	}

	public String getMensajeCambioEstatus() {
		return mensajeCambioEstatus;
	}

	public void setMensajeCambioEstatus(String mensajeCambioEstatus) {
		this.mensajeCambioEstatus = mensajeCambioEstatus;
	}

	public String getMensajeValidacionPld() {
		return mensajeValidacionPld;
	}

	public void setMensajeValidacionPld(String mensajeValidacionPld) {
		this.mensajeValidacionPld = mensajeValidacionPld;
	}

	public String getIdDoc() {
		return idDoc;
	}

	public void setIdDoc(String idDoc) {
		this.idDoc = idDoc;
	}

	public String getNombreArchivo() {
		return nombreArchivo;
	}

	public void setNombreArchivo(String nombreArchivo) {
		this.nombreArchivo = nombreArchivo;
	}

	public boolean isMuestraBotonRegresar() {
		return muestraBotonRegresar;
	}

	public void setMuestraBotonRegresar(boolean muestraBotonRegresar) {
		this.muestraBotonRegresar = muestraBotonRegresar;
	}

	public String getMensajeGuardadoArchivo() {
		return mensajeGuardadoArchivo;
	}

	public void setMensajeGuardadoArchivo(String mensajeGuardadoArchivo) {
		this.mensajeGuardadoArchivo = mensajeGuardadoArchivo;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getCategoria() {
		return categoria;
	}

	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}

	public String getMensajeEstudioSocioeconomico() {
		return mensajeEstudioSocioeconomico;
	}

	public void setMensajeEstudioSocioeconomico(String mensajeEstudioSocioeconomico) {
		this.mensajeEstudioSocioeconomico = mensajeEstudioSocioeconomico;
	}

	public boolean isEnFormalizacion() {
		return enFormalizacion;
	}

	public void setEnFormalizacion(boolean enFormalizacion) {
		this.enFormalizacion = enFormalizacion;
	}

	
	
	public String getCuentaCompletaAuto() {
		return cuentaCompletaAuto;
	}

	public void setCuentaCompletaAuto(String cuentaCompletaAuto) {
		this.cuentaCompletaAuto = cuentaCompletaAuto;
	}
	
	

	public Boolean getMostrarAgencia() {
		return mostrarAgencia;
	}

	public void setMostrarAgencia(Boolean mostrarAgencia) {
		this.mostrarAgencia = mostrarAgencia;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public String getFechaCreacion() {
		return fechaCreacion;
	}

	public void setFechaCreacion(String fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}
	
	public Boolean getMostrarMecanismoDocumentos() {
		return mostrarMecanismoDocumentos;
	}

	public void setMostrarMecanismoDocumentos(Boolean mostrarMecanismoDocumentos) {
		this.mostrarMecanismoDocumentos = mostrarMecanismoDocumentos;
	}

}