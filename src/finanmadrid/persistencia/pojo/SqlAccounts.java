package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class SqlAccounts implements Serializable {

	private String acctno;
	private String deptno;
	private String s01;
	private String branchCode;
	private String s02;
	private String s03;
	private String custcd;
	private String s04;
	private String opendate;
	private String s05;
	private String status;
	private String s06;
	private String closedate;
	private String s07;
	private String createdby;
	private String s08;
	private String sellmgr;
	private String s09;
	private String prdcd;
	private String s10;
	private String uniqueRefNoCr;
	private String s11;
	private String dateOfContract;
	private String s12;
	private String activationDate;
	private String s13;
	private String noofmonthsCr;
	private String s14;
	private String vehiclePrice;
	private String s15;
	private String vehicleDesc;
	private String s16;
	private String vehicleMod;
	private String s17;
	private String vehicleIdentNum;
	private String s18;
	private String vehicleEnginNumber;
	private String s19;
	private String vehicleRegNo;
	private String s20;
	private String vehicleClassification;
	private String s21;
	
	public SqlAccounts(){
		
	}

	public SqlAccounts(String acctno){
		this.acctno = acctno;
	}

	
	public SqlAccounts(String acctno, String deptno, String s01,
			String branchCode, String s02, String s03, String custcd,
			String s04, String opendate, String s05, String status, String s06,
			String closedate, String s07, String createdby, String s08,
			String sellmgr, String s09, String prdcd, String s10,
			String uniqueRefNoCr, String s11, String dateOfContract,
			String s12, String activationDate, String s13, String noofmonthsCr,
			String s14, String vehiclePrice, String s15, String vehicleDesc,
			String s16, String vehicleMod, String s17, String vehicleIdentNum,
			String s18, String vehicleEnginNumber, String s19,
			String vehicleRegNo, String s20, String vehicleClassification,
			String s21) {
		super();
		this.acctno = acctno;
		this.deptno = deptno;
		this.s01 = s01;
		this.branchCode = branchCode;
		this.s02 = s02;
		this.s03 = s03;
		this.custcd = custcd;
		this.s04 = s04;
		this.opendate = opendate;
		this.s05 = s05;
		this.status = status;
		this.s06 = s06;
		this.closedate = closedate;
		this.s07 = s07;
		this.createdby = createdby;
		this.s08 = s08;
		this.sellmgr = sellmgr;
		this.s09 = s09;
		this.prdcd = prdcd;
		this.s10 = s10;
		this.uniqueRefNoCr = uniqueRefNoCr;
		this.s11 = s11;
		this.dateOfContract = dateOfContract;
		this.s12 = s12;
		this.activationDate = activationDate;
		this.s13 = s13;
		this.noofmonthsCr = noofmonthsCr;
		this.s14 = s14;
		this.vehiclePrice = vehiclePrice;
		this.s15 = s15;
		this.vehicleDesc = vehicleDesc;
		this.s16 = s16;
		this.vehicleMod = vehicleMod;
		this.s17 = s17;
		this.vehicleIdentNum = vehicleIdentNum;
		this.s18 = s18;
		this.vehicleEnginNumber = vehicleEnginNumber;
		this.s19 = s19;
		this.vehicleRegNo = vehicleRegNo;
		this.s20 = s20;
		this.vehicleClassification = vehicleClassification;
		this.s21 = s21;
	}
	public String getAcctno() {
		return acctno;
	}
	public void setAcctno(String acctno) {
		this.acctno = acctno;
	}
	public String getDeptno() {
		return deptno;
	}
	public void setDeptno(String deptno) {
		this.deptno = deptno;
	}
	public String getS01() {
		return s01;
	}
	public void setS01(String s01) {
		this.s01 = s01;
	}
	public String getBranchCode() {
		return branchCode;
	}
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}
	public String getS02() {
		return s02;
	}
	public void setS02(String s02) {
		this.s02 = s02;
	}
	public String getS03() {
		return s03;
	}
	public void setS03(String s03) {
		this.s03 = s03;
	}
	public String getCustcd() {
		return custcd;
	}
	public void setCustcd(String custcd) {
		this.custcd = custcd;
	}
	public String getS04() {
		return s04;
	}
	public void setS04(String s04) {
		this.s04 = s04;
	}
	public String getOpendate() {
		return opendate;
	}
	public void setOpendate(String opendate) {
		this.opendate = opendate;
	}
	public String getS05() {
		return s05;
	}
	public void setS05(String s05) {
		this.s05 = s05;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getS06() {
		return s06;
	}
	public void setS06(String s06) {
		this.s06 = s06;
	}
	public String getClosedate() {
		return closedate;
	}
	public void setClosedate(String closedate) {
		this.closedate = closedate;
	}
	public String getS07() {
		return s07;
	}
	public void setS07(String s07) {
		this.s07 = s07;
	}
	public String getCreatedby() {
		return createdby;
	}
	public void setCreatedby(String createdby) {
		this.createdby = createdby;
	}
	public String getS08() {
		return s08;
	}
	public void setS08(String s08) {
		this.s08 = s08;
	}
	public String getSellmgr() {
		return sellmgr;
	}
	public void setSellmgr(String sellmgr) {
		this.sellmgr = sellmgr;
	}
	public String getS09() {
		return s09;
	}
	public void setS09(String s09) {
		this.s09 = s09;
	}
	public String getPrdcd() {
		return prdcd;
	}
	public void setPrdcd(String prdcd) {
		this.prdcd = prdcd;
	}
	public String getS10() {
		return s10;
	}
	public void setS10(String s10) {
		this.s10 = s10;
	}
	
	public String getUniqueRefNoCr() {
		return uniqueRefNoCr;
	}

	public void setUniqueRefNoCr(String uniqueRefNoCr) {
		this.uniqueRefNoCr = uniqueRefNoCr;
	}

	public String getS11() {
		return s11;
	}
	public void setS11(String s11) {
		this.s11 = s11;
	}
	public String getDateOfContract() {
		return dateOfContract;
	}
	public void setDateOfContract(String dateOfContract) {
		this.dateOfContract = dateOfContract;
	}
	public String getS12() {
		return s12;
	}
	public void setS12(String s12) {
		this.s12 = s12;
	}
	public String getActivationDate() {
		return activationDate;
	}
	public void setActivationDate(String activationDate) {
		this.activationDate = activationDate;
	}
	public String getS13() {
		return s13;
	}
	public void setS13(String s13) {
		this.s13 = s13;
	}
	public String getNoofmonthsCr() {
		return noofmonthsCr;
	}
	public void setNoofmonthsCr(String noofmonthsCr) {
		this.noofmonthsCr = noofmonthsCr;
	}
	public String getS14() {
		return s14;
	}
	public void setS14(String s14) {
		this.s14 = s14;
	}
	public String getVehiclePrice() {
		return vehiclePrice;
	}
	public void setVehiclePrice(String vehiclePrice) {
		this.vehiclePrice = vehiclePrice;
	}
	public String getS15() {
		return s15;
	}
	public void setS15(String s15) {
		this.s15 = s15;
	}
	public String getVehicleDesc() {
		return vehicleDesc;
	}
	public void setVehicleDesc(String vehicleDesc) {
		this.vehicleDesc = vehicleDesc;
	}
	public String getS16() {
		return s16;
	}
	public void setS16(String s16) {
		this.s16 = s16;
	}
	public String getVehicleMod() {
		return vehicleMod;
	}
	public void setVehicleMod(String vehicleMod) {
		this.vehicleMod = vehicleMod;
	}
	public String getS17() {
		return s17;
	}
	public void setS17(String s17) {
		this.s17 = s17;
	}
	public String getVehicleIdentNum() {
		return vehicleIdentNum;
	}
	public void setVehicleIdentNum(String vehicleIdentNum) {
		this.vehicleIdentNum = vehicleIdentNum;
	}
	public String getS18() {
		return s18;
	}
	public void setS18(String s18) {
		this.s18 = s18;
	}
	public String getVehicleEnginNumber() {
		return vehicleEnginNumber;
	}
	public void setVehicleEnginNumber(String vehicleEnginNumber) {
		this.vehicleEnginNumber = vehicleEnginNumber;
	}
	public String getS19() {
		return s19;
	}
	public void setS19(String s19) {
		this.s19 = s19;
	}
	public String getVehicleRegNo() {
		return vehicleRegNo;
	}
	public void setVehicleRegNo(String vehicleRegNo) {
		this.vehicleRegNo = vehicleRegNo;
	}
	public String getS20() {
		return s20;
	}
	public void setS20(String s20) {
		this.s20 = s20;
	}
	public String getVehicleClassification() {
		return vehicleClassification;
	}
	public void setVehicleClassification(String vehicleClassification) {
		this.vehicleClassification = vehicleClassification;
	}
	public String getS21() {
		return s21;
	}
	public void setS21(String s21) {
		this.s21 = s21;
	}
	
	
	
}
