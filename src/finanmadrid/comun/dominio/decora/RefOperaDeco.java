package finanmadrid.comun.dominio.decora;

import finanmadrid.comun.dominio.Decora;
import finanmadrid.persistencia.pojo.RefComerciales;
import finanmadrid.persistencia.pojo.RefPersonales;

public class RefOperaDeco 
{
	public static String getName(Object vo)
	{
		if(vo instanceof RefPersonales)
		{
			return Decora.getFullName((RefPersonales)vo);
		}
		if(vo instanceof RefComerciales)
		{
			return ((RefComerciales)vo).getRazonSocial() != null ? ((RefComerciales)vo).getRazonSocial() : "";
		}
		return "";
	}
	
	public static Long getId(Object vo)
	{
		if(vo instanceof RefPersonales)
		{
			return ((RefPersonales)vo).getIdRefPersonales();
		}
		if(vo instanceof RefComerciales)
		{
			return ((RefComerciales)vo).getIdRefComercial();
		}
		return null;
	}
	
	public static String getType(Object vo)
	{
		if(vo instanceof RefPersonales)
		{
			return "rp";
		}
		if(vo instanceof RefComerciales)
		{
			return "rc";
		}
		return null;
	}
}
