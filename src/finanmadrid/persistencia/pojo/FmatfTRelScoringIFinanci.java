package finanmadrid.persistencia.pojo;

/**
 * FmatfTRelScorMercaCambia entity. @author MyEclipse Persistence Tools
 */

public class FmatfTRelScoringIFinanci implements java.io.Serializable {

	private static final long serialVersionUID = -409151401456319L;
	// Fields

	private FmatfTRelScoringIFinanciId id;

	// Constructors

	/** default constructor */
	public FmatfTRelScoringIFinanci() {
	}

	/** full constructor */
	public FmatfTRelScoringIFinanci(FmatfTRelScoringIFinanciId id) {
		this.id = id;
	}
	
	public FmatfTRelScoringIFinanci(Long idScoringPerfil, Long idMcv) {
		this.id = new FmatfTRelScoringIFinanciId(idScoringPerfil, idMcv);
	}

	// Property accessors

	public FmatfTRelScoringIFinanciId getId() {
		return this.id;
	}

	public void setId(FmatfTRelScoringIFinanciId id) {
		this.id = id;
	}

}