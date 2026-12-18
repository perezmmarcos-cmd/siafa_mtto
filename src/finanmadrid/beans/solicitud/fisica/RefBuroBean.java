package finanmadrid.beans.solicitud.fisica;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.persistencia.pojo.CatTipoBuro;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.RefBuro;

public class RefBuroBean implements ValueObject 
{
	private static final long serialVersionUID = 1L;
	private RefBuro refBuro;
	private CatTipoBuro catTipoBuro;
	private Prospecto acc;
	private boolean save = false;
	
	public RefBuro getRefBuro() {
		return refBuro;
	}
	public void setRefBuro(RefBuro refBuro) {
		this.refBuro = refBuro;
	}
	public CatTipoBuro getCatTipoBuro() {
		return catTipoBuro;
	}
	public void setCatTipoBuro(CatTipoBuro catTipoBuro) {
		this.catTipoBuro = catTipoBuro;
	}
	public Prospecto getAcc() {
		return acc;
	}
	public void setAcc(Prospecto acc) {
		this.acc = acc;
	}
	public boolean isSave() {
		return save;
	}
	public void setSave(boolean save) {
		this.save = save;
	}
}
