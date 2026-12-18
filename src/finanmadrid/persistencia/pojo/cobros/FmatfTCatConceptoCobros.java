package finanmadrid.persistencia.pojo.cobros;

import java.util.HashSet;
import java.util.Set;

import finanmadrid.persistencia.pojo.FmatfTCatAccesorioAmortiza;

/**
 * FmatfTCatConceptoCobros entity. @author MyEclipse Persistence Tools
 */

public class FmatfTCatConceptoCobros implements java.io.Serializable {

	private static final long serialVersionUID = 459560470020909724L;

	private Long idConcepto;
	private FmatfTCatTipoConceptoCbr fmatfTCatTipoConceptoCbr;
	private FmatfTCatAccesorioAmortiza fmatfTCatAccesorioAmortiza;
	private String descripcion;
	private Set<FmatfTPrelacionCobro> fmatfTGuiaPrelacionCobros = new HashSet<FmatfTPrelacionCobro>(0);

	// Constructors

	/** default constructor */
	public FmatfTCatConceptoCobros() {
	}

	/** minimal constructor */
	public FmatfTCatConceptoCobros(Long idConcepto, FmatfTCatTipoConceptoCbr fmatfTCatTipoConceptoCbr, String descripcion) {
		this.idConcepto = idConcepto;
		this.fmatfTCatTipoConceptoCbr = fmatfTCatTipoConceptoCbr;
		this.descripcion = descripcion;
	}

	/** full constructor */
	public FmatfTCatConceptoCobros(Long idConcepto, FmatfTCatTipoConceptoCbr fmatfTCatTipoConceptoCbr, FmatfTCatAccesorioAmortiza fmatfTCatAccesorioAmortiza, String descripcion,
			Set<FmatfTPrelacionCobro> fmatfTGuiaPrelacionCobros) {
		this.idConcepto = idConcepto;
		this.fmatfTCatTipoConceptoCbr = fmatfTCatTipoConceptoCbr;
		this.fmatfTCatAccesorioAmortiza = fmatfTCatAccesorioAmortiza;
		this.descripcion = descripcion;
		this.fmatfTGuiaPrelacionCobros = fmatfTGuiaPrelacionCobros;
	}

	// Property accessors

	public Long getIdConcepto() {
		return this.idConcepto;
	}

	public void setIdConcepto(Long idConcepto) {
		this.idConcepto = idConcepto;
	}

	public FmatfTCatTipoConceptoCbr getFmatfTCatTipoConceptoCbr() {
		return this.fmatfTCatTipoConceptoCbr;
	}

	public void setFmatfTCatTipoConceptoCbr(FmatfTCatTipoConceptoCbr fmatfTCatTipoConceptoCbr) {
		this.fmatfTCatTipoConceptoCbr = fmatfTCatTipoConceptoCbr;
	}

	public FmatfTCatAccesorioAmortiza getFmatfTCatAccesorioAmortiza() {
		return this.fmatfTCatAccesorioAmortiza;
	}

	public void setFmatfTCatAccesorioAmortiza(FmatfTCatAccesorioAmortiza fmatfTCatAccesorioAmortiza) {
		this.fmatfTCatAccesorioAmortiza = fmatfTCatAccesorioAmortiza;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Set<FmatfTPrelacionCobro> getFmatfTGuiaPrelacionCobros() {
		return this.fmatfTGuiaPrelacionCobros;
	}

	public void setFmatfTGuiaPrelacionCobros(Set<FmatfTPrelacionCobro> fmatfTGuiaPrelacionCobros) {
		this.fmatfTGuiaPrelacionCobros = fmatfTGuiaPrelacionCobros;
	}

}