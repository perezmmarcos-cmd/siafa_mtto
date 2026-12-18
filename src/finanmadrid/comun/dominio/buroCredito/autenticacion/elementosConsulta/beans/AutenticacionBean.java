package finanmadrid.comun.dominio.buroCredito.autenticacion.elementosConsulta.beans;

public class AutenticacionBean {

	private String tarjetaCredito;
	private String ultimosDigitos;
	private String creditoHipotecario;
	private String creditoAutomotriz;
	private String apellidoPaterno;
	private String apellidoMaterno;
	private String primerNombre;
	private String rfc;
	private String direccion;
	private String municipio;
	private String ciudad;
	private String estado;
	private String codigoPostal;
	private String pais = "MX";
	private String usuarioServicioBuro;
	private String passwordServicioBuro;
	private String hostServicioBuro;
	private int puertoServicioBuro;

	public String getTarjetaCredito() {
		return tarjetaCredito;
	}

	public void setTarjetaCredito(String tarjetaCredito) {
		this.tarjetaCredito = tarjetaCredito;
	}

	public String getUltimosDigitos() {
		return ultimosDigitos;
	}

	public void setUltimosDigitos(String ultimosDigitos) {
		this.ultimosDigitos = ultimosDigitos;
	}

	public String getCreditoHipotecario() {
		return creditoHipotecario;
	}

	public void setCreditoHipotecario(String creditoHipotecario) {
		this.creditoHipotecario = creditoHipotecario;
	}

	public String getCreditoAutomotriz() {
		return creditoAutomotriz;
	}

	public void setCreditoAutomotriz(String creditoAutomotriz) {
		this.creditoAutomotriz = creditoAutomotriz;
	}

	public String getApellidoPaterno() {
		return apellidoPaterno;
	}

	public void setApellidoPaterno(String apellidoPaterno) {
		this.apellidoPaterno = apellidoPaterno;
	}

	public String getApellidoMaterno() {
		return apellidoMaterno;
	}

	public void setApellidoMaterno(String apellidoMaterno) {
		this.apellidoMaterno = apellidoMaterno;
	}

	public String getPrimerNombre() {
		return primerNombre;
	}

	public void setPrimerNombre(String primerNombre) {
		this.primerNombre = primerNombre;
	}

	public String getRfc() {
		return rfc;
	}

	public void setRfc(String rfc) {
		this.rfc = rfc;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public String getMunicipio() {
		return municipio;
	}

	public void setMunicipio(String municipio) {
		this.municipio = municipio;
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

	public String getCodigoPostal() {
		return codigoPostal;
	}

	public void setCodigoPostal(String codigoPostal) {
		this.codigoPostal = codigoPostal;
	}

	public String getUsuarioServicioBuro() {
		return usuarioServicioBuro;
	}

	public void setUsuarioServicioBuro(String usuarioServicioBuro) {
		this.usuarioServicioBuro = usuarioServicioBuro;
	}

	public String getPasswordServicioBuro() {
		return passwordServicioBuro;
	}

	public void setPasswordServicioBuro(String passwordServicioBuro) {
		this.passwordServicioBuro = passwordServicioBuro;
	}

	/**
	 * @return the hostServicioBuro
	 */
	public String getHostServicioBuro() {
		return hostServicioBuro;
	}

	/**
	 * @param hostServicioBuro the hostServicioBuro to set
	 */
	public void setHostServicioBuro(String hostServicioBuro) {
		this.hostServicioBuro = hostServicioBuro;
	}

	/**
	 * @return the puertoServicioBuro
	 */
	public int getPuertoServicioBuro() {
		return puertoServicioBuro;
	}

	/**
	 * @param puertoServicioBuro the puertoServicioBuro to set
	 */
	public void setPuertoServicioBuro(int puertoServicioBuro) {
		this.puertoServicioBuro = puertoServicioBuro;
	}

	public String getPais() {
		return pais;
	}

	public void setPais(String pais) {
		this.pais = pais;
	}

}
