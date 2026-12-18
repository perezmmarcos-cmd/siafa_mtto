package finanmadrid.comun.dominio.decora;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.pojo.Telefonos;

public class TelDeco 
{
	public static String getTelAllData(Telefonos tel)
	{
		if(tel == null)
			return "";
		String dato = "";
		if(Parser.isCad(tel.getLada()))
			dato += "("+tel.getLada()+")";
		if(Parser.isCad(tel.getTelefono()))
			dato += " " + tel.getTelefono();
		if(Parser.isCad(tel.getExtension()))
			dato += " Ext."+ tel.getExtension();
		return dato;
	}
	
	public static String getNETele(Telefonos tel)
	{
		String tele = "";
		if(tel == null)
			return tele;
		if(tel.getLada() != null)
			tele = tel.getLada().trim();
		if(tel.getTelefono() != null)
			tele += " " + tel.getTelefono().trim();
		return tele;
	}

	public static String getTele(Telefonos tel)
	{
		String tele = "";
		if(tel == null)
			return tele;
		if(tel.getLada() != null)
			tele = tel.getLada();
		if(tel.getTelefono() != null)
			tele += " " + tel.getTelefono();
		if(tel.getExtension() != null)
			tele += " ext: " + tel.getExtension();
		return tele;
	}
}
