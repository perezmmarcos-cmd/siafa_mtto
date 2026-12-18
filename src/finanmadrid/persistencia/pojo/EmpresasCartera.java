package finanmadrid.persistencia.pojo;

import java.util.HashSet;
import java.util.Set;

/**
 * EmpresasCartera entity. @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class EmpresasCartera implements java.io.Serializable {

	// Fields

	private Integer idEmpresaCartera;
	private String nombre;
	private Set<RelCarteraEmpresa> relCarteraEmpresas = new HashSet<RelCarteraEmpresa>(0);
	private Set<EmpresaCarteraSubzona> empresaCarteraSubzonas = new HashSet<EmpresaCarteraSubzona>(0);
	private Set<EmpresaCarteraZona> empresaCarteraZonas = new HashSet<EmpresaCarteraZona>(0);
	private Set<Cobradores> cobradoreses = new HashSet<Cobradores>(0);

	// Constructors

	/** default constructor */
	public EmpresasCartera() {
	}

	/** minimal constructor */
	public EmpresasCartera(Integer idEmpresaCartera) {
		this.idEmpresaCartera = idEmpresaCartera;
	}

	/** full constructor */
	public EmpresasCartera(Integer idEmpresaCartera, String nombre,
			Set<RelCarteraEmpresa> relCarteraEmpresas, Set<EmpresaCarteraSubzona> empresaCarteraSubzonas,
			Set<EmpresaCarteraZona> empresaCarteraZonas, Set<Cobradores> cobradoreses) {
		this.idEmpresaCartera = idEmpresaCartera;
		this.nombre = nombre;
		this.relCarteraEmpresas = relCarteraEmpresas;
		this.empresaCarteraSubzonas = empresaCarteraSubzonas;
		this.empresaCarteraZonas = empresaCarteraZonas;
		this.cobradoreses = cobradoreses;
	}

	// Property accessors

	public Integer getIdEmpresaCartera() {
		return this.idEmpresaCartera;
	}

	public void setIdEmpresaCartera(Integer idEmpresaCartera) {
		this.idEmpresaCartera = idEmpresaCartera;
	}

	public String getNombre() {
		return this.nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Set<RelCarteraEmpresa> getRelCarteraEmpresas() {
		return this.relCarteraEmpresas;
	}

	public void setRelCarteraEmpresas(Set<RelCarteraEmpresa> relCarteraEmpresas) {
		this.relCarteraEmpresas = relCarteraEmpresas;
	}

	public Set<EmpresaCarteraSubzona> getEmpresaCarteraSubzonas() {
		return this.empresaCarteraSubzonas;
	}

	public void setEmpresaCarteraSubzonas(Set<EmpresaCarteraSubzona> empresaCarteraSubzonas) {
		this.empresaCarteraSubzonas = empresaCarteraSubzonas;
	}

	public Set<EmpresaCarteraZona> getEmpresaCarteraZonas() {
		return this.empresaCarteraZonas;
	}

	public void setEmpresaCarteraZonas(Set<EmpresaCarteraZona> empresaCarteraZonas) {
		this.empresaCarteraZonas = empresaCarteraZonas;
	}

	public Set<Cobradores> getCobradoreses() {
		return this.cobradoreses;
	}

	public void setCobradoreses(Set<Cobradores> cobradoreses) {
		this.cobradoreses = cobradoreses;
	}

}