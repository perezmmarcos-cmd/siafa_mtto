package finanmadrid.beans.apertura.solicitud.moral;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.persistencia.ext.pojo.DomiciliosExt;
import finanmadrid.persistencia.ext.pojo.RefComercialesExt;
import finanmadrid.persistencia.ext.pojo.TelefonosExt;
import finanmadrid.persistencia.pojo.Domicilios;

@SuppressWarnings("unchecked")
public class RefComercialBean 
{	
	private RefComercialesExt refComer = null;
	private List doms = new ArrayList();
	private List tels = new ArrayList();
	
	public RefComercialesExt getRefComer() {
		return refComer;
	}
	public void setRefComer(RefComercialesExt refComer) {
		this.refComer = refComer;
	}
	public List getDoms() {
		return doms;
	}
	public void setDoms(List doms) {
		this.doms = doms;
	}
	public List getTels() {
		return tels;
	}
	public void setTels(List tels) {
		this.tels = tels;
	}
	
	public String getTipoTel(int tp)
	{
		for(int i =0;i <tels.size(); i++)
		{
			TelefonosExt tele = (TelefonosExt)tels.get(i);
			if(tp == tele.getTel().getCatTipoTelefonos().getCveTipoTelefono() || 
				(tp==0 && tele.getTel().getCatTipoTelefonos().getCveTipoTelefono()!=1 && 
				tele.getTel().getCatTipoTelefonos().getCveTipoTelefono()!=5))
				return tele.getTele();
		}
		return "";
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
}
