package finanmadrid.forms.cobranza.masivo;

import org.apache.struts.upload.FormFile;

import finanmadrid.forms.BaseForm;

@SuppressWarnings("serial")
public class MasivoGestionesCobranzaForm extends BaseForm  {
	private String mensajeExitoCarga;
	private FormFile archivoCobranza;
	
	private String nombreArchivoEntrada;
	private String fechaCreacionInicio;
	private String fechaCreacionFinal;
	
	private Long   idCargaArchivo;
	private String nombreArchivo;
	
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
