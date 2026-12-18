package finanmadrid.beans.apertura.solicitud.moral;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.actions.apertura.pmorales.accionistas.MenuAccionistaWrapper;
import finanmadrid.beans.apertura.solicitud.Identificable;
import finanmadrid.beans.apertura.solicitud.Localizable;
import finanmadrid.beans.solicitud.AccTelefonable;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.persistencia.ext.pojo.DomiciliosExt;
import finanmadrid.persistencia.ext.pojo.InfEconomicaMoralExt;
import finanmadrid.persistencia.ext.pojo.InfJuridicaExt;
import finanmadrid.persistencia.ext.pojo.MoralesExt;
import finanmadrid.persistencia.ext.pojo.ProspectosMoralesExt;
import finanmadrid.persistencia.ext.pojo.RefBancariasExt;
import finanmadrid.persistencia.ext.pojo.TelefonosExt;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.Morales;

//@SuppressWarnings("unchecked")
public class MoralBean implements ValueObject, Identificable, Localizable 
{
	private static final long serialVersionUID = 1L;
	private MoralesExt moral = null;
	private ProspectosMoralesExt prosMoral = null;
	private InfEconomicaMoralExt infEcon = null;
	private List<DomiciliosExt> doms = new ArrayList<DomiciliosExt>();
	private List<TelefonosExt> tels = new ArrayList<TelefonosExt>();
	private List<RefBancariasExt> refBank = new ArrayList<RefBancariasExt>();
	private InfJuridicaExt infJuridica = null;
	private List<MenuAccionistaWrapper> accionistas = new ArrayList<MenuAccionistaWrapper>();
	private List<AccTelefonable> accTeles = new ArrayList<AccTelefonable>();
	private List<RefComercialBean> refComer = new ArrayList<RefComercialBean>();

	public List<MenuAccionistaWrapper> getAccionistas() {
		return accionistas;
	}
	public void setAccionistas(List<MenuAccionistaWrapper> accionistas) {
		this.accionistas = accionistas;
	}
	
	public InfJuridicaExt getInfJuridica() {
		return infJuridica;
	}
	public void setInfJuridica(InfJuridicaExt infJuridica) {
		this.infJuridica = infJuridica;
	}
	public MoralesExt getMoral() {
		if (moral == null){
			moral = new MoralesExt(new Morales());
		}
		return moral;
	}
	public void setMoral(MoralesExt moral) {
		this.moral = moral;
	}
	public ProspectosMoralesExt getProsMoral() {
		return prosMoral;
	}
	public void setProsMoral(ProspectosMoralesExt prosMoral) {
		this.prosMoral = prosMoral;
	}
	public List<DomiciliosExt> getDoms() {
		return doms;
	}
	public void setDoms(List<DomiciliosExt> doms) {
		this.doms = doms;
	}
	public List<TelefonosExt> getTels() {
		return tels;
	}
	public void setTels(List<TelefonosExt> tels) {
		this.tels = tels;
	}
		
	public String getTipoTel(int tp)
	{
		for(int i =0;i <tels.size(); i++)
		{
			TelefonosExt tele = (TelefonosExt)tels.get(i);
			if(tele.getTel().getCatTipoTelefonos().getCveTipoTelefono() != tp || tele.isPrinted())
				continue;
			tele.setPrinted(true);
			tels.set(i, tele);
			return tele.getTele();
		}
		return "";
	}

	public String getTpNETel(int tp)
	{
		for(int i =0;i <tels.size(); i++)
		{
			TelefonosExt tele = (TelefonosExt)tels.get(i);
			if(tele.getTel().getCatTipoTelefonos().getCveTipoTelefono() != tp || tele.isPrinted())
				continue;
			tele.setPrinted(true);
			tels.set(i, tele);
			return tele.getNETele();
		}
		return "";
	}

	public String getAllTel()
	{
		String teles = "";
		for(int i =0;i <tels.size(); i++)
		{
			TelefonosExt tele = (TelefonosExt)tels.get(i);
			if(!tele.getTele().equals(""))
			{
				if(i>0)
					teles += "\n";
				teles += tele.getTele();
			}
				
		}
		return teles;
	}

	public DomiciliosExt getDomStatus(String st)
	{
		for(int i =0;i <doms.size(); i++)
		{
			DomiciliosExt dom = (DomiciliosExt) doms.get(i);
			if(dom.getStatus().equals(st))
				return dom;
		}
		return new DomiciliosExt(new Domicilios());
	}
	public InfEconomicaMoralExt getInfEcon() {
		return infEcon;
	}
	public void setInfEcon(InfEconomicaMoralExt infEcon) {
		this.infEcon = infEcon;
	}
	public List<RefBancariasExt> getRefBank() {
		return refBank;
	}
	public void setRefBank(List<RefBancariasExt> refBank) {
		this.refBank = refBank;
	}
	public List<DomiciliosExt> getCatDom() {
		return doms;
	}
	public List<TelefonosExt> getCatTele() {
		return tels;
	}
	public List<AccTelefonable> getAccTeles() {
		return accTeles;
	}
	public void setAccTeles(List<AccTelefonable> accTeles) {
		this.accTeles = accTeles;
	}
	public List<RefComercialBean> getRefComer() {
		return refComer;
	}
	public void setRefComer(List<RefComercialBean> refComer) {
		this.refComer = refComer;
	}
	
	
	
}
