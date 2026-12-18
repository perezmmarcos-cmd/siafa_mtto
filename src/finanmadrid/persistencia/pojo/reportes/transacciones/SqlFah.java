/**
 * 
 */
package finanmadrid.persistencia.pojo.reportes.transacciones;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

import org.hibernate.annotations.Immutable;

/**
 * @author AMARROQUIN
 * 
 */
@Entity
@Immutable
public class SqlFah {

	private Long id;
	private String cabeceroLinea;
	private String numeracionTransaccion;
	private String source;
	private Double totalAmount;
	private String txnType;
	private String txnNum;
	private Date glDate;
	private String ledgerId;
	private String hId1;
	private Long lineNumber;
	private String distType;
	private String distType1;
	private String distType2;
	private String distType3;
	private String distType4;
	private String distType5;
	private String distType6;
	private String distType7;
	private Double enteredAmount;
	private String enteredCurrency;
	private Double accountedAmount;
	private String accountedCurrency;
	private String exchangeRateType;
	private String exchangeRate;
	private String exchangeRateDate;
	private String lnId1;
	private String lnId3;
	private String lnId4;
	private String lnId5;
	private String lnId6;
	private String lnId7;
	private String lnId8;
	private String attributeLn1;
	private String attributeLn2;
	private Date fechaLiquidacion;
	private String createdBy;
	
	public SqlFah() {
		super();
	}

	public SqlFah(Long id, String cabeceroLinea, String numeracionTransaccion, String source, Double totalAmount, String txnType, String txnNum, Date glDate, String ledgerId, String hId1,
			Long lineNumber, String distType, String distType1, String distType2, String distType3, String distType4, String distType5, String distType6, String distType7, Double enteredAmount,
			String enteredCurrency, Double accountedAmount, String accountedCurrency, String exchangeRateType, String exchangeRate, String exchangeRateDate, String lnId1, String lnId3, String lnId4,
			String lnId5, String lnId6, String lnId7, String lnId8, String attributeLn1, String attributeLn2, Date fechaLiquidacion, String createdBy) {
		super();
		this.id = id;
		this.cabeceroLinea = cabeceroLinea;
		this.numeracionTransaccion = numeracionTransaccion;
		this.source = source;
		this.totalAmount = totalAmount;
		this.txnType = txnType;
		this.txnNum = txnNum;
		this.glDate = glDate;
		this.ledgerId = ledgerId;
		this.hId1 = hId1;
		this.lineNumber = lineNumber;
		this.distType = distType;
		this.distType1 = distType1;
		this.distType2 = distType2;
		this.distType3 = distType3;
		this.distType4 = distType4;
		this.distType5 = distType5;
		this.distType6 = distType6;
		this.distType7 = distType7;
		this.enteredAmount = enteredAmount;
		this.enteredCurrency = enteredCurrency;
		this.accountedAmount = accountedAmount;
		this.accountedCurrency = accountedCurrency;
		this.exchangeRateType = exchangeRateType;
		this.exchangeRate = exchangeRate;
		this.exchangeRateDate = exchangeRateDate;
		this.lnId1 = lnId1;
		this.lnId3 = lnId3;
		this.lnId4 = lnId4;
		this.lnId5 = lnId5;
		this.lnId6 = lnId6;
		this.lnId7 = lnId7;
		this.lnId8 = lnId8;
		this.attributeLn1 = attributeLn1;
		this.attributeLn2 = attributeLn2;
		this.fechaLiquidacion = fechaLiquidacion;
		this.createdBy = createdBy;
	}

	@Id
	@Column(name="id")
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	@Column(name="CABECERO_LINEA")
	public String getCabeceroLinea() {
		return cabeceroLinea;
	}

	public void setCabeceroLinea(String cabeceroLinea) {
		this.cabeceroLinea = cabeceroLinea;
	}

	@Column(name="NUMERACION_TRANSACCION")
	public String getNumeracionTransaccion() {
		return numeracionTransaccion;
	}

	public void setNumeracionTransaccion(String numeracionTransaccion) {
		this.numeracionTransaccion = numeracionTransaccion;
	}

	@Column(name="SOURCE")
	public String getSource() {
		return source;
	}

	public void setSource(String source) {
		this.source = source;
	}

