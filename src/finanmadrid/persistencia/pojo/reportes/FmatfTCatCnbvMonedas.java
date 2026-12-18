package finanmadrid.persistencia.pojo.reportes;

import java.util.HashSet;
import java.util.Set;

/**
 * FmatfTCatCnbvMonedas entity. @author MyEclipse Persistence Tools
 */

public class FmatfTCatCnbvMonedas implements java.io.Serializable {

	private static final long serialVersionUID = 4935927098917131093L;
	
	// Fields

	private Long cveMoneda;
	private String descripcion;
	private Set<FmatfTRptCnbvGuia> fmatfTRptCnbvGuias = new HashSet<FmatfTRptCnbvGuia>(0);

	// Constructors

	/** default constructor */
	public FmatfTCatCnbvMonedas() {
	}

	/** minimal constructor */
	public FmatfTCatCnbvMonedas(Long cveMoneda) {
		this.cveMoneda = cveMoneda;
	}

	/** full constructor */
	public FmatfTCatCnbvMonedas(Long cveMoneda, String descripcion, Set<FmatfTRptCnbvGuia> fmatfTRptCnbvGuias) {
		this.cveMoneda = cveMoneda;
		this.descripcion = descripcion;
		this.fmatfTRptCnbvGuias = fmatfTRptCnbvGuias;
	}

	// Property accessors

	public Long getCveMoneda() {
		return this.cveMoneda;
	}

	public void setCveMoneda(Long cveMoneda) {
		this.cveMoneda = cveMoneda;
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