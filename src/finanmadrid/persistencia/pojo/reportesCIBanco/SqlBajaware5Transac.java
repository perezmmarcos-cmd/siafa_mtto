package finanmadrid.persistencia.pojo.reportesCIBanco;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

import org.hibernate.annotations.Immutable;

/**
 * 
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("serial")
@Entity
@Immutable
public class SqlBajaware5Transac implements Serializable {

	private Long idOper;
	private String idCred;
	private Date fchCie;
	private Double pagTeor;
	private Double saldIni;
	private Double capIni;
	private Double dispo;
	private Double compras;
	private Double finSeg;
	private Double intRefin;
	private Double revPags;
	private Double pagCapR;
	private Double vntaCap;
	private Double bursCap;
	private Double dacionCap;
	private Double adjudiCap;
	private Double quebrant;
	private Double apAntiCap;
	private Double capFin;
	private Double intIni;
	private Double intDev;
	private Double intRever;
	private Double pagIntR;
	private Double vntaInt;
	private Double bursInt;
	private Double dacionInt;
	private Double adjudiInt;
	private Double intRefDis;
	private Double bonifDesc;
	private Double apAntiInt;
	private Double intFin;
	private Double saldFin;
	private Integer diasATR;
	private Integer stAn;
	private Integer stat;
	private Double tasa;
	private Double exigMCap;
	private Double exigMInt;
	private Double exigMIva;
	private Double exigMAcc;
	private Double exigMes;
	private Double exATRCap;
	private Double exATRInt;
	private Double exATRIva;
	private Double exATRAcc;
	private Double exigATR;
	private Double pagoExig;
	private Double pagIvaR;
	private Double apAntiIva;
	private Double pagAccR;
	private Double apAntiAcc;
	private Double pagIMorR;
	private Double pagoReal;
	private Double volPago;
	private Double capNE;
	private Double capEx;
	private Double intNE;
	private Double intEx;
	private Date fchPrxAm;
	private Date fchExig;
	private Date fchPag;
	private Date fchUPC;
	private Integer diasClcIn;
	private Double saldPrm;
	private Double anticipIni;
	private Double anticipRecib;
	private Double anticipFin;
	
	public SqlBajaware5Transac() {
		super();
	}

	public SqlBajaware5Transac(Long idOper) {
		super();
		this.idOper = idOper;
	}

	@Id
	@Column(name="id_oper")
	public Long getIdOper() {
		return idOper;
	}
	
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	@Column(name="id_cred")
	public String getIdCred() {
		return idCred;
	}

	public void setIdCred(String idCred) {
		this.idCred = idCred;
	}
	@Column(name="fch_cie")
	public Date getFchCie() {
		return fchCie;
	}

	public void setFchCie(Date fchCie) {
		this.fchCie = fchCie;
	}
	@Column(name="pag_teor")
	public Double getPagTeor() {
		return pagTeor;
	}

	public void setPagTeor(Double pagTeor) {
		this.pagTeor = pagTeor;
	}
	@Column(name="sald_ini")
	public Double getSaldIni() {
		return saldIni;
	}

	public void setSaldIni(Double saldIni) {
		this.saldIni = saldIni;
	}
	@Column(name="cap_ini")
	public Double getCapIni() {
		return capIni;
	}

	public void setCapIni(Double capIni) {
		this.capIni = capIni;
	}
	@Column(name="dispo")
	public Double getDispo() {
		return dispo;
	}

	public void setDispo(Double dispo) {
		this.dispo = dispo;
	}
	@Column(name="compras")
	public Double getCompras() {
		return compras;
	}

	public void setCompras(Double compras) {
		this.compras = compras;
	}
	@Column(name="fin_seg")
	public Double getFinSeg() {
		return finSeg;
	}

	public void setFinSeg(Double finSeg) {
		this.finSeg = finSeg;
	}
	@Column(name="int_refin")
	public Double getIntRefin() {
		return intRefin;
	}

	public void setIntRefin(Double intRefin) {
		this.intRefin = intRefin;
	}
	@Column(name="rev_pags")
	public Double getRevPags() {
		return revPags;
	}

	public void setRevPags(Double revPags) {
		this.revPags = revPags;
	}
	@Column(name="pag_cap_r")
	public Double getPagCapR() {
		return pagCapR;
	}

	public void setPagCapR(Double pagCapR) {
		this.pagCapR = pagCapR;
	}
	@Column(name="vnta_cap")
	public Double getVntaCap() {
		return vntaCap;
	}

	public void setVntaCap(Double vntaCap) {
		this.vntaCap = vntaCap;
	}
	@Column(name="burs_cap")
	public Double getBursCap() {
		return bursCap;
	}

	public void setBursCap(Double bursCap) {
		this.bursCap = bursCap;
	}
	@Column(name="dacion_cap")
	public Double getDacionCap() {
		return dacionCap;
	}

	public void setDacionCap(Double dacionCap) {
		this.dacionCap = dacionCap;
	}
	@Column(name="adjudi_cap")
	public Double getAdjudiCap() {
		return adjudiCap;
	}

	public void setAdjudiCap(Double adjudiCap) {
		this.adjudiCap = adjudiCap;
	}
	@Column(name="quebrant")
	public Double getQuebrant() {
		return quebrant;
	}

	public void setQuebrant(Double quebrant) {
		this.quebrant = quebrant;
	}
	@Column(name="ap_anti_cap")
	public Double getApAntiCap() {
		return apAntiCap;
	}

	public void setApAntiCap(Double apAntiCap) {
		this.apAntiCap = apAntiCap;
	}
	@Column(name="cap_fin")
	public Double getCapFin() {
		return capFin;
	}

	public void setCapFin(Double capFin) {
		this.capFin = capFin;
	}
	@Column(name="int_ini")
	public Double getIntIni() {
		return intIni;
	}

	public void setIntIni(Double intIni) {
		this.intIni = intIni;
	}
	@Column(name="int_dev")
	public Double getIntDev() {
		return intDev;
	}

	public void setIntDev(Double intDev) {
		this.intDev = intDev;
	}
	@Column(name="int_rever")
	public Double getIntRever() {
		return intRever;
	}

	public void setIntRever(Double intRever) {
		this.intRever = intRever;
	}
	@Column(name="pag_int_r")
	public Double getPagIntR() {
		return pagIntR;
	}

	public void setPagIntR(Double pagIntR) {
		this.pagIntR = pagIntR;
	}
	@Column(name="vnta_int")
	public Double getVntaInt() {
		return vntaInt;
	}

	public void setVntaInt(Double vntaInt) {
		this.vntaInt = vntaInt;
	}
	@Column(name="burs_int")
	public Double getBursInt() {
		return bursInt;
	}

	public void setBursInt(Double bursInt) {
		this.bursInt = bursInt;
	}
	@Column(name="dacion_int")
	public Double getDacionInt() {
		return dacionInt;
	}

	public void setDacionInt(Double dacionInt) {
		this.dacionInt = dacionInt;
	}
	@Column(name="adjudi_int")
	public Double getAdjudiInt() {
		return adjudiInt;
	}

	public void setAdjudiInt(Double adjudiInt) {
		this.adjudiInt = adjudiInt;
	}
	@Column(name="int_ref_dis")
	public Double getIntRefDis() {
		return intRefDis;
	}

	public void setIntRefDis(Double intRefDis) {
		this.intRefDis = intRefDis;
	}
	@Column(name="bonif_desc")
	public Double getBonifDesc() {
		return bonifDesc;
	}

	public void setBonifDesc(Double bonifDesc) {
		this.bonifDesc = bonifDesc;
	}
	@Column(name="ap_anti_int")
	public Double getApAntiInt() {
		return apAntiInt;
	}

	public void setApAntiInt(Double apAntiInt) {
		this.apAntiInt = apAntiInt;
	}
	@Column(name="int_fin")
	public Double getIntFin() {
		return intFin;
	}

	public void setIntFin(Double intFin) {
		this.intFin = intFin;
	}
	@Column(name="sald_fin")
	public Double getSaldFin() {
		return saldFin;
	}

	public void setSaldFin(Double saldFin) {
		this.saldFin = saldFin;
	}
	@Column(name="dias_atr")
	public Integer getDiasATR() {
		return diasATR;
	}

	public void setDiasATR(Integer diasATR) {
		this.diasATR = diasATR;
	}
	@Column(name="st_an")
	public Integer getStAn() {
		return stAn;
	}

	public void setStAn(Integer stAn) {
		this.stAn = stAn;
	}
	@Column(name="stat")
	public Integer getStat() {
		return stat;
	}

	public void setStat(Integer stat) {
		this.stat = stat;
	}
	@Column(name="tasa")
	public Double getTasa() {
		return tasa;
	}

	public void setTasa(Double tasa) {
		this.tasa = tasa;
	}
	@Column(name="exig_m_cap")
	public Double getExigMCap() {
		return exigMCap;
	}

	public void setExigMCap(Double exigMCap) {
		this.exigMCap = exigMCap;
	}
	@Column(name="exig_m_int")
	public Double getExigMInt() {
		return exigMInt;
	}

	public void setExigMInt(Double exigMInt) {
		this.exigMInt = exigMInt;
	}
	@Column(name="exig_m_iva")
	public Double getExigMIva() {
		return exigMIva;
	}

	public void setExigMIva(Double exigMIva) {
		this.exigMIva = exigMIva;
	}
	@Column(name="exig_m_acc")
	public Double getExigMAcc() {
		return exigMAcc;
	}

	public void setExigMAcc(Double exigMAcc) {
		this.exigMAcc = exigMAcc;
	}
	@Column(name="exig_mes")
	public Double getExigMes() {
		return exigMes;
	}

	public void setExigMes(Double exigMes) {
		this.exigMes = exigMes;
	}
	@Column(name="ex_atr_cap")
	public Double getExATRCap() {
		return exATRCap;
	}

	public void setExATRCap(Double exATRCap) {
		this.exATRCap = exATRCap;
	}
	@Column(name="ex_atr_int")
	public Double getExATRInt() {
		return exATRInt;
	}

	public void setExATRInt(Double exATRInt) {
		this.exATRInt = exATRInt;
	}
	@Column(name="ex_atr_iva")
	public Double getExATRIva() {
		return exATRIva;
	}

	public void setExATRIva(Double exATRIva) {
		this.exATRIva = exATRIva;
	}
	@Column(name="ex_atr_acc")
	public Double getExATRAcc() {
		return exATRAcc;
	}

	public void setExATRAcc(Double exATRAcc) {
		this.exATRAcc = exATRAcc;
	}
	@Column(name="exig_atr")
	public Double getExigATR() {
		return exigATR;
	}

	public void setExigATR(Double exigATR) {
		this.exigATR = exigATR;
	}
	@Column(name="pago_exig")
	public Double getPagoExig() {
		return pagoExig;
	}

	public void setPagoExig(Double pagoExig) {
		this.pagoExig = pagoExig;
	}
	@Column(name="pag_iva_r")
	public Double getPagIvaR() {
		return pagIvaR;
	}

	public void setPagIvaR(Double pagIvaR) {
		this.pagIvaR = pagIvaR;
	}
	@Column(name="ap_anti_iva")
	public Double getApAntiIva() {
		return apAntiIva;
	}

	public void setApAntiIva(Double apAntiIva) {
		this.apAntiIva = apAntiIva;
	}
	@Column(name="pag_acc_r")
	public Double getPagAccR() {
		return pagAccR;
	}

	public void setPagAccR(Double pagAccR) {
		this.pagAccR = pagAccR;
	}
	@Column(name="ap_anti_acc")
	public Double getApAntiAcc() {
		return apAntiAcc;
	}

	public void setApAntiAcc(Double apAntiAcc) {
		this.apAntiAcc = apAntiAcc;
	}
	@Column(name="pag_i_mor_r")
	public Double getPagIMorR() {
		return pagIMorR;
	}

	public void setPagIMorR(Double pagIMorR) {
		this.pagIMorR = pagIMorR;
	}
	@Column(name="pago_real")
	public Double getPagoReal() {
		return pagoReal;
	}

	public void setPagoReal(Double pagoReal) {
		this.pagoReal = pagoReal;
	}
	@Column(name="vol_pago")
	public Double getVolPago() {
		return volPago;
	}

	public void setVolPago(Double volPago) {
		this.volPago = volPago;
	}
	@Column(name="cap_n_e")
	public Double getCapNE() {
		return capNE;
	}

	public void setCapNE(Double capNE) {
		this.capNE = capNE;
	}
	@Column(name="cap_ex")
	public Double getCapEx() {
		return capEx;
	}

	public void setCapEx(Double capEx) {
		this.capEx = capEx;
	}
	@Column(name="int_n_e")
	public Double getIntNE() {
		return intNE;
	}

	public void setIntNE(Double intNE) {
		this.intNE = intNE;
	}
	@Column(name="int_ex")
	public Double getIntEx() {
		return intEx;
	}

	public void setIntEx(Double intEx) {
		this.intEx = intEx;
	}
	@Column(name="fch_prx_am")
	public Date getFchPrxAm() {
		return fchPrxAm;
	}

	public void setFchPrxAm(Date fchPrxAm) {
		this.fchPrxAm = fchPrxAm;
	}
	@Column(name="fch_exig")
	public Date getFchExig() {
		return fchExig;
	}

	public void setFchExig(Date fchExig) {
		this.fchExig = fchExig;
	}
	@Column(name="fch_pag")
	public Date getFchPag() {
		return fchPag;
	}

	public void setFchPag(Date fchPag) {
		this.fchPag = fchPag;
	}
	@Column(name="fch_UPC")
	public Date getFchUPC() {
		return fchUPC;
	}

	public void setFchUPC(Date fchUPC) {
		this.fchUPC = fchUPC;
	}
	@Column(name="dias_clc_in")
	public Integer getDiasClcIn() {
		return diasClcIn;
	}

	public void setDiasClcIn(Integer diasClcIn) {
		this.diasClcIn = diasClcIn;
	}
	@Column(name="sald_prm")
	public Double getSaldPrm() {
		return saldPrm;
	}

	public void setSaldPrm(Double saldPrm) {
		this.saldPrm = saldPrm;
	}
	@Column(name="anticip_ini")
	public Double getAnticipIni() {
		return anticipIni;
	}

	public void setAnticipIni(Double anticipIni) {
		this.anticipIni = anticipIni;
	}
	@Column(name="anticip_recib")
	public Double getAnticipRecib() {
		return anticipRecib;
	}

	public void setAnticipRecib(Double anticipRecib) {
		this.anticipRecib = anticipRecib;
	}
	@Column(name="anticip_fin")
	public Double getAnticipFin() {
		return anticipFin;
	}

	public void setAnticipFin(Double anticipFin) {
		this.anticipFin = anticipFin;
	}

}
