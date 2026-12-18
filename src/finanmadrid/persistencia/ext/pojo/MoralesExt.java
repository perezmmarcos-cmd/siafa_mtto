package finanmadrid.persistencia.ext.pojo;

import finanmadrid.persistencia.pojo.Morales;

@SuppressWarnings("serial")
public class MoralesExt extends Morales {
	private Morales moral = null;
	
	public MoralesExt(Morales moral)
	{
		this.moral = moral;
	}
	public Morales getMoral() {
		return moral;
	}
	public void setMoral(Morales moral) {
		this.moral = moral;
	}
	public String getRazonsocial() {
		if(moral.getRazonSocial() == null)
			return "";
		return moral.getRazonSocial();
	}

	public String getRfc() {
		if(moral.getRfc() == null)
			return "";
		return moral.getRfc();
	}

}
