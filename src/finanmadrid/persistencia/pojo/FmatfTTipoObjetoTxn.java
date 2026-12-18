package finanmadrid.persistencia.pojo;

import java.util.HashSet;
import java.util.Set;

/**
 * FmatfTTipoObjetoTxn entity.
 * 
 * @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class FmatfTTipoObjetoTxn implements java.io.Serializable {

	// Fields

	private Long idTipoObjetoTxn;
	private String descripcion;
	private Set<FmatfTTipoTxn> fmatfTTipoTxns = new HashSet<FmatfTTipoTxn>(0);

	// Constructors

	/** default constructor */
	public FmatfTTipoObjetoTxn() {
	}

	/** minimal constructor */
	public FmatfTTipoObjetoTxn(Long idTipoObjetoTxn) {
		this.idTipoObjetoTxn = idTipoObjetoTxn;
	}

	/** full constructor */
	public FmatfTTipoObjetoTxn(Long idTipoObjetoTxn, String descripcion,
			Set<FmatfTTipoTxn> fmatfTTipoTxns) {
		this.idTipoObjetoTxn = idTipoObjetoTxn;
		this.descripcion = descripcion;
		this.fmatfTTipoTxns = fmatfTTipoTxns;
	}

	// Property accessors

	public Long getIdTipoObjetoTxn() {
		return this.idTipoObjetoTxn;
	}

	public void setIdTipoObjetoTxn(Long idTipoObjetoTxn) {
		this.idTipoObjetoTxn = idTipoObjetoTxn;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Set<FmatfTTipoTxn> getFmatfTTipoTxns() {
		return this.fmatfTTipoTxns;
	}

	public void setFmatfTTipoTxns(Set<FmatfTTipoTxn> fmatfTTipoTxns) {
		this.fmatfTTipoTxns = fmatfTTipoTxns;
	}

}