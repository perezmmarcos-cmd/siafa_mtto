package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * 
 * @author MCHAVEZ
 *
 */
public class SqlConsultaContratosComercial implements Serializable {

	private static final long serialVersionUID = -2245744781461468173L;

	private String codigoCliente;
	private String tipoPersona;
	private String rfc;
	private String nombreEmpresa;
	private String direccion;
	private String direccion2;
	private String cp;
	private String colonia;
	private String ciudad;
	private String estado;
	private String pais;
	private String contrato;
	
	public SqlConsultaContratosComercial() {
		super();
	}

	public SqlConsultaContratosComercial(String codigoCliente,
			String tipoPersona, String rfc, String nombreEmpresa,
			String direccion, String direccion2, String cp, String colonia,
			String ciudad, String estado, String pais, String contrato) {
		super();
		this.codigoCliente = codigoCliente;
		this.tipoPersona = tipoPersona;
		this.rfc = rfc;
		this.nombreEmpresa = nombreEmpresa;
		this.direccion = direccion;
		this.direccion2 = direccion2;
		this.cp = cp;
		this.colonia = colonia;
		this.ciudad = ciudad;
		this.estado = estado;
		this.pais = pais;
		this.contrato = contrato;
	}

	public String getCodigoCliente() {
		return codigoCliente;
	}

	public void setCodigoCliente(String codigoCliente) {
		this.codigoCliente = codigoCliente;
	}

	public String getTipoPersona() {
		return tipoPersona;
	}

	public void setTipoPersona(String tipoPersona) {
		this.tipoPersona = tipoPersona;
	}

	public String getRfc() {
		return rfc;
	}

	public void setRfc(String rfc) {
		this.rfc = rfc;
	}

	public String getNombreEmpresa() {
		return nombreEmpresa;
	}

	public void setNombreEmpresa(String nombreEmpresa) {
		this.nombreEmpresa = nombreEmpresa;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public String getDireccion2() {
		return direccion2;
	}

	public void setDireccion2(String direccion2) {
		this.direccion2 = direccion2;
	}

	public String getCp() {
		return cp;
	}

	public void setCp(String cp) {
		this.cp = cp;
	}

	public String getColonia() {
		return colonia;
	}

	public void setColonia(String colonia) {
		this.colonia = colonia;
	}

	public String getCiudad() {
		return ciudad;
	}

	public void setCiudad(String ciudad) {
		this.ciudad = ciudad;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public String getPais() {
		return pais;
	}

	public void setPais(String pais) {
		this.pais = pais;
	}

	public String getContrato() {
		return contrato;
	}

	public void setContrato(String contrato) {
		this.contrato = contrato;
	}

}