	@Column(name="TOTAL_AMOUNT")
	public Double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}

	@Column(name="TXN_TYPE")
	public String getTxnType() {
		return txnType;
	}

	public void setTxnType(String txnType) {
		this.txnType = txnType;
	}

	@Column(name="TXN_NUM")
	public String getTxnNum() {
		return txnNum;
	}

	public void setTxnNum(String txnNum) {
		this.txnNum = txnNum;
	}

	@Column(name="GL_DATE")
	public Date getGlDate() {
		return glDate;
	}

	public void setGlDate(Date glDate) {
		this.glDate = glDate;
	}

	@Column(name="LEDGER_ID")
	public String getLedgerId() {
		return ledgerId;
	}

	public void setLedgerId(String ledgerId) {
		this.ledgerId = ledgerId;
	}

	@Column(name="H_ID_1")
	public String getHId1() {
		return hId1;
	}

	public void setHId1(String hId1) {
		this.hId1 = hId1;
	}

	@Column(name="LINE_NUMBER")
	public Long getLineNumber() {
		return lineNumber;
	}

	public void setLineNumber(Long lineNumber) {
		this.lineNumber = lineNumber;
	}

	@Column(name="DIST_TYPE")
	public String getDistType() {
		return distType;
	}

	public void setDistType(String distType) {
		this.distType = distType;
	}

	@Column(name="DIST_TYPE1")
	public String getDistType1() {
		return distType1;
	}

	public void setDistType1(String distType1) {
		this.distType1 = distType1;
	}

	@Column(name="DIST_TYPE2")
	public String getDistType2() {
		return distType2;
	}

	public void setDistType2(String distType2) {
		this.distType2 = distType2;
	}

	@Column(name="DIST_TYPE3")
	public String getDistType3() {
		return distType3;
	}

	public void setDistType3(String distType3) {
		this.distType3 = distType3;
	}
	
	@Column(name="DIST_TYPE4")
	public String getDistType4() {
		return distType4;
	}

	public void setDistType4(String distType4) {
		this.distType4 = distType4;
	}

	@Column(name="DIST_TYPE5")
	public String getDistType5() {
		return distType5;
	}

	public void setDistType5(String distType5) {
		this.distType5 = distType5;
	}

	@Column(name="DIST_TYPE6")
	public String getDistType6() {
		return distType6;
	}

	public void setDistType6(String distType6) {
		this.distType6 = distType6;
	}

	@Column(name="DIST_TYPE7")
	public String getDistType7() {
		return distType7;
	}

	public void setDistType7(String distType7) {
		this.distType7 = distType7;
	}

	@Column(name="ENTERED_AMOUNT")
	public Double getEnteredAmount() {
		return enteredAmount;
	}

	public void setEnteredAmount(Double enteredAmount) {
		this.enteredAmount = enteredAmount;
	}

	@Column(name="ENTERED_CURRENCY")
	public String getEnteredCurrency() {
		return enteredCurrency;
	}

	public void setEnteredCurrency(String enteredCurrency) {
		this.enteredCurrency = enteredCurrency;
	}

	@Column(name="ACCOUNTED_AMOUNT")
	public Double getAccountedAmount() {
		return accountedAmount;
	}

	public void setAccountedAmount(Double accountedAmount) {
		this.accountedAmount = accountedAmount;
	}

	@Column(name="ACCOUNTED_CURRENCY")
	public String getAccountedCurrency() {
		return accountedCurrency;
	}

	public void setAccountedCurrency(String accountedCurrency) {
		this.accountedCurrency = accountedCurrency;
	}

	@Column(name="EXCHANGE_RATE_TYPE")
	public String getExchangeRateType() {
		return exchangeRateType;
	}

	public void setExchangeRateType(String exchangeRateType) {
		this.exchangeRateType = exchangeRateType;
	}

	@Column(name="EXCHANGE_RATE")
	public String getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(String exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	@Column(name="EXCHANGE_RATE_DATE")
	public String getExchangeRateDate() {
		return exchangeRateDate;
	}

	public void setExchangeRateDate(String exchangeRateDate) {
		this.exchangeRateDate = exchangeRateDate;
	}

	@Column(name="LN_ID_1")
	public String getLnId1() {
		return lnId1;
	}

	public void setLnId1(String lnId1) {
		this.lnId1 = lnId1;
	}

	@Column(name="LN_ID_3")
	public String getLnId3() {
		return lnId3;
	}

	public void setLnId3(String lnId3) {
		this.lnId3 = lnId3;
	}

	@Column(name="LN_ID_4")
	public String getLnId4() {
		return lnId4;
	}

	public void setLnId4(String lnId4) {
		this.lnId4 = lnId4;
	}

	@Column(name="LN_ID_5")
	public String getLnId5() {
		return lnId5;
	}

	public void setLnId5(String lnId5) {
		this.lnId5 = lnId5;
	}

	@Column(name="LN_ID_6")
	public String getLnId6() {
		return lnId6;
	}

	public void setLnId6(String lnId6) {
		this.lnId6 = lnId6;
	}

	@Column(name="LN_ID_7")
	public String getLnId7() {
		return lnId7;
	}

	public void setLnId7(String lnId7) {
		this.lnId7 = lnId7;
	}

	@Column(name="LN_ID_8")
	public String getLnId8() {
		return lnId8;
	}

	public void setLnId8(String lnId8) {
		this.lnId8 = lnId8;
	}

	@Column(name="ATTRIBUTE_LN1")
	public String getAttributeLn1() {
		return attributeLn1;
	}

	public void setAttributeLn1(String attributeLn1) {
		this.attributeLn1 = attributeLn1;
	}

	@Column(name="ATTRIBUTE_LN2")
	public String getAttributeLn2() {
		return attributeLn2;
	}

	public void setAttributeLn2(String attributeLn2) {
		this.attributeLn2 = attributeLn2;
	}

	@Column(name="FECHA_LIQUIDACION")
	public Date getFechaLiquidacion() {
		return fechaLiquidacion;
	}

	public void setFechaLiquidacion(Date fechaLiquidacion) {
		this.fechaLiquidacion = fechaLiquidacion;
	}

	@Column(name="CREATED_BY")
	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

}
