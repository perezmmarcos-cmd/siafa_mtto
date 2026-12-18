package finanmadrid.beans.solicitud.moral;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.RefComerciales;

public class RefComercialBean implements ValueObject
{
	private static final long serialVersionUID = 1L;
	private Prospecto access;
	private RefComerciales refComercial;
	public Prospecto getAccess() {
		return access;
	}
	public void setAccess(Prospecto access) {
		this.access = access;
	}
	public RefComerciales getRefComercial() {
		if(refComercial == null){
			refComercial = new RefComerciales();
		}
		return refComercial;
	}
	public void setRefComercial(RefComerciales refComercial) {
		this.refComercial = refComercial;
	}
}
