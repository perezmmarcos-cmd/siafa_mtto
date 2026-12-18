package finanmadrid.persistencia.pojo.documentos.cibanco;

public class ParametrosListaDocsCIBReq implements java.io.Serializable {
	
	/**
	 * 
	 */
	
/**
	 * 
	 */
	private static final long serialVersionUID = -5610175479316311266L;
	/**
	 * 
	 */
	//	private static final long serialVersionUID = -7465756220414278910L;
	/**
	 * 
	 */
//	{
Integer idNegocio;
String idSolicitud;
public Integer getIdNegocio() {
	return idNegocio;
}
public void setIdNegocio(Integer idNegocio) {
	this.idNegocio = idNegocio;
}
public String getIdSolicitud() {
	return idSolicitud;
}
public void setIdSolicitud(String idSolicitud) {
	this.idSolicitud = idSolicitud;
}

public ParametrosListaDocsCIBReq(String idSolicitud) {
	super();
	this.idNegocio=3;
	this.idSolicitud = idSolicitud;
}


	
}

