package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

public class SqlBuroAutenticadoDatos implements Serializable {
	private static final long serialVersionUID = 1L;

	private Long idProsOper;
	private Date fechaAutenticacion;
	private String numControlBC;
	private String cliente;
	private String rfCliente;

	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public Date getFechaAutenticacion() {
		return fechaAutenticacion;
	}
	public void setFechaAutenticacion(Date fechaAutenticacion) {
		this.fechaAutenticacion = fechaAutenticacion;
	}
	public String getNumControlBC() {
		return numControlBC;
	}
	public void setNumControlBC(String numControlBC) {
		this.numControlBC = numControlBC;
	}
	public String getCliente() {
		return cliente;
	}
	public void setCliente(String cliente) {
		this.cliente = cliente;
	}
	public String getRfCliente() {
		return rfCliente;
	}
	public void setRfCliente(String rfCliente) {
		this.rfCliente = rfCliente;
	}

}
