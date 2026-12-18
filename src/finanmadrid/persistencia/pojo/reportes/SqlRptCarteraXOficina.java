package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * @author amarroqu
 * 
 */
@SuppressWarnings("serial")
public class SqlRptCarteraXOficina implements Serializable {

	private String oficina;
	private Long numeroContratos;
	private Double saldoCapital;
	private Double capitalImpagado;
	private Long recibosImpagados;
	private Double mesesAtrasoProm;
	
	public SqlRptCarteraXOficina() {
		super();
	}

	public SqlRptCarteraXOficina(String oficina, Long numeroContratos, Double saldoCapital, Double capitalImpagado, Long recibosImpagados, Double mesesAtrasoProm) {
		super();
		this.oficina = oficina;
		this.numeroContratos = numeroContratos;
		this.saldoCapital = saldoCapital;
		this.capitalImpagado = capitalImpagado;
		this.recibosImpagados = recibosImpagados;
		this.mesesAtrasoProm = mesesAtrasoProm;
	}

	public String getOficina() {
		return oficina;
	}

	public void setOficina(String oficina) {
		this.oficina = oficina;
	}

	public Long getNumeroContratos() {
		return numeroContratos;
	}

	public void setNumeroContratos(Long numeroContratos) {
		this.numeroContratos = numeroContratos;
	}

	public Double getSaldoCapital() {
		return saldoCapital;
	}

	public void setSaldoCapital(Double saldoCapital) {
		this.saldoCapital = saldoCapital;
	}

	public Double getCapitalImpagado() {
		return capitalImpagado;
	}

	public void setCapitalImpagado(Double capitalImpagado) {
		this.capitalImpagado = capitalImpagado;
	}

	public Long getRecibosImpagados() {
		return recibosImpagados;
	}

	public void setRecibosImpagados(Long recibosImpagados) {
		this.recibosImpagados = recibosImpagados;
	}

	public Double getMesesAtrasoProm() {
		return mesesAtrasoProm;
	}

	public void setMesesAtrasoProm(Double mesesAtrasoProm) {
		this.mesesAtrasoProm = mesesAtrasoProm;
	}
	
}
