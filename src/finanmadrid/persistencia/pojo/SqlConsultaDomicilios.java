package finanmadrid.persistencia.pojo;

/**
 * 
 * @author flagunas
 * 
 */
public class SqlConsultaDomicilios implements java.io.Serializable {

	private static final long serialVersionUID = 1L;
	private Domicilios domicilio;
	private Cp cp;
	private DomiciliosId domiciliosId;
	private String tipoDomicilio;

	public Domicilios getDomicilio() {
		return domicilio;
	}

	public void setDomicilio(Domicilios domicilio) {
		this.domicilio = domicilio;
	}

	public Cp getCp() {
		return cp;
	}

	public void setCp(Cp cp) {
		this.cp = cp;
	}

	public DomiciliosId getDomiciliosId() {
		return domiciliosId;
	}

	public void setDomiciliosId(DomiciliosId domiciliosId) {
		this.domiciliosId = domiciliosId;
	}

	public String getTipoDomicilio() {
		return tipoDomicilio;
	}

	public void setTipoDomicilio(String tipoDomicilio) {
		this.tipoDomicilio = tipoDomicilio;
	}
}
