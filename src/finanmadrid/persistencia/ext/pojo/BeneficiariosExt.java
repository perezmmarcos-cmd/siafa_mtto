package finanmadrid.persistencia.ext.pojo;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.pojo.Beneficiarios;

public class BeneficiariosExt 
{
	private Beneficiarios bene = null;

	public BeneficiariosExt(Beneficiarios bene) 
	{
		this.bene = bene;
	}
	public Beneficiarios getBene() {
		return bene;
	}

	public void setBene(Beneficiarios bene) {
		this.bene = bene;
	}
	
	public String getName()
	{
		String name = "";
		if(bene.getNombre() != null)
			name = bene.getNombre();
		if(bene.getPaterno() != null)
			name +=" " + bene.getPaterno();
		if(bene.getMaterno() != null)
			name +=" " + bene.getMaterno();
		return name;
	}
	
	public Long getAge()
	{
		return Parser.getAge(bene.getFechaNacimiento());
	}

	public String getFNacio()
	{
		if(bene.getFechaNacimiento() == null)
			return "";
		return Parser.shDate(bene.getFechaNacimiento());
	}
	public String getCorreo()
	{
		if(bene.getCorreo() == null)
			return "";
		return bene.getCorreo();
	}
	
    public String getSexo() {
    	if(bene.getSexo() == null)
    		return "";
    	if(bene.getSexo().equals("M"))
    		return "MASCULINO";
    	return "FEMENINO";			
    }
}
