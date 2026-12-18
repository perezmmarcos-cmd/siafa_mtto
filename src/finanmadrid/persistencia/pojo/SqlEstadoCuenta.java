package finanmadrid.persistencia.pojo;

import java.io.Serializable;

import finanmadrid.dominio.procesos.contables.GuiableOperacion;

public class SqlEstadoCuenta implements Serializable, GuiableOperacion {
	
	private static final long serialVersionUID = 1L;
	
	private Long idOper;
	
	private Long numeroRecibo;
	
	private String hh= "";
	
	private String ip = "";
	
	private String ddIva = "";
	
	private String ddIntMor = "";
	
	private String ddIvaInt = "";
	
	private String ddIntVen = "";
	
	private String ddCapVenc = "";
	
	//Modificación MACA 27/06/2018 Se agregan conceptos de cargos por Seguro de Daños y de Vida
	private String ddSegAuto = "";
	
	private String ddSegVida = "";
	
	//Modificación MACA 18/11/2020 Se agregan conceptos de Comisión e IVA Beneficio
	private String ddComBen = "";
	
	private String ddIvaComBen = "";
	
	// Mod. rdiaz/OCT-13. Comentamos estas variables y sus metodos get & set, 
	// ya no se estan utilizando dentro del query en EstadosDeCuentaSqlFilter.java
	//	private String ddIvaExg = "";
		
	//	private String ddInteresExg = "";
		
	//	private String ddCapitalExg = "";
	
	private String fl = "";
	
	private String fp = "";
	
	private String tt = "";
	
	private String su = "";
	
	//private String ac = "";
	
	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Long getNumeroRecibo() {
		return numeroRecibo;
	}

	public void setNumeroRecibo(Long numeroRecibo) {
		this.numeroRecibo = numeroRecibo;
	}

	@Override
	public Long getReferencia() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Long getTipoReferencia() {
		// TODO Auto-generated method stub
		return null;
	}

	public String getHh() {
		return hh;
	}

	public void setHh(String hh) {
		this.hh = hh;
	}

	public String getIp() {
		return ip;
	}

	public void setIp(String ip) {
		this.ip = ip;
	}

	public String getDdIva() {
		return ddIva;
	}

	public void setDdIva(String ddIva) {
		this.ddIva = ddIva;
	}

	public String getDdIntMor() {
		return ddIntMor;
	}

	public void setDdIntMor(String ddIntMor) {
		this.ddIntMor = ddIntMor;
	}

	public String getDdIvaInt() {
		return ddIvaInt;
	}

	public void setDdIvaInt(String ddIvaInt) {
		this.ddIvaInt = ddIvaInt;
	}

	public String getDdIntVen() {
		return ddIntVen;
	}

	public void setDdIntVen(String ddIntVen) {
		this.ddIntVen = ddIntVen;
	}

	public String getDdCapVenc() {
		return ddCapVenc;
	}

	public void setDdCapVenc(String ddCapVenc) {
		this.ddCapVenc = ddCapVenc;
	}

	public String getDdSegAuto() {
		return ddSegAuto;
	}

	public void setDdSegAuto(String ddSegAuto) {
		this.ddSegAuto = ddSegAuto;
	}

	public String getDdSegVida() {
		return ddSegVida;
	}

	public void setDdSegVida(String ddSegVida) {
		this.ddSegVida = ddSegVida;
	}

	public String getDdComBen() {
		return ddComBen;
	}

	public void setDdComBen(String ddComBen) {
		this.ddComBen = ddComBen;
	}

	public String getDdIvaComBen() {
		return ddIvaComBen;
	}

	public void setDdIvaComBen(String ddIvaComBen) {
		this.ddIvaComBen = ddIvaComBen;
	}

	public String getFl() {
		return fl;
	}

	public void setFl(String fl) {
		this.fl = fl;
	}

	public String getFp() {
		return fp;
	}

	public void setFp(String fp) {
		this.fp = fp;
	}

	public String getTt() {
		return tt;
	}

	public void setTt(String tt) {
		this.tt = tt;
	}

	public String getSu() {
		return su;
	}

	public void setSu(String su) {
		this.su = su;
	}

	@Override
	public Long getIdBanco() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Long getIdEstatusCartera() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Long getIdTipoCartera() {
		// TODO Auto-generated method stub
		return null;
	}

	//	public String getDdIvaExg() {
	//		return ddIvaExg;
	//	}
	
	//	public void setDdIvaExg(String ddIvaExg) {
	//		this.ddIvaExg = ddIvaExg;
	//	}
	
	//	public String getDdInteresExg() {
	//		return ddInteresExg;
	//	}
	
	//	public void setDdInteresExg(String ddInteresExg) {
	//		this.ddInteresExg = ddInteresExg;
	//	}
	
	//	public String getDdCapitalExg() {
	//		return ddCapitalExg;
	//	}
	
	//	public void setDdCapitalExg(String ddCapitalExg) {
	//		this.ddCapitalExg = ddCapitalExg;
	//	}

	/*public String getAc() {
		return ac;
	}

	public void setAc(String ac) {
		this.ac = ac;
	}*/

	
	
}
