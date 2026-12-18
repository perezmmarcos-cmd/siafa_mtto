package finanmadrid.beans.apertura.solicitud.fisica;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.persistencia.ext.pojo.BeneficiariosExt;
import finanmadrid.persistencia.ext.pojo.TelefonosExt;

@SuppressWarnings("unchecked")
public class BeneficiarioBean implements ValueObject 
{
	private static final long serialVersionUID = 1L;

	private BeneficiariosExt bene = null;
	
	private List catTel = new ArrayList();
	public BeneficiariosExt getBene() {
		return bene;
	}
	public void setBene(BeneficiariosExt bene) {
		this.bene = bene;
	}
	public List getCatTel() {
		return catTel;
	}
	public void setCatTel(List catTel) {
		this.catTel = catTel;
	}
	public String getTeles()
	{
		String teles = "";
		for(int i =0; i < catTel.size(); i++)
		{
			TelefonosExt tel = (TelefonosExt) catTel.get(i);
			teles += tel.getTele() + "\n";
		}
		return teles;
	}
	
	public String getSexoSeg()
	{
		if(bene == null || bene.getBene() == null || bene.getBene().getSexo() == null)
			return "";
		if(bene.getBene().getSexo() == "F")
			return "0";
		return "1";
	}
}
