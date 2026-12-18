package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class SqlCustomers implements Serializable{
	private String custno;
	private String deptno;
	private String s01;
	private String updatedate;
	private String s02;
	private String s03;
	private String custname;
	private String s04;
	private String custtype;
	private String s05;
	private String custStatus;
	private String s06;
	private String brcd;
	private String s07;
	private String introductorymgr;
	private String s08;
	private String currentmgr;
	private String s09;
	private String custOpendt;
	private String s10;
	private String typeofnusiness;
	private String s11;
	private String typeofnusiness2;
	private String s12;
	private String gender;
	private String s13;
	private String dob;
	private String s14;
	private String pobFederalEntity;
	private String s15;
	private String residencia;
	private String s16;
	private String pob;
	private String s17;
	private String nationalitytype;
	private String s18;
	private String employeeyn;
	private String s19;
	private String rfcNif;
	private String s20;
	private String curp;
	private String s21;
	private String companycat;
	private String s22;
	private String designation;
	private String s23;
	private String occupation;
	private String s24;
	private String monthlyIncome;
	private String s25;
	private String emplyersname1;
	private String s26;
	private String emailid;
	private String s27;
	private String incomesource;
	private String s28;
	private String mannualrisk;
	private String s29;
	private String pep;
	private String s30;
	private String pepaffinity;
	private String s31;
	private String linkto;
	private String s32;
	private String referedby;
	private String s33;
	private String referedby2;
	private String s34;
	private String comments1;
	private String s35;
	private String comments2;
	private String s36;
	private String organisationType;
	private String s37;
	private String noofemployees;
	private String s38;
	private String totalasset;
	private String s39;
	private String compCapital;
	private String s40;
	private String totalSales;
	private String s41;
	private String corpregno;
	private String s42;
	private String dateOfreg;
	private String s43;
	private String folioRfc;
	private String s44;
	private String placeRegistration;
	private String s45;
	private String shareholderName1;
	private String s46;
	private String shareholderName2;
	private String s47;
	private String shareholderName3;
	private String s48;
	private String name;
	private String s49;
	private String lastName;
	private String s50;
	private String secondLastName;
	private String s51;
	private String secondName;
	private String s52;
	
	public SqlCustomers(){
		
	}
	public SqlCustomers(String custno){
		this.custno = custno;
	}
	
	public SqlCustomers(String deptno, String s01,
			String updatedate, String s02, String custno, String s03,
			String custname, String s04, String custtype, String s05,
			String custStatus, String s06, String brcd, String s07,
			String introductorymgr, String s08, String currentmgr, String s09,
			String custOpendt, String s10, String typeofnusiness, String s11,
			String typeofnusiness2, String s12, String gender, String s13,
			String dob, String s14, String pobFederalEntity, String s15,
			String residencia, String s16, String pob, String s17,
			String nationalitytype, String s18, String employeeyn, String s19,
			String rfcNif, String s20, String curp, String s21,
			String companycat, String s22, String designation, String s23,
			String occupation, String s24, String monthlyIncome, String s25,
			String emplyersname1, String s26, String emailid, String s27,
			String incomesource, String s28, String mannualrisk, String s29,
			String pep, String s30, String pepaffinity, String s31,
			String linkto, String s32, String referedby, String s33,
			String referedby2, String s34, String comments1, String s35,
			String comments2, String s36, String organisationType, String s37,
			String noofemployees, String s38, String totalasset, String s39,
			String compCapital, String s40, String totalSales, String s41,
			String corpregno, String s42, String dateOfreg, String s43,
			String folioRfc, String s44, String placeRegistration, String s45,
			String shareholderName1, String s46, String shareholderName2,
			String s47, String shareholderName3, String s48, String name,
			String s49, String lastName, String s50, String secondLastName,
			String s51, String secondName, String s52) {
		super();
		this.deptno = deptno;
		this.s01 = s01;
		this.updatedate = updatedate;
		this.s02 = s02;
		this.custno = custno;
		this.s03 = s03;
		this.custname = custname;
		this.s04 = s04;
		this.custtype = custtype;
		this.s05 = s05;
		this.custStatus = custStatus;
		this.s06 = s06;
		this.brcd = brcd;
		this.s07 = s07;
		this.introductorymgr = introductorymgr;
		this.s08 = s08;
		this.currentmgr = currentmgr;
		this.s09 = s09;
		this.custOpendt = custOpendt;
		this.s10 = s10;
		this.typeofnusiness = typeofnusiness;
		this.s11 = s11;
		this.typeofnusiness2 = typeofnusiness2;
		this.s12 = s12;
		this.gender = gender;
		this.s13 = s13;
		this.dob = dob;
		this.s14 = s14;
		this.pobFederalEntity = pobFederalEntity;
		this.s15 = s15;
		this.residencia = residencia;
		this.s16 = s16;
		this.pob = pob;
		this.s17 = s17;
		this.nationalitytype = nationalitytype;
		this.s18 = s18;
		this.employeeyn = employeeyn;
		this.s19 = s19;
		this.rfcNif = rfcNif;
		this.s20 = s20;
		this.curp = curp;
		this.s21 = s21;
		this.companycat = companycat;
		this.s22 = s22;
		this.designation = designation;
		this.s23 = s23;
		this.occupation = occupation;
		this.s24 = s24;
		this.monthlyIncome = monthlyIncome;
		this.s25 = s25;
		this.emplyersname1 = emplyersname1;
		this.s26 = s26;
		this.emailid = emailid;
		this.s27 = s27;
		this.incomesource = incomesource;
		this.s28 = s28;
		this.mannualrisk = mannualrisk;
		this.s29 = s29;
		this.pep = pep;
		this.s30 = s30;
		this.pepaffinity = pepaffinity;
		this.s31 = s31;
		this.linkto = linkto;
		this.s32 = s32;
		this.referedby = referedby;
		this.s33 = s33;
		this.referedby2 = referedby2;
		this.s34 = s34;
		this.comments1 = comments1;
		this.s35 = s35;
		this.comments2 = comments2;
		this.s36 = s36;
		this.organisationType = organisationType;
		this.s37 = s37;
		this.noofemployees = noofemployees;
		this.s38 = s38;
		this.totalasset = totalasset;
		this.s39 = s39;
		this.compCapital = compCapital;
		this.s40 = s40;
		this.totalSales = totalSales;
		this.s41 = s41;
		this.corpregno = corpregno;
		this.s42 = s42;
		this.dateOfreg = dateOfreg;
		this.s43 = s43;
		this.folioRfc = folioRfc;
		this.s44 = s44;
		this.placeRegistration = placeRegistration;
		this.s45 = s45;
		this.shareholderName1 = shareholderName1;
		this.s46 = s46;
		this.shareholderName2 = shareholderName2;
		this.s47 = s47;
		this.shareholderName3 = shareholderName3;
		this.s48 = s48;
		this.name = name;
		this.s49 = s49;
		this.lastName = lastName;
		this.s50 = s50;
		this.secondLastName = secondLastName;
		this.s51 = s51;
		this.secondName = secondName;
		this.s52 = s52;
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
	public String getUpdatedate() {
		return updatedate;
	}
	public void setUpdatedate(String updatedate) {
		this.updatedate = updatedate;
	}
	public String getS02() {
		return s02;
	}
	public void setS02(String s02) {
		this.s02 = s02;
	}
	public String getCustno() {
		return custno;
	}
	public void setCustno(String custno) {
		this.custno = custno;
	}
	public String getS03() {
		return s03;
	}
	public void setS03(String s03) {
		this.s03 = s03;
	}
	public String getCustname() {
		return custname;
	}
	public void setCustname(String custname) {
		this.custname = custname;
	}
	public String getS04() {
		return s04;
	}
	public void setS04(String s04) {
		this.s04 = s04;
	}
	public String getCusttype() {
		return custtype;
	}
	public void setCusttype(String custtype) {
		this.custtype = custtype;
	}
	public String getS05() {
		return s05;
	}
	public void setS05(String s05) {
		this.s05 = s05;
	}
	public String getCustStatus() {
		return custStatus;
	}
	public void setCustStatus(String custStatus) {
		this.custStatus = custStatus;
	}
	public String getS06() {
		return s06;
	}
	public void setS06(String s06) {
		this.s06 = s06;
	}
	public String getBrcd() {
		return brcd;
	}
	public void setBrcd(String brcd) {
		this.brcd = brcd;
	}
	public String getS07() {
		return s07;
	}
	public void setS07(String s07) {
		this.s07 = s07;
	}
	public String getIntroductorymgr() {
		return introductorymgr;
	}
	public void setIntroductorymgr(String introductorymgr) {
		this.introductorymgr = introductorymgr;
	}
	public String getS08() {
		return s08;
	}
	public void setS08(String s08) {
		this.s08 = s08;
	}
	public String getCurrentmgr() {
		return currentmgr;
	}
	public void setCurrentmgr(String currentmgr) {
		this.currentmgr = currentmgr;
	}
	public String getS09() {
		return s09;
	}
	public void setS09(String s09) {
		this.s09 = s09;
	}
	public String getCustOpendt() {
		return custOpendt;
	}
	public void setCustOpendt(String custOpendt) {
		this.custOpendt = custOpendt;
	}
	public String getS10() {
		return s10;
	}
	public void setS10(String s10) {
		this.s10 = s10;
	}
	public String getTypeofnusiness() {
		return typeofnusiness;
	}
	public void setTypeofnusiness(String typeofnusiness) {
		this.typeofnusiness = typeofnusiness;
	}
	public String getS11() {
		return s11;
	}
	public void setS11(String s11) {
		this.s11 = s11;
	}
	public String getTypeofnusiness2() {
		return typeofnusiness2;
	}
	public void setTypeofnusiness2(String typeofnusiness2) {
		this.typeofnusiness2 = typeofnusiness2;
	}
	public String getS12() {
		return s12;
	}
	public void setS12(String s12) {
		this.s12 = s12;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getS13() {
		return s13;
	}
	public void setS13(String s13) {
		this.s13 = s13;
	}
	public String getDob() {
		return dob;
	}
	public void setDob(String dob) {
		this.dob = dob;
	}
	public String getS14() {
		return s14;
	}
	public void setS14(String s14) {
		this.s14 = s14;
	}
	public String getPobFederalEntity() {
		return pobFederalEntity;
	}
	public void setPobFederalEntity(String pobFederalEntity) {
		this.pobFederalEntity = pobFederalEntity;
	}
	public String getS15() {
		return s15;
	}
	public void setS15(String s15) {
		this.s15 = s15;
	}
	public String getResidencia() {
		return residencia;
	}
	public void setResidencia(String residencia) {
		this.residencia = residencia;
	}
	public String getS16() {
		return s16;
	}
	public void setS16(String s16) {
		this.s16 = s16;
	}
	public String getPob() {
		return pob;
	}
	public void setPob(String pob) {
		this.pob = pob;
	}
	public String getS17() {
		return s17;
	}
	public void setS17(String s17) {
		this.s17 = s17;
	}
	public String getNationalitytype() {
		return nationalitytype;
	}
	public void setNationalitytype(String nationalitytype) {
		this.nationalitytype = nationalitytype;
	}
	public String getS18() {
		return s18;
	}
	public void setS18(String s18) {
		this.s18 = s18;
	}
	public String getEmployeeyn() {
		return employeeyn;
	}
	public void setEmployeeyn(String employeeyn) {
		this.employeeyn = employeeyn;
	}
	public String getS19() {
		return s19;
	}
	public void setS19(String s19) {
		this.s19 = s19;
	}
	public String getRfcNif() {
		return rfcNif;
	}
	public void setRfcNif(String rfcNif) {
		this.rfcNif = rfcNif;
	}
	public String getS20() {
		return s20;
	}
	public void setS20(String s20) {
		this.s20 = s20;
	}
	public String getCurp() {
		return curp;
	}
	public void setCurp(String curp) {
		this.curp = curp;
	}
	public String getS21() {
		return s21;
	}
	public void setS21(String s21) {
		this.s21 = s21;
	}
	public String getCompanycat() {
		return companycat;
	}
	public void setCompanycat(String companycat) {
		this.companycat = companycat;
	}
	public String getS22() {
		return s22;
	}
	public void setS22(String s22) {
		this.s22 = s22;
	}
	public String getDesignation() {
		return designation;
	}
	public void setDesignation(String designation) {
		this.designation = designation;
	}
	public String getS23() {
		return s23;
	}
	public void setS23(String s23) {
		this.s23 = s23;
	}
	public String getOccupation() {
		return occupation;
	}
	public void setOccupation(String occupation) {
		this.occupation = occupation;
	}
	public String getS24() {
		return s24;
	}
	public void setS24(String s24) {
		this.s24 = s24;
	}
	public String getMonthlyIncome() {
		return monthlyIncome;
	}
	public void setMonthlyIncome(String monthlyIncome) {
		this.monthlyIncome = monthlyIncome;
	}
	public String getS25() {
		return s25;
	}
	public void setS25(String s25) {
		this.s25 = s25;
	}
	public String getEmplyersname1() {
		return emplyersname1;
	}
	public void setEmplyersname1(String emplyersname1) {
		this.emplyersname1 = emplyersname1;
	}
	public String getS26() {
		return s26;
	}
	public void setS26(String s26) {
		this.s26 = s26;
	}
	public String getEmailid() {
		return emailid;
	}
	public void setEmailid(String emailid) {
		this.emailid = emailid;
	}
	public String getS27() {
		return s27;
	}
	public void setS27(String s27) {
		this.s27 = s27;
	}
	public String getIncomesource() {
		return incomesource;
	}
	public void setIncomesource(String incomesource) {
		this.incomesource = incomesource;
	}
	public String getS28() {
		return s28;
	}
	public void setS28(String s28) {
		this.s28 = s28;
	}
	public String getMannualrisk() {
		return mannualrisk;
	}
	public void setMannualrisk(String mannualrisk) {
		this.mannualrisk = mannualrisk;
	}
	public String getS29() {
		return s29;
	}
	public void setS29(String s29) {
		this.s29 = s29;
	}
	public String getPep() {
		return pep;
	}
	public void setPep(String pep) {
		this.pep = pep;
	}
	public String getS30() {
		return s30;
	}
	public void setS30(String s30) {
		this.s30 = s30;
	}
	public String getPepaffinity() {
		return pepaffinity;
	}
	public void setPepaffinity(String pepaffinity) {
		this.pepaffinity = pepaffinity;
	}
	public String getS31() {
		return s31;
	}
	public void setS31(String s31) {
		this.s31 = s31;
	}
	public String getLinkto() {
		return linkto;
	}
	public void setLinkto(String linkto) {
		this.linkto = linkto;
	}
	public String getS32() {
		return s32;
	}
	public void setS32(String s32) {
		this.s32 = s32;
	}
	public String getReferedby() {
		return referedby;
	}
	public void setReferedby(String referedby) {
		this.referedby = referedby;
	}
	public String getS33() {
		return s33;
	}
	public void setS33(String s33) {
		this.s33 = s33;
	}
	public String getReferedby2() {
		return referedby2;
	}
	public void setReferedby2(String referedby2) {
		this.referedby2 = referedby2;
	}
	public String getS34() {
		return s34;
	}
	public void setS34(String s34) {
		this.s34 = s34;
	}
	public String getComments1() {
		return comments1;
	}
	public void setComments1(String comments1) {
		this.comments1 = comments1;
	}
	public String getS35() {
		return s35;
	}
	public void setS35(String s35) {
		this.s35 = s35;
	}
	public String getComments2() {
		return comments2;
	}
	public void setComments2(String comments2) {
		this.comments2 = comments2;
	}
	public String getS36() {
		return s36;
	}
	public void setS36(String s36) {
		this.s36 = s36;
	}
	public String getOrganisationType() {
		return organisationType;
	}
	public void setOrganisationType(String organisationType) {
		this.organisationType = organisationType;
	}
	public String getS37() {
		return s37;
	}
	public void setS37(String s37) {
		this.s37 = s37;
	}
	public String getNoofemployees() {
		return noofemployees;
	}
	public void setNoofemployees(String noofemployees) {
		this.noofemployees = noofemployees;
	}
	public String getS38() {
		return s38;
	}
	public void setS38(String s38) {
		this.s38 = s38;
	}
	public String getTotalasset() {
		return totalasset;
	}
	public void setTotalasset(String totalasset) {
		this.totalasset = totalasset;
	}
	public String getS39() {
		return s39;
	}
	public void setS39(String s39) {
		this.s39 = s39;
	}
	public String getCompCapital() {
		return compCapital;
	}
	public void setCompCapital(String compCapital) {
		this.compCapital = compCapital;
	}
	public String getS40() {
		return s40;
	}
	public void setS40(String s40) {
		this.s40 = s40;
	}
	public String getTotalSales() {
		return totalSales;
	}
	public void setTotalSales(String totalSales) {
		this.totalSales = totalSales;
	}
	public String getS41() {
		return s41;
	}
	public void setS41(String s41) {
		this.s41 = s41;
	}
	public String getCorpregno() {
		return corpregno;
	}
	public void setCorpregno(String corpregno) {
		this.corpregno = corpregno;
	}
	public String getS42() {
		return s42;
	}
	public void setS42(String s42) {
		this.s42 = s42;
	}
	public String getDateOfreg() {
		return dateOfreg;
	}
	public void setDateOfreg(String dateOfreg) {
		this.dateOfreg = dateOfreg;
	}
	public String getS43() {
		return s43;
	}
	public void setS43(String s43) {
		this.s43 = s43;
	}
	public String getFolioRfc() {
		return folioRfc;
	}
	public void setFolioRfc(String folioRfc) {
		this.folioRfc = folioRfc;
	}
	public String getS44() {
		return s44;
	}
	public void setS44(String s44) {
		this.s44 = s44;
	}
	public String getPlaceRegistration() {
		return placeRegistration;
	}
	public void setPlaceRegistration(String placeRegistration) {
		this.placeRegistration = placeRegistration;
	}
	public String getS45() {
		return s45;
	}
	public void setS45(String s45) {
		this.s45 = s45;
	}
	public String getShareholderName1() {
		return shareholderName1;
	}
	public void setShareholderName1(String shareholderName1) {
		this.shareholderName1 = shareholderName1;
	}
	public String getS46() {
		return s46;
	}
	public void setS46(String s46) {
		this.s46 = s46;
	}
	public String getShareholderName2() {
		return shareholderName2;
	}
	public void setShareholderName2(String shareholderName2) {
		this.shareholderName2 = shareholderName2;
	}
	public String getS47() {
		return s47;
	}
	public void setS47(String s47) {
		this.s47 = s47;
	}
	public String getShareholderName3() {
		return shareholderName3;
	}
	public void setShareholderName3(String shareholderName3) {
		this.shareholderName3 = shareholderName3;
	}
	public String getS48() {
		return s48;
	}
	public void setS48(String s48) {
		this.s48 = s48;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getS49() {
		return s49;
	}
	public void setS49(String s49) {
		this.s49 = s49;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public String getS50() {
		return s50;
	}
	public void setS50(String s50) {
		this.s50 = s50;
	}
	public String getSecondLastName() {
		return secondLastName;
	}
	public void setSecondLastName(String secondLastName) {
		this.secondLastName = secondLastName;
	}
	public String getS51() {
		return s51;
	}
	public void setS51(String s51) {
		this.s51 = s51;
	}
	public String getSecondName() {
		return secondName;
	}
	public void setSecondName(String secondName) {
		this.secondName = secondName;
	}
	public String getS52() {
		return s52;
	}
	public void setS52(String s52) {
		this.s52 = s52;
	}
	
}
