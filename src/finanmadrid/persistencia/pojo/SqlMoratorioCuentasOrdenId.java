package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlMoratorioCuentasOrdenId implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = -3083082573499952355L;
	Long idOper;
	Long numeroRecibo;
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public Long getNumeroRecibo() {
		return numeroRecibo;
	}
	public void setNumeroRecibo(Long numeroRecibo) {
		this.numeroRecibo = numeroRecibo;
	}
	
}
