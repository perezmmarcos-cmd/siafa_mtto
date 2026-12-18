package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class MasivoAsignaCondonaMoratoriosId implements Serializable{
	private static final long serialVersionUID = 1L;
	
	private Long numeroRecibo;
	private Long idOper;
	
	public MasivoAsignaCondonaMoratoriosId() {
		super();
	}

	public MasivoAsignaCondonaMoratoriosId(Long numeroRecibo, Long idOper) {
		super();
		this.numeroRecibo = numeroRecibo;
		this.idOper = idOper;
	}

	public Long getNumeroRecibo() {
		return numeroRecibo;
	}

	public void setNumeroRecibo(Long numeroRecibo) {
		this.numeroRecibo = numeroRecibo;
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	
	
	

}
