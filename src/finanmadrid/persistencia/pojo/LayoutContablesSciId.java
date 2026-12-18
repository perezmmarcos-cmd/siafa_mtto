package finanmadrid.persistencia.pojo;

@SuppressWarnings("serial")
public class LayoutContablesSciId implements java.io.Serializable{

	private Long idContable;
	private Long idProsOper;
	
	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public Long getIdContable() {
		return idContable;
	}

	public void setIdContable(Long idContable) {
		this.idContable = idContable;
	}
	
}
