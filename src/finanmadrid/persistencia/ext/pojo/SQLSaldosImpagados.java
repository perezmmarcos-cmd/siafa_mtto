package finanmadrid.persistencia.ext.pojo;

public class SQLSaldosImpagados {
	
	private Long idOper = null;
	
	private Long saldo = null;
	
	private Long recibos = null;
	
	private Long ria = null;
	
	
	public SQLSaldosImpagados(){
		
	}
	
	/// Full constructor
	
	
	public SQLSaldosImpagados(Long idOper, Long saldo, Long recibos, Long ria){
		this.idOper=idOper;
		this.saldo = saldo;
		this.recibos = recibos;
		this.ria = ria;
		
	}
	


	public Long getIdOper() {
		return idOper;
	}


	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}


	public Long getSaldo() {
		return saldo;
	}


	public void setSaldo(Long saldo) {
		this.saldo = saldo;
	}


	public Long getRecibos() {
		return recibos;
	}


	public void setRecibos(Long recibos) {
		this.recibos = recibos;
	}


	public Long getRia() {
		return ria;
	}


	public void setRia(Long ria) {
		this.ria = ria;
	}
	
	
	
	
	
	
	

}
