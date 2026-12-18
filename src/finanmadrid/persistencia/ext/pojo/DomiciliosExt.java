package finanmadrid.persistencia.ext.pojo;

import finanmadrid.comun.dominio.decora.DomDeco;
import finanmadrid.persistencia.pojo.Domicilios;

public class DomiciliosExt 
{
	private Domicilios dom = null;
	private String status = "";

	public DomiciliosExt()
	{
	}

	public DomiciliosExt(Domicilios dom)
	{
		this.dom = dom;
	}

	public String getStatus() 
	{
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}

	public String getTpCalle()
	{
		if(dom != null && dom.getCatTiposCalle() != null && dom.getCatTiposCalle().getDescripcion() != null)
			return dom.getCatTiposCalle().getDescripcion();
		return "";
	}

	public String getDomicilio()
	{
		return DomDeco.getDomicilio(dom);
	}
	public String getDomAll()
	{
		return DomDeco.getDomAll(dom);
	}
	
	public String getColDesc()
	{
		return DomDeco.getColDesc(dom);	
	}
	
	public String getCp()
	{
		return DomDeco.getCp(dom);
	}
	
	public Domicilios getDom() {
		return dom;
	}
	public void setDom(Domicilios dom) {
		this.dom = dom;
	}
	public String getCdDesc()
	{
		return DomDeco.getCdDesc(dom);
	}
	
	public String getEdoDesc()
	{
		return DomDeco.getEdoDesc(dom);
	}
		
	public String getAniosResidencia()
	{
		return DomDeco.getAniosResidencia(dom);
	}	
	
	public String getMesesResidencia()
	{
		return DomDeco.getMesesResidencia(dom);
	}	
	
}
