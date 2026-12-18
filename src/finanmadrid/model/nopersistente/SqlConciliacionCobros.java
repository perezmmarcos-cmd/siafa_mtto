package finanmadrid.model.nopersistente;

import java.util.Date;

 

public class SqlConciliacionCobros {

	// Fields
	
	private Long idCobro;
	private Date fechaAuditoria;
	private Long idBanco;
	private Long idTipoCobro;
	private String banco;
	private String archivo;	
	private Long cobrosAplicados;
	private Long cobrosCargados;
	private Double saldoCargado;
	private Double saldoAplicado;
	private Double saldoAplicadoEnConta;
	
	
	public SqlConciliacionCobros() {
		super();
	}

	public SqlConciliacionCobros(Long idBanco, String banco, String archivo, Long cobrosAplicados, Long cobrosCargados, Double saldoCargado, Double saldoAplicado, Double saldoAplicadoEnConta) {
		super();
		this.idBanco = idBanco;
		this.banco = banco;
		this.archivo = archivo;
		this.cobrosAplicados = cobrosAplicados;
		this.cobrosCargados = cobrosCargados;
		this.saldoCargado = saldoCargado;
		this.saldoAplicado = saldoAplicado;
		this.saldoAplicadoEnConta = saldoAplicadoEnConta;
	}

	public Long getIdCobro() {
		return idCobro;
	}

	public void setIdCobro(Long idCobro) {
		this.idCobro = idCobro;
	}

	public Date getFechaAuditoria() {
		return fechaAuditoria;
	}

	public void setFechaAuditoria(Date fechaAuditoria) {
		this.fechaAuditoria = fechaAuditoria;
	}

	public Long getIdBanco() {
		return idBanco;
	}
	
	public void setIdBanco(Long idBanco) {
		this.idBanco = idBanco;
	}
	
	public Long getIdTipoCobro() {
		return idTipoCobro;
	}

	public void setIdTipoCobro(Long idTipoCobro) {
		this.idTipoCobro = idTipoCobro;
	}

	public String getArchivo() {
		return archivo;
	}
	
	public void setArchivo(String archivo) {
		this.archivo = archivo;
	}
	
	public Long getCobrosAplicados() {
		return cobrosAplicados;
	}
	
	public void setCobrosAplicados(Long cobrosAplicados) {
		this.cobrosAplicados = cobrosAplicados;
	}

	public Long getCobrosCargados() {
		return cobrosCargados;
	}


	public void setCobrosCargados(Long cobrosCargados) {
		this.cobrosCargados = cobrosCargados;
	}


	public Double getSaldoCargado() {
		return saldoCargado;
	}


	public void setSaldoCargado(Double saldoCargado) {
		this.saldoCargado = saldoCargado;
	}


	public Double getSaldoAplicado() {
		return saldoAplicado;
	}


	public void setSaldoAplicado(Double saldoAplicado) {
		this.saldoAplicado = saldoAplicado;
	}


	public Double getSaldoAplicadoEnConta() {
		return saldoAplicadoEnConta;
	}


	public void setSaldoAplicadoEnConta(Double saldoAplicadoEnConta) {
		this.saldoAplicadoEnConta = saldoAplicadoEnConta;
	}
	
	public String getBanco() {
		return banco;
	}

	public void setBanco(String banco) {
		this.banco = banco;
	}
	

	@Override
	public String toString() {
		return "ConteoCobros [archivo=" + archivo + ", cobrosAplicados=" + cobrosAplicados +  ", id_banco=" + idBanco + "]";
	}
}
