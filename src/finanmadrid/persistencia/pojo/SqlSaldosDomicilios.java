package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class SqlSaldosDomicilios implements Serializable 
{
	private Long idOper;
	private SaldosImpagados saldosImpagados;
	private Domicilios domicilios;
	
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public Domicilios getDomicilios() {
		return domicilios;
	}
	public void setDomicilios(Domicilios domicilios) {
		this.domicilios = domicilios;
	}
	public SaldosImpagados getSaldosImpagados() {
		return saldosImpagados;
	}
	public void setSaldosImpagados(SaldosImpagados saldosImpagados) {
		this.saldosImpagados = saldosImpagados;
	}
	
}
