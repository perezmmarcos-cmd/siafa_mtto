package finanmadrid.persistencia.pojo;

@SuppressWarnings("serial")
public class ReporteComercialEPRCId implements java.io.Serializable {

	private Long idPersona;
	private Long tp;

	public ReporteComercialEPRCId() {
	}

	public ReporteComercialEPRCId(Long idPersona, Long tp) {
		super();
		this.idPersona = idPersona;
		this.tp = tp;
	}

	
	
	public Long getIdPersona() {
		return idPersona;
	}

	public void setIdPersona(Long idPersona) {
		this.idPersona = idPersona;
	}

	public Long getTp() {
		return tp;
	}

	public void setTp(Long tp) {
		this.tp = tp;
	}


		

}