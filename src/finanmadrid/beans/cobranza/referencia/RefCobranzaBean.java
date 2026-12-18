package finanmadrid.beans.cobranza.referencia;

import java.util.List;

import finanmadrid.beans.solicitud.AccesorioBean;
import finanmadrid.comun.dominio.decora.DomDeco;
import finanmadrid.comun.dominio.decora.RefOperaDeco;
import finanmadrid.comun.dominio.decora.TelDeco;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.RefPersonales;
import finanmadrid.persistencia.pojo.Telefonos;

public class RefCobranzaBean 
{
	private AccesorioBean refer;
	private List<AccesorioBean> tels;
	private List<AccesorioBean> doms;
	
	public AccesorioBean getRefer() {
		return refer;
	}
	public void setRefer(AccesorioBean refer) {
		this.refer = refer;
	}
	public List<AccesorioBean> getTels() {
		return tels;
	}
	public void setTels(List<AccesorioBean> tels) {
		this.tels = tels;
	}
	public List<AccesorioBean> getDoms() {
		return doms;
	}
	public void setDoms(List<AccesorioBean> doms) {
		this.doms = doms;
	}
	public String getTelefono()
	{
		if(tels == null || tels.size() == 0)
			return "";
		for(AccesorioBean tel : tels)
		{
			return TelDeco.getTelAllData((Telefonos)tel.getVo());
		}
		return "";
	}
	
	public String getDomicilio()
	{
		if(doms == null || doms.size() == 0)
			return "";
		for(AccesorioBean dom : doms)
		{
			return DomDeco.getDomAll((Domicilios)dom.getVo());
		}
		return "";
	}
	
	public String getLnkName()
	{
		return "<a href=\"javaScript:jsRefCobra("+((RefPersonales)refer.getVo()).getIdRefPersonales()+")\">" + 
				RefOperaDeco.getName(refer.getVo())+
			"</a>"; 
	}

	public String getLnkTele()
	{
		return "<a href=\"javaScript:jsRefCobra("+((RefPersonales)refer.getVo()).getIdRefPersonales()+")\">" + getTelefono() + "</a>"; 
	}

	public String getLnkDom()
	{
		return "<a href=\"javaScript:jsRefCobra("+((RefPersonales)refer.getVo()).getIdRefPersonales()+")\">" + getDomicilio() + "</a>"; 
	}

	public String getName()
	{
		return RefOperaDeco.getName(refer.getVo());
	}
}
