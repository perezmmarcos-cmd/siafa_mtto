package finanmadrid.forms.comision;

import org.apache.struts.upload.FormFile;

import finanmadrid.forms.BaseForm;

@SuppressWarnings("serial")
public class CargaMasivaComisionistasForm extends BaseForm  {
	private String mensajeExitoCarga;
	private String mensajeExitoCargaCatalogo;
	private FormFile archivoPagoComisionistas;
	private FormFile archivoCatalogoComisionistas;
	
	private String nombreArchivoEntrada;
	private String fechaCreacionInicio;
	private String fechaCreacionFinal;
	
	private Long   idCargaArchivo;
	private String nombreArchivo;
	
	public FormFile getArchivoCatalogoComisionistas() {
		return archivoCatalogoComisionistas;
	}

	public void setArchivoCatalogoComisionistas(
			FormFile archivoCatalogoComisionistas) {
		this.archivoCatalogoComisionistas = archivoCatalogoComisionistas;
	}

	public FormFile getArchivoPagoComisionistas() {
		return archivoPagoComisionistas;
	}

	public void setArchivoPagoComisionistas(FormFile archivoPagoComisionistas) {
		this.archivoPagoComisionistas = archivoPagoComisionistas;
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

	public String getMensajeExitoCargaCatalogo() {
		return mensajeExitoCargaCatalogo;
	}

	public void setMensajeExitoCargaCatalogo(String mensajeExitoCargaCatalogo) {
		this.mensajeExitoCargaCatalogo = mensajeExitoCargaCatalogo;
	}
	
}
