package finanmadrid.persistencia.pojo.seguros;

import java.util.HashSet;
import java.util.Set;

/**
 * FmatfTCatAseguradoras entity. @author MyEclipse Persistence Tools
 */

public class FmatfTCatAseguradoras implements java.io.Serializable {

	// Fields

	private Long idAseguradora;
	private String descripcion;
	private String ordenamiento;
	private Set fmatfTCatAseguradoraBrokers = new HashSet(0);
	private Set operacioneses = new HashSet(0);

	// Constructors

	/** default constructor */
	public FmatfTCatAseguradoras() {
	}

	/** minimal constructor */
	public FmatfTCatAseguradoras(Long idAseguradora) {
		this.idAseguradora = idAseguradora;
	}

	/** full constructor */
	public FmatfTCatAseguradoras(Long idAseguradora, String descripcion,
			String ordenamiento, Set fmatfTCatAseguradoraBrokers,
			Set operacioneses) {
		this.idAseguradora = idAseguradora;
		this.descripcion = descripcion;
		this.ordenamiento = ordenamiento;
		this.fmatfTCatAseguradoraBrokers = fmatfTCatAseguradoraBrokers;
		this.operacioneses = operacioneses;
	}

	// Property accessors

	public Long getIdAseguradora() {
		return this.idAseguradora;
	}

	public void setIdAseguradora(Long idAseguradora) {
		this.idAseguradora = idAseguradora;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getOrdenamiento() {
		return this.ordenamiento;
	}

	public void setOrdenamiento(String ordenamiento) {
		this.ordenamiento = ordenamiento;
	}

	public Set getFmatfTCatAseguradoraBrokers() {
		return this.fmatfTCatAseguradoraBrokers;
	}

	public void setFmatfTCatAseguradoraBrokers(Set fmatfTCatAseguradoraBrokers) {
		this.fmatfTCatAseguradoraBrokers = fmatfTCatAseguradoraBrokers;
	}

	public Set getOperacioneses() {
		return this.operacioneses;
	}

	public void setOperacioneses(Set operacioneses) {
		this.operacioneses = operacioneses;
	}

}