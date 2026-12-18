package finanmadrid.persistencia.pojo.pucBuc;

import java.util.List;


public class DatosDocumentoPucResp implements java.io.Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 9150831138282631125L;
	public DatosDocumentoPucResp() {
	
		// TODO Auto-generated constructor stub
	}
	
	ErrorPuc error;
	boolean status;
	Integer timeUpdated;
	List <ResultDatosDocumento> result;
	
	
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
	public DatosDocumentoPucResp(ErrorPuc error, boolean status,
			Integer timeUpdated, List<ResultDatosDocumento> result) {
		super();
		this.error = error;
		this.status = status;
		this.timeUpdated = timeUpdated;
		this.result = result;
	}
	public List<ResultDatosDocumento> getResult() {
		return result;
	}
	public void setResult(List<ResultDatosDocumento> result) {
		this.result = result;
	}
	
	
	
	
}


