package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class IDatosPerNiveles implements Serializable 
{
	private Long idDatosPerNivel;
	private Long idNivel5;
	private Long idNivel4;
	private Long idNivel3;
	private Long idNivel2;
	private Long idNivel1;
	private Long idCompania;
	private Long idPais;
	private Long idGrupo;
	private Long cveMarca;
	private String nombre;
	private String paterno;
	private String materno;
	private String canal;
	private String email;
	private String tarifas;
	private String rfc;
	private String cabecera;
	
	public IDatosPerNiveles() {
		super();
	}
	public IDatosPerNiveles(Long idDatosPerNivel, Long idNivel5, Long idNivel4,
			Long idNivel3, Long idNivel2, Long idNivel1, Long idCompania,
			Long idPais, Long idGrupo, Long cveMarca, String nombre,
			String paterno, String materno, String canal, String mail,
			String tarifas, String rfc, String cabecera) {
		super();
		this.idDatosPerNivel = idDatosPerNivel;
		this.idNivel5 = idNivel5;
		this.idNivel4 = idNivel4;
		this.idNivel3 = idNivel3;
		this.idNivel2 = idNivel2;
		this.idNivel1 = idNivel1;
		this.idCompania = idCompania;
		this.idPais = idPais;
		this.idGrupo = idGrupo;
		this.cveMarca = cveMarca;
		this.nombre = nombre;
		this.paterno = paterno;
		this.materno = materno;
		this.canal = canal;
		email = mail;
		this.tarifas = tarifas;
		this.rfc = rfc;
		this.cabecera = cabecera;
	}
	public Long getIdDatosPerNivel() {
		return idDatosPerNivel;
	}
	public void setIdDatosPerNivel(Long idDatosPerNivel) {
		this.idDatosPerNivel = idDatosPerNivel;
	}
	public Long getIdNivel5() {
		return idNivel5;
	}
	public void setIdNivel5(Long idNivel5) {
		this.idNivel5 = idNivel5;
	}
	public Long getIdNivel4() {
		return idNivel4;
	}
	public void setIdNivel4(Long idNivel4) {
		this.idNivel4 = idNivel4;
	}
	public Long getIdNivel3() {
		return idNivel3;
	}
	public void setIdNivel3(Long idNivel3) {
		this.idNivel3 = idNivel3;
	}
	public Long getIdNivel2() {
		return idNivel2;
	}
	public void setIdNivel2(Long idNivel2) {
		this.idNivel2 = idNivel2;
	}
	public Long getIdNivel1() {
		return idNivel1;
	}
	public void setIdNivel1(Long idNivel1) {
		this.idNivel1 = idNivel1;
	}
	public Long getIdCompania() {
		return idCompania;
	}
	public void setIdCompania(Long idCompania) {
		this.idCompania = idCompania;
	}
	public Long getIdPais() {
		return idPais;
	}
	public void setIdPais(Long idPais) {
		this.idPais = idPais;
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
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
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
	public String getCabecera() {
		return cabecera;
	}
	public void setCabecera(String cabecera) {
		this.cabecera = cabecera;
	}
}
