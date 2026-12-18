package finanmadrid.forms.procesos.renovacionSeguros;

import java.util.List;

import org.apache.struts.upload.FormFile;
import org.fmm.archivos.carga.ArchivoCargado;

import finanmadrid.forms.BaseForm;

public class RenovacionesSegurosForm extends BaseForm{
	private static final long serialVersionUID = 1L;

	private String   nombreArchivo;
	private FormFile archivoRenovaciones;
	private FormFile archivoRenovacionesRetro;
	private Long 	 comboCargaArchivo;
	private String   nombreArchivoEntrada;
	private String   fechaCreacionInicio = "";
	private String   fechaCreacionFinal = "";
	private String 	 fechaCreacionRetro = "";
	private String   mensajeExitoCarga = "";
	private List<ArchivoCargado> listaCargaArchivo;
	private boolean validaPeriodo = false;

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

	public String getNombreArchivoEntrada() {
		return nombreArchivoEntrada;
	}

	public void setNombreArchivoEntrada(String nombreArchivoEntrada) {
		this.nombreArchivoEntrada = nombreArchivoEntrada;
	}

	public List<ArchivoCargado> getListaCargaArchivo() {
		return listaCargaArchivo;
	}

	public void setListaCargaArchivo(List<ArchivoCargado> listaCargaArchivo) {
		this.listaCargaArchivo = listaCargaArchivo;
	}

	public Long getComboCargaArchivo() {
		return comboCargaArchivo;
	}

	public void setComboCargaArchivo(Long comboCargaArchivo) {
		this.comboCargaArchivo = comboCargaArchivo;
	}

	public FormFile getArchivoRenovaciones() {
		return archivoRenovaciones;
	}

	public void setArchivoRenovaciones(FormFile archivoRenovaciones) {
		this.archivoRenovaciones = archivoRenovaciones;
	}

	public String getNombreArchivo() {
		return nombreArchivo;
	}

	public void setNombreArchivo(String nombreArchivo) {
		this.nombreArchivo = nombreArchivo;
	}

	public String getMensajeExitoCarga() {
		return mensajeExitoCarga;
	}

	public void setMensajeExitoCarga(String mensajeExitoCarga) {
		this.mensajeExitoCarga = mensajeExitoCarga;
	}

	public boolean isValidaPeriodo() {
		return validaPeriodo;
	}

	public void setValidaPeriodo(boolean validaPeriodo) {
		this.validaPeriodo = validaPeriodo;
	}

	public FormFile getArchivoRenovacionesRetro() {
		return archivoRenovacionesRetro;
	}

	public void setArchivoRenovacionesRetro(FormFile archivoRenovacionesRetro) {
		this.archivoRenovacionesRetro = archivoRenovacionesRetro;
	}

	public String getFechaCreacionRetro() {
		return fechaCreacionRetro;
	}

	public void setFechaCreacionRetro(String fechaCreacionRetro) {
		this.fechaCreacionRetro = fechaCreacionRetro;
	}	
	
	
}
