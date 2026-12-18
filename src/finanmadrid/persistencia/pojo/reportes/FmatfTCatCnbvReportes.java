package finanmadrid.persistencia.pojo.reportes;

import java.util.HashSet;
import java.util.Set;

/**
 * FmatfTCatCnbvReportes entity. @author MyEclipse Persistence Tools
 */

public class FmatfTCatCnbvReportes implements java.io.Serializable {

	private static final long serialVersionUID = -8207692355538215827L;
	
	// Fields

	private Long cveSubreporte;
	private String serie;
	private String clave;
	private String descripcion;
	private Set<FmatfTRptCnbvGuia> fmatfTRptCnbvGuias = new HashSet<FmatfTRptCnbvGuia>(0);

	// Constructors

	/** default constructor */
	public FmatfTCatCnbvReportes() {
	}

	/** minimal constructor */
	public FmatfTCatCnbvReportes(Long cveSubreporte) {
		this.cveSubreporte = cveSubreporte;
	}

	/** full constructor */
	public FmatfTCatCnbvReportes(Long cveSubreporte, String serie, String clave, String descripcion, Set<FmatfTRptCnbvGuia> fmatfTRptCnbvGuias) {
		this.cveSubreporte = cveSubreporte;
		this.serie = serie;
		this.clave = clave;
		this.descripcion = descripcion;
		this.fmatfTRptCnbvGuias = fmatfTRptCnbvGuias;
	}

	// Property accessors

	public Long getCveSubreporte() {
		return this.cveSubreporte;
	}

	public void setCveSubreporte(Long cveSubreporte) {
		this.cveSubreporte = cveSubreporte;
	}

	public String getSerie() {
		return this.serie;
	}

	public void setSerie(String serie) {
		this.serie = serie;
	}

	public String getClave() {
		return this.clave;
	}

	public void setClave(String clave) {
		this.clave = clave;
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