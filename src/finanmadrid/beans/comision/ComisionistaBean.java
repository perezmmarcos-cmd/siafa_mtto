package finanmadrid.beans.comision;

import java.util.Date;

import finanmadrid.VO.ValueObject;


/**
 * Pojo utilizado para transmitir informacion del comisionita 
 * 
 * @author AMARROQUIN
 *
 */
public class ComisionistaBean implements ValueObject {
	
	private static final long serialVersionUID = 398233034983732108L;
	
	private Long   idComisionista;
	private Long   tipoPersona;
	private Long   cveTipoCuenta;
	private Long   idBanco;
	private String nombre;
	private String paterno;
	private String materno;
	private String comRfc;
	private String email;
	private Long   idTipoComisionista;
	private String numCuenta;
	private String numCuentaVal;
	private Long   idEstatus;
	private String numeroConsecutivo;
	private String curp;
	
	private String usuario;
	private Date fechaModificacion;
	
	public String getCurp() {
		return curp;
	}
	public void setCurp(String curp) {
		this.curp = curp;
	}
	public Long getIdComisionista() {
		return idComisionista;
	}
	public void setIdComisionista(Long idComisionista) {
		this.idComisionista = idComisionista;
	}
	public Long getTipoPersona() {
		return tipoPersona;
	}
	public void setTipoPersona(Long tipoPersona) {
		this.tipoPersona = tipoPersona;
	}
	public Long getCveTipoCuenta() {
		return cveTipoCuenta;
	}
	public void setCveTipoCuenta(Long cveTipoCuenta) {
		this.cveTipoCuenta = cveTipoCuenta;
	}
	public Long getIdBanco() {
		return idBanco;
	}
	public void setIdBanco(Long idBanco) {
		this.idBanco = idBanco;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getPaterno() {
		return paterno;
	}
	public void setPaterno(String paterno) {
		this.paterno = paterno;
	}
	public String getMaterno() {
		return materno;
	}
	public void setMaterno(String materno) {
		this.materno = materno;
	}
	public String getComRfc() {
		return comRfc;
	}
	public void setComRfc(String comRfc) {
		this.comRfc = comRfc;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public Long getIdTipoComisionista() {
		return idTipoComisionista;
	}
	public void setIdTipoComisionista(Long idTipoComisionista) {
		this.idTipoComisionista = idTipoComisionista;
	}
	public String getNumCuenta() {
		return numCuenta;
	}
	public void setNumCuenta(String numCuenta) {
		this.numCuenta = numCuenta;
	}
	public String getNumCuentaVal() {
		return numCuentaVal;
	}
	public void setNumCuentaVal(String numCuentaVal) {
		this.numCuentaVal = numCuentaVal;
	}
	public Long getIdEstatus() {
		return idEstatus;
	}
	public void setIdEstatus(Long idEstatus) {
		this.idEstatus = idEstatus;
	}
	public String getNumeroConsecutivo() {
		return numeroConsecutivo;
	}
	public void setNumeroConsecutivo(String numeroConsecutivo) {
		this.numeroConsecutivo = numeroConsecutivo;
	}
	
	
	public String getUsuario() {
		return usuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	public Date getFechaModificacion() {
		return fechaModificacion;
	}
	public void setFechaModificacion(Date fechaModificacion) {
		this.fechaModificacion = fechaModificacion;
	}
	
}
