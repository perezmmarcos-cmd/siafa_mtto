package finanmadrid.persistencia.pojo;

import java.io.Serializable;

/**
 * 
 * @author amarroqu
 *
 */
public class SqlRIA implements Serializable {
	private static final long serialVersionUID = 1L;

	private Long idOper;
	private Long recibo;
	private Double saldoCapital;
	private Double capitalCobrado;
	private Double interesCobrado;
	private Double ivaCobrado;
	private Long mesesAtraso;
	
	
	
	public SqlRIA() {
		super();
	}
	
	public SqlRIA(Long idOper, Long recibo, Double saldoCapital, Double capitalCobrado, Double interesCobrado, Double ivaCobrado, Long mesesAtraso) {
		super();
		this.idOper = idOper;
		this.recibo = recibo;
		this.saldoCapital = saldoCapital;
		this.capitalCobrado = capitalCobrado;
		this.interesCobrado = interesCobrado;
		this.ivaCobrado = ivaCobrado;
		this.mesesAtraso = mesesAtraso;
	}
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public Long getRecibo() {
		return recibo;
	}
	public void setRecibo(Long recibo) {
		this.recibo = recibo;
	}
	public Double getSaldoCapital() {
		return saldoCapital;
	}
	public void setSaldoCapital(Double saldoCapital) {
		this.saldoCapital = saldoCapital;
	}
	public Double getCapitalCobrado() {
		return capitalCobrado;
	}
	public void setCapitalCobrado(Double capitalCobrado) {
		this.capitalCobrado = capitalCobrado;
	}
	public Double getInteresCobrado() {
		return interesCobrado;
	}
	public void setInteresCobrado(Double interesCobrado) {
		this.interesCobrado = interesCobrado;
	}
	public Double getIvaCobrado() {
		return ivaCobrado;
	}
	public void setIvaCobrado(Double ivaCobrado) {
		this.ivaCobrado = ivaCobrado;
	}
	public Long getMesesAtraso() {
		return mesesAtraso;
	}
	public void setMesesAtraso(Long mesesAtraso) {
		this.mesesAtraso = mesesAtraso;
	}
	
}
