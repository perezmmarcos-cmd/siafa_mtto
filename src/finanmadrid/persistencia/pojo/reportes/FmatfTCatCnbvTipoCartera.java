package finanmadrid.persistencia.pojo.reportes;

import java.util.HashSet;
import java.util.Set;

/**
 * FmatfTCatCnbvTipoCartera entity. @author MyEclipse Persistence Tools
 */

public class FmatfTCatCnbvTipoCartera implements java.io.Serializable {

	private static final long serialVersionUID = 1126458978549097479L;	

	// Fields
	private Long cveTipoCartera;
	private String descripcion;
	private Set<FmatfTRptCnbvGuia> fmatfTRptCnbvGuias = new HashSet<FmatfTRptCnbvGuia>(0);

	// Constructors

	/** default constructor */
	public FmatfTCatCnbvTipoCartera() {
	}

	/** minimal constructor */
	public FmatfTCatCnbvTipoCartera(Long cveTipoCartera) {
		this.cveTipoCartera = cveTipoCartera;
	}

	/** full constructor */
	public FmatfTCatCnbvTipoCartera(Long cveTipoCartera, String descripcion, Set<FmatfTRptCnbvGuia> fmatfTRptCnbvGuias) {
		this.cveTipoCartera = cveTipoCartera;
		this.descripcion = descripcion;
		this.fmatfTRptCnbvGuias = fmatfTRptCnbvGuias;
	}

	// Property accessors

	public Long getCveTipoCartera() {
		return this.cveTipoCartera;
	}

	public void setCveTipoCartera(Long cveTipoCartera) {
		this.cveTipoCartera = cveTipoCartera;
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