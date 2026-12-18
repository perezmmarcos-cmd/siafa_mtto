package finanmadrid.persistencia.ext.pojo;

import finanmadrid.comun.dominio.Decora;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.pojo.Fisicas;

public class FisicasExt 
{
	private Fisicas fis = null;
	
	public FisicasExt( Fisicas fis)
	{
		this.fis =fis;
	}
	public Fisicas getFis() {
		return fis;
	}
	public void setFis(Fisicas fis) {
		this.fis = fis;
	}
	public String getFNacio()
	{
		if(fis.getFechaNacimiento() == null)
			return "";
		return Parser.shDate(fis.getFechaNacimiento());
	}
	public long getEdad()
	{
		if(fis.getFechaNacimiento() == null)
			return 0;
		return Parser.getAge(fis.getFechaNacimiento());
	}
	
	public String getRfc()
	{
		if(fis == null || fis.getRfc() == null)
			return "";
		return fis.getRfc();
	}

	public String getName()
	{
		return Decora.getFullName(fis);
	}
	
	public String getNamePaternoPrimero()
	{
		return Decora.getFullNamePaternoPrimero(fis);
	}
	
	public Long getAge()
	{
		return Parser.getAge(fis.getFechaNacimiento());
	}
	
	public String getPaterno() {
		if(fis.getPaterno() == null)
			return "";
        return fis.getPaterno();
    }
    
    public String getMaterno() {
    	if(fis.getMaterno() == null)
    		return "";
        return fis.getMaterno();
    }
    
    public String getNombre() {
    	if(fis.getNombre()== null)
    		return "";
        return fis.getNombre();
    }

}
