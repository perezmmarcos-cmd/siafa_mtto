package finanmadrid.persistencia.pojo;

import java.util.HashSet;
import java.util.Set;

/**
 * RelCarteraEmpresa entity. @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class RelCarteraEmpresa implements java.io.Serializable {

	// Fields

	private RelCarteraEmpresaId id;
	private Set<RelCarteraOperaciones> relCarteraOperacioneses = new HashSet<RelCarteraOperaciones>(0);

	// Constructors

	/** default constructor */
	public RelCarteraEmpresa() {
	}

	/** minimal constructor */
	public RelCarteraEmpresa(RelCarteraEmpresaId id) {
		this.id = id;
	}

	/** full constructor */
	public RelCarteraEmpresa(RelCarteraEmpresaId id, Set<RelCarteraOperaciones> relCarteraOperacioneses) {
		this.id = id;
		this.relCarteraOperacioneses = relCarteraOperacioneses;
	}

	// Property accessors

	public RelCarteraEmpresaId getId() {
		return this.id;
	}

	public void setId(RelCarteraEmpresaId id) {
		this.id = id;
	}

	public Set<RelCarteraOperaciones> getRelCarteraOperacioneses() {
		return this.relCarteraOperacioneses;
	}

	public void setRelCarteraOperacioneses(Set<RelCarteraOperaciones> relCarteraOperacioneses) {
		this.relCarteraOperacioneses = relCarteraOperacioneses;
	}

}