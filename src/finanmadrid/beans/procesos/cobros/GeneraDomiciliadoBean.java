package finanmadrid.beans.procesos.cobros;

import finanmadrid.persistencia.pojo.ConstantesArchivoDom;

public class GeneraDomiciliadoBean {
	
	//Constantes para Encabezado
	private ConstantesArchivoDom ETR = null;
	private ConstantesArchivoDom ECO = null;
	private ConstantesArchivoDom EBP = null;
	private ConstantesArchivoDom ESE = null;
	private ConstantesArchivoDom ESV = null;
	private ConstantesArchivoDom ECD = null;
	private ConstantesArchivoDom ECR = null;
	private ConstantesArchivoDom ERS = null;
	private ConstantesArchivoDom ERFC = null;
	private ConstantesArchivoDom ENC = null;
	
	private ConstantesArchivoDom EMO = null;
	// Constantes para Encabezado ScotiaBanck
	private ConstantesArchivoDom ENS = null; // Numero de secuencia encabezado
	private ConstantesArchivoDom ESN = null; // Sentido
	private ConstantesArchivoDom ESR = null; // Servicio
	
	//Constantes para Detalle
	private ConstantesArchivoDom DTR = null;
	private ConstantesArchivoDom DCO = null;
	private ConstantesArchivoDom DCD = null;
	private ConstantesArchivoDom DCR = null;
	private ConstantesArchivoDom DTO = null;
	private ConstantesArchivoDom DRN = null;
	private ConstantesArchivoDom DRL = null;
	private ConstantesArchivoDom DMD = null;
	private ConstantesArchivoDom DDV = null;
	private ConstantesArchivoDom DNC = null;
	private ConstantesArchivoDom DIP = null;
	private ConstantesArchivoDom DAB = null;
	
	private ConstantesArchivoDom DBP = null;
	private ConstantesArchivoDom DTC = null;
	private ConstantesArchivoDom DNO = null;
	private ConstantesArchivoDom DRF = null;
	private ConstantesArchivoDom DRE = null;
	
	//Constantes para Sumario
	private ConstantesArchivoDom STR = null;
	private ConstantesArchivoDom SCO = null;
	
	//UsoFuturo
	private int EUF1 = 25;  // TODO: Poner estos variables de uso futuro en la base de datos
	private int EUF2 = 182;
	private int EUF3 = 86;
	private int DUF1 = 18;
	private int DUF2 = 21;
	private int DUF3 = 19;
	private int SUF1 = 17;
	private int SUF2 = 240;
	private int SUF3 = 100;
	private int REF1 = 20;
	private int REF2 = 20;
	private int REF3 = 20;
	
	
	

	public ConstantesArchivoDom getDAB() {
		return DAB;
	}
	
	public ConstantesArchivoDom getETR() {
		return ETR;
	}

	public void setETR(ConstantesArchivoDom etr) {
		ETR = etr;
	}

	public ConstantesArchivoDom getECO() {
		return ECO;
	}

	public void setECO(ConstantesArchivoDom eco) {
		ECO = eco;
	}

	public ConstantesArchivoDom getEBP() {
		return EBP;
	}

	public void setEBP(ConstantesArchivoDom ebp) {
		EBP = ebp;
	}

	public ConstantesArchivoDom getESE() {
		return ESE;
	}

	public void setESE(ConstantesArchivoDom ese) {
		ESE = ese;
	}

	public ConstantesArchivoDom getESV() {
		return ESV;
	}

	public void setESV(ConstantesArchivoDom esv) {
		ESV = esv;
	}

	public ConstantesArchivoDom getECD() {
		return ECD;
	}

	public void setECD(ConstantesArchivoDom ecd) {
		ECD = ecd;
	}

	public ConstantesArchivoDom getECR() {
		return ECR;
	}

	public void setECR(ConstantesArchivoDom ecr) {
		ECR = ecr;
	}

	public ConstantesArchivoDom getERS() {
		return ERS;
	}

	public void setERS(ConstantesArchivoDom ers) {
		ERS = ers;
	}

	public ConstantesArchivoDom getERFC() {
		return ERFC;
	}

	public void setERFC(ConstantesArchivoDom erfc) {
		ERFC = erfc;
	}

	public ConstantesArchivoDom getENC() {
		return ENC;
	}

	public void setENC(ConstantesArchivoDom enc) {
		ENC = enc;
	}

	public ConstantesArchivoDom getDTR() {
		return DTR;
	}

	public void setDTR(ConstantesArchivoDom dtr) {
		DTR = dtr;
	}

	public ConstantesArchivoDom getDCO() {
		return DCO;
	}

	public void setDCO(ConstantesArchivoDom dco) {
		DCO = dco;
	}

	public ConstantesArchivoDom getDCD() {
		return DCD;
	}

	public void setDCD(ConstantesArchivoDom dcd) {
		DCD = dcd;
	}

