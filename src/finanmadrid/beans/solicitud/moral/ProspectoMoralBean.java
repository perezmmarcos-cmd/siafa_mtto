package finanmadrid.beans.solicitud.moral;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectosMorales;

public class ProspectoMoralBean implements ValueObject
{
	private static final long serialVersionUID = 1L;
	private ProspectosMorales prospectoMoral = null;
	private Prospecto access = null;
	public ProspectosMorales getProspectoMoral() {
		return prospectoMoral;
	}
	public void setProspectoMoral(ProspectosMorales prospectoMoral) {
		this.prospectoMoral = prospectoMoral;
	}
	public Prospecto getAccess() {
		return access;
	}
	public void setAccess(Prospecto access) {
		this.access = access;
	}
}
