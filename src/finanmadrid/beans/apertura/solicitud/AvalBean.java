package finanmadrid.beans.apertura.solicitud;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.beans.apertura.solicitud.fisica.PersonaBean;
import finanmadrid.beans.apertura.solicitud.moral.MoralBean;
import finanmadrid.persistencia.ext.pojo.DomiciliosExt;
import finanmadrid.persistencia.pojo.Domicilios;

public class AvalBean implements java.io.Serializable
{
	private static final long serialVersionUID = 1L;
	private int tp = 0;
	private PersonaBean fis = null;
	private MoralBean mora = null;
	public int getTp() {
		return tp;
	}
	public void setTp(int tp) {
		this.tp = tp;
	}
	public PersonaBean getFis() {
		return fis;
	}
	public void setFis(PersonaBean fis) {
		this.fis = fis;
	}
	public MoralBean getMora() {
		return mora;
	}
	public void setMora(MoralBean mora) {
		this.mora = mora;
	}
	public String getName()
	{
		if(fis != null)
			return fis.getFis().getName();
		return mora.getMoral().getRazonsocial();
	}
	
	public String getNombreCompleto(){
		if(fis != null)
			return fis.getFis().getNamePaternoPrimero();
		return mora.getMoral().getRazonsocial();
		
	}
	
	public String getRfc()
	{
		if(fis != null )
			return fis.getFis().getRfc();
		if(mora != null )
			return mora.getMoral().getRfc();
		return "";
	}
	
	public DomiciliosExt getDomStatus(String st)
	{
		List<DomiciliosExt> catDom = new ArrayList<DomiciliosExt>(); 
		if(fis != null && fis.getCatDom() != null)
			catDom = fis.getCatDom();
		if(mora != null && mora.getDoms() != null)
			catDom = mora.getDoms();
		for(DomiciliosExt dom : catDom)
		{
			if(dom.getStatus().equals(st))
				return dom;
		}
		return new DomiciliosExt(new Domicilios());
	}
    
}
