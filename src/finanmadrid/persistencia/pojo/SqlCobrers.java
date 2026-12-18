package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class SqlCobrers implements Serializable 
{
	//db
	private Long idUsuario;
	private CatUsuarios catUsuarios;
	/*
	private CatPerfiles perfiles5; 
	private CatPerfiles perfiles8;
	private CatPerfiles perfiles1;
	private CatPerfiles perfiles85;
	private CatPerfiles perfiles86;
	*/
	private DatosPerNiveles datosPerNiveles; 
	private Cobradores cobradores;
	//bussines
	private String cvePerfil;
	private String idEmpresa;
	private RelUsuarioPerfiles run; 
	//private String save;
	
	public Long getIdUsuario() {
		return idUsuario;
	}
	public void setIdUsuario(Long idUsuario) {
		this.idUsuario = idUsuario;
	}
	public CatUsuarios getCatUsuarios() {
		return catUsuarios;
	}
	public void setCatUsuarios(CatUsuarios catUsuarios) {
		this.catUsuarios = catUsuarios;
	}
	public DatosPerNiveles getDatosPerNiveles() {
		return datosPerNiveles;
	}
	public void setDatosPerNiveles(DatosPerNiveles datosPerNiveles) {
		this.datosPerNiveles = datosPerNiveles;
	}
	public Cobradores getCobradores() {
		return cobradores;
	}
	public void setCobradores(Cobradores cobradores) {
		this.cobradores = cobradores;
	}
	public RelUsuarioPerfiles getRun() {
		return run;
	}
	public void setRun(RelUsuarioPerfiles run) {
		this.run = run;
	}
	public String getIdEmpresa() {
		return idEmpresa;
	}
	public void setIdEmpresa(String idEmpresa) {
		this.idEmpresa = idEmpresa;
	}
	public String getCvePerfil() {
		return cvePerfil;
	}
	public void setCvePerfil(String cvePerfil) {
		this.cvePerfil = cvePerfil;
	} 
}
