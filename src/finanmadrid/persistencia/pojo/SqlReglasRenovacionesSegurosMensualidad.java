package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class SqlReglasRenovacionesSegurosMensualidad implements Serializable{
	private Long   idOper;
	private Long   numeroRecibo;
	
	public SqlReglasRenovacionesSegurosMensualidad() {
		super();
	}

	public SqlReglasRenovacionesSegurosMensualidad(Long idOper, Long numeroRecibo) {
		super();
		this.idOper = idOper;
		this.numeroRecibo = numeroRecibo;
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

