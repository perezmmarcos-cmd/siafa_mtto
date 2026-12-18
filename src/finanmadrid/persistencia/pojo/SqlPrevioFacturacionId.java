package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class SqlPrevioFacturacionId implements Serializable {

	private Long idFactura;
	private Long numeroRecibo;
	private Long numeroContrato;
	private String concepto;
	
	public SqlPrevioFacturacionId(){
		super();
	}
	
	public SqlPrevioFacturacionId(Long idFactura, Long numeroRecibo, Long numeroContrato, String concepto){
		super();
		this.idFactura = idFactura;
		this.numeroRecibo = numeroRecibo;
		this.numeroContrato = numeroContrato;
		this.concepto = concepto;
	}

	public Long getIdFactura() {
		return idFactura;
	}

	public void setIdFactura(Long idFactura) {
		this.idFactura = idFactura;
	}

	public Long getNumeroRecibo() {
		return numeroRecibo;
	}

	public void setNumeroRecibo(Long numeroRecibo) {
		this.numeroRecibo = numeroRecibo;
	}

	public Long getNumeroContrato() {
		return numeroContrato;
	}

	public void setNumeroContrato(Long numeroContrato) {
		this.numeroContrato = numeroContrato;
	}

	public String getConcepto() {
		return concepto;
	}

	public void setConcepto(String concepto) {
		this.concepto = concepto;
	}
	
	
	
}
