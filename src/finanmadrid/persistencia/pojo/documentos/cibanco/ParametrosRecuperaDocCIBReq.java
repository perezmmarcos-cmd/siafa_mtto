package finanmadrid.persistencia.pojo.documentos.cibanco;

public class ParametrosRecuperaDocCIBReq implements java.io.Serializable {
	
	/**
	 * 
	 */
	
/**
	 * 
	 */
	private static final long serialVersionUID = 5403076320421568027L;
	/**
	 * 
	 */
	/**
	 * 
	 */
	//	private static final long serialVersionUID = -7465756220414278910L;
	/**
	 * 
	 */
//	{
Integer idNegocio;
String idDocPropio;


public ParametrosRecuperaDocCIBReq(String idDocPropio) {
	super();
	this.idNegocio=3;
	this.idDocPropio = idDocPropio;
}
public Integer getIdNegocio() {
	return idNegocio;
}
public void setIdNegocio(Integer idNegocio) {
	this.idNegocio = idNegocio;
}
public String getIdDocPropio() {
	return idDocPropio;
}
public void setIdDocPropio(String idDocPropio) {
	this.idDocPropio = idDocPropio;
}

	
}

