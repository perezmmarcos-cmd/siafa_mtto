package finanmadrid.persistencia.pojo.seguros;

/**
 * FmatfTCatAseguradoraBrokerId entity. @author MyEclipse Persistence Tools
 */

public class FmatfTCatAseguradoraBrokerId implements java.io.Serializable {

	// Fields

	private static final long serialVersionUID = -7925656364338928193L;
	
	private FmatfTCatTipoBroker fmatfTCatTipoBroker;
	private FmatfTCatAseguradoras fmatfTCatAseguradoras;

	// Constructors

	/** default constructor */
	public FmatfTCatAseguradoraBrokerId() {
	}

	/** full constructor */
	public FmatfTCatAseguradoraBrokerId(Long idTipoBroker, Long idAseguradora) {
		this.fmatfTCatTipoBroker = new FmatfTCatTipoBroker(idTipoBroker);
		this.fmatfTCatAseguradoras = new FmatfTCatAseguradoras(idAseguradora);
	}

	// Property accessors

	

	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof FmatfTCatAseguradoraBrokerId))
			return false;
		FmatfTCatAseguradoraBrokerId castOther = (FmatfTCatAseguradoraBrokerId) other;

		return ((this.fmatfTCatTipoBroker.getIdTipoBroker() == castOther.fmatfTCatTipoBroker.getIdTipoBroker()) || (this
				.fmatfTCatTipoBroker.getIdTipoBroker() != null
				&& castOther.fmatfTCatTipoBroker.getIdTipoBroker() != null && this
				.fmatfTCatTipoBroker.getIdTipoBroker().equals(castOther.fmatfTCatTipoBroker.getIdTipoBroker())))
				&& ((this.fmatfTCatAseguradoras.getIdAseguradora() == castOther.fmatfTCatAseguradoras.getIdAseguradora()) || (this
						.fmatfTCatAseguradoras.getIdAseguradora() != null
						&& castOther.fmatfTCatAseguradoras.getIdAseguradora() != null && this
						.fmatfTCatAseguradoras.getIdAseguradora()
						.equals(castOther.fmatfTCatAseguradoras.getIdAseguradora())));
	}

	public FmatfTCatTipoBroker getFmatfTCatTipoBroker() {
		return fmatfTCatTipoBroker;
	}

	public void setFmatfTCatTipoBroker(FmatfTCatTipoBroker fmatfTCatTipoBroker) {
		this.fmatfTCatTipoBroker = fmatfTCatTipoBroker;
	}

	public FmatfTCatAseguradoras getFmatfTCatAseguradoras() {
		return fmatfTCatAseguradoras;
	}

	public void setFmatfTCatAseguradoras(FmatfTCatAseguradoras fmatfTCatAseguradoras) {
		this.fmatfTCatAseguradoras = fmatfTCatAseguradoras;
	}

	public int hashCode() {
		int result = 17;

		result = 37
				* result
				+ (fmatfTCatTipoBroker.getIdTipoBroker() == null ? 0 : this.fmatfTCatTipoBroker.getIdTipoBroker()
						.hashCode());
		result = 37
				* result
				+ (fmatfTCatAseguradoras.getIdAseguradora() == null ? 0 : this.fmatfTCatAseguradoras.getIdAseguradora()
						.hashCode());
		return result;
	}

}