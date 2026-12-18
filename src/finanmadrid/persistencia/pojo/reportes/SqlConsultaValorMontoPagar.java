package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

@SuppressWarnings("serial")
public class SqlConsultaValorMontoPagar implements Serializable {

	private SqlConsultaValorMontoPagarId id;
	
	public SqlConsultaValorMontoPagar() {
		super();
	}
	
	public SqlConsultaValorMontoPagar(SqlConsultaValorMontoPagarId id) {
		super();
		this.id = id;
	}

	public SqlConsultaValorMontoPagarId getId() {
		return id;
	}

	public void setId(SqlConsultaValorMontoPagarId id) {
		this.id = id;
	}
	
	


	
	
}
