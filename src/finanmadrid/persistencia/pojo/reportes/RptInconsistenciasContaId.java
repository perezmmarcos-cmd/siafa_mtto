package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

@SuppressWarnings("serial")
public class RptInconsistenciasContaId  implements Serializable{
	private Long 	idOper;
	private Long 	numeroRecibo;
	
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
