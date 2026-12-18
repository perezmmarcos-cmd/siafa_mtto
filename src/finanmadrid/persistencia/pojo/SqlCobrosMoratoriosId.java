package finanmadrid.persistencia.pojo;

import java.io.Serializable;


public class SqlCobrosMoratoriosId  implements Serializable {
	private static final long serialVersionUID = 1L;
	
	private Long   idOper;
	private Long   recibo;
	
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public Long getRecibo() {
		return recibo;
	}
	public void setRecibo(Long recibo) {
		this.recibo = recibo;
	}
	
}
