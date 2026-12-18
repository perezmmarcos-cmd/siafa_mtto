package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlConteoSubprime implements Serializable {
	private static final long serialVersionUID = 767920478029785505L;
	
	private Long idPersona;
	private Long total;
	
	public SqlConteoSubprime() {
		super();
	}

	public SqlConteoSubprime(Long idPersona, Long total) {
		super();
		this.idPersona = idPersona;
		this.total = total;
	}

	public Long getIdPersona() {
		return idPersona;
	}

	public void setIdPersona(Long idPersona) {
		this.idPersona = idPersona;
	}

	public Long getTotal() {
		return total;
	}

	public void setTotal(Long total) {
		this.total = total;
	}

	
}
