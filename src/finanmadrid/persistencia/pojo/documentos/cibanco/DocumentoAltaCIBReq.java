package finanmadrid.persistencia.pojo.documentos.cibanco;

public class DocumentoAltaCIBReq implements java.io.Serializable {
	
	/**
	 * 
	 */
	
/**
	 * 
	 */
	private static final long serialVersionUID = 2406791584666302047L;
	//	private static final long serialVersionUID = -7465756220414278910L;
	/**
	 * 
	 */
//	{
Integer idNegocio;
String idCliente;
String cveDoc;
//Integer tipoDoc;
String idSolicitud;
String observacion;
//String fchDocto;
//String fchVencim;
String nombreArchivo;
String usuarioMod;
String extenArchivo;
String archivo;//":"JVBERi0xLjYKJeLjz9MKMSAwIG9iago8…”
//} 
public Integer getIdNegocio() {
	return idNegocio;
}
public void setIdNegocio(Integer idNegocio) {
	this.idNegocio = idNegocio;
}
public String getIdCliente() {
	return idCliente;
}
public void setIdCliente(String idCliente) {
	this.idCliente = idCliente;
}
public String getCveDoc() {
	return cveDoc;
}
public void setCveDoc(String cveDoc) {
	this.cveDoc = cveDoc;
}

public String getIdSolicitud() {
	return idSolicitud;
}
public void setIdSolicitud(String idSolicitud) {
	this.idSolicitud = idSolicitud;
}
public String getObservacion() {
	return observacion;
}
public void setObservacion(String observacion) {
	this.observacion = observacion;
}
//public String getFchDocto() {
//	return fchDocto;
//}
//public void setFchDocto(String fchDocto) {
//	this.fchDocto = fchDocto;
//}
//public String getFchVencim() {
//	return fchVencim;
//}
//public void setFchVencim(String fchVencim) {
//	this.fchVencim = fchVencim;
//}
public String getNombreArchivo() {
	return nombreArchivo;
}
public void setNombreArchivo(String nombreArchivo) {
	this.nombreArchivo = nombreArchivo;
}
public String getUsuarioMod() {
	return usuarioMod;
}
public void setUsuarioMod(String usuarioMod) {
	this.usuarioMod = usuarioMod;
}
public String getExtenArchivo() {
	return extenArchivo;
}
public void setExtenArchivo(String extenArchivo) {
	this.extenArchivo = extenArchivo;
}
public String getArchivo() {
	return archivo;
}
public void setArchivo(String archivo) {
	this.archivo = archivo;
}
	
	
}

