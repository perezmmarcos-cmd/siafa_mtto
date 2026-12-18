package finanmadrid.persistencia.pojo;

/**
 * SaldosInicialesDiciembre entity. @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class SaldosInicialesDiciembre implements java.io.Serializable {

	// Fields

	private SaldosInicialesDiciembreId id;

	// Constructors

	/** default constructor */
	public SaldosInicialesDiciembre() {
	}

	/** full constructor */
	public SaldosInicialesDiciembre(SaldosInicialesDiciembreId id) {
		this.id = id;
	}

	// Property accessors

	public SaldosInicialesDiciembreId getId() {
		return this.id;
	}

	public void setId(SaldosInicialesDiciembreId id) {
		this.id = id;
	}

}