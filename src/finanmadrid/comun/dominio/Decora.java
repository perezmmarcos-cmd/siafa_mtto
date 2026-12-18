package finanmadrid.comun.dominio;

import java.text.NumberFormat;

import finanmadrid.beans.apertura.Personable;
import finanmadrid.beans.apertura.VehiculoDescriptivo;
import finanmadrid.comun.dominio.parser.Parser;

public class Decora 
{
	public static String noNumberExp(Number vo)
	{
		if(vo == null)
			return "0";
		NumberFormat noExp = NumberFormat.getInstance();
		return noExp.format(vo);
	}
	
	public static String getStr(Object dato)
	{
		if(dato == null)
			return "";
		if(dato instanceof Long)
			return ((Long) dato).toString();
		return (String)dato;
	}
	
	
	public static String getFullNameVehiculo(VehiculoDescriptivo dato)
	{
		String name = "";
		if(dato == null)
			return name;
		
		if(Parser.isCad(dato.getMarca()))
			name += dato.getMarca();
		if(Parser.isCad(dato.getModelo()))
			name += " " + dato.getModelo();
		if(Parser.isCad(dato.getAnio()))
			name += " " + dato.getAnio();
	
		return name;
	}
	
	
	public static String getFullName40(Personable dato)
	{
		String name = "";
		if(dato == null)
			return name;
		
		if(Parser.isCad(dato.getNombre()))
			name += dato.getNombre();
		if(Parser.isCad(dato.getPaterno()))
			name += " " + dato.getPaterno();
		if(Parser.isCad(dato.getMaterno()))
			name += " " + dato.getMaterno();
	
		
		if (name.length() < 40 ) {
			name = Parser.rpad(name, ' ', 40);
		} else {
			name = name.substring(0, 40);
		}
		
		return name;
	}
	
	public static String getFullName(Personable dato)
	{
		String name = "";
		if(dato == null)
			return name;
		
		if(Parser.isCad(dato.getNombre()))
			name += dato.getNombre();
		if(Parser.isCad(dato.getPaterno()))
			name += " " + dato.getPaterno();
		if(Parser.isCad(dato.getMaterno()))
			name += " " + dato.getMaterno();
	
		return name;
	}
	/**
	 * Regresa un string con el nombre del objeto Personable en el siguiente orden: Ape. PAterno, Ape. Materno, Nombre 
	 * 
	 * @param dato
	 * @return
	 */
	public static String getFullNamePaternoPrimero(Personable dato)
	{
		String name = "";
		if(dato == null)
			return name;
		
		if(Parser.isCad(dato.getPaterno()))
			name += dato.getPaterno();
		if(Parser.isCad(dato.getMaterno()))
			name += " " + dato.getMaterno();
		if(Parser.isCad(dato.getNombre()))
			name += " " + dato.getNombre();
	
		return name;
	}

}
