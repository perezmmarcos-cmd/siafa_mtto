package finanmadrid.persistencia.pojo.pucBuc;

import java.util.List;


public class DatosContenidoDocPucResp implements java.io.Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 9150831138282631125L;
	public DatosContenidoDocPucResp() {
	
		// TODO Auto-generated constructor stub
	}
	
	ErrorPuc error;
	boolean status;
	Integer timeUpdated;
	String result;
	
	
	public ErrorPuc getError() {
		return error;
	}
	public void setError(ErrorPuc error) {
		this.error = error;
	}
	public boolean isStatus() {
		return status;
	}
	public void setStatus(boolean status) {
		this.status = status;
	}
	public Integer getTimeUpdated() {
		return timeUpdated;
	}
	public void setTimeUpdated(Integer timeUpdated) {
		this.timeUpdated = timeUpdated;
	}
	public DatosContenidoDocPucResp(ErrorPuc error, boolean status,
			Integer timeUpdated, String result) {
		super();
		this.error = error;
		this.status = status;
		this.timeUpdated = timeUpdated;
		this.result = result;
	}
	public String getResult() {
		return result;
	}
	public void setResult(String result) {
		this.result = result;
	}
	
	
	
	
}


