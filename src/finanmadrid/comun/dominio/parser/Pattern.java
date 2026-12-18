package finanmadrid.comun.dominio.parser;

import java.util.List;

@SuppressWarnings("unchecked")
public class Pattern 
{
	private Object att;
	private String name;
	public Object getAtt() {
		return att;
	}
	public void setAtt(Object att) {
		this.att = att;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void addPrex(String prex)
	{
		name = prex + name;
	}
	
	public static void setPrex(List sour, List tar, String prex)
	{
		for(int i=0; i<sour.size(); i++)
		{
			Pattern patt = (Pattern) sour.get(i);
			patt.addPrex(prex);
			tar.add(patt);
			
		}
	}

}
