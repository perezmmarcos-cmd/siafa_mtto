package finanmadrid.beans.solicitud;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.RefBancarias;

public class RefBancariaBean implements ValueObject 
{
	private static final long serialVersionUID = 1L;
	private Prospecto access;
	private RefBancarias reBank;
	public Prospecto getAccess() {
		return access;
	}
	public void setAccess(Prospecto access) {
		this.access = access;
	}
	public RefBancarias getReBank() {
		return reBank;
	}
	public void setReBank(RefBancarias reBank) {
		this.reBank = reBank;
	}                                                         
}
