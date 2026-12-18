package finanmadrid.beans.solicitud.moral;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.persistencia.pojo.FmatfTProspectosAccionistas;
import finanmadrid.persistencia.pojo.Prospecto;

public class ProspectoAccionistaBean implements ValueObject
{
	private static final long serialVersionUID = 1L;
	private FmatfTProspectosAccionistas prospectoAccionista = null;
	private Prospecto access = null;
	
	public FmatfTProspectosAccionistas getProspectoAccionista() {
		return prospectoAccionista;
	}
	public void setProspectoAccionista(FmatfTProspectosAccionistas prospectoAccionista) {
		this.prospectoAccionista = prospectoAccionista;
	}
	public Prospecto getAccess() {
		return access;
	}
	public void setAccess(Prospecto access) {
		this.access = access;
	}
}
