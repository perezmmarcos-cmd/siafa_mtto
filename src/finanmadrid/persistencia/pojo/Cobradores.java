package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

/**
 * Cobradores entity. @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class Cobradores implements Serializable, Cloneable 
{
	private Integer idCobrador;
	private EmpresasCartera empresasCartera;
	private CatUsuarios catUsuarios;
	private Set<RelCarteraOperaciones> relCarteraOperacioneses = new HashSet<RelCarteraOperaciones>(0);

	public Object clone() 
	{
        try {
            return super.clone();
        }
        catch (CloneNotSupportedException e) {
            throw new InternalError(e.toString());
        }
    }
	// Constructors

	/** default constructor */
	public Cobradores() {
	}

	/** minimal constructor */
	public Cobradores(Integer idCobrador) {
		this.idCobrador = idCobrador;
	}


	public Cobradores(Integer idCobrador, EmpresasCartera empresasCartera) {
		this.idCobrador = idCobrador;
		this.empresasCartera = empresasCartera;
	}

	/** full constructor */
	public Cobradores(Integer idCobrador, EmpresasCartera empresasCartera,
			CatUsuarios catUsuarios, Set<RelCarteraOperaciones> relCarteraOperacioneses) {
		this.idCobrador = idCobrador;
		this.empresasCartera = empresasCartera;
		this.catUsuarios = catUsuarios;
		this.relCarteraOperacioneses = relCarteraOperacioneses;
	}

	// Property accessors

	public Integer getIdCobrador() {
		return this.idCobrador;
	}

	public void setIdCobrador(Integer idCobrador) {
		this.idCobrador = idCobrador;
	}

	public EmpresasCartera getEmpresasCartera() {
		return this.empresasCartera;
	}

	public void setEmpresasCartera(EmpresasCartera empresasCartera) {
		this.empresasCartera = empresasCartera;
	}

	public CatUsuarios getCatUsuarios() {
		return this.catUsuarios;
	}

	public void setCatUsuarios(CatUsuarios catUsuarios) {
		this.catUsuarios = catUsuarios;
	}

	public Set<RelCarteraOperaciones> getRelCarteraOperacioneses() {
		return this.relCarteraOperacioneses;
	}

	public void setRelCarteraOperacioneses(Set<RelCarteraOperaciones> relCarteraOperacioneses) {
		this.relCarteraOperacioneses = relCarteraOperacioneses;
	}

}