package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class SqlTransactions implements Serializable{

	private String s0;
	private String txnno;
	private String s01;
	private String txnamnt;
	private String s02;
	private String txdate;
	private String s03;
	private String txtype;
	private String s04;
	private String cashflowtype;
	private String s05;
	private String currcd;
	private String s06;
	private String beneficiaryId;
	private String s07;
	private String typeopstr;
	private String s08;
	private String opinstrstr;
	private String s09;
	private String region;
	private String s10;
	private String customerno;
	private String s11;
	private String montlyAmount;
	private String s12;
	private String debitToCustomer;
	private String s13;
	private String uniqueIdentificationNo;
	private String s14;
	private String bankname;
	private String s15;
	private String acctno;
	private String s16;
	private String noOfPayments;
	private String s17;
	private String balance;
	private String s18;
	private String amortizacionCap;
	private String s19;
	private String amortizacionInt;
	private String s20;
	private String amortizacionTax;
	private String s21;
	private String contractDate;
	private String s22;
	private String lastpaymnetDate;
	private String s23;
	private String comisionOpening;
	private String s24;
	private String comisionAgent;
	private String s25;
	private String paymentId;
	private String s26;
	private String penaltyAmount;
	private String s27;
	private String penaltyAmountTax;
	private String s28;
	private String penaltyDate;
	private String s29;
	private String penaltyType;
	private String s30;
	private String identificationCharge;
	private String s31;
	private String chargePenalty;
	private String s32;
	private String chargePenaltyInt;
	private String s33;
	private String chargePenaltyTax;
	private String s34;
	private String chargePenaltuNo;
	private String s35;
	private String idCharge;
	private String s36;
	private String idBankCharge;
	private String s37;
	private String chargeDate;
	private String s38;
	private String chargeCntrlDate;
	private String s39;
	private String chargeCollctnType;
	private String s40;
	private String bankRefNo;
	private String s41;
	private String sortcd;
	private String s42;
	private String customeryn;
	private String s43;
	private String exchangeRate;
	private String s44;
	private String fcyamt;
	private String s45;
	private String country;
	private String s46;
	private String avales;
	
	public SqlTransactions(){
		
	}
	public SqlTransactions(String txnno){
		this.txnno = txnno;
	}
	
	public SqlTransactions(String s0, String txnamnt, String txnno, String s01, String s02, String txdate,
			String s03, String txtype, String s04, String cashflowtype,
			String s05, String currcd, String s06, String beneficiaryId,
			String s07, String typeopstr, String s08, String opinstrstr,
			String s09, String region, String s10, String customerno,
			String s11, String montlyAmount, String s12,
			String debitToCustomer, String s13, String uniqueIdentificationNo,
			String s14, String bankname, String s15, String acctno,
			String s16, String noOfPayments, String s17, String balance,
			String s18, String amortizacionCap, String s19,
			String amortizacionInt, String s20, String amortizacionTax, String s21,
			String contractDate, String s22, String lastpaymnetDate,
			String s23, String comisionOpening, String s24,
			String comisionAgent, String s25, String paymentId, String s26,
			String penaltyAmount, String s27, String penaltyAmountTax,
			String s28, String penaltyDate, String s29, String penaltyType,
			String s30, String identificationCharge, String s31,
			String chargePenalty, String s32, String chargePenaltyInt,
			String s33, String chargePenaltyTax, String s34,
			String chargePenaltuNo, String s35, String idCharge, String s36,
			String idBankCharge, String s37, String chargeDate, String s38,
			String chargeCntrlDate, String s39, String chargeCollctnType,
			String s40, String bankRefNo, String s41, String sortcd,
			String s42, String customeryn, String s43, String exchangeRate,
			String s44, String fcyamt, String s45, String country, String s46,
			String avales) {
		super();
		this.s0 = s0;
		this.txnamnt =txnamnt;
		this.txnno = txnno;
		this.s01 = s01;
		this.s02 = s02;
		this.txdate = txdate;
		this.s03 = s03;
		this.txtype = txtype;
		this.s04 = s04;
		this.cashflowtype = cashflowtype;
		this.s05 = s05;
		this.currcd = currcd;
		this.s06 = s06;
		this.beneficiaryId = beneficiaryId;
		this.s07 = s07;
		this.typeopstr = typeopstr;
		this.s08 = s08;
		this.opinstrstr = opinstrstr;
		this.s09 = s09;
		this.region = region;
		this.s10 = s10;
		this.customerno = customerno;
		this.s11 = s11;
		this.montlyAmount = montlyAmount;
		this.s12 = s12;
		this.debitToCustomer = debitToCustomer;
		this.s13 = s13;
		this.uniqueIdentificationNo = uniqueIdentificationNo;
		this.s14 = s14;
		this.bankname = bankname;
		this.s15 = s15;
		this.acctno = acctno;
		this.s16 = s16;
		this.noOfPayments = noOfPayments;
		this.s17 = s17;
		this.balance = balance;
		this.s18 = s18;
		this.amortizacionCap = amortizacionCap;
		this.s19 = s19;
		this.amortizacionInt = amortizacionInt;
		this.s20 = s20;
		this.amortizacionTax = amortizacionTax;
		this.s21 = s21;
		this.contractDate = contractDate;
		this.s22 = s22;
		this.lastpaymnetDate = lastpaymnetDate;
		this.s23 = s23;
		this.comisionOpening = comisionOpening;
		this.s24 = s24;
		this.comisionAgent = comisionAgent;
		this.s25 = s25;
		this.paymentId = paymentId;
		this.s26 = s26;
		this.penaltyAmount = penaltyAmount;
		this.s27 = s27;
		this.penaltyAmountTax = penaltyAmountTax;
		this.s28 = s28;
		this.penaltyDate = penaltyDate;
		this.s29 = s29;
		this.penaltyType = penaltyType;
		this.s30 = s30;
		this.identificationCharge = identificationCharge;
		this.s31 = s31;
		this.chargePenalty = chargePenalty;
		this.s32 = s32;
		this.chargePenaltyInt = chargePenaltyInt;
		this.s33 = s33;
		this.chargePenaltyTax = chargePenaltyTax;
		this.s34 = s34;
		this.chargePenaltuNo = chargePenaltuNo;
		this.s35 = s35;
		this.idCharge = idCharge;
		this.s36 = s36;
		this.idBankCharge = idBankCharge;
		this.s37 = s37;
		this.chargeDate = chargeDate;
		this.s38 = s38;
		this.chargeCntrlDate = chargeCntrlDate;
		this.s39 = s39;
		this.chargeCollctnType = chargeCollctnType;
		this.s40 = s40;
		this.bankRefNo = bankRefNo;
		this.s41 = s41;
		this.sortcd = sortcd;
		this.s42 = s42;
		this.customeryn = customeryn;
		this.s43 = s43;
		this.exchangeRate = exchangeRate;
		this.s44 = s44;
		this.fcyamt = fcyamt;
		this.s45 = s45;
		this.country = country;
		this.s46 = s46;
		this.avales = avales;
	}
	
	public String getS0() {
		return s0;
	}
	public void setS0(String s0) {
		this.s0 = s0;
	}
	public String getTxnno() {
		return txnno;
	}
	public void setTxnno(String txnno) {
		this.txnno = txnno;
	}
	public String getS01() {
		return s01;
	}
	public void setS01(String s01) {
		this.s01 = s01;
	}
	public String getS02() {
		return s02;
	}
	public void setS02(String s02) {
		this.s02 = s02;
	}
	public String getTxdate() {
		return txdate;
	}
	public void setTxdate(String txdate) {
		this.txdate = txdate;
	}
	public String getS03() {
		return s03;
	}
	public void setS03(String s03) {
		this.s03 = s03;
	}
	public String getTxtype() {
		return txtype;
	}
	public void setTxtype(String txtype) {
		this.txtype = txtype;
	}
	public String getS04() {
		return s04;
	}
	public void setS04(String s04) {
		this.s04 = s04;
	}
	public String getCashflowtype() {
		return cashflowtype;
	}
	public void setCashflowtype(String cashflowtype) {
		this.cashflowtype = cashflowtype;
	}
	public String getS05() {
		return s05;
	}
	public void setS05(String s05) {
		this.s05 = s05;
	}
	public String getCurrcd() {
		return currcd;
	}
	public void setCurrcd(String currcd) {
		this.currcd = currcd;
	}
	public String getS06() {
		return s06;
	}
	public void setS06(String s06) {
		this.s06 = s06;
	}
	public String getBeneficiaryId() {
		return beneficiaryId;
	}
	public void setBeneficiaryId(String beneficiaryId) {
		this.beneficiaryId = beneficiaryId;
	}
	public String getS07() {
		return s07;
	}
	public void setS07(String s07) {
		this.s07 = s07;
	}
	public String getTypeopstr() {
		return typeopstr;
	}
	public void setTypeopstr(String typeopstr) {
		this.typeopstr = typeopstr;
	}
	public String getS08() {
		return s08;
	}
	public void setS08(String s08) {
		this.s08 = s08;
	}
	public String getOpinstrstr() {
		return opinstrstr;
	}
	public void setOpinstrstr(String opinstrstr) {
		this.opinstrstr = opinstrstr;
	}
	public String getS09() {
		return s09;
	}
	public void setS09(String s09) {
		this.s09 = s09;
	}
	public String getRegion() {
		return region;
	}
	public void setRegion(String region) {
		this.region = region;
	}
	public String getS10() {
		return s10;
	}
	public void setS10(String s10) {
		this.s10 = s10;
	}
	public String getCustomerno() {
		return customerno;
	}
	public void setCustomerno(String customerno) {
		this.customerno = customerno;
	}
	public String getS11() {
		return s11;
	}
	public void setS11(String s11) {
		this.s11 = s11;
	}
	public String getMontlyAmount() {
		return montlyAmount;
	}
	public void setMontlyAmount(String montlyAmount) {
		this.montlyAmount = montlyAmount;
	}
	public String getS12() {
		return s12;
	}
	public void setS12(String s12) {
		this.s12 = s12;
	}
	public String getDebitToCustomer() {
		return debitToCustomer;
	}
	public void setDebitToCustomer(String debitToCustomer) {
		this.debitToCustomer = debitToCustomer;
	}
	public String getS13() {
		return s13;
	}
	public void setS13(String s13) {
		this.s13 = s13;
	}
	public String getUniqueIdentificationNo() {
		return uniqueIdentificationNo;
	}
	public void setUniqueIdentificationNo(String uniqueIdentificationNo) {
		this.uniqueIdentificationNo = uniqueIdentificationNo;
	}
	public String getS14() {
		return s14;
	}
	public void setS14(String s14) {
		this.s14 = s14;
	}
	
	public String getBankname() {
		return bankname;
	}
	public void setBankname(String bankname) {
		this.bankname = bankname;
	}
	public String getS15() {
		return s15;
	}
	public void setS15(String s15) {
		this.s15 = s15;
	}
	public String getAcctno() {
		return acctno;
	}
	public void setAcctno(String acctno) {
		this.acctno = acctno;
	}
	public String getS16() {
		return s16;
	}
	public void setS16(String s16) {
		this.s16 = s16;
	}
	public String getNoOfPayments() {
		return noOfPayments;
	}
	public void setNoOfPayments(String noOfPayments) {
		this.noOfPayments = noOfPayments;
	}
	public String getS17() {
		return s17;
	}
	public void setS17(String s17) {
		this.s17 = s17;
	}
	public String getBalance() {
		return balance;
	}
	public void setBalance(String balance) {
		this.balance = balance;
	}
	public String getS18() {
		return s18;
	}
	public void setS18(String s18) {
		this.s18 = s18;
	}
	public String getAmortizacionCap() {
		return amortizacionCap;
	}
	public void setAmortizacionCap(String amortizacionCap) {
		this.amortizacionCap = amortizacionCap;
	}
	public String getS19() {
		return s19;
	}
	public void setS19(String s19) {
		this.s19 = s19;
	}
	public String getAmortizacionInt() {
		return amortizacionInt;
	}
	public void setAmortizacionInt(String amortizacionInt) {
		this.amortizacionInt = amortizacionInt;
	}
	public String getS20() {
		return s20;
	}
	public void setS20(String s20) {
		this.s20 = s20;
	}
	public String getAmortizacionTax() {
		return amortizacionTax;
	}
	public void setAmortizacionTax(String amortizacionTax) {
		this.amortizacionTax = amortizacionTax;
	}
	public String getS21() {
		return s21;
	}
	public void setS21(String s21) {
		this.s21 = s21;
	}
	public String getContractDate() {
		return contractDate;
	}
	public void setContractDate(String contractDate) {
		this.contractDate = contractDate;
	}
	public String getS22() {
		return s22;
	}
	public void setS22(String s22) {
		this.s22 = s22;
	}
	public String getLastpaymnetDate() {
		return lastpaymnetDate;
	}
	public void setLastpaymnetDate(String lastpaymnetDate) {
		this.lastpaymnetDate = lastpaymnetDate;
	}
	public String getS23() {
		return s23;
	}
	public void setS23(String s23) {
		this.s23 = s23;
	}
	public String getComisionOpening() {
		return comisionOpening;
	}
	public void setComisionOpening(String comisionOpening) {
		this.comisionOpening = comisionOpening;
	}
	public String getS24() {
		return s24;
	}
	public void setS24(String s24) {
		this.s24 = s24;
	}
	public String getComisionAgent() {
		return comisionAgent;
	}
	public void setComisionAgent(String comisionAgent) {
		this.comisionAgent = comisionAgent;
	}
	public String getS25() {
		return s25;
	}
	public void setS25(String s25) {
		this.s25 = s25;
	}
	public String getPaymentId() {
		return paymentId;
	}
	public void setPaymentId(String paymentId) {
		this.paymentId = paymentId;
	}
	public String getS26() {
		return s26;
	}
	public void setS26(String s26) {
		this.s26 = s26;
	}
	public String getPenaltyAmount() {
		return penaltyAmount;
	}
	public void setPenaltyAmount(String penaltyAmount) {
		this.penaltyAmount = penaltyAmount;
	}
	public String getS27() {
		return s27;
	}
	public void setS27(String s27) {
		this.s27 = s27;
	}
	public String getPenaltyAmountTax() {
		return penaltyAmountTax;
	}
	public void setPenaltyAmountTax(String penaltyAmountTax) {
		this.penaltyAmountTax = penaltyAmountTax;
	}
	public String getS28() {
		return s28;
	}
	public void setS28(String s28) {
		this.s28 = s28;
	}
	public String getPenaltyDate() {
		return penaltyDate;
	}
	public void setPenaltyDate(String penaltyDate) {
		this.penaltyDate = penaltyDate;
	}
	public String getS29() {
		return s29;
	}
	public void setS29(String s29) {
		this.s29 = s29;
	}
	public String getPenaltyType() {
		return penaltyType;
	}
	public void setPenaltyType(String penaltyType) {
		this.penaltyType = penaltyType;
	}
	public String getS30() {
		return s30;
	}
	public void setS30(String s30) {
		this.s30 = s30;
	}
	public String getIdentificationCharge() {
		return identificationCharge;
	}
	public void setIdentificationCharge(String identificationCharge) {
		this.identificationCharge = identificationCharge;
	}
	public String getS31() {
		return s31;
	}
	public void setS31(String s31) {
		this.s31 = s31;
	}
	public String getChargePenalty() {
		return chargePenalty;
	}
	public void setChargePenalty(String chargePenalty) {
		this.chargePenalty = chargePenalty;
	}
	public String getS32() {
		return s32;
	}
	public void setS32(String s32) {
		this.s32 = s32;
	}
	public String getChargePenaltyInt() {
		return chargePenaltyInt;
	}
	public void setChargePenaltyInt(String chargePenaltyInt) {
		this.chargePenaltyInt = chargePenaltyInt;
	}
	public String getS33() {
		return s33;
	}
	public void setS33(String s33) {
		this.s33 = s33;
	}
	public String getChargePenaltyTax() {
		return chargePenaltyTax;
	}
	public void setChargePenaltyTax(String chargePenaltyTax) {
		this.chargePenaltyTax = chargePenaltyTax;
	}
	public String getS34() {
		return s34;
	}
	public void setS34(String s34) {
		this.s34 = s34;
	}
	public String getChargePenaltuNo() {
		return chargePenaltuNo;
	}
	public void setChargePenaltuNo(String chargePenaltuNo) {
		this.chargePenaltuNo = chargePenaltuNo;
	}
	public String getS35() {
		return s35;
	}
	public void setS35(String s35) {
		this.s35 = s35;
	}
	public String getIdCharge() {
		return idCharge;
	}
	public void setIdCharge(String idCharge) {
		this.idCharge = idCharge;
	}
	public String getS36() {
		return s36;
	}
	public void setS36(String s36) {
		this.s36 = s36;
	}
	public String getIdBankCharge() {
		return idBankCharge;
	}
	public void setIdBankCharge(String idBankCharge) {
		this.idBankCharge = idBankCharge;
	}
	public String getS37() {
		return s37;
	}
	public void setS37(String s37) {
		this.s37 = s37;
	}
	public String getChargeDate() {
		return chargeDate;
	}
	public void setChargeDate(String chargeDate) {
		this.chargeDate = chargeDate;
	}
	public String getS38() {
		return s38;
	}
	public void setS38(String s38) {
		this.s38 = s38;
	}
	public String getChargeCntrlDate() {
		return chargeCntrlDate;
	}
	public void setChargeCntrlDate(String chargeCntrlDate) {
		this.chargeCntrlDate = chargeCntrlDate;
	}
	public String getS39() {
		return s39;
	}
	public void setS39(String s39) {
		this.s39 = s39;
	}
	public String getChargeCollctnType() {
		return chargeCollctnType;
	}
	public void setChargeCollctnType(String chargeCollctnType) {
		this.chargeCollctnType = chargeCollctnType;
	}
	public String getS40() {
		return s40;
	}
	public void setS40(String s40) {
		this.s40 = s40;
	}
	public String getBankRefNo() {
		return bankRefNo;
	}
	public void setBankRefNo(String bankRefNo) {
		this.bankRefNo = bankRefNo;
	}
	public String getS41() {
		return s41;
	}
	public void setS41(String s41) {
		this.s41 = s41;
	}
	public String getSortcd() {
		return sortcd;
	}
	public void setSortcd(String sortcd) {
		this.sortcd = sortcd;
	}
	public String getS42() {
		return s42;
	}
	public void setS42(String s42) {
		this.s42 = s42;
	}
	public String getCustomeryn() {
		return customeryn;
	}
	public void setCustomeryn(String customeryn) {
		this.customeryn = customeryn;
	}
	public String getS43() {
		return s43;
	}
	public void setS43(String s43) {
		this.s43 = s43;
	}
	public String getExchangeRate() {
		return exchangeRate;
	}
	public void setExchangeRate(String exchangeRate) {
		this.exchangeRate = exchangeRate;
	}
	public String getS44() {
		return s44;
	}
	public void setS44(String s44) {
		this.s44 = s44;
	}
	public String getFcyamt() {
		return fcyamt;
	}
	public void setFcyamt(String fcyamt) {
		this.fcyamt = fcyamt;
	}
	public String getS45() {
		return s45;
	}
	public void setS45(String s45) {
		this.s45 = s45;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public String getS46() {
		return s46;
	}
	public void setS46(String s46) {
		this.s46 = s46;
	}
	public String getAvales() {
		return avales;
	}
	public void setAvales(String avales) {
		this.avales = avales;
	}
	public String getTxnamnt() {
		return txnamnt;
	}
	public void setTxnamnt(String txnamnt) {
		this.txnamnt = txnamnt;
	}
		
}
