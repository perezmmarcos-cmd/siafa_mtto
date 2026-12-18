package finanmadrid.forms.catalogos;

import java.util.ArrayList;
import java.util.List;

import org.apache.struts.upload.FormFile;
import org.fmm.archivos.carga.ArchivoCargado;
import org.fmm.archivos.carga.CargaArchivoErrores;

import finanmadrid.forms.Paginador;


/**
 * 
 * @author AMARROQUIN
 *
 */
public class DifiereMensualidadBatchForm extends CatalogosSiafaForm {

	private static final long serialVersionUID = 779256576779520252L;
	private static final String PAGE_PARAMETER = "d-3708444-p";

	private String mensajeExitoProceso;
	private String txtContratos;
	private FormFile archivoRechazados;
	private Long   idCargaArchivo;
	ArchivoCargado 	cargaArchivo;
	
	private String MesesDif; 
	private String FechaAplicacionDif;
	private String FechaInicioDif;
	private String FechaFinDif;
	
	private String mesesRecorrer;
	private String reciboRecorrer;
	
	private Integer numeroRecibo;
	private String FechaInicioAmortiza;
	private String FechaFinAmortiza;
	
	private Paginador attPagErrorescarga;
	
	private List<CargaArchivoErrores> detalleErroresList = new ArrayList<CargaArchivoErrores>();
	private String chkModConting;
	private String archivo;
	private boolean enviaFtp;
	private String operacion;
	private String txtSolicitud;
	private String txtRespuesta;
	
	private String txtIdOper;
	private String txtFechaInicio;
	private String txtMontoAFinanciar;
	private String txtNumeroRecibo;
	
	
	
	public String getTxtRespuesta() {
		return txtRespuesta;
	}

	public void setTxtRespuesta(String txtRespuesta) {
		this.txtRespuesta = txtRespuesta;
	}

	public String getTxtSolicitud() {
		return txtSolicitud;
	}

	public void setTxtSolicitud(String txtSolicitud) {
		this.txtSolicitud = txtSolicitud;
	}

	public String getOperacion() {
		return operacion;
	}

	public void setOperacion(String operacion) {
		this.operacion = operacion;
	}

	public String getMensajeExitoProceso() {
		return mensajeExitoProceso;
	}

	public void setMensajeExitoProceso(String mensajeExitoProceso) {
		this.mensajeExitoProceso = mensajeExitoProceso;
	}

	public String getTxtContratos() {
		return txtContratos;
	}

	public void setTxtContratos(String txtContratos) {
		this.txtContratos = txtContratos;
	}

	public FormFile getArchivoRechazados() {
		return archivoRechazados;
	}

	public void setArchivoRechazados(FormFile archivoRechazados) {
		this.archivoRechazados = archivoRechazados;
	}

	public Long getIdCargaArchivo() {
		return idCargaArchivo;
	}

	public void setIdCargaArchivo(Long idCargaArchivo) {
		this.idCargaArchivo = idCargaArchivo;
	}

	public Paginador getAttPagErrorescarga() {
		if (attPagErrorescarga == null){
			attPagErrorescarga = new Paginador(PAGE_PARAMETER);
		}
		return attPagErrorescarga;
	}

	public void setAttPagErrorescarga(Paginador attPagCatSolicitudes) {
		this.attPagErrorescarga = attPagCatSolicitudes;
	}

	public List<CargaArchivoErrores> getDetalleErroresList() {
		return detalleErroresList;
	}

	public void setDetalleErroresList(List<CargaArchivoErrores> detalleErroresList) {
		this.detalleErroresList = detalleErroresList;
	}

	public ArchivoCargado getCargaArchivo() {
		return cargaArchivo;
	}

	public void setCargaArchivo(ArchivoCargado cargaArchivo) {
		this.cargaArchivo = cargaArchivo;
	}

	public String getMesesDif() {
		return MesesDif;
	}

	public void setMesesDif(String mesesDif) {
		MesesDif = mesesDif;
	}

	public String getFechaAplicacionDif() {
		return FechaAplicacionDif;
	}

	public void setFechaAplicacionDif(String fechaAplicacionDif) {
		FechaAplicacionDif = fechaAplicacionDif;
	}

	public String getFechaInicioDif() {
		return FechaInicioDif;
	}

	public void setFechaInicioDif(String fechaInicioDif) {
		FechaInicioDif = fechaInicioDif;
	}

	public String getFechaFinDif() {
		return FechaFinDif;
	}

	public void setFechaFinDif(String fechaFinDif) {
		FechaFinDif = fechaFinDif;
	}

	public Integer getNumeroRecibo() {
		return numeroRecibo;
	}

	public void setNumeroRecibo(Integer numeroRecibo) {
		this.numeroRecibo = numeroRecibo;
	}

	public String getFechaFinAmortiza() {
		return FechaFinAmortiza;
	}

	public void setFechaFinAmortiza(String fechaFinAmortiza) {
		FechaFinAmortiza = fechaFinAmortiza;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public String getFechaInicioAmortiza() {
		return FechaInicioAmortiza;
	}

	public void setFechaInicioAmortiza(String fechaInicioAmortiza) {
		FechaInicioAmortiza = fechaInicioAmortiza;
	}

	public String getMesesRecorrer() {
		return mesesRecorrer;
	}

	public void setMesesRecorrer(String mesesRecorrer) {
		this.mesesRecorrer = mesesRecorrer;
	}

	public String getReciboRecorrer() {
		return reciboRecorrer;
	}

	public void setReciboRecorrer(String reciboRecorrer) {
		this.reciboRecorrer = reciboRecorrer;
	}

	public String getChkModConting() {
		return chkModConting;
	}

	public void setChkModConting(String chkModConting) {
		this.chkModConting = chkModConting;
	}

	public String getArchivo() {
		if(archivo==null)
			archivo= "Saldo";
		return archivo;
	}

	public void setArchivo(String archivo) {
		this.archivo = archivo;
	}

	public boolean isEnviaFtp() {
		return enviaFtp;
	}

	public void setEnviaFtp(boolean enviaFtp) {
		this.enviaFtp = enviaFtp;
	}

	public String getTxtIdOper() {
		return txtIdOper;
	}

	public void setTxtIdOper(String txtIdOper) {
		this.txtIdOper = txtIdOper;
	}

	public String getTxtFechaInicio() {
		return txtFechaInicio;
	}

	public void setTxtFechaInicio(String txtFechaInicio) {
		this.txtFechaInicio = txtFechaInicio;
	}

	public String getTxtMontoAFinanciar() {
		return txtMontoAFinanciar;
	}

	public void setTxtMontoAFinanciar(String txtMontoAFinanciar) {
		this.txtMontoAFinanciar = txtMontoAFinanciar;
	}

	public String getTxtNumeroRecibo() {
		return txtNumeroRecibo;
	}

	public void setTxtNumeroRecibo(String txtNumeroRecibo) {
		this.txtNumeroRecibo = txtNumeroRecibo;
	}


}
