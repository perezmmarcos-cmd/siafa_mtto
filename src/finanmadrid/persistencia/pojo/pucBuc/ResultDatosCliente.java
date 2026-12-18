package finanmadrid.persistencia.pojo.pucBuc;

public class ResultDatosCliente implements java.io.Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -8482493559996402782L;
	String	idPUC;
	String	bucPuc;
	String	apellidoPaterno;
	String	apellidoMaterno;
	String	nombre;
	String	fechaNacimiento;
	String	sexo;
	String	rfc;
	String	curp;
	String	idNacionalidad;
	String	eMail;
	String	cveSucursal;
	GeoLocalSucursal	geoLocalSucursal;
	String	idUsuario;
	String	clienteT24;
	String	clienteSiafa;	
	String	hit;
	String	gradoRiesgo;
	String	enrolado;
	String	tipoIncapacidad;
	
	
	
	public String getIdPUC() {
		return idPUC;
	}
	public void setIdPUC(String idPUC) {
		this.idPUC = idPUC;
	}
	public String getBucPuc() {
		return bucPuc;
	}
	public void setBucPuc(String bucPuc) {
		this.bucPuc = bucPuc;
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
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getFechaNacimiento() {
		return fechaNacimiento;
	}
	public void setFechaNacimiento(String fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}
	public String getSexo() {
		return sexo;
	}
	public void setSexo(String sexo) {
		this.sexo = sexo;
	}
	public String getRfc() {
		return rfc;
	}
	public void setRfc(String rfc) {
		this.rfc = rfc;
	}
	public String getCurp() {
		return curp;
	}
	public void setCurp(String curp) {
		this.curp = curp;
	}
	public String getIdNacionalidad() {
		return idNacionalidad;
	}
	public void setIdNacionalidad(String idNacionalidad) {
		this.idNacionalidad = idNacionalidad;
	}
	public String geteMail() {
		return eMail;
	}
	public void seteMail(String eMail) {
		this.eMail = eMail;
	}
	public String getCveSucursal() {
		return cveSucursal;
	}
	public void setCveSucursal(String cveSucursal) {
		this.cveSucursal = cveSucursal;
	}
	public GeoLocalSucursal getGeoLocalSucursal() {
		return geoLocalSucursal;
	}
	public void setGeoLocalSucursal(GeoLocalSucursal geoLocalSucursal) {
		this.geoLocalSucursal = geoLocalSucursal;
	}
	public String getIdUsuario() {
		return idUsuario;
	}
	public void setIdUsuario(String idUsuario) {
		this.idUsuario = idUsuario;
	}
	public String getClienteT24() {
		return clienteT24;
	}
	public void setClienteT24(String clienteT24) {
		this.clienteT24 = clienteT24;
	}
	public String getClienteSiafa() {
		return clienteSiafa;
	}
	public void setClienteSiafa(String clienteSiafa) {
		this.clienteSiafa = clienteSiafa;
	}
	public String getHit() {
		return hit;
	}
	public void setHit(String hit) {
		this.hit = hit;
	}
	public String getEnrolado() {
		return enrolado;
	}
	public void setEnrolado(String enrolado) {
		this.enrolado = enrolado;
	}
	public String getTipoIncapacidad() {
		return tipoIncapacidad;
	}
	public void setTipoIncapacidad(String tipoIncapacidad) {
		this.tipoIncapacidad = tipoIncapacidad;
	}
	public String getGradoRiesgo() {
		return gradoRiesgo;
	}
	public void setGradoRiesgo(String gradoRiesgo) {
		this.gradoRiesgo = gradoRiesgo;
	}
	@Override
	public String toString() {
		return "ResultDatosCliente ["
				+ (idPUC != null ? "idPUC=" + idPUC + ", " : "")
				+ (apellidoPaterno != null ? "apellidoPaterno="
						+ apellidoPaterno + ", " : "")
				+ (apellidoMaterno != null ? "apellidoMaterno="
						+ apellidoMaterno + ", " : "")
				+ (nombre != null ? "nombre=" + nombre + ", " : "")
				+ (fechaNacimiento != null ? "fechaNacimiento="
						+ fechaNacimiento + ", " : "")
				+ (rfc != null ? "rfc=" + rfc + ", " : "")
				+ (idUsuario != null ? "idUsuario=" + idUsuario + ", " : "")
				+ (clienteSiafa != null ? "clienteSiafa=" + clienteSiafa : "")
				+ "]";
	}
	
	
	
}

