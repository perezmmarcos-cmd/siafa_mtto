package finanmadrid.persistencia.pojo.documentos.cibanco;

public class RecuperaDocCIBResp implements java.io.Serializable {
	
	/**
	 * 
	 */
	
/**
	 * 
	 */
	private static final long serialVersionUID = -5751624576777557942L;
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
	Integer error;
	String archivo;
	String msg;
	String nombreArchivo;
	
	public Integer getError() {
		return error;
	}
	public void setError(Integer error) {
		this.error = error;
	}
	public String getArchivo() {
		return archivo;
	}
	public void setArchivo(String archivo) {
		this.archivo = archivo;
	}
	public String getMsg() {
		return msg;
	}
	public void setMsg(String msg) {
		this.msg = msg;
	}
	public String getNombreArchivo() {
		return nombreArchivo;
	}
	public void setNombreArchivo(String nombreArchivo) {
		this.nombreArchivo = nombreArchivo;
	}	
	
	
}

