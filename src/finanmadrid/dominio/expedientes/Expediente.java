package finanmadrid.dominio.expedientes;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class Expediente {

	private String idDoc;
	private String nombreArchivo;
	private String extension;
	private String categoria;
	private byte[] contenido;
	
	public Expediente() {
		super();
	}

	public Expediente(String idDoc, String nombreArchivo, String extension, String categoria, byte[] contenido) {
		super();
		this.idDoc = idDoc;
		this.nombreArchivo = nombreArchivo;
		this.extension = extension;
		this.categoria = categoria;
		this.contenido = contenido;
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

	public String getExtension() {
		return extension;
	}

	public void setExtension(String extension) {
		this.extension = extension;
	}

	public String getCategoria() {
		return categoria;
	}

	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}

	public byte[] getContenido() {
		return contenido;
	}

	public void setContenido(byte[] contenido) {
		this.contenido = contenido;
	}
	
}