	public ConstantesArchivoDom getDCR() {
		return DCR;
	}

	public void setDCR(ConstantesArchivoDom dcr) {
		DCR = dcr;
	}

	public ConstantesArchivoDom getDTO() {
		return DTO;
	}

	public void setDTO(ConstantesArchivoDom dto) {
		DTO = dto;
	}

	public ConstantesArchivoDom getDRN() {
		return DRN;
	}

	public void setDRN(ConstantesArchivoDom drn) {
		DRN = drn;
	}

	public ConstantesArchivoDom getDRL() {
		return DRL;
	}

	public void setDRL(ConstantesArchivoDom drl) {
		DRL = drl;
	}

	public ConstantesArchivoDom getDMD() {
		return DMD;
	}

	public void setDMD(ConstantesArchivoDom dmd) {
		DMD = dmd;
	}

	public ConstantesArchivoDom getDDV() {
		return DDV;
	}

	public void setDDV(ConstantesArchivoDom ddv) {
		DDV = ddv;
	}

	public ConstantesArchivoDom getDNC() {
		return DNC;
	}

	public void setDNC(ConstantesArchivoDom dnc) {
		DNC = dnc;
	}

	public ConstantesArchivoDom getDIP() {
		return DIP;
	}

	public void setDIP(ConstantesArchivoDom dip) {
		DIP = dip;
	}

	public ConstantesArchivoDom getSTR() {
		return STR;
	}

	public void setSTR(ConstantesArchivoDom str) {
		STR = str;
	}

	public ConstantesArchivoDom getSCO() {
		return SCO;
	}

	public void setSCO(ConstantesArchivoDom sco) {
		SCO = sco;
	}

	public void setDAB(ConstantesArchivoDom dab) {
		DAB = dab;
	}

	public int getEUF1() {
		return EUF1;
	}

	public void setEUF1(int euf1) {
		EUF1 = euf1;
	}

	public int getEUF2() {
		return EUF2;
	}

	public void setEUF2(int euf2) {
		EUF2 = euf2;
	}

	public int getEUF3() {
		return EUF3;
	}

	public void setEUF3(int euf3) {
		EUF3 = euf3;
	}

	public int getSUF1() {
		return SUF1;
	}

	public void setSUF1(int suf1) {
		SUF1 = suf1;
	}

	public int getSUF2() {
		return SUF2;
	}

	public void setSUF2(int suf2) {
		SUF2 = suf2;
	}

	public int getSUF3() {
		return SUF3;
	}

	public void setSUF3(int suf3) {
		SUF3 = suf3;
	}

	public int getDUF1() {
		return DUF1;
	}

	public void setDUF1(int duf1) {
		DUF1 = duf1;
	}

	public int getDUF2() {
		return DUF2;
	}

	public void setDUF2(int duf2) {
		DUF2 = duf2;
	}

	public int getDUF3() {
		return DUF3;
	}

	public void setDUF3(int duf3) {
		DUF3 = duf3;
	}

	public int getREF1() {
		return REF1;
	}

	public void setREF1(int ref1) {
		REF1 = ref1;
	}

	public int getREF2() {
		return REF2;
	}

	public void setREF2(int ref2) {
		REF2 = ref2;
	}

	public int getREF3() {
		return REF3;
	}

	public void setREF3(int ref3) {
		REF3 = ref3;
	}

	public ConstantesArchivoDom getENS() {
		return ENS;
	}

	public void setENS(ConstantesArchivoDom eNS) {
		ENS = eNS;
	}

	public ConstantesArchivoDom getESN() {
		return ESN;
	}

	public void setESN(ConstantesArchivoDom eSN) {
		ESN = eSN;
	}

	public ConstantesArchivoDom getESR() {
		return ESR;
	}

	public void setESR(ConstantesArchivoDom eSR) {
		ESR = eSR;
	}

	public ConstantesArchivoDom getDBP() {
		return DBP;
	}

	public void setDBP(ConstantesArchivoDom dBP) {
		DBP = dBP;
	}

	public ConstantesArchivoDom getDTC() {
		return DTC;
	}

	public void setDTC(ConstantesArchivoDom dTC) {
		DTC = dTC;
	}

	public ConstantesArchivoDom getDNO() {
		return DNO;
	}

	public void setDNO(ConstantesArchivoDom dNO) {
		DNO = dNO;
	}

	public ConstantesArchivoDom getDRF() {
		return DRF;
	}

	public void setDRF(ConstantesArchivoDom dRF) {
		DRF = dRF;
	}

	public ConstantesArchivoDom getDRE() {
		return DRE;
	}

	public void setDRE(ConstantesArchivoDom dRE) {
		DRE = dRE;
	}

	public ConstantesArchivoDom getEMO() {
		return EMO;
	}

	public void setEMO(ConstantesArchivoDom eMO) {
		EMO = eMO;
	}

	
	
}
