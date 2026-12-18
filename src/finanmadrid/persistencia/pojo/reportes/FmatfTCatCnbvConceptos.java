package finanmadrid.persistencia.pojo.reportes;

import java.util.HashSet;
import java.util.Set;

/**
 * FmatfTCatCnbvConceptos entity. @author MyEclipse Persistence Tools
 */

public class FmatfTCatCnbvConceptos implements java.io.Serializable {
	
	private static final long serialVersionUID = -5397103619967717408L;
	
	// Fields
	private Long idCnbvConceptos;
	private String nivel1;
	private String nivel2;
	private String nivel3;
	private String nivel4;
	private String nivel5;
	private String descripcion;
	private Integer banderaReporte;
	private Set<FmatfTRptCnbvGuia> fmatfTRptCnbvGuias = new HashSet<FmatfTRptCnbvGuia>(0);

	// Constructors

	/** default constructor */
	public FmatfTCatCnbvConceptos() {
	}

	/** minimal constructor */
	public FmatfTCatCnbvConceptos(Long idCnbvConceptos) {
		this.idCnbvConceptos = idCnbvConceptos;
	}

	/** full constructor */
	public FmatfTCatCnbvConceptos(Long idCnbvConceptos, String nivel1, String nivel2, String nivel3, String nivel4, String nivel5, String descripcion, Integer banderaReporte, Set<FmatfTRptCnbvGuia> fmatfTRptCnbvGuias) {
		this.idCnbvConceptos = idCnbvConceptos;
		this.nivel1 = nivel1;
		this.nivel2 = nivel2;
		this.nivel3 = nivel3;
		this.nivel4 = nivel4;
		this.nivel5 = nivel5;
		this.descripcion = descripcion;
		this.banderaReporte = banderaReporte;
		this.fmatfTRptCnbvGuias = fmatfTRptCnbvGuias;
	}

	// Property accessors

	public Long getIdCnbvConceptos() {
		return this.idCnbvConceptos;
	}

	public void setIdCnbvConceptos(Long idCnbvConceptos) {
		this.idCnbvConceptos = idCnbvConceptos;
	}

	public String getNivel1() {
		return this.nivel1;
	}

	public void setNivel1(String nivel1) {
		this.nivel1 = nivel1;
	}

	public String getNivel2() {
		return this.nivel2;
	}

	public void setNivel2(String nivel2) {
		this.nivel2 = nivel2;
	}

	public String getNivel3() {
		return this.nivel3;
	}

	public void setNivel3(String nivel3) {
		this.nivel3 = nivel3;
	}

	public String getNivel4() {
		return this.nivel4;
	}

	public void setNivel4(String nivel4) {
		this.nivel4 = nivel4;
	}

	public String getNivel5() {
		return this.nivel5;
	}

	public void setNivel5(String nivel5) {
		this.nivel5 = nivel5;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Integer getBanderaReporte() {
		return this.banderaReporte;
	}

	public void setBanderaReporte(Integer banderaReporte) {
		this.banderaReporte = banderaReporte;
	}

	public Set<FmatfTRptCnbvGuia> getFmatfTRptCnbvGuias() {
		return this.fmatfTRptCnbvGuias;
	}

	public void setFmatfTRptCnbvGuias(Set<FmatfTRptCnbvGuia> fmatfTRptCnbvGuias) {
		this.fmatfTRptCnbvGuias = fmatfTRptCnbvGuias;
	}

}