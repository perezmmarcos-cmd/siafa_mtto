package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class SqlAddresses implements Serializable{
	private String custno;
	private String deptno;
	private String s01;
	private String serialno;
	private String s02;
	private String addressrectype;
	private String s03;
	private String custrectype;
	private String s04;
	private String s05;
	private String custname;
	private String s06;
	private String updatedate;
	private String s07;
	private String dob;
	private String s08;
	private String nationality;
	private String s09;
	private String addr2;
	private String s10;
	private String addr3;
	private String s11;
	private String noInt;
	private String s12;
	private String addr1;
	private String s13;
	private String delegacion;
	private String s14;
	private String city;
	private String s15;
	private String pobFederalEntity;
	private String s16;
	private String pinCode;
	private String s17;
	private String state;
	private String s18;
	private String country;
	private String s19;
	private String itentificationtype1;
	private String s20;
	private String identificationval1;
	private String s21;
	private String identificationexpiry;
	private String s22;
	private String phoneno;
	private String s23;
	private String officephoneno;
	private String s24;
	private String sur1Cusname;
	private String s26;
	private String sur1Dob;
	private String s27;
	private String sur1Nationality;
	private String s28;
	private String sur1Addr2;
	private String s29;
	private String sur1Addr3;
	private String s30;
	private String sur1NoInt;
	private String s31;
	private String sur1Addr1;
	private String s32;
	private String sur1Delegacion;
	private String s33;
	private String sur1City;
	private String s34;
	private String sur1PobFederalEntity;
	private String s344;
	private String sur1PinCode;
	private String s35;
	private String sur1State;
	private String s36;
	private String sur1Country;
	private String s37;
	private String sur1Phoneno;
	private String s38;
	private String sur1Officephoneno;
	private String s39;
	
	public SqlAddresses(){
		
	}
	public SqlAddresses(String custno){
		this.custno = custno;
	}
	
	public SqlAddresses(String custno, String deptno, String s01,
			String serialno, String s02, String addressrectype, String s03,
			String custrectype, String s04, String s05, String custname,
			String s06, String updatedate, String s07, String dob, String s08,
			String nationality, String s09, String addr2, String s10,
			String addr3, String s11, String noInt, String s12, String addr1,
			String s13, String delegacion, String s14, String city, String s15,
			String pobFederalEntity, String s16, String pinCode, String s17,
			String state, String s18, String country, String s19,
			String itentificationtype1, String s20, String identificationval1,
			String s21, String identificationexpiry, String s22,
			String phoneno, String s23, String officephoneno, String s24,
			String sur1Cusname, String s26, String sur1Dob, String s27,
			String sur1Nationality, String s28, String sur1Addr2, String s29,
			String sur1Addr3, String s30, String sur1NoInt, String s31,
			String sur1Addr1, String s32, String sur1Delegacion, String s33,
			String sur1City, String s34, String sur1PobFederalEntity,
			String s344, String sur1PinCode, String s35, String sur1State,
			String s36, String sur1Country, String s37, String sur1Phoneno,
			String s38, String sur1Officephoneno, String s39) {
		super();
		this.custno = custno;
		this.deptno = deptno;
		this.s01 = s01;
		this.serialno = serialno;
		this.s02 = s02;
		this.addressrectype = addressrectype;
		this.s03 = s03;
		this.custrectype = custrectype;
		this.s04 = s04;
		this.s05 = s05;
		this.custname = custname;
		this.s06 = s06;
		this.updatedate = updatedate;
		this.s07 = s07;
		this.dob = dob;
		this.s08 = s08;
		this.nationality = nationality;
		this.s09 = s09;
		this.addr2 = addr2;
		this.s10 = s10;
		this.addr3 = addr3;
		this.s11 = s11;
		this.noInt = noInt;
		this.s12 = s12;
		this.addr1 = addr1;
		this.s13 = s13;
		this.delegacion = delegacion;
		this.s14 = s14;
		this.city = city;
		this.s15 = s15;
		this.pobFederalEntity = pobFederalEntity;
		this.s16 = s16;
		this.pinCode = pinCode;
		this.s17 = s17;
		this.state = state;
		this.s18 = s18;
		this.country = country;
		this.s19 = s19;
		this.itentificationtype1 = itentificationtype1;
		this.s20 = s20;
		this.identificationval1 = identificationval1;
		this.s21 = s21;
		this.identificationexpiry = identificationexpiry;
		this.s22 = s22;
		this.phoneno = phoneno;
		this.s23 = s23;
		this.officephoneno = officephoneno;
		this.s24 = s24;
		this.sur1Cusname = sur1Cusname;
		this.s26 = s26;
		this.sur1Dob = sur1Dob;
		this.s27 = s27;
		this.sur1Nationality = sur1Nationality;
		this.s28 = s28;
		this.sur1Addr2 = sur1Addr2;
		this.s29 = s29;
		this.sur1Addr3 = sur1Addr3;
		this.s30 = s30;
		this.sur1NoInt = sur1NoInt;
		this.s31 = s31;
		this.sur1Addr1 = sur1Addr1;
		this.s32 = s32;
		this.sur1Delegacion = sur1Delegacion;
		this.s33 = s33;
		this.sur1City = sur1City;
		this.s34 = s34;
		this.sur1PobFederalEntity = sur1PobFederalEntity;
		this.s344 = s344;
		this.sur1PinCode = sur1PinCode;
		this.s35 = s35;
		this.sur1State = sur1State;
		this.s36 = s36;
		this.sur1Country = sur1Country;
		this.s37 = s37;
		this.sur1Phoneno = sur1Phoneno;
		this.s38 = s38;
		this.sur1Officephoneno = sur1Officephoneno;
		this.s39 = s39;
	}
	public String getCustno() {
		return custno;
	}
	public void setCustno(String custno) {
		this.custno = custno;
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
	public String getSerialno() {
		return serialno;
	}
	public void setSerialno(String serialno) {
		this.serialno = serialno;
	}
	public String getS02() {
		return s02;
	}
	public void setS02(String s02) {
		this.s02 = s02;
	}
	public String getAddressrectype() {
		return addressrectype;
	}
	public void setAddressrectype(String addressrectype) {
		this.addressrectype = addressrectype;
	}
	public String getS03() {
		return s03;
	}
	public void setS03(String s03) {
		this.s03 = s03;
	}
	public String getCustrectype() {
		return custrectype;
	}
	public void setCustrectype(String custrectype) {
		this.custrectype = custrectype;
	}
	public String getS04() {
		return s04;
	}
	public void setS04(String s04) {
		this.s04 = s04;
	}
	public String getS05() {
		return s05;
	}
	public void setS05(String s05) {
		this.s05 = s05;
	}
	public String getCustname() {
		return custname;
	}
	public void setCustname(String custname) {
		this.custname = custname;
	}
	public String getS06() {
		return s06;
	}
	public void setS06(String s06) {
		this.s06 = s06;
	}
	public String getUpdatedate() {
		return updatedate;
	}
	public void setUpdatedate(String updatedate) {
		this.updatedate = updatedate;
	}
	public String getS07() {
		return s07;
	}
	public void setS07(String s07) {
		this.s07 = s07;
	}
	public String getDob() {
		return dob;
	}
	public void setDob(String dob) {
		this.dob = dob;
	}
	public String getS08() {
		return s08;
	}
	public void setS08(String s08) {
		this.s08 = s08;
	}
	public String getNationality() {
		return nationality;
	}
	public void setNationality(String nationality) {
		this.nationality = nationality;
	}
	public String getS09() {
		return s09;
	}
	public void setS09(String s09) {
		this.s09 = s09;
	}
	public String getAddr2() {
		return addr2;
	}
	public void setAddr2(String addr2) {
		this.addr2 = addr2;
	}
	public String getS10() {
		return s10;
	}
	public void setS10(String s10) {
		this.s10 = s10;
	}
	public String getAddr3() {
		return addr3;
	}
	public void setAddr3(String addr3) {
		this.addr3 = addr3;
	}
	public String getS11() {
		return s11;
	}
	public void setS11(String s11) {
		this.s11 = s11;
	}
	public String getNoInt() {
		return noInt;
	}
	public void setNoInt(String noInt) {
		this.noInt = noInt;
	}
	public String getS12() {
		return s12;
	}
	public void setS12(String s12) {
		this.s12 = s12;
	}
	public String getAddr1() {
		return addr1;
	}
	public void setAddr1(String addr1) {
		this.addr1 = addr1;
	}
	public String getS13() {
		return s13;
	}
	public void setS13(String s13) {
		this.s13 = s13;
	}
	public String getDelegacion() {
		return delegacion;
	}
	public void setDelegacion(String delegacion) {
		this.delegacion = delegacion;
	}
	public String getS14() {
		return s14;
	}
	public void setS14(String s14) {
		this.s14 = s14;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getS15() {
		return s15;
	}
	public void setS15(String s15) {
		this.s15 = s15;
	}
	public String getPobFederalEntity() {
		return pobFederalEntity;
	}
	public void setPobFederalEntity(String pobFederalEntity) {
		this.pobFederalEntity = pobFederalEntity;
	}
	public String getS16() {
		return s16;
	}
	public void setS16(String s16) {
		this.s16 = s16;
	}
	public String getPinCode() {
		return pinCode;
	}
	public void setPinCode(String pinCode) {
		this.pinCode = pinCode;
	}
	public String getS17() {
		return s17;
	}
	public void setS17(String s17) {
		this.s17 = s17;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public String getS18() {
		return s18;
	}
	public void setS18(String s18) {
		this.s18 = s18;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public String getS19() {
		return s19;
	}
	public void setS19(String s19) {
		this.s19 = s19;
	}
	public String getItentificationtype1() {
		return itentificationtype1;
	}
	public void setItentificationtype1(String itentificationtype1) {
		this.itentificationtype1 = itentificationtype1;
	}
	public String getS20() {
		return s20;
	}
	public void setS20(String s20) {
		this.s20 = s20;
	}
	public String getIdentificationval1() {
		return identificationval1;
	}
	public void setIdentificationval1(String identificationval1) {
		this.identificationval1 = identificationval1;
	}
	public String getS21() {
		return s21;
	}
	public void setS21(String s21) {
		this.s21 = s21;
	}
	public String getIdentificationexpiry() {
		return identificationexpiry;
	}
	public void setIdentificationexpiry(String identificationexpiry) {
		this.identificationexpiry = identificationexpiry;
	}
	public String getS22() {
		return s22;
	}
	public void setS22(String s22) {
		this.s22 = s22;
	}
	public String getPhoneno() {
		return phoneno;
	}
	public void setPhoneno(String phoneno) {
		this.phoneno = phoneno;
	}
	public String getS23() {
		return s23;
	}
	public void setS23(String s23) {
		this.s23 = s23;
	}
	public String getOfficephoneno() {
		return officephoneno;
	}
	public void setOfficephoneno(String officephoneno) {
		this.officephoneno = officephoneno;
	}
	public String getS24() {
		return s24;
	}
	public void setS24(String s24) {
		this.s24 = s24;
	}
	public String getSur1Cusname() {
		return sur1Cusname;
	}
	public void setSur1Cusname(String sur1Cusname) {
		this.sur1Cusname = sur1Cusname;
	}
	public String getS26() {
		return s26;
	}
	public void setS26(String s26) {
		this.s26 = s26;
	}
	public String getSur1Dob() {
		return sur1Dob;
	}
	public void setSur1Dob(String sur1Dob) {
		this.sur1Dob = sur1Dob;
	}
	public String getS27() {
		return s27;
	}
	public void setS27(String s27) {
		this.s27 = s27;
	}
	public String getSur1Nationality() {
		return sur1Nationality;
	}
	public void setSur1Nationality(String sur1Nationality) {
		this.sur1Nationality = sur1Nationality;
	}
	public String getS28() {
		return s28;
	}
	public void setS28(String s28) {
		this.s28 = s28;
	}
	public String getSur1Addr2() {
		return sur1Addr2;
	}
	public void setSur1Addr2(String sur1Addr2) {
		this.sur1Addr2 = sur1Addr2;
	}
	public String getS29() {
		return s29;
	}
	public void setS29(String s29) {
		this.s29 = s29;
	}
	public String getSur1Addr3() {
		return sur1Addr3;
	}
	public void setSur1Addr3(String sur1Addr3) {
		this.sur1Addr3 = sur1Addr3;
	}
	public String getS30() {
		return s30;
	}
	public void setS30(String s30) {
		this.s30 = s30;
	}
	public String getSur1NoInt() {
		return sur1NoInt;
	}
	public void setSur1NoInt(String sur1NoInt) {
		this.sur1NoInt = sur1NoInt;
	}
	public String getS31() {
		return s31;
	}
	public void setS31(String s31) {
		this.s31 = s31;
	}
	public String getSur1Addr1() {
		return sur1Addr1;
	}
	public void setSur1Addr1(String sur1Addr1) {
		this.sur1Addr1 = sur1Addr1;
	}
	public String getS32() {
		return s32;
	}
	public void setS32(String s32) {
		this.s32 = s32;
	}
	public String getSur1Delegacion() {
		return sur1Delegacion;
	}
	public void setSur1Delegacion(String sur1Delegacion) {
		this.sur1Delegacion = sur1Delegacion;
	}
	public String getS33() {
		return s33;
	}
	public void setS33(String s33) {
		this.s33 = s33;
	}
	public String getSur1City() {
		return sur1City;
	}
	public void setSur1City(String sur1City) {
		this.sur1City = sur1City;
	}
	public String getS34() {
		return s34;
	}
	public void setS34(String s34) {
		this.s34 = s34;
	}
	public String getSur1PobFederalEntity() {
		return sur1PobFederalEntity;
	}
	public void setSur1PobFederalEntity(String sur1PobFederalEntity) {
		this.sur1PobFederalEntity = sur1PobFederalEntity;
	}
	public String getS344() {
		return s344;
	}
	public void setS344(String s344) {
		this.s344 = s344;
	}
	public String getSur1PinCode() {
		return sur1PinCode;
	}
	public void setSur1PinCode(String sur1PinCode) {
		this.sur1PinCode = sur1PinCode;
	}
	public String getS35() {
		return s35;
	}
	public void setS35(String s35) {
		this.s35 = s35;
	}
	public String getSur1State() {
		return sur1State;
	}
	public void setSur1State(String sur1State) {
		this.sur1State = sur1State;
	}
	public String getS36() {
		return s36;
	}
	public void setS36(String s36) {
		this.s36 = s36;
	}
	public String getSur1Country() {
		return sur1Country;
	}
	public void setSur1Country(String sur1Country) {
		this.sur1Country = sur1Country;
	}
	public String getS37() {
		return s37;
	}
	public void setS37(String s37) {
		this.s37 = s37;
	}
	public String getSur1Phoneno() {
		return sur1Phoneno;
	}
	public void setSur1Phoneno(String sur1Phoneno) {
		this.sur1Phoneno = sur1Phoneno;
	}
	public String getS38() {
		return s38;
	}
	public void setS38(String s38) {
		this.s38 = s38;
	}
	public String getSur1Officephoneno() {
		return sur1Officephoneno;
	}
	public void setSur1Officephoneno(String sur1Officephoneno) {
		this.sur1Officephoneno = sur1Officephoneno;
	}
	public String getS39() {
		return s39;
	}
	public void setS39(String s39) {
		this.s39 = s39;
	}
	
	
}
