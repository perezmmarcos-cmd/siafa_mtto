package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

@SuppressWarnings("serial") 
public class SqlWelcomeCarteraCobranza implements Serializable {

	private Long idOper;
	
	public SqlWelcomeCarteraCobranza(){
		super();
	}
	
	public SqlWelcomeCarteraCobranza(Long idOper){
		super();
		this.idOper = idOper;
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	
	

}

