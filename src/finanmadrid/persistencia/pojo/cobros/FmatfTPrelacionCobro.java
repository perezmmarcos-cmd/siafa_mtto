package finanmadrid.persistencia.pojo.cobros;

/**
 * FmatfTGuiaPrelacionCobro entity. @author MyEclipse Persistence Tools
 */

public class FmatfTPrelacionCobro implements java.io.Serializable {


	private static final long serialVersionUID = 3261651414819716924L;
	
	private Long idConceptoCobro;
	private FmatfTCatConceptoCobros fmatfTCatConceptoCobros;
	private Long numSecuencia;
	private String campo;

	// Constructors

	/** default constructor */
	public FmatfTPrelacionCobro() {
	}

	/** full constructor */
	public FmatfTPrelacionCobro(Long idConceptoCobro, FmatfTCatConceptoCobros fmatfTCatConceptoCobros, Long numSecuencia, String campo) {
		this.idConceptoCobro = idConceptoCobro;
		this.fmatfTCatConceptoCobros = fmatfTCatConceptoCobros;
		this.numSecuencia = numSecuencia;
		this.campo = campo;
	}

	// Property accessors

	public Long getIdConceptoCobro() {
		return this.idConceptoCobro;
	}

	public void setIdConceptoCobro(Long idConceptoCobro) {
		this.idConceptoCobro = idConceptoCobro;
	}

	public FmatfTCatConceptoCobros getFmatfTCatConceptoCobros() {
		return this.fmatfTCatConceptoCobros;
	}

	public void setFmatfTCatConceptoCobros(FmatfTCatConceptoCobros fmatfTCatConceptoCobros) {
		this.fmatfTCatConceptoCobros = fmatfTCatConceptoCobros;
	}

	public Long getNumSecuencia() {
		return numSecuencia;
	}

	public void setNumSecuencia(Long numSecuencia) {
		this.numSecuencia = numSecuencia;
	}

	public String getCampo() {
		return this.campo;
	}

	public void setCampo(String campo) {
		this.campo = campo;
	}

}