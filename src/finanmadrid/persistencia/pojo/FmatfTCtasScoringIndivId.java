package finanmadrid.persistencia.pojo;


/**
 * ScoringPerfil entity. @author MyEclipse Persistence Tools
 * @author mpm
 */
public class FmatfTCtasScoringIndivId implements java.io.Serializable {

	private static final long serialVersionUID = 1L;
	
	// Fields
	private Long idScoringIndividual;
	private Integer idCredito;
	
	
	
	public FmatfTCtasScoringIndivId() {
		super();
		// TODO Auto-generated constructor stub
	}
	public FmatfTCtasScoringIndivId(Long idScoringIndividual, Integer idCredito) {
		super();
		this.idScoringIndividual = idScoringIndividual;
		this.idCredito = idCredito;
	}
	public Long getIdScoringIndividual() {
		return idScoringIndividual;
	}
	public void setIdScoringIndividual(Long idScoringIndividual) {
		this.idScoringIndividual = idScoringIndividual;
	}
	public Integer getIdCredito() {
		return idCredito;
	}
	public void setIdCredito(Integer idCredito) {
		this.idCredito = idCredito;
	}
	
	
}
