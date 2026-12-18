package finanmadrid.persistencia.pojo.pucBuc;

import java.util.List;

public class DatosClientePucResp implements java.io.Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 9150831138282631125L;
	public DatosClientePucResp() {
	
		// TODO Auto-generated constructor stub
	}
	
	ErrorPuc error;
	boolean status;
	Integer timeUpdated;
	List <ResultDatosCliente> result;
	
	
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
	public List<ResultDatosCliente> getResult() {
		return result;
	}
	public void setResult(List<ResultDatosCliente> result) {
		this.result = result;
	}
	
}


