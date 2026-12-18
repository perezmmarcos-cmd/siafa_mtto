package finanmadrid.dominio.servicios.wsRest.pojo;

import java.io.Serializable;
import java.util.List;

import finanmadrid.persistencia.pojo.VwConsultaEstadoCuenta;

public class EstadoCuentaRes implements Serializable {
	private static final long serialVersionUID = 764742220145095584L;

	List<VwConsultaEstadoCuenta> listaEdoCuenta;
	
	public EstadoCuentaRes() {
		super();
	}


	public List<VwConsultaEstadoCuenta> getListaEdoCuenta() {
		return listaEdoCuenta;
	}


	public void setListaEdoCuenta(List<VwConsultaEstadoCuenta> listaEdoCuenta) {
		this.listaEdoCuenta = listaEdoCuenta;
	}
	
	
	
	private String rfc;
	private String contrato;
	private String vehiculo;

	private String nombre;
	private Long idCliente;
	private String celular;
	private String correo;
	private Respuesta respuesta;

	public String getRfc() {
		return rfc;
	}
	public void setRfc(String rfc) {
		this.rfc = rfc;
	}
	public String getContrato() {
		return contrato;
	}
	public void setContrato(String contrato) {
		this.contrato = contrato;
	}
	public String getVehiculo() {
		return vehiculo;
	}
	public void setVehiculo(String vehiculo) {
		this.vehiculo = vehiculo;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public Long getIdCliente() {
		return idCliente;
	}
	public void setIdCliente(Long idCliente) {
		this.idCliente = idCliente;
	}
	public String getCelular() {
		return celular;
	}
	public void setCelular(String celular) {
		this.celular = celular;
	}
	public String getCorreo() {
		return correo;
	}
	public void setCorreo(String correo) {
		this.correo = correo;
	}
	public Respuesta getRespuesta() {
		return respuesta;
	}
	public void setRespuesta(Respuesta respuesta) {
		this.respuesta = respuesta;
	}

}
