package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlUsuarioNavegaCriteriosConsulta implements Serializable{
	private static final long serialVersionUID = 1L;
	
	private Long   idDatosPerNivel;
	private String nombre;
	private String paterno;
	private String materno;
	private String canal;
	private String eMail;
	private String tarifas;
	private String rfc;
	private Long   idGrupo;
	private Long   cveMarca;
	private String cabecera;
	private Long   idPais;
	private Long   idCompania;
	private Long   idNivel1;
	private Long   idNivel2;
	private Long   idNivel3;
	private Long   idNivel4;
	private Long   idNivel5;
	
	public Long getIdDatosPerNivel() {
		return idDatosPerNivel;
	}
	public void setIdDatosPerNivel(Long idDatosPerNivel) {
		this.idDatosPerNivel = idDatosPerNivel;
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
	public String getCanal() {
		return canal;
	}
	public void setCanal(String canal) {
		this.canal = canal;
	}
	public String geteMail() {
		return eMail;
	}
	public void seteMail(String eMail) {
		this.eMail = eMail;
	}
	public String getTarifas() {
		return tarifas;
	}
	public void setTarifas(String tarifas) {
		this.tarifas = tarifas;
	}
	public String getRfc() {
		return rfc;
	}
	public void setRfc(String rfc) {
		this.rfc = rfc;
	}
	public Long getIdGrupo() {
		return idGrupo;
	}
	public void setIdGrupo(Long idGrupo) {
		this.idGrupo = idGrupo;
	}
	public Long getCveMarca() {
		return cveMarca;
	}
	public void setCveMarca(Long cveMarca) {
		this.cveMarca = cveMarca;
	}
	public String getCabecera() {
		return cabecera;
	}
	public void setCabecera(String cabecera) {
		this.cabecera = cabecera;
	}
	public Long getIdPais() {
		return idPais;
	}
	public void setIdPais(Long idPais) {
		this.idPais = idPais;
	}
	public Long getIdCompania() {
		return idCompania;
	}
	public void setIdCompania(Long idCompania) {
		this.idCompania = idCompania;
	}
	public Long getIdNivel1() {
		return idNivel1;
	}
	public void setIdNivel1(Long idNivel1) {
		this.idNivel1 = idNivel1;
	}
	public Long getIdNivel2() {
		return idNivel2;
	}
	public void setIdNivel2(Long idNivel2) {
		this.idNivel2 = idNivel2;
	}
	public Long getIdNivel3() {
		return idNivel3;
	}
	public void setIdNivel3(Long idNivel3) {
		this.idNivel3 = idNivel3;
	}
	public Long getIdNivel4() {
		return idNivel4;
	}
	public void setIdNivel4(Long idNivel4) {
		this.idNivel4 = idNivel4;
	}
	public Long getIdNivel5() {
		return idNivel5;
	}
	public void setIdNivel5(Long idNivel5) {
		this.idNivel5 = idNivel5;
	}
	
}
