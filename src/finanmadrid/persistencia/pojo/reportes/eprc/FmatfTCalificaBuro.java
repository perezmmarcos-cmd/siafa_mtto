package finanmadrid.persistencia.pojo.reportes.eprc;

import java.util.Date;

import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.CatUsuarios;


/**
 * FmatfTCalificaBuro entity. @author MyEclipse Persistence Tools
 */

public class FmatfTCalificaBuro  implements java.io.Serializable {


	private static final long serialVersionUID = 5270969305542448449L;
	
	
	 private FmatfTCalificaBuroId id;
     private CatPeriodosContables catPeriodosContables;
     private CatUsuarios catUsuarios;
     private Date fechaCreacion;
     
     private Integer bk12Clean;
     private Integer bk12NumCred;
     private Integer bk12NumTcAct;
     private Integer nbk12NumCred;
     private Integer bk12NumExpPaidontime;
     private Double bk12PctPromt;
     private Double nbk12PctPromt;
     private Double bk12PctSat;
     private Double nbk12PctSat;
     private Double bk24Pct60plus;
     private Double nbk24Pct60plus;
     private Double nbk12CommPctPlus;
     private Double bk12Pct90plus;
     private Double bk12DpdProm;
     private Double bk12IndQcra;
     private Double bk12MaxCreditAmt;
     private Integer monthsOnFileBanking;
     private Integer monthsSinceLastOpenBanking;
     private Integer bkIndPmor;
     private Integer bk24IndExp;
     private Integer bk12Inst;
     private Double bkDeudaTot;
     private Double bkDeudaCp;
     private Double nbkDeudaTot;
     private Double nbkDeudaCp;
     private Double deudaTot;
     private Double deudaTotCp;
     private Date fechaConsulta;
     private Long folioConsulta;


    // Constructors

    /** default constructor */
    public FmatfTCalificaBuro() {
    }

	/** minimal constructor */
    public FmatfTCalificaBuro(FmatfTCalificaBuroId id, CatPeriodosContables catPeriodosContables) {
        this.id = id;
        this.catPeriodosContables = catPeriodosContables;
    }
    
    /** full constructor */
	public FmatfTCalificaBuro(FmatfTCalificaBuroId id, CatPeriodosContables catPeriodosContables, CatUsuarios catUsuarios, Date fechaCreacion, Integer bk12Clean, Integer bk12NumCred,
			Integer bk12NumTcAct, Integer nbk12NumCred, Integer bk12NumExpPaidontime, Double bk12PctPromt, Double nbk12PctPromt, Double bk12PctSat, Double nbk12PctSat, Double bk24Pct60plus,
			Double nbk24Pct60plus, Double nbk12CommPctPlus, Double bk12Pct90plus, Double bk12DpdProm, Double bk12IndQcra, Double bk12MaxCreditAmt, Integer monthsOnFileBanking,
			Integer monthsSinceLastOpenBanking, Integer bkIndPmor, Integer bk24IndExp, Integer bk12Inst, Double bkDeudaTot, Double bkDeudaCp, Double nbkDeudaTot, Double nbkDeudaCp, Double deudaTot,
			Double deudaTotCp, Date fechaConsulta, Long folioConsulta) {
		super();
		this.id = id;
		this.catPeriodosContables = catPeriodosContables;
		this.catUsuarios = catUsuarios;
		this.fechaCreacion = fechaCreacion;
		this.bk12Clean = bk12Clean;
		this.bk12NumCred = bk12NumCred;
		this.bk12NumTcAct = bk12NumTcAct;
		this.nbk12NumCred = nbk12NumCred;
		this.bk12NumExpPaidontime = bk12NumExpPaidontime;
		this.bk12PctPromt = bk12PctPromt;
		this.nbk12PctPromt = nbk12PctPromt;
		this.bk12PctSat = bk12PctSat;
		this.nbk12PctSat = nbk12PctSat;
		this.bk24Pct60plus = bk24Pct60plus;
		this.nbk24Pct60plus = nbk24Pct60plus;
		this.nbk12CommPctPlus = nbk12CommPctPlus;
		this.bk12Pct90plus = bk12Pct90plus;
		this.bk12DpdProm = bk12DpdProm;
		this.bk12IndQcra = bk12IndQcra;
		this.bk12MaxCreditAmt = bk12MaxCreditAmt;
		this.monthsOnFileBanking = monthsOnFileBanking;
		this.monthsSinceLastOpenBanking = monthsSinceLastOpenBanking;
		this.bkIndPmor = bkIndPmor;
		this.bk24IndExp = bk24IndExp;
		this.bk12Inst = bk12Inst;
		this.bkDeudaTot = bkDeudaTot;
		this.bkDeudaCp = bkDeudaCp;
		this.nbkDeudaTot = nbkDeudaTot;
		this.nbkDeudaCp = nbkDeudaCp;
		this.deudaTot = deudaTot;
		this.deudaTotCp = deudaTotCp;
		this.fechaConsulta = fechaConsulta;
		this.folioConsulta = folioConsulta;
	}
	
