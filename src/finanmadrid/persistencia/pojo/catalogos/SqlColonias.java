package finanmadrid.persistencia.pojo.catalogos;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

import org.hibernate.annotations.Immutable;

@SuppressWarnings("serial")
@Entity
@Immutable
public class SqlColonias implements Serializable {

	private Long idCp;
	private String codigoPostal;
	private String asentamiento;
	private String tipoAsentamiento;
	private String municipio;
	private String ciudad;
	private String estado;
	private Long conteo;
	private String idAsentaCpcons;
	private String municipioCnbv;
	
	@Id
	@Column(name="id_cp")
	public Long getIdCp() {
		return idCp;
	}
	public void setIdCp(Long idCp) {
		this.idCp = idCp;
	}
	
	@Column(name="codigo_postal")
	public String getCodigoPostal() {
		return codigoPostal;
	}
	public void setCodigoPostal(String codigoPostal) {
		this.codigoPostal = codigoPostal;
	}
	public String getAsentamiento() {
		return asentamiento;
	}
	
	@Column(name="asentamiento")
	public void setAsentamiento(String asentamiento) {
		this.asentamiento = asentamiento;
	}

	@Column(name="tipoAsentamiento")
	public String getTipoAsentamiento() {
		return tipoAsentamiento;
	}
	public void setTipoAsentamiento(String tipoAsentamiento) {
		this.tipoAsentamiento = tipoAsentamiento;
	}
	
	@Column(name="municipio")
	public String getMunicipio() {
		return municipio;
	}
	public void setMunicipio(String municipio) {
		this.municipio = municipio;
	}
	
	@Column(name="ciudad")
	public String getCiudad() {
		return ciudad;
	}
	public void setCiudad(String ciudad) {
		this.ciudad = ciudad;
	}
	
	@Column(name="estado")
	public String getEstado() {
		return estado;
	}
	public void setEstado(String estado) {
		this.estado = estado;
	}
	
	@Column(name="conteo")
	public Long getConteo() {
		return conteo;
	}
	public void setConteo(Long conteo) {
		this.conteo = conteo;
	}

	@Column(name="idAsentaCpcons")
	public String getIdAsentaCpcons() {
		return idAsentaCpcons;
	}
	public void setIdAsentaCpcons(String idAsentaCpcons) {
		this.idAsentaCpcons = idAsentaCpcons;
	}
	
	@Column(name="municipioCnbv")
	public String getMunicipioCnbv() {
		return municipioCnbv;
	}
	public void setMunicipioCnbv(String municipioCnbv) {
		this.municipioCnbv = municipioCnbv;
	}
	
	
}
