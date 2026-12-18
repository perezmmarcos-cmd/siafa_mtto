package finanmadrid.forms.cobranza.masivo;

import java.util.List;

import org.apache.struts.upload.FormFile;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.SqlConsultaFallidosCobranza;

@SuppressWarnings("serial")
public class PaseFallidoForm extends BaseForm   {
	private String mensajeExitoCarga;
	private FormFile archivoCobranza;
	
	private String nombreArchivoEntrada;
	private String fechaCreacionInicio;
	private String fechaCreacionFinal;
	
	private Long   idCargaArchivo;
	private String nombreArchivo;
	
	private List<ClaveDescripcion> lstPeriodos;
	private Long   cboPeriodo;
	private List<ClaveDescripcion> lstSubEstatus;
	private Long   cboSubEstatus;
	private String numeroContrato;
	private String txtNombre;
	private String txtPaterno;
	private String txtMaterno;
	private List<SqlConsultaFallidosCobranza> listaConsultaFallidos;
	private Long idProsOper;
	private Long idFallidosSubEstatus;
	
	public Long getIdFallidosSubEstatus() {
		return idFallidosSubEstatus;
	}

	public void setIdFallidosSubEstatus(Long idFallidosSubEstatus) {
		this.idFallidosSubEstatus = idFallidosSubEstatus;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public List<SqlConsultaFallidosCobranza> getListaConsultaFallidos() {
		return listaConsultaFallidos;
	}

	public void setListaConsultaFallidos(
			List<SqlConsultaFallidosCobranza> listaConsultaFallidos) {
		this.listaConsultaFallidos = listaConsultaFallidos;
	}

	public String getTxtNombre() {
		return txtNombre;
	}

	public void setTxtNombre(String txtNombre) {
		this.txtNombre = txtNombre;
	}

	public String getTxtPaterno() {
		return txtPaterno;
	}

	public void setTxtPaterno(String txtPaterno) {
		this.txtPaterno = txtPaterno;
	}

	public String getTxtMaterno() {
		return txtMaterno;
	}

	public void setTxtMaterno(String txtMaterno) {
		this.txtMaterno = txtMaterno;
	}

	public String getNumeroContrato() {
		return numeroContrato;
	}

	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}

	public List<ClaveDescripcion> getLstSubEstatus() {
		return lstSubEstatus;
	}

	public void setLstSubEstatus(List<ClaveDescripcion> lstSubEstatus) {
		this.lstSubEstatus = lstSubEstatus;
	}

	public Long getCboSubEstatus() {
		return cboSubEstatus;
	}

	public void setCboSubEstatus(Long cboSubEstatus) {
		this.cboSubEstatus = cboSubEstatus;
	}

	public List<ClaveDescripcion> getLstPeriodos() {
		return lstPeriodos;
	}

	public void setLstPeriodos(List<ClaveDescripcion> lstPeriodos) {
		this.lstPeriodos = lstPeriodos;
	}

	public Long getCboPeriodo() {
		return cboPeriodo;
	}

	public void setCboPeriodo(Long cboPeriodo) {
		this.cboPeriodo = cboPeriodo;
	}

	public FormFile getArchivoCobranza() {
		return archivoCobranza;
	}

	public void setArchivoCobranza(FormFile archivoCobranza) {
		this.archivoCobranza = archivoCobranza;
	}

	public String getMensajeExitoCarga() {
		return mensajeExitoCarga;
	}

	public void setMensajeExitoCarga(String mensajeExitoCarga) {
		this.mensajeExitoCarga = mensajeExitoCarga;
	}

	public String getNombreArchivoEntrada() {
		return nombreArchivoEntrada;
	}

	public void setNombreArchivoEntrada(String nombreArchivoEntrada) {
		this.nombreArchivoEntrada = nombreArchivoEntrada;
	}

	public String getFechaCreacionInicio() {
		return fechaCreacionInicio;
	}

	public void setFechaCreacionInicio(String fechaCreacionInicio) {
		this.fechaCreacionInicio = fechaCreacionInicio;
	}

	public String getFechaCreacionFinal() {
		return fechaCreacionFinal;
	}

	public void setFechaCreacionFinal(String fechaCreacionFinal) {
		this.fechaCreacionFinal = fechaCreacionFinal;
	}

	public Long getIdCargaArchivo() {
		return idCargaArchivo;
	}

	public void setIdCargaArchivo(Long idCargaArchivo) {
		this.idCargaArchivo = idCargaArchivo;
	}

	public String getNombreArchivo() {
		return nombreArchivo;
	}

	public void setNombreArchivo(String nombreArchivo) {
		this.nombreArchivo = nombreArchivo;
	}
	
}