    // Property accessors

	public FmatfTCalificaBuroId getId() {
		return id;
	}

	public void setId(FmatfTCalificaBuroId id) {
		this.id = id;
	}

	public CatPeriodosContables getCatPeriodosContables() {
		return catPeriodosContables;
	}

	public void setCatPeriodosContables(CatPeriodosContables catPeriodosContables) {
		this.catPeriodosContables = catPeriodosContables;
	}

	public CatUsuarios getCatUsuarios() {
		return catUsuarios;
	}

	public void setCatUsuarios(CatUsuarios catUsuarios) {
		this.catUsuarios = catUsuarios;
	}

	public Date getFechaCreacion() {
		return fechaCreacion;
	}

	public void setFechaCreacion(Date fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	public Integer getBk12Clean() {
		return bk12Clean;
	}

	public void setBk12Clean(Integer bk12Clean) {
		this.bk12Clean = bk12Clean;
	}

	public Integer getBk12NumCred() {
		return bk12NumCred;
	}

	public void setBk12NumCred(Integer bk12NumCred) {
		this.bk12NumCred = bk12NumCred;
	}

	public Integer getBk12NumTcAct() {
		return bk12NumTcAct;
	}

	public void setBk12NumTcAct(Integer bk12NumTcAct) {
		this.bk12NumTcAct = bk12NumTcAct;
	}

	public Integer getNbk12NumCred() {
		return nbk12NumCred;
	}

	public void setNbk12NumCred(Integer nbk12NumCred) {
		this.nbk12NumCred = nbk12NumCred;
	}

	public Integer getBk12NumExpPaidontime() {
		return bk12NumExpPaidontime;
	}

	public void setBk12NumExpPaidontime(Integer bk12NumExpPaidontime) {
		this.bk12NumExpPaidontime = bk12NumExpPaidontime;
	}

	public Double getBk12PctPromt() {
		return bk12PctPromt;
	}

	public void setBk12PctPromt(Double bk12PctPromt) {
		this.bk12PctPromt = bk12PctPromt;
	}

	public Double getNbk12PctPromt() {
		return nbk12PctPromt;
	}

	public void setNbk12PctPromt(Double nbk12PctPromt) {
		this.nbk12PctPromt = nbk12PctPromt;
	}

	public Double getBk12PctSat() {
		return bk12PctSat;
	}

	public void setBk12PctSat(Double bk12PctSat) {
		this.bk12PctSat = bk12PctSat;
	}

	public Double getNbk12PctSat() {
		return nbk12PctSat;
	}

	public void setNbk12PctSat(Double nbk12PctSat) {
		this.nbk12PctSat = nbk12PctSat;
	}

	public Double getBk24Pct60plus() {
		return bk24Pct60plus;
	}

	public void setBk24Pct60plus(Double bk24Pct60plus) {
		this.bk24Pct60plus = bk24Pct60plus;
	}

	public Double getNbk24Pct60plus() {
		return nbk24Pct60plus;
	}

	public void setNbk24Pct60plus(Double nbk24Pct60plus) {
		this.nbk24Pct60plus = nbk24Pct60plus;
	}

	public Double getNbk12CommPctPlus() {
		return nbk12CommPctPlus;
	}

	public void setNbk12CommPctPlus(Double nbk12CommPctPlus) {
		this.nbk12CommPctPlus = nbk12CommPctPlus;
	}

	public Double getBk12Pct90plus() {
		return bk12Pct90plus;
	}

	public void setBk12Pct90plus(Double bk12Pct90plus) {
		this.bk12Pct90plus = bk12Pct90plus;
	}

	public Double getBk12DpdProm() {
		return bk12DpdProm;
	}

	public void setBk12DpdProm(Double bk12DpdProm) {
		this.bk12DpdProm = bk12DpdProm;
	}

	public Double getBk12IndQcra() {
		return bk12IndQcra;
	}

	public void setBk12IndQcra(Double bk12IndQcra) {
		this.bk12IndQcra = bk12IndQcra;
	}

	public Double getBk12MaxCreditAmt() {
		return bk12MaxCreditAmt;
	}

	public void setBk12MaxCreditAmt(Double bk12MaxCreditAmt) {
		this.bk12MaxCreditAmt = bk12MaxCreditAmt;
	}

	public Integer getMonthsOnFileBanking() {
		return monthsOnFileBanking;
	}

	public void setMonthsOnFileBanking(Integer monthsOnFileBanking) {
		this.monthsOnFileBanking = monthsOnFileBanking;
	}

	public Integer getMonthsSinceLastOpenBanking() {
		return monthsSinceLastOpenBanking;
	}

	public void setMonthsSinceLastOpenBanking(Integer monthsSinceLastOpenBanking) {
		this.monthsSinceLastOpenBanking = monthsSinceLastOpenBanking;
	}

	public Integer getBkIndPmor() {
		return bkIndPmor;
	}

	public void setBkIndPmor(Integer bkIndPmor) {
		this.bkIndPmor = bkIndPmor;
	}

	public Integer getBk24IndExp() {
		return bk24IndExp;
	}

	public void setBk24IndExp(Integer bk24IndExp) {
		this.bk24IndExp = bk24IndExp;
	}

	public Integer getBk12Inst() {
		return bk12Inst;
	}

	public void setBk12Inst(Integer bk12Inst) {
		this.bk12Inst = bk12Inst;
	}

	public Double getBkDeudaTot() {
		return bkDeudaTot;
	}

	public void setBkDeudaTot(Double bkDeudaTot) {
		this.bkDeudaTot = bkDeudaTot;
	}

	public Double getBkDeudaCp() {
		return bkDeudaCp;
	}

	public void setBkDeudaCp(Double bkDeudaCp) {
		this.bkDeudaCp = bkDeudaCp;
	}

	public Double getNbkDeudaTot() {
		return nbkDeudaTot;
	}

	public void setNbkDeudaTot(Double nbkDeudaTot) {
		this.nbkDeudaTot = nbkDeudaTot;
	}

	public Double getNbkDeudaCp() {
		return nbkDeudaCp;
	}

	public void setNbkDeudaCp(Double nbkDeudaCp) {
		this.nbkDeudaCp = nbkDeudaCp;
	}

	public Double getDeudaTot() {
		return deudaTot;
	}

	public void setDeudaTot(Double deudaTot) {
		this.deudaTot = deudaTot;
	}

	public Double getDeudaTotCp() {
		return deudaTotCp;
	}

	public void setDeudaTotCp(Double deudaTotCp) {
		this.deudaTotCp = deudaTotCp;
	}

	public Date getFechaConsulta() {
		return fechaConsulta;
	}

	public void setFechaConsulta(Date fechaConsulta) {
		this.fechaConsulta = fechaConsulta;
	}

	public Long getFolioConsulta() {
		return folioConsulta;
	}

	public void setFolioConsulta(Long folioConsulta) {
		this.folioConsulta = folioConsulta;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}