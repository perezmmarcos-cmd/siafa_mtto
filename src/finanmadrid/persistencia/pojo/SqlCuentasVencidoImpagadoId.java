package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlCuentasVencidoImpagadoId  implements Serializable {
	private static final long serialVersionUID = 1L;
	
	private Long idOper;
	private Long  numeroRecibo;
	//private String tipoAplicacion;

	public SqlCuentasVencidoImpagadoId(Long idOper, Long numeroRecibo
			) {
		super();
		this.idOper = idOper;
		this.numeroRecibo = numeroRecibo;
		//this.tipoAplicacion = tipoAplicacion;
	}

	public SqlCuentasVencidoImpagadoId(){
		
	}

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
