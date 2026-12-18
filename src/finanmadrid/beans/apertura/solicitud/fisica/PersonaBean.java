package finanmadrid.beans.apertura.solicitud.fisica;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.beans.apertura.solicitud.Identificable;
import finanmadrid.beans.apertura.solicitud.Localizable;
import finanmadrid.beans.solicitud.AccTelefonable;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.persistencia.ext.pojo.DomiciliosExt;
import finanmadrid.persistencia.ext.pojo.FisicasExt;
import finanmadrid.persistencia.ext.pojo.InfEconomicaFisicaExt;
import finanmadrid.persistencia.ext.pojo.ProspectosFisicosExt;
import finanmadrid.persistencia.ext.pojo.RefBancariasExt;
import finanmadrid.persistencia.ext.pojo.RefPersonalesExt;
import finanmadrid.persistencia.ext.pojo.TelefonosExt;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.InfEconomicaFisica;
import finanmadrid.persistencia.pojo.ProspectosFisicos;
import finanmadrid.persistencia.pojo.RefBancarias;


//@SuppressWarnings("unchecked")
public class PersonaBean implements ValueObject, Identificable, Localizable 
{
	private static final long serialVersionUID = 1L;
	private FisicasExt fis = new FisicasExt(new Fisicas());
	private ProspectosFisicosExt pFis = new ProspectosFisicosExt(new ProspectosFisicos());
	private InfEconomicaFisicaExt infEcono = new InfEconomicaFisicaExt(new InfEconomicaFisica());
	private RefBancariasExt refBancarias = new RefBancariasExt(new RefBancarias());
	private RefPersonalesExt refPersonales = new RefPersonalesExt();
	private List<EmpleoBean> catEmp = new ArrayList<EmpleoBean>();	
	private List<DomiciliosExt> catDom = new ArrayList<DomiciliosExt>();
	private List<TelefonosExt> catTele = new ArrayList<TelefonosExt>();
	
	private List<AccTelefonable> accTeles = new ArrayList<AccTelefonable>();
	
	public FisicasExt getFis() {
		return fis;
	}
	public void setFis(FisicasExt fis) {
		this.fis = fis;
	}
	public ProspectosFisicosExt getPFis() {
		return pFis;
	}
	public void setPFis(ProspectosFisicosExt fis) {
		pFis = fis;
	}
	public InfEconomicaFisicaExt getInfEcono() {
		return infEcono;
	}
	public void setInfEcono(InfEconomicaFisicaExt infEcono) {
		this.infEcono = infEcono;
	}
	public List<DomiciliosExt> getCatDom() {
		return catDom;
	}
	public void setCatDom(List<DomiciliosExt> catDom) {
		this.catDom = catDom;
	}
	public List<TelefonosExt> getCatTele() {
		return catTele;
	}
	public void setCatTele(List<TelefonosExt> catTele) 
	{
		this.catTele = catTele;
	}
	
	public String getTipoTel(int tp)
	{
		if(tp == 0)
		{
			tp = findTp();
		}
		for(int i =0;i <catTele.size(); i++)
		{
			TelefonosExt tele = (TelefonosExt)catTele.get(i);
			if(tele.getTel() == null || tele.getTel().getCatTipoTelefonos()== null || 
				tele.getTel().getCatTipoTelefonos().getCveTipoTelefono() != tp || tele.isPrinted())
				continue;
			tele.setPrinted(true);
			catTele.set(i, tele);
			return tele.getTele();
		}
		return "";
	}
	
	public String getTpNETel(int tp)
	{
		if(tp == 0)
		{
			tp = findTp();
		}
		for(int i =0;i <catTele.size(); i++)
		{
			TelefonosExt tele = (TelefonosExt)catTele.get(i);
			if(tele.getTel().getCatTipoTelefonos()== null || tele.getTel().getCatTipoTelefonos().getCveTipoTelefono() != tp )
				continue;
			catTele.set(i, tele);
			return tele.getNETele();
		}
		return "";
	}
	
	private int findTp()
	{
		for(int i =0;i <catTele.size(); i++)
		{
			TelefonosExt tele = (TelefonosExt)catTele.get(i);
			if(tele.getTel().getCatTipoTelefonos().getCveTipoTelefono() != 1 && 
				tele.getTel().getCatTipoTelefonos().getCveTipoTelefono() != 5)
				return tele.getTel().getCatTipoTelefonos().getCveTipoTelefono().intValue();
		}
		int count[] = {0,0};
		for(int i =0;i <catTele.size(); i++)
		{
			TelefonosExt tele = (TelefonosExt)catTele.get(i);
			if(tele.getTel().getCatTipoTelefonos().getCveTipoTelefono() == 1)
				count[0]++;
			if(tele.getTel().getCatTipoTelefonos().getCveTipoTelefono() == 5)
				count[1]++;
		}
		if(count[0]==2)
			return 1;
		if(count[1]==2)
			return 5;
		return 0;
	}
	
	public DomiciliosExt getDomStatus(String st)
	{
		for(int i =0;i <catDom.size(); i++)
		{
			DomiciliosExt dom = (DomiciliosExt) catDom.get(i);
			if(dom.getStatus().equals(st))
				return dom;
		}
		return new DomiciliosExt(new Domicilios());
	}

	public EmpleoBean getEmpStatus(String st)
	{
		
		for(int i =0;i <catEmp.size(); i++)
		{
			EmpleoBean emp = (EmpleoBean) catEmp.get(i);
			if(emp.getStatus().equals(st))
				return emp;
		}
		return new EmpleoBean();
	}
	
	public List<EmpleoBean> getCatEmp() {
		return catEmp;
	}
	public void setCatEmp(List<EmpleoBean> catEmp) {
		this.catEmp = catEmp;
	}
	public RefBancariasExt getRefBancarias() {
		return refBancarias;
	}
	public void setRefBancarias(RefBancariasExt refBancarias) {
		this.refBancarias = refBancarias;
	}
	public RefPersonalesExt getRefPersonales() {
		return refPersonales;
	}
	public void setRefPersonales(RefPersonalesExt refPersonales) {
		this.refPersonales = refPersonales;
	}
	public List<AccTelefonable> getAccTeles() {
		return accTeles;
	}
	public void setAccTeles(List<AccTelefonable> accTeles) {
		this.accTeles = accTeles;
	}
	@Override
	public List<DomiciliosExt> getDoms() {
		return catDom;
	}
	@Override
	public List<TelefonosExt> getTels() {
		return catTele;
	}
}
