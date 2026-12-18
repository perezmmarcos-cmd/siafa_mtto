package finanmadrid.forms.autorizaciones.operadores;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.autorizaciones.AutorizacionBaseForm;
import finanmadrid.persistencia.pojo.DatosPerNiveles;

/**
 * 
 * @author amarroqu
 *
 */
@SuppressWarnings("serial")
public class EdicionOperadorForm extends AutorizacionBaseForm {
	
	private Long idAnalista;
	private String nombreAnalista;
	
	private Long idPerfil;
	private String perfilDescripcion;
	
	private Long idOficina;
	
	private Long limiteFisicas;
	private Long limiteMorales;
	
	
	private List<DatosPerNiveles> posiblesAnalistasList = new ArrayList<DatosPerNiveles>();
	private List<ClaveDescripcion> perfilesList = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> oficinasList = new ArrayList<ClaveDescripcion>();
	
	private boolean facultadHabilitada;
	
	public boolean isFacultadHabilitada() {
		return facultadHabilitada;
	}

	public void setFacultadHabilitada(boolean facultadHabilitada) {
		this.facultadHabilitada = facultadHabilitada;
	}


	public List<DatosPerNiveles> getPosiblesAnalistasList() {
		return this.posiblesAnalistasList;
	}

	public void setPosiblesAnalistasList(List<DatosPerNiveles> posiblesAnalistasList) {
		this.posiblesAnalistasList = posiblesAnalistasList;
	}

	public List<ClaveDescripcion> getPerfilesList() {
		return perfilesList;
	}

	public void setPerfilesList(List<ClaveDescripcion> perfilesList) {
		this.perfilesList = perfilesList;
	}


	public Long getIdOficina() {
		return idOficina;
	}

	public void setIdOficina(Long idOficina) {
		this.idOficina = idOficina;
	}

	public List<ClaveDescripcion> getOficinasList() {
		return oficinasList;
	}

	public void setOficinasList(List<ClaveDescripcion> oficinasList) {
		this.oficinasList = oficinasList;
	}

	public Long getIdAnalista() {
		return idAnalista;
	}

	public void setIdAnalista(Long idAnalista) {
		this.idAnalista = idAnalista;
	}

	public String getNombreAnalista() {
		return nombreAnalista;
	}

	public void setNombreAnalista(String nombreAnalista) {
		this.nombreAnalista = nombreAnalista;
	}

	public Long getIdPerfil() {
		return idPerfil;
	}

	public void setIdPerfil(Long idPerfil) {
		this.idPerfil = idPerfil;
	}

	public String getPerfilDescripcion() {
		return perfilDescripcion;
	}

	public void setPerfilDescripcion(String perfilDescripcion) {
		this.perfilDescripcion = perfilDescripcion;
	}

	public Long getLimiteFisicas() {
		return limiteFisicas;
	}

	public void setLimiteFisicas(Long limiteFisicas) {
		this.limiteFisicas = limiteFisicas;
	}

	public Long getLimiteMorales() {
		return limiteMorales;
	}

	public void setLimiteMorales(Long limiteMorales) {
		this.limiteMorales = limiteMorales;
	}
		
}
