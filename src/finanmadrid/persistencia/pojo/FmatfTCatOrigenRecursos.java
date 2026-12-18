package finanmadrid.persistencia.pojo;

import java.util.HashSet;
import java.util.Set;



public class FmatfTCatOrigenRecursos implements java.io.Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	// Fields

	private Long idOrigenRecursos;
	private String descripcion;
	private Long estatus;
	
	private Set<InfEconomicaFisica> catInfEconomFis = new HashSet<InfEconomicaFisica>(0);
	private Set<InfEconomicaMoral> catInfEconomMor = new HashSet<InfEconomicaMoral>(0);
	

	// Constructors

	/** default constructor */
	public FmatfTCatOrigenRecursos() {
	}


	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}


	public Long getIdOrigenRecursos() {
		return idOrigenRecursos;
	}


	public void setIdOrigenRecursos(Long idOrigenRecursos) {
		this.idOrigenRecursos = idOrigenRecursos;
	}


	public Set<InfEconomicaFisica> getCatInfEconomFis() {
		return catInfEconomFis;
	}


	public void setCatInfEconomFis(Set<InfEconomicaFisica> catInfEconomFis) {
		this.catInfEconomFis = catInfEconomFis;
	}


	public Set<InfEconomicaMoral> getCatInfEconomMor() {
		return catInfEconomMor;
	}


	public void setCatInfEconomMor(Set<InfEconomicaMoral> catInfEconomMor) {
		this.catInfEconomMor = catInfEconomMor;
	}


	public Long getEstatus() {
		return estatus;
	}


	public void setEstatus(Long estatus) {
		this.estatus = estatus;
	}

	
}