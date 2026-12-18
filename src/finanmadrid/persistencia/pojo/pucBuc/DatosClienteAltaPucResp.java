package finanmadrid.persistencia.pojo.pucBuc;

import java.util.List;

public class DatosClienteAltaPucResp implements java.io.Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 9150831138282631125L;
	public DatosClienteAltaPucResp() {
	
		// TODO Auto-generated constructor stub
	}
	
	ErrorPuc error;
	boolean status;
	Integer timeUpdated;
	ResultDatosAltaCliente result;
	
	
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
	public ResultDatosAltaCliente getResult() {
		return result;
	}
	public void setResult(ResultDatosAltaCliente result) {
		this.result = result;
	}
	
	
}


