package finanmadrid.persistencia.pojo.documentos.cibanco;

public class DocumentoAltaCIBResp implements java.io.Serializable {
	
	/**
	 * 
	 */
	
/**
	 * 
	 */
	private static final long serialVersionUID = -8234064339914863567L;
	/**
	 * 
	 */
	//	private static final long serialVersionUID = -7465756220414278910L;
	/**
	 * 
	 */
	Integer error;
	String idPuc;
	String msg;
	public Integer getError() {
		return error;
	}
	public void setError(Integer error) {
		this.error = error;
	}
	public String getIdPuc() {
		return idPuc;
	}
	public void setIdPuc(String idPuc) {
		this.idPuc = idPuc;
	}
	public String getMsg() {
		return msg;
	}
	public void setMsg(String msg) {
		this.msg = msg;
	}
	
	
	
	
}

