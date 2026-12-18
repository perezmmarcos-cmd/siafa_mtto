package finanmadrid.comun.dominio.decora;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.DAO.CpDAO;
import finanmadrid.persistencia.pojo.Domicilios;

public class DomDeco 
{
	public static String getStEnIn(Domicilios dom) //Street External number Internal Number
	{
		if(dom == null)
			return "";
		String dato = "";
		if(dom.getCatTiposCalle() != null)
			dato +=	dom.getCatTiposCalle().getDescripcion();
		if(Parser.isCad(dom.getCalle()))
			dato += " " + dom.getCalle();
		if(Parser.isCad(dom.getNumeroExt()))
			dato += ", " + dom.getNumeroExt();
		if(Parser.isCad(dom.getNumeroInt()))
			dato += " Int. " + dom.getNumeroInt();
		return dato;
	}
	
	public static String getCalle(Domicilios dom)
	{
		if(dom == null)
			return "";
		if(Parser.isCad(dom.getCalle()))
			return dom.getCalle();
		return "";
	}
	
	public static String getDomicilio(Domicilios dom)
	{
		if(dom == null)
			return "";
		String domDes = "";
		if(dom.getCatTiposCalle() != null)
			domDes = dom.getCatTiposCalle().getDescripcion();
		if(dom.getCalle() != null)
			domDes += " " + dom.getCalle();
		if(dom.getNumeroExt() != null)
			domDes += " " + dom.getNumeroExt();
		if(dom.getNumeroInt() != null)
			domDes += " " + dom.getNumeroInt();
		return domDes;
	}
	public static String getDomAll(Domicilios dom)
	{
		if(dom == null)
			return "";
		String domDes = getDomicilio(dom);
		domDes += " " + getColDesc(dom);
		domDes += " " + getCdDesc(dom);
		domDes += " " + getEdoDesc(dom);
		domDes += " " + getCp(dom);
		return domDes;
	}
	
	public static String getColDesc(Domicilios dom)
	{
		if(dom == null || dom.getColonia()==null)
			return "";
		try{
			return (new CpDAO()).findById(new Long(dom.getColonia())).getAsenta();
		}catch(Exception e){
			return dom.getColonia();	
		}
	}
	
	public static String getCp(Domicilios dom)
	{
		if(dom == null || dom.getCp() == null)
			return "";
		return dom.getCp();
	}
	
	public static String getCdDesc(Domicilios dom)
	{
		if(dom == null || dom.getCatCiudades() == null )
			return "";
		return dom.getCatCiudades().getDescripcion();
	}
	
	public static String getEdoDesc(Domicilios dom)
	{
		if(dom == null || dom.getCatEstados() == null || dom.getCatEstados().getDescripcion() == null)
			return "";	
		return dom.getCatEstados().getDescripcion();
	}
	
	public static String getAniosResidencia(Domicilios dom)
	{
		if(dom == null || dom.getAniosResidencia() == null)
			return "";
		return dom.getAniosResidencia().toString();
	}	
	
	public static String getMesesResidencia(Domicilios dom)
	{
		if(dom == null || dom.getMesesResidencia() == null)
			return "";
		return dom.getMesesResidencia().toString();
	}	
	
}
