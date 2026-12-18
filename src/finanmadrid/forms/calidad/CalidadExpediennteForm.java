package finanmadrid.forms.calidad;

import java.util.ArrayList;
import java.util.List;

import org.apache.struts.upload.FormFile;

import finanmadrid.beans.consulta.DocumentumFormateadoBean;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.FmatfTCatExpedientes;

public class CalidadExpediennteForm extends BaseForm {
	private static final long serialVersionUID = 1L;
	
	private Long idProsOper;
	private List<ClaveDescripcion> listaEstatusCalidad;
	private Long comboEstatusCalidad;
	private Long comboOficina;
	private List<ClaveDescripcion> listaOficina;
	private String fechaCapturaInicio;
	private String fechaCapturaFinal;
	private List<ClaveDescripcion> calidadList;
	
	private String numeroContrato;
	private List<DocumentumFormateadoBean> listFormateado = new ArrayList<DocumentumFormateadoBean>();

	private String idDoc;
	private String nombreArchivo;
	private FormFile fileArchivo;
	private String cboTipoDocumento;
	private String mensajeGuardadoArchivo;
	private List<FmatfTCatExpedientes> listTipoDocumento = new ArrayList<FmatfTCatExpedientes>();
	private String mensajeExpedienteValido;
	
	
	public String getMensajeExpedienteValido() {
		return mensajeExpedienteValido;
	}

	public void setMensajeExpedienteValido(String mensajeExpedienteValido) {
		this.mensajeExpedienteValido = mensajeExpedienteValido;
	}

	public List<FmatfTCatExpedientes> getListTipoDocumento() {
		return listTipoDocumento;
	}

	public void setListTipoDocumento(List<FmatfTCatExpedientes> listTipoDocumento) {
		this.listTipoDocumento = listTipoDocumento;
	}

	
	public String getMensajeGuardadoArchivo() {
		return mensajeGuardadoArchivo;
	}

	public void setMensajeGuardadoArchivo(String mensajeGuardadoArchivo) {
		this.mensajeGuardadoArchivo = mensajeGuardadoArchivo;
	}

	public String getCboTipoDocumento() {
		return cboTipoDocumento;
	}

	public void setCboTipoDocumento(String cboTipoDocumento) {
		this.cboTipoDocumento = cboTipoDocumento;
	}

	public FormFile getFileArchivo() {
		return fileArchivo;
	}

	public void setFileArchivo(FormFile fileArchivo) {
		this.fileArchivo = fileArchivo;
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

	public List<DocumentumFormateadoBean> getListFormateado() {
		if(listFormateado==null){
			listFormateado = new ArrayList<DocumentumFormateadoBean>();
		}
		return listFormateado;
	}

	public void setListFormateado(List<DocumentumFormateadoBean> listFormateado) {
		this.listFormateado = listFormateado;
	}
	
	public String getNumeroContrato() {
		return numeroContrato;
	}
	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}
	public List<ClaveDescripcion> getCalidadList() {
		return calidadList;
	}
	public void setCalidadList(List<ClaveDescripcion> calidadList) {
		if(calidadList == null){
			calidadList = new ArrayList<ClaveDescripcion>();
		}
		this.calidadList = calidadList;
	}
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public List<ClaveDescripcion> getListaEstatusCalidad() {
		if(listaEstatusCalidad == null){
			listaEstatusCalidad = new ArrayList<ClaveDescripcion>();
		}
		return listaEstatusCalidad;
	}
	public void setListaEstatusCalidad(List<ClaveDescripcion> listaEstatusCalidad) {
		this.listaEstatusCalidad = listaEstatusCalidad;
	}
	public Long getComboEstatusCalidad() {
		return comboEstatusCalidad;
	}
	public void setComboEstatusCalidad(Long comboEstatusCalidad) {
		this.comboEstatusCalidad = comboEstatusCalidad;
	}
	public Long getComboOficina() {
		return comboOficina;
	}
	public void setComboOficina(Long comboOficina) {
		this.comboOficina = comboOficina;
	}
	public List<ClaveDescripcion> getListaOficina() {
		if(listaOficina == null){
			listaOficina = new ArrayList<ClaveDescripcion>();
		}
		return listaOficina;
	}
	public void setListaOficina(List<ClaveDescripcion> listaOficina) {
		this.listaOficina = listaOficina;
	}
	public String getFechaCapturaInicio() {
		return fechaCapturaInicio;
	}
	public void setFechaCapturaInicio(String fechaCapturaInicio) {
		this.fechaCapturaInicio = fechaCapturaInicio;
	}
	public String getFechaCapturaFinal() {
		return fechaCapturaFinal;
	}
	public void setFechaCapturaFinal(String fechaCapturaFinal) {
		this.fechaCapturaFinal = fechaCapturaFinal;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	

}