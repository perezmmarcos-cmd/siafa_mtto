package finanmadrid.persistencia.pojo.reportesCIBanco;

/**
 * 
 * @author AMARROQUIN
 *
 */
/**
 * @author DHERNANDEZ
 *
 */
public class SqlBajaware_4_Credito {

	private String idCred;
	private String idLine;
	private String tipoAlta;
	private String fchDisp;
	private String fchVnto;
	private String mon;
	private String montoOr;
	private String totPags;
	private String reest;
	private String numRes;
	private String credRes;
	private String sitLeg;
	private String identCreditoCNBV;
	private String tasaAnual;
	private String catOriginacion;
	private String catPromocion;
	
	
	public SqlBajaware_4_Credito() {
		super();
	}

	public SqlBajaware_4_Credito(String idCred, String idLine, String tipoAlta, String fchDisp, String fchVnto, String mon, String montoOr, String sTotPags, String reest, String numRes,
			String credRes, String sitLeg, String identCreditoCNBV) {
		super();
		this.idCred = idCred;
		this.idLine = idLine;
		this.tipoAlta = tipoAlta;
		this.fchDisp = fchDisp;
		this.fchVnto = fchVnto;
		this.mon = mon;
		this.montoOr = montoOr;
		this.totPags = sTotPags;
		this.reest = reest;
		this.numRes = numRes;
		this.credRes = credRes;
		this.sitLeg = sitLeg;
		this.identCreditoCNBV = identCreditoCNBV;
	}

	public SqlBajaware_4_Credito(String idCred, String idLine, String tipoAlta,
			String fchDisp, String fchVnto, String mon, String montoOr,
			String sTotPags, String reest, String numRes, String credRes,
			String sitLeg, String identCreditoCNBV, String tasaAnual,
			String catOriginacion, String catPromocion) {
		super();
		this.idCred = idCred;
		this.idLine = idLine;
		this.tipoAlta = tipoAlta;
		this.fchDisp = fchDisp;
		this.fchVnto = fchVnto;
		this.mon = mon;
		this.montoOr = montoOr;
		this.totPags = sTotPags;
		this.reest = reest;
		this.numRes = numRes;
		this.credRes = credRes;
		this.sitLeg = sitLeg;
		this.identCreditoCNBV = identCreditoCNBV;
		this.tasaAnual = tasaAnual;
		this.catOriginacion = catOriginacion;
		this.catPromocion = catPromocion;
	}

	public String getIdCred() {
		return idCred;
	}

	public void setIdCred(String idCred) {
		this.idCred = idCred;
	}

	public String getIdLine() {
		return idLine;
	}

	public void setIdLine(String idLine) {
		this.idLine = idLine;
	}

	public String getTipoAlta() {
		return tipoAlta;
	}

	public void setTipoAlta(String tipoAlta) {
		this.tipoAlta = tipoAlta;
	}

	public String getFchDisp() {
		return fchDisp;
	}

	public void setFchDisp(String fchDisp) {
		this.fchDisp = fchDisp;
	}

	public String getFchVnto() {
		return fchVnto;
	}

	public void setFchVnto(String fchVnto) {
		this.fchVnto = fchVnto;
	}

	public String getMon() {
		return mon;
	}

	public void setMon(String mon) {
		this.mon = mon;
	}

	public String getMontoOr() {
		return montoOr;
	}

	public void setMontoOr(String montoOr) {
		this.montoOr = montoOr;
	}


	public String getTotPags() {
		return totPags;
	}

	public void setTotPags(String totPags) {
		this.totPags = totPags;
	}

	public String getReest() {
		return reest;
	}

	public void setReest(String reest) {
		this.reest = reest;
	}

	public String getNumRes() {
		return numRes;
	}

	public void setNumRes(String numRes) {
		this.numRes = numRes;
	}

	public String getCredRes() {
		return credRes;
	}

	public void setCredRes(String credRes) {
		this.credRes = credRes;
	}

	public String getSitLeg() {
		return sitLeg;
	}

	public void setSitLeg(String sitLeg) {
		this.sitLeg = sitLeg;
	}

	public String getIdentCreditoCNBV() {
		return identCreditoCNBV;
	}

	public void setIdentCreditoCNBV(String identCreditoCNBV) {
		this.identCreditoCNBV = identCreditoCNBV;
	}

	public String getTasaAnual() {
		return tasaAnual;
	}

	public void setTasaAnual(String tasaAnual) {
		this.tasaAnual = tasaAnual;
	}

	public String getCatOriginacion() {
		return catOriginacion;
	}

	public void setCatOriginacion(String catOriginacion) {
		this.catOriginacion = catOriginacion;
	}

	public String getCatPromocion() {
		return catPromocion;
	}

	public void setCatPromocion(String catPromocion) {
		this.catPromocion = catPromocion;
	}

	
}
