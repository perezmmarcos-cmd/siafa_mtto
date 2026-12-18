package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

@SuppressWarnings("serial")
public class RptProvisionInteresesId  implements Serializable{
	private String numeroContrato;
	private Long  numeroRecibo;
	
	public String getNumeroContrato() {
		return numeroContrato;
	}
	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}
	public Long getNumeroRecibo() {
		return numeroRecibo;
	}
	public void setNumeroRecibo(Long numeroRecibo) {
		this.numeroRecibo = numeroRecibo;
	}	
}
