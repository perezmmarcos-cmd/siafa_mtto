package finanmadrid.persistencia.pojo;

import java.util.HashSet;
import java.util.Set;

/**
 * FmatfTCatSubidentificador entity. @author MyEclipse Persistence Tools
 */

public class FmatfTCatSubidentificador implements java.io.Serializable {

	// Fields

	private Integer idSub;
	private String description;
	private Set asientosContableses = new HashSet(0);

	// Constructors

	/** default constructor */
	public FmatfTCatSubidentificador() {
	}

	/** full constructor */
	public FmatfTCatSubidentificador(String description, Set asientosContableses) {
		this.description = description;
		this.asientosContableses = asientosContableses;
	}

	
	public FmatfTCatSubidentificador(Integer idSub) {
		this.idSub =idSub;
	}

	// Property accessors

	public Integer getIdSub() {
		return this.idSub;
	}

	public void setIdSub(Integer idSub) {
		this.idSub = idSub;
	}

	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Set getAsientosContableses() {
		return this.asientosContableses;
	}

	public void setAsientosContableses(Set asientosContableses) {
		this.asientosContableses = asientosContableses;
	}

}