package finanmadrid.persistencia.pojo.reportes;

import java.util.HashSet;
import java.util.Set;

/**
 * FmatfTCatCnbvTipoSaldo entity. @author MyEclipse Persistence Tools
 */

public class FmatfTCatCnbvTipoSaldo implements java.io.Serializable {

	private static final long serialVersionUID = 2533473963115695968L;

	// Fields

	private Long cveTipoSaldo;
	private String descripcion;
	private Set<FmatfTRptCnbvGuia> fmatfTRptCnbvGuias = new HashSet<FmatfTRptCnbvGuia>(0);

	// Constructors

	/** default constructor */
	public FmatfTCatCnbvTipoSaldo() {
	}

	/** minimal constructor */
	public FmatfTCatCnbvTipoSaldo(Long cveTipoSaldo) {
		this.cveTipoSaldo = cveTipoSaldo;
	}

	/** full constructor */
	public FmatfTCatCnbvTipoSaldo(Long cveTipoSaldo, String descripcion, Set<FmatfTRptCnbvGuia> fmatfTRptCnbvGuias) {
		this.cveTipoSaldo = cveTipoSaldo;
		this.descripcion = descripcion;
		this.fmatfTRptCnbvGuias = fmatfTRptCnbvGuias;
	}

	// Property accessors

	public Long getCveTipoSaldo() {
		return this.cveTipoSaldo;
	}

	public void setCveTipoSaldo(Long cveTipoSaldo) {
		this.cveTipoSaldo = cveTipoSaldo;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Set<FmatfTRptCnbvGuia> getFmatfTRptCnbvGuias() {
		return this.fmatfTRptCnbvGuias;
	}

	public void setFmatfTRptCnbvGuias(Set<FmatfTRptCnbvGuia> fmatfTRptCnbvGuias) {
		this.fmatfTRptCnbvGuias = fmatfTRptCnbvGuias;
	}

}