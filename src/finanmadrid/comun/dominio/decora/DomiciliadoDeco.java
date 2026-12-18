package finanmadrid.comun.dominio.decora;

import finanmadrid.comun.dominio.Mensajes;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;

public class DomiciliadoDeco 
{
	private static Cotizaciones getCotiza(Object vo)
	{
		if(vo == null)
			return null;
		if(vo instanceof VwProsVehiculoCotizacion)
		{
			return ((VwProsVehiculoCotizacion)vo).getCotizaciones();
		}
		if(vo instanceof Cotizaciones)
		{
			return (Cotizaciones)vo;
		}
		return null;
	}
	public static String formaPago(Object vo)
	{
		Cotizaciones cotiza = getCotiza(vo);
		if(cotiza == null)
			return "";
		if(Parser.isCad(cotiza.getNumCuenta()))
			return Mensajes.messages.getMessage("operacion.domiciliado");
		return Mensajes.messages.getMessage("operacion.referenciado");
	}
	public static String getNumCuenta(Object vo)
	{
		Cotizaciones cotiza = getCotiza(vo);
		if(cotiza == null)
			return "";
		if(Parser.isCad(cotiza.getNumCuenta()))
			return cotiza.getNumCuenta();
		return "";
	}
	
	public static String getBank(Object vo)
	{
		Cotizaciones cotiza = getCotiza(vo);
		if(cotiza == null || cotiza.getCatBancos() == null || cotiza.getCatBancos().getDescripcion() == null)
			return "";
		return cotiza.getCatBancos().getDescripcion();
	}
}
