package finanmadrid.persistencia.pojo;

import java.util.HashSet;
import java.util.Set;

/**
 * FmatfTTipoTxn entity.
 * 
 * @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class FmatfTTipoTxn implements java.io.Serializable {

	// Fields

	private Long idTipoTxn;
	private FmatfTTipoObjetoTxn fmatfTTipoObjetoTxn;
	private String descripcion;
	private Set<FmatfTBitacoraTxns> fmatfTBitacoraTxnses = new HashSet<FmatfTBitacoraTxns>(0);

	// Constructors

	/** default constructor */
	public FmatfTTipoTxn() {
	}

	/** minimal constructor */
	public FmatfTTipoTxn(Long idTipoTxn) {
		this.idTipoTxn = idTipoTxn;
	}

	/** full constructor */
	public FmatfTTipoTxn(Long idTipoTxn,
			FmatfTTipoObjetoTxn fmatfTTipoObjetoTxn, String descripcion,
			Set<FmatfTBitacoraTxns> fmatfTBitacoraTxnses) {
		this.idTipoTxn = idTipoTxn;
		this.fmatfTTipoObjetoTxn = fmatfTTipoObjetoTxn;
		this.descripcion = descripcion;
		this.fmatfTBitacoraTxnses = fmatfTBitacoraTxnses;
	}

	// Property accessors

	public Long getIdTipoTxn() {
		return this.idTipoTxn;
	}

	public void setIdTipoTxn(Long idTipoTxn) {
		this.idTipoTxn = idTipoTxn;
	}

	public FmatfTTipoObjetoTxn getFmatfTTipoObjetoTxn() {
		return this.fmatfTTipoObjetoTxn;
	}

	public void setFmatfTTipoObjetoTxn(FmatfTTipoObjetoTxn fmatfTTipoObjetoTxn) {
		this.fmatfTTipoObjetoTxn = fmatfTTipoObjetoTxn;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Set<FmatfTBitacoraTxns> getFmatfTBitacoraTxnses() {
		return this.fmatfTBitacoraTxnses;
	}

	public void setFmatfTBitacoraTxnses(Set<FmatfTBitacoraTxns> fmatfTBitacoraTxnses) {
		this.fmatfTBitacoraTxnses = fmatfTBitacoraTxnses;
	}

}